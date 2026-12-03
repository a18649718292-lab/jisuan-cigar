package com.dothantech.common;

import android.content.Intent;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: DzLog.java */
/* JADX INFO: loaded from: classes.dex */
public class w {
    public static final String a = "w";
    protected static String c;
    protected static String d;
    private static w l;
    public final String h;
    private int j;
    private w k = l;
    public static com.dothantech.common.f b = new com.dothantech.common.f();
    private static int i = 1;
    protected static Intent e = new Intent("com.dothantech.log.client.ACTION_SEND");
    protected static Handler f = com.dothantech.view.a.a(new x());
    public static e g = null;
    private static Map<String, w> m = new HashMap();

    /* JADX INFO: compiled from: DzLog.java */
    public static class e implements Runnable {
        private boolean a;

        @Override // java.lang.Runnable
        public final void run() {
            this.a = true;
            f fVar = new f();
            String str = w.d;
            String str2 = w.c;
            w.g();
            w.e.putExtra(w.a, new a(JSON.toJSONString(fVar)));
            com.dothantech.common.a.a().sendBroadcast(w.e);
            w.g = null;
            this.a = false;
        }
    }

    public static w a(String str) {
        int i2 = i;
        String upperCase = str.toUpperCase();
        return m.containsKey(upperCase) ? m.get(upperCase) : new w(str, i2);
    }

    private w(String str, int i2) {
        this.h = str;
        this.j = i2;
        l = this;
        m.put(str.toUpperCase(), this);
    }

    public final boolean a() {
        return this.j <= 2;
    }

    public final void b(String str) {
        if (a()) {
            Log.v(this.h, str);
        }
    }

    public final void a(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        if (a()) {
            Log.v(this.h, str2);
        }
    }

    public final boolean b() {
        return this.j <= 3;
    }

    public final void c(String str) {
        if (b()) {
            Log.d(this.h, str);
        }
    }

    public final boolean c() {
        return this.j <= 4;
    }

    public final void d(String str) {
        if (c()) {
            Log.i(this.h, str);
        }
    }

    public final void b(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        if (c()) {
            Log.i(this.h, str2);
        }
    }

    public final boolean d() {
        return this.j <= 5;
    }

    public final void e(String str) {
        if (d()) {
            Log.w(this.h, str);
        }
    }

    public final void c(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        if (d()) {
            Log.w(this.h, str2);
        }
    }

    public final boolean e() {
        return this.j <= 6;
    }

    public final void f(String str) {
        if (e()) {
            Log.e(this.h, str);
        }
    }

    public final void d(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        if (e()) {
            Log.e(this.h, str2);
        }
    }

    public static void f() {
        i = com.dothantech.common.a.h() ? 2 : 4;
        for (w wVar = l; wVar != null; wVar = wVar.k) {
            if (wVar.j < 2) {
                wVar.j = i;
            }
        }
        e.addFlags(32);
        b.a(f);
    }

    protected static Map<String, Integer> g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (w wVar = l; wVar != null; wVar = wVar.k) {
            if (!linkedHashMap.containsKey(wVar.h)) {
                linkedHashMap.put(wVar.h, Integer.valueOf(wVar.j));
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: compiled from: DzLog.java */
    public static class a implements Parcelable {

        @JSONField
        public String a;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public a() {
        }

        public a(String str) {
            this.a = str;
        }

        protected a(Parcel parcel) {
            this.a = parcel.readString();
        }

        static {
            new y();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
        }
    }

    /* JADX INFO: compiled from: DzLog.java */
    public static class b {

        @JSONField
        public int a;

        b() {
        }

        b(int i) {
            this.a = i;
        }
    }

    /* JADX INFO: compiled from: DzLog.java */
    public static class f extends b {
        f() {
            super(5);
        }
    }

    /* JADX INFO: compiled from: DzLog.java */
    public static class d extends b {
        d() {
            super(95);
        }
    }

    /* JADX INFO: compiled from: DzLog.java */
    public static class c extends b {
        c() {
            super(1);
        }
    }

    /* JADX INFO: compiled from: DzLog.java */
    public static class g extends b {
        g() {
            super(91);
        }
    }

    public static void a(Map<String, Integer> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (w wVar = l; wVar != null; wVar = wVar.k) {
            if (map.containsKey(wVar.h)) {
                Object obj = map.get(wVar.h);
                int iA = i;
                if (obj != null) {
                    if (obj instanceof Integer) {
                        iA = ((Integer) obj).intValue();
                    } else if (obj instanceof u) {
                        iA = ((u) obj).a;
                    } else if (obj instanceof ab) {
                        iA = u.a(((ab) obj).a, iA);
                    } else if (obj instanceof String) {
                        iA = u.a((String) obj, iA);
                    }
                }
                wVar.j = iA;
            }
        }
    }
}
