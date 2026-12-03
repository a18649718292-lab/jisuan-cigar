package com.huawei.hms.network.ai;

/* JADX INFO: loaded from: classes2.dex */
public class u {
    public boolean a;
    public s b;
    public t c;

    public static class b {
        public static final u a = new u();
    }

    public u() {
        this.a = false;
    }

    public static u c() {
        return b.a;
    }

    public int a() {
        if (this.a) {
            return this.b.d();
        }
        return -1;
    }

    public void b() {
        if (this.a) {
            d.c().a(com.huawei.hms.network.ai.b.e, this.c);
            h.d().a(com.huawei.hms.network.ai.b.e, this.b);
        }
    }
}
