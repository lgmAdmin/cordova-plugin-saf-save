var exec = require('cordova/exec');

/**
 * 保存文件（支持文本 + 二进制）
 * @param {string} base64Data - 文件内容（Base64）
 * @param {string} fileName - 文件名（xxx.py / xxx.sb3）
 */
exports.saveFile = function(base64Data, fileName, success, error) {
    exec(success, error, "SAFSaveFile", "saveFile", [base64Data, fileName]);
};