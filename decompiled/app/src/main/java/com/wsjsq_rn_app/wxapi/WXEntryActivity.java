package com.wsjsq_rn_app.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.wsjsq_rn_app.MopApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WXEntryActivity extends Activity implements IWXAPIEventHandler {
    private static final int RETURN_MSG_TYPE_LOGIN = 1;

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
        ICallback iCallbackTakeFtCallback;
        Log.d("finclip:", String.valueOf(baseResp.errCode));
        finish();
        int type = baseResp.getType();
        if ((type == 1 || type == 5) && (iCallbackTakeFtCallback = ((MopApplication) getApplicationContext()).takeFtCallback()) != null) {
            if (baseResp.errCode != 0) {
                Log.d("finclip", "微信失败");
                iCallbackTakeFtCallback.onFail();
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (type == 1) {
                    jSONObject.put("code", ((SendAuth.Resp) baseResp).code);
                    jSONObject.put("state", ((SendAuth.Resp) baseResp).state);
                } else {
                    jSONObject.put("code", "1");
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            iCallbackTakeFtCallback.onSuccess(jSONObject);
        }
    }
}
