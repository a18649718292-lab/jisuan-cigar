package com.finogeeks.lib.applet.p004e.j2v8;

import com.finogeeks.lib.applet.p004e.h.b.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mappers.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    @a
    public final String scriptId;

    @a
    public final String url;

    public f(String scriptId, String url) {
        Intrinsics.checkParameterIsNotNull(scriptId, "scriptId");
        Intrinsics.checkParameterIsNotNull(url, "url");
        this.scriptId = scriptId;
        this.url = url;
    }

    public /* synthetic */ f(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? b.c(str) : str2);
    }
}
