package com.finogeeks.lib.applet.modules.webview;

import android.app.Activity;
import android.content.Intent;
import android.util.Pair;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.jsbridge.IJSBridge;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FinAppletApisManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final Map<Event, Pair<IApi, ICallback>> a = new ConcurrentHashMap();
    private final Activity b;

    /* JADX INFO: compiled from: FinAppletApisManager.java */
    private class b extends c {
        @Override // com.finogeeks.lib.applet.modules.webview.a.c
        public void a(IJSBridge iJSBridge, String str, String str2) {
            FLog.d(iJSBridge.getBridgeTag(), "webCallback callbackId:" + str + " result:" + str2);
            iJSBridge.b(str, str2);
        }

        private b(a aVar, Event event, IJSBridge iJSBridge) {
            super(event, iJSBridge);
        }
    }

    /* JADX INFO: compiled from: FinAppletApisManager.java */
    private class c implements ICallback {
        private final Event a;
        private final IJSBridge b;

        c(Event event, IJSBridge iJSBridge) {
            this.a = event;
            this.b = iJSBridge;
        }

        private String a(JSONObject jSONObject, String str, String str2) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("errMsg", String.format("%s:%s", str, str2));
            } catch (JSONException unused) {
                FLog.e("Api", "assemble result exception!");
            }
            return jSONObject.toString();
        }

        public void a(IJSBridge iJSBridge, String str, String str2) {
            throw null;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public Event getEvent() {
            return this.a;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel() {
            onCancel(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail() {
            onFail(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onSuccess(JSONObject jSONObject) {
            a.this.a.remove(this.a);
            IJSBridge iJSBridge = this.b;
            if (iJSBridge != null) {
                a(iJSBridge, this.a.getCallbackId(), a(jSONObject, this.a.getName(), "ok"));
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivity(Intent intent) {
            if (intent.resolveActivity(a.this.b.getPackageManager()) != null) {
                a.this.b.startActivity(intent);
            } else {
                onFail();
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivityForResult(Intent intent, int i) {
            if (intent.resolveActivity(a.this.b.getPackageManager()) != null) {
                a.this.b.startActivityForResult(intent, i);
            } else {
                onFail();
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel(JSONObject jSONObject) {
            onFail(jSONObject);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail(JSONObject jSONObject) {
            a.this.a.remove(this.a);
            IJSBridge iJSBridge = this.b;
            if (iJSBridge != null) {
                a(iJSBridge, this.a.getCallbackId(), a(jSONObject, this.a.getName(), "fail"));
            }
        }
    }

    public a(Activity activity) {
        FLog.d("FinAppletApisManager", "FinAppletApisManager create");
        this.b = activity;
    }

    private c b(Event event, IJSBridge iJSBridge) {
        return new b(event, iJSBridge);
    }

    public void a(int i, int i2, Intent intent) {
        Iterator<Map.Entry<Event, Pair<IApi, ICallback>>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Pair<IApi, ICallback> value = it.next().getValue();
            IApi iApi = (IApi) value.first;
            if (iApi != null && iApi.apis() != null) {
                iApi.onActivityResult(i, i2, intent, (ICallback) value.second);
            }
        }
    }

    public void a(Event event, IJSBridge iJSBridge) {
        c cVarB = b(event, iJSBridge);
        IApi iApi = FinAppClient.INSTANCE.getExtensionWebApiManager().getRegisteredApis().get(event.getName());
        if (iApi != null) {
            this.a.put(event, Pair.create(iApi, cVarB));
            if (iApi instanceof AppletApi) {
                ((AppletApi) iApi).invoke(event.getAppId(), event.getName(), event.getParam(), cVarB);
            } else {
                iApi.invoke(event.getName(), event.getParam(), cVarB);
            }
        }
    }
}
