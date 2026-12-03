package com.dothantech.printer;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends Handler {
    private /* synthetic */ DzPrinter a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(DzPrinter dzPrinter, Looper looper) {
        super(looper);
        this.a = dzPrinter;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 2) {
            this.a.sendMessage(805306368);
        }
    }
}
