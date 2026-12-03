package com.finogeeks.lib.applet.p009page.view.webview;

import com.finogeeks.lib.applet.i.domain.b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[b.values().length];
        a = iArr;
        iArr[b.ILLEGAL_IN_BLACKLIST.ordinal()] = 1;
        iArr[b.ILLEGAL_NOT_IN_DOMAIN_LIST.ordinal()] = 2;
        iArr[b.ILLEGAL_PORT_EXCEEDS_LIMIT.ordinal()] = 3;
        int[] iArr2 = new int[b.values().length];
        b = iArr2;
        iArr2[b.ILLEGAL_NOT_IN_DOMAIN_LIST.ordinal()] = 1;
        iArr2[b.ILLEGAL_IN_BLACKLIST.ordinal()] = 2;
        int[] iArr3 = new int[b.values().length];
        c = iArr3;
        iArr3[b.ILLEGAL_NOT_IN_DOMAIN_LIST.ordinal()] = 1;
        iArr3[b.ILLEGAL_IN_BLACKLIST.ordinal()] = 2;
    }
}
