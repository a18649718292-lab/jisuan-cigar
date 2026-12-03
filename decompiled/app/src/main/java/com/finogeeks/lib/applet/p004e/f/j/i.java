package com.finogeeks.lib.applet.p004e.f.j;

import com.finogeeks.lib.applet.p004e.e.d;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: GunzippingOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class i extends FilterOutputStream {
    private static final ExecutorService c = Executors.newCachedThreadPool();
    private final Future<Void> b;

    /* JADX INFO: compiled from: GunzippingOutputStream.java */
    private static class a implements Callable<Void> {
        private final InputStream a;
        private final OutputStream b;

        public a(InputStream inputStream, OutputStream outputStream) {
            this.a = inputStream;
            this.b = outputStream;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws IOException {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(this.a);
            try {
                d.a(gZIPInputStream, this.b, new byte[1024]);
                return null;
            } finally {
                gZIPInputStream.close();
                this.b.close();
            }
        }
    }

    private i(OutputStream outputStream, Future<Void> future) {
        super(outputStream);
        this.b = future;
    }

    public static i a(OutputStream outputStream) {
        PipedInputStream pipedInputStream = new PipedInputStream();
        return new i(new PipedOutputStream(pipedInputStream), c.submit(new a(pipedInputStream, outputStream)));
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        try {
            super.close();
            a(this.b);
        } catch (Throwable th) {
            try {
                a(this.b);
            } catch (IOException unused) {
            }
            throw th;
        }
    }

    private static <T> T a(Future<T> future) throws Throwable {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                com.finogeeks.lib.applet.p004e.e.a.a(cause, IOException.class);
                com.finogeeks.lib.applet.p004e.e.a.a(cause);
                throw null;
            }
        }
    }
}
