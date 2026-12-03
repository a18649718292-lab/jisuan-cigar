package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 {
    public static final s0 a = new a();

    public class a extends s0 {
    }

    public class b implements c {
        public b() {
        }

        @Override // com.huawei.hms.network.embedded.s0.c
        public s0 a(f0 f0Var) {
            return s0.this;
        }
    }

    public interface c {
        s0 a(f0 f0Var);
    }

    public static c a(s0 s0Var) {
        return s0Var.new b();
    }

    public void a() {
    }

    public void a(m0 m0Var) {
    }

    public void a(Exception exc) {
    }
}
