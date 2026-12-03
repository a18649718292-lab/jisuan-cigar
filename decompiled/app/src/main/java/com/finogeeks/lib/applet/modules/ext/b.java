package com.finogeeks.lib.applet.modules.ext;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Async.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> {
    public b(WeakReference<T> weakRef) {
        Intrinsics.checkParameterIsNotNull(weakRef, "weakRef");
    }
}
