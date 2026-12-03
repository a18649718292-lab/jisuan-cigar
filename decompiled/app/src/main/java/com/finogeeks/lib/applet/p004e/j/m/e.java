package com.finogeeks.lib.applet.p004e.j.m;

import java.util.ArrayList;

/* JADX INFO: compiled from: LightHttpMessage.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    public final ArrayList<String> a = new ArrayList<>();
    public final ArrayList<String> b = new ArrayList<>();

    public void a(String str, String str2) {
        this.a.add(str);
        this.b.add(str2);
    }

    public String a(String str) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(this.a.get(i))) {
                return this.b.get(i);
            }
        }
        return null;
    }

    public void a() {
        this.a.clear();
        this.b.clear();
    }
}
