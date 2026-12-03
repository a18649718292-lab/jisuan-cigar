package com.finogeeks.lib.applet.api.debug;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.webview.WebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: DebugModule.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DebugModule.java */
    class C0023a implements Function1<Context, Unit> {
        final /* synthetic */ boolean b;

        C0023a(a aVar, boolean z) {
            this.b = z;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Context context) {
            WebView.INSTANCE.a(this.b);
            return null;
        }
    }

    /* JADX INFO: compiled from: DebugModule.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.j.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DebugModule.java */
        class C0024a implements Function1<h, Object> {
            C0024a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object invoke(h hVar) {
                a.this.a.getL().finish();
                return null;
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a.a("finishRunningApplet", new C0024a());
        }
    }

    public a(Host host) {
        super(host.getL());
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"setEnableDebug"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) {
        boolean zOptBoolean = jSONObject.optBoolean("enableDebug");
        d.a(getContext(), new C0023a(this, zOptBoolean));
        a(str, zOptBoolean, iCallback);
    }

    private void a(String str, boolean z, ICallback iCallback) {
        String appId = this.a.getAppId();
        if (TextUtils.equals(this.a.getC().getAppType(), "release") && this.a.getFinAppConfig().getAppletDebugMode() == FinAppConfig.AppletDebugMode.appletDebugModeForbiddenRelease) {
            iCallback.onFail(CallbackHandlerKt.apiFail(str, "App has set release forbidden, could not change"));
            return;
        }
        if (this.a.getFinAppConfig().getAppletDebugMode() == FinAppConfig.AppletDebugMode.appletDebugModeEnable) {
            iCallback.onFail(CallbackHandlerKt.apiFail(str, "App has set force enable, could not change"));
            return;
        }
        if (this.a.getFinAppConfig().getAppletDebugMode() == FinAppConfig.AppletDebugMode.appletDebugModeForbidden) {
            iCallback.onFail(CallbackHandlerKt.apiFail(str, "App has set force forbidden, could not change"));
            return;
        }
        com.finogeeks.lib.applet.i.a.a aVar = new com.finogeeks.lib.applet.i.a.a(getContext(), appId);
        if (z == aVar.a()) {
            iCallback.onSuccess(CallbackHandlerKt.apiOk(str));
            return;
        }
        aVar.a(z);
        if (z) {
            Toast.makeText(getContext(), getContext().getString(R.string.fin_applet_debug_mode, getContext().getString(R.string.fin_applet_debug_mode_enable)), 0).show();
        } else {
            Toast.makeText(getContext(), getContext().getString(R.string.fin_applet_debug_mode, getContext().getString(R.string.fin_applet_debug_mode_disable)), 0).show();
        }
        f1.a().postDelayed(new b(), 1500L);
    }
}
