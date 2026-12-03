package com.finogeeks.lib.applet.f.f.h;

import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RemoveFilesFromZipTask.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends c<a> {
    private p d;
    private com.finogeeks.lib.applet.f.f.d.e e;

    /* JADX INFO: compiled from: RemoveFilesFromZipTask.java */
    public static class a extends d {
        private List<String> b;

        public a(List<String> list, Charset charset) {
            super(charset);
            this.b = list;
        }
    }

    public i(p pVar, com.finogeeks.lib.applet.f.f.d.e eVar, f.b bVar) {
        super(bVar);
        this.d = pVar;
        this.e = eVar;
    }

    private List<String> b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (com.finogeeks.lib.applet.f.f.d.d.a(this.d, str) != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.h.f
    public void a(a aVar, com.finogeeks.lib.applet.f.f.g.a aVar2) throws com.finogeeks.lib.applet.f.f.c.a {
        if (!this.d.l()) {
            List<String> listB = b(aVar.b);
            if (listB.isEmpty()) {
                return;
            }
            File fileA = a(this.d.k().getPath());
            try {
                com.finogeeks.lib.applet.f.f.e.b.h hVar = new com.finogeeks.lib.applet.f.f.e.b.h(fileA);
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.d.k(), com.finogeeks.lib.applet.f.f.f.r.f.READ.a());
                    try {
                        List<j> listA = a(this.d.e().a());
                        long jA = 0;
                        for (j jVar : listA) {
                            long jA2 = a(listA, jVar, this.d) - hVar.b();
                            if (a(jVar, listB)) {
                                a(listA, jVar, jA2);
                                if (!this.d.e().a().remove(jVar)) {
                                    throw new com.finogeeks.lib.applet.f.f.c.a("Could not remove entry from list of central directory headers");
                                }
                                jA += jA2;
                            } else {
                                jA += super.a(randomAccessFile, hVar, jA, jA2, aVar2);
                            }
                            b();
                        }
                        this.e.a(this.d, hVar, aVar.a);
                        randomAccessFile.close();
                        hVar.close();
                        a(true, this.d.k(), fileA);
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                randomAccessFile.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        try {
                            hVar.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th4.addSuppressed(th6);
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th7) {
                a(false, this.d.k(), fileA);
                throw th7;
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("This is a split archive. Zip file format does not allow updating split/spanned files");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.h.f
    public long a(a aVar) {
        return this.d.k().length();
    }

    private boolean a(j jVar, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (jVar.j().startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private void a(List<j> list, j jVar, long j) throws com.finogeeks.lib.applet.f.f.c.a {
        a(list, this.d, jVar, a(j));
        com.finogeeks.lib.applet.f.f.f.g gVarF = this.d.f();
        gVarF.b(gVarF.f() - j);
        gVarF.d(gVarF.g() - 1);
        if (gVarF.h() > 0) {
            gVarF.e(gVarF.h() - 1);
        }
        if (this.d.m()) {
            this.d.j().a(this.d.j().d() - j);
            this.d.j().e(this.d.j().g() - 1);
            this.d.i().a(this.d.i().c() - j);
        }
    }

    private long a(long j) {
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        throw new ArithmeticException("long overflow");
    }

    @Override // com.finogeeks.lib.applet.f.f.h.f
    protected com.finogeeks.lib.applet.f.f.g.a.c a() {
        return com.finogeeks.lib.applet.f.f.g.a.c.REMOVE_ENTRY;
    }
}
