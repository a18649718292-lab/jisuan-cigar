package com.finogeeks.lib.applet.p012rest.cookiejar.persistence;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: SharedPrefsCookiePersistor.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements a {
    private final Context a;

    public b(Context context) {
        this.a = context.getApplicationContext();
    }

    private SharedPreferences b(String str) {
        return this.a.getSharedPreferences("CookiePersistence_" + str, 0);
    }

    private void c(String str) {
        SharedPreferences sharedPreferencesB = b();
        String string = sharedPreferencesB.getString("names", "");
        String str2 = str + " ";
        if (string.contains(str2)) {
            sharedPreferencesB.edit().putString("names", string.replace(str2, "")).commit();
        }
    }

    public void a(String str) {
        b(str).edit().clear().commit();
        c(str);
    }

    private SharedPreferences b() {
        return this.a.getSharedPreferences("CookiePersistenceNames", 0);
    }

    public void a() {
        SharedPreferences sharedPreferencesB = b();
        for (String str : sharedPreferencesB.getString("names", "").split(" ")) {
            b(str).edit().clear().commit();
        }
        sharedPreferencesB.edit().clear().commit();
    }
}
