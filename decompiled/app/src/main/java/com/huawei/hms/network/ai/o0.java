package com.huawei.hms.network.ai;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class o0 {
    public static final int a = 0;
    public static final int b = -127;
    public static final int c = -3;
    public static final int d = -20;
    public static final int e = 300;
    public static final int f = -200;
    public static final int g = 44;
    public static final int h = -51;
    public static final int i = 0;
    public static final int j = 15;
    public static final int k = -43;
    public static final int l = -140;
    public static final int m = -127;
    public static final int n = 0;
    public static final Double o = Double.valueOf(1.0d);
    public static final Double p = Double.valueOf(0.001d);

    public static float a(double d2, double d3, double d4, double d5) {
        double dLog = Math.log(d3 / d5) / d4;
        return (float) Math.exp((-dLog) * (d2 + ((-Math.log(d3)) / dLog)));
    }

    public static float a(float f2, float f3, float f4) {
        return (f2 - f3) / (f4 - f3);
    }

    public static float a(int i2) {
        if (i2 == 0 || i2 == Integer.MAX_VALUE) {
            return 0.0f;
        }
        return a(i2, 15.0f, 0.0f);
    }

    public static float a(LinkedHashMap<Long, C0348r> linkedHashMap) {
        if (linkedHashMap == null || linkedHashMap.size() == 0) {
            return 0.0f;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Long, C0348r>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            C0348r value = it.next().getValue();
            arrayList.add(new Pair(Long.valueOf(value.b()), Long.valueOf(value.a())));
        }
        if (arrayList.size() <= 2) {
            return arrayList.size() == 2 ? (((Long) ((Pair) arrayList.get(0)).second).longValue() + ((Long) ((Pair) arrayList.get(1)).second).longValue()) / 2.0f : ((Long) ((Pair) arrayList.get(0)).second).longValue();
        }
        long jLongValue = ((Long) ((Pair) arrayList.get(0)).first).longValue();
        long jLongValue2 = ((Long) ((Pair) arrayList.get(arrayList.size() - 1)).first).longValue();
        int i2 = (int) (jLongValue2 - jLongValue);
        float f2 = 0.0f;
        float fLongValue = 0.0f;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            float fA = a((int) (jLongValue2 - ((Long) ((Pair) arrayList.get(i3)).first).longValue()), o.doubleValue(), i2, p.doubleValue());
            fLongValue += ((Long) ((Pair) arrayList.get(i3)).second).longValue() * fA;
            f2 += fA;
        }
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return fLongValue / f2;
    }

    public static int a(int i2, int i3) {
        if (i2 == 0 || i2 == Integer.MAX_VALUE || i3 == 0 || i3 == Integer.MAX_VALUE) {
            return 0;
        }
        return i2 - i3;
    }

    public static long a(Map<Long, C0348r> map) {
        long jA = 2147483647L;
        for (C0348r c0348r : map.values()) {
            if (c0348r.a() < jA) {
                jA = c0348r.a();
            }
        }
        return jA;
    }

    public static float b(int i2) {
        if (i2 == 0 || i2 == Integer.MAX_VALUE) {
            return 0.0f;
        }
        return a(i2, -140.0f, -43.0f);
    }

    public static int b(int i2, int i3) {
        if (i2 == 0 || i2 == Integer.MAX_VALUE || i3 == 0 || i3 == Integer.MAX_VALUE) {
            return 0;
        }
        return i2 - i3;
    }

    public static float c(int i2) {
        if (i2 == 0 || i2 == Integer.MAX_VALUE) {
            return 0.0f;
        }
        return a(i2, -20.0f, -3.0f);
    }

    public static int c(int i2, int i3) {
        if (i2 == 0 || i2 == -127 || i3 == 0 || i3 == -127) {
            return 0;
        }
        return i2 - i3;
    }

    public static float d(int i2) {
        if (i2 == 0 || i2 == Integer.MAX_VALUE) {
            return 0.0f;
        }
        return a(i2, -51.0f, 44.0f);
    }

    public static float e(int i2) {
        if (i2 == 0 || i2 == Integer.MAX_VALUE) {
            return 0.0f;
        }
        return a(i2, -200.0f, 300.0f);
    }

    public static float f(int i2) {
        if (i2 == Integer.MAX_VALUE) {
            return 0.0f;
        }
        return a(i2, -127.0f, 0.0f);
    }

    public static int g(int i2) {
        return i2 == 0 ? 0 : 1;
    }

    public static float h(int i2) {
        if (i2 == -127) {
            return 0.0f;
        }
        return a(i2, -127.0f, 0.0f);
    }
}
