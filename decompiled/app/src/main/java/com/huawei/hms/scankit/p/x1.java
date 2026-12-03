package com.huawei.hms.scankit.p;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x1 {
    private final byte[] a;
    private int b;
    private final String c;
    private final List d;
    private final String e;
    private Integer f;
    private Integer g;
    private Object h;
    private final int i;
    private final int j;

    public x1(byte[] bArr, String str, List list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public byte[] c() {
        return this.a;
    }

    public int a() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public x1(byte[] bArr, String str, List list, String str2, int i, int i2) {
        this.a = bArr;
        this.b = bArr == null ? 0 : bArr.length * 8;
        this.c = str;
        this.d = list;
        this.e = str2;
        this.i = i2;
        this.j = i;
    }

    public Object b() {
        return this.h;
    }

    public void a(Integer num) {
        this.g = num;
    }

    public void b(Integer num) {
        this.f = num;
    }

    public void a(int i) {
        this.b = i;
    }

    public void a(Object obj) {
        this.h = obj;
    }
}
