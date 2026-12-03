package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends g5 {
    public static final int[][] a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    private static boolean a(r rVar, int i, int i2) {
        return rVar.a(i, i2, false, false);
    }

    private int[] c(StringBuilder sb, int[] iArr) throws a {
        int i;
        int i2;
        int i3 = iArr[0];
        int i4 = iArr[1] == 1 ? 1 : 0;
        int i5 = iArr[2] == 1 ? 1 : 0;
        int i6 = iArr[3] == 1 ? 1 : 0;
        int i7 = iArr[4];
        int i8 = iArr[5] == 1 ? 1 : 0;
        int i9 = iArr[6] == 1 ? 1 : 0;
        if (i3 < 100) {
            if (i3 < 10) {
                sb.append('0');
            }
            sb.append(i3);
            i = i6;
        } else {
            i = i3 == 106 ? i6 : 0;
            if (i3 != 106) {
                switch (i3) {
                    case 100:
                        i2 = 100;
                        break;
                    case 101:
                        i2 = 101;
                        break;
                    case 102:
                        break;
                    default:
                        throw a.a();
                }
            } else {
                i2 = i7;
                i9 = 1;
            }
            return new int[]{i3, i4, i5, i, i2, i8, i9};
        }
        i2 = i7;
        return new int[]{i3, i4, i5, i, i2, i8, i9};
    }

    private int[] b(StringBuilder sb, int[] iArr) throws a {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = iArr[0];
        int i6 = 1;
        int i7 = iArr[1] == 1 ? 1 : 0;
        int i8 = iArr[2] == 1 ? 1 : 0;
        int i9 = iArr[3] == 1 ? 1 : 0;
        int i10 = iArr[4];
        int i11 = iArr[5] == 1 ? 1 : 0;
        int i12 = iArr[6] == 1 ? 1 : 0;
        if (i5 >= 96) {
            if (i5 != 106) {
                i9 = 0;
            }
            if (i5 != 106) {
                switch (i5) {
                    case 96:
                    case 97:
                    case 102:
                        i6 = i7;
                        i = i8;
                        i2 = i9;
                        i3 = i10;
                        break;
                    case 98:
                        i4 = i12;
                        i6 = i7;
                        i = i8;
                        i2 = i9;
                        i3 = 101;
                        i11 = 1;
                        break;
                    case 99:
                        i6 = i7;
                        i = i8;
                        i2 = i9;
                        i3 = 99;
                        break;
                    case 100:
                        if (i8 == 0 && i7 != 0) {
                            i2 = i9;
                            i3 = i10;
                            i6 = 0;
                            i = 1;
                        } else if (i8 == 0 || i7 == 0) {
                            i = i8;
                            i2 = i9;
                            i3 = i10;
                        } else {
                            i2 = i9;
                            i3 = i10;
                            i6 = 0;
                            i = 0;
                        }
                        break;
                    case 101:
                        i6 = i7;
                        i = i8;
                        i2 = i9;
                        i3 = 101;
                        break;
                    default:
                        throw a.a();
                }
            } else {
                i6 = i7;
                i = i8;
                i2 = i9;
                i3 = i10;
                i11 = i11;
                i4 = 1;
            }
            return new int[]{i5, i6, i, i2, i3, i11, i4};
        }
        if (i7 == i8) {
            sb.append((char) (i5 + 32));
        } else {
            sb.append((char) (i5 + 160));
        }
        i = i8;
        i2 = i9;
        i3 = i10;
        i6 = 0;
        i4 = i12;
        return new int[]{i5, i6, i, i2, i3, i11, i4};
    }

    private int[] a(StringBuilder sb, int[] iArr) throws a {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = iArr[0];
        int i6 = 1;
        int i7 = iArr[1] == 1 ? 1 : 0;
        int i8 = iArr[2] == 1 ? 1 : 0;
        int i9 = iArr[3] == 1 ? 1 : 0;
        int i10 = iArr[4];
        int i11 = iArr[5] == 1 ? 1 : 0;
        int i12 = iArr[6] == 1 ? 1 : 0;
        if (i5 >= 64) {
            if (i5 >= 96) {
                if (i5 != 106) {
                    i9 = 0;
                }
                if (i5 != 106) {
                    switch (i5) {
                        case 96:
                        case 97:
                        case 102:
                            i6 = i7;
                            i = i8;
                            i2 = i9;
                            i3 = i10;
                            i4 = i12;
                            break;
                        case 98:
                            i4 = i12;
                            i6 = i7;
                            i = i8;
                            i2 = i9;
                            i3 = 100;
                            i11 = 1;
                            break;
                        case 99:
                            i6 = i7;
                            i = i8;
                            i2 = i9;
                            i3 = 99;
                            i4 = i12;
                            break;
                        case 100:
                            i6 = i7;
                            i = i8;
                            i2 = i9;
                            i3 = 100;
                            i4 = i12;
                            break;
                        case 101:
                            if (i8 == 0 && i7 != 0) {
                                i2 = i9;
                                i3 = i10;
                                i6 = 0;
                                i = 1;
                            } else if (i8 == 0 || i7 == 0) {
                                i = i8;
                                i2 = i9;
                                i3 = i10;
                            } else {
                                i2 = i9;
                                i3 = i10;
                                i6 = 0;
                                i = 0;
                            }
                            i4 = i12;
                            break;
                        default:
                            throw a.a();
                    }
                } else {
                    i6 = i7;
                    i = i8;
                    i2 = i9;
                    i3 = i10;
                    i11 = i11;
                    i4 = 1;
                }
            } else if (i7 == i8) {
                sb.append((char) (i5 - 64));
            } else {
                sb.append((char) (i5 + 64));
            }
            return new int[]{i5, i6, i, i2, i3, i11, i4};
        }
        if (i7 == i8) {
            sb.append((char) (i5 + 32));
        } else {
            sb.append((char) (i5 + 160));
        }
        i = i8;
        i2 = i9;
        i3 = i10;
        i6 = 0;
        i4 = i12;
        return new int[]{i5, i6, i, i2, i3, i11, i4};
    }

    private static float b(r rVar, int[] iArr, int i) {
        int[] iArr2 = new int[7];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        for (int i2 : iArr) {
            i += i2;
        }
        boolean z = true;
        int i3 = 0;
        while (z && i < rVar.d()) {
            if (rVar.b(i)) {
                i3++;
                i++;
            } else {
                iArr2[6] = i3;
                z = false;
            }
        }
        int[][] iArr3 = a;
        return g5.a(iArr2, iArr3[iArr3.length - 1], 0.7f);
    }

    private static int a(r rVar, int[] iArr, int i) throws a {
        float fA;
        g5.a(rVar, i, iArr);
        float f = 0.25f;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[][] iArr2 = a;
            if (i3 >= iArr2.length) {
                break;
            }
            int[] iArr3 = iArr2[i3];
            if (i3 == iArr2.length - 1) {
                fA = b(rVar, iArr, i);
            } else {
                fA = g5.a(iArr, iArr3, 0.7f);
            }
            if (fA < f) {
                i2 = i3;
                f = fA;
            }
            i3++;
        }
        if (i2 >= 0) {
            return i2;
        }
        throw a.a();
    }

    @Override // com.huawei.hms.scankit.p.g5
    public s6 a(int i, r rVar, Map map) throws a {
        int i2;
        int[] iArrA = a(rVar);
        int i3 = iArrA[0];
        int i4 = i3 - (((iArrA[1] - i3) / 11) * 10);
        if (i4 > 0 && i4 < i3) {
            if (!a(rVar, i4, i3)) {
                throw a.a();
            }
        }
        int i5 = iArrA[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i5));
        if (i5 == 103) {
            i2 = 101;
        } else if (i5 == 104) {
            i2 = 100;
        } else {
            i2 = i5 == 105 ? 99 : 0;
        }
        if (i2 != 0) {
            StringBuilder sb = new StringBuilder(20);
            int[] iArr = new int[7];
            iArr[6] = i2;
            a(sb, iArrA, iArr, i5, rVar, arrayList);
            int i6 = iArr[0];
            int i7 = iArr[1];
            int i8 = iArr[2];
            int i9 = iArr[3];
            int i10 = iArr[4];
            boolean z = iArr[5] == 1;
            int i11 = iArr[6];
            int i12 = i7 - i6;
            if ((i9 - (i10 * i8)) % 103 == i8) {
                int length = sb.length();
                if (length != 0) {
                    if (length > 0 && z) {
                        if (i11 == 99) {
                            sb.delete(length - 2, length);
                        } else {
                            sb.delete(length - 1, length);
                        }
                    }
                    float f = iArrA[0];
                    float f2 = i6 + ((i12 * 13) / 11);
                    int size = arrayList.size();
                    byte[] bArr = new byte[size];
                    for (int i13 = 0; i13 < size; i13++) {
                        bArr[i13] = ((Byte) arrayList.get(i13)).byteValue();
                    }
                    float f3 = i;
                    return new s6(sb.toString(), bArr, new u6[]{new u6(f, f3), new u6(f2, f3)}, BarcodeFormat.CODE_128);
                }
                throw a.a();
            }
            throw a.a();
        }
        throw a.a();
    }

    private void a(StringBuilder sb, int[] iArr, int[] iArr2, int i, r rVar, List list) throws a {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int[] iArr3 = new int[6];
        int i4 = iArr2[6];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        boolean z = false;
        int i11 = 0;
        int i12 = i3;
        int i13 = i2;
        int i14 = i;
        while (i5 == 0) {
            int iA = a(rVar, iArr3, i12);
            list.add(Byte.valueOf((byte) iA));
            if (iA != 106) {
                i7++;
                i14 += i7 * iA;
                i8 = 1;
            }
            int i15 = i12;
            for (int i16 = 0; i16 < 6; i16++) {
                i15 += iArr3[i16];
            }
            if (iA != 105) {
                int[] iArrC = {iA, i9, i10, i8, i4, 0, i5};
                if (i4 == 101) {
                    iArrC = a(sb, iArrC);
                } else if (i4 == 100) {
                    iArrC = b(sb, iArrC);
                } else if (i4 == 99) {
                    iArrC = c(sb, iArrC);
                }
                int i17 = iArrC[0];
                i9 = iArrC[1] == 1 ? 1 : 0;
                i10 = iArrC[2] == 1 ? 1 : 0;
                int i18 = iArrC[3] == 1 ? 1 : 0;
                boolean z2 = iArrC[5] == 1;
                int i19 = iArrC[6] == 1 ? 1 : 0;
                if (z) {
                    i4 = iArrC[4] == 101 ? 100 : 101;
                } else {
                    i4 = iArrC[4];
                }
                z = z2;
                i6 = i11;
                i5 = i19;
                i11 = i17;
                i8 = i18;
                i13 = i12;
                i12 = i15;
            } else {
                throw a.a();
            }
        }
        iArr2[0] = i13;
        iArr2[1] = i12;
        iArr2[2] = i6;
        iArr2[3] = i14;
        iArr2[4] = i7;
        iArr2[5] = i8;
        iArr2[6] = i4;
    }

    private static int[] a(r rVar) throws a {
        int iD = rVar.d();
        int iC = rVar.c(0);
        int[] iArr = new int[6];
        int i = iC;
        boolean z = false;
        int i2 = 0;
        while (iC < iD) {
            if (rVar.b(iC) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 == 5) {
                    int i3 = -1;
                    float f = 0.25f;
                    for (int i4 = 103; i4 <= 105; i4++) {
                        float fA = g5.a(iArr, a[i4], 0.7f);
                        if (fA < f) {
                            i3 = i4;
                            f = fA;
                        }
                    }
                    if (i3 >= 0) {
                        return new int[]{i, iC, i3};
                    }
                    i += iArr[0] + iArr[1];
                    int i5 = i2 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i5);
                    iArr[i5] = 0;
                    iArr[i2] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArr[i2] = 1;
                z = !z;
            }
            iC++;
        }
        throw a.a();
    }
}
