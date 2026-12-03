package com.dothantech.common;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: MiniFsm.java */
/* JADX INFO: loaded from: classes.dex */
final class at implements Handler.Callback {
    private /* synthetic */ as a;

    at(as asVar) {
        this.a = asVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        this.a.b(message.what, message.arg1, message.obj);
        return true;
    }
}
