package com.huawei.hms.network.embedded;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class x4 implements y4 {
    public int a;
    public int b;
    public long c;
    public long d;
    public String e;

    public x4() {
        this.e = "unknown";
        this.a = -1;
        this.d = System.currentTimeMillis();
    }

    public x4(int i) {
        this.e = "unknown";
        this.a = i;
        this.d = System.currentTimeMillis();
    }

    @Override // com.huawei.hms.network.embedded.y4
    public String a() {
        return this.e;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(long j) {
        this.c = j;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e = str;
    }

    @Override // com.huawei.hms.network.embedded.y4
    public long b() {
        return this.d;
    }

    public void b(int i) {
        this.b = i;
    }

    @Override // com.huawei.hms.network.embedded.y4
    public int c() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.y4
    public int d() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.y4
    public long e() {
        return this.c;
    }

    public String toString() {
        return "DetectImpl{detectType=" + this.a + ", statusCode=" + this.b + ", totalTime=" + this.c + ", detectStartTime=" + this.d + ", domain=" + this.e + '}';
    }
}
