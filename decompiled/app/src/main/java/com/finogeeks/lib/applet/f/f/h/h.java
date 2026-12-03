package com.finogeeks.lib.applet.f.f.h;

import com.finogeeks.lib.applet.f.f.e.a.k;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ExtractFileTask.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends b<a> {
    private char[] f;
    private com.finogeeks.lib.applet.f.f.e.a.h g;

    /* JADX INFO: compiled from: ExtractFileTask.java */
    public static class a extends d {
        private String b;
        private j c;
        private String d;
        private List<String> e;

        public a(String str, j jVar, String str2, List<String> list, Charset charset) {
            super(charset);
            this.b = str;
            this.c = jVar;
            this.d = str2;
            this.e = list;
        }
    }

    public h(p pVar, char[] cArr, f.b bVar) {
        super(pVar, bVar);
        this.f = cArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.h.f
    public void a(a aVar, com.finogeeks.lib.applet.f.f.g.a aVar2) throws IOException {
        try {
            k kVarA = a(aVar.c, aVar.a);
            try {
                for (j jVar : a(aVar.c)) {
                    a(kVarA, jVar, aVar.b, a(aVar.d, aVar.c, jVar), aVar.e, aVar2);
                }
                if (kVarA != null) {
                    kVarA.close();
                }
                com.finogeeks.lib.applet.f.f.e.a.h hVar = this.g;
                if (hVar != null) {
                    hVar.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (kVarA != null) {
                        try {
                            kVarA.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            com.finogeeks.lib.applet.f.f.e.a.h hVar2 = this.g;
            if (hVar2 != null) {
                hVar2.close();
            }
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.h.f
    public long a(a aVar) {
        return com.finogeeks.lib.applet.f.f.d.d.a(a(aVar.c));
    }

    private List<j> a(j jVar) {
        if (!jVar.r()) {
            return Collections.singletonList(jVar);
        }
        return com.finogeeks.lib.applet.f.f.d.d.a(c().e().a(), jVar);
    }

    private k a(j jVar, Charset charset) throws IOException {
        com.finogeeks.lib.applet.f.f.e.a.h hVarA = com.finogeeks.lib.applet.f.f.i.f.a(c());
        this.g = hVarA;
        hVarA.a(jVar);
        return new k(this.g, this.f, charset);
    }

    private String a(String str, j jVar, j jVar2) {
        if (!com.finogeeks.lib.applet.f.f.i.g.a(str) || !jVar.r()) {
            return str;
        }
        String str2 = str.endsWith("/") ? "" : "/";
        return jVar2.j().replaceFirst(jVar.j(), str + str2);
    }
}
