package com.dothantech.h.d.b;

import com.dothantech.h.g;
import com.huawei.hms.network.embedded.g4;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MinimalEncoder.java */
/* JADX INFO: loaded from: classes.dex */
final class e {
    private final String a;
    private final boolean b;
    private final com.dothantech.h.a.d c;
    private final com.dothantech.h.d.a.a d;

    /* JADX INFO: compiled from: MinimalEncoder.java */
    enum c {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String d;

        c(String str) {
            this.d = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.d;
        }
    }

    e(String str, Charset charset, boolean z, com.dothantech.h.d.a.a aVar) {
        this.a = str;
        this.b = z;
        this.c = new com.dothantech.h.a.d(str, charset, -1);
        this.d = aVar;
    }

    final b a(com.dothantech.h.d.a.c cVar) {
        if (cVar == null) {
            com.dothantech.h.d.a.c[] cVarArr = {a(c.SMALL), a(c.MEDIUM), a(c.LARGE)};
            b[] bVarArr = {c(cVarArr[0]), c(cVarArr[1]), c(cVarArr[2])};
            int i = Integer.MAX_VALUE;
            int i2 = -1;
            for (int i3 = 0; i3 < 3; i3++) {
                int iA = bVarArr[i3].a();
                if (com.dothantech.h.d.b.b.a(iA, cVarArr[i3], this.d) && iA < i) {
                    i2 = i3;
                    i = iA;
                }
            }
            if (i2 < 0) {
                throw new g("Data too big for any version");
            }
            return bVarArr[i2];
        }
        b bVarC = c(cVar);
        if (com.dothantech.h.d.b.b.a(bVarC.a(), a(b(bVarC.b())), this.d)) {
            return bVarC;
        }
        throw new g("Data too big for version" + cVar);
    }

    static c b(com.dothantech.h.d.a.c cVar) {
        if (cVar.a() <= 9) {
            return c.SMALL;
        }
        return cVar.a() <= 26 ? c.MEDIUM : c.LARGE;
    }

    private static com.dothantech.h.d.a.c a(c cVar) {
        int i = f.a[cVar.ordinal()];
        if (i == 1) {
            return com.dothantech.h.d.a.c.a(9);
        }
        if (i == 2) {
            return com.dothantech.h.d.a.c.a(26);
        }
        return com.dothantech.h.d.a.c.a(40);
    }

    private static boolean a(com.dothantech.h.d.a.b bVar, char c2) {
        int i = f.b[bVar.ordinal()];
        if (i == 1) {
            return com.dothantech.h.d.b.b.a(String.valueOf(c2));
        }
        if (i == 2) {
            return com.dothantech.h.d.b.b.a(c2) != -1;
        }
        if (i != 3) {
            return i == 4;
        }
        return c2 >= '0' && c2 <= '9';
    }

