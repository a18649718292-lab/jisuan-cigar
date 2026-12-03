package com.finogeeks.lib.applet.p004e.j2v8;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Mappers.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final String a = "http://app/";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(String str) {
        return a() + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(String str) {
        if (str != null) {
            return StringsKt.removePrefix(str, (CharSequence) a());
        }
        return null;
    }

    private static final String a() {
        return a + k.i.a();
    }
}
