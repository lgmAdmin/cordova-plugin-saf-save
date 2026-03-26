package com.example.safsave;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;

import org.apache.cordova.*;
import org.json.JSONArray;
import org.json.JSONException;

import java.io.OutputStream;

public class SAFSaveFile extends CordovaPlugin {

    private static final int CREATE_FILE = 1001;
    private CallbackContext callbackContext;
    private byte[] fileData;
    private String fileName;

    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if (action.equals("saveFile")) {

            this.callbackContext = callbackContext;

            String base64 = args.getString(0);
            fileName = args.getString(1);

            // 支持sb3
            fileData = Base64.decode(base64, Base64.DEFAULT);

            Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            intent.setType(getMimeType(fileName));
            intent.putExtra(Intent.EXTRA_TITLE, fileName);

            cordova.startActivityForResult(this, intent, CREATE_FILE);
            return true;
        }
        return false;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == CREATE_FILE && resultCode == Activity.RESULT_OK) {
            try {
                Uri uri = data.getData();
                OutputStream os = cordova.getActivity().getContentResolver().openOutputStream(uri);
                os.write(fileData);
                os.close();

                callbackContext.success("File saved");
            } catch (Exception e) {
                callbackContext.error(e.getMessage());
            }
        } else {
            callbackContext.error("Cancelled");
        }
    }

    // 识别类型
    private String getMimeType(String fileName) {
        if (fileName.endsWith(".json")) return "application/json";
        if (fileName.endsWith(".py")) return "text/x-python";
        if (fileName.endsWith(".lua")) return "text/plain";
        if (fileName.endsWith(".sb3")) return "application/octet-stream";
        return "*/*";
    }
}