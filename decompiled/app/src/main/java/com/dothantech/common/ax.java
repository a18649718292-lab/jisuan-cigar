package com.dothantech.common;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: WorkThread.java */
/* JADX INFO: loaded from: classes.dex */
final class ax implements Handler.Callback {
    private /* synthetic */ WorkThread a;

    ax(WorkThread workThread) {
        this.a = workThread;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return this.a.handleMessage(message);
    }
}
