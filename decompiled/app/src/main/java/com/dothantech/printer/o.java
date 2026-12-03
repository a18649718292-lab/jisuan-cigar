package com.dothantech.printer;

import com.dothantech.common.as;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class o extends as {
    private /* synthetic */ DzPrinter a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o(DzPrinter dzPrinter, String str) {
        super(str);
        this.a = dzPrinter;
    }

    @Override // com.dothantech.common.as
    public final int b(int i, int i2, Object obj) {
        this.a.a(i, i2, obj);
        return super.b(i, i2, obj);
    }

    @Override // com.dothantech.common.as
    public final int a(int i, int i2, int i3, Object obj) {
        return this.a.a(i, i2, i3, obj);
    }
}
