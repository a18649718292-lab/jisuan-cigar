package com.finogeeks.lib.applet.api.network;

import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler;
import kotlin.TypeCastException;

/* JADX INFO: compiled from: AppletNetWorkRequestHandlerFactory.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static IAppletNetWorkRequestHandler a;
    public static final c b = new c();

    private c() {
    }

    public final IAppletNetWorkRequestHandler a(String str) {
        IAppletNetWorkRequestHandler iAppletNetWorkRequestHandler = a;
        if (iAppletNetWorkRequestHandler == null) {
            iAppletNetWorkRequestHandler = null;
            if (str != null) {
                try {
                    if (str.length() != 0) {
                        Object objNewInstance = Class.forName(str).newInstance();
                        if (objNewInstance == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler");
                        }
                        iAppletNetWorkRequestHandler = (IAppletNetWorkRequestHandler) objNewInstance;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            a = iAppletNetWorkRequestHandler;
        }
        return iAppletNetWorkRequestHandler;
    }
}
