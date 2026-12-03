package com.finogeeks.lib.applet.modules.ext;

import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Async.kt */
/* JADX INFO: loaded from: classes.dex */
final class e implements Callable {
    private final /* synthetic */ Function0 a;

    e(Function0 function0) {
        this.a = function0;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        return this.a.invoke();
    }
}
