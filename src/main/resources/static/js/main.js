// 登录表单提交
document.addEventListener('DOMContentLoaded', function () {
    // 自动关闭提示消息
    setTimeout(function () {
        var alerts = document.querySelectorAll('.alert');
        alerts.forEach(function (alert) {
            alert.style.opacity = '0';
            setTimeout(function () {
                alert.style.display = 'none';
            }, 300);
        });
    }, 3000);

    // 删除确认
    document.querySelectorAll('.btn-delete').forEach(function (btn) {
        btn.addEventListener('click', function (e) {
            if (!confirm('确定要删除吗？此操作不可撤销。')) {
                e.preventDefault();
            }
        });
    });

    // 提交确认
    document.querySelectorAll('.btn-submit').forEach(function (btn) {
        btn.addEventListener('click', function (e) {
            if (!confirm('提交后志愿将锁定，不可再修改，确定提交吗？')) {
                e.preventDefault();
            }
        });
    });
});
