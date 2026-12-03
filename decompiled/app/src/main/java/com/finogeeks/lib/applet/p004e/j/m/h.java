package com.finogeeks.lib.applet.p004e.j.m;

import android.net.Uri;
import com.dothantech.data.DzTagObject;
import com.finogeeks.lib.applet.p004e.j.d;
import com.finogeeks.lib.applet.p004e.j.k;
import com.huawei.hms.network.embedded.b6;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: compiled from: LightHttpServer.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private final com.finogeeks.lib.applet.p004e.j.m.b a;

    public h(com.finogeeks.lib.applet.p004e.j.m.b bVar) {
        this.a = bVar;
    }

    public void a(k kVar) throws IOException {
        d dVar = new d(kVar.a(), 1024);
        OutputStream outputStreamB = kVar.b();
        b bVar = new b(dVar);
        c cVar = new c(new BufferedOutputStream(outputStreamB));
        k kVar2 = new k(kVar, dVar);
        f fVar = new f();
        g gVar = new g();
        while (true) {
            f fVarA = a(fVar, bVar);
            if (fVarA == null) {
                return;
            }
            gVar.a();
            if (!a(kVar2, fVarA, gVar)) {
                return;
            } else {
                a(gVar, cVar, outputStreamB);
            }
        }
    }

    /* JADX INFO: compiled from: LightHttpServer.java */
    public static class c {
        private static final byte[] b = DzTagObject.XmlSerializerNewLine.getBytes();
        private final BufferedOutputStream a;

        public c(BufferedOutputStream bufferedOutputStream) {
            this.a = bufferedOutputStream;
        }

        public void a(String str) throws IOException {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                this.a.write(str.charAt(i));
            }
            this.a.write(b);
        }

        public void b() {
            this.a.write(b);
        }

        public void a() throws IOException {
            this.a.flush();
        }
    }

    /* JADX INFO: compiled from: LightHttpServer.java */
    private static class b {
        private final BufferedInputStream a;
        private final StringBuilder b = new StringBuilder();
        private final a c = new a();

        public b(BufferedInputStream bufferedInputStream) {
            this.a = bufferedInputStream;
        }

        public String a() throws IOException {
            while (true) {
                int i = this.a.read();
                if (i < 0) {
                    return null;
                }
                char c = (char) i;
                this.c.a(c);
                int iA = this.c.a();
                if (iA == 1) {
                    this.b.append(c);
                } else if (iA != 2 && iA == 3) {
                    String string = this.b.toString();
                    this.b.setLength(0);
                    return string;
                }
            }
        }

        /* JADX INFO: compiled from: LightHttpServer.java */
        private static class a {
            private int a;

            private a() {
                this.a = 1;
            }

            public void a(char c) {
                int i = this.a;
                if (i == 1) {
                    if (c == '\r') {
                        this.a = 2;
                    }
                } else {
                    if (i == 2) {
                        if (c == '\n') {
                            this.a = 3;
                            return;
                        } else {
                            this.a = 1;
                            return;
                        }
                    }
                    if (i != 3) {
                        throw new IllegalArgumentException("Unknown state: " + this.a);
                    }
                    if (c == '\r') {
                        this.a = 2;
                    } else {
                        this.a = 1;
                    }
                }
            }

            public int a() {
                return this.a;
            }
        }
    }

    private boolean a(k kVar, f fVar, g gVar) {
        com.finogeeks.lib.applet.p004e.j.m.c cVarA = this.a.a(fVar.d.getPath());
        if (cVarA == null) {
            gVar.c = b6.e.c;
            gVar.d = "Not found";
            gVar.e = d.a("No handler found\n", "text/plain");
            return true;
        }
        try {
            return cVarA.a(kVar, fVar, gVar);
        } catch (RuntimeException e) {
            gVar.c = 500;
            gVar.d = "Internal Server Error";
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                e.printStackTrace(printWriter);
                printWriter.close();
                gVar.e = d.a(stringWriter.toString(), "text/plain");
                return true;
            } catch (Throwable th) {
                printWriter.close();
                throw th;
            }
        }
    }

    private static f a(f fVar, b bVar) throws IOException {
        fVar.a();
        String strA = bVar.a();
        if (strA == null) {
            return null;
        }
        String[] strArrSplit = strA.split(" ", 3);
        if (strArrSplit.length == 3) {
            fVar.c = strArrSplit[0];
            fVar.d = Uri.parse(strArrSplit[1]);
            fVar.e = strArrSplit[2];
            a((e) fVar, bVar);
            return fVar;
        }
        throw new IOException("Invalid request line: " + strA);
    }

    private static void a(e eVar, b bVar) throws IOException {
        while (true) {
            String strA = bVar.a();
            if (strA != null) {
                if ("".equals(strA)) {
                    return;
                }
                String[] strArrSplit = strA.split(": ", 2);
                if (strArrSplit.length == 2) {
                    String str = strArrSplit[0];
                    String str2 = strArrSplit[1];
                    eVar.a.add(str);
                    eVar.b.add(str2);
                } else {
                    throw new IOException("Malformed header: " + strA);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    private static void a(g gVar, c cVar, OutputStream outputStream) throws IOException {
        gVar.b();
        a(gVar, cVar);
        d dVar = gVar.e;
        if (dVar != null) {
            dVar.a(outputStream);
        }
    }

    public static void a(g gVar, c cVar) throws IOException {
        cVar.a("HTTP/1.1 " + gVar.c + " " + gVar.d);
        int size = gVar.a.size();
        for (int i = 0; i < size; i++) {
            cVar.a(gVar.a.get(i) + ": " + gVar.b.get(i));
        }
        cVar.b();
        cVar.a();
    }
}
