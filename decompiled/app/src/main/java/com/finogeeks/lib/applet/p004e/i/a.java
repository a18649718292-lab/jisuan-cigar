package com.finogeeks.lib.applet.p004e.i;

import com.finogeeks.lib.applet.p004e.j2v8.h;
import com.finogeeks.lib.applet.service.j2v8.J2V8Engine;
import java.util.Collection;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletScriptSourceProvider.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a implements h {
    private HashMap<String, String> a;
    private final Collection<String> b;

    public a(J2V8Engine j2v8Engine) {
        Intrinsics.checkParameterIsNotNull(j2v8Engine, "j2v8Engine");
        this.a = new HashMap<>();
        this.b = CollectionsKt.listOf("");
    }

    @Override // com.finogeeks.lib.applet.p004e.j2v8.h
    public Collection<String> a() {
        return this.b;
    }

    public final void a(String scriptId, String url) {
        Intrinsics.checkParameterIsNotNull(scriptId, "scriptId");
        Intrinsics.checkParameterIsNotNull(url, "url");
        this.a.put(scriptId, url);
    }
}
