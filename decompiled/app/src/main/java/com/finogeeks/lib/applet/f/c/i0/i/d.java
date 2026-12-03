package com.finogeeks.lib.applet.f.c.i0.i;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.f.d.u;
import com.huawei.hms.network.embedded.j2;
import com.huawei.hms.network.embedded.w9;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Hpack.java */
/* JADX INFO: loaded from: classes.dex */
final class d {
    static final c[] a = {new c(c.i, ""), new c(c.f, "GET"), new c(c.f, "POST"), new c(c.g, "/"), new c(c.g, "/index.html"), new c(c.h, "http"), new c(c.h, "https"), new c(c.e, "200"), new c(c.e, "204"), new c(c.e, "206"), new c(c.e, "304"), new c(c.e, "400"), new c(c.e, "404"), new c(c.e, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c(j2.w, ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c(TypedValues.TransitionType.S_FROM, ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c(w9.l, ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
    static final Map<com.finogeeks.lib.applet.f.d.f, Integer> b = a();

    /* JADX INFO: compiled from: Hpack.java */
    static final class a {
        private final List<c> a;
        private final com.finogeeks.lib.applet.f.d.e b;
        private final int c;
        private int d;
        c[] e;
        int f;
        int g;
        int h;

        a(int i, u uVar) {
            this(i, i, uVar);
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    c[] cVarArr = this.e;
                    i -= cVarArr[length].c;
                    this.h -= cVarArr[length].c;
                    this.g--;
                    i3++;
                }
                c[] cVarArr2 = this.e;
                int i4 = i2 + 1;
                System.arraycopy(cVarArr2, i4, cVarArr2, i4 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        private void d() {
            int i = this.d;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    e();
                } else {
                    b(i2 - i);
                }
            }
        }

        private void e() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private void f(int i) {
            a(-1, new c(c(i), b()));
        }

        private void g(int i) throws IOException {
            this.a.add(new c(c(i), b()));
        }

        private void h() throws IOException {
            this.a.add(new c(d.a(b()), b()));
        }

        public List<c> a() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        void c() throws IOException {
            while (!this.b.m()) {
                byte b = this.b.readByte();
                int i = b & UByte.MAX_VALUE;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((b & ByteCompanionObject.MIN_VALUE) == 128) {
                    e(a(i, 127) - 1);
                } else if (i == 64) {
                    g();
                } else if ((b & 64) == 64) {
                    f(a(i, 63) - 1);
                } else if ((b & 32) == 32) {
                    int iA = a(i, 31);
                    this.d = iA;
                    if (iA < 0 || iA > this.c) {
                        throw new IOException("Invalid dynamic table size update " + this.d);
                    }
                    d();
                } else if (i == 16 || i == 0) {
                    h();
                } else {
                    g(a(i, 15) - 1);
                }
            }
        }

        a(int i, int i2, u uVar) {
            this.a = new ArrayList();
            c[] cVarArr = new c[8];
            this.e = cVarArr;
            this.f = cVarArr.length - 1;
            this.g = 0;
            this.h = 0;
            this.c = i;
            this.d = i2;
            this.b = com.finogeeks.lib.applet.f.d.n.a(uVar);
        }

        private int a(int i) {
            return this.f + 1 + i;
        }

        private void a(int i, c cVar) {
            this.a.add(cVar);
            int i2 = cVar.c;
            if (i != -1) {
                i2 -= this.e[a(i)].c;
            }
            int i3 = this.d;
            if (i2 > i3) {
                e();
                return;
            }
            int iB = b((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                c[] cVarArr = this.e;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f = this.e.length - 1;
                    this.e = cVarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = cVar;
                this.g++;
            } else {
                this.e[i + a(i) + iB] = cVar;
            }
            this.h += i2;
        }

        private int f() {
            return this.b.readByte() & UByte.MAX_VALUE;
        }

        private void g() {
            a(-1, new c(d.a(b()), b()));
        }

        private void e(int i) throws IOException {
            if (d(i)) {
                this.a.add(d.a[i]);
                return;
            }
            int iA = a(i - d.a.length);
            if (iA >= 0) {
                c[] cVarArr = this.e;
                if (iA < cVarArr.length) {
                    this.a.add(cVarArr[iA]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private boolean d(int i) {
            return i >= 0 && i <= d.a.length - 1;
        }

        com.finogeeks.lib.applet.f.d.f b() {
            int iF = f();
            boolean z = (iF & 128) == 128;
            int iA = a(iF, 127);
            if (z) {
                return com.finogeeks.lib.applet.f.d.f.a(k.b().a(this.b.f(iA)));
            }
            return this.b.d(iA);
        }

        private com.finogeeks.lib.applet.f.d.f c(int i) throws IOException {
            if (d(i)) {
                return d.a[i].a;
            }
            int iA = a(i - d.a.length);
            if (iA >= 0) {
                c[] cVarArr = this.e;
                if (iA < cVarArr.length) {
                    return cVarArr[iA].a;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        int a(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iF = f();
                if ((iF & 128) == 0) {
                    return i2 + (iF << i4);
                }
                i2 += (iF & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* JADX INFO: compiled from: Hpack.java */
    static final class b {
        private final com.finogeeks.lib.applet.f.d.c a;
        private final boolean b;
        private int c;
        private boolean d;
        int e;
        c[] f;
        int g;
        int h;
        int i;

        b(com.finogeeks.lib.applet.f.d.c cVar) {
            this(4096, true, cVar);
        }

        private void a(c cVar) {
            int i = cVar.c;
            int i2 = this.e;
            if (i > i2) {
                b();
                return;
            }
            b((this.i + i) - i2);
            int i3 = this.h + 1;
            c[] cVarArr = this.f;
            if (i3 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.g = this.f.length - 1;
                this.f = cVarArr2;
            }
            int i4 = this.g;
            this.g = i4 - 1;
            this.f[i4] = cVar;
            this.h++;
            this.i += i;
        }

        private void b() {
            Arrays.fill(this.f, (Object) null);
            this.g = this.f.length - 1;
            this.h = 0;
            this.i = 0;
        }

        b(int i, boolean z, com.finogeeks.lib.applet.f.d.c cVar) {
            this.c = Integer.MAX_VALUE;
            c[] cVarArr = new c[8];
            this.f = cVarArr;
            this.g = cVarArr.length - 1;
            this.h = 0;
            this.i = 0;
            this.e = i;
            this.b = z;
            this.a = cVar;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f.length;
                while (true) {
                    length--;
                    i2 = this.g;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    c[] cVarArr = this.f;
                    i -= cVarArr[length].c;
                    this.i -= cVarArr[length].c;
                    this.h--;
                    i3++;
                }
                c[] cVarArr2 = this.f;
                int i4 = i2 + 1;
                System.arraycopy(cVarArr2, i4, cVarArr2, i4 + i3, this.h);
                c[] cVarArr3 = this.f;
                int i5 = this.g + 1;
                Arrays.fill(cVarArr3, i5, i5 + i3, (Object) null);
                this.g += i3;
            }
            return i3;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0071  */
        /* JADX WARN: Code duplicated, block: B:28:0x0079  */
        /* JADX WARN: Code duplicated, block: B:30:0x0085  */
        /* JADX WARN: Code duplicated, block: B:33:0x009a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x009c  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:55:0x0091 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[SYNTHETIC] */
        void a(List<c> list) {
            int length;
            int length2;
            int i;
            int length3;
            if (this.d) {
                int i2 = this.c;
                if (i2 < this.e) {
                    a(i2, 31, 32);
                }
                this.d = false;
                this.c = Integer.MAX_VALUE;
                a(this.e, 31, 32);
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c cVar = list.get(i3);
                com.finogeeks.lib.applet.f.d.f fVarF = cVar.a.f();
                com.finogeeks.lib.applet.f.d.f fVar = cVar.b;
                Integer num = d.b.get(fVarF);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 > 1 && length2 < 8) {
                        if (com.finogeeks.lib.applet.f.c.i0.c.a(d.a[iIntValue].b, fVar)) {
                            length = length2;
                        } else if (com.finogeeks.lib.applet.f.c.i0.c.a(d.a[length2].b, fVar)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.f.length;
                            for (i = this.g + 1; i < length3; i++) {
                                if (!com.finogeeks.lib.applet.f.c.i0.c.a(this.f[i].a, fVarF)) {
                                    if (com.finogeeks.lib.applet.f.c.i0.c.a(this.f[i].b, fVar)) {
                                        length2 = (i - this.g) + d.a.length;
                                        break;
                                    } else if (length == -1) {
                                        length = (i - this.g) + d.a.length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            a(length2, 127, 128);
                        } else if (length == -1) {
                            this.a.writeByte(64);
                            a(fVarF);
                            a(fVar);
                            a(cVar);
                        } else if (!fVarF.b(c.d) && !c.i.equals(fVarF)) {
                            a(length, 15, 0);
                            a(fVar);
                        } else {
                            a(length, 63, 64);
                            a(fVar);
                            a(cVar);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.f.length;
                    while (i < length3) {
                        if (!com.finogeeks.lib.applet.f.c.i0.c.a(this.f[i].a, fVarF)) {
                            if (com.finogeeks.lib.applet.f.c.i0.c.a(this.f[i].b, fVar)) {
                                length2 = (i - this.g) + d.a.length;
                                break;
                            } else if (length == -1) {
                                length = (i - this.g) + d.a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    a(length2, 127, 128);
                } else if (length == -1) {
                    this.a.writeByte(64);
                    a(fVarF);
                    a(fVar);
                    a(cVar);
                } else if (!fVarF.b(c.d)) {
                    a(length, 63, 64);
                    a(fVar);
                    a(cVar);
                } else {
                    a(length, 63, 64);
                    a(fVar);
                    a(cVar);
                }
            }
        }

        void a(int i, int i2, int i3) {
            if (i < i2) {
                this.a.writeByte(i | i3);
                return;
            }
            this.a.writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.a.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.a.writeByte(i4);
        }

        void a(com.finogeeks.lib.applet.f.d.f fVar) {
            if (this.b && k.b().a(fVar) < fVar.e()) {
                com.finogeeks.lib.applet.f.d.c cVar = new com.finogeeks.lib.applet.f.d.c();
                k.b().a(fVar, cVar);
                com.finogeeks.lib.applet.f.d.f fVarS = cVar.s();
                a(fVarS.e(), 127, 128);
                this.a.a(fVarS);
                return;
            }
            a(fVar.e(), 127, 0);
            this.a.a(fVar);
        }

        void a(int i) {
            int iMin = Math.min(i, 16384);
            int i2 = this.e;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.c = Math.min(this.c, iMin);
            }
            this.d = true;
            this.e = iMin;
            a();
        }

        private void a() {
            int i = this.e;
            int i2 = this.i;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    b(i2 - i);
                }
            }
        }
    }

    private static Map<com.finogeeks.lib.applet.f.d.f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i = 0;
        while (true) {
            c[] cVarArr = a;
            if (i >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i].a)) {
                linkedHashMap.put(cVarArr[i].a, Integer.valueOf(i));
            }
            i++;
        }
    }

    static com.finogeeks.lib.applet.f.d.f a(com.finogeeks.lib.applet.f.d.f fVar) throws IOException {
        int iE = fVar.e();
        for (int i = 0; i < iE; i++) {
            byte bA = fVar.a(i);
            if (bA >= 65 && bA <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.h());
            }
        }
        return fVar;
    }
}
