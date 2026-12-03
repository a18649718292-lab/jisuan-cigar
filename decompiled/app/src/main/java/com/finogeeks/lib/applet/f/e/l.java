package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes.dex */
public final class l<T> {
    private final c0 a;

    @Nullable
    private final T b;

    @Nullable
    private final d0 c;

    private l(c0 c0Var, @Nullable T t, @Nullable d0 d0Var) {
        this.a = c0Var;
        this.b = t;
        this.c = d0Var;
    }

    public static <T> l<T> a(@Nullable T t, c0 c0Var) {
        o.a(c0Var, "rawResponse == null");
        if (c0Var.s()) {
            return new l<>(c0Var, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public int b() {
        return this.a.d();
    }

    @Nullable
    public d0 c() {
        return this.c;
    }

    public boolean d() {
        return this.a.s();
    }

    public String toString() {
        return this.a.toString();
    }

    public static <T> l<T> a(d0 d0Var, c0 c0Var) {
        o.a(d0Var, "body == null");
        o.a(c0Var, "rawResponse == null");
        if (!c0Var.s()) {
            return new l<>(c0Var, null, d0Var);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    @Nullable
    public T a() {
        return this.b;
    }
}
