package com.finogeeks.lib.applet.webview;

import com.tencent.smtt.export.external.interfaces.ConsoleMessage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
        a = iArr;
        iArr[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 1;
        iArr[ConsoleMessage.MessageLevel.TIP.ordinal()] = 2;
        iArr[ConsoleMessage.MessageLevel.LOG.ordinal()] = 3;
        iArr[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 4;
        iArr[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 5;
    }
}
