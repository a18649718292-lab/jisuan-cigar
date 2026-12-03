package com.dothantech.common;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: DzSharedPreferences.java */
/* JADX INFO: loaded from: classes.dex */
public interface aa {
    com.dothantech.data.i a(int i);

    boolean a();

    boolean b();

    boolean c();

    int d();

    /* JADX INFO: compiled from: DzSharedPreferences.java */
    public static class a {
        private static SharedPreferences a;
        private static a b;

        private a(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("Config", 0);
            a = sharedPreferences;
            sharedPreferences.edit();
        }

        public static a a(Context context) {
            if (b == null) {
                b = new a(context);
            }
            return b;
        }
    }
}
