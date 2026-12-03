package com.finogeeks.lib.applet.sdk.impl;

import com.finogeeks.lib.applet.sdk.api.IAppletToolManager;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[IAppletToolManager.LogLevel.values().length];
        a = iArr;
        iArr[IAppletToolManager.LogLevel.LOG.ordinal()] = 1;
        iArr[IAppletToolManager.LogLevel.WARN.ordinal()] = 2;
        iArr[IAppletToolManager.LogLevel.ERROR.ordinal()] = 3;
        iArr[IAppletToolManager.LogLevel.INFO.ordinal()] = 4;
    }
}
