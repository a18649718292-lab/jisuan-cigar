package com.finogeeks.lib.applet.f.d;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Okio.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    static final Logger a = Logger.getLogger(n.class.getName());

    /* JADX INFO: compiled from: Okio.java */
    static class a implements t {
        final /* synthetic */ v b;
        final /* synthetic */ OutputStream c;

        a(v vVar, OutputStream outputStream) {
            this.b = vVar;
            this.c = outputStream;
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            w.a(cVar.c, 0L, j);
            while (j > 0) {
                this.b.e();
                q qVar = cVar.b;
                int iMin = (int) Math.min(j, qVar.c - qVar.b);
                this.c.write(qVar.a, qVar.b, iMin);
                qVar.b += iMin;
                long j2 = iMin;
                j -= j2;
                cVar.c -= j2;
                if (qVar.b == qVar.c) {
                    cVar.b = qVar.b();
                    r.a(qVar);
                }
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.c.close();
        }

        @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
        public void flush() throws IOException {
            this.c.flush();
        }

        @Override // com.finogeeks.lib.applet.f.d.t
        public v g() {
            return this.b;
        }

        public String toString() {
            return "sink(" + this.c + ")";
        }
    }

    /* JADX INFO: compiled from: Okio.java */
    static class b implements u {
        final /* synthetic */ v b;
        final /* synthetic */ InputStream c;

        b(v vVar, InputStream inputStream) {
            this.b = vVar;
            this.c = inputStream;
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.b.e();
                q qVarC = cVar.c(1);
                int i = this.c.read(qVarC.a, qVarC.c, (int) Math.min(j, 8192 - qVarC.c));
                if (i == -1) {
                    return -1L;
                }
                qVarC.c += i;
                long j2 = i;
                cVar.c += j2;
                return j2;
            } catch (AssertionError e) {
                if (n.a(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.c.close();
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public v g() {
            return this.b;
        }

        public String toString() {
            return "source(" + this.c + ")";
        }
    }

    /* JADX INFO: compiled from: Okio.java */
    static class c extends com.finogeeks.lib.applet.f.d.a {
        final /* synthetic */ Socket k;

        c(Socket socket) {
            this.k = socket;
        }

        @Override // com.finogeeks.lib.applet.f.d.a
        protected IOException b(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.finogeeks.lib.applet.f.d.a
        protected void i() {
            try {
                this.k.close();
            } catch (AssertionError e) {
                if (!n.a(e)) {
                    throw e;
                }
                n.a.log(Level.WARNING, "Failed to close timed out socket " + this.k, (Throwable) e);
            } catch (Exception e2) {
                n.a.log(Level.WARNING, "Failed to close timed out socket " + this.k, (Throwable) e2);
            }
        }
    }

    private n() {
    }

    public static e a(u uVar) {
        return new p(uVar);
    }

    public static u b(File file) {
        if (file != null) {
            return a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    private static com.finogeeks.lib.applet.f.d.a c(Socket socket) {
        return new c(socket);
    }

    public static d a(t tVar) {
        return new o(tVar);
    }

    public static t a(OutputStream outputStream) {
        return a(outputStream, new v());
    }

    public static u b(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                com.finogeeks.lib.applet.f.d.a aVarC = c(socket);
                return aVarC.a(a(socket.getInputStream(), aVarC));
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    private static t a(OutputStream outputStream, v vVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (vVar != null) {
            return new a(vVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static t a(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                com.finogeeks.lib.applet.f.d.a aVarC = c(socket);
                return aVarC.a(a(socket.getOutputStream(), aVarC));
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static u a(InputStream inputStream) {
        return a(inputStream, new v());
    }

    private static u a(InputStream inputStream, v vVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (vVar != null) {
            return new b(vVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static t a(File file) {
        if (file != null) {
            return a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
