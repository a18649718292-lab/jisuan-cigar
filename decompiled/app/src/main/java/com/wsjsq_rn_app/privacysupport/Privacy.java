package com.wsjsq_rn_app.privacysupport;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Toast;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class Privacy {
    public static final String PRIVACY_AGREE = "privacy_agree";
    public static final String SP_PRIVACY = "sp_privacy";
    private final Activity activity;

    public Privacy(Activity activity) {
        this.activity = activity;
    }

    public void check(final PrivacyCallback privacyCallback) {
        if (this.activity.getSharedPreferences(SP_PRIVACY, 0).getBoolean(PRIVACY_AGREE, false)) {
            privacyCallback.onAgree();
        } else {
            callPrivacyInfo(new ProtocolRequestCallback() { // from class: com.wsjsq_rn_app.privacysupport.Privacy.1
                @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
                public void onFail(int i, String str) {
                }

                @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
                public void onProtocolClose() {
                    Privacy.this.activity.getSharedPreferences(Privacy.SP_PRIVACY, 0).edit().putBoolean(Privacy.PRIVACY_AGREE, true).apply();
                    privacyCallback.onAgree();
                }

                @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
                public void onCallbackProtocolResult(final ProtocolResult protocolResult) {
                    Privacy.this.activity.runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.privacysupport.Privacy.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            new PrivacyDialog.Builder().activity(Privacy.this.activity).protocolResult(protocolResult).callback(privacyCallback).build().show();
                        }
                    });
                }

                @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
                public String getProtocolType() {
                    return ProtocolInfo.TYPE_FIRST;
                }
            }, true);
        }
    }

    public void showProtocol(final String str) {
        callPrivacyInfo(new ProtocolRequestCallback() { // from class: com.wsjsq_rn_app.privacysupport.Privacy.2
            @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
            public void onProtocolClose() {
                Toast.makeText(Privacy.this.activity, "未打开协议开关", 1).show();
            }

            @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
            public void onCallbackProtocolResult(ProtocolResult protocolResult) {
                if (protocolResult == null || TextUtils.isEmpty(protocolResult.getContent())) {
                    Toast.makeText(Privacy.this.activity, "无对应类型的协议:" + str, 1).show();
                    return;
                }
                Intent intent = new Intent(Privacy.this.activity, (Class<?>) ProtocolActivity.class);
                intent.putExtra(ProtocolActivity.EXTRA_TITLE, protocolResult.getName());
                intent.putExtra("content", protocolResult.getContent());
                Privacy.this.activity.startActivity(intent);
            }

            @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
            public void onFail(int i, String str2) {
                Toast.makeText(Privacy.this.activity, "协议请求失败", 1).show();
            }

            @Override // com.wsjsq_rn_app.privacysupport.ProtocolRequestCallback
            public String getProtocolType() {
                return str;
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callPrivacyInfo(ProtocolRequestCallback protocolRequestCallback, boolean z) {
        int iNextInt = new Random().nextInt(1);
        if (iNextInt == 0) {
            protocolRequestCallback.onCallbackProtocolResult(ProtocolResult.obtain(protocolRequestCallback.getProtocolType()));
            return;
        }
        if (iNextInt != 1) {
            if (iNextInt == 2) {
                protocolRequestCallback.onProtocolClose();
                return;
            } else {
                protocolRequestCallback.onFail(iNextInt, "未知错误");
                return;
            }
        }
        if (z) {
            handleFail(protocolRequestCallback, "协议请求失败", true);
        } else {
            protocolRequestCallback.onFail(iNextInt, "协议请求失败");
        }
    }

    private void handleFail(final ProtocolRequestCallback protocolRequestCallback, final String str, boolean z) {
        if (z) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.privacysupport.Privacy.3
                @Override // java.lang.Runnable
                public void run() {
                    new AlertDialog.Builder(Privacy.this.activity, R.style.Theme.DeviceDefault.Light.Dialog.Alert).setTitle("请重试").setMessage(str).setCancelable(false).setNegativeButton("确认", new DialogInterface.OnClickListener() { // from class: com.wsjsq_rn_app.privacysupport.Privacy.3.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            Privacy.this.callPrivacyInfo(protocolRequestCallback, true);
                        }
                    }).show();
                }
            });
        } else {
            protocolRequestCallback.onFail(-1, str);
        }
    }
}
