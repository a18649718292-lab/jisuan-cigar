package com.dothantech.h.a;

import androidx.core.view.InputDeviceCompat;
import com.huawei.hms.network.embedded.g4;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.UByte;

/* JADX INFO: compiled from: MinimalECIInput.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private final int[] a;
    private final int b;

    public e(String str, Charset charset, int i) {
        this.b = i;
        d dVar = new d(str, charset, i);
        if (dVar.a() == 1) {
            this.a = new int[str.length()];
            for (int i2 = 0; i2 < this.a.length; i2++) {
                char cCharAt = str.charAt(i2);
                int[] iArr = this.a;
                if (cCharAt == i) {
                    cCharAt = 1000;
                }
                iArr[i2] = cCharAt;
            }
            return;
        }
        this.a = a(str, dVar, i);
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a.length;
    }

    public final boolean a(int i, int i2) {
        if ((i + i2) - 1 >= this.a.length) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (b(i + i3)) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.a.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (b(i)) {
                sb.append("ECI(");
                sb.append(d(i));
                sb.append(g4.l);
            } else if (a(i) < 128) {
                sb.append('\'');
                sb.append(a(i));
                sb.append('\'');
            } else {
                sb.append((int) a(i));
            }
        }
        return sb.toString();
    }

    private static void a(String str, d dVar, a[][] aVarArr, int i, a aVar, int i2) {
        int i3;
        int iB;
        char cCharAt = str.charAt(i);
        int iA = dVar.a();
        if (dVar.b() < 0 || !(cCharAt == i2 || dVar.a(cCharAt, dVar.b()))) {
            i3 = iA;
            iB = 0;
        } else {
            iB = dVar.b();
            i3 = iB + 1;
        }
        for (int i4 = iB; i4 < i3; i4++) {
            if (cCharAt == i2 || dVar.a(cCharAt, i4)) {
                int i5 = i + 1;
                a aVar2 = new a(cCharAt, dVar, i4, aVar, i2, (byte) 0);
                if (aVarArr[i5][aVar2.b] == null || aVarArr[i5][aVar2.b].d > aVar2.d) {
                    aVarArr[i5][aVar2.b] = aVar2;
                }
            }
        }
    }

    private static int[] a(String str, d dVar, int i) {
        int length = str.length();
        a[][] aVarArr = (a[][]) Array.newInstance((Class<?>) a.class, length + 1, dVar.a());
        a(str, dVar, aVarArr, 0, null, i);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < dVar.a(); i3++) {
                a aVar = aVarArr[i2][i3];
                if (aVar != null && i2 < length) {
                    a(str, dVar, aVarArr, i2, aVar, i);
                }
            }
            for (int i4 = 0; i4 < dVar.a(); i4++) {
                aVarArr[i2 - 1][i4] = null;
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < dVar.a(); i7++) {
            a aVar2 = aVarArr[length][i7];
            if (aVar2 != null && aVar2.d < i6) {
                i6 = aVar2.d;
                i5 = i7;
            }
        }
        if (i5 < 0) {
            throw new IllegalStateException("Failed to encode \"" + str + "\"");
        }
        ArrayList arrayList = new ArrayList();
        for (a aVar3 = aVarArr[length][i5]; aVar3 != null; aVar3 = aVar3.c) {
            if (aVar3.a()) {
                arrayList.add(0, 1000);
            } else {
                byte[] bArrB = dVar.b(aVar3.a, aVar3.b);
                for (int length2 = bArrB.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bArrB[length2] & UByte.MAX_VALUE));
                }
            }
            if ((aVar3.c == null ? 0 : aVar3.c.b) != aVar3.b) {
                arrayList.add(0, Integer.valueOf(dVar.b(aVar3.b) + 256));
            }
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = ((Integer) arrayList.get(i8)).intValue();
        }
        return iArr;
    }

    /* JADX INFO: compiled from: MinimalECIInput.java */
    static final class a {
        private final char a;
        private final int b;
        private final a c;
        private final int d;

        /* synthetic */ a(char c, d dVar, int i, a aVar, int i2, byte b) {
            this(c, dVar, i, aVar, i2);
        }

        private a(char c, d dVar, int i, a aVar, int i2) {
            char c2 = c == i2 ? (char) 1000 : c;
            this.a = c2;
            this.b = i;
            this.c = aVar;
            int length = c2 == 1000 ? 1 : dVar.b(c, i).length;
            length = (aVar == null ? 0 : aVar.b) != i ? length + 3 : length;
            this.d = aVar != null ? length + aVar.d : length;
        }

        final boolean a() {
            return this.a == 1000;
        }
    }

    public final char a(int i) {
        if (i < 0 || i >= this.a.length) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (!b(i)) {
            return (char) (c(i) ? this.b : this.a[i]);
        }
        throw new IllegalArgumentException("value at " + i + " is not a character but an ECI");
    }

    public final boolean b(int i) {
        if (i >= 0) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean c(int i) {
        if (i >= 0) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                return iArr[i] == 1000;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final int d(int i) {
        if (i < 0 || i >= this.a.length) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (!b(i)) {
            throw new IllegalArgumentException("value at " + i + " is not an ECI but a character");
        }
        return this.a[i] + InputDeviceCompat.SOURCE_ANY;
    }
}
