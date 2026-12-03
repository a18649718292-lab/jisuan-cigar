package com.dothantech.c;

import com.alibaba.fastjson.JSON;
import com.dothantech.common.r;

/* JADX INFO: compiled from: LogManager.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements Runnable {
    b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        String jSONString;
        synchronized (com.dothantech.common.a.c) {
            a.a = null;
            jSONString = JSON.toJSONString(a.b);
        }
        r.b(r.b(com.dothantech.common.a.a(true)) + "Log.bin", jSONString);
    }
}