    private static void a(a[][][] aVarArr, int i, a aVar) {
        int i2;
        a[] aVarArr2 = aVarArr[i + aVar.d][aVar.c];
        com.dothantech.h.d.a.b bVar = aVar.a;
        char c2 = 0;
        if (bVar != null && (i2 = f.b[bVar.ordinal()]) != 1) {
            c2 = 2;
            if (i2 == 2) {
                c2 = 1;
            } else if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("Illegal mode " + bVar);
                }
                c2 = 3;
            }
        }
        a aVar2 = aVarArr2[c2];
        if (aVar2 == null || aVar2.f > aVar.f) {
            aVarArr2[c2] = aVar;
        }
    }

    private void a(com.dothantech.h.d.a.c cVar, a[][][] aVarArr, int i, a aVar) {
        int i2;
        int iA = this.c.a();
        int iB = this.c.b();
        if (iB < 0 || !this.c.a(this.a.charAt(i), iB)) {
            iB = 0;
        } else {
            iA = iB + 1;
        }
        int i3 = iA;
        for (int i4 = iB; i4 < i3; i4++) {
            if (this.c.a(this.a.charAt(i), i4)) {
                a(aVarArr, i, new a(this, com.dothantech.h.d.a.b.BYTE, i, i4, 1, aVar, cVar, (byte) 0));
            }
        }
        if (a(com.dothantech.h.d.a.b.KANJI, this.a.charAt(i))) {
            a(aVarArr, i, new a(this, com.dothantech.h.d.a.b.KANJI, i, 0, 1, aVar, cVar, (byte) 0));
        }
        int length = this.a.length();
        if (a(com.dothantech.h.d.a.b.ALPHANUMERIC, this.a.charAt(i))) {
            int i5 = i + 1;
            a(aVarArr, i, new a(this, com.dothantech.h.d.a.b.ALPHANUMERIC, i, 0, (i5 >= length || !a(com.dothantech.h.d.a.b.ALPHANUMERIC, this.a.charAt(i5))) ? 1 : 2, aVar, cVar, (byte) 0));
        }
        if (a(com.dothantech.h.d.a.b.NUMERIC, this.a.charAt(i))) {
            com.dothantech.h.d.a.b bVar = com.dothantech.h.d.a.b.NUMERIC;
            int i6 = i + 1;
            if (i6 >= length || !a(com.dothantech.h.d.a.b.NUMERIC, this.a.charAt(i6))) {
                i2 = 1;
            } else {
                int i7 = i + 2;
                i2 = (i7 >= length || !a(com.dothantech.h.d.a.b.NUMERIC, this.a.charAt(i7))) ? 2 : 3;
            }
            a(aVarArr, i, new a(this, bVar, i, 0, i2, aVar, cVar, (byte) 0));
        }
    }

    private b c(com.dothantech.h.d.a.c cVar) throws g {
        int length = this.a.length();
        a[][][] aVarArr = (a[][][]) Array.newInstance((Class<?>) a.class, length + 1, this.c.a(), 4);
        a(cVar, aVarArr, 0, null);
        for (int i = 1; i <= length; i++) {
            for (int i2 = 0; i2 < this.c.a(); i2++) {
                for (int i3 = 0; i3 < 4; i3++) {
                    a aVar = aVarArr[i][i2][i3];
                    if (aVar != null && i < length) {
                        a(cVar, aVarArr, i, aVar);
                    }
                }
            }
        }
        int i4 = -1;
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < this.c.a(); i7++) {
            for (int i8 = 0; i8 < 4; i8++) {
                a aVar2 = aVarArr[length][i7][i8];
                if (aVar2 != null && aVar2.f < i6) {
                    i6 = aVar2.f;
                    i4 = i7;
                    i5 = i8;
                }
            }
        }
        if (i4 < 0) {
            throw new g("Internal error: failed to encode \"" + this.a + "\"");
        }
        return new b(cVar, aVarArr[length][i4][i5]);
    }

    /* JADX INFO: compiled from: MinimalEncoder.java */
    final class a {
        private final com.dothantech.h.d.a.b a;
        private final int b;
        private final int c;
        private final int d;
        private final a e;
        private final int f;

        /* synthetic */ a(e eVar, com.dothantech.h.d.a.b bVar, int i, int i2, int i3, a aVar, com.dothantech.h.d.a.c cVar, byte b) {
            this(eVar, bVar, i, i2, i3, aVar, cVar);
        }

        private a(e eVar, com.dothantech.h.d.a.b bVar, int i, int i2, int i3, a aVar, com.dothantech.h.d.a.c cVar) {
            this.a = bVar;
            this.b = i;
            int i4 = (bVar == com.dothantech.h.d.a.b.BYTE || aVar == null) ? i2 : aVar.c;
            this.c = i4;
            this.d = i3;
            this.e = aVar;
            boolean z = false;
            int iA = aVar != null ? aVar.f : 0;
            if ((bVar == com.dothantech.h.d.a.b.BYTE && aVar == null && i4 != 0) || (aVar != null && i4 != aVar.c)) {
                z = true;
            }
            iA = (aVar == null || bVar != aVar.a || z) ? iA + bVar.a(cVar) + 4 : iA;
            int i5 = f.b[bVar.ordinal()];
            if (i5 == 1) {
                iA += 13;
            } else if (i5 == 2) {
                iA += i3 == 1 ? 6 : 11;
            } else if (i5 == 3) {
                iA += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
            } else if (i5 == 4) {
                iA += eVar.c.a(eVar.a.substring(i, i3 + i), i2).length * 8;
                if (z) {
                    iA += 12;
                }
            }
            this.f = iA;
        }
    }

    /* JADX INFO: compiled from: MinimalEncoder.java */
    final class b {
        private final List<a> b = new ArrayList();
        private final com.dothantech.h.d.a.c c;

        b(com.dothantech.h.d.a.c cVar, a aVar) {
            int i;
            int i2;
            int i3 = 0;
            boolean z = false;
            while (true) {
                i = 1;
                if (aVar == null) {
                    break;
                }
                int i4 = i3 + aVar.d;
                a aVar2 = aVar.e;
                boolean z2 = (aVar.a == com.dothantech.h.d.a.b.BYTE && aVar2 == null && aVar.c != 0) || !(aVar2 == null || aVar.c == aVar2.c);
                z = z2 ? true : z;
                if (aVar2 == null || aVar2.a != aVar.a || z2) {
                    this.b.add(0, new a(aVar.a, aVar.b, aVar.c, i4));
                    i4 = 0;
                }
                if (z2) {
                    this.b.add(0, new a(com.dothantech.h.d.a.b.ECI, aVar.b, aVar.c, 0));
                }
                aVar = aVar2;
                i3 = i4;
            }
            if (e.this.b) {
                a aVar3 = this.b.get(0);
                if (aVar3 != null && aVar3.a != com.dothantech.h.d.a.b.ECI && z) {
                    this.b.add(0, new a(com.dothantech.h.d.a.b.ECI, 0, 0, 0));
                }
                this.b.add(this.b.get(0).a == com.dothantech.h.d.a.b.ECI ? 1 : 0, new a(com.dothantech.h.d.a.b.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iA = cVar.a();
            int i5 = f.a[e.b(cVar).ordinal()];
            if (i5 == 1) {
                i2 = 9;
            } else if (i5 != 2) {
                i = 27;
                i2 = 40;
            } else {
                i = 10;
                i2 = 26;
            }
            int iA2 = a(cVar);
            while (iA < i2 && !com.dothantech.h.d.b.b.a(iA2, com.dothantech.h.d.a.c.a(iA), e.this.d)) {
                iA++;
            }
            while (iA > i && com.dothantech.h.d.b.b.a(iA2, com.dothantech.h.d.a.c.a(iA - 1), e.this.d)) {
                iA--;
            }
            this.c = com.dothantech.h.d.a.c.a(iA);
        }

        final int a() {
            return a(this.c);
        }

        private int a(com.dothantech.h.d.a.c cVar) {
            Iterator<a> it = this.b.iterator();
            int iA = 0;
            while (it.hasNext()) {
                iA += a.a(it.next(), cVar);
            }
            return iA;
        }

        final void a(com.dothantech.h.a.a aVar) {
            Iterator<a> it = this.b.iterator();
            while (it.hasNext()) {
                a.a(it.next(), aVar);
            }
        }

        final com.dothantech.h.d.a.c b() {
            return this.c;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.b) {
                if (aVar != null) {
                    sb.append(",");
                }
                sb.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb.toString();
        }

        /* JADX INFO: compiled from: MinimalEncoder.java */
        final class a {
            private final com.dothantech.h.d.a.b a;
            private final int b;
            private final int c;
            private final int d;

            a(com.dothantech.h.d.a.b bVar, int i, int i2, int i3) {
                this.a = bVar;
                this.b = i;
                this.c = i2;
                this.d = i3;
            }

            private int a() {
                if (this.a != com.dothantech.h.d.a.b.BYTE) {
                    return this.d;
                }
                com.dothantech.h.a.d dVar = e.this.c;
                String str = e.this.a;
                int i = this.b;
                return dVar.a(str.substring(i, this.d + i), this.c).length;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append(g4.k);
                if (this.a == com.dothantech.h.d.a.b.ECI) {
                    sb.append(e.this.c.a(this.c).displayName());
                } else {
                    String str = e.this.a;
                    int i = this.b;
                    sb.append(a(str.substring(i, this.d + i)));
                }
                sb.append(g4.l);
                return sb.toString();
            }

            private static String a(String str) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) < ' ' || str.charAt(i) > '~') {
                        sb.append('.');
                    } else {
                        sb.append(str.charAt(i));
                    }
                }
                return sb.toString();
            }

            static /* synthetic */ int a(a aVar, com.dothantech.h.d.a.c cVar) {
                int iA;
                int i;
                int iA2 = aVar.a.a(cVar);
                int i2 = iA2 + 4;
                int i3 = f.b[aVar.a.ordinal()];
                if (i3 != 1) {
                    int i4 = 0;
                    if (i3 == 2) {
                        int i5 = aVar.d;
                        i = i2 + ((i5 / 2) * 11);
                        if (i5 % 2 == 1) {
                            i4 = 6;
                        }
                    } else if (i3 == 3) {
                        int i6 = aVar.d;
                        i = i2 + ((i6 / 3) * 10);
                        int i7 = i6 % 3;
                        if (i7 == 1) {
                            i4 = 4;
                        } else if (i7 == 2) {
                            i4 = 7;
                        }
                    } else {
                        if (i3 != 4) {
                            return i3 != 5 ? i2 : iA2 + 12;
                        }
                        iA = aVar.a() * 8;
                    }
                    return i + i4;
                }
                iA = aVar.d * 13;
                return i2 + iA;
            }

            static /* synthetic */ void a(a aVar, com.dothantech.h.a.a aVar2) throws g {
                aVar2.a(aVar.a.a(), 4);
                if (aVar.d > 0) {
                    aVar2.a(aVar.a(), aVar.a.a(b.this.c));
                }
                if (aVar.a == com.dothantech.h.d.a.b.ECI) {
                    aVar2.a(e.this.c.b(aVar.c), 8);
                } else if (aVar.d > 0) {
                    String str = e.this.a;
                    int i = aVar.b;
                    com.dothantech.h.d.b.b.a(str.substring(i, aVar.d + i), aVar.a, aVar2, e.this.c.a(aVar.c));
                }
            }
        }
    }
}
