package com.dothantech.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: DzApplication.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends BroadcastReceiver {
    c() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (a.a.a()) {
            a.a.b("On screen action: " + intent.getAction());
        }
        a.b(100L);
    }
}
