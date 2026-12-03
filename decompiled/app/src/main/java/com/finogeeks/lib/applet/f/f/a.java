package com.finogeeks.lib.applet.f.f;

import com.finogeeks.lib.applet.f.f.d.b;
import com.finogeeks.lib.applet.f.f.d.e;
import com.finogeeks.lib.applet.f.f.e.a.g;
import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import com.finogeeks.lib.applet.f.f.f.q;
import com.finogeeks.lib.applet.f.f.h.f;
import com.finogeeks.lib.applet.f.f.h.h;
import com.finogeeks.lib.applet.f.f.i.c;
import com.finogeeks.lib.applet.f.f.i.d;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ZipFile.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private File a;
    private p b;
    private boolean c;
    private com.finogeeks.lib.applet.f.f.g.a d;
    private boolean e;
    private char[] f;
    private e g;
    private Charset h;
    private ThreadFactory i;
    private ExecutorService j;

    public a(String str) {
        this(new File(str), (char[]) null);
    }

    private f.b b() {
        if (this.e) {
            if (this.i == null) {
                this.i = Executors.defaultThreadFactory();
            }
            this.j = Executors.newSingleThreadExecutor(this.i);
        }
        return new f.b(this.j, this.e, this.d);
    }

    private void c() {
        p pVar = new p();
        this.b = pVar;
        pVar.a(this.a);
    }

    private RandomAccessFile d() throws IOException {
        if (!c.f(this.a)) {
            return new RandomAccessFile(this.a, com.finogeeks.lib.applet.f.f.f.r.f.READ.a());
        }
        g gVar = new g(this.a, com.finogeeks.lib.applet.f.f.f.r.f.READ.a(), c.c(this.a));
        gVar.a();
        return gVar;
    }

    private void e() throws com.finogeeks.lib.applet.f.f.c.a {
        if (this.b != null) {
            return;
        }
        if (!this.a.exists()) {
            c();
            return;
        }
        if (!this.a.canRead()) {
            throw new com.finogeeks.lib.applet.f.f.c.a("no read access for the input zip file");
        }
        try {
            RandomAccessFile randomAccessFileD = d();
            try {
                p pVarA = new b().a(randomAccessFileD, this.h);
                this.b = pVarA;
                pVarA.a(this.a);
                if (randomAccessFileD != null) {
                    randomAccessFileD.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (randomAccessFileD != null) {
                        try {
                            randomAccessFileD.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (com.finogeeks.lib.applet.f.f.c.a e) {
            throw e;
        } catch (IOException e2) {
            throw new com.finogeeks.lib.applet.f.f.c.a(e2);
        }
    }

    public void a(File file, q qVar) throws com.finogeeks.lib.applet.f.f.c.a {
        a(Collections.singletonList(file), qVar);
    }

    public String toString() {
        return this.a.toString();
    }

    public a(String str, char[] cArr) {
        this(new File(str), cArr);
    }

    public void a(List<File> list, q qVar) throws com.finogeeks.lib.applet.f.f.c.a {
        if (list == null || list.size() == 0) {
            throw new com.finogeeks.lib.applet.f.f.c.a("input file List is null or empty");
        }
        if (qVar == null) {
            throw new com.finogeeks.lib.applet.f.f.c.a("input parameters are null");
        }
        if (this.d.c() == com.finogeeks.lib.applet.f.f.g.a.b.BUSY) {
            throw new com.finogeeks.lib.applet.f.f.c.a("invalid operation - Zip4j is in busy state");
        }
        e();
        if (this.b == null) {
            throw new com.finogeeks.lib.applet.f.f.c.a("internal error: zip model is null");
        }
        if (this.a.exists() && this.b.l()) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Zip file already exists. Zip file format does not allow updating split/spanned files");
        }
        new com.finogeeks.lib.applet.f.f.h.e(this.b, this.f, this.g, b()).b(new com.finogeeks.lib.applet.f.f.h.e.a(list, qVar, this.h));
    }

    public a(File file, char[] cArr) {
        this.g = new e();
        this.h = d.b;
        this.a = file;
        this.f = cArr;
        this.e = false;
        this.d = new com.finogeeks.lib.applet.f.f.g.a();
    }

    public void a(String str, List<String> list, List<String> list2) throws com.finogeeks.lib.applet.f.f.c.a {
        if (com.finogeeks.lib.applet.f.f.i.g.a(str)) {
            if (com.finogeeks.lib.applet.f.f.i.g.a(new File(str))) {
                if (this.b == null) {
                    e();
                }
                if (this.b != null) {
                    if (this.d.c() != com.finogeeks.lib.applet.f.f.g.a.b.BUSY) {
                        new com.finogeeks.lib.applet.f.f.h.g(this.b, this.f, b()).b(new com.finogeeks.lib.applet.f.f.h.g.a(str, list, list2, this.h));
                        return;
                    }
                    throw new com.finogeeks.lib.applet.f.f.c.a("invalid operation - Zip4j is in busy state");
                }
                throw new com.finogeeks.lib.applet.f.f.c.a("Internal error occurred when extracting zip file");
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("invalid output path");
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("output path is null or invalid");
    }

    public void a(j jVar, String str, String str2, List<String> list) throws com.finogeeks.lib.applet.f.f.c.a {
        if (jVar != null) {
            if (com.finogeeks.lib.applet.f.f.i.g.a(str)) {
                if (this.d.c() != com.finogeeks.lib.applet.f.f.g.a.b.BUSY) {
                    e();
                    new h(this.b, this.f, b()).b(new h.a(str, jVar, str2, list, this.h));
                    return;
                }
                throw new com.finogeeks.lib.applet.f.f.c.a("invalid operation - Zip4j is in busy state");
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("destination path is empty or null, cannot extract file");
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("input file header is null, cannot extract file");
    }

    public void a(String str, String str2, String str3, List<String> list) throws com.finogeeks.lib.applet.f.f.c.a {
        if (com.finogeeks.lib.applet.f.f.i.g.a(str)) {
            e();
            j jVarA = com.finogeeks.lib.applet.f.f.d.d.a(this.b, str);
            if (jVarA != null) {
                a(jVarA, str2, str3, list);
                return;
            }
            throw new com.finogeeks.lib.applet.f.f.c.a("No file found with name " + str + " in zip file", com.finogeeks.lib.applet.f.f.c.a.EnumC0085a.FILE_NOT_FOUND);
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("file to extract is null or empty, cannot extract file");
    }

    public j a(String str) throws com.finogeeks.lib.applet.f.f.c.a {
        if (com.finogeeks.lib.applet.f.f.i.g.a(str)) {
            e();
            p pVar = this.b;
            if (pVar == null || pVar.e() == null) {
                return null;
            }
            return com.finogeeks.lib.applet.f.f.d.d.a(this.b, str);
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("input file name is emtpy or null, cannot get FileHeader");
    }

    public boolean a() throws com.finogeeks.lib.applet.f.f.c.a {
        if (this.b == null) {
            e();
            if (this.b == null) {
                throw new com.finogeeks.lib.applet.f.f.c.a("Zip Model is null");
            }
        }
        if (this.b.e() != null && this.b.e().a() != null) {
            for (j jVar : this.b.e().a()) {
                if (jVar != null && jVar.s()) {
                    this.c = true;
                    break;
                }
            }
            return this.c;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("invalid zip file");
    }

    public void a(char[] cArr) {
        this.f = cArr;
    }
}
