package com.umeng.analytics.pro;

/* JADX INFO: compiled from: TProtocolException.java */
/* JADX INFO: loaded from: classes2.dex */
public class dh extends cn {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    private static final long h = 1;
    protected int g;

    public dh() {
        this.g = 0;
    }

    public dh(int i) {
        this.g = i;
    }

    public dh(int i, String str) {
        super(str);
        this.g = i;
    }

    public dh(String str) {
        super(str);
        this.g = 0;
    }

    public dh(int i, Throwable th) {
        super(th);
        this.g = i;
    }

    public dh(Throwable th) {
        super(th);
        this.g = 0;
    }

    public dh(String str, Throwable th) {
        super(str, th);
        this.g = 0;
    }

    public dh(int i, String str, Throwable th) {
        super(str, th);
        this.g = i;
    }

    public int a() {
        return this.g;
    }
}
