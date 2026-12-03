package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d8 implements Runnable {
    public final String a;

    public d8(String str, Object... objArr) {
        this.a = f8.a(str, objArr);
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
