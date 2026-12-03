package com.finogeeks.lib.applet.f.f.i;

import com.finogeeks.lib.applet.f.f.e.a.m;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.File;
import java.nio.file.Path;

/* JADX INFO: compiled from: UnzipUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    public static void a(j jVar, File file) {
        try {
            Path path = file.toPath();
            c.c(path, jVar.v());
            c.a(path, jVar.m());
        } catch (NoSuchMethodError unused) {
            c.a(file, jVar.m());
        }
    }

    public static com.finogeeks.lib.applet.f.f.e.a.h a(p pVar) {
        if (pVar.k().getName().endsWith(".zip.001")) {
            return new com.finogeeks.lib.applet.f.f.e.a.f(pVar.k(), true, pVar.f().c());
        }
        return new m(pVar.k(), pVar.l(), pVar.f().c());
    }
}
