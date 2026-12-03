package com.finogeeks.lib.applet.f.c.i0.l;

import com.finogeeks.lib.applet.f.d.e;
import com.finogeeks.lib.applet.f.d.f;
import com.umeng.analytics.pro.dn;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: WebSocketReader.java */
/* JADX INFO: loaded from: classes.dex */
final class c {
    final boolean a;
    final e b;
    final a c;
    boolean d;
    int e;
    long f;
    boolean g;
    boolean h;
    private final com.finogeeks.lib.applet.f.d.c i = new com.finogeeks.lib.applet.f.d.c();
    private final com.finogeeks.lib.applet.f.d.c j = new com.finogeeks.lib.applet.f.d.c();
    private final byte[] k;
    private final com.finogeeks.lib.applet.f.d.c.C0079c l;

    /* JADX INFO: compiled from: WebSocketReader.java */
    public interface a {
        void b(int i, String str);

        void b(f fVar);

        void b(String str);

        void c(f fVar);

        void d(f fVar);
    }

    c(boolean z, e eVar, a aVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        }
        if (aVar == null) {
            throw new NullPointerException("frameCallback == null");
        }
        this.a = z;
        this.b = eVar;
        this.c = aVar;
        this.k = z ? null : new byte[4];
        this.l = z ? null : new com.finogeeks.lib.applet.f.d.c.C0079c();
    }

    private void b() throws ProtocolException {
        short s;
        String strT;
        long j = this.f;
        if (j > 0) {
            this.b.a(this.i, j);
            if (!this.a) {
                this.i.a(this.l);
                this.l.a(0L);
                b.a(this.l, this.k);
                this.l.close();
            }
        }
        switch (this.e) {
            case 8:
                long jV = this.i.v();
                if (jV == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (jV != 0) {
                    s = this.i.readShort();
                    strT = this.i.t();
                    String strA = b.a(s);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s = 1005;
                    strT = "";
                }
                this.c.b(s, strT);
                this.d = true;
                return;
            case 9:
                this.c.c(this.i.s());
                return;
            case 10:
                this.c.b(this.i.s());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.e));
        }
    }

    private void c() throws IOException {
        if (this.d) {
            throw new IOException("closed");
        }
        long jF = this.b.g().f();
        this.b.g().b();
        try {
            byte b = this.b.readByte();
            this.b.g().a(jF, TimeUnit.NANOSECONDS);
            this.e = b & dn.m;
            boolean z = (b & ByteCompanionObject.MIN_VALUE) != 0;
            this.g = z;
            boolean z2 = (b & 8) != 0;
            this.h = z2;
            if (z2 && !z) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z3 = (b & 64) != 0;
            boolean z4 = (b & 32) != 0;
            boolean z5 = (b & dn.n) != 0;
            if (z3 || z4 || z5) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            byte b2 = this.b.readByte();
            boolean z6 = (b2 & ByteCompanionObject.MIN_VALUE) != 0;
            boolean z7 = this.a;
            if (z6 == z7) {
                throw new ProtocolException(z7 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j = b2 & ByteCompanionObject.MAX_VALUE;
            this.f = j;
            if (j == 126) {
                this.f = ((long) this.b.readShort()) & 65535;
            } else if (j == 127) {
                long j2 = this.b.readLong();
                this.f = j2;
                if (j2 < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.h && this.f > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z6) {
                this.b.readFully(this.k);
            }
        } catch (Throwable th) {
            this.b.g().a(jF, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private void d() throws IOException {
        while (!this.d) {
            long j = this.f;
            if (j > 0) {
                this.b.a(this.j, j);
                if (!this.a) {
                    this.j.a(this.l);
                    this.l.a(this.j.v() - this.f);
                    b.a(this.l, this.k);
                    this.l.close();
                }
            }
            if (this.g) {
                return;
            }
            f();
            if (this.e != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.e));
            }
        }
        throw new IOException("closed");
    }

    private void e() throws IOException {
        int i = this.e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
        d();
        if (i == 1) {
            this.c.b(this.j.t());
        } else {
            this.c.d(this.j.s());
        }
    }

    private void f() throws IOException {
        while (!this.d) {
            c();
            if (!this.h) {
                return;
            } else {
                b();
            }
        }
    }

    void a() throws IOException {
        c();
        if (this.h) {
            b();
        } else {
            e();
        }
    }
}
