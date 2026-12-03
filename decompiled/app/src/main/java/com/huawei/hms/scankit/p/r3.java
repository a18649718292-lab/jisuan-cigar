package com.huawei.hms.scankit.p;

import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r3 {
    public static boolean a = true;
    public static boolean b = false;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;
    public static boolean f = true;
    public static boolean g = false;
    public static boolean h = false;
    public static float i = -1.0f;
    public static int j = 0;
    public static int k = 0;
    public static boolean l = false;
    public static boolean m = false;
    public static boolean n = false;
    public static boolean o = false;
    public static boolean p = false;
    public static boolean q = false;
    public static boolean r = false;
    public static boolean s = false;
    public static boolean t = false;
    public static boolean u = false;
    public static boolean v = false;
    public static boolean[] w = new boolean[8];
    public static Stack x = new Stack();
    public static boolean y = true;
    public static float[] z = new float[4];
    public static int A = 0;
    public static boolean B = false;

    public static void a(x6 x6Var) {
        a();
        boolean z2 = x6Var.e;
        c = z2;
        y = x6Var.g;
        if (!z2) {
            a(x6Var.f);
        } else {
            a(1);
        }
    }

    public static void a() {
        h = false;
        i = -1.0f;
        j = 0;
        q = false;
        r = false;
        s = false;
        u = false;
        n = false;
        o = false;
        p = false;
        t = false;
        w = new boolean[8];
        x = new Stack();
        y = true;
        e = false;
        d = false;
    }

    public static void a(int i2) {
        if (i2 % 2 == 1) {
            q = true;
        }
        if (i2 % 3 == 2) {
            r = true;
        }
        if (i2 % 5 == 4) {
            s = true;
        }
    }
}
