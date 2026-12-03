package com.finogeeks.lib.applet.p004e.k;

import androidx.core.view.PointerIconCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte;

/* JADX INFO: compiled from: WebSocketSession.java */
/* JADX INFO: loaded from: classes.dex */
class i implements g {
    private final e a;
    private final k b;
    private final f c;
    private volatile boolean e;
    private AtomicBoolean d = new AtomicBoolean(false);
    private final d f = new a();
    private final j g = new b();

    /* JADX INFO: compiled from: WebSocketSession.java */
    class b implements j {
        b() {
        }

        @Override // com.finogeeks.lib.applet.p004e.k.j
        public void a(IOException iOException) {
            i.this.a(iOException);
        }

        @Override // com.finogeeks.lib.applet.p004e.k.j
        public void onSuccess() {
        }
    }

    public i(InputStream inputStream, OutputStream outputStream, f fVar) {
        this.a = new e(inputStream, fVar);
        this.b = new k(outputStream);
        this.c = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i, String str) {
        a(com.finogeeks.lib.applet.p004e.k.b.a(i, str));
        d();
    }

    private boolean e() {
        if (b()) {
            return false;
        }
        a(new IOException("Session is closed"));
        return true;
    }

    void d() {
        this.e = true;
    }

    void b(int i, String str) {
        if (this.d.getAndSet(false)) {
            this.c.a(this, i, str);
        }
    }

    void c() {
        if (this.d.getAndSet(true)) {
            return;
        }
        this.c.a(this);
    }

    public boolean b() {
        return this.d.get();
    }

    public void a() throws IOException {
        c();
        try {
            this.a.a(this.f);
        } catch (EOFException unused) {
            b(PointerIconCompat.TYPE_COPY, "EOF while reading");
        } catch (IOException e) {
            b(1006, null);
            throw e;
        }
    }

    /* JADX INFO: compiled from: WebSocketSession.java */
    class a implements d {
        a() {
        }

        private void b(byte[] bArr, int i) {
            int i2;
            String str;
            if (i >= 2) {
                i2 = ((bArr[0] & UByte.MAX_VALUE) << 8) | (bArr[1] & UByte.MAX_VALUE);
                str = i > 2 ? new String(bArr, 2, i - 2) : null;
            } else {
                i2 = 1006;
                str = "Unparseable close frame";
            }
            if (!i.this.e) {
                i.this.c(1000, "Received close frame");
            }
            i.this.b(i2, str);
        }

        private void c(byte[] bArr, int i) {
            i.this.a(com.finogeeks.lib.applet.p004e.k.b.a(bArr, i));
        }

        private void d(byte[] bArr, int i) {
        }

        private void e(byte[] bArr, int i) {
            i.this.c.a(i.this, new String(bArr, 0, i));
        }

        @Override // com.finogeeks.lib.applet.p004e.k.d
        public void a(byte b, byte[] bArr, int i) {
            if (b == 1) {
                e(bArr, i);
            }
            if (b == 2) {
                a(bArr, i);
                return;
            }
            switch (b) {
                case 8:
                    b(bArr, i);
                    break;
                case 9:
                    c(bArr, i);
                    break;
                case 10:
                    d(bArr, i);
                    break;
                default:
                    i.this.a(new IOException("Unsupported frame opcode=" + ((int) b)));
                    break;
            }
        }

        private void a(byte[] bArr, int i) {
            i.this.c.a(i.this, bArr, i);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.k.g
    public void a(String str) {
        a(com.finogeeks.lib.applet.p004e.k.b.a(str));
    }

    @Override // com.finogeeks.lib.applet.p004e.k.g
    public void a(int i, String str) {
        c(i, str);
        b(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.finogeeks.lib.applet.p004e.k.a aVar) {
        if (e()) {
            return;
        }
        this.b.a(aVar, this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IOException iOException) {
        this.c.a(this, iOException);
    }
}
