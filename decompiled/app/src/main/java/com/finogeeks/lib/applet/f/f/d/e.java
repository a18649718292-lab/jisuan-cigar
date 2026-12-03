package com.finogeeks.lib.applet.f.f.d;

import com.finogeeks.lib.applet.f.f.e.b.h;
import com.finogeeks.lib.applet.f.f.f.i;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.k;
import com.finogeeks.lib.applet.f.f.f.l;
import com.finogeeks.lib.applet.f.f.f.m;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: HeaderWriter.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private com.finogeeks.lib.applet.f.f.i.e a = new com.finogeeks.lib.applet.f.f.i.e();
    private byte[] b = new byte[8];
    private byte[] c = new byte[4];

    private boolean b(OutputStream outputStream) {
        if (outputStream instanceof h) {
            return ((h) outputStream).d();
        }
        if (outputStream instanceof com.finogeeks.lib.applet.f.f.e.b.d) {
            return ((com.finogeeks.lib.applet.f.f.e.b.d) outputStream).q();
        }
        return false;
    }

    public void a(p pVar, k kVar, OutputStream outputStream, Charset charset) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.a.a((OutputStream) byteArrayOutputStream, (int) kVar.a().a());
            this.a.b(byteArrayOutputStream, kVar.o());
            byteArrayOutputStream.write(kVar.l());
            this.a.b(byteArrayOutputStream, kVar.d().a());
            this.a.a(this.b, 0, kVar.m());
            byteArrayOutputStream.write(this.b, 0, 4);
            this.a.a(this.b, 0, kVar.e());
            byteArrayOutputStream.write(this.b, 0, 4);
            boolean z = kVar.c() >= 4294967295L || kVar.n() >= 4294967295L;
            if (z) {
                this.a.a(this.b, 0, 4294967295L);
                byteArrayOutputStream.write(this.b, 0, 4);
                byteArrayOutputStream.write(this.b, 0, 4);
                pVar.b(true);
                kVar.e(true);
            } else {
                this.a.a(this.b, 0, kVar.c());
                byteArrayOutputStream.write(this.b, 0, 4);
                this.a.a(this.b, 0, kVar.n());
                byteArrayOutputStream.write(this.b, 0, 4);
                kVar.e(false);
            }
            byte[] bytes = new byte[0];
            if (com.finogeeks.lib.applet.f.f.i.g.a(kVar.j())) {
                bytes = kVar.j().getBytes(charset);
            }
            this.a.b(byteArrayOutputStream, bytes.length);
            int i = z ? 20 : 0;
            if (kVar.b() != null) {
                i += 11;
            }
            this.a.b(byteArrayOutputStream, i);
            if (bytes.length > 0) {
                byteArrayOutputStream.write(bytes);
            }
            if (z) {
                this.a.b(byteArrayOutputStream, (int) c.ZIP64_EXTRA_FIELD_SIGNATURE.a());
                this.a.b(byteArrayOutputStream, 16);
                this.a.a(byteArrayOutputStream, kVar.n());
                this.a.a(byteArrayOutputStream, kVar.c());
            }
            if (kVar.b() != null) {
                com.finogeeks.lib.applet.f.f.f.a aVarB = kVar.b();
                this.a.b(byteArrayOutputStream, (int) aVarB.a().a());
                this.a.b(byteArrayOutputStream, aVarB.e());
                this.a.b(byteArrayOutputStream, aVarB.c().a());
                byteArrayOutputStream.write(aVarB.f().getBytes());
                byteArrayOutputStream.write(new byte[]{(byte) aVarB.b().c()});
                this.a.b(byteArrayOutputStream, aVarB.d().a());
            }
            outputStream.write(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public void a(k kVar, OutputStream outputStream) throws IOException {
        if (kVar != null && outputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                this.a.a((OutputStream) byteArrayOutputStream, (int) c.EXTRA_DATA_RECORD.a());
                this.a.a(this.b, 0, kVar.e());
                byteArrayOutputStream.write(this.b, 0, 4);
                if (kVar.u()) {
                    this.a.a(byteArrayOutputStream, kVar.c());
                    this.a.a(byteArrayOutputStream, kVar.n());
                } else {
                    this.a.a(this.b, 0, kVar.c());
                    byteArrayOutputStream.write(this.b, 0, 4);
                    this.a.a(this.b, 0, kVar.n());
                    byteArrayOutputStream.write(this.b, 0, 4);
                }
                outputStream.write(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.close();
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("input parameters is null, cannot write extended local header");
    }

    public void a(p pVar, OutputStream outputStream, Charset charset) throws IOException {
        if (pVar != null && outputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                a(pVar, outputStream);
                long jA = a(pVar);
                a(pVar, byteArrayOutputStream, this.a, charset);
                int size = byteArrayOutputStream.size();
                if (pVar.m() || jA >= 4294967295L || pVar.e().a().size() >= 65535) {
                    if (pVar.j() == null) {
                        pVar.a(new m());
                    }
                    if (pVar.i() == null) {
                        pVar.a(new l());
                    }
                    pVar.i().a(((long) size) + jA);
                    if (b(outputStream)) {
                        int iA = a(outputStream);
                        pVar.i().a(iA);
                        pVar.i().b(iA + 1);
                    } else {
                        pVar.i().a(0);
                        pVar.i().b(1);
                    }
                    m mVarA = a(pVar, size, jA);
                    pVar.a(mVarA);
                    a(mVarA, byteArrayOutputStream, this.a);
                    a(pVar.i(), byteArrayOutputStream, this.a);
                }
                a(pVar, size, jA, byteArrayOutputStream, this.a, charset);
                a(pVar, outputStream, byteArrayOutputStream.toByteArray(), charset);
                byteArrayOutputStream.close();
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("input parameters is null, cannot finalize zip file");
    }

    public void a(j jVar, p pVar, h hVar) throws IOException {
        h hVar2;
        boolean z;
        String str;
        if (jVar != null && pVar != null) {
            if (jVar.u() != hVar.a()) {
                String parent = pVar.k().getParent();
                String strB = com.finogeeks.lib.applet.f.f.i.c.b(pVar.k().getName());
                String str2 = parent + System.getProperty("file.separator");
                z = true;
                if (jVar.u() < 9) {
                    str = str2 + strB + ".z0" + (jVar.u() + 1);
                } else {
                    str = str2 + strB + ".z" + (jVar.u() + 1);
                }
                hVar2 = new h(new File(str));
            } else {
                hVar2 = hVar;
                z = false;
            }
            long jB = hVar2.b();
            hVar2.a(jVar.x() + 14);
            this.a.a(this.b, 0, jVar.e());
            hVar2.write(this.b, 0, 4);
            a(hVar2, jVar);
            if (z) {
                hVar2.close();
                return;
            } else {
                hVar.a(jB);
                return;
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("invalid input parameters, cannot update local file header");
    }

    private void a(h hVar, j jVar) throws IOException {
        if (jVar.n() >= 4294967295L) {
            this.a.a(this.b, 0, 4294967295L);
            hVar.write(this.b, 0, 4);
            hVar.write(this.b, 0, 4);
            int iK = jVar.k() + 8;
            if (hVar.c(iK) == iK) {
                this.a.a(hVar, jVar.n());
                this.a.a(hVar, jVar.c());
                return;
            } else {
                throw new com.finogeeks.lib.applet.f.f.c.a("Unable to skip " + iK + " bytes to update LFH");
            }
        }
        this.a.a(this.b, 0, jVar.c());
        hVar.write(this.b, 0, 4);
        this.a.a(this.b, 0, jVar.n());
        hVar.write(this.b, 0, 4);
    }

    private int a(OutputStream outputStream) {
        if (outputStream instanceof h) {
            return ((h) outputStream).a();
        }
        return ((com.finogeeks.lib.applet.f.f.e.b.d) outputStream).a();
    }

    private void a(p pVar, OutputStream outputStream, byte[] bArr, Charset charset) throws IOException {
        if (bArr != null) {
            if ((outputStream instanceof com.finogeeks.lib.applet.f.f.e.b.d) && ((com.finogeeks.lib.applet.f.f.e.b.d) outputStream).a(bArr.length)) {
                a(pVar, outputStream, charset);
                return;
            } else {
                outputStream.write(bArr);
                return;
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("invalid buff to write as zip headers");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(p pVar, OutputStream outputStream) {
        int iA;
        if (outputStream instanceof com.finogeeks.lib.applet.f.f.e.b.g) {
            com.finogeeks.lib.applet.f.f.e.b.g gVar = (com.finogeeks.lib.applet.f.f.e.b.g) outputStream;
            pVar.f().b(gVar.b());
            iA = gVar.a();
        } else {
            iA = 0;
        }
        if (pVar.m()) {
            if (pVar.j() == null) {
                pVar.a(new m());
            }
            if (pVar.i() == null) {
                pVar.a(new l());
            }
            pVar.j().a(pVar.f().f());
            pVar.i().a(iA);
            pVar.i().b(iA + 1);
        }
        pVar.f().a(iA);
        pVar.f().b(iA);
    }

    private void a(p pVar, ByteArrayOutputStream byteArrayOutputStream, com.finogeeks.lib.applet.f.f.i.e eVar, Charset charset) throws com.finogeeks.lib.applet.f.f.c.a {
        if (pVar.e() == null || pVar.e().a() == null || pVar.e().a().size() <= 0) {
            return;
        }
        Iterator<j> it = pVar.e().a().iterator();
        while (it.hasNext()) {
            a(pVar, it.next(), byteArrayOutputStream, eVar, charset);
        }
    }

    private void a(p pVar, j jVar, ByteArrayOutputStream byteArrayOutputStream, com.finogeeks.lib.applet.f.f.i.e eVar, Charset charset) throws com.finogeeks.lib.applet.f.f.c.a {
        if (jVar != null) {
            try {
                byte[] bArr = {0, 0};
                boolean zA = a(jVar);
                eVar.a((OutputStream) byteArrayOutputStream, (int) jVar.a().a());
                eVar.b(byteArrayOutputStream, jVar.y());
                eVar.b(byteArrayOutputStream, jVar.o());
                byteArrayOutputStream.write(jVar.l());
                eVar.b(byteArrayOutputStream, jVar.d().a());
                eVar.a(this.b, 0, jVar.m());
                byteArrayOutputStream.write(this.b, 0, 4);
                eVar.a(this.b, 0, jVar.e());
                byteArrayOutputStream.write(this.b, 0, 4);
                if (zA) {
                    eVar.a(this.b, 0, 4294967295L);
                    byteArrayOutputStream.write(this.b, 0, 4);
                    byteArrayOutputStream.write(this.b, 0, 4);
                    pVar.b(true);
                } else {
                    eVar.a(this.b, 0, jVar.c());
                    byteArrayOutputStream.write(this.b, 0, 4);
                    eVar.a(this.b, 0, jVar.n());
                    byteArrayOutputStream.write(this.b, 0, 4);
                }
                byte[] bytes = new byte[0];
                if (com.finogeeks.lib.applet.f.f.i.g.a(jVar.j())) {
                    bytes = jVar.j().getBytes(charset);
                }
                eVar.b(byteArrayOutputStream, bytes.length);
                byte[] bArr2 = new byte[4];
                if (zA) {
                    eVar.a(this.b, 0, 4294967295L);
                    System.arraycopy(this.b, 0, bArr2, 0, 4);
                } else {
                    eVar.a(this.b, 0, jVar.x());
                    System.arraycopy(this.b, 0, bArr2, 0, 4);
                }
                eVar.b(byteArrayOutputStream, a(jVar, zA));
                String strW = jVar.w();
                byte[] bytes2 = new byte[0];
                if (com.finogeeks.lib.applet.f.f.i.g.a(strW)) {
                    bytes2 = strW.getBytes(charset);
                }
                eVar.b(byteArrayOutputStream, bytes2.length);
                if (zA) {
                    eVar.a(this.c, 0, 65535);
                    byteArrayOutputStream.write(this.c, 0, 2);
                } else {
                    eVar.b(byteArrayOutputStream, jVar.u());
                }
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(jVar.v());
                byteArrayOutputStream.write(bArr2);
                if (bytes.length > 0) {
                    byteArrayOutputStream.write(bytes);
                }
                if (zA) {
                    pVar.b(true);
                    eVar.b(byteArrayOutputStream, (int) c.ZIP64_EXTRA_FIELD_SIGNATURE.a());
                    eVar.b(byteArrayOutputStream, 28);
                    eVar.a(byteArrayOutputStream, jVar.n());
                    eVar.a(byteArrayOutputStream, jVar.c());
                    eVar.a(byteArrayOutputStream, jVar.x());
                    eVar.a((OutputStream) byteArrayOutputStream, jVar.u());
                }
                if (jVar.b() != null) {
                    com.finogeeks.lib.applet.f.f.f.a aVarB = jVar.b();
                    eVar.b(byteArrayOutputStream, (int) aVarB.a().a());
                    eVar.b(byteArrayOutputStream, aVarB.e());
                    eVar.b(byteArrayOutputStream, aVarB.c().a());
                    byteArrayOutputStream.write(aVarB.f().getBytes());
                    byteArrayOutputStream.write(new byte[]{(byte) aVarB.b().c()});
                    eVar.b(byteArrayOutputStream, aVarB.d().a());
                }
                a(jVar, byteArrayOutputStream);
                if (bytes2.length > 0) {
                    byteArrayOutputStream.write(bytes2);
                    return;
                }
                return;
            } catch (Exception e) {
                throw new com.finogeeks.lib.applet.f.f.c.a(e);
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("input parameters is null, cannot write local file header");
    }

    private int a(j jVar, boolean z) {
        int iD = z ? 32 : 0;
        if (jVar.b() != null) {
            iD += 11;
        }
        if (jVar.h() != null) {
            for (i iVar : jVar.h()) {
                if (iVar.c() != c.AES_EXTRA_DATA_RECORD.a() && iVar.c() != c.ZIP64_EXTRA_FIELD_SIGNATURE.a()) {
                    iD += iVar.d() + 4;
                }
            }
        }
        return iD;
    }

    private void a(j jVar, OutputStream outputStream) throws IOException {
        if (jVar.h() == null || jVar.h().size() == 0) {
            return;
        }
        for (i iVar : jVar.h()) {
            if (iVar.c() != c.AES_EXTRA_DATA_RECORD.a() && iVar.c() != c.ZIP64_EXTRA_FIELD_SIGNATURE.a()) {
                this.a.b(outputStream, (int) iVar.c());
                this.a.b(outputStream, iVar.d());
                if (iVar.d() > 0 && iVar.b() != null) {
                    outputStream.write(iVar.b());
                }
            }
        }
    }

    private void a(m mVar, ByteArrayOutputStream byteArrayOutputStream, com.finogeeks.lib.applet.f.f.i.e eVar) throws IOException {
        eVar.a((OutputStream) byteArrayOutputStream, (int) mVar.a().a());
        eVar.a(byteArrayOutputStream, mVar.f());
        eVar.b(byteArrayOutputStream, mVar.i());
        eVar.b(byteArrayOutputStream, mVar.j());
        eVar.a((OutputStream) byteArrayOutputStream, mVar.b());
        eVar.a((OutputStream) byteArrayOutputStream, mVar.c());
        eVar.a(byteArrayOutputStream, mVar.h());
        eVar.a(byteArrayOutputStream, mVar.g());
        eVar.a(byteArrayOutputStream, mVar.e());
        eVar.a(byteArrayOutputStream, mVar.d());
    }

    private void a(l lVar, ByteArrayOutputStream byteArrayOutputStream, com.finogeeks.lib.applet.f.f.i.e eVar) throws IOException {
        eVar.a((OutputStream) byteArrayOutputStream, (int) c.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR.a());
        eVar.a((OutputStream) byteArrayOutputStream, lVar.b());
        eVar.a(byteArrayOutputStream, lVar.c());
        eVar.a((OutputStream) byteArrayOutputStream, lVar.d());
    }

    private void a(p pVar, int i, long j, ByteArrayOutputStream byteArrayOutputStream, com.finogeeks.lib.applet.f.f.i.e eVar, Charset charset) throws IOException {
        byte[] bArr = new byte[8];
        eVar.a((OutputStream) byteArrayOutputStream, (int) c.END_OF_CENTRAL_DIRECTORY.a());
        eVar.b(byteArrayOutputStream, pVar.f().c());
        eVar.b(byteArrayOutputStream, pVar.f().d());
        long size = pVar.e().a().size();
        long jA = pVar.l() ? a(pVar.e().a(), pVar.f().c()) : size;
        if (jA > 65535) {
            jA = 65535;
        }
        eVar.b(byteArrayOutputStream, (int) jA);
        if (size > 65535) {
            size = 65535;
        }
        eVar.b(byteArrayOutputStream, (int) size);
        eVar.a((OutputStream) byteArrayOutputStream, i);
        if (j > 4294967295L) {
            eVar.a(bArr, 0, 4294967295L);
            byteArrayOutputStream.write(bArr, 0, 4);
        } else {
            eVar.a(bArr, 0, j);
            byteArrayOutputStream.write(bArr, 0, 4);
        }
        String strB = pVar.f().b();
        if (com.finogeeks.lib.applet.f.f.i.g.a(strB)) {
            byte[] bytes = strB.getBytes(charset);
            eVar.b(byteArrayOutputStream, bytes.length);
            byteArrayOutputStream.write(bytes);
            return;
        }
        eVar.b(byteArrayOutputStream, 0);
    }

    private long a(List<j> list, int i) throws com.finogeeks.lib.applet.f.f.c.a {
        if (list != null) {
            Iterator<j> it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().u() == i) {
                    i2++;
                }
            }
            return i2;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("file headers are null, cannot calculate number of entries on this disk");
    }

    private boolean a(j jVar) {
        return jVar.c() >= 4294967295L || jVar.n() >= 4294967295L || jVar.x() >= 4294967295L || jVar.u() >= 65535;
    }

    private long a(p pVar) {
        if (pVar.m() && pVar.j() != null && pVar.j().d() != -1) {
            return pVar.j().d();
        }
        return pVar.f().f();
    }

    private m a(p pVar, int i, long j) {
        m mVar = new m();
        mVar.a(c.ZIP64_END_CENTRAL_DIRECTORY_RECORD);
        mVar.c(44L);
        if (pVar.e() != null && pVar.e().a() != null && pVar.e().a().size() > 0) {
            j jVar = pVar.e().a().get(0);
            mVar.c(jVar.y());
            mVar.d(jVar.o());
        }
        mVar.a(pVar.f().c());
        mVar.b(pVar.f().d());
        long size = pVar.e().a().size();
        mVar.e(pVar.l() ? a(pVar.e().a(), pVar.f().c()) : size);
        mVar.d(size);
        mVar.b(i);
        mVar.a(j);
        return mVar;
    }
}
