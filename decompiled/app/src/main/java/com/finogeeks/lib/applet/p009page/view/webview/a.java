package com.finogeeks.lib.applet.p009page.view.webview;

import com.finogeeks.lib.applet.sdk.api.IAppletWebViewClientHandler;
import kotlin.TypeCastException;

/* JADX INFO: compiled from: AppletWebViewClientHandlerFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static IAppletWebViewClientHandler a;
    public static final a b = new a();

    private a() {
    }

    public final IAppletWebViewClientHandler a(String str) {
        IAppletWebViewClientHandler iAppletWebViewClientHandler = a;
        if (iAppletWebViewClientHandler == null) {
            iAppletWebViewClientHandler = null;
            if (str != null) {
                try {
                    if (str.length() != 0) {
                        Object objNewInstance = Class.forName(str).newInstance();
                        if (objNewInstance == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IAppletWebViewClientHandler");
                        }
                        iAppletWebViewClientHandler = (IAppletWebViewClientHandler) objNewInstance;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            a = iAppletWebViewClientHandler;
        }
        return iAppletWebViewClientHandler;
    }
}
