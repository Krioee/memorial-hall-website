document.addEventListener("DOMContentLoaded", function() {
    const video = document.getElementById("myVideo");
    const progressBar = document.getElementById("progress-bar");
    const progressContainer = document.querySelector(".progress-container");

    video.addEventListener("timeupdate", updateProgress);

    progressContainer.addEventListener("click", function(e) {
        const newTime = (e.offsetX / progressContainer.offsetWidth) * video.duration;
        video.currentTime = newTime;
    });

    function updateProgress() {
        const percentage = (video.currentTime / video.duration) * 100;
        progressBar.style.width = percentage + "%";
    }
});
