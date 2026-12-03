package com.dothantech.printer;

import android.content.Context;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class u extends com.dothantech.b.e {
    final /* synthetic */ DzPrinter n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u(DzPrinter dzPrinter, Context context) {
        super(context);
        this.n = dzPrinter;
    }

    @Override // com.dothantech.data.e.a
    public final void b(boolean z) {
        if (this == this.n.f) {
            this.n.postRunnable(new v(this, z));
        }
    }

    @Override // com.dothantech.data.e
    public final void a(com.dothantech.data.f fVar) {
        this.n.a(this, fVar);
    }

    @Override // com.dothantech.data.e
    public final void a(IDzPrinter.PrinterState printerState) {
        this.n.a(this, d(), printerState);
    }

    @Override // com.dothantech.data.e.c
    public final void a_(int i) {
        if (this == this.n.f) {
            IDzPrinter2.DiscoveriedPrinter discoveriedPrinterA = this.n.a(com.dothantech.b.b.a(this.c), Integer.valueOf(i));
            if (discoveriedPrinterA != null) {
                this.n.postRunnable(new w(this, discoveriedPrinterA));
            }
        }
    }

    @Override // com.dothantech.data.e.b
    public final void a_(int i, int i2) {
        this.n.m.transmitPhy = i;
        this.n.m.receiverPhy = i2;
        this.n.c();
    }
}
