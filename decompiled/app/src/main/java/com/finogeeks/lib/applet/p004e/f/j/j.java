package com.finogeeks.lib.applet.p004e.f.j;

import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: MimeMatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class j<T> {
    private final ArrayList<j<T>.a> a = new ArrayList<>();

    public void a(String str, T t) {
        this.a.add(new a(this, str, t));
    }

    @Nullable
    public T a(String str) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            j<T>.a aVar = this.a.get(i);
            if (aVar.a(str)) {
                return aVar.a();
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: MimeMatcher.java */
    private class a {
        private final boolean a;
        private final String b;
        private final T c;

        public a(j jVar, String str, T t) {
            if (str.endsWith("*")) {
                this.a = true;
                this.b = str.substring(0, str.length() - 1);
            } else {
                this.a = false;
                this.b = str;
            }
            if (!this.b.contains("*")) {
                this.c = t;
            } else {
                throw new IllegalArgumentException("Multiple wildcards present in rule expression " + str);
            }
        }

        public boolean a(String str) {
            if (str.startsWith(this.b)) {
                return this.a || str.length() == this.b.length();
            }
            return false;
        }

        public T a() {
            return this.c;
        }
    }
}
