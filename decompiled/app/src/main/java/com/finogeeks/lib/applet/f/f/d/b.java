package com.finogeeks.lib.applet.f.f.d;

import com.finogeeks.lib.applet.f.f.f.i;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.k;
import com.finogeeks.lib.applet.f.f.f.l;
import com.finogeeks.lib.applet.f.f.f.m;
import com.finogeeks.lib.applet.f.f.f.n;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.UByte;

/* JADX INFO: compiled from: HeaderReader.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private p a;
    private com.finogeeks.lib.applet.f.f.i.e b = new com.finogeeks.lib.applet.f.f.i.e();
    private byte[] c = new byte[4];

    private com.finogeeks.lib.applet.f.f.f.g b(RandomAccessFile randomAccessFile, com.finogeeks.lib.applet.f.f.i.e eVar, Charset charset) throws IOException {
        long length = randomAccessFile.length() - 22;
        a(randomAccessFile, length);
        if (eVar.a(randomAccessFile) != c.END_OF_CENTRAL_DIRECTORY.a()) {
            length = a(randomAccessFile);
            randomAccessFile.seek(4 + length);
        }
        com.finogeeks.lib.applet.f.f.f.g gVar = new com.finogeeks.lib.applet.f.f.f.g();
        gVar.a(c.END_OF_CENTRAL_DIRECTORY);
        gVar.a(eVar.c(randomAccessFile));
        gVar.b(eVar.c(randomAccessFile));
        gVar.e(eVar.c(randomAccessFile));
        gVar.d(eVar.c(randomAccessFile));
        gVar.c(eVar.a(randomAccessFile));
        gVar.a(length);
        randomAccessFile.readFully(this.c);
        gVar.b(eVar.b(this.c, 0));
        gVar.a(a(randomAccessFile, eVar.c(randomAccessFile), charset));
        this.a.a(gVar.c() > 0);
        return gVar;
    }

    public p a(RandomAccessFile randomAccessFile, Charset charset) throws com.finogeeks.lib.applet.f.f.c.a {
        if (randomAccessFile.length() < 22) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
        }
        p pVar = new p();
        this.a = pVar;
        try {
            pVar.a(b(randomAccessFile, this.b, charset));
            if (this.a.f().g() == 0) {
                return this.a;
            }
            p pVar2 = this.a;
            pVar2.a(a(randomAccessFile, this.b, pVar2.f().e()));
            if (this.a.m()) {
                this.a.a(a(randomAccessFile, this.b));
                if (this.a.j() == null || this.a.j().b() <= 0) {
                    this.a.a(false);
                } else {
                    this.a.a(true);
                }
            }
            this.a.a(a(randomAccessFile, this.b, charset));
            return this.a;
        } catch (com.finogeeks.lib.applet.f.f.c.a e) {
            throw e;
        } catch (IOException e2) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Zip headers not found. Probably not a zip file or a corrupted zip file", e2);
        }
    }

    private void b(j jVar, com.finogeeks.lib.applet.f.f.i.e eVar) {
        n nVarA;
        if (jVar.h() == null || jVar.h().size() <= 0 || (nVarA = a(jVar.h(), eVar, jVar.n(), jVar.c(), jVar.x(), jVar.u())) == null) {
            return;
        }
        jVar.a(nVarA);
        if (nVarA.e() != -1) {
            jVar.d(nVarA.e());
        }
        if (nVarA.b() != -1) {
            jVar.a(nVarA.b());
        }
        if (nVarA.d() != -1) {
            jVar.e(nVarA.d());
        }
        if (nVarA.c() != -1) {
            jVar.d(nVarA.c());
        }
    }

    private com.finogeeks.lib.applet.f.f.f.d a(RandomAccessFile randomAccessFile, com.finogeeks.lib.applet.f.f.i.e eVar, Charset charset) throws IOException {
        com.finogeeks.lib.applet.f.f.f.d dVar = new com.finogeeks.lib.applet.f.f.f.d();
        ArrayList arrayList = new ArrayList();
        long jA = d.a(this.a);
        long jA2 = a(this.a);
        randomAccessFile.seek(jA);
        int i = 2;
        byte[] bArr = new byte[2];
        byte[] bArr2 = new byte[4];
        int i2 = 0;
        int i3 = 0;
        while (i3 < jA2) {
            j jVar = new j();
            byte[] bArr3 = bArr2;
            boolean z = true;
            if (eVar.a(randomAccessFile) == c.CENTRAL_DIRECTORY.a()) {
                jVar.a(c.CENTRAL_DIRECTORY);
                jVar.f(eVar.c(randomAccessFile));
                jVar.c(eVar.c(randomAccessFile));
                byte[] bArr4 = new byte[i];
                randomAccessFile.readFully(bArr4);
                jVar.c(com.finogeeks.lib.applet.f.f.i.a.a(bArr4[i2], i2));
                jVar.a(com.finogeeks.lib.applet.f.f.i.a.a(bArr4[i2], 3));
                jVar.d(com.finogeeks.lib.applet.f.f.i.a.a(bArr4[1], 3));
                jVar.b((byte[]) bArr4.clone());
                jVar.a(com.finogeeks.lib.applet.f.f.f.r.d.a(eVar.c(randomAccessFile)));
                jVar.c(eVar.a(randomAccessFile));
                randomAccessFile.readFully(bArr3);
                jVar.b(eVar.b(bArr3, i2));
                jVar.a(bArr3);
                int i4 = i3;
                jVar.a(eVar.a(randomAccessFile, 4));
                jVar.d(eVar.a(randomAccessFile, 4));
                int iC = eVar.c(randomAccessFile);
                jVar.b(iC);
                jVar.a(eVar.c(randomAccessFile));
                int iC2 = eVar.c(randomAccessFile);
                jVar.e(iC2);
                jVar.d(eVar.c(randomAccessFile));
                randomAccessFile.readFully(bArr);
                jVar.d((byte[]) bArr.clone());
                randomAccessFile.readFully(bArr3);
                jVar.c((byte[]) bArr3.clone());
                randomAccessFile.readFully(bArr3);
                long j = jA2;
                byte[] bArr5 = bArr;
                jVar.e(eVar.b(bArr3, 0));
                if (iC > 0) {
                    byte[] bArr6 = new byte[iC];
                    randomAccessFile.readFully(bArr6);
                    String strA = d.a(bArr6, jVar.t(), charset);
                    if (strA.contains(":\\")) {
                        strA = strA.substring(strA.indexOf(":\\") + 2);
                    }
                    jVar.a(strA);
                    if (!strA.endsWith("/") && !strA.endsWith("\\")) {
                        z = false;
                    }
                    jVar.b(z);
                } else {
                    jVar.a((String) null);
                }
                a(randomAccessFile, jVar);
                b(jVar, eVar);
                a(jVar, eVar);
                if (iC2 > 0) {
                    byte[] bArr7 = new byte[iC2];
                    randomAccessFile.readFully(bArr7);
                    jVar.b(d.a(bArr7, jVar.t(), charset));
                }
                if (jVar.s()) {
                    if (jVar.b() != null) {
                        jVar.a(com.finogeeks.lib.applet.f.f.f.r.e.AES);
                    } else {
                        jVar.a(com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD);
                    }
                }
                arrayList.add(jVar);
                i3 = i4 + 1;
                bArr2 = bArr3;
                bArr = bArr5;
                jA2 = j;
                i = 2;
                i2 = 0;
            } else {
                throw new com.finogeeks.lib.applet.f.f.c.a("Expected central directory entry not found (#" + (i3 + 1) + ")");
            }
        }
        dVar.a(arrayList);
        com.finogeeks.lib.applet.f.f.f.f fVar = new com.finogeeks.lib.applet.f.f.f.f();
        if (eVar.a(randomAccessFile) == c.DIGITAL_SIGNATURE.a()) {
            fVar.a(c.DIGITAL_SIGNATURE);
            fVar.a(eVar.c(randomAccessFile));
            if (fVar.b() > 0) {
                byte[] bArr8 = new byte[fVar.b()];
                randomAccessFile.readFully(bArr8);
                fVar.a(new String(bArr8));
            }
        }
        return dVar;
    }

    private void b(k kVar, com.finogeeks.lib.applet.f.f.i.e eVar) throws com.finogeeks.lib.applet.f.f.c.a {
        n nVarA;
        if (kVar != null) {
            if (kVar.h() == null || kVar.h().size() <= 0 || (nVarA = a(kVar.h(), eVar, kVar.n(), kVar.c(), 0L, 0)) == null) {
                return;
            }
            kVar.a(nVarA);
            if (nVarA.e() != -1) {
                kVar.d(nVarA.e());
            }
            if (nVarA.b() != -1) {
                kVar.a(nVarA.b());
                return;
            }
            return;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("file header is null in reading Zip64 Extended Info");
    }

    private void b(RandomAccessFile randomAccessFile, long j) throws IOException {
        a(randomAccessFile, j - 20);
    }

    private void a(RandomAccessFile randomAccessFile, j jVar) {
        int i = jVar.i();
        if (i <= 0) {
            return;
        }
        jVar.a(a(randomAccessFile, i));
    }

    private void a(InputStream inputStream, k kVar) {
        int i = kVar.i();
        if (i <= 0) {
            return;
        }
        kVar.a(a(inputStream, i));
    }

    private List<i> a(RandomAccessFile randomAccessFile, int i) throws IOException {
        if (i < 4) {
            if (i <= 0) {
                return null;
            }
            randomAccessFile.skipBytes(i);
            return null;
        }
        byte[] bArr = new byte[i];
        randomAccessFile.read(bArr);
        try {
            return a(bArr, i);
        } catch (Exception unused) {
            return Collections.emptyList();
        }
    }

    private List<i> a(InputStream inputStream, int i) throws IOException {
        if (i < 4) {
            if (i <= 0) {
                return null;
            }
            inputStream.skip(i);
            return null;
        }
        byte[] bArr = new byte[i];
        com.finogeeks.lib.applet.f.f.i.g.a(inputStream, bArr);
        try {
            return a(bArr, i);
        } catch (Exception unused) {
            return Collections.emptyList();
        }
    }

    private List<i> a(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < i) {
            i iVar = new i();
            iVar.a(this.b.c(bArr, i2));
            int iC = this.b.c(bArr, i2 + 2);
            iVar.a(iC);
            int i3 = i2 + 4;
            if (iC > 0) {
                byte[] bArr2 = new byte[iC];
                System.arraycopy(bArr, i3, bArr2, 0, iC);
                iVar.a(bArr2);
            }
            i2 = i3 + iC;
            arrayList.add(iVar);
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    private l a(RandomAccessFile randomAccessFile, com.finogeeks.lib.applet.f.f.i.e eVar, long j) throws IOException {
        l lVar = new l();
        b(randomAccessFile, j);
        if (eVar.a(randomAccessFile) == c.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR.a()) {
            this.a.b(true);
            lVar.a(c.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR);
            lVar.a(eVar.a(randomAccessFile));
            lVar.a(eVar.b(randomAccessFile));
            lVar.b(eVar.a(randomAccessFile));
            return lVar;
        }
        this.a.b(false);
        return null;
    }

    private m a(RandomAccessFile randomAccessFile, com.finogeeks.lib.applet.f.f.i.e eVar) throws IOException {
        if (this.a.i() != null) {
            long jC = this.a.i().c();
            if (jC >= 0) {
                randomAccessFile.seek(jC);
                m mVar = new m();
                if (eVar.a(randomAccessFile) == c.ZIP64_END_CENTRAL_DIRECTORY_RECORD.a()) {
                    mVar.a(c.ZIP64_END_CENTRAL_DIRECTORY_RECORD);
                    mVar.c(eVar.b(randomAccessFile));
                    mVar.c(eVar.c(randomAccessFile));
                    mVar.d(eVar.c(randomAccessFile));
                    mVar.a(eVar.a(randomAccessFile));
                    mVar.b(eVar.a(randomAccessFile));
                    mVar.e(eVar.b(randomAccessFile));
                    mVar.d(eVar.b(randomAccessFile));
                    mVar.b(eVar.b(randomAccessFile));
                    mVar.a(eVar.b(randomAccessFile));
                    long jF = mVar.f() - 44;
                    if (jF > 0) {
                        byte[] bArr = new byte[(int) jF];
                        randomAccessFile.readFully(bArr);
                        mVar.a(bArr);
                    }
                    return mVar;
                }
                throw new com.finogeeks.lib.applet.f.f.c.a("invalid signature for zip64 end of central directory record");
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("invalid offset for start of end of central directory record");
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("invalid zip64 end of central directory locator");
    }

    private n a(List<i> list, com.finogeeks.lib.applet.f.f.i.e eVar, long j, long j2, long j3, int i) {
        for (i iVar : list) {
            if (iVar != null && c.ZIP64_EXTRA_FIELD_SIGNATURE.a() == iVar.c()) {
                n nVar = new n();
                byte[] bArrB = iVar.b();
                if (iVar.d() <= 0) {
                    return null;
                }
                int i2 = 0;
                if (iVar.d() > 0 && j == 4294967295L) {
                    nVar.c(eVar.b(bArrB, 0));
                    i2 = 8;
                }
                if (i2 < iVar.d() && j2 == 4294967295L) {
                    nVar.a(eVar.b(bArrB, i2));
                    i2 += 8;
                }
                if (i2 < iVar.d() && j3 == 4294967295L) {
                    nVar.b(eVar.b(bArrB, i2));
                    i2 += 8;
                }
                if (i2 < iVar.d() && i == 65535) {
                    nVar.a(eVar.a(bArrB, i2));
                }
                return nVar;
            }
        }
        return null;
    }

    public k a(InputStream inputStream, Charset charset) throws IOException {
        k kVar = new k();
        byte[] bArr = new byte[4];
        if (this.b.a(inputStream) != c.LOCAL_FILE_HEADER.a()) {
            return null;
        }
        kVar.a(c.LOCAL_FILE_HEADER);
        kVar.c(this.b.c(inputStream));
        byte[] bArr2 = new byte[2];
        if (com.finogeeks.lib.applet.f.f.i.g.a(inputStream, bArr2) == 2) {
            kVar.c(com.finogeeks.lib.applet.f.f.i.a.a(bArr2[0], 0));
            kVar.a(com.finogeeks.lib.applet.f.f.i.a.a(bArr2[0], 3));
            boolean z = true;
            kVar.d(com.finogeeks.lib.applet.f.f.i.a.a(bArr2[1], 3));
            kVar.b((byte[]) bArr2.clone());
            kVar.a(com.finogeeks.lib.applet.f.f.f.r.d.a(this.b.c(inputStream)));
            kVar.c(this.b.a(inputStream));
            com.finogeeks.lib.applet.f.f.i.g.a(inputStream, bArr);
            kVar.b(this.b.b(bArr, 0));
            kVar.a((byte[]) bArr.clone());
            kVar.a(this.b.a(inputStream, 4));
            kVar.d(this.b.a(inputStream, 4));
            int iC = this.b.c(inputStream);
            kVar.b(iC);
            kVar.a(this.b.c(inputStream));
            if (iC > 0) {
                byte[] bArr3 = new byte[iC];
                com.finogeeks.lib.applet.f.f.i.g.a(inputStream, bArr3);
                String strA = d.a(bArr3, kVar.t(), charset);
                if (strA != null) {
                    if (strA.contains(":" + System.getProperty("file.separator"))) {
                        strA = strA.substring(strA.indexOf(":" + System.getProperty("file.separator")) + 2);
                    }
                    kVar.a(strA);
                    if (!strA.endsWith("/") && !strA.endsWith("\\")) {
                        z = false;
                    }
                    kVar.b(z);
                } else {
                    throw new com.finogeeks.lib.applet.f.f.c.a("file name is null, cannot assign file name to local file header");
                }
            } else {
                kVar.a((String) null);
            }
            a(inputStream, kVar);
            b(kVar, this.b);
            a(kVar, this.b);
            if (kVar.s() && kVar.g() != com.finogeeks.lib.applet.f.f.f.r.e.AES) {
                if (BigInteger.valueOf(kVar.l()[0]).testBit(6)) {
                    kVar.a(com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD_VARIANT_STRONG);
                } else {
                    kVar.a(com.finogeeks.lib.applet.f.f.f.r.e.ZIP_STANDARD);
                }
            }
            return kVar;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Could not read enough bytes for generalPurposeFlags");
    }

    public com.finogeeks.lib.applet.f.f.f.e a(InputStream inputStream, boolean z) throws IOException {
        com.finogeeks.lib.applet.f.f.f.e eVar = new com.finogeeks.lib.applet.f.f.f.e();
        byte[] bArr = new byte[4];
        com.finogeeks.lib.applet.f.f.i.g.a(inputStream, bArr);
        long jB = this.b.b(bArr, 0);
        if (jB == c.EXTRA_DATA_RECORD.a()) {
            eVar.a(c.EXTRA_DATA_RECORD);
            com.finogeeks.lib.applet.f.f.i.g.a(inputStream, bArr);
            eVar.b(this.b.b(bArr, 0));
        } else {
            eVar.b(jB);
        }
        if (z) {
            eVar.a(this.b.b(inputStream));
            eVar.c(this.b.b(inputStream));
        } else {
            eVar.a(this.b.a(inputStream));
            eVar.c(this.b.a(inputStream));
        }
        return eVar;
    }

    private void a(j jVar, com.finogeeks.lib.applet.f.f.i.e eVar) {
        com.finogeeks.lib.applet.f.f.f.a aVarA;
        if (jVar.h() == null || jVar.h().size() <= 0 || (aVarA = a(jVar.h(), eVar)) == null) {
            return;
        }
        jVar.a(aVarA);
        jVar.a(com.finogeeks.lib.applet.f.f.f.r.e.AES);
    }

    private void a(k kVar, com.finogeeks.lib.applet.f.f.i.e eVar) {
        com.finogeeks.lib.applet.f.f.f.a aVarA;
        if (kVar.h() == null || kVar.h().size() <= 0 || (aVarA = a(kVar.h(), eVar)) == null) {
            return;
        }
        kVar.a(aVarA);
        kVar.a(com.finogeeks.lib.applet.f.f.f.r.e.AES);
    }

    private com.finogeeks.lib.applet.f.f.f.a a(List<i> list, com.finogeeks.lib.applet.f.f.i.e eVar) throws com.finogeeks.lib.applet.f.f.c.a {
        if (list == null) {
            return null;
        }
        for (i iVar : list) {
            if (iVar != null && iVar.c() == c.AES_EXTRA_DATA_RECORD.a()) {
                if (iVar.b() != null) {
                    com.finogeeks.lib.applet.f.f.f.a aVar = new com.finogeeks.lib.applet.f.f.f.a();
                    aVar.a(c.AES_EXTRA_DATA_RECORD);
                    aVar.a(iVar.d());
                    byte[] bArrB = iVar.b();
                    aVar.a(com.finogeeks.lib.applet.f.f.f.r.b.a(eVar.c(bArrB, 0)));
                    byte[] bArr = new byte[2];
                    System.arraycopy(bArrB, 2, bArr, 0, 2);
                    aVar.a(new String(bArr));
                    aVar.a(com.finogeeks.lib.applet.f.f.f.r.a.a(bArrB[4] & UByte.MAX_VALUE));
                    aVar.a(com.finogeeks.lib.applet.f.f.f.r.d.a(eVar.c(bArrB, 5)));
                    return aVar;
                }
                throw new com.finogeeks.lib.applet.f.f.c.a("corrupt AES extra data records");
            }
        }
        return null;
    }

    private long a(p pVar) {
        if (pVar.m()) {
            return pVar.j().g();
        }
        return pVar.f().g();
    }

    private long a(RandomAccessFile randomAccessFile) throws IOException {
        byte[] bArr = new byte[4096];
        long filePointer = randomAccessFile.getFilePointer();
        do {
            int i = filePointer > 4096 ? 4096 : (int) filePointer;
            filePointer = (filePointer - ((long) i)) + 4;
            if (filePointer == 4) {
                filePointer = 0;
            }
            a(randomAccessFile, filePointer);
            randomAccessFile.read(bArr, 0, i);
            for (int i2 = 0; i2 < i - 3; i2++) {
                if (this.b.a(bArr, i2) == c.END_OF_CENTRAL_DIRECTORY.a()) {
                    return filePointer + ((long) i2);
                }
            }
        } while (filePointer > 0);
        throw new com.finogeeks.lib.applet.f.f.c.a("Zip headers not found. Probably not a zip file");
    }

    private void a(RandomAccessFile randomAccessFile, long j) throws IOException {
        if (randomAccessFile instanceof com.finogeeks.lib.applet.f.f.e.a.g) {
            ((com.finogeeks.lib.applet.f.f.e.a.g) randomAccessFile).a(j);
        } else {
            randomAccessFile.seek(j);
        }
    }

    private String a(RandomAccessFile randomAccessFile, int i, Charset charset) {
        if (i <= 0) {
            return null;
        }
        try {
            byte[] bArr = new byte[i];
            randomAccessFile.readFully(bArr);
            return new String(bArr, charset);
        } catch (IOException unused) {
            return null;
        }
    }
}
