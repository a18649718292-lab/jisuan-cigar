package com.finogeeks.lib.applet.api.network;

import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkConfigHandler;
import kotlin.TypeCastException;

/* JADX INFO: compiled from: AppletNetWorkConfigHandlerFactory.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static IAppletNetWorkConfigHandler a;
    public static final b b = new b();

    private b() {
    }

    public final IAppletNetWorkConfigHandler a(String str) {
        IAppletNetWorkConfigHandler iAppletNetWorkConfigHandler = a;
        if (iAppletNetWorkConfigHandler == null) {
            iAppletNetWorkConfigHandler = null;
            if (str != null) {
                try {
                    if (str.length() != 0) {
                        Object objNewInstance = Class.forName(str).newInstance();
                        if (objNewInstance == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IAppletNetWorkConfigHandler");
                        }
                        iAppletNetWorkConfigHandler = (IAppletNetWorkConfigHandler) objNewInstance;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            a = iAppletNetWorkConfigHandler;
        }
        return iAppletNetWorkConfigHandler;
    }
}
