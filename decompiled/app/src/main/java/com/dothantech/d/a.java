package com.dothantech.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.dothantech.common.ab;
import com.dothantech.common.w;
import java.util.Map;

/* JADX INFO: compiled from: LogReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        w.b bVar;
        w.a aVar = (w.a) intent.getParcelableExtra(w.a);
        if (aVar == null || (bVar = (w.b) JSON.parseObject(aVar.a, w.b.class)) == null) {
            return;
        }
        int i = bVar.a;
        if (i == 91) {
            com.dothantech.c.a.b = (w.g) JSON.parseObject(aVar.a, w.g.class);
            com.dothantech.c.a.c();
        } else if (i == 95 && ((w.d) JSON.parseObject(aVar.a, w.d.class)) != null && ab.a(com.dothantech.common.a.c().packageName, (String) null)) {
            w.a((Map<String, Integer>) null);
        }
    }
}
