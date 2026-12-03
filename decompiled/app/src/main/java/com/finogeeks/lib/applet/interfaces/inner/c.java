package com.finogeeks.lib.applet.interfaces.inner;

import com.finogeeks.lib.applet.modules.common.CommonKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GsonAction.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> extends a<T> {
    private final Class<T> a;

    public c(Class<T> clz) {
        Intrinsics.checkParameterIsNotNull(clz, "clz");
        this.a = clz;
    }

    @Override // com.finogeeks.lib.applet.interfaces.inner.a
    public T a(String params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        return (T) CommonKt.getGSon().fromJson(params, (Class) this.a);
    }
}
