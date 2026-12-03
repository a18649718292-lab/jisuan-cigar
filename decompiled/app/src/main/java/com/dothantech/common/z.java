package com.dothantech.common;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: DzPrefConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class z {
    private static z a;
    private SharedPreferences b;

    private z(String str) {
        this.b = a.a().getSharedPreferences(str, 0);
    }

    private z() {
        this("DzPrefConfig");
    }

    public static z a() {
        if (a == null) {
            synchronized (z.class) {
                if (a == null) {
                    a = new z();
                }
            }
        }
        return a;
    }

    public final String a(String str, String str2) {
        return this.b.getString(str, str2);
    }
}
