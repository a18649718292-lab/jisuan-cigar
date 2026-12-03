package com.finogeeks.lib.applet.f.c.i0.i;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final com.finogeeks.lib.applet.f.d.f d = com.finogeeks.lib.applet.f.d.f.c(":");
    public static final com.finogeeks.lib.applet.f.d.f e = com.finogeeks.lib.applet.f.d.f.c(":status");
    public static final com.finogeeks.lib.applet.f.d.f f = com.finogeeks.lib.applet.f.d.f.c(":method");
    public static final com.finogeeks.lib.applet.f.d.f g = com.finogeeks.lib.applet.f.d.f.c(":path");
    public static final com.finogeeks.lib.applet.f.d.f h = com.finogeeks.lib.applet.f.d.f.c(":scheme");
    public static final com.finogeeks.lib.applet.f.d.f i = com.finogeeks.lib.applet.f.d.f.c(":authority");
    public final com.finogeeks.lib.applet.f.d.f a;
    public final com.finogeeks.lib.applet.f.d.f b;
    final int c;

    public c(String str, String str2) {
        this(com.finogeeks.lib.applet.f.d.f.c(str), com.finogeeks.lib.applet.f.d.f.c(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a.equals(cVar.a) && this.b.equals(cVar.b);
    }

    public int hashCode() {
        return ((this.a.hashCode() + 527) * 31) + this.b.hashCode();
    }

    public String toString() {
        return com.finogeeks.lib.applet.f.c.i0.c.a("%s: %s", this.a.h(), this.b.h());
    }

    public c(com.finogeeks.lib.applet.f.d.f fVar, String str) {
        this(fVar, com.finogeeks.lib.applet.f.d.f.c(str));
    }

    public c(com.finogeeks.lib.applet.f.d.f fVar, com.finogeeks.lib.applet.f.d.f fVar2) {
        this.a = fVar;
        this.b = fVar2;
        this.c = fVar.e() + 32 + fVar2.e();
    }
}
