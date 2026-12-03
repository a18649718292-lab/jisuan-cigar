package com.finogeeks.lib.applet.f.f.h;

import com.finogeeks.lib.applet.f.f.e.a.k;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: AbstractExtractFileTask.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> extends f<T> {
    private p d;
    private byte[] e;

    public b(p pVar, f.b bVar) {
        super(bVar);
        this.e = new byte[4096];
        this.d = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    private void b(k kVar, j jVar, File file, com.finogeeks.lib.applet.f.f.g.a aVar) throws Exception {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                try {
                    int i = kVar.read(this.e);
                    if (i == -1) {
                        fileOutputStream.close();
                        com.finogeeks.lib.applet.f.f.i.f.a(jVar, file);
                        return;
                    } else {
                        fileOutputStream.write(this.e, 0, i);
                        aVar.b(i);
                        b();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                if (file.exists()) {
                    file.delete();
                }
                throw e;
            }
        } catch (Exception e) {
            if (file.exists()) {
                file.delete();
            }
            throw e;
        }
    }

    protected void a(k kVar, j jVar, String str, String str2, List<String> list, com.finogeeks.lib.applet.f.f.g.a aVar) throws Exception {
        if (!str.endsWith(com.finogeeks.lib.applet.f.f.i.d.a)) {
            str = str + com.finogeeks.lib.applet.f.f.i.d.a;
        }
        File fileA = a(jVar, str, str2);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (new File(str, it.next()).equals(fileA)) {
                    FLog.d("AbstractExtractFileTask", "extractFile skip, not overwrite exists file:" + fileA.getName() + " from:" + jVar.j());
                    return;
                }
            }
        }
        aVar.a(fileA.getAbsolutePath());
        if (!fileA.getCanonicalPath().startsWith(new File(str).getCanonicalPath() + File.separator)) {
            throw new com.finogeeks.lib.applet.f.f.c.a("illegal file name that breaks out of the target directory: " + jVar.j());
        }
        a(kVar, jVar);
        if (jVar.r()) {
            if (fileA.exists() || fileA.mkdirs()) {
                return;
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("Could not create directory: " + fileA);
        }
        if (a(jVar)) {
            a(kVar, jVar, fileA, aVar);
        } else {
            a(fileA);
            b(kVar, jVar, fileA, aVar);
        }
    }

    public p c() {
        return this.d;
    }

    private boolean a(j jVar) {
        byte[] bArrV = jVar.v();
        if (bArrV == null || bArrV.length < 4) {
            return false;
        }
        return com.finogeeks.lib.applet.f.f.i.a.a(bArrV[3], 5);
    }

    private void a(k kVar, j jVar, File file, com.finogeeks.lib.applet.f.f.g.a aVar) throws IOException {
        String str = new String(a(kVar, jVar, aVar));
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Could not create parent directories");
        }
        try {
            Files.createSymbolicLink(file.toPath(), Paths.get(str, new String[0]), new FileAttribute[0]);
            com.finogeeks.lib.applet.f.f.i.f.a(jVar, file);
        } catch (NoSuchMethodError unused) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
    }

    private byte[] a(k kVar, j jVar, com.finogeeks.lib.applet.f.f.g.a aVar) throws com.finogeeks.lib.applet.f.f.c.a {
        int iN = (int) jVar.n();
        byte[] bArr = new byte[iN];
        if (kVar.read(bArr) == iN) {
            aVar.b(iN);
            return bArr;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Could not read complete entry");
    }

    private void a(k kVar, j jVar) throws IOException {
        if (!com.finogeeks.lib.applet.f.f.i.a.a(jVar.l()[0], 6)) {
            com.finogeeks.lib.applet.f.f.f.k kVarA = kVar.a(jVar);
            if (kVarA != null) {
                if (!jVar.j().equals(kVarA.j())) {
                    throw new com.finogeeks.lib.applet.f.f.c.a("File header and local file header mismatch");
                }
                return;
            } else {
                throw new com.finogeeks.lib.applet.f.f.c.a("Could not read corresponding local file header for file header: " + jVar.j());
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Entry with name " + jVar.j() + " is encrypted with Strong Encryption. Zip4j does not support Strong Encryption, as this is patented.");
    }

    private void a(File file) throws com.finogeeks.lib.applet.f.f.c.a {
        if (file.getParentFile().exists() || file.getParentFile().mkdirs()) {
            return;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Unable to create parent directories: " + file.getParentFile());
    }

    private File a(j jVar, String str, String str2) {
        if (!com.finogeeks.lib.applet.f.f.i.g.a(str2)) {
            str2 = a(jVar.j());
        }
        return new File(str + com.finogeeks.lib.applet.f.f.i.d.a + str2);
    }

    private String a(String str) {
        return str.replaceAll("[/\\\\]", Matcher.quoteReplacement(com.finogeeks.lib.applet.f.f.i.d.a));
    }

    @Override // com.finogeeks.lib.applet.f.f.h.f
    protected com.finogeeks.lib.applet.f.f.g.a.c a() {
        return com.finogeeks.lib.applet.f.f.g.a.c.EXTRACT_ENTRY;
    }
}
