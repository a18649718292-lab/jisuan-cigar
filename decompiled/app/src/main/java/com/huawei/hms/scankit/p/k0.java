package com.huawei.hms.scankit.p;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public class k0 {
    private int a;
    private Rect b;

    public k0(int i, Rect rect) {
        this.a = i;
        this.b = new Rect(rect);
    }

    public int a() {
        return this.a;
    }

    public Rect b() {
        return this.b;
    }

    public static class a {
        public Rect a;
        public int b;

        public a(Rect rect, int i) {
            this.a = rect;
            this.b = i;
        }
    }
}
