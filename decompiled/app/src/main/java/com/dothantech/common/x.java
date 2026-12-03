package com.dothantech.common;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.alibaba.fastjson.JSON;

/* JADX INFO: compiled from: DzLog.java */
/* JADX INFO: loaded from: classes.dex */
final class x implements Handler.Callback {
    x() {
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            IntentFilter intentFilter = new IntentFilter("com.dothantech.log.server.ACTION_SEND");
            com.dothantech.d.a aVar = new com.dothantech.d.a();
            if (Build.VERSION.SDK_INT >= 26) {
                a.a().registerReceiver(aVar, intentFilter, 2);
            } else {
                a.a().registerReceiver(aVar, intentFilter);
            }
            com.dothantech.c.a.a();
            w.c = a.c().packageName;
            w.d = com.dothantech.view.b.a(au.a.E);
            w.c cVar = new w.c();
            String str = w.d;
            String str2 = w.c;
            w.e.putExtra(w.a, new w.a(JSON.toJSONString(cVar)));
            a.a().sendBroadcast(w.e);
        } else if (message.what == 2) {
            w.b.b(w.f);
            com.dothantech.c.a.b();
            w.c cVar2 = new w.c();
            String str3 = w.d;
            String str4 = w.c;
            w.e.putExtra(w.a, new w.a(JSON.toJSONString(cVar2)));
            a.a().sendBroadcast(w.e);
        }
        return true;
    }
}
