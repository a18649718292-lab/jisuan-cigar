package com.finogeeks.lib.applet.p004e.client;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[RemoteDebugManager.a.values().length];
        a = iArr;
        iArr[RemoteDebugManager.a.NETWORK.ordinal()] = 1;
        iArr[RemoteDebugManager.a.RUNTIME.ordinal()] = 2;
        int[] iArr2 = new int[RemoteDebugManager.a.values().length];
        b = iArr2;
        iArr2[RemoteDebugManager.a.NETWORK.ordinal()] = 1;
        iArr2[RemoteDebugManager.a.RUNTIME.ordinal()] = 2;
    }
}
