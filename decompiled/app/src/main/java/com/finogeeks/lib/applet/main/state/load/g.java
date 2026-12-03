package com.finogeeks.lib.applet.main.state.load;

import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.sdk.api.IAppJsonHandler;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.WatermarkUtils;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: FinAppletServiceStartState.kt */
/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    private final JSEventListener g;
    private final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Host host, JSEventListener jsEventListener, String str) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(jsEventListener, "jsEventListener");
        this.g = jsEventListener;
        this.h = str;
    }

    private final void s() {
        if (b().getEnableScreenShotIncludeApi()) {
            getB().getWindow().clearFlags(8192);
        } else {
            getB().getWindow().addFlags(8192);
        }
    }

    private final void t() throws JSONException {
        IFinAppletLoader.a.a(i(), "on_service_start", null, 0L, false, null, 22, null);
        b().initConfig(getB(), getE(), this.h);
        s();
        WatermarkUtils.a.a(getE(), getB(), g(), e(), b());
        ThemeModeUtil.checkSystemThemeModeChange(getB(), c(), b());
        this.g.d();
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() throws JSONException {
        super.p();
        t();
        try {
            String appJsonHandlerClass = e().getAppJsonHandlerClass();
            if (appJsonHandlerClass != null) {
                Object objNewInstance = Class.forName(appJsonHandlerClass).newInstance();
                if (objNewInstance == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IAppJsonHandler");
                }
                IAppJsonHandler iAppJsonHandler = (IAppJsonHandler) objNewInstance;
                String str = this.h;
                if (str != null && str.length() != 0) {
                    iAppJsonHandler.onAppJsonInit(g(), this.h);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
