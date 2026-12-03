package com.dothantech.c;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.dothantech.common.r;
import com.dothantech.common.w;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: LogManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    protected static Runnable a;
    public static w.g b;
    private final byte[][] c;
    private final int d;
    private final int e;

    public static void b() {
        synchronized (com.dothantech.common.a.c) {
            Runnable runnable = a;
            if (runnable != null) {
                runnable.run();
                a = null;
            }
        }
    }

    public static void c() {
        synchronized (com.dothantech.common.a.c) {
            if (a == null) {
                a = new b();
                com.dothantech.view.a.a().postDelayed(a, 100L);
            }
        }
    }

    public static void a() {
        w.g gVar;
        try {
            gVar = (w.g) JSON.parseObject(r.e(r.b(com.dothantech.common.a.a(true)) + "Log.bin"), new c(), new Feature[0]);
        } catch (Exception e) {
            e.printStackTrace();
            gVar = null;
        }
        synchronized (com.dothantech.common.a.c) {
            b = gVar;
        }
    }

    public a(int i, int i2) {
        this.c = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.d = i;
        this.e = i2;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.d;
    }

    public byte a(int i, int i2) {
        return this.c[i2][i];
    }

    public byte[][] f() {
        return this.c;
    }

    public void a(int i, int i2, int i3) {
        this.c[i2][i] = (byte) i3;
    }

    public void a(int i, int i2, boolean z) {
        this.c[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public void a(byte b2) {
        for (byte[] bArr : this.c) {
            Arrays.fill(bArr, (byte) -1);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.d * 2 * this.e) + 2);
        for (int i = 0; i < this.e; i++) {
            byte[] bArr = this.c[i];
            for (int i2 = 0; i2 < this.d; i2++) {
                byte b2 = bArr[i2];
                if (b2 == 0) {
                    sb.append(" 0");
                } else if (b2 == 1) {
                    sb.append(" 1");
                } else {
                    sb.append("  ");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
