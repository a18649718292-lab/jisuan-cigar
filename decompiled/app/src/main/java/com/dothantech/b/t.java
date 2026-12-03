package com.dothantech.b;

import com.dothantech.printer.IDzPrinter;
import java.io.InputStream;

/* JADX INFO: compiled from: DataChannelSPP.java */
/* JADX INFO: loaded from: classes.dex */
final class t extends com.dothantech.f.a {
    private /* synthetic */ s c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(s sVar, InputStream inputStream) {
        super(inputStream);
        this.c = sVar;
    }

    @Override // com.dothantech.f.a
    protected final void a(com.dothantech.data.f fVar) {
        this.c.a(fVar);
    }

    @Override // com.dothantech.f.c
    protected final void a() {
        this.c.a(IDzPrinter.PrinterState.Disconnected);
    }
}
