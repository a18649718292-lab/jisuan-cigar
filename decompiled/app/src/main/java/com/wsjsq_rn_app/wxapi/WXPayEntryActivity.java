package com.wsjsq_rn_app.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.wsjsq_rn_app.MopApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {
    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((MopApplication) getApplication()).handleWxIntent(this, getIntent(), this);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        ((MopApplication) getApplication()).handleWxIntent(this, intent, this);
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        Log.d("finclip:", String.valueOf(baseResp.errCode));
        finish();
        ICallback iCallbackTakeFtCallback = ((MopApplication) getApplicationContext()).takeFtCallback();
        if (iCallbackTakeFtCallback == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (baseResp.errCode == 0) {
                jSONObject.put("code", "1");
                iCallbackTakeFtCallback.onSuccess(jSONObject);
            } else {
                if (baseResp.errCode == -2) {
                    jSONObject.put("errMsg", "requestPayment:fail cancel");
                }
                iCallbackTakeFtCallback.onFail(jSONObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
