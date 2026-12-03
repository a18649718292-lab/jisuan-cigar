package com.dothantech.h.b.a;

import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.huawei.hms.network.embedded.g4;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;
import kotlin.text.Typography;

/* JADX INFO: compiled from: MinimalEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    private static char[] a = {'!', Typography.quote, '#', Typography.dollar, '%', Typography.amp, '\'', g4.k, g4.l, '*', '+', ',', '-', '.', g4.n, ':', ';', Typography.less, '=', Typography.greater, '?', '@', '[', '\\', ']', '^', '_'};

    static boolean a(char c2, int i) {
        return c2 != i && c2 >= 128 && c2 <= 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(char c2) {
        return c2 <= 31;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    static final class c {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final int e = 5;
        public static final int f = 6;
        private static final /* synthetic */ int[] g = {1, 2, 3, 4, 5, 6};

        public static int[] a() {
            return (int[]) g.clone();
        }
    }

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(char c2, int i) {
        char[] cArr = a;
        for (int i2 = 0; i2 < 27; i2++) {
            if (cArr[i2] == c2) {
                return true;
            }
        }
        return c2 == i;
    }

    public static String a(String str, Charset charset, int i, l lVar) {
        int i2;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i2 = 5;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i2 = 6;
        } else {
            i2 = 0;
        }
        return new String(a(new b(str, charset, i, lVar, i2, (byte) 0)).a(), StandardCharsets.ISO_8859_1);
    }

    private static void a(a[][] aVarArr, a aVar) {
        int i = aVar.f + aVar.g;
        if (aVarArr[i][aVar.b() - 1] == null || aVarArr[i][aVar.b() - 1].i > aVar.i) {
            aVarArr[i][aVar.b() - 1] = aVar;
        }
    }

    static int a(b bVar, int i, boolean z, int[] iArr) {
        int i2 = 0;
        for (int i3 = i; i3 < bVar.b(); i3++) {
            if (bVar.b(i3)) {
                iArr[0] = 0;
                return 0;
            }
            char cA = bVar.a(i3);
            if ((z && com.dothantech.h.b.a.a.b(cA)) || (!z && com.dothantech.h.b.a.a.c(cA))) {
                i2++;
            } else if (a(cA, bVar.a())) {
                int i4 = cA & 255;
                i2 = (i4 < 128 || (!(z && com.dothantech.h.b.a.a.b((char) (i4 + (-128)))) && (z || !com.dothantech.h.b.a.a.c((char) (i4 + (-128)))))) ? i2 + 4 : i2 + 3;
            } else {
                i2 += 2;
            }
            if (i2 % 3 == 0 || ((i2 - 2) % 3 == 0 && i3 + 1 == bVar.b())) {
                iArr[0] = (i3 - i) + 1;
                return (int) Math.ceil(((double) i2) / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    private static void a(b bVar, a[][] aVarArr, int i, a aVar) {
        if (bVar.b(i)) {
            a(aVarArr, new a(bVar, c.a, i, 1, aVar, (byte) 0));
            return;
        }
        char cA = bVar.a(i);
        char c2 = 0;
        if (aVar == null || aVar.b() != c.e) {
            if (com.dothantech.h.b.a.a.a(cA) && bVar.a(i, 2) && com.dothantech.h.b.a.a.a(bVar.a(i + 1))) {
                a(aVarArr, new a(bVar, c.a, i, 2, aVar, (byte) 0));
            } else {
                a(aVarArr, new a(bVar, c.a, i, 1, aVar, (byte) 0));
            }
            int[] iArr = {c.b, c.c};
            int i2 = 0;
            while (i2 < 2) {
                int i3 = iArr[i2];
                int[] iArr2 = new int[1];
                if (a(bVar, i, i3 == c.b, iArr2) > 0) {
                    a(aVarArr, new a(bVar, i3, i, iArr2[c2], aVar, (byte) 0));
                }
                i2++;
                c2 = 0;
            }
            if (bVar.a(i, 3) && com.dothantech.h.b.a.a.d(bVar.a(i)) && com.dothantech.h.b.a.a.d(bVar.a(i + 1)) && com.dothantech.h.b.a.a.d(bVar.a(i + 2))) {
                a(aVarArr, new a(bVar, c.d, i, 3, aVar, (byte) 0));
            }
            a(aVarArr, new a(bVar, c.f, i, 1, aVar, (byte) 0));
        }
        int i4 = 0;
        while (i4 < 3) {
            int i5 = i + i4;
            if (!bVar.a(i5, 1) || !com.dothantech.h.b.a.a.e(bVar.a(i5))) {
                break;
            }
            i4++;
            a(aVarArr, new a(bVar, c.e, i, i4, aVar, (byte) 0));
        }
        if (i4 == 3 && bVar.a(i, 4) && com.dothantech.h.b.a.a.e(bVar.a(i + 3))) {
            a(aVarArr, new a(bVar, c.e, i, 4, aVar, (byte) 0));
        }
    }

    private static d a(b bVar) {
        int iB = bVar.b();
        int i = 0;
        a[][] aVarArr = (a[][]) Array.newInstance((Class<?>) a.class, iB + 1, 6);
        a(bVar, aVarArr, 0, (a) null);
        for (int i2 = 1; i2 <= iB; i2++) {
            for (int i3 = 0; i3 < 6; i3++) {
                a aVar = aVarArr[i2][i3];
                if (aVar != null && i2 < iB) {
                    a(bVar, aVarArr, i2, aVar);
                }
            }
            for (int i4 = 0; i4 < 6; i4++) {
                aVarArr[i2 - 1][i4] = null;
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        while (i < 6) {
            a aVar2 = aVarArr[iB][i];
            if (aVar2 != null) {
                int i7 = (i <= 0 || i > 3) ? aVar2.i : aVar2.i + 1;
                if (i7 < i6) {
                    i5 = i;
                    i6 = i7;
                }
            }
            i++;
        }
        if (i5 < 0) {
            throw new IllegalStateException("Failed to encode \"" + bVar + "\"");
        }
        return new d(aVarArr[iB][i5]);
    }

    /* JADX INFO: compiled from: MinimalEncoder.java */
    static final class a {
        private final b d;
        private final int e;
        private final int f;
        private final int g;
        private final a h;
        private final int i;
        private static /* synthetic */ boolean j = true;
        private static final int[] a = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, 114, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        private static final int[] b = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, 114, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        private static final int[] c = {5, 10, 16, 22, 32, 49};

        private static int a(char c2) {
            if (c2 == '\r') {
                return 0;
            }
            if (c2 == '*') {
                return 1;
            }
            if (c2 == '>') {
                return 2;
            }
            if (c2 == ' ') {
                return 3;
            }
            if (c2 < '0' || c2 > '9') {
                return (c2 < 'A' || c2 > 'Z') ? c2 : c2 - '3';
            }
            return c2 - ',';
        }

        /* synthetic */ a(b bVar, int i, int i2, int i3, a aVar, byte b2) {
            this(bVar, i, i2, i3, aVar);
        }

        /* JADX WARN: Code duplicated, block: B:67:0x00aa A[PHI: r9
  0x00aa: PHI (r9v12 int) = (r9v8 int), (r9v8 int), (r9v8 int), (r9v15 int), (r9v15 int), (r9v15 int) binds: [B:62:0x00a0, B:64:0x00a4, B:66:0x00a8, B:45:0x007b, B:47:0x007f, B:49:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:81:0x00d4 A[PHI: r9
  0x00d4: PHI (r9v10 int) = (r9v5 int), (r9v5 int), (r9v5 int), (r9v8 int), (r9v15 int), (r9v15 int) binds: [B:76:0x00ca, B:78:0x00ce, B:80:0x00d2, B:59:0x009b, B:39:0x006f, B:41:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
        private a(b bVar, int i, int i2, int i3, a aVar) {
            this.d = bVar;
            this.e = i;
            this.f = i2;
            this.g = i3;
            this.h = aVar;
            if (!j && i3 + i2 > bVar.b()) {
                throw new AssertionError();
            }
            int iA = aVar != null ? aVar.i : 0;
            int iG = g();
            switch (j.a[i - 1]) {
                case 1:
                    iA = (bVar.b(i2) || i.a(bVar.a(i2), bVar.a())) ? iA + 2 : iA + 1;
                    if (iG == c.b || iG == c.c || iG == c.d) {
                        iA++;
                    }
                    break;
                case 2:
                    iA = (iG == c.f && f() != 250) ? iA + 1 : iA + 2;
                    if (iG == c.a) {
                        iA++;
                    } else if (iG == c.b || iG == c.c || iG == c.d) {
                        iA += 2;
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (i == c.d) {
                        iA += 2;
                    } else {
                        iA += i.a(bVar, i2, i == c.b, new int[1]) << 1;
                    }
                    if (iG == c.a || iG == c.f) {
                        iA++;
                    } else if (iG != i && (iG == c.b || iG == c.c || iG == c.d)) {
                        iA += 2;
                    }
                    break;
                case 6:
                    int i4 = iA + 3;
                    if (iG == c.a || iG == c.f) {
                        iA += 4;
                    } else {
                        iA = (iG != c.b && iG != c.c && iG != c.d) ? i4 : iA + 5;
                    }
                    break;
            }
            this.i = iA;
        }

        private int f() {
            int i = 0;
            for (a aVar = this; aVar != null && aVar.e == c.f && i <= 250; aVar = aVar.h) {
                i++;
            }
            return i;
        }

        final int a() {
            a aVar = this.h;
            return aVar == null ? c.a : aVar.e;
        }

        private int g() {
            a aVar = this.h;
            return aVar == null ? c.a : aVar.b();
        }

        final int b() {
            if (this.e == c.e) {
                if (this.g < 4) {
                    return c.a;
                }
                int iH = h();
                if (iH > 0) {
                    int i = this.i + iH;
                    if (a(i) - i <= 2 - iH) {
                        return c.a;
                    }
                }
            }
            if (this.e == c.b || this.e == c.c || this.e == c.d) {
                if (this.f + this.g >= this.d.b()) {
                    int i2 = this.i;
                    if (a(i2) - i2 == 0) {
                        return c.a;
                    }
                }
                if (h() == 1) {
                    int i3 = this.i + 1;
                    if (a(i3) - i3 == 0) {
                        return c.a;
                    }
                }
            }
            return this.e;
        }

        final int c() {
            return this.e;
        }

        private int h() {
            int iB = this.d.b();
            int i = this.f + this.g;
            int i2 = iB - i;
            if (i2 <= 4 && i < iB) {
                if (i2 == 1) {
                    return i.a(this.d.a(i), this.d.a()) ? 0 : 1;
                }
                if (i2 == 2) {
                    if (!i.a(this.d.a(i), this.d.a())) {
                        int i3 = i + 1;
                        if (!i.a(this.d.a(i3), this.d.a())) {
                            return (com.dothantech.h.b.a.a.a(this.d.a(i)) && com.dothantech.h.b.a.a.a(this.d.a(i3))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i2 == 3) {
                    if (com.dothantech.h.b.a.a.a(this.d.a(i)) && com.dothantech.h.b.a.a.a(this.d.a(i + 1)) && !i.a(this.d.a(i + 2), this.d.a())) {
                        return 2;
                    }
                    return (com.dothantech.h.b.a.a.a(this.d.a(i + 1)) && com.dothantech.h.b.a.a.a(this.d.a(i + 2)) && !i.a(this.d.a(i), this.d.a())) ? 2 : 0;
                }
                if (com.dothantech.h.b.a.a.a(this.d.a(i)) && com.dothantech.h.b.a.a.a(this.d.a(i + 1)) && com.dothantech.h.b.a.a.a(this.d.a(i + 2)) && com.dothantech.h.b.a.a.a(this.d.a(i + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        final int a(int i) {
            int i2 = j.b[this.d.a.ordinal()];
            if (i2 == 1) {
                int[] iArr = b;
                for (int i3 = 0; i3 < 24; i3++) {
                    int i4 = iArr[i3];
                    if (i4 >= i) {
                        return i4;
                    }
                }
            } else if (i2 == 2) {
                int[] iArr2 = c;
                for (int i5 = 0; i5 < 6; i5++) {
                    int i6 = iArr2[i5];
                    if (i6 >= i) {
                        return i6;
                    }
                }
            }
            int[] iArr3 = a;
            for (int i7 = 0; i7 < 28; i7++) {
                int i8 = iArr3[i7];
                if (i8 >= i) {
                    return i8;
                }
            }
            return a[27];
        }

        static byte[] b(int i) {
            return new byte[]{(byte) i};
        }

        private static byte[] a(int i, int i2) {
            return new byte[]{(byte) i, (byte) i2};
        }

        private static void a(byte[] bArr, int i, int i2, int i3, int i4) {
            int i5 = ((i2 & 255) * 1600) + ((i3 & 255) * 40) + (i4 & 255) + 1;
            bArr[i] = (byte) (i5 / 256);
            bArr[i + 1] = (byte) (i5 % 256);
        }

        private static int a(char c2, boolean z, int i) {
            if (z && i.c(c2)) {
                return 0;
            }
            if (!z && i.c(c2)) {
                return 0;
            }
            if (z && i.d(c2, i)) {
                return 1;
            }
            return (z || !i.d(c2, i)) ? 2 : 1;
        }

        private static int a(boolean z, int i, char c2, int i2) {
            if (c2 == i2) {
                if (j || i == 2) {
                    return 27;
                }
                throw new AssertionError();
            }
            if (z) {
                if (c2 <= 31) {
                    return c2;
                }
                if (c2 == ' ') {
                    return 3;
                }
                if (c2 <= '/') {
                    return c2 - '!';
                }
                if (c2 <= '9') {
                    return c2 - ',';
                }
                if (c2 <= '@') {
                    return c2 - '+';
                }
                if (c2 <= 'Z') {
                    return c2 - '3';
                }
                if (c2 <= '_') {
                    return c2 - 'E';
                }
                return c2 <= 127 ? c2 - '`' : c2;
            }
            if (c2 == 0) {
                return 0;
            }
            if (i == 0 && c2 <= 3) {
                return c2 - 1;
            }
            if (i == 1 && c2 <= 31) {
                return c2;
            }
            if (c2 == ' ') {
                return 3;
            }
            if (c2 >= '!' && c2 <= '/') {
                return c2 - '!';
            }
            if (c2 >= '0' && c2 <= '9') {
                return c2 - ',';
            }
            if (c2 >= ':' && c2 <= '@') {
                return c2 - '+';
            }
            if (c2 >= 'A' && c2 <= 'Z') {
                return c2 - '@';
            }
            if (c2 >= '[' && c2 <= '_') {
                return c2 - 'E';
            }
            if (c2 == '`') {
                return 0;
            }
            if (c2 < 'a' || c2 > 'z') {
                return (c2 < '{' || c2 > 127) ? c2 : c2 - '`';
            }
            return c2 - 'S';
        }

        private byte[] a(boolean z, int i) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.g; i2++) {
                char cA = this.d.a(this.f + i2);
                if ((z && com.dothantech.h.b.a.a.b(cA)) || (!z && com.dothantech.h.b.a.a.c(cA))) {
                    arrayList.add(Byte.valueOf((byte) a(z, 0, cA, i)));
                } else if (!i.a(cA, i)) {
                    int iA = a(cA, z, i);
                    arrayList.add(Byte.valueOf((byte) iA));
                    arrayList.add(Byte.valueOf((byte) a(z, iA, cA, i)));
                } else {
                    char c2 = (char) ((cA & 255) - 128);
                    if ((z && com.dothantech.h.b.a.a.b(c2)) || (!z && com.dothantech.h.b.a.a.c(c2))) {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        arrayList.add(Byte.valueOf((byte) a(z, 0, c2, i)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        int iA2 = a(c2, z, i);
                        arrayList.add(Byte.valueOf((byte) iA2));
                        arrayList.add(Byte.valueOf((byte) a(z, iA2, c2, i)));
                    }
                }
            }
            if (arrayList.size() % 3 != 0) {
                if (!j && ((arrayList.size() - 2) % 3 != 0 || this.f + this.g != this.d.b())) {
                    throw new AssertionError();
                }
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) << 1];
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4 += 3) {
                a(bArr, i3, ((Byte) arrayList.get(i4)).byteValue() & UByte.MAX_VALUE, ((Byte) arrayList.get(i4 + 1)).byteValue() & UByte.MAX_VALUE, ((Byte) arrayList.get(i4 + 2)).byteValue() & UByte.MAX_VALUE);
                i3 += 2;
            }
            return bArr;
        }

        private byte[] i() {
            int i;
            int iA;
            int iCeil = (int) Math.ceil(((double) this.g) / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i2 = this.f;
            int iMin = Math.min((this.g + i2) - 1, this.d.b() - 1);
            for (int i3 = 0; i3 < iCeil; i3 += 3) {
                int[] iArr = new int[4];
                int i4 = 0;
                while (i4 < 4) {
                    if (i2 <= iMin) {
                        i = i2 + 1;
                        iA = this.d.a(i2) & '?';
                    } else if (i2 == iMin + 1) {
                        i = i2;
                        iA = 31;
                    } else {
                        i = i2;
                        iA = 0;
                    }
                    iArr[i4] = iA;
                    i4++;
                    i2 = i;
                }
                int i5 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i3] = (byte) (i5 >> 16);
                bArr[i3 + 1] = (byte) (i5 >> 8);
                bArr[i3 + 2] = (byte) i5;
            }
            return bArr;
        }

        final byte[] d() {
            switch (j.a[g() - 1]) {
                case 1:
                case 2:
                    int i = j.a[this.e - 1];
                    if (i == 2) {
                        return b(231);
                    }
                    if (i == 3) {
                        return b(230);
                    }
                    if (i == 4) {
                        return b(239);
                    }
                    if (i == 5) {
                        return b(238);
                    }
                    if (i == 6) {
                        return b(240);
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (this.e != g()) {
                        switch (j.a[this.e - 1]) {
                            case 1:
                                return b(254);
                            case 2:
                                return a(254, 231);
                            case 3:
                                return a(254, 230);
                            case 4:
                                return a(254, 239);
                            case 5:
                                return a(254, 238);
                            case 6:
                                return a(254, 240);
                        }
                    }
                    break;
                case 6:
                    if (!j && this.e != c.e) {
                        throw new AssertionError();
                    }
                    break;
            }
            return new byte[0];
        }

        final byte[] e() {
            switch (j.a[this.e - 1]) {
                case 1:
                    if (this.d.b(this.f)) {
                        return a(241, this.d.d(this.f) + 1);
                    }
                    if (i.a(this.d.a(this.f), this.d.a())) {
                        return a(235, this.d.a(this.f) - 127);
                    }
                    if (this.g == 2) {
                        return b(((this.d.a(this.f) - '0') * 10) + this.d.a(this.f + 1) + 82);
                    }
                    if (this.d.c(this.f)) {
                        return b(232);
                    }
                    return b(this.d.a(this.f) + 1);
                case 2:
                    return b(this.d.a(this.f));
                case 3:
                    return a(true, this.d.a());
                case 4:
                    return a(false, this.d.a());
                case 5:
                    if (!j && this.g % 3 != 0) {
                        throw new AssertionError();
                    }
                    int i = (this.g / 3) << 1;
                    byte[] bArr = new byte[i];
                    for (int i2 = 0; i2 < i; i2 += 2) {
                        int i3 = (i2 / 2) * 3;
                        a(bArr, i2, a(this.d.a(this.f + i3)), a(this.d.a(this.f + i3 + 1)), a(this.d.a(this.f + i3 + 2)));
                    }
                    return bArr;
                case 6:
                    return i();
                default:
                    if (!j) {
                        throw new AssertionError();
                    }
                    return new byte[0];
            }
        }
    }

    /* JADX INFO: compiled from: MinimalEncoder.java */
    static final class d {
        private final byte[] a;

        d(a aVar) {
            int i;
            b bVar = aVar.d;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i2 = 0;
            int iA = ((aVar.e == c.b || aVar.e == c.c || aVar.e == c.d) && aVar.b() != c.a) ? a(a.b(254), arrayList) : 0;
            for (a aVar2 = aVar; aVar2 != null; aVar2 = aVar2.h) {
                iA += a(aVar2.e(), arrayList);
                if (aVar2.h == null || aVar2.a() != aVar2.c()) {
                    if (aVar2.c() == c.f) {
                        if (iA <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iA));
                            i = iA + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iA % ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)));
                            arrayList.add(0, Byte.valueOf((byte) ((iA / ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + 249)));
                            i = iA + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i));
                    }
                    a(aVar2.d(), arrayList);
                    iA = 0;
                }
            }
            if (bVar.b == 5) {
                a(a.b(236), arrayList);
            } else if (bVar.b == 6) {
                a(a.b(237), arrayList);
            }
            if (bVar.a() > 0) {
                a(a.b(232), arrayList);
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                a(arrayList, arrayList.size() - ((Integer) arrayList2.get(i3)).intValue(), ((Integer) arrayList3.get(i3)).intValue());
            }
            int iA2 = aVar.a(arrayList.size());
            if (arrayList.size() < iA2) {
                arrayList.add((byte) -127);
            }
            while (arrayList.size() < iA2) {
                int size = ((arrayList.size() + 1) * 149) % 253;
                int i4 = size + 130;
                if (i4 > 254) {
                    i4 = size - 124;
                }
                arrayList.add(Byte.valueOf((byte) i4));
            }
            this.a = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.a;
                if (i2 >= bArr.length) {
                    return;
                }
                bArr[i2] = ((Byte) arrayList.get(i2)).byteValue();
                i2++;
            }
        }

        private static int a(byte[] bArr, List<Byte> list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        private static void a(List<Byte> list, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i + i3;
                int iByteValue = (list.get(i4).byteValue() & UByte.MAX_VALUE) + (((i4 + 1) * 149) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue += InputDeviceCompat.SOURCE_ANY;
                }
                list.set(i4, Byte.valueOf((byte) iByteValue));
            }
        }

        public final byte[] a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: MinimalEncoder.java */
    static final class b extends com.dothantech.h.a.e {
        private final l a;
        private final int b;

        /* synthetic */ b(String str, Charset charset, int i, l lVar, int i2, byte b) {
            this(str, charset, i, lVar, i2);
        }

        private b(String str, Charset charset, int i, l lVar, int i2) {
            super(str, charset, i);
            this.a = lVar;
            this.b = i2;
        }
    }
}
