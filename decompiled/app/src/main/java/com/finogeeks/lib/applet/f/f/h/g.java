package com.finogeeks.lib.applet.f.f.h;

import android.text.TextUtils;
import com.finogeeks.lib.applet.f.f.e.a.k;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ExtractAllFilesTask.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends b<a> {
    private char[] f;
    private com.finogeeks.lib.applet.f.f.e.a.h g;

    /* JADX INFO: compiled from: ExtractAllFilesTask.java */
    public static class a extends d {
        private String b;
        private List<String> c;
        private List<String> d;

        public a(String str, List<String> list, List<String> list2, Charset charset) {
            super(charset);
            this.b = str;
            this.c = list;
            this.d = list2;
        }
    }

    public g(p pVar, char[] cArr, f.b bVar) {
        super(pVar, bVar);
        this.f = cArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.h.f
    public void a(a aVar, com.finogeeks.lib.applet.f.f.g.a aVar2) throws IOException {
        try {
            k kVarA = a(aVar.a);
            try {
                for (j jVar : c().e().a()) {
                    if (!jVar.j().startsWith("__MACOSX")) {
                        if (aVar.c != null) {
                            Iterator it = aVar.c.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str = (String) it.next();
                                    if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(jVar.j())) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.g.a(jVar);
                        a(kVarA, jVar, aVar.b, null, aVar.d, aVar2);
                        b();
                        break;
                    }
                    aVar2.b(jVar.n());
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
        return com.finogeeks.lib.applet.f.f.d.d.a(c().e().a());
    }

    private k a(Charset charset) throws IOException {
        this.g = com.finogeeks.lib.applet.f.f.i.f.a(c());
        j jVarA = a(c());
        if (jVarA != null) {
            this.g.a(jVarA);
        }
        return new k(this.g, this.f, charset);
    }

    private j a(p pVar) {
        if (pVar.e() == null || pVar.e().a() == null || pVar.e().a().size() == 0) {
            return null;
        }
        return pVar.e().a().get(0);
    }
}
