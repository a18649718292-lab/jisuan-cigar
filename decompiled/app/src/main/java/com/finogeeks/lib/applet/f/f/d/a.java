package com.finogeeks.lib.applet.f.f.d;

import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.k;
import com.finogeeks.lib.applet.f.f.f.q;
import com.finogeeks.lib.applet.f.f.i.h;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: FileHeaderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public j a(q qVar, boolean z, int i, Charset charset, com.finogeeks.lib.applet.f.f.i.e eVar) {
        j jVar = new j();
        jVar.a(c.CENTRAL_DIRECTORY);
        jVar.f(h.a(qVar, eVar));
        jVar.c(h.a(qVar).a());
        if (qVar.o() && qVar.f() == com.finogeeks.lib.applet.f.f.f.r.e.AES) {
            jVar.a(com.finogeeks.lib.applet.f.f.f.r.d.AES_INTERNAL_ONLY);
            jVar.a(a(qVar));
            jVar.a(jVar.i() + 11);
        } else {
            jVar.a(qVar.d());
        }
        if (qVar.o()) {
            if (qVar.f() == null || qVar.f() == com.finogeeks.lib.applet.f.f.f.r.e.NONE) {
                throw new com.finogeeks.lib.applet.f.f.c.a("Encryption method has to be set when encryptFiles flag is set in zip parameters");
            }
            jVar.c(true);
            jVar.a(qVar.f());
        }
        String strA = a(qVar.k());
        jVar.a(strA);
        jVar.b(a(strA, charset));
        if (!z) {
            i = 0;
        }
        jVar.d(i);
        if (qVar.l() > 0) {
            jVar.c(com.finogeeks.lib.applet.f.f.i.g.d(qVar.l()));
        } else {
            jVar.c(com.finogeeks.lib.applet.f.f.i.g.d(System.currentTimeMillis()));
        }
        boolean zC = com.finogeeks.lib.applet.f.f.i.c.c(strA);
        jVar.b(zC);
        jVar.c(com.finogeeks.lib.applet.f.f.i.c.a(zC));
        if (qVar.u() && qVar.h() == -1) {
            jVar.d(0L);
        } else {
            jVar.d(qVar.h());
        }
        if (qVar.o() && qVar.f() == com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD) {
            jVar.b(qVar.g());
        }
        jVar.b(a(jVar.s(), qVar, charset));
        jVar.a(qVar.u());
        jVar.b(qVar.j());
        return jVar;
    }

    public k a(j jVar) {
        k kVar = new k();
        kVar.a(c.LOCAL_FILE_HEADER);
        kVar.c(jVar.o());
        kVar.a(jVar.d());
        kVar.c(jVar.m());
        kVar.d(jVar.n());
        kVar.b(jVar.k());
        kVar.a(jVar.j());
        kVar.c(jVar.s());
        kVar.a(jVar.g());
        kVar.a(jVar.b());
        kVar.b(jVar.e());
        kVar.a(jVar.c());
        kVar.b((byte[]) jVar.l().clone());
        kVar.a(jVar.q());
        kVar.a(jVar.i());
        return kVar;
    }

    private byte[] a(boolean z, q qVar, Charset charset) {
        byte[] bArr = new byte[2];
        bArr[0] = a(z, qVar);
        if (charset.equals(com.finogeeks.lib.applet.f.f.i.d.b)) {
            bArr[1] = com.finogeeks.lib.applet.f.f.i.a.b(bArr[1], 3);
        }
        return bArr;
    }

    private byte a(boolean z, q qVar) {
        byte b = z ? com.finogeeks.lib.applet.f.f.i.a.b((byte) 0, 0) : (byte) 0;
        if (com.finogeeks.lib.applet.f.f.f.r.d.DEFLATE.equals(qVar.d())) {
            if (com.finogeeks.lib.applet.f.f.f.r.c.NORMAL.equals(qVar.c())) {
                b = com.finogeeks.lib.applet.f.f.i.a.c(com.finogeeks.lib.applet.f.f.i.a.c(b, 1), 2);
            } else if (com.finogeeks.lib.applet.f.f.f.r.c.MAXIMUM.equals(qVar.c())) {
                b = com.finogeeks.lib.applet.f.f.i.a.c(com.finogeeks.lib.applet.f.f.i.a.b(b, 1), 2);
            } else if (com.finogeeks.lib.applet.f.f.f.r.c.FAST.equals(qVar.c())) {
                b = com.finogeeks.lib.applet.f.f.i.a.b(com.finogeeks.lib.applet.f.f.i.a.c(b, 1), 2);
            } else if (com.finogeeks.lib.applet.f.f.f.r.c.FASTEST.equals(qVar.c()) || com.finogeeks.lib.applet.f.f.f.r.c.ULTRA.equals(qVar.c())) {
                b = com.finogeeks.lib.applet.f.f.i.a.b(com.finogeeks.lib.applet.f.f.i.a.b(b, 1), 2);
            }
        }
        return qVar.u() ? com.finogeeks.lib.applet.f.f.i.a.b(b, 3) : b;
    }

    private String a(String str) throws com.finogeeks.lib.applet.f.f.c.a {
        if (com.finogeeks.lib.applet.f.f.i.g.a(str)) {
            return str;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("fileNameInZip is null or empty");
    }

    private com.finogeeks.lib.applet.f.f.f.a a(q qVar) throws com.finogeeks.lib.applet.f.f.c.a {
        com.finogeeks.lib.applet.f.f.f.a aVar = new com.finogeeks.lib.applet.f.f.f.a();
        if (qVar.b() != null) {
            aVar.a(qVar.b());
        }
        com.finogeeks.lib.applet.f.f.f.r.a aVarA = qVar.a();
        com.finogeeks.lib.applet.f.f.f.r.a aVar2 = com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_128;
        if (aVarA == aVar2) {
            aVar.a(aVar2);
        } else {
            com.finogeeks.lib.applet.f.f.f.r.a aVarA2 = qVar.a();
            com.finogeeks.lib.applet.f.f.f.r.a aVar3 = com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_192;
            if (aVarA2 == aVar3) {
                aVar.a(aVar3);
            } else {
                com.finogeeks.lib.applet.f.f.f.r.a aVarA3 = qVar.a();
                com.finogeeks.lib.applet.f.f.f.r.a aVar4 = com.finogeeks.lib.applet.f.f.f.r.a.KEY_STRENGTH_256;
                if (aVarA3 == aVar4) {
                    aVar.a(aVar4);
                } else {
                    throw new com.finogeeks.lib.applet.f.f.c.a("invalid AES key strength");
                }
            }
        }
        aVar.a(qVar.d());
        return aVar;
    }

    private int a(String str, Charset charset) {
        return str.getBytes(charset).length;
    }
}
