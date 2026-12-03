package com.finogeeks.lib.applet.api.device;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebViewClient;
import org.json.JSONObject;

/* JADX INFO: compiled from: PhoneCallModule.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends BaseApi {
    public i(Context context) {
        super(context);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"makePhoneCall"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("phoneNumber");
        if (TextUtils.isEmpty(strOptString)) {
            iCallback.onFail();
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.DIAL");
        intent.setData(Uri.parse(FinHTMLWebViewClient.URL_PREFIX_TEL + strOptString));
        try {
            getContext().startActivity(intent);
            iCallback.onSuccess(null);
        } catch (Exception e) {
            e.printStackTrace();
            FLog.e("PhoneCallModule", null, e);
            iCallback.onFail(CallbackHandlerKt.apiFail("makePhoneCall", e));
        }
    }
}
