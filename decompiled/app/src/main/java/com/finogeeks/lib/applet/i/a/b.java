package com.finogeeks.lib.applet.i.a;

import com.finogeeks.lib.applet.client.FinAppConfig;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[FinAppConfig.AppletDebugMode.values().length];
        a = iArr;
        iArr[FinAppConfig.AppletDebugMode.appletDebugModeEnable.ordinal()] = 1;
        iArr[FinAppConfig.AppletDebugMode.appletDebugModeForbidden.ordinal()] = 2;
        iArr[FinAppConfig.AppletDebugMode.appletDebugModeForbiddenRelease.ordinal()] = 3;
    }
}
