package com.huawei.hms.network.embedded;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class ob {
    public static final Logger a = Logger.getLogger(ob.class.getName());

    public class a implements yb {
        public final /* synthetic */ ac a;
        public final /* synthetic */ OutputStream b;

        public a(ac acVar, OutputStream outputStream) {
            this.a = acVar;
            this.b = outputStream;
        }

        @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            this.b.close();
        }

        @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
        public void flush() throws IOException {
            this.b.flush();
        }

        @Override // com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return this.a;
        }

        public String toString() {
            return "sink(" + this.b + ")";
        }

        @Override // com.huawei.hms.network.embedded.yb
        public void write(bb bbVar, long j) throws IOException {
            cc.a(bbVar.b, 0L, j);
            while (j > 0) {
                this.a.throwIfReached();
                vb vbVar = bbVar.a;
                int iMin = (int) Math.min(j, vbVar.c - vbVar.b);
                this.b.write(vbVar.a, vbVar.b, iMin);
                vbVar.b += iMin;
                long j2 = iMin;
                j -= j2;
                bbVar.b -= j2;
                if (vbVar.b == vbVar.c) {
                    bbVar.a = vbVar.b();
                    wb.a(vbVar);
                }
            }
        }
    }

    public class b implements zb {
        public final /* synthetic */ ac a;
        public final /* synthetic */ InputStream b;

        public b(ac acVar, InputStream inputStream) {
            this.a = acVar;
            this.b = inputStream;
        }

        @Override // com.huawei.hms.network.embedded.zb, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.huawei.hms.network.embedded.yb
        public void close() throws IOException {
            this.b.close();
        }

        @Override // com.huawei.hms.network.embedded.zb
        public long read(bb bbVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.a.throwIfReached();
                vb vbVarE = bbVar.e(1);
                int i = this.b.read(vbVarE.a, vbVarE.c, (int) Math.min(j, 8192 - vbVarE.c));
                if (i != -1) {
                    vbVarE.c += i;
                    long j2 = i;
                    bbVar.b += j2;
                    return j2;
                }
                if (vbVarE.b != vbVarE.c) {
                    return -1L;
                }
                bbVar.a = vbVarE.b();
                wb.a(vbVarE);
                return -1L;
            } catch (AssertionError e) {
                if (ob.a(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // com.huawei.hms.network.embedded.zb, com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return this.a;
        }

        public String toString() {
            return "source(" + this.b + ")";
        }
    }

    public class c implements yb {
        @Override // com.huawei.hms.network.embedded.yb, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
        }

        @Override // com.huawei.hms.network.embedded.yb, java.io.Flushable
        public void flush() throws IOException {
        }

        @Override // com.huawei.hms.network.embedded.yb
        public ac timeout() {
            return ac.d;
        }

        @Override // com.huawei.hms.network.embedded.yb
        public void write(bb bbVar, long j) throws IOException {
            bbVar.skip(j);
        }
    }

    public class d extends za {
        public final /* synthetic */ Socket l;

        public d(Socket socket) {
            this.l = socket;
        }

        @Override // com.huawei.hms.network.embedded.za
        public IOException newTimeoutException(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.huawei.hms.network.embedded.za
        public void timedOut() {
            Level level;
            StringBuilder sb;
            Logger logger;
            Throwable th;
            try {
                this.l.close();
            } catch (AssertionError e) {
                if (!ob.a(e)) {
                    throw e;
                }
                Logger logger2 = ob.a;
                level = Level.WARNING;
                sb = new StringBuilder("Failed to close timed out socket ");
                th = e;
                logger = logger2;
                sb.append(this.l);
                logger.log(level, sb.toString(), th);
            } catch (Exception e2) {
                Logger logger3 = ob.a;
                level = Level.WARNING;
                sb = new StringBuilder("Failed to close timed out socket ");
                th = e2;
                logger = logger3;
                sb.append(this.l);
                logger.log(level, sb.toString(), th);
            }
        }
    }

    public static cb a(yb ybVar) {
        return new tb(ybVar);
    }

    public static db a(zb zbVar) {
        return new ub(zbVar);
    }

    public static yb a() {
        return new c();
    }

    public static yb a(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static yb a(OutputStream outputStream) {
        return a(outputStream, new ac());
    }

    public static yb a(OutputStream outputStream, ac acVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (acVar != null) {
            return new a(acVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static yb a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        za zaVarC = c(socket);
        return zaVarC.a(a(socket.getOutputStream(), zaVarC));
    }

    public static yb a(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static zb a(InputStream inputStream) {
        return a(inputStream, new ac());
    }

    public static zb a(InputStream inputStream, ac acVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (acVar != null) {
            return new b(acVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static yb b(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static zb b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        za zaVarC = c(socket);
        return zaVarC.a(a(socket.getInputStream(), zaVarC));
    }

    public static zb b(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static za c(Socket socket) {
        return new d(socket);
    }

    public static zb c(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }
}
