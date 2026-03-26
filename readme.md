# 插件说明
由于现存的文件存储的插件要想保存至软件外部，比如（Download）目录，会受不同android设备权限的限制，有的设备甚至申请权限也不允许保存，此插件实现了不需要适配各种android设备的权限，它可以直接弹出文件管理弹窗让用户选择保存位置
# 使用方法
## 导入方法 
```txt
cordova plugin add 目录位置/本仓库地址
```
## 代码使用方法
```javascript
const reader = new FileReader();

reader.onloadend = function () {
    // result 是 data:xxx;base64,...
    const base64 = reader.result.split(',')[1];

    cordova.plugins.safsave.saveFile(
        base64,
        filename,
        function (res) {
            if (res === "cancelled") {
                console.log("用户取消保存");
            } else {
                console.log("保存成功");
                alert(formatMessage({
                    id: 'gui.sb3download.success',
                    default: 'Saved successfully',
                    description: 'gui.sb3download.success'
                }));
            }
        },
        function (err) {
            console.error("保存失败:", err);
            alert(formatMessage({
                id: 'gui.sb3download.failed',
                default: 'Save failed',
                description: 'gui.sb3download.failed'
            })+err);
        }
    );
};

reader.onerror = function (err) {
    console.error("读取 Blob 失败:", err);
};

reader.readAsDataURL(blob);
```