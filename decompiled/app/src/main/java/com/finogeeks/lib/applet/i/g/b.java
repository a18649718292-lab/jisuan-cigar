package com.finogeeks.lib.applet.i.g;

import com.finogeeks.lib.applet.sdk.api.ILocalInterfaceAppletHandler;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalInterfaceHandlerFactory.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static ILocalInterfaceAppletHandler a;
    public static final b b = new b();

    private b() {
    }

    public final ILocalInterfaceAppletHandler a(String className) {
        ILocalInterfaceAppletHandler iLocalInterfaceAppletHandler;
        Intrinsics.checkParameterIsNotNull(className, "className");
        ILocalInterfaceAppletHandler iLocalInterfaceAppletHandler2 = a;
        if (iLocalInterfaceAppletHandler2 != null) {
            return iLocalInterfaceAppletHandler2;
        }
        try {
            Object objNewInstance = Class.forName(className).newInstance();
            if (objNewInstance == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.ILocalInterfaceAppletHandler");
            }
            iLocalInterfaceAppletHandler = (ILocalInterfaceAppletHandler) objNewInstance;
            ILocalInterfaceAppletHandler iLocalInterfaceAppletHandler3 = iLocalInterfaceAppletHandler;
            a = iLocalInterfaceAppletHandler3;
            return iLocalInterfaceAppletHandler3;
        } catch (Exception e) {
            e.printStackTrace();
            iLocalInterfaceAppletHandler = null;
        }
    }
}
