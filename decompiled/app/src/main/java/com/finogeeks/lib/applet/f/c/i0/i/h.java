package com.finogeeks.lib.applet.f.c.i0.i;

import com.finogeeks.lib.applet.f.d.u;
import com.finogeeks.lib.applet.f.d.v;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.UShort;

/* JADX INFO: compiled from: Http2Reader.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements Closeable {
    static final Logger f = Logger.getLogger(e.class.getName());
    private final com.finogeeks.lib.applet.f.d.e b;
    private final a c;
    private final boolean d;
    final d.a e;

    /* JADX INFO: compiled from: Http2Reader.java */
    static final class a implements u {
        private final com.finogeeks.lib.applet.f.d.e b;
        int c;
        byte d;
        int e;
        int f;
        short g;

        a(com.finogeeks.lib.applet.f.d.e eVar) {
            this.b = eVar;
        }

        private void a() throws IOException {
            int i = this.e;
            int iA = h.a(this.b);
            this.f = iA;
            this.c = iA;
            byte b = (byte) (this.b.readByte() & UByte.MAX_VALUE);
            this.d = (byte) (this.b.readByte() & UByte.MAX_VALUE);
            if (h.f.isLoggable(Level.FINE)) {
                h.f.fine(e.a(true, this.e, this.c, b, this.d));
            }
            int i2 = this.b.readInt() & Integer.MAX_VALUE;
            this.e = i2;
            if (b != 9) {
                e.b("%s != TYPE_CONTINUATION", Byte.valueOf(b));
                throw null;
            }
            if (i2 == i) {
                return;
            }
            e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c cVar, long j) throws IOException {
            while (true) {
                int i = this.f;
                if (i != 0) {
                    long jC = this.b.c(cVar, Math.min(j, i));
                    if (jC == -1) {
                        return -1L;
                    }
                    this.f = (int) (((long) this.f) - jC);
                    return jC;
                }
                this.b.skip(this.g);
                this.g = (short) 0;
                if ((this.d & 4) != 0) {
                    return -1L;
                }
                a();
            }
        }

        @Override // com.finogeeks.lib.applet.f.d.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // com.finogeeks.lib.applet.f.d.u
        public v g() {
            return this.b.g();
        }
    }

    /* JADX INFO: compiled from: Http2Reader.java */
    interface b {
        void a();

        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<c> list);

        void a(int i, long j);

        void a(int i, com.finogeeks.lib.applet.f.c.i0.i.b bVar);

        void a(int i, com.finogeeks.lib.applet.f.c.i0.i.b bVar, com.finogeeks.lib.applet.f.d.f fVar);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<c> list);

        void a(boolean z, int i, com.finogeeks.lib.applet.f.d.e eVar, int i2);

        void a(boolean z, m mVar);
    }

    h(com.finogeeks.lib.applet.f.d.e eVar, boolean z) {
        this.b = eVar;
        this.d = z;
        a aVar = new a(eVar);
        this.c = aVar;
        this.e = new d.a(4096, aVar);
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
        int i3 = this.b.readInt();
        int i4 = this.b.readInt();
        int i5 = i - 8;
        com.finogeeks.lib.applet.f.c.i0.i.b bVarA = com.finogeeks.lib.applet.f.c.i0.i.b.a(i4);
        if (bVarA == null) {
            e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
            throw null;
        }
        com.finogeeks.lib.applet.f.d.f fVarD = com.finogeeks.lib.applet.f.d.f.f;
        if (i5 > 0) {
            fVarD = this.b.d(i5);
        }
        bVar.a(i3, bVarA, fVarD);
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z = (b2 & 1) != 0;
        short s = (b2 & 8) != 0 ? (short) (this.b.readByte() & UByte.MAX_VALUE) : (short) 0;
        if ((b2 & 32) != 0) {
            a(bVar, i2);
            i -= 5;
        }
        bVar.a(z, i2, -1, a(a(i, b2, s), s, b2, i2));
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            e.b("TYPE_PING length != 8: %s", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            e.b("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        bVar.a((b2 & 1) != 0, this.b.readInt(), this.b.readInt());
    }

    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            a(bVar, i2);
        } else {
            e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
            throw null;
        }
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s = (b2 & 8) != 0 ? (short) (this.b.readByte() & UByte.MAX_VALUE) : (short) 0;
        bVar.a(i2, this.b.readInt() & Integer.MAX_VALUE, a(a(i - 4, b2, s), s, b2, i2));
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            throw null;
        }
        if (i2 == 0) {
            e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        int i3 = this.b.readInt();
        com.finogeeks.lib.applet.f.c.i0.i.b bVarA = com.finogeeks.lib.applet.f.c.i0.i.b.a(i3);
        if (bVarA != null) {
            bVar.a(i2, bVarA);
        } else {
            e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
            throw null;
        }
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        }
        if ((b2 & 1) != 0) {
            if (i == 0) {
                bVar.a();
                return;
            } else {
                e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                throw null;
            }
        }
        if (i % 6 != 0) {
            e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
            throw null;
        }
        m mVar = new m();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int i4 = this.b.readShort() & UShort.MAX_VALUE;
            int i5 = this.b.readInt();
            if (i4 == 2) {
                if (i5 != 0 && i5 != 1) {
                    e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                    throw null;
                }
            } else if (i4 == 3) {
                i4 = 4;
            } else if (i4 != 4) {
                if (i4 == 5 && (i5 < 16384 || i5 > 16777215)) {
                    e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i5));
                    throw null;
                }
            } else {
                if (i5 < 0) {
                    e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    throw null;
                }
                i4 = 7;
            }
            mVar.a(i4, i5);
        }
        bVar.a(false, mVar);
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
            throw null;
        }
        long j = ((long) this.b.readInt()) & 2147483647L;
        if (j != 0) {
            bVar.a(i2, j);
        } else {
            e.b("windowSizeIncrement was 0", Long.valueOf(j));
            throw null;
        }
    }

    public void a(b bVar) throws IOException {
        if (this.d) {
            if (a(true, bVar)) {
                return;
            }
            e.b("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
        com.finogeeks.lib.applet.f.d.f fVarD = this.b.d(e.a.e());
        Logger logger = f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(com.finogeeks.lib.applet.f.c.i0.c.a("<< CONNECTION %s", fVarD.b()));
        }
        if (e.a.equals(fVarD)) {
            return;
        }
        e.b("Expected a connection header but was %s", fVarD.h());
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.b.h(9L);
            int iA = a(this.b);
            if (iA < 0 || iA > 16384) {
                e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iA));
                throw null;
            }
            byte b2 = (byte) (this.b.readByte() & UByte.MAX_VALUE);
            if (z && b2 != 4) {
                e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(b2));
                throw null;
            }
            byte b3 = (byte) (this.b.readByte() & UByte.MAX_VALUE);
            int i = this.b.readInt() & Integer.MAX_VALUE;
            Logger logger = f;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, i, iA, b2, b3));
            }
            switch (b2) {
                case 0:
                    a(bVar, iA, b3, i);
                    return true;
                case 1:
                    c(bVar, iA, b3, i);
                    return true;
                case 2:
                    e(bVar, iA, b3, i);
                    return true;
                case 3:
                    g(bVar, iA, b3, i);
                    return true;
                case 4:
                    h(bVar, iA, b3, i);
                    return true;
                case 5:
                    f(bVar, iA, b3, i);
                    return true;
                case 6:
                    d(bVar, iA, b3, i);
                    return true;
                case 7:
                    b(bVar, iA, b3, i);
                    return true;
                case 8:
                    i(bVar, iA, b3, i);
                    return true;
                default:
                    this.b.skip(iA);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private List<c> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.c;
        aVar.f = i;
        aVar.c = i;
        aVar.g = s;
        aVar.d = b2;
        aVar.e = i2;
        this.e.c();
        return this.e.a();
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
            throw null;
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) == 0) {
            short s = (b2 & 8) != 0 ? (short) (this.b.readByte() & UByte.MAX_VALUE) : (short) 0;
            bVar.a(z, i2, this.b, a(i, b2, s));
            this.b.skip(s);
            return;
        }
        e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        throw null;
    }

    private void a(b bVar, int i) {
        int i2 = this.b.readInt();
        bVar.a(i, i2 & Integer.MAX_VALUE, (this.b.readByte() & UByte.MAX_VALUE) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    static int a(com.finogeeks.lib.applet.f.d.e eVar) {
        return (eVar.readByte() & UByte.MAX_VALUE) | ((eVar.readByte() & UByte.MAX_VALUE) << 16) | ((eVar.readByte() & UByte.MAX_VALUE) << 8);
    }

    static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }
}
