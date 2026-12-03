package com.finogeeks.lib.applet.f.f.h;

import com.finogeeks.lib.applet.f.f.e.b.k;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import com.finogeeks.lib.applet.f.f.f.q;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: AbstractAddFileToZipTask.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> extends f<T> {
    private p d;
    private char[] e;
    private com.finogeeks.lib.applet.f.f.d.e f;
    private byte[] g;
    private int h;

    a(p pVar, char[] cArr, com.finogeeks.lib.applet.f.f.d.e eVar, f.b bVar) {
        super(bVar);
        this.g = new byte[4096];
        this.h = -1;
        this.d = pVar;
        this.e = cArr;
        this.f = eVar;
    }

    private boolean b(q qVar) {
        return q.a.INCLUDE_LINK_ONLY.equals(qVar.n()) || q.a.INCLUDE_LINK_AND_LINKED_FILE.equals(qVar.n());
    }

    void a(List<File> list, com.finogeeks.lib.applet.f.f.g.a aVar, q qVar, Charset charset) throws IOException {
        com.finogeeks.lib.applet.f.f.i.c.a(list, qVar.n());
        List<File> listA = a(list, qVar, aVar, charset);
        com.finogeeks.lib.applet.f.f.e.b.h hVar = new com.finogeeks.lib.applet.f.f.e.b.h(this.d.k(), this.d.h());
        try {
            k kVarA = a(hVar, charset);
            try {
                for (File file : listA) {
                    b();
                    q qVarA = a(qVar, file, aVar);
                    aVar.a(file.getAbsolutePath());
                    if (com.finogeeks.lib.applet.f.f.i.c.g(file) && b(qVarA)) {
                        a(file, kVarA, qVarA, hVar);
                        if (q.a.INCLUDE_LINK_ONLY.equals(qVarA.n())) {
                        }
                    }
                    a(file, kVarA, qVarA, hVar, aVar);
                }
                if (kVarA != null) {
                    kVarA.close();
                }
                hVar.close();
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
            try {
                throw th4;
            } catch (Throwable th5) {
                try {
                    hVar.close();
                } catch (Throwable th6) {
                    th4.addSuppressed(th6);
                }
                throw th5;
            }
        }
    }

    protected p c() {
        return this.d;
    }

    private void a(File file, k kVar, q qVar, com.finogeeks.lib.applet.f.f.e.b.h hVar) throws IOException {
        q qVar2 = new q(qVar);
        qVar2.a(a(qVar.k(), file.getName()));
        qVar2.a(false);
        qVar2.a(com.finogeeks.lib.applet.f.f.f.r.d.STORE);
        kVar.a(qVar2);
        kVar.write(com.finogeeks.lib.applet.f.f.i.c.h(file).getBytes());
        a(kVar, hVar, file, true);
    }

    private void a(File file, k kVar, q qVar, com.finogeeks.lib.applet.f.f.e.b.h hVar, com.finogeeks.lib.applet.f.f.g.a aVar) throws IOException {
        kVar.a(qVar);
        if (file.exists() && !file.isDirectory()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i = fileInputStream.read(this.g);
                    this.h = i;
                    if (i == -1) {
                        break;
                    }
                    kVar.write(this.g, 0, i);
                    aVar.b(this.h);
                    b();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
            fileInputStream.close();
        }
        a(kVar, hVar, file, false);
    }

    private void a(k kVar, com.finogeeks.lib.applet.f.f.e.b.h hVar, File file, boolean z) throws IOException {
        j jVarA = kVar.a();
        byte[] bArrD = com.finogeeks.lib.applet.f.f.i.c.d(file);
        if (!z) {
            bArrD[3] = com.finogeeks.lib.applet.f.f.i.a.c(bArrD[3], 5);
        }
        jVarA.c(bArrD);
        a(jVarA, hVar);
    }

    long a(List<File> list, q qVar) throws com.finogeeks.lib.applet.f.f.c.a {
        long length;
        long length2 = 0;
        for (File file : list) {
            if (file.exists()) {
                if (qVar.o() && qVar.f() == com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD) {
                    length = file.length() * 2;
                } else {
                    length = file.length();
                }
                length2 += length;
                j jVarA = com.finogeeks.lib.applet.f.f.d.d.a(c(), com.finogeeks.lib.applet.f.f.i.c.a(file, qVar));
                if (jVarA != null) {
                    length2 += c().k().length() - jVarA.c();
                }
            }
        }
        return length2;
    }

    k a(com.finogeeks.lib.applet.f.f.e.b.h hVar, Charset charset) throws IOException {
        if (this.d.k().exists()) {
            hVar.a(com.finogeeks.lib.applet.f.f.d.d.a(this.d));
        }
        return new k(hVar, this.e, charset, this.d);
    }

    void a(q qVar) throws com.finogeeks.lib.applet.f.f.c.a {
        if (qVar != null) {
            if (qVar.d() != com.finogeeks.lib.applet.f.f.f.r.d.STORE && qVar.d() != com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE) {
                throw new com.finogeeks.lib.applet.f.f.c.a("unsupported compression type");
            }
            if (qVar.o()) {
                if (qVar.f() != com.finogeeks.lib.applet.f.f.f.r.e.NONE) {
                    char[] cArr = this.e;
                    if (cArr == null || cArr.length <= 0) {
                        throw new com.finogeeks.lib.applet.f.f.c.a("input password is empty or null");
                    }
                    return;
                }
                throw new com.finogeeks.lib.applet.f.f.c.a("Encryption method has to be set, when encrypt files flag is set");
            }
            qVar.a(com.finogeeks.lib.applet.f.f.f.r.e.NONE);
            return;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("cannot validate zip parameters");
    }

    void a(j jVar, com.finogeeks.lib.applet.f.f.e.b.h hVar) throws IOException {
        this.f.a(jVar, c(), hVar);
    }

    private q a(q qVar, File file, com.finogeeks.lib.applet.f.f.g.a aVar) {
        q qVar2 = new q(qVar);
        qVar2.c(com.finogeeks.lib.applet.f.f.i.g.d(file.lastModified()));
        if (file.isDirectory()) {
            qVar2.b(0L);
        } else {
            qVar2.b(file.length());
        }
        qVar2.b(false);
        qVar2.c(file.lastModified());
        if (!com.finogeeks.lib.applet.f.f.i.g.a(qVar.k())) {
            qVar2.a(com.finogeeks.lib.applet.f.f.i.c.a(file, qVar));
        }
        if (file.isDirectory()) {
            qVar2.a(com.finogeeks.lib.applet.f.f.f.r.d.STORE);
            qVar2.a(com.finogeeks.lib.applet.f.f.f.r.e.NONE);
            qVar2.a(false);
        } else {
            if (qVar2.o() && qVar2.f() == com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD) {
                aVar.a(com.finogeeks.lib.applet.f.f.g.a.c.CALCULATE_CRC);
                qVar2.a(com.finogeeks.lib.applet.f.f.i.b.a(file, aVar));
                aVar.a(com.finogeeks.lib.applet.f.f.g.a.c.ADD_ENTRY);
            }
            if (file.length() == 0) {
                qVar2.a(com.finogeeks.lib.applet.f.f.f.r.d.STORE);
            }
        }
        return qVar2;
    }

    private List<File> a(List<File> list, q qVar, com.finogeeks.lib.applet.f.f.g.a aVar, Charset charset) throws com.finogeeks.lib.applet.f.f.c.a {
        ArrayList arrayList = new ArrayList(list);
        if (!this.d.k().exists()) {
            return arrayList;
        }
        for (File file : list) {
            j jVarA = com.finogeeks.lib.applet.f.f.d.d.a(this.d, com.finogeeks.lib.applet.f.f.i.c.a(file, qVar));
            if (jVarA != null) {
                if (qVar.q()) {
                    aVar.a(com.finogeeks.lib.applet.f.f.g.a.c.REMOVE_ENTRY);
                    a(jVarA, aVar, charset);
                    b();
                    aVar.a(com.finogeeks.lib.applet.f.f.g.a.c.ADD_ENTRY);
                } else {
                    arrayList.remove(file);
                }
            }
        }
        return arrayList;
    }

    void a(j jVar, com.finogeeks.lib.applet.f.f.g.a aVar, Charset charset) throws com.finogeeks.lib.applet.f.f.c.a {
        new i(this.d, this.f, new f.b(null, false, aVar)).b(new i.a(Collections.singletonList(jVar.j()), charset));
    }

    private String a(String str, String str2) {
        if (!str.contains("/")) {
            return str2;
        }
        return str.substring(0, str.lastIndexOf("/") + 1) + str2;
    }

    @Override // com.finogeeks.lib.applet.f.f.h.f
    protected com.finogeeks.lib.applet.f.f.g.a.c a() {
        return com.finogeeks.lib.applet.f.f.g.a.c.ADD_ENTRY;
    }
}
