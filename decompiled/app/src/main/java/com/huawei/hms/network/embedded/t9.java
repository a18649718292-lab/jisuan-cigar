package com.huawei.hms.network.embedded;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class t9 {
    public static final int a = 15;
    public static final int b = 31;
    public static final int c = 63;
    public static final int d = 127;
    public static final s9[] e = {new s9(s9.n, ""), new s9(s9.k, "GET"), new s9(s9.k, "POST"), new s9(s9.l, "/"), new s9(s9.l, "/index.html"), new s9(s9.m, "http"), new s9(s9.m, "https"), new s9(s9.j, "200"), new s9(s9.j, "204"), new s9(s9.j, "206"), new s9(s9.j, "304"), new s9(s9.j, "400"), new s9(s9.j, "404"), new s9(s9.j, "500"), new s9("accept-charset", ""), new s9("accept-encoding", "gzip, deflate"), new s9("accept-language", ""), new s9("accept-ranges", ""), new s9("accept", ""), new s9("access-control-allow-origin", ""), new s9("age", ""), new s9("allow", ""), new s9("authorization", ""), new s9("cache-control", ""), new s9("content-disposition", ""), new s9("content-encoding", ""), new s9("content-language", ""), new s9(j2.w, ""), new s9("content-location", ""), new s9("content-range", ""), new s9("content-type", ""), new s9("cookie", ""), new s9("date", ""), new s9("etag", ""), new s9("expect", ""), new s9("expires", ""), new s9(TypedValues.TransitionType.S_FROM, ""), new s9("host", ""), new s9("if-match", ""), new s9("if-modified-since", ""), new s9("if-none-match", ""), new s9("if-range", ""), new s9("if-unmodified-since", ""), new s9("last-modified", ""), new s9("link", ""), new s9("location", ""), new s9("max-forwards", ""), new s9("proxy-authenticate", ""), new s9("proxy-authorization", ""), new s9("range", ""), new s9("referer", ""), new s9("refresh", ""), new s9("retry-after", ""), new s9("server", ""), new s9("set-cookie", ""), new s9("strict-transport-security", ""), new s9(w9.l, ""), new s9("user-agent", ""), new s9("vary", ""), new s9("via", ""), new s9("www-authenticate", "")};
    public static final Map<eb, Integer> f = a();

    public static final class a {
        public final List<s9> a;
        public final db b;
        public final int c;
        public int d;
        public s9[] e;
        public int f;
        public int g;
        public int h;

        public a(int i, int i2, zb zbVar) {
            this.a = new ArrayList();
            s9[] s9VarArr = new s9[8];
            this.e = s9VarArr;
            this.f = s9VarArr.length - 1;
            this.g = 0;
            this.h = 0;
            this.c = i;
            this.d = i2;
            this.b = ob.a(zbVar);
        }

        public a(int i, zb zbVar) {
            this(i, i, zbVar);
        }

        private int a(int i) {
            return this.f + 1 + i;
        }

        private void a(int i, s9 s9Var) {
            this.a.add(s9Var);
            int i2 = s9Var.c;
            if (i != -1) {
                i2 -= this.e[a(i)].c;
            }
            int i3 = this.d;
            if (i2 > i3) {
                f();
                return;
            }
            int iB = b((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                s9[] s9VarArr = this.e;
                if (i4 > s9VarArr.length) {
                    s9[] s9VarArr2 = new s9[s9VarArr.length * 2];
                    System.arraycopy(s9VarArr, 0, s9VarArr2, s9VarArr.length, s9VarArr.length);
                    this.f = this.e.length - 1;
                    this.e = s9VarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = s9Var;
                this.g++;
            } else {
                this.e[i + a(i) + iB] = s9Var;
            }
            this.h += i2;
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
                    s9[] s9VarArr = this.e;
                    i -= s9VarArr[length].c;
                    this.h -= s9VarArr[length].c;
                    this.g--;
                    i3++;
                }
                s9[] s9VarArr2 = this.e;
                int i4 = i2 + 1;
                System.arraycopy(s9VarArr2, i4, s9VarArr2, i4 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        private eb c(int i) throws IOException {
            s9 s9Var;
            if (!d(i)) {
                int iA = a(i - t9.e.length);
                if (iA >= 0) {
                    s9[] s9VarArr = this.e;
                    if (iA < s9VarArr.length) {
                        s9Var = s9VarArr[iA];
                    }
                }
                throw new IOException("Header index too large " + (i + 1));
            }
            s9Var = t9.e[i];
            return s9Var.a;
        }

        private boolean d(int i) {
            return i >= 0 && i <= t9.e.length - 1;
        }

        private void e() {
            int i = this.d;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    f();
                } else {
                    b(i2 - i);
                }
            }
        }

        private void e(int i) throws IOException {
            if (d(i)) {
                this.a.add(t9.e[i]);
                return;
            }
            int iA = a(i - t9.e.length);
            if (iA >= 0) {
                s9[] s9VarArr = this.e;
                if (iA < s9VarArr.length) {
                    this.a.add(s9VarArr[iA]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void f() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private void f(int i) throws IOException {
            a(-1, new s9(c(i), c()));
        }

        private int g() throws IOException {
            return this.b.readByte() & UByte.MAX_VALUE;
        }

        private void g(int i) throws IOException {
            this.a.add(new s9(c(i), c()));
        }

        private void h() throws IOException {
            a(-1, new s9(t9.a(c()), c()));
        }

        private void i() throws IOException {
            this.a.add(new s9(t9.a(c()), c()));
        }

        public int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iG = g();
                if ((iG & 128) == 0) {
                    return i2 + (iG << i4);
                }
                i2 += (iG & 127) << i4;
                i4 += 7;
            }
        }

        public List<s9> a() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        public int b() {
            return this.d;
        }

        public eb c() throws IOException {
            int iG = g();
            boolean z = (iG & 128) == 128;
            int iA = a(iG, 127);
            return z ? eb.e(aa.b().a(this.b.g(iA))) : this.b.d(iA);
        }

        public void d() throws IOException {
            while (!this.b.i()) {
                byte b = this.b.readByte();
                int i = b & UByte.MAX_VALUE;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((b & ByteCompanionObject.MIN_VALUE) == 128) {
                    e(a(i, 127) - 1);
                } else if (i == 64) {
                    h();
                } else if ((b & 64) == 64) {
                    f(a(i, 63) - 1);
                } else if ((b & 32) == 32) {
                    int iA = a(i, 31);
                    this.d = iA;
                    if (iA < 0 || iA > this.c) {
                        throw new IOException("Invalid dynamic table size update " + this.d);
                    }
                    e();
                } else if (i == 16 || i == 0) {
                    i();
                } else {
                    g(a(i, 15) - 1);
                }
            }
        }
    }

    public static final class b {
        public static final int k = 4096;
        public static final int l = 16384;
        public final bb a;
        public final boolean b;
        public int c;
        public boolean d;
        public int e;
        public int f;
        public s9[] g;
        public int h;
        public int i;
        public int j;

        public b(int i, boolean z, bb bbVar) {
            this.c = Integer.MAX_VALUE;
            s9[] s9VarArr = new s9[8];
            this.g = s9VarArr;
            this.h = s9VarArr.length - 1;
            this.i = 0;
            this.j = 0;
            this.e = i;
            this.f = i;
            this.b = z;
            this.a = bbVar;
        }

        public b(bb bbVar) {
            this(4096, true, bbVar);
        }

        private void a() {
            int i = this.f;
            int i2 = this.j;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    b(i2 - i);
                }
            }
        }

        private void a(s9 s9Var) {
            int i = s9Var.c;
            int i2 = this.f;
            if (i > i2) {
                b();
                return;
            }
            b((this.j + i) - i2);
            int i3 = this.i + 1;
            s9[] s9VarArr = this.g;
            if (i3 > s9VarArr.length) {
                s9[] s9VarArr2 = new s9[s9VarArr.length * 2];
                System.arraycopy(s9VarArr, 0, s9VarArr2, s9VarArr.length, s9VarArr.length);
                this.h = this.g.length - 1;
                this.g = s9VarArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            this.g[i4] = s9Var;
            this.i++;
            this.j += i;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i2 = this.h;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    s9[] s9VarArr = this.g;
                    i -= s9VarArr[length].c;
                    this.j -= s9VarArr[length].c;
                    this.i--;
                    i3++;
                }
                s9[] s9VarArr2 = this.g;
                int i4 = i2 + 1;
                System.arraycopy(s9VarArr2, i4, s9VarArr2, i4 + i3, this.i);
                s9[] s9VarArr3 = this.g;
                int i5 = this.h + 1;
                Arrays.fill(s9VarArr3, i5, i5 + i3, (Object) null);
                this.h += i3;
            }
            return i3;
        }

        private void b() {
            Arrays.fill(this.g, (Object) null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        public void a(int i) {
            this.e = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.c = Math.min(this.c, iMin);
            }
            this.d = true;
            this.f = iMin;
            a();
        }

        public void a(int i, int i2, int i3) {
            int i4;
            bb bbVar;
            if (i < i2) {
                bbVar = this.a;
                i4 = i | i3;
            } else {
                this.a.writeByte(i3 | i2);
                i4 = i - i2;
                while (i4 >= 128) {
                    this.a.writeByte(128 | (i4 & 127));
                    i4 >>>= 7;
                }
                bbVar = this.a;
            }
            bbVar.writeByte(i4);
        }

        public void a(eb ebVar) throws IOException {
            int iJ;
            int i;
            if (!this.b || aa.b().a(ebVar) >= ebVar.j()) {
                iJ = ebVar.j();
                i = 0;
            } else {
                bb bbVar = new bb();
                aa.b().a(ebVar, bbVar);
                ebVar = bbVar.r();
                iJ = ebVar.j();
                i = 128;
            }
            a(iJ, 127, i);
            this.a.a(ebVar);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0071  */
        /* JADX WARN: Code duplicated, block: B:28:0x0079  */
        /* JADX WARN: Code duplicated, block: B:30:0x0085  */
        /* JADX WARN: Code duplicated, block: B:33:0x009a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x009c  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:55:0x0091 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[SYNTHETIC] */
        public void a(List<s9> list) throws IOException {
            int length;
            int length2;
            int i;
            int length3;
            if (this.d) {
                int i2 = this.c;
                if (i2 < this.f) {
                    a(i2, 31, 32);
                }
                this.d = false;
                this.c = Integer.MAX_VALUE;
                a(this.f, 31, 32);
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                s9 s9Var = list.get(i3);
                eb ebVarK = s9Var.a.k();
                eb ebVar = s9Var.b;
                Integer num = t9.f.get(ebVarK);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 > 1 && length2 < 8) {
                        if (Objects.equals(t9.e[iIntValue].b, ebVar)) {
                            length = length2;
                        } else if (Objects.equals(t9.e[length2].b, ebVar)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.g.length;
                            for (i = this.h + 1; i < length3; i++) {
                                if (!Objects.equals(this.g[i].a, ebVarK)) {
                                    if (Objects.equals(this.g[i].b, ebVar)) {
                                        length2 = (i - this.h) + t9.e.length;
                                        break;
                                    } else if (length == -1) {
                                        length = (i - this.h) + t9.e.length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            a(length2, 127, 128);
                        } else {
                            if (length == -1) {
                                this.a.writeByte(64);
                                a(ebVarK);
                            } else if (ebVarK.h(s9.d) || s9.n.equals(ebVarK)) {
                                a(length, 63, 64);
                            } else {
                                a(length, 15, 0);
                                a(ebVar);
                            }
                            a(ebVar);
                            a(s9Var);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.g.length;
                    while (i < length3) {
                        if (!Objects.equals(this.g[i].a, ebVarK)) {
                            if (Objects.equals(this.g[i].b, ebVar)) {
                                length2 = (i - this.h) + t9.e.length;
                                break;
                            } else if (length == -1) {
                                length = (i - this.h) + t9.e.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    a(length2, 127, 128);
                } else {
                    if (length == -1) {
                        this.a.writeByte(64);
                        a(ebVarK);
                    } else {
                        if (ebVarK.h(s9.d)) {
                        }
                        a(length, 63, 64);
                    }
                    a(ebVar);
                    a(s9Var);
                }
            }
        }
    }

    public static eb a(eb ebVar) throws IOException {
        int iJ = ebVar.j();
        for (int i = 0; i < iJ; i++) {
            byte bA = ebVar.a(i);
            if (bA >= 65 && bA <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + ebVar.n());
            }
        }
        return ebVar;
    }

    public static Map<eb, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(e.length);
        int i = 0;
        while (true) {
            s9[] s9VarArr = e;
            if (i >= s9VarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(s9VarArr[i].a)) {
                linkedHashMap.put(s9VarArr[i].a, Integer.valueOf(i));
            }
            i++;
        }
    }
}
