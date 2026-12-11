document.addEventListener('DOMContentLoaded', function() {
    const timelineWrapper = document.querySelector('.timeline-wrapper');
    let scrollDirection = null;
    let scrollRequestId;

    function scroll() {
        const scrollAmount = 2; // 每次滚动的像素值
        if (scrollDirection === 'left') {
            timelineWrapper.scrollLeft -= scrollAmount;
        } else if (scrollDirection === 'right') {
            timelineWrapper.scrollLeft += scrollAmount;
        }
        scrollRequestId = requestAnimationFrame(scroll); // 请求下一个动画帧
    }

    timelineWrapper.addEventListener('mousemove', function(event) {
        const wrapperWidth = timelineWrapper.offsetWidth;
        const mouseX = event.clientX - timelineWrapper.getBoundingClientRect().left;

        if (mouseX < wrapperWidth / 3) {
            scrollDirection = 'left'; // 鼠标在左边，开始向左滚动
            if (!scrollRequestId) scroll(); // 开始滚动
        } else if (mouseX > (wrapperWidth * 2) / 3) {
            scrollDirection = 'right'; // 鼠标在右边，开始向右滚动
            if (!scrollRequestId) scroll(); // 开始滚动
        } else {
            scrollDirection = null; // 停止滚动
            cancelAnimationFrame(scrollRequestId); // 取消滚动请求
            scrollRequestId = null;
        }
    });

    timelineWrapper.addEventListener('mouseleave', function() {
        scrollDirection = null; // 停止滚动
        cancelAnimationFrame(scrollRequestId); // 取消滚动请求
        scrollRequestId = null;
    });
});
