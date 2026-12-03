package com.finogeeks.lib.applet.g.v8.i;

import com.eclipsesource.v8.V8Object;
import com.finogeeks.lib.applet.g.v8.binding.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: V8BindingExt.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final void a(V8Object registerV8Methods, Object obj) {
        Intrinsics.checkParameterIsNotNull(registerV8Methods, "$this$registerV8Methods");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        b.a.b(registerV8Methods, obj);
    }
}
