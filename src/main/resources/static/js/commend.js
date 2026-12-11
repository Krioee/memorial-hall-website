var submitBtn = document.getElementById('submitBtn');

let baseUrl = "http://127.0.0.1:3000/api"

submitBtn.addEventListener('click', function (e) {
    e.preventDefault()
    const params = new URLSearchParams();
    let phone = document.getElementById("电话")
    let email = document.getElementById("邮箱")
    let messages = document.getElementById("留言")

    params.append('phone', phone.value);
    params.append('email', email.value);
    params.append('messages', messages.value);
    window.axios.post(baseUrl + '/addCommend', params.toString(), {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded;charset=utf-8'
        }
    })
        .then(function (response) {
            alert("评论成功！")
        })
        .catch(function (error) {
            alert("评论失败！")
        });
});
