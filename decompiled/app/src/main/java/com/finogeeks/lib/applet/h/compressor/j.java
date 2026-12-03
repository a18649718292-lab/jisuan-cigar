package com.finogeeks.lib.applet.h.compressor;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoCompressor.kt */
/* JADX INFO: loaded from: classes.dex */
final class j implements o {
    private final /* synthetic */ Function1 b;

    j(Function1 function1) {
        this.b = function1;
    }

    @Override // com.finogeeks.lib.applet.h.compressor.o
    public final /* synthetic */ void a(float f) {
        Intrinsics.checkExpressionValueIsNotNull(this.b.invoke(Float.valueOf(f)), "invoke(...)");
    }
}
