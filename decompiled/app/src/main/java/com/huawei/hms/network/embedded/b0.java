package com.huawei.hms.network.embedded;

import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class b0 {
    public String a;
    public String b;
    public long c;
    public long d;
    public int e;

    public b0() {
        this.c = w.a();
    }

    public b0(String str, String str2) {
        this.c = w.a();
        this.a = str;
        this.b = str2;
    }

    public b0(String str, String str2, long j) {
        w.a();
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    private long b() {
        return new Date().getTime();
    }

    public boolean a() {
        long jB = b() - this.d;
        return jB > 86400000 || jB < -86400000;
    }

    public String toString() {
        return "Address{domain='" + this.a + "', ip=" + this.b + ", ttl=" + this.c + ", createTime=" + this.d + ", source=" + t.m().a(this.e) + '}';
    }
}
