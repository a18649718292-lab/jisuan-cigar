package com.huawei.hms.network.ai;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b0 {
    public boolean a;
    public z b;
    public a0 c;

    public static class b {
        public static final b0 a = new b0();
    }

    public b0() {
        this.a = false;
    }

    public static b0 c() {
        return b.a;
    }

    public Map<String, Integer> a(int i, Map<String, String> map) {
        if (this.a) {
            return this.b.a(i, map);
        }
        return null;
    }

    public boolean a() {
        if (this.a) {
            return this.b.d();
        }
        return false;
    }

    public void b() {
        if (this.a) {
            d.c().a(com.huawei.hms.network.ai.b.f, this.c);
            h.d().a(com.huawei.hms.network.ai.b.f, this.b);
        }
    }
}
