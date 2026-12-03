package com.google.android.gms.internal.auth;

import com.huawei.hms.ml.scan.HmsScanBase;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
final class zzga<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfx zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzfl zzk;
    private final zzgz zzl;
    private final zzem zzm;
    private final zzgc zzn;
    private final zzfs zzo;

    private zzga(int[] iArr, Object[] objArr, int i, int i2, zzfx zzfxVar, int i3, boolean z, int[] iArr2, int i4, int i5, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzh = iArr2;
        this.zzi = i4;
        this.zzj = i5;
        this.zzn = zzgcVar;
        this.zzk = zzflVar;
        this.zzl = zzgzVar;
        this.zzm = zzemVar;
        this.zzg = zzfxVar;
        this.zzo = zzfsVar;
    }

    private final void zzA(Object obj, int i, int i2) {
        zzhj.zzn(obj, zzl(i2) & 1048575, i);
    }

    private final void zzB(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzo(i) & 1048575, obj2);
        zzz(obj, i);
    }

    private final void zzC(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzo(i2) & 1048575, obj2);
        zzA(obj, i, i2);
    }

    private final boolean zzD(Object obj, Object obj2, int i) {
        return zzE(obj, i) == zzE(obj2, i);
    }

    private final boolean zzE(Object obj, int i) {
        int iZzl = zzl(i);
        long j = iZzl & 1048575;
        if (j != 1048575) {
            return (zzhj.zzc(obj, j) & (1 << (iZzl >>> 20))) != 0;
        }
        int iZzo = zzo(i);
        long j2 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzhj.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zzb(obj, j2)) != 0;
            case 2:
                return zzhj.zzd(obj, j2) != 0;
            case 3:
                return zzhj.zzd(obj, j2) != 0;
            case 4:
                return zzhj.zzc(obj, j2) != 0;
            case 5:
                return zzhj.zzd(obj, j2) != 0;
            case 6:
                return zzhj.zzc(obj, j2) != 0;
            case 7:
                return zzhj.zzt(obj, j2);
            case 8:
                Object objZzf = zzhj.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzef) {
                    return !zzef.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhj.zzf(obj, j2) != null;
            case 10:
                return !zzef.zzb.equals(zzhj.zzf(obj, j2));
            case 11:
                return zzhj.zzc(obj, j2) != 0;
            case 12:
                return zzhj.zzc(obj, j2) != 0;
            case 13:
                return zzhj.zzc(obj, j2) != 0;
            case 14:
                return zzhj.zzd(obj, j2) != 0;
            case 15:
                return zzhj.zzc(obj, j2) != 0;
            case 16:
                return zzhj.zzd(obj, j2) != 0;
            case 17:
                return zzhj.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzF(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzE(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzG(Object obj, int i, zzgi zzgiVar) {
        return zzgiVar.zzi(zzhj.zzf(obj, i & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i, int i2) {
        return zzhj.zzc(obj, (long) (zzl(i2) & 1048575)) == i;
    }

    static zzha zzc(Object obj) {
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar != zzha.zza()) {
            return zzhaVar;
        }
        zzha zzhaVarZzd = zzha.zzd();
        zzevVar.zzc = zzhaVarZzd;
        return zzhaVarZzd;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x024e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0251  */
    /* JADX WARN: Code duplicated, block: B:127:0x0269  */
    /* JADX WARN: Code duplicated, block: B:128:0x026c  */
    static zzga zzj(Class cls, zzfu zzfuVar, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int i20;
        int iObjectFieldOffset2;
        Field fieldZzv;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldZzv2;
        int i24;
        Object obj2;
        Field fieldZzv3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        if (!(zzfuVar instanceof zzgh)) {
            throw null;
        }
        zzgh zzghVar = (zzgh) zzfuVar;
        String strZzd = zzghVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i29 = 1;
            while (true) {
                i = i29 + 1;
                if (strZzd.charAt(i29) < 55296) {
                    break;
                }
                i29 = i;
            }
        } else {
            i = 1;
        }
        int i30 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i31 = iCharAt3 & HmsScanBase.ALL_SCAN_TYPE;
            int i32 = 13;
            while (true) {
                i28 = i30 + 1;
                cCharAt13 = strZzd.charAt(i30);
                if (cCharAt13 < 55296) {
                    break;
                }
                i31 |= (cCharAt13 & 8191) << i32;
                i32 += 13;
                i30 = i28;
            }
            iCharAt3 = i31 | (cCharAt13 << i32);
            i30 = i28;
        }
        if (iCharAt3 == 0) {
            iArr = zza;
            i5 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
        } else {
            int i33 = i30 + 1;
            int iCharAt4 = strZzd.charAt(i30);
            if (iCharAt4 >= 55296) {
                int i34 = iCharAt4 & HmsScanBase.ALL_SCAN_TYPE;
                int i35 = 13;
                while (true) {
                    i14 = i33 + 1;
                    cCharAt8 = strZzd.charAt(i33);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt8 & 8191) << i35;
                    i35 += 13;
                    i33 = i14;
                }
                iCharAt4 = i34 | (cCharAt8 << i35);
                i33 = i14;
            }
            int i36 = i33 + 1;
            int iCharAt5 = strZzd.charAt(i33);
            if (iCharAt5 >= 55296) {
                int i37 = iCharAt5 & HmsScanBase.ALL_SCAN_TYPE;
                int i38 = 13;
                while (true) {
                    i13 = i36 + 1;
                    cCharAt7 = strZzd.charAt(i36);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt7 & 8191) << i38;
                    i38 += 13;
                    i36 = i13;
                }
                iCharAt5 = i37 | (cCharAt7 << i38);
                i36 = i13;
            }
            int i39 = i36 + 1;
            int iCharAt6 = strZzd.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & HmsScanBase.ALL_SCAN_TYPE;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    cCharAt6 = strZzd.charAt(i39);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt6 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                iCharAt6 = i40 | (cCharAt6 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strZzd.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & HmsScanBase.ALL_SCAN_TYPE;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    cCharAt5 = strZzd.charAt(i42);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt5 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                iCharAt7 = i43 | (cCharAt5 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            iCharAt = strZzd.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & HmsScanBase.ALL_SCAN_TYPE;
                int i47 = 13;
                while (true) {
                    i10 = i45 + 1;
                    cCharAt4 = strZzd.charAt(i45);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt4 & 8191) << i47;
                    i47 += 13;
                    i45 = i10;
                }
                iCharAt = i46 | (cCharAt4 << i47);
                i45 = i10;
            }
            int i48 = i45 + 1;
            iCharAt2 = strZzd.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & HmsScanBase.ALL_SCAN_TYPE;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    cCharAt3 = strZzd.charAt(i48);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt3 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                iCharAt2 = i49 | (cCharAt3 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            int iCharAt8 = strZzd.charAt(i48);
            if (iCharAt8 >= 55296) {
                int i52 = iCharAt8 & HmsScanBase.ALL_SCAN_TYPE;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    cCharAt2 = strZzd.charAt(i51);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt2 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                iCharAt8 = i52 | (cCharAt2 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strZzd.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & HmsScanBase.ALL_SCAN_TYPE;
                int i56 = 13;
                while (true) {
                    i7 = i54 + 1;
                    cCharAt = strZzd.charAt(i54);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i55 |= (cCharAt & 8191) << i56;
                    i56 += 13;
                    i54 = i7;
                }
                iCharAt9 = i55 | (cCharAt << i56);
                i54 = i7;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i3 = iCharAt6;
            i4 = iCharAt9;
            i5 = iCharAt4;
            i6 = iCharAt7;
            i30 = i54;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzghVar.zze();
        Class<?> cls2 = zzghVar.zza().getClass();
        int i57 = i4 + iCharAt2;
        int i58 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i58];
        int i59 = i4;
        int i60 = i57;
        int i61 = 0;
        int i62 = 0;
        while (i30 < length) {
            int i63 = i30 + 1;
            int iCharAt10 = strZzd.charAt(i30);
            if (iCharAt10 >= c) {
                int i64 = iCharAt10 & HmsScanBase.ALL_SCAN_TYPE;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i27 = i65 + 1;
                    cCharAt12 = strZzd.charAt(i65);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i64 |= (cCharAt12 & 8191) << i66;
                    i66 += 13;
                    i65 = i27;
                }
                iCharAt10 = i64 | (cCharAt12 << i66);
                i15 = i27;
            } else {
                i15 = i63;
            }
            int i67 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i68 = iCharAt11 & HmsScanBase.ALL_SCAN_TYPE;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i26 = i69 + 1;
                    cCharAt11 = strZzd.charAt(i69);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i26;
                }
                iCharAt11 = i68 | (cCharAt11 << i70);
                i16 = i26;
            } else {
                i16 = i67;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i61] = i62;
                i61++;
            }
            int i71 = iCharAt11 & 255;
            if (i71 >= 51) {
                int i72 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i73 = iCharAt12 & HmsScanBase.ALL_SCAN_TYPE;
                    int i74 = 13;
                    while (true) {
                        i25 = i72 + 1;
                        cCharAt10 = strZzd.charAt(i72);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i73 |= (cCharAt10 & 8191) << i74;
                        i74 += 13;
                        i72 = i25;
                        c2 = 55296;
                    }
                    iCharAt12 = i73 | (cCharAt10 << i74);
                    i72 = i25;
                }
                int i75 = i71 - 51;
                int i76 = i72;
                if (i75 == 9 || i75 == 17) {
                    int i77 = i62 / 3;
                    i22 = i2 + 1;
                    objArr[i77 + i77 + 1] = objArrZze[i2];
                } else {
                    if (i75 == 12 && (zzghVar.zzc() == 1 || (iCharAt11 & 2048) != 0)) {
                        int i78 = i62 / 3;
                        i22 = i2 + 1;
                        objArr[i78 + i78 + 1] = objArrZze[i2];
                    }
                    i23 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i23];
                    if (obj instanceof Field) {
                        fieldZzv2 = (Field) obj;
                    } else {
                        fieldZzv2 = zzv(cls2, (String) obj);
                        objArrZze[i23] = fieldZzv2;
                    }
                    int i79 = i3;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv2);
                    i24 = i23 + 1;
                    obj2 = objArrZze[i24];
                    if (obj2 instanceof Field) {
                        fieldZzv3 = (Field) obj2;
                    } else {
                        fieldZzv3 = zzv(cls2, (String) obj2);
                        objArrZze[i24] = fieldZzv3;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzv3);
                    strZzd = strZzd;
                    i17 = i79;
                    i18 = i2;
                    i19 = i76;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = 0;
                }
                i2 = i22;
                i23 = iCharAt12 + iCharAt12;
                obj = objArrZze[i23];
                if (obj instanceof Field) {
                    fieldZzv2 = (Field) obj;
                } else {
                    fieldZzv2 = zzv(cls2, (String) obj);
                    objArrZze[i23] = fieldZzv2;
                }
                int i710 = i3;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv2);
                i24 = i23 + 1;
                obj2 = objArrZze[i24];
                if (obj2 instanceof Field) {
                    fieldZzv3 = (Field) obj2;
                } else {
                    fieldZzv3 = zzv(cls2, (String) obj2);
                    objArrZze[i24] = fieldZzv3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzv3);
                strZzd = strZzd;
                i17 = i710;
                i18 = i2;
                i19 = i76;
                iObjectFieldOffset = iObjectFieldOffset4;
                i20 = 0;
            } else {
                i17 = i3;
                i18 = i2 + 1;
                Field fieldZzv4 = zzv(cls2, (String) objArrZze[i2]);
                if (i71 == 9 || i71 == 17) {
                    i17 = i17;
                    int i80 = i62 / 3;
                    objArr[i80 + i80 + 1] = fieldZzv4.getType();
                } else {
                    if (i71 == 27 || i71 == 49) {
                        i17 = i17;
                        int i81 = i62 / 3;
                        i21 = i2 + 2;
                        objArr[i81 + i81 + 1] = objArrZze[i18];
                    } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                        i17 = i17;
                        if (zzghVar.zzc() == 1 || (iCharAt11 & 2048) != 0) {
                            int i82 = i62 / 3;
                            i21 = i2 + 2;
                            objArr[i82 + i82 + 1] = objArrZze[i18];
                        }
                    } else if (i71 == 50) {
                        int i83 = i59 + 1;
                        iArr[i59] = i62;
                        int i84 = i62 / 3;
                        int i85 = i2 + 2;
                        int i86 = i84 + i84;
                        objArr[i86] = objArrZze[i18];
                        if ((iCharAt11 & 2048) != 0) {
                            i18 = i2 + 3;
                            objArr[i86 + 1] = objArrZze[i85];
                            i59 = i83;
                        } else {
                            i59 = i83;
                            i18 = i85;
                        }
                    }
                    i18 = i21;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZzv4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i71 > 17) {
                    i19 = i16;
                    i20 = 0;
                } else {
                    int i87 = i16 + 1;
                    int iCharAt13 = strZzd.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i88 = iCharAt13 & HmsScanBase.ALL_SCAN_TYPE;
                        int i89 = 13;
                        while (true) {
                            i19 = i87 + 1;
                            cCharAt9 = strZzd.charAt(i87);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i88 |= (cCharAt9 & 8191) << i89;
                            i89 += 13;
                            i87 = i19;
                        }
                        iCharAt13 = i88 | (cCharAt9 << i89);
                    } else {
                        i19 = i87;
                    }
                    int i90 = i5 + i5 + (iCharAt13 / 32);
                    Object obj3 = objArrZze[i90];
                    if (obj3 instanceof Field) {
                        fieldZzv = (Field) obj3;
                    } else {
                        fieldZzv = zzv(cls2, (String) obj3);
                        objArrZze[i90] = fieldZzv;
                    }
                    i20 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv);
                }
                if (i71 >= 18 && i71 <= 49) {
                    iArr[i60] = iObjectFieldOffset5;
                    i60++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset5;
            }
            int i91 = i62 + 1;
            iArr2[i62] = iCharAt10;
            int i92 = i62 + 2;
            iArr2[i91] = iObjectFieldOffset2 | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i71 << 20);
            i62 += 3;
            iArr2[i92] = (i20 << 20) | iObjectFieldOffset;
            i2 = i18;
            i30 = i19;
            length = length;
            i3 = i17;
            strZzd = strZzd;
            i6 = i6;
            c = 55296;
        }
        return new zzga(iArr2, objArr, i3, i6, zzghVar.zza(), zzghVar.zzc(), false, iArr, i4, i57, zzgcVar, zzflVar, zzgzVar, zzemVar, zzfsVar);
    }

    private static int zzk(Object obj, long j) {
        return ((Integer) zzhj.zzf(obj, j)).intValue();
    }

    private final int zzl(int i) {
        return this.zzc[i + 2];
    }

    private final int zzm(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzn(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzo(int i) {
        return this.zzc[i + 1];
    }

    private static long zzp(Object obj, long j) {
        return ((Long) zzhj.zzf(obj, j)).longValue();
    }

    private final zzey zzq(int i) {
        int i2 = i / 3;
        return (zzey) this.zzd[i2 + i2 + 1];
    }

    private final zzgi zzr(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgi zzgiVar = (zzgi) this.zzd[i3];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzgiVarZzb = zzgf.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzgiVarZzb;
        return zzgiVarZzb;
    }

    private final Object zzs(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzt(Object obj, int i) {
        zzgi zzgiVarZzr = zzr(i);
        int iZzo = zzo(i) & 1048575;
        if (!zzE(obj, i)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, iZzo);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private final Object zzu(Object obj, int i, int i2) {
        zzgi zzgiVarZzr = zzr(i2);
        if (!zzI(obj, i, i2)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i2) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private static Field zzv(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzw(Object obj) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzx(Object obj, Object obj2, int i) {
        if (zzE(obj2, i)) {
            int iZzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i);
            if (!zzE(obj, i)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j, objZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzz(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzI(obj2, i2, i)) {
            int iZzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i);
            if (!zzI(obj, i2, i)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j, objZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzA(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i) {
        int iZzl = zzl(i);
        long j = 1048575 & iZzl;
        if (j == 1048575) {
            return;
        }
        zzhj.zzn(obj, j, (1 << (iZzl >>> 20)) | zzhj.zzc(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final int zza(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int length = this.zzc.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzo = zzo(i4);
            int i5 = this.zzc[i4];
            long j = 1048575 & iZzo;
            int iHashCode = 37;
            switch (zzn(iZzo)) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhj.zza(obj, j));
                    byte[] bArr = zzfa.zzd;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhj.zzb(obj, j));
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr2 = zzfa.zzd;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr3 = zzfa.zzd;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr4 = zzfa.zzd;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 7:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzfa.zza(zzhj.zzt(obj, j));
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 8:
                    i2 = i3 * 53;
                    iFloatToIntBits = ((String) zzhj.zzf(obj, j)).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 9:
                    Object objZzf = zzhj.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 11:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 12:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 13:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr5 = zzfa.zzd;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j);
                    byte[] bArr6 = zzfa.zzd;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object objZzf2 = zzhj.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 50:
                    i2 = i3 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 51:
                    if (zzI(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzhj.zzf(obj, j)).doubleValue());
                        byte[] bArr7 = zzfa.zzd;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzhj.zzf(obj, j)).floatValue());
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzI(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr8 = zzfa.zzd;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (zzI(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr9 = zzfa.zzd;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzI(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr10 = zzfa.zzd;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzfa.zza(((Boolean) zzhj.zzf(obj, j)).booleanValue());
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = ((String) zzhj.zzf(obj, j)).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzI(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr11 = zzfa.zzd;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzk(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzI(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr12 = zzfa.zzd;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (zzI(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
            }
        }
        return (i3 * 53) + this.zzl.zzb(obj).hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0246  */
    /* JADX WARN: Code duplicated, block: B:109:0x0296  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:121:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:168:0x040a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0410  */
    /* JADX WARN: Code duplicated, block: B:171:0x0415  */
    /* JADX WARN: Code duplicated, block: B:173:0x0424  */
    /* JADX WARN: Code duplicated, block: B:175:0x042a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0438  */
    /* JADX WARN: Code duplicated, block: B:178:0x0456  */
    /* JADX WARN: Code duplicated, block: B:180:0x0459  */
    /* JADX WARN: Code duplicated, block: B:182:0x0464 A[LOOP:3: B:181:0x0462->B:182:0x0464, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x0474  */
    /* JADX WARN: Code duplicated, block: B:187:0x0485 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x0487  */
    /* JADX WARN: Code duplicated, block: B:190:0x0498  */
    /* JADX WARN: Code duplicated, block: B:192:0x04a2 A[LOOP:4: B:189:0x0496->B:192:0x04a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:194:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:195:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:197:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:199:0x04d0 A[LOOP:5: B:198:0x04ce->B:199:0x04d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x04e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:207:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:209:0x0501 A[LOOP:6: B:206:0x04f7->B:209:0x0501, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:211:0x051b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0524  */
    /* JADX WARN: Code duplicated, block: B:214:0x0529  */
    /* JADX WARN: Code duplicated, block: B:215:0x0534 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0536  */
    /* JADX WARN: Code duplicated, block: B:219:0x0553  */
    /* JADX WARN: Code duplicated, block: B:221:0x0557  */
    /* JADX WARN: Code duplicated, block: B:223:0x0563  */
    /* JADX WARN: Code duplicated, block: B:225:0x0577 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:226:0x0579  */
    /* JADX WARN: Code duplicated, block: B:228:0x057f  */
    /* JADX WARN: Code duplicated, block: B:232:0x058e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0596  */
    /* JADX WARN: Code duplicated, block: B:236:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:239:0x05be  */
    /* JADX WARN: Code duplicated, block: B:243:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:245:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:247:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:249:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:251:0x05f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:253:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:256:0x0603  */
    /* JADX WARN: Code duplicated, block: B:258:0x060b  */
    /* JADX WARN: Code duplicated, block: B:260:0x0613  */
    /* JADX WARN: Code duplicated, block: B:262:0x0617 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:274:0x0643  */
    /* JADX WARN: Code duplicated, block: B:275:0x064b  */
    /* JADX WARN: Code duplicated, block: B:277:0x0654  */
    /* JADX WARN: Code duplicated, block: B:278:0x0678  */
    /* JADX WARN: Code duplicated, block: B:280:0x0683  */
    /* JADX WARN: Code duplicated, block: B:282:0x068f  */
    /* JADX WARN: Code duplicated, block: B:284:0x0697  */
    /* JADX WARN: Code duplicated, block: B:286:0x069f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:288:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:291:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:293:0x06be  */
    /* JADX WARN: Code duplicated, block: B:295:0x06c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:302:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:304:0x06eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:306:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:308:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x0706  */
    /* JADX WARN: Code duplicated, block: B:313:0x070e  */
    /* JADX WARN: Code duplicated, block: B:315:0x0716 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x0724  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:328:0x0743 A[PHI: r3 r4 r5 r7 r25
  0x0743: PHI (r3v69 sun.misc.Unsafe) = 
  (r3v64 sun.misc.Unsafe)
  (r3v66 sun.misc.Unsafe)
  (r3v67 sun.misc.Unsafe)
  (r3v68 sun.misc.Unsafe)
  (r3v71 sun.misc.Unsafe)
 binds: [B:394:0x0859, B:383:0x0820, B:367:0x07d5, B:343:0x077b, B:281:0x068d] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r4v49 int) = (r4v44 int), (r4v46 int), (r4v47 int), (r4v48 int), (r4v51 int) binds: [B:394:0x0859, B:383:0x0820, B:367:0x07d5, B:343:0x077b, B:281:0x068d] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r5v65 int) = (r5v60 int), (r5v62 int), (r5v63 int), (r5v64 int), (r5v67 int) binds: [B:394:0x0859, B:383:0x0820, B:367:0x07d5, B:343:0x077b, B:281:0x068d] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r7v14 int) = (r7v10 int), (r7v11 int), (r7v12 int), (r7v13 int), (r7v16 int) binds: [B:394:0x0859, B:383:0x0820, B:367:0x07d5, B:343:0x077b, B:281:0x068d] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r25v19 int) = (r25v15 int), (r25v16 int), (r25v17 int), (r25v18 int), (r25v21 int) binds: [B:394:0x0859, B:383:0x0820, B:367:0x07d5, B:343:0x077b, B:281:0x068d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:330:0x074a  */
    /* JADX WARN: Code duplicated, block: B:332:0x0756  */
    /* JADX WARN: Code duplicated, block: B:334:0x0761  */
    /* JADX WARN: Code duplicated, block: B:336:0x076b  */
    /* JADX WARN: Code duplicated, block: B:337:0x076d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:343:0x077b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:344:0x077d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0789  */
    /* JADX WARN: Code duplicated, block: B:347:0x078b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:350:0x0791  */
    /* JADX WARN: Code duplicated, block: B:352:0x0799  */
    /* JADX WARN: Code duplicated, block: B:354:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:355:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:357:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:359:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:361:0x07c1 A[LOOP:14: B:360:0x07bf->B:361:0x07c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:366:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:368:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:370:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:372:0x07ec A[LOOP:15: B:369:0x07e2->B:372:0x07ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:373:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:375:0x0802  */
    /* JADX WARN: Code duplicated, block: B:377:0x080d A[LOOP:16: B:376:0x080b->B:377:0x080d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:382:0x081f  */
    /* JADX WARN: Code duplicated, block: B:384:0x0822  */
    /* JADX WARN: Code duplicated, block: B:386:0x082f  */
    /* JADX WARN: Code duplicated, block: B:388:0x0837 A[LOOP:17: B:385:0x082d->B:388:0x0837, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:389:0x0841  */
    /* JADX WARN: Code duplicated, block: B:391:0x084d  */
    /* JADX WARN: Code duplicated, block: B:394:0x0859 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:395:0x085b  */
    /* JADX WARN: Code duplicated, block: B:396:0x086f  */
    /* JADX WARN: Code duplicated, block: B:398:0x087d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0888 A[LOOP:18: B:399:0x0886->B:400:0x0888, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:405:0x089b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:406:0x089d  */
    /* JADX WARN: Code duplicated, block: B:408:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:410:0x08b2 A[LOOP:19: B:407:0x08a8->B:410:0x08b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:411:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:413:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:415:0x08d5 A[LOOP:20: B:414:0x08d3->B:415:0x08d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:420:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:422:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:424:0x0900  */
    /* JADX WARN: Code duplicated, block: B:426:0x0908 A[LOOP:21: B:423:0x08fe->B:426:0x0908, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:427:0x0916  */
    /* JADX WARN: Code duplicated, block: B:429:0x0924  */
    /* JADX WARN: Code duplicated, block: B:431:0x092f A[LOOP:22: B:430:0x092d->B:431:0x092f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:436:0x0945  */
    /* JADX WARN: Code duplicated, block: B:438:0x0948  */
    /* JADX WARN: Code duplicated, block: B:440:0x0959  */
    /* JADX WARN: Code duplicated, block: B:442:0x0961 A[LOOP:23: B:439:0x0957->B:442:0x0961, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:444:0x0971  */
    /* JADX WARN: Code duplicated, block: B:446:0x0979 A[LOOP:2: B:443:0x096f->B:446:0x0979, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:447:0x098d A[PHI: r0 r7 r8 r9 r10 r11 r14 r25
  0x098d: PHI (r0v34 'this' com.google.android.gms.internal.auth.zzga<T>) = 
  (r0v1 'this' com.google.android.gms.internal.auth.zzga<T>)
  (r0v1 'this' com.google.android.gms.internal.auth.zzga<T>)
  (r0v1 'this' com.google.android.gms.internal.auth.zzga<T>)
  (r0v30 'this' com.google.android.gms.internal.auth.zzga<T>)
  (r0v32 'this' com.google.android.gms.internal.auth.zzga<T>)
  (r0v1 'this' com.google.android.gms.internal.auth.zzga<T>)
 binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]
  0x098d: PHI (r7v33 int) = (r7v7 int), (r7v8 int), (r7v9 int), (r7v24 int), (r7v27 int), (r7v37 int) binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]
  0x098d: PHI (r8v89 sun.misc.Unsafe) = 
  (r8v43 sun.misc.Unsafe)
  (r8v44 sun.misc.Unsafe)
  (r8v45 sun.misc.Unsafe)
  (r8v83 sun.misc.Unsafe)
  (r8v85 sun.misc.Unsafe)
  (r8v92 sun.misc.Unsafe)
 binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]
  0x098d: PHI (r9v76 int) = (r9v34 int), (r9v35 int), (r9v36 int), (r9v67 int), (r10v33 int), (r9v78 int) binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]
  0x098d: PHI (r10v76 int) = (r10v36 int), (r10v37 int), (r10v38 int), (r10v67 int), (r17v3 int), (r10v79 int) binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]
  0x098d: PHI (r11v43 int) = (r11v14 int), (r11v15 int), (r11v16 int), (r11v34 int), (r11v37 int), (r11v46 int) binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]
  0x098d: PHI (r14v40 int) = (r14v16 int), (r14v17 int), (r14v18 int), (r14v30 int), (r14v32 int), (r14v42 int) binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]
  0x098d: PHI (r25v38 int) = (r25v12 int), (r25v13 int), (r25v14 int), (r25v29 int), (r25v32 int), (r25v40 int) binds: [B:437:0x0946, B:421:0x08ed, B:405:0x089b, B:329:0x0747, B:279:0x067f, B:176:0x0436] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:457:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:460:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:462:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a07 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:465:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:467:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:468:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:470:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:471:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:473:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:474:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:476:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:482:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:483:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:485:0x0ac8  */
    /* JADX WARN: Code duplicated, block: B:488:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:490:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:491:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:492:0x0b2c  */
    /* JADX WARN: Code duplicated, block: B:494:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:496:0x0b46  */
    /* JADX WARN: Code duplicated, block: B:498:0x0b4c  */
    /* JADX WARN: Code duplicated, block: B:507:0x0b74  */
    /* JADX WARN: Code duplicated, block: B:508:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:510:0x0b88  */
    /* JADX WARN: Code duplicated, block: B:512:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:513:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:515:0x0ba2 A[PHI: r1 r5 r6 r7 r17 r20 r26
  0x0ba2: PHI (r1v162 int) = (r1v161 int), (r1v163 int) binds: [B:509:0x0b86, B:507:0x0b74] A[DONT_GENERATE, DONT_INLINE]
  0x0ba2: PHI (r5v89 com.google.android.gms.internal.auth.zzdt) = (r5v88 com.google.android.gms.internal.auth.zzdt), (r5v90 com.google.android.gms.internal.auth.zzdt) binds: [B:509:0x0b86, B:507:0x0b74] A[DONT_GENERATE, DONT_INLINE]
  0x0ba2: PHI (r6v49 int) = (r6v48 int), (r6v50 int) binds: [B:509:0x0b86, B:507:0x0b74] A[DONT_GENERATE, DONT_INLINE]
  0x0ba2: PHI (r7v49 java.lang.Object) = (r7v48 java.lang.Object), (r7v50 java.lang.Object) binds: [B:509:0x0b86, B:507:0x0b74] A[DONT_GENERATE, DONT_INLINE]
  0x0ba2: PHI (r17v20 int) = (r17v19 int), (r17v21 int) binds: [B:509:0x0b86, B:507:0x0b74] A[DONT_GENERATE, DONT_INLINE]
  0x0ba2: PHI (r20v17 int) = (r20v16 int), (r20v18 int) binds: [B:509:0x0b86, B:507:0x0b74] A[DONT_GENERATE, DONT_INLINE]
  0x0ba2: PHI (r26v10 sun.misc.Unsafe) = (r26v9 sun.misc.Unsafe), (r26v11 sun.misc.Unsafe) binds: [B:509:0x0b86, B:507:0x0b74] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:516:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:518:0x0bb6  */
    /* JADX WARN: Code duplicated, block: B:519:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:521:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:522:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:524:0x0bfb  */
    /* JADX WARN: Code duplicated, block: B:525:0x0c0d  */
    /* JADX WARN: Code duplicated, block: B:527:0x0c1d  */
    /* JADX WARN: Code duplicated, block: B:528:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:530:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:531:0x0c54  */
    /* JADX WARN: Code duplicated, block: B:533:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:534:0x0c7a A[PHI: r1 r5 r6 r7 r8 r17 r20 r26
  0x0c7a: PHI (r1v174 int) = 
  (r1v155 int)
  (r1v156 int)
  (r1v157 int)
  (r1v158 int)
  (r1v159 int)
  (r1v160 int)
  (r1v162 int)
  (r1v165 int)
  (r1v169 int)
  (r1v175 int)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0c7a: PHI (r5v99 com.google.android.gms.internal.auth.zzdt) = 
  (r5v82 com.google.android.gms.internal.auth.zzdt)
  (r5v83 com.google.android.gms.internal.auth.zzdt)
  (r5v84 com.google.android.gms.internal.auth.zzdt)
  (r5v85 com.google.android.gms.internal.auth.zzdt)
  (r5v86 com.google.android.gms.internal.auth.zzdt)
  (r5v87 com.google.android.gms.internal.auth.zzdt)
  (r5v89 com.google.android.gms.internal.auth.zzdt)
  (r5v91 com.google.android.gms.internal.auth.zzdt)
  (r5v94 com.google.android.gms.internal.auth.zzdt)
  (r5v100 com.google.android.gms.internal.auth.zzdt)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0c7a: PHI (r6v67 int) = 
  (r6v42 int)
  (r6v43 int)
  (r6v44 int)
  (r6v45 int)
  (r6v46 int)
  (r6v47 int)
  (r6v49 int)
  (r6v52 int)
  (r6v59 int)
  (r6v68 int)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0c7a: PHI (r7v60 java.lang.Object) = 
  (r7v42 java.lang.Object)
  (r7v43 java.lang.Object)
  (r7v44 java.lang.Object)
  (r7v45 java.lang.Object)
  (r7v46 java.lang.Object)
  (r7v47 java.lang.Object)
  (r7v49 java.lang.Object)
  (r7v51 java.lang.Object)
  (r7v55 java.lang.Object)
  (r7v61 java.lang.Object)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0c7a: PHI (r8v129 int) = 
  (r8v94 int)
  (r8v95 int)
  (r8v96 int)
  (r8v97 int)
  (r8v98 int)
  (r8v99 int)
  (r8v101 int)
  (r8v108 int)
  (r8v119 int)
  (r8v130 int)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0c7a: PHI (r17v28 int) = 
  (r17v13 int)
  (r17v14 int)
  (r17v15 int)
  (r17v16 int)
  (r17v17 int)
  (r17v18 int)
  (r17v20 int)
  (r17v22 int)
  (r17v24 int)
  (r17v29 int)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0c7a: PHI (r20v26 int) = 
  (r20v10 int)
  (r20v11 int)
  (r20v12 int)
  (r20v13 int)
  (r20v14 int)
  (r20v15 int)
  (r20v17 int)
  (r20v20 int)
  (r20v22 int)
  (r20v27 int)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0c7a: PHI (r26v14 sun.misc.Unsafe) = 
  (r26v9 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v10 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
 binds: [B:532:0x0c63, B:529:0x0c3d, B:526:0x0c1b, B:523:0x0bf9, B:520:0x0bd7, B:517:0x0bb4, B:515:0x0ba2, B:491:0x0b20, B:487:0x0adf, B:464:0x0a07] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:572:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x02dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x03a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x0480 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:0x04e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x063e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0639 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x062c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x0627 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x06dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x06d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x073e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0739 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x0734 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x072f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0776 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x07cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x081a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0896 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x08e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x0940 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0990 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x09c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x0c7d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x034a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x026d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x03ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x03e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x09ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x099f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0c93 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x09bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x050f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x050f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x05b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:681:0x0631 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x061f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x0619 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x06cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x06c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x071c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:700:0x0718 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:714:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:720:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:734:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:741:0x01e9 A[EDGE_INSN: B:741:0x01e9->B:736:0x01e9 BREAK  A[LOOP:26: B:82:0x01fc->B:85:0x0206], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e0 A[LOOP:24: B:74:0x01d6->B:77:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:85:0x0206 A[LOOP:26: B:82:0x01fc->B:85:0x0206, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x0215  */
    /* JADX WARN: Code duplicated, block: B:96:0x022d  */
    final int zzb(Object obj, byte[] bArr, int i, int i2, int i3, zzdt zzdtVar) throws IOException {
        int i4;
        Unsafe unsafe;
        int iZzi;
        int i5;
        int i6;
        int iZzm;
        int i7;
        int i8;
        int i9;
        int i10;
        Unsafe unsafe2;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int iZzn;
        long j;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z;
        int i20;
        int i21;
        int length;
        int i22;
        char[] cArr;
        int i23;
        int i24;
        byte b;
        byte b2;
        byte b3;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj2;
        int i31;
        int i32;
        int i33;
        int i34;
        zzez zzezVarZzd;
        int size;
        int i35;
        long j2;
        Unsafe unsafe3;
        Unsafe unsafe4;
        zzez zzezVar;
        zzez zzezVar2;
        int i36;
        Unsafe unsafe5;
        zzek zzekVar;
        int iZzh;
        zzek zzekVar2;
        int i37;
        zzer zzerVar;
        int iZzh2;
        zzer zzerVar2;
        int i38;
        zzfm zzfmVar;
        int iZzh3;
        zzfm zzfmVar2;
        int i39;
        int i40;
        int i41;
        Unsafe unsafe6;
        int iZzf;
        zzfm zzfmVar3;
        int iZzh4;
        zzfm zzfmVar4;
        int i42;
        zzew zzewVar;
        int iZzh5;
        zzew zzewVar2;
        int i43;
        zzdv zzdvVar;
        boolean z2;
        int iZzh6;
        boolean z3;
        zzdv zzdvVar2;
        int i44;
        boolean z4;
        Object obj3;
        int i45;
        int i46;
        int iZzh7;
        int i47;
        int i48;
        int i49;
        Object obj4;
        int iZzh8;
        int i50;
        int iZzh9;
        int i51;
        int iZzh10;
        int i52;
        int iZzj;
        zzey zzeyVarZzq;
        zzgz zzgzVar;
        int i53;
        int i54;
        Iterator it;
        Object objZzc;
        int iIntValue;
        int size2;
        Object objZzc2;
        int i55;
        int i56;
        Integer num;
        int iIntValue2;
        int i57;
        zzew zzewVar3;
        int iZzh11;
        int iZzh12;
        zzew zzewVar4;
        int i58;
        zzfm zzfmVar5;
        int iZzh13;
        zzfm zzfmVar6;
        int iZzh14;
        int i59;
        zzgi zzgiVarZzr;
        int i60;
        int iZzh15;
        int size3;
        int i61;
        Unsafe unsafe7;
        Object object;
        Unsafe unsafe8;
        long j3;
        int i62;
        zzdt zzdtVar2;
        int i63;
        int iZzk;
        boolean z5;
        int i64;
        zzdt zzdtVar3;
        int i65;
        int i66;
        zzey zzeyVarZzq2;
        this = this;
        Object obj5 = obj;
        i2 = i2;
        i3 = i3;
        zzdt zzdtVar4 = zzdtVar;
        zzw(obj);
        Unsafe unsafe9 = zzb;
        int i67 = 0;
        int iZzg = i;
        int i68 = -1;
        int i69 = 0;
        int i70 = 0;
        int i71 = 0;
        int i72 = 1048575;
        while (true) {
            if (iZzg < i2) {
                int i73 = iZzg + 1;
                int i74 = bArr[iZzg];
                if (i74 < 0) {
                    iZzi = zzdu.zzi(i74, bArr, i73, zzdtVar4);
                    i70 = zzdtVar4.zza;
                } else {
                    i70 = i74;
                    iZzi = i73;
                }
                int i75 = i70 >>> 3;
                if (i75 > i68) {
                    iZzm = (i75 < this.zze || i75 > this.zzf) ? -1 : this.zzm(i75, i69 / 3);
                } else {
                    if (i75 < this.zze || i75 > this.zzf) {
                        i5 = -1;
                        i6 = -1;
                    } else {
                        iZzm = this.zzm(i75, i67);
                    }
                    if (i6 == i5) {
                        i7 = iZzi;
                        i8 = i71;
                        i9 = i72;
                        i10 = i75;
                        unsafe2 = unsafe9;
                        i3 = i3;
                        i2 = i2;
                    } else {
                        i11 = i70 & 7;
                        iArr = this.zzc;
                        i12 = iArr[i6 + 1];
                        i13 = i70;
                        iZzn = zzn(i12);
                        j = i12 & 1048575;
                        if (iZzn <= 17) {
                            int i76 = iArr[i6 + 2];
                            i14 = 1 << (i76 >>> 20);
                            i15 = 1048575;
                            i16 = i76 & 1048575;
                            if (i16 != i72) {
                                if (i72 != 1048575) {
                                    unsafe9.putInt(obj5, i72, i71);
                                    i15 = 1048575;
                                }
                                if (i16 == i15) {
                                    i27 = 0;
                                } else {
                                    i27 = unsafe9.getInt(obj5, i16);
                                }
                                i8 = i27;
                                i9 = i16;
                            } else {
                                i8 = i71;
                                i9 = i72;
                            }
                            switch (iZzn) {
                                case 0:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 1) {
                                        zzhj.zzl(obj5, j, Double.longBitsToDouble(zzdu.zzn(bArr, iZzi)));
                                        iZzg = iZzi + 8;
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 1:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 5) {
                                        zzhj.zzm(obj5, j, Float.intBitsToFloat(zzdu.zzb(bArr, iZzi)));
                                        iZzg = iZzi + 4;
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 0) {
                                        int iZzk2 = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                        unsafe9.putLong(obj, j, zzdtVar4.zzb);
                                        i71 = i8 | i14;
                                        i2 = i2;
                                        i3 = i3;
                                        i70 = i18;
                                        i69 = i17;
                                        iZzg = iZzk2;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 0) {
                                        iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                        unsafe9.putInt(obj5, j, zzdtVar4.zza);
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i19 = iZzi;
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 1) {
                                        unsafe9.putLong(obj, j, zzdu.zzn(bArr, i19));
                                        iZzg = i19 + 8;
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        iZzi = i19;
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i19 = iZzi;
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 5) {
                                        unsafe9.putInt(obj5, j, zzdu.zzb(bArr, i19));
                                        iZzg = i19 + 4;
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        iZzi = i19;
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 7:
                                    i19 = iZzi;
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 0) {
                                        iZzg = zzdu.zzk(bArr, i19, zzdtVar4);
                                        if (zzdtVar4.zzb != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        zzhj.zzk(obj5, j, z);
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        iZzi = i19;
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 8:
                                    i19 = iZzi;
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 2) {
                                        if ((i12 & 536870912) != 0) {
                                            iZzg = zzdu.zzh(bArr, i19, zzdtVar4);
                                            i21 = zzdtVar4.zza;
                                            if (i21 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i21 == 0) {
                                                zzdtVar4.zzc = "";
                                            } else {
                                                int i77 = zzhn.zza;
                                                length = bArr.length;
                                                if ((((length - iZzg) - i21) | iZzg | i21) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzg), Integer.valueOf(i21)));
                                                }
                                                i22 = iZzg + i21;
                                                cArr = new char[i21];
                                                i23 = 0;
                                                while (iZzg < i22) {
                                                    b3 = bArr[iZzg];
                                                    if (zzhk.zzd(b3)) {
                                                        iZzg++;
                                                        cArr[i23] = (char) b3;
                                                        i23++;
                                                    } else {
                                                        while (iZzg < i22) {
                                                            i24 = iZzg + 1;
                                                            b = bArr[iZzg];
                                                            if (zzhk.zzd(b)) {
                                                                cArr[i23] = (char) b;
                                                                i23++;
                                                                iZzg = i24;
                                                                while (iZzg < i22) {
                                                                    b2 = bArr[iZzg];
                                                                    if (zzhk.zzd(b2)) {
                                                                    }
                                                                    iZzg++;
                                                                    cArr[i23] = (char) b2;
                                                                    i23++;
                                                                    break;
                                                                }
                                                            } else if (b < -32) {
                                                                if (i24 < i22) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                iZzg += 2;
                                                                zzhk.zzc(b, bArr[i24], cArr, i23);
                                                                i23++;
                                                            } else if (b < -16) {
                                                                if (i24 < i22 - 1) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                int i78 = iZzg + 2;
                                                                iZzg += 3;
                                                                zzhk.zzb(b, bArr[i24], bArr[i78], cArr, i23);
                                                                i23++;
                                                            } else {
                                                                if (i24 < i22 - 2) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                byte b4 = bArr[i24];
                                                                int i79 = iZzg + 3;
                                                                byte b5 = bArr[iZzg + 2];
                                                                iZzg += 4;
                                                                zzhk.zza(b, b4, b5, bArr[i79], cArr, i23);
                                                                i23 += 2;
                                                            }
                                                        }
                                                        zzdtVar4.zzc = new String(cArr, 0, i23);
                                                        iZzg = i22;
                                                    }
                                                }
                                                while (iZzg < i22) {
                                                    i24 = iZzg + 1;
                                                    b = bArr[iZzg];
                                                    if (zzhk.zzd(b)) {
                                                        cArr[i23] = (char) b;
                                                        i23++;
                                                        iZzg = i24;
                                                        while (iZzg < i22) {
                                                            b2 = bArr[iZzg];
                                                            if (zzhk.zzd(b2)) {
                                                            }
                                                            iZzg++;
                                                            cArr[i23] = (char) b2;
                                                            i23++;
                                                            break;
                                                        }
                                                    } else if (b < -32) {
                                                        if (i24 < i22) {
                                                            throw zzfb.zzb();
                                                        }
                                                        iZzg += 2;
                                                        zzhk.zzc(b, bArr[i24], cArr, i23);
                                                        i23++;
                                                    } else if (b < -16) {
                                                        if (i24 < i22 - 1) {
                                                            throw zzfb.zzb();
                                                        }
                                                        int i710 = iZzg + 2;
                                                        iZzg += 3;
                                                        zzhk.zzb(b, bArr[i24], bArr[i710], cArr, i23);
                                                        i23++;
                                                    } else {
                                                        if (i24 < i22 - 2) {
                                                            throw zzfb.zzb();
                                                        }
                                                        byte b6 = bArr[i24];
                                                        int i711 = iZzg + 3;
                                                        byte b7 = bArr[iZzg + 2];
                                                        iZzg += 4;
                                                        zzhk.zza(b, b6, b7, bArr[i711], cArr, i23);
                                                        i23 += 2;
                                                    }
                                                }
                                                zzdtVar4.zzc = new String(cArr, 0, i23);
                                                iZzg = i22;
                                            }
                                        } else {
                                            iZzg = zzdu.zzh(bArr, i19, zzdtVar4);
                                            i20 = zzdtVar4.zza;
                                            if (i20 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i20 == 0) {
                                                zzdtVar4.zzc = "";
                                            } else {
                                                zzdtVar4.zzc = new String(bArr, iZzg, i20, zzfa.zzb);
                                                iZzg += i20;
                                            }
                                        }
                                        unsafe9.putObject(obj5, j, zzdtVar4.zzc);
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        iZzi = i19;
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 9:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 2) {
                                        Object objZzt = this.zzt(obj5, i17);
                                        iZzg = zzdu.zzm(objZzt, this.zzr(i17), bArr, iZzi, i2, zzdtVar);
                                        this.zzB(obj5, i17, objZzt);
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 10:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 2) {
                                        iZzg = zzdu.zza(bArr, iZzi, zzdtVar4);
                                        unsafe9.putObject(obj5, j, zzdtVar4.zzc);
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 12:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 0) {
                                        iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                        i25 = zzdtVar4.zza;
                                        zzey zzeyVarZzq3 = this.zzq(i17);
                                        if ((i12 & Integer.MIN_VALUE) != 0 || zzeyVarZzq3 == null || zzeyVarZzq3.zza()) {
                                            unsafe9.putInt(obj5, j, i25);
                                            i71 = i8 | i14;
                                            i70 = i18;
                                            i69 = i17;
                                            i68 = i75;
                                        } else {
                                            zzc(obj).zzh(i18, Long.valueOf(i25));
                                            i2 = i2;
                                            i3 = i3;
                                            i70 = i18;
                                            i69 = i17;
                                            i68 = i75;
                                            i71 = i8;
                                        }
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 15:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 0) {
                                        iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                        unsafe9.putInt(obj5, j, zzej.zzb(zzdtVar4.zza));
                                        i71 = i8 | i14;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                case 16:
                                    if (i11 == 0) {
                                        int iZzk3 = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                        i17 = i6;
                                        i18 = i13;
                                        unsafe9.putLong(obj, j, zzej.zzc(zzdtVar4.zzb));
                                        i71 = i8 | i14;
                                        iZzg = iZzk3;
                                        i70 = i18;
                                        i69 = i17;
                                        i68 = i75;
                                        i72 = i9;
                                        i67 = 0;
                                    } else {
                                        i2 = i2;
                                        i26 = i13;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                                default:
                                    i17 = i6;
                                    i18 = i13;
                                    if (i11 == 3) {
                                        Object objZzt2 = this.zzt(obj5, i17);
                                        i69 = i17;
                                        int iZzl = zzdu.zzl(objZzt2, this.zzr(i17), bArr, iZzi, i2, (i75 << 3) | 4, zzdtVar);
                                        this.zzB(obj5, i69, objZzt2);
                                        i3 = i3;
                                        zzdtVar4 = zzdtVar4;
                                        unsafe9 = unsafe9;
                                        i2 = i2;
                                        iZzg = iZzl;
                                        i72 = i9;
                                        i67 = 0;
                                        i71 = i8 | i14;
                                        i68 = i75;
                                        i70 = i18;
                                    } else {
                                        i26 = i18;
                                        i6 = i17;
                                        i67 = i6;
                                        unsafe2 = unsafe9;
                                        i7 = iZzi;
                                        i10 = i75;
                                        i70 = i26;
                                    }
                                    break;
                            }
                        } else {
                            i28 = i6;
                            i9 = i72;
                            i29 = i13;
                            i30 = i75;
                            obj2 = "";
                            i2 = i2;
                            i8 = i71;
                            if (iZzn == 27) {
                                if (iZzn <= 49) {
                                    j2 = i12;
                                    i67 = i28;
                                    unsafe3 = zzb;
                                    unsafe4 = unsafe9;
                                    zzezVar = (zzez) unsafe3.getObject(obj5, j);
                                    if (zzezVar.zzc()) {
                                        obj2 = obj2;
                                        zzezVar2 = zzezVar;
                                    } else {
                                        size3 = zzezVar.size();
                                        if (size3 == 0) {
                                            i61 = 10;
                                        } else {
                                            i61 = size3 + size3;
                                        }
                                        zzez zzezVarZzd2 = zzezVar.zzd(i61);
                                        unsafe3.putObject(obj5, j, zzezVarZzd2);
                                        zzezVar2 = zzezVarZzd2;
                                    }
                                    switch (iZzn) {
                                        case 18:
                                        case 35:
                                            iZzi = iZzi;
                                            i2 = i2;
                                            i30 = i30;
                                            i67 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            if (i11 == 2) {
                                                zzekVar2 = (zzek) zzezVar2;
                                                iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i37 = zzdtVar4.zza + iZzg;
                                                while (iZzg < i37) {
                                                    zzekVar2.zze(Double.longBitsToDouble(zzdu.zzn(bArr, iZzg)));
                                                    iZzg += 8;
                                                }
                                                if (iZzg != i37) {
                                                    throw zzfb.zzf();
                                                }
                                            } else if (i11 == 1) {
                                                zzekVar = (zzek) zzezVar2;
                                                zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr, iZzi)));
                                                iZzg = iZzi + 8;
                                                while (iZzg < i2) {
                                                    iZzh = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr, iZzh)));
                                                        iZzg = iZzh + 8;
                                                    }
                                                }
                                            } else {
                                                iZzg = iZzi;
                                            }
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            iZzi = iZzi;
                                            i2 = i2;
                                            i30 = i30;
                                            i67 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            if (i11 == 2) {
                                                zzerVar2 = (zzer) zzezVar2;
                                                iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i38 = zzdtVar4.zza + iZzg;
                                                while (iZzg < i38) {
                                                    zzerVar2.zze(Float.intBitsToFloat(zzdu.zzb(bArr, iZzg)));
                                                    iZzg += 4;
                                                }
                                                if (iZzg != i38) {
                                                    throw zzfb.zzf();
                                                }
                                            } else if (i11 == 5) {
                                                zzerVar = (zzer) zzezVar2;
                                                zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr, iZzi)));
                                                iZzg = iZzi + 4;
                                                while (iZzg < i2) {
                                                    iZzh2 = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr, iZzh2)));
                                                        iZzg = iZzh2 + 4;
                                                    }
                                                }
                                            } else {
                                                iZzg = iZzi;
                                            }
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            iZzi = iZzi;
                                            i2 = i2;
                                            i30 = i30;
                                            i67 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            if (i11 == 2) {
                                                zzfmVar2 = (zzfm) zzezVar2;
                                                iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i39 = zzdtVar4.zza + iZzg;
                                                while (iZzg < i39) {
                                                    iZzg = zzdu.zzk(bArr, iZzg, zzdtVar4);
                                                    zzfmVar2.zze(zzdtVar4.zzb);
                                                }
                                                if (iZzg != i39) {
                                                    throw zzfb.zzf();
                                                }
                                            } else if (i11 == 0) {
                                                zzfmVar = (zzfm) zzezVar2;
                                                iZzg = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                                zzfmVar.zze(zzdtVar4.zzb);
                                                while (iZzg < i2) {
                                                    iZzh3 = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        iZzg = zzdu.zzk(bArr, iZzh3, zzdtVar4);
                                                        zzfmVar.zze(zzdtVar4.zzb);
                                                    }
                                                }
                                            } else {
                                                iZzg = iZzi;
                                            }
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            i40 = i30;
                                            i41 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe6 = unsafe4;
                                            if (i11 == 2) {
                                                iZzf = zzdu.zzf(bArr, iZzi, zzezVar2, zzdtVar4);
                                                iZzg = iZzf;
                                                unsafe5 = unsafe6;
                                                i30 = i40;
                                                i67 = i41;
                                                i2 = i2;
                                            } else if (i11 == 0) {
                                                iZzi = iZzi;
                                                unsafe5 = unsafe6;
                                                i30 = i40;
                                                i67 = i41;
                                                i2 = i2;
                                                iZzg = zzdu.zzj(i36, bArr, iZzi, i2, zzezVar2, zzdtVar);
                                            } else {
                                                iZzi = iZzi;
                                                unsafe5 = unsafe6;
                                                i30 = i40;
                                                i67 = i41;
                                                i2 = i2;
                                                iZzg = iZzi;
                                            }
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            i40 = i30;
                                            i41 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe6 = unsafe4;
                                            if (i11 == 2) {
                                                if (i11 == 1) {
                                                    zzfmVar3 = (zzfm) zzezVar2;
                                                    zzfmVar3.zze(zzdu.zzn(bArr, iZzi));
                                                    iZzf = iZzi + 8;
                                                    while (iZzf < i2) {
                                                        iZzh4 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                        if (i36 == zzdtVar4.zza) {
                                                            zzfmVar3.zze(zzdu.zzn(bArr, iZzh4));
                                                            iZzf = iZzh4 + 8;
                                                        }
                                                    }
                                                }
                                                iZzi = iZzi;
                                                unsafe5 = unsafe6;
                                                i30 = i40;
                                                i67 = i41;
                                                i2 = i2;
                                                iZzg = iZzi;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            } else {
                                                zzfmVar4 = (zzfm) zzezVar2;
                                                iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i42 = zzdtVar4.zza + iZzf;
                                                while (iZzf < i42) {
                                                    zzfmVar4.zze(zzdu.zzn(bArr, iZzf));
                                                    iZzf += 8;
                                                }
                                                if (iZzf != i42) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            iZzg = iZzf;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            i40 = i30;
                                            i41 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe6 = unsafe4;
                                            if (i11 == 2) {
                                                if (i11 == 5) {
                                                    zzewVar = (zzew) zzezVar2;
                                                    zzewVar.zze(zzdu.zzb(bArr, iZzi));
                                                    iZzf = iZzi + 4;
                                                    while (iZzf < i2) {
                                                        iZzh5 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                        if (i36 == zzdtVar4.zza) {
                                                            zzewVar.zze(zzdu.zzb(bArr, iZzh5));
                                                            iZzf = iZzh5 + 4;
                                                        }
                                                    }
                                                }
                                                iZzi = iZzi;
                                                unsafe5 = unsafe6;
                                                i30 = i40;
                                                i67 = i41;
                                                i2 = i2;
                                                iZzg = iZzi;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            } else {
                                                zzewVar2 = (zzew) zzezVar2;
                                                iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i43 = zzdtVar4.zza + iZzf;
                                                while (iZzf < i43) {
                                                    zzewVar2.zze(zzdu.zzb(bArr, iZzf));
                                                    iZzf += 4;
                                                }
                                                if (iZzf != i43) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            iZzg = iZzf;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            i40 = i30;
                                            i41 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe6 = unsafe4;
                                            if (i11 == 2) {
                                                if (i11 == 0) {
                                                    zzdvVar = (zzdv) zzezVar2;
                                                    iZzf = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                                    if (zzdtVar4.zzb != 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    zzdvVar.zze(z2);
                                                    while (iZzf < i2) {
                                                        iZzh6 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                        if (i36 == zzdtVar4.zza) {
                                                            iZzf = zzdu.zzk(bArr, iZzh6, zzdtVar4);
                                                            if (zzdtVar4.zzb != 0) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            zzdvVar.zze(z3);
                                                        }
                                                    }
                                                }
                                                iZzi = iZzi;
                                                unsafe5 = unsafe6;
                                                i30 = i40;
                                                i67 = i41;
                                                i2 = i2;
                                                iZzg = iZzi;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            } else {
                                                zzdvVar2 = (zzdv) zzezVar2;
                                                iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i44 = zzdtVar4.zza + iZzf;
                                                while (iZzf < i44) {
                                                    iZzf = zzdu.zzk(bArr, iZzf, zzdtVar4);
                                                    if (zzdtVar4.zzb != 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    zzdvVar2.zze(z4);
                                                }
                                                if (iZzf != i44) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            iZzg = iZzf;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 26:
                                            i40 = i30;
                                            i41 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe6 = unsafe4;
                                            if (i11 == 2) {
                                                if ((j2 & 536870912) == 0) {
                                                    iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                    i49 = zzdtVar4.zza;
                                                    if (i49 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i49 == 0) {
                                                        obj4 = obj2;
                                                        zzezVar2.add(obj4);
                                                    } else {
                                                        obj4 = obj2;
                                                        zzezVar2.add(new String(bArr, iZzf, i49, zzfa.zzb));
                                                        iZzf += i49;
                                                    }
                                                    while (iZzf < i2) {
                                                        iZzh8 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                        if (i36 == zzdtVar4.zza) {
                                                            iZzf = zzdu.zzh(bArr, iZzh8, zzdtVar4);
                                                            i50 = zzdtVar4.zza;
                                                            if (i50 >= 0) {
                                                                throw zzfb.zzc();
                                                            }
                                                            if (i50 == 0) {
                                                                zzezVar2.add(obj4);
                                                            } else {
                                                                zzezVar2.add(new String(bArr, iZzf, i50, zzfa.zzb));
                                                                iZzf += i50;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    obj3 = obj2;
                                                    iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                    i45 = zzdtVar4.zza;
                                                    if (i45 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i45 == 0) {
                                                        zzezVar2.add(obj3);
                                                    } else {
                                                        i46 = iZzf + i45;
                                                        if (zzhn.zzc(bArr, iZzf, i46)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        zzezVar2.add(new String(bArr, iZzf, i45, zzfa.zzb));
                                                        iZzf = i46;
                                                    }
                                                    while (iZzf < i2) {
                                                        iZzh7 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                        if (i36 == zzdtVar4.zza) {
                                                            iZzf = zzdu.zzh(bArr, iZzh7, zzdtVar4);
                                                            i47 = zzdtVar4.zza;
                                                            if (i47 >= 0) {
                                                                throw zzfb.zzc();
                                                            }
                                                            if (i47 == 0) {
                                                                zzezVar2.add(obj3);
                                                            } else {
                                                                i48 = iZzf + i47;
                                                                if (zzhn.zzc(bArr, iZzf, i48)) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                zzezVar2.add(new String(bArr, iZzf, i47, zzfa.zzb));
                                                                iZzf = i48;
                                                            }
                                                        }
                                                    }
                                                }
                                                iZzg = iZzf;
                                                unsafe5 = unsafe6;
                                                i30 = i40;
                                                i67 = i41;
                                                i2 = i2;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            }
                                            iZzi = iZzi;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 27:
                                            iZzi = iZzi;
                                            i8 = i8;
                                            if (i11 == 2) {
                                                this = this;
                                                i36 = i29;
                                                zzdtVar4 = zzdtVar4;
                                                i30 = i30;
                                                i67 = i67;
                                                i2 = i2;
                                                iZzg = zzdu.zze(this.zzr(i67), i29, bArr, iZzi, i2, zzezVar2, zzdtVar);
                                                unsafe5 = unsafe4;
                                            } else {
                                                this = this;
                                                i36 = i29;
                                                i2 = i2;
                                                unsafe5 = unsafe4;
                                                iZzg = iZzi;
                                            }
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 28:
                                            iZzi = iZzi;
                                            i2 = i2;
                                            i8 = i8;
                                            if (i11 == 2) {
                                                iZzh9 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i51 = zzdtVar4.zza;
                                                if (i51 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i51 <= bArr.length - iZzh9) {
                                                    throw zzfb.zzf();
                                                }
                                                if (i51 == 0) {
                                                    zzezVar2.add(zzef.zzb);
                                                } else {
                                                    zzezVar2.add(zzef.zzk(bArr, iZzh9, i51));
                                                    iZzh9 += i51;
                                                }
                                                while (iZzh9 < i2) {
                                                    iZzh10 = zzdu.zzh(bArr, iZzh9, zzdtVar4);
                                                    if (i29 == zzdtVar4.zza) {
                                                        iZzg = iZzh9;
                                                        i36 = i29;
                                                        i67 = i67;
                                                        i2 = i2;
                                                        unsafe5 = unsafe4;
                                                        if (iZzg != iZzi) {
                                                            i3 = i3;
                                                            i70 = i36;
                                                            unsafe9 = unsafe5;
                                                            i68 = i30;
                                                            i69 = i67;
                                                            i71 = i8;
                                                            i72 = i9;
                                                            i67 = 0;
                                                            obj5 = obj;
                                                        } else {
                                                            i7 = iZzg;
                                                            i70 = i36;
                                                            unsafe2 = unsafe5;
                                                            i10 = i30;
                                                            i2 = i2;
                                                            obj5 = obj;
                                                            i3 = i3;
                                                        }
                                                        break;
                                                    } else {
                                                        iZzh9 = zzdu.zzh(bArr, iZzh10, zzdtVar4);
                                                        i52 = zzdtVar4.zza;
                                                        if (i52 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i52 <= bArr.length - iZzh9) {
                                                            throw zzfb.zzf();
                                                        }
                                                        if (i52 == 0) {
                                                            zzezVar2.add(zzef.zzb);
                                                        } else {
                                                            zzezVar2.add(zzef.zzk(bArr, iZzh9, i52));
                                                            iZzh9 += i52;
                                                        }
                                                    }
                                                }
                                                iZzg = iZzh9;
                                                i36 = i29;
                                                i67 = i67;
                                                i2 = i2;
                                                unsafe5 = unsafe4;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            } else {
                                                this = this;
                                                i36 = i29;
                                                i2 = i2;
                                                unsafe5 = unsafe4;
                                                iZzg = iZzi;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            if (i11 == 2) {
                                                iZzj = zzdu.zzf(bArr, iZzi, zzezVar2, zzdtVar4);
                                                iZzi = iZzi;
                                            } else if (i11 == 0) {
                                                this = this;
                                                i36 = i29;
                                                unsafe5 = unsafe4;
                                                i2 = i2;
                                                iZzg = iZzi;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            } else {
                                                iZzi = iZzi;
                                                iZzj = zzdu.zzj(i29, bArr, iZzi, i2, zzezVar2, zzdtVar);
                                            }
                                            zzeyVarZzq = this.zzq(i67);
                                            zzgzVar = this.zzl;
                                            int i80 = zzgk.zza;
                                            if (zzeyVarZzq != null) {
                                                i53 = iZzj;
                                                i54 = i67;
                                            } else if (zzezVar2 instanceof RandomAccess) {
                                                size2 = zzezVar2.size();
                                                i53 = iZzj;
                                                objZzc2 = null;
                                                i55 = 0;
                                                i56 = 0;
                                                while (i55 < size2) {
                                                    num = (Integer) zzezVar2.get(i55);
                                                    int i81 = i67;
                                                    iIntValue2 = num.intValue();
                                                    if (zzeyVarZzq.zza()) {
                                                        if (i55 != i56) {
                                                            zzezVar2.set(i56, num);
                                                        }
                                                        i56++;
                                                    } else {
                                                        objZzc2 = zzgk.zzc(obj5, i30, iIntValue2, objZzc2, zzgzVar);
                                                    }
                                                    i55++;
                                                    i67 = i81;
                                                }
                                                i54 = i67;
                                                if (i56 != size2) {
                                                    zzezVar2.subList(i56, size2).clear();
                                                }
                                            } else {
                                                i53 = iZzj;
                                                i54 = i67;
                                                it = zzezVar2.iterator();
                                                objZzc = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzeyVarZzq.zza()) {
                                                        objZzc = zzgk.zzc(obj5, i30, iIntValue, objZzc, zzgzVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            iZzg = i53;
                                            i36 = i29;
                                            i67 = i54;
                                            i2 = i2;
                                            unsafe5 = unsafe4;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i57 = i29;
                                            if (i11 == 2) {
                                                zzewVar4 = (zzew) zzezVar2;
                                                iZzh11 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i58 = zzdtVar4.zza + iZzh11;
                                                while (iZzh11 < i58) {
                                                    iZzh11 = zzdu.zzh(bArr, iZzh11, zzdtVar4);
                                                    zzewVar4.zze(zzej.zzb(zzdtVar4.zza));
                                                }
                                                if (iZzh11 != i58) {
                                                    throw zzfb.zzf();
                                                }
                                            } else if (i11 == 0) {
                                                i36 = i57;
                                                unsafe5 = unsafe4;
                                                i2 = i2;
                                                iZzg = iZzi;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                                break;
                                            } else {
                                                zzewVar3 = (zzew) zzezVar2;
                                                iZzh11 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                zzewVar3.zze(zzej.zzb(zzdtVar4.zza));
                                                while (iZzh11 < i2) {
                                                    iZzh12 = zzdu.zzh(bArr, iZzh11, zzdtVar4);
                                                    if (i57 == zzdtVar4.zza) {
                                                        iZzh11 = zzdu.zzh(bArr, iZzh12, zzdtVar4);
                                                        zzewVar3.zze(zzej.zzb(zzdtVar4.zza));
                                                    }
                                                }
                                            }
                                            iZzg = iZzh11;
                                            i30 = i30;
                                            i36 = i57;
                                            i67 = i67;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            i2 = i2;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            if (i11 == 2) {
                                                zzfmVar6 = (zzfm) zzezVar2;
                                                iZzh14 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i59 = zzdtVar4.zza + iZzh14;
                                                while (iZzh14 < i59) {
                                                    iZzh14 = zzdu.zzk(bArr, iZzh14, zzdtVar4);
                                                    zzfmVar6.zze(zzej.zzc(zzdtVar4.zzb));
                                                }
                                                if (iZzh14 == i59) {
                                                    throw zzfb.zzf();
                                                }
                                                iZzi = iZzi;
                                                iZzg = iZzh14;
                                                i2 = i2;
                                                i30 = i30;
                                                i67 = i67;
                                                i36 = i29;
                                                i8 = i8;
                                                unsafe5 = unsafe4;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            } else if (i11 == 0) {
                                                zzfmVar5 = (zzfm) zzezVar2;
                                                iZzh11 = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                                zzfmVar5.zze(zzej.zzc(zzdtVar4.zzb));
                                                while (true) {
                                                    if (iZzh11 < i2) {
                                                        iZzh13 = zzdu.zzh(bArr, iZzh11, zzdtVar4);
                                                        i57 = i29;
                                                        if (i57 == zzdtVar4.zza) {
                                                            iZzh11 = zzdu.zzk(bArr, iZzh13, zzdtVar4);
                                                            zzfmVar5.zze(zzej.zzc(zzdtVar4.zzb));
                                                            i29 = i57;
                                                        }
                                                    } else {
                                                        i57 = i29;
                                                    }
                                                }
                                                iZzg = iZzh11;
                                                i30 = i30;
                                                i36 = i57;
                                                i67 = i67;
                                                i8 = i8;
                                                unsafe5 = unsafe4;
                                                i2 = i2;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            } else {
                                                iZzi = iZzi;
                                                i2 = i2;
                                                i36 = i29;
                                                i8 = i8;
                                                unsafe5 = unsafe4;
                                                iZzg = iZzi;
                                                if (iZzg != iZzi) {
                                                    i3 = i3;
                                                    i70 = i36;
                                                    unsafe9 = unsafe5;
                                                    i68 = i30;
                                                    i69 = i67;
                                                    i71 = i8;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    obj5 = obj;
                                                } else {
                                                    i7 = iZzg;
                                                    i70 = i36;
                                                    unsafe2 = unsafe5;
                                                    i10 = i30;
                                                    i2 = i2;
                                                    obj5 = obj;
                                                    i3 = i3;
                                                }
                                            }
                                            break;
                                        default:
                                            iZzi = iZzi;
                                            i2 = i2;
                                            i30 = i30;
                                            i67 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            if (i11 == 3) {
                                                zzgiVarZzr = this.zzr(i67);
                                                i60 = (i36 & (-8)) | 4;
                                                iZzg = zzdu.zzc(zzgiVarZzr, bArr, iZzi, i2, i60, zzdtVar);
                                                zzezVar2.add(zzdtVar4.zzc);
                                                while (iZzg < i2) {
                                                    iZzh15 = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        iZzg = zzdu.zzc(zzgiVarZzr, bArr, iZzh15, i2, i60, zzdtVar);
                                                        zzezVar2.add(zzdtVar4.zzc);
                                                    }
                                                }
                                            } else {
                                                iZzg = iZzi;
                                            }
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                    }
                                } else {
                                    unsafe2 = unsafe9;
                                    i8 = i8;
                                    i33 = iZzi;
                                    i34 = i28;
                                    i31 = i30;
                                    if (iZzn == 50) {
                                        unsafe8 = zzb;
                                        j3 = iArr[i34 + 2] & 1048575;
                                        switch (iZzn) {
                                            case 51:
                                                i26 = i29;
                                                i62 = i33;
                                                zzdtVar2 = zzdtVar4;
                                                i63 = i34;
                                                i10 = i31;
                                                obj5 = obj;
                                                i2 = i2;
                                                if (i11 == 1) {
                                                    unsafe8.putObject(obj5, j, Double.valueOf(Double.longBitsToDouble(zzdu.zzn(bArr, i62))));
                                                    iZzk = i62 + 8;
                                                    unsafe8.putInt(obj5, j3, i10);
                                                } else {
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i82 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i82;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 52:
                                                i26 = i29;
                                                i62 = i33;
                                                zzdtVar2 = zzdtVar4;
                                                i63 = i34;
                                                i10 = i31;
                                                obj5 = obj;
                                                i2 = i2;
                                                if (i11 == 5) {
                                                    unsafe8.putObject(obj5, j, Float.valueOf(Float.intBitsToFloat(zzdu.zzb(bArr, i62))));
                                                    iZzk = i62 + 4;
                                                    unsafe8.putInt(obj5, j3, i10);
                                                } else {
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i83 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i83;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                i26 = i29;
                                                i62 = i33;
                                                zzdtVar2 = zzdtVar4;
                                                i63 = i34;
                                                i10 = i31;
                                                obj5 = obj;
                                                i2 = i2;
                                                if (i11 == 0) {
                                                    iZzk = zzdu.zzk(bArr, i62, zzdtVar2);
                                                    unsafe8.putObject(obj5, j, Long.valueOf(zzdtVar2.zzb));
                                                    unsafe8.putInt(obj5, j3, i10);
                                                } else {
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i84 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i84;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i26 = i29;
                                                i62 = i33;
                                                zzdtVar2 = zzdtVar4;
                                                i63 = i34;
                                                i10 = i31;
                                                obj5 = obj;
                                                i2 = i2;
                                                if (i11 == 0) {
                                                    iZzk = zzdu.zzh(bArr, i62, zzdtVar2);
                                                    unsafe8.putObject(obj5, j, Integer.valueOf(zzdtVar2.zza));
                                                    unsafe8.putInt(obj5, j3, i10);
                                                } else {
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i85 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i85;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                i26 = i29;
                                                i62 = i33;
                                                zzdtVar2 = zzdtVar4;
                                                i63 = i34;
                                                i10 = i31;
                                                obj5 = obj;
                                                i2 = i2;
                                                if (i11 == 1) {
                                                    unsafe8.putObject(obj5, j, Long.valueOf(zzdu.zzn(bArr, i62)));
                                                    iZzk = i62 + 8;
                                                    unsafe8.putInt(obj5, j3, i10);
                                                } else {
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i86 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i86;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                i26 = i29;
                                                i62 = i33;
                                                zzdtVar2 = zzdtVar4;
                                                i63 = i34;
                                                i10 = i31;
                                                obj5 = obj;
                                                i2 = i2;
                                                if (i11 == 5) {
                                                    unsafe8.putObject(obj5, j, Integer.valueOf(zzdu.zzb(bArr, i62)));
                                                    iZzk = i62 + 4;
                                                    unsafe8.putInt(obj5, j3, i10);
                                                } else {
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i87 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i87;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 58:
                                                i26 = i29;
                                                zzdtVar2 = zzdtVar4;
                                                i63 = i34;
                                                i10 = i31;
                                                obj5 = obj;
                                                i2 = i2;
                                                if (i11 == 0) {
                                                    iZzk = zzdu.zzk(bArr, i33, zzdtVar2);
                                                    i62 = i33;
                                                    if (zzdtVar2.zzb != 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    unsafe8.putObject(obj5, j, Boolean.valueOf(z5));
                                                    unsafe8.putInt(obj5, j3, i10);
                                                } else {
                                                    i62 = i33;
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i88 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i88;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 59:
                                                obj5 = obj;
                                                i2 = i2;
                                                i63 = i34;
                                                i10 = i31;
                                                zzdtVar2 = zzdtVar4;
                                                if (i11 == 2) {
                                                    iZzk = zzdu.zzh(bArr, i33, zzdtVar2);
                                                    i64 = zzdtVar2.zza;
                                                    if (i64 == 0) {
                                                        unsafe8.putObject(obj5, j, obj2);
                                                    } else {
                                                        if ((i12 & 536870912) == 0 && !zzhn.zzc(bArr, iZzk, iZzk + i64)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        unsafe8.putObject(obj5, j, new String(bArr, iZzk, i64, zzfa.zzb));
                                                        iZzk += i64;
                                                    }
                                                    unsafe8.putInt(obj5, j3, i10);
                                                    i26 = i29;
                                                    unsafe2 = unsafe2;
                                                    i62 = i33;
                                                } else {
                                                    i26 = i29;
                                                    unsafe2 = unsafe2;
                                                    i62 = i33;
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i89 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i89;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 60:
                                                obj5 = obj;
                                                if (i11 == 2) {
                                                    Object objZzu = this.zzu(obj5, i31, i34);
                                                    int iZzm2 = zzdu.zzm(objZzu, this.zzr(i34), bArr, i33, i2, zzdtVar);
                                                    this.zzC(obj5, i31, i34, objZzu);
                                                    zzdtVar2 = zzdtVar;
                                                    iZzk = iZzm2;
                                                    i63 = i34;
                                                    i10 = i31;
                                                    i62 = i33;
                                                    i2 = i2;
                                                } else {
                                                    i63 = i34;
                                                    i10 = i31;
                                                    i26 = i29;
                                                    i62 = i33;
                                                    i2 = i2;
                                                    zzdtVar2 = zzdtVar;
                                                    iZzk = i62;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i810 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i810;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 61:
                                                zzdtVar3 = zzdtVar4;
                                                obj5 = obj;
                                                i65 = i33;
                                                if (i11 == 2) {
                                                    iZzk = zzdu.zza(bArr, i65, zzdtVar3);
                                                    unsafe8.putObject(obj5, j, zzdtVar3.zzc);
                                                    unsafe8.putInt(obj5, j3, i31);
                                                    i63 = i34;
                                                    i10 = i31;
                                                    i26 = i29;
                                                    i62 = i65;
                                                    i2 = i2;
                                                    zzdtVar2 = zzdtVar3;
                                                    if (iZzk != i62) {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i3 = i3;
                                                        zzdtVar4 = zzdtVar2;
                                                        i2 = i2;
                                                        i69 = i63;
                                                        i70 = i26;
                                                        i71 = i8;
                                                        unsafe9 = unsafe2;
                                                        i72 = i9;
                                                        i67 = 0;
                                                        int i811 = iZzk;
                                                        i68 = i10;
                                                        iZzg = i811;
                                                    } else {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i7 = iZzk;
                                                        i67 = i63;
                                                        i70 = i26;
                                                    }
                                                }
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                iZzk = i62;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i812 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i812;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 63:
                                                zzdtVar3 = zzdtVar4;
                                                obj5 = obj;
                                                i65 = i33;
                                                if (i11 == 0) {
                                                    iZzk = zzdu.zzh(bArr, i65, zzdtVar3);
                                                    i66 = zzdtVar3.zza;
                                                    zzeyVarZzq2 = this.zzq(i34);
                                                    if (zzeyVarZzq2 != null || zzeyVarZzq2.zza()) {
                                                        unsafe8.putObject(obj5, j, Integer.valueOf(i66));
                                                        unsafe8.putInt(obj5, j3, i31);
                                                    } else {
                                                        zzc(obj).zzh(i29, Long.valueOf(i66));
                                                    }
                                                    i63 = i34;
                                                    i10 = i31;
                                                    i26 = i29;
                                                    i62 = i65;
                                                    i2 = i2;
                                                    zzdtVar2 = zzdtVar3;
                                                    if (iZzk != i62) {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i3 = i3;
                                                        zzdtVar4 = zzdtVar2;
                                                        i2 = i2;
                                                        i69 = i63;
                                                        i70 = i26;
                                                        i71 = i8;
                                                        unsafe9 = unsafe2;
                                                        i72 = i9;
                                                        i67 = 0;
                                                        int i813 = iZzk;
                                                        i68 = i10;
                                                        iZzg = i813;
                                                    } else {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i7 = iZzk;
                                                        i67 = i63;
                                                        i70 = i26;
                                                    }
                                                }
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                iZzk = i62;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i814 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i814;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 66:
                                                zzdtVar3 = zzdtVar4;
                                                obj5 = obj;
                                                i65 = i33;
                                                if (i11 == 0) {
                                                    iZzk = zzdu.zzh(bArr, i65, zzdtVar3);
                                                    unsafe8.putObject(obj5, j, Integer.valueOf(zzej.zzb(zzdtVar3.zza)));
                                                    unsafe8.putInt(obj5, j3, i31);
                                                    i63 = i34;
                                                    i10 = i31;
                                                    i26 = i29;
                                                    i62 = i65;
                                                    i2 = i2;
                                                    zzdtVar2 = zzdtVar3;
                                                    if (iZzk != i62) {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i3 = i3;
                                                        zzdtVar4 = zzdtVar2;
                                                        i2 = i2;
                                                        i69 = i63;
                                                        i70 = i26;
                                                        i71 = i8;
                                                        unsafe9 = unsafe2;
                                                        i72 = i9;
                                                        i67 = 0;
                                                        int i815 = iZzk;
                                                        i68 = i10;
                                                        iZzg = i815;
                                                    } else {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i7 = iZzk;
                                                        i67 = i63;
                                                        i70 = i26;
                                                    }
                                                }
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                iZzk = i62;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i816 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i816;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 67:
                                                zzdtVar3 = zzdtVar4;
                                                obj5 = obj;
                                                i65 = i33;
                                                if (i11 == 0) {
                                                    iZzk = zzdu.zzk(bArr, i65, zzdtVar3);
                                                    unsafe8.putObject(obj5, j, Long.valueOf(zzej.zzc(zzdtVar3.zzb)));
                                                    unsafe8.putInt(obj5, j3, i31);
                                                    i63 = i34;
                                                    i10 = i31;
                                                    i26 = i29;
                                                    i62 = i65;
                                                    i2 = i2;
                                                    zzdtVar2 = zzdtVar3;
                                                    if (iZzk != i62) {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i3 = i3;
                                                        zzdtVar4 = zzdtVar2;
                                                        i2 = i2;
                                                        i69 = i63;
                                                        i70 = i26;
                                                        i71 = i8;
                                                        unsafe9 = unsafe2;
                                                        i72 = i9;
                                                        i67 = 0;
                                                        int i817 = iZzk;
                                                        i68 = i10;
                                                        iZzg = i817;
                                                    } else {
                                                        i26 = i29;
                                                        i26 = i29;
                                                        i7 = iZzk;
                                                        i67 = i63;
                                                        i70 = i26;
                                                    }
                                                }
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                iZzk = i62;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i818 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i818;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                            case 68:
                                                if (i11 == 3) {
                                                    obj5 = obj;
                                                    Object objZzu2 = this.zzu(obj5, i31, i34);
                                                    int iZzl2 = zzdu.zzl(objZzu2, this.zzr(i34), bArr, i33, i2, (i29 & (-8)) | 4, zzdtVar);
                                                    this.zzC(obj5, i31, i34, objZzu2);
                                                    i63 = i34;
                                                    i10 = i31;
                                                    iZzk = iZzl2;
                                                    zzdtVar2 = zzdtVar4;
                                                    i62 = i33;
                                                    i2 = i2;
                                                }
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                    break;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i819 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i819;
                                                    break;
                                                }
                                            default:
                                                obj5 = obj;
                                                i2 = i2;
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i33;
                                                zzdtVar2 = zzdtVar4;
                                                iZzk = i62;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i8110 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i8110;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i11 == 2) {
                                            unsafe7 = zzb;
                                            Object objZzs = this.zzs(i34);
                                            object = unsafe7.getObject(obj, j);
                                            if (!((zzfr) object).zze()) {
                                                zzfr zzfrVarZzb = zzfr.zza().zzb();
                                                zzfs.zza(zzfrVarZzb, object);
                                                unsafe7.putObject(obj, j, zzfrVarZzb);
                                            }
                                            throw null;
                                        }
                                        i32 = i29;
                                        obj5 = obj;
                                    }
                                }
                            } else if (i11 == 2) {
                                zzezVarZzd = (zzez) unsafe9.getObject(obj5, j);
                                if (!zzezVarZzd.zzc()) {
                                    size = zzezVarZzd.size();
                                    if (size == 0) {
                                        i35 = 10;
                                    } else {
                                        i35 = size + size;
                                    }
                                    zzezVarZzd = zzezVarZzd.zzd(i35);
                                    unsafe9.putObject(obj5, j, zzezVarZzd);
                                }
                                zzez zzezVar3 = zzezVarZzd;
                                i68 = i30;
                                iZzg = zzdu.zze(this.zzr(i28), i29, bArr, iZzi, i2, zzezVar3, zzdtVar);
                                i3 = i3;
                                unsafe9 = unsafe9;
                                zzdtVar4 = zzdtVar4;
                                i69 = i28;
                                i2 = i2;
                                i70 = i29;
                                i71 = i8;
                                i72 = i9;
                                i67 = 0;
                            } else {
                                i31 = i30;
                                unsafe2 = unsafe9;
                                i32 = i29;
                                i8 = i8;
                                i33 = iZzi;
                                i34 = i28;
                            }
                            i3 = i3;
                            i67 = i34;
                            i10 = i31;
                            i70 = i32;
                            i7 = i33;
                        }
                    }
                    if (i70 == i3 || i3 == 0) {
                        int i90 = i10;
                        iZzg = zzdu.zzg(i70, bArr, i7, i2, zzc(obj), zzdtVar);
                        i2 = i2;
                        i69 = i67;
                        i68 = i90;
                        i70 = i70;
                        unsafe9 = unsafe2;
                        i71 = i8;
                        i72 = i9;
                        i67 = 0;
                        zzdtVar4 = zzdtVar;
                        i3 = i3;
                    } else {
                        iZzg = i7;
                        i4 = i2;
                        i71 = i8;
                        unsafe = unsafe2;
                        i72 = i9;
                    }
                }
                i6 = iZzm;
                i5 = -1;
                if (i6 == i5) {
                    i7 = iZzi;
                    i8 = i71;
                    i9 = i72;
                    i10 = i75;
                    unsafe2 = unsafe9;
                    i3 = i3;
                    i2 = i2;
                } else {
                    i11 = i70 & 7;
                    iArr = this.zzc;
                    i12 = iArr[i6 + 1];
                    i13 = i70;
                    iZzn = zzn(i12);
                    j = i12 & 1048575;
                    if (iZzn <= 17) {
                        int i712 = iArr[i6 + 2];
                        i14 = 1 << (i712 >>> 20);
                        i15 = 1048575;
                        i16 = i712 & 1048575;
                        if (i16 != i72) {
                            if (i72 != 1048575) {
                                unsafe9.putInt(obj5, i72, i71);
                                i15 = 1048575;
                            }
                            if (i16 == i15) {
                                i27 = 0;
                            } else {
                                i27 = unsafe9.getInt(obj5, i16);
                            }
                            i8 = i27;
                            i9 = i16;
                        } else {
                            i8 = i71;
                            i9 = i72;
                        }
                        switch (iZzn) {
                            case 0:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 1) {
                                    zzhj.zzl(obj5, j, Double.longBitsToDouble(zzdu.zzn(bArr, iZzi)));
                                    iZzg = iZzi + 8;
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 1:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 5) {
                                    zzhj.zzm(obj5, j, Float.intBitsToFloat(zzdu.zzb(bArr, iZzi)));
                                    iZzg = iZzi + 4;
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 2:
                            case 3:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 0) {
                                    int iZzk4 = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                    unsafe9.putLong(obj, j, zzdtVar4.zzb);
                                    i71 = i8 | i14;
                                    i2 = i2;
                                    i3 = i3;
                                    i70 = i18;
                                    i69 = i17;
                                    iZzg = iZzk4;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 4:
                            case 11:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 0) {
                                    iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                    unsafe9.putInt(obj5, j, zzdtVar4.zza);
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 5:
                            case 14:
                                i19 = iZzi;
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 1) {
                                    unsafe9.putLong(obj, j, zzdu.zzn(bArr, i19));
                                    iZzg = i19 + 8;
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    iZzi = i19;
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 6:
                            case 13:
                                i19 = iZzi;
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 5) {
                                    unsafe9.putInt(obj5, j, zzdu.zzb(bArr, i19));
                                    iZzg = i19 + 4;
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    iZzi = i19;
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 7:
                                i19 = iZzi;
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 0) {
                                    iZzg = zzdu.zzk(bArr, i19, zzdtVar4);
                                    if (zzdtVar4.zzb != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zzhj.zzk(obj5, j, z);
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    iZzi = i19;
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 8:
                                i19 = iZzi;
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 2) {
                                    if ((i12 & 536870912) != 0) {
                                        iZzg = zzdu.zzh(bArr, i19, zzdtVar4);
                                        i21 = zzdtVar4.zza;
                                        if (i21 >= 0) {
                                            throw zzfb.zzc();
                                        }
                                        if (i21 == 0) {
                                            zzdtVar4.zzc = "";
                                        } else {
                                            int i713 = zzhn.zza;
                                            length = bArr.length;
                                            if ((((length - iZzg) - i21) | iZzg | i21) >= 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzg), Integer.valueOf(i21)));
                                            }
                                            i22 = iZzg + i21;
                                            cArr = new char[i21];
                                            i23 = 0;
                                            while (iZzg < i22) {
                                                b3 = bArr[iZzg];
                                                if (zzhk.zzd(b3)) {
                                                    iZzg++;
                                                    cArr[i23] = (char) b3;
                                                    i23++;
                                                } else {
                                                    while (iZzg < i22) {
                                                        i24 = iZzg + 1;
                                                        b = bArr[iZzg];
                                                        if (zzhk.zzd(b)) {
                                                            cArr[i23] = (char) b;
                                                            i23++;
                                                            iZzg = i24;
                                                            while (iZzg < i22) {
                                                                b2 = bArr[iZzg];
                                                                if (zzhk.zzd(b2)) {
                                                                }
                                                                iZzg++;
                                                                cArr[i23] = (char) b2;
                                                                i23++;
                                                                break;
                                                            }
                                                        } else if (b < -32) {
                                                            if (i24 < i22) {
                                                                throw zzfb.zzb();
                                                            }
                                                            iZzg += 2;
                                                            zzhk.zzc(b, bArr[i24], cArr, i23);
                                                            i23++;
                                                        } else if (b < -16) {
                                                            if (i24 < i22 - 1) {
                                                                throw zzfb.zzb();
                                                            }
                                                            int i714 = iZzg + 2;
                                                            iZzg += 3;
                                                            zzhk.zzb(b, bArr[i24], bArr[i714], cArr, i23);
                                                            i23++;
                                                        } else {
                                                            if (i24 < i22 - 2) {
                                                                throw zzfb.zzb();
                                                            }
                                                            byte b8 = bArr[i24];
                                                            int i715 = iZzg + 3;
                                                            byte b9 = bArr[iZzg + 2];
                                                            iZzg += 4;
                                                            zzhk.zza(b, b8, b9, bArr[i715], cArr, i23);
                                                            i23 += 2;
                                                        }
                                                    }
                                                    zzdtVar4.zzc = new String(cArr, 0, i23);
                                                    iZzg = i22;
                                                }
                                            }
                                            while (iZzg < i22) {
                                                i24 = iZzg + 1;
                                                b = bArr[iZzg];
                                                if (zzhk.zzd(b)) {
                                                    cArr[i23] = (char) b;
                                                    i23++;
                                                    iZzg = i24;
                                                    while (iZzg < i22) {
                                                        b2 = bArr[iZzg];
                                                        if (zzhk.zzd(b2)) {
                                                        }
                                                        iZzg++;
                                                        cArr[i23] = (char) b2;
                                                        i23++;
                                                        break;
                                                    }
                                                } else if (b < -32) {
                                                    if (i24 < i22) {
                                                        throw zzfb.zzb();
                                                    }
                                                    iZzg += 2;
                                                    zzhk.zzc(b, bArr[i24], cArr, i23);
                                                    i23++;
                                                } else if (b < -16) {
                                                    if (i24 < i22 - 1) {
                                                        throw zzfb.zzb();
                                                    }
                                                    int i716 = iZzg + 2;
                                                    iZzg += 3;
                                                    zzhk.zzb(b, bArr[i24], bArr[i716], cArr, i23);
                                                    i23++;
                                                } else {
                                                    if (i24 < i22 - 2) {
                                                        throw zzfb.zzb();
                                                    }
                                                    byte b10 = bArr[i24];
                                                    int i717 = iZzg + 3;
                                                    byte b11 = bArr[iZzg + 2];
                                                    iZzg += 4;
                                                    zzhk.zza(b, b10, b11, bArr[i717], cArr, i23);
                                                    i23 += 2;
                                                }
                                            }
                                            zzdtVar4.zzc = new String(cArr, 0, i23);
                                            iZzg = i22;
                                        }
                                    } else {
                                        iZzg = zzdu.zzh(bArr, i19, zzdtVar4);
                                        i20 = zzdtVar4.zza;
                                        if (i20 >= 0) {
                                            throw zzfb.zzc();
                                        }
                                        if (i20 == 0) {
                                            zzdtVar4.zzc = "";
                                        } else {
                                            zzdtVar4.zzc = new String(bArr, iZzg, i20, zzfa.zzb);
                                            iZzg += i20;
                                        }
                                    }
                                    unsafe9.putObject(obj5, j, zzdtVar4.zzc);
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    iZzi = i19;
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 9:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 2) {
                                    Object objZzt3 = this.zzt(obj5, i17);
                                    iZzg = zzdu.zzm(objZzt3, this.zzr(i17), bArr, iZzi, i2, zzdtVar);
                                    this.zzB(obj5, i17, objZzt3);
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 10:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 2) {
                                    iZzg = zzdu.zza(bArr, iZzi, zzdtVar4);
                                    unsafe9.putObject(obj5, j, zzdtVar4.zzc);
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 12:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 0) {
                                    iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                    i25 = zzdtVar4.zza;
                                    zzey zzeyVarZzq4 = this.zzq(i17);
                                    if ((i12 & Integer.MIN_VALUE) != 0) {
                                    }
                                    unsafe9.putInt(obj5, j, i25);
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 15:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 0) {
                                    iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                    unsafe9.putInt(obj5, j, zzej.zzb(zzdtVar4.zza));
                                    i71 = i8 | i14;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            case 16:
                                if (i11 == 0) {
                                    int iZzk5 = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                    i17 = i6;
                                    i18 = i13;
                                    unsafe9.putLong(obj, j, zzej.zzc(zzdtVar4.zzb));
                                    i71 = i8 | i14;
                                    iZzg = iZzk5;
                                    i70 = i18;
                                    i69 = i17;
                                    i68 = i75;
                                    i72 = i9;
                                    i67 = 0;
                                } else {
                                    i2 = i2;
                                    i26 = i13;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                            default:
                                i17 = i6;
                                i18 = i13;
                                if (i11 == 3) {
                                    Object objZzt4 = this.zzt(obj5, i17);
                                    i69 = i17;
                                    int iZzl3 = zzdu.zzl(objZzt4, this.zzr(i17), bArr, iZzi, i2, (i75 << 3) | 4, zzdtVar);
                                    this.zzB(obj5, i69, objZzt4);
                                    i3 = i3;
                                    zzdtVar4 = zzdtVar4;
                                    unsafe9 = unsafe9;
                                    i2 = i2;
                                    iZzg = iZzl3;
                                    i72 = i9;
                                    i67 = 0;
                                    i71 = i8 | i14;
                                    i68 = i75;
                                    i70 = i18;
                                } else {
                                    i26 = i18;
                                    i6 = i17;
                                    i67 = i6;
                                    unsafe2 = unsafe9;
                                    i7 = iZzi;
                                    i10 = i75;
                                    i70 = i26;
                                }
                                break;
                        }
                    } else {
                        i28 = i6;
                        i9 = i72;
                        i29 = i13;
                        i30 = i75;
                        obj2 = "";
                        i2 = i2;
                        i8 = i71;
                        if (iZzn == 27) {
                            if (iZzn <= 49) {
                                j2 = i12;
                                i67 = i28;
                                unsafe3 = zzb;
                                unsafe4 = unsafe9;
                                zzezVar = (zzez) unsafe3.getObject(obj5, j);
                                if (zzezVar.zzc()) {
                                    size3 = zzezVar.size();
                                    if (size3 == 0) {
                                        i61 = 10;
                                    } else {
                                        i61 = size3 + size3;
                                    }
                                    zzez zzezVarZzd3 = zzezVar.zzd(i61);
                                    unsafe3.putObject(obj5, j, zzezVarZzd3);
                                    zzezVar2 = zzezVarZzd3;
                                } else {
                                    obj2 = obj2;
                                    zzezVar2 = zzezVar;
                                }
                                switch (iZzn) {
                                    case 18:
                                    case 35:
                                        iZzi = iZzi;
                                        i2 = i2;
                                        i30 = i30;
                                        i67 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe5 = unsafe4;
                                        if (i11 == 2) {
                                            zzekVar2 = (zzek) zzezVar2;
                                            iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i37 = zzdtVar4.zza + iZzg;
                                            while (iZzg < i37) {
                                                zzekVar2.zze(Double.longBitsToDouble(zzdu.zzn(bArr, iZzg)));
                                                iZzg += 8;
                                            }
                                            if (iZzg != i37) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i11 == 1) {
                                            zzekVar = (zzek) zzezVar2;
                                            zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr, iZzi)));
                                            iZzg = iZzi + 8;
                                            while (iZzg < i2) {
                                                iZzh = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                if (i36 == zzdtVar4.zza) {
                                                    zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr, iZzh)));
                                                    iZzg = iZzh + 8;
                                                }
                                            }
                                        } else {
                                            iZzg = iZzi;
                                        }
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        iZzi = iZzi;
                                        i2 = i2;
                                        i30 = i30;
                                        i67 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe5 = unsafe4;
                                        if (i11 == 2) {
                                            zzerVar2 = (zzer) zzezVar2;
                                            iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i38 = zzdtVar4.zza + iZzg;
                                            while (iZzg < i38) {
                                                zzerVar2.zze(Float.intBitsToFloat(zzdu.zzb(bArr, iZzg)));
                                                iZzg += 4;
                                            }
                                            if (iZzg != i38) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i11 == 5) {
                                            zzerVar = (zzer) zzezVar2;
                                            zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr, iZzi)));
                                            iZzg = iZzi + 4;
                                            while (iZzg < i2) {
                                                iZzh2 = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                if (i36 == zzdtVar4.zza) {
                                                    zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr, iZzh2)));
                                                    iZzg = iZzh2 + 4;
                                                }
                                            }
                                        } else {
                                            iZzg = iZzi;
                                        }
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        iZzi = iZzi;
                                        i2 = i2;
                                        i30 = i30;
                                        i67 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe5 = unsafe4;
                                        if (i11 == 2) {
                                            zzfmVar2 = (zzfm) zzezVar2;
                                            iZzg = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i39 = zzdtVar4.zza + iZzg;
                                            while (iZzg < i39) {
                                                iZzg = zzdu.zzk(bArr, iZzg, zzdtVar4);
                                                zzfmVar2.zze(zzdtVar4.zzb);
                                            }
                                            if (iZzg != i39) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i11 == 0) {
                                            zzfmVar = (zzfm) zzezVar2;
                                            iZzg = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                            zzfmVar.zze(zzdtVar4.zzb);
                                            while (iZzg < i2) {
                                                iZzh3 = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                if (i36 == zzdtVar4.zza) {
                                                    iZzg = zzdu.zzk(bArr, iZzh3, zzdtVar4);
                                                    zzfmVar.zze(zzdtVar4.zzb);
                                                }
                                            }
                                        } else {
                                            iZzg = iZzi;
                                        }
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i40 = i30;
                                        i41 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe6 = unsafe4;
                                        if (i11 == 2) {
                                            iZzf = zzdu.zzf(bArr, iZzi, zzezVar2, zzdtVar4);
                                            iZzg = iZzf;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                        } else if (i11 == 0) {
                                            iZzi = iZzi;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            iZzg = zzdu.zzj(i36, bArr, iZzi, i2, zzezVar2, zzdtVar);
                                        } else {
                                            iZzi = iZzi;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            iZzg = iZzi;
                                        }
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i40 = i30;
                                        i41 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe6 = unsafe4;
                                        if (i11 == 2) {
                                            if (i11 == 1) {
                                                zzfmVar3 = (zzfm) zzezVar2;
                                                zzfmVar3.zze(zzdu.zzn(bArr, iZzi));
                                                iZzf = iZzi + 8;
                                                while (iZzf < i2) {
                                                    iZzh4 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        zzfmVar3.zze(zzdu.zzn(bArr, iZzh4));
                                                        iZzf = iZzh4 + 8;
                                                    }
                                                }
                                            }
                                            iZzi = iZzi;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        } else {
                                            zzfmVar4 = (zzfm) zzezVar2;
                                            iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i42 = zzdtVar4.zza + iZzf;
                                            while (iZzf < i42) {
                                                zzfmVar4.zze(zzdu.zzn(bArr, iZzf));
                                                iZzf += 8;
                                            }
                                            if (iZzf != i42) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        iZzg = iZzf;
                                        unsafe5 = unsafe6;
                                        i30 = i40;
                                        i67 = i41;
                                        i2 = i2;
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i40 = i30;
                                        i41 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe6 = unsafe4;
                                        if (i11 == 2) {
                                            if (i11 == 5) {
                                                zzewVar = (zzew) zzezVar2;
                                                zzewVar.zze(zzdu.zzb(bArr, iZzi));
                                                iZzf = iZzi + 4;
                                                while (iZzf < i2) {
                                                    iZzh5 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        zzewVar.zze(zzdu.zzb(bArr, iZzh5));
                                                        iZzf = iZzh5 + 4;
                                                    }
                                                }
                                            }
                                            iZzi = iZzi;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        } else {
                                            zzewVar2 = (zzew) zzezVar2;
                                            iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i43 = zzdtVar4.zza + iZzf;
                                            while (iZzf < i43) {
                                                zzewVar2.zze(zzdu.zzb(bArr, iZzf));
                                                iZzf += 4;
                                            }
                                            if (iZzf != i43) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        iZzg = iZzf;
                                        unsafe5 = unsafe6;
                                        i30 = i40;
                                        i67 = i41;
                                        i2 = i2;
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i40 = i30;
                                        i41 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe6 = unsafe4;
                                        if (i11 == 2) {
                                            if (i11 == 0) {
                                                zzdvVar = (zzdv) zzezVar2;
                                                iZzf = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                                if (zzdtVar4.zzb != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                zzdvVar.zze(z2);
                                                while (iZzf < i2) {
                                                    iZzh6 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        iZzf = zzdu.zzk(bArr, iZzh6, zzdtVar4);
                                                        if (zzdtVar4.zzb != 0) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        zzdvVar.zze(z3);
                                                    }
                                                }
                                            }
                                            iZzi = iZzi;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        } else {
                                            zzdvVar2 = (zzdv) zzezVar2;
                                            iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i44 = zzdtVar4.zza + iZzf;
                                            while (iZzf < i44) {
                                                iZzf = zzdu.zzk(bArr, iZzf, zzdtVar4);
                                                if (zzdtVar4.zzb != 0) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                zzdvVar2.zze(z4);
                                            }
                                            if (iZzf != i44) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        iZzg = iZzf;
                                        unsafe5 = unsafe6;
                                        i30 = i40;
                                        i67 = i41;
                                        i2 = i2;
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 26:
                                        i40 = i30;
                                        i41 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe6 = unsafe4;
                                        if (i11 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i49 = zzdtVar4.zza;
                                                if (i49 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i49 == 0) {
                                                    obj4 = obj2;
                                                    zzezVar2.add(obj4);
                                                } else {
                                                    obj4 = obj2;
                                                    zzezVar2.add(new String(bArr, iZzf, i49, zzfa.zzb));
                                                    iZzf += i49;
                                                }
                                                while (iZzf < i2) {
                                                    iZzh8 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        iZzf = zzdu.zzh(bArr, iZzh8, zzdtVar4);
                                                        i50 = zzdtVar4.zza;
                                                        if (i50 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i50 == 0) {
                                                            zzezVar2.add(obj4);
                                                        } else {
                                                            zzezVar2.add(new String(bArr, iZzf, i50, zzfa.zzb));
                                                            iZzf += i50;
                                                        }
                                                    }
                                                }
                                            } else {
                                                obj3 = obj2;
                                                iZzf = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                                i45 = zzdtVar4.zza;
                                                if (i45 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i45 == 0) {
                                                    zzezVar2.add(obj3);
                                                } else {
                                                    i46 = iZzf + i45;
                                                    if (zzhn.zzc(bArr, iZzf, i46)) {
                                                        throw zzfb.zzb();
                                                    }
                                                    zzezVar2.add(new String(bArr, iZzf, i45, zzfa.zzb));
                                                    iZzf = i46;
                                                }
                                                while (iZzf < i2) {
                                                    iZzh7 = zzdu.zzh(bArr, iZzf, zzdtVar4);
                                                    if (i36 == zzdtVar4.zza) {
                                                        iZzf = zzdu.zzh(bArr, iZzh7, zzdtVar4);
                                                        i47 = zzdtVar4.zza;
                                                        if (i47 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i47 == 0) {
                                                            zzezVar2.add(obj3);
                                                        } else {
                                                            i48 = iZzf + i47;
                                                            if (zzhn.zzc(bArr, iZzf, i48)) {
                                                                throw zzfb.zzb();
                                                            }
                                                            zzezVar2.add(new String(bArr, iZzf, i47, zzfa.zzb));
                                                            iZzf = i48;
                                                        }
                                                    }
                                                }
                                            }
                                            iZzg = iZzf;
                                            unsafe5 = unsafe6;
                                            i30 = i40;
                                            i67 = i41;
                                            i2 = i2;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        }
                                        iZzi = iZzi;
                                        unsafe5 = unsafe6;
                                        i30 = i40;
                                        i67 = i41;
                                        i2 = i2;
                                        iZzg = iZzi;
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 27:
                                        iZzi = iZzi;
                                        i8 = i8;
                                        if (i11 == 2) {
                                            this = this;
                                            i36 = i29;
                                            zzdtVar4 = zzdtVar4;
                                            i30 = i30;
                                            i67 = i67;
                                            i2 = i2;
                                            iZzg = zzdu.zze(this.zzr(i67), i29, bArr, iZzi, i2, zzezVar2, zzdtVar);
                                            unsafe5 = unsafe4;
                                        } else {
                                            this = this;
                                            i36 = i29;
                                            i2 = i2;
                                            unsafe5 = unsafe4;
                                            iZzg = iZzi;
                                        }
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 28:
                                        iZzi = iZzi;
                                        i2 = i2;
                                        i8 = i8;
                                        if (i11 == 2) {
                                            iZzh9 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i51 = zzdtVar4.zza;
                                            if (i51 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i51 <= bArr.length - iZzh9) {
                                                throw zzfb.zzf();
                                            }
                                            if (i51 == 0) {
                                                zzezVar2.add(zzef.zzb);
                                            } else {
                                                zzezVar2.add(zzef.zzk(bArr, iZzh9, i51));
                                                iZzh9 += i51;
                                            }
                                            while (iZzh9 < i2) {
                                                iZzh10 = zzdu.zzh(bArr, iZzh9, zzdtVar4);
                                                if (i29 == zzdtVar4.zza) {
                                                    iZzg = iZzh9;
                                                    i36 = i29;
                                                    i67 = i67;
                                                    i2 = i2;
                                                    unsafe5 = unsafe4;
                                                    if (iZzg != iZzi) {
                                                        i3 = i3;
                                                        i70 = i36;
                                                        unsafe9 = unsafe5;
                                                        i68 = i30;
                                                        i69 = i67;
                                                        i71 = i8;
                                                        i72 = i9;
                                                        i67 = 0;
                                                        obj5 = obj;
                                                    } else {
                                                        i7 = iZzg;
                                                        i70 = i36;
                                                        unsafe2 = unsafe5;
                                                        i10 = i30;
                                                        i2 = i2;
                                                        obj5 = obj;
                                                        i3 = i3;
                                                    }
                                                    break;
                                                } else {
                                                    iZzh9 = zzdu.zzh(bArr, iZzh10, zzdtVar4);
                                                    i52 = zzdtVar4.zza;
                                                    if (i52 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i52 <= bArr.length - iZzh9) {
                                                        throw zzfb.zzf();
                                                    }
                                                    if (i52 == 0) {
                                                        zzezVar2.add(zzef.zzb);
                                                    } else {
                                                        zzezVar2.add(zzef.zzk(bArr, iZzh9, i52));
                                                        iZzh9 += i52;
                                                    }
                                                }
                                            }
                                            iZzg = iZzh9;
                                            i36 = i29;
                                            i67 = i67;
                                            i2 = i2;
                                            unsafe5 = unsafe4;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        } else {
                                            this = this;
                                            i36 = i29;
                                            i2 = i2;
                                            unsafe5 = unsafe4;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        if (i11 == 2) {
                                            iZzj = zzdu.zzf(bArr, iZzi, zzezVar2, zzdtVar4);
                                            iZzi = iZzi;
                                        } else if (i11 == 0) {
                                            this = this;
                                            i36 = i29;
                                            unsafe5 = unsafe4;
                                            i2 = i2;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        } else {
                                            iZzi = iZzi;
                                            iZzj = zzdu.zzj(i29, bArr, iZzi, i2, zzezVar2, zzdtVar);
                                        }
                                        zzeyVarZzq = this.zzq(i67);
                                        zzgzVar = this.zzl;
                                        int i820 = zzgk.zza;
                                        if (zzeyVarZzq != null) {
                                            i53 = iZzj;
                                            i54 = i67;
                                        } else if (zzezVar2 instanceof RandomAccess) {
                                            size2 = zzezVar2.size();
                                            i53 = iZzj;
                                            objZzc2 = null;
                                            i55 = 0;
                                            i56 = 0;
                                            while (i55 < size2) {
                                                num = (Integer) zzezVar2.get(i55);
                                                int i821 = i67;
                                                iIntValue2 = num.intValue();
                                                if (zzeyVarZzq.zza()) {
                                                    if (i55 != i56) {
                                                        zzezVar2.set(i56, num);
                                                    }
                                                    i56++;
                                                } else {
                                                    objZzc2 = zzgk.zzc(obj5, i30, iIntValue2, objZzc2, zzgzVar);
                                                }
                                                i55++;
                                                i67 = i821;
                                            }
                                            i54 = i67;
                                            if (i56 != size2) {
                                                zzezVar2.subList(i56, size2).clear();
                                            }
                                        } else {
                                            i53 = iZzj;
                                            i54 = i67;
                                            it = zzezVar2.iterator();
                                            objZzc = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzeyVarZzq.zza()) {
                                                    objZzc = zzgk.zzc(obj5, i30, iIntValue, objZzc, zzgzVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        iZzg = i53;
                                        i36 = i29;
                                        i67 = i54;
                                        i2 = i2;
                                        unsafe5 = unsafe4;
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i57 = i29;
                                        if (i11 == 2) {
                                            zzewVar4 = (zzew) zzezVar2;
                                            iZzh11 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i58 = zzdtVar4.zza + iZzh11;
                                            while (iZzh11 < i58) {
                                                iZzh11 = zzdu.zzh(bArr, iZzh11, zzdtVar4);
                                                zzewVar4.zze(zzej.zzb(zzdtVar4.zza));
                                            }
                                            if (iZzh11 != i58) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i11 == 0) {
                                            i36 = i57;
                                            unsafe5 = unsafe4;
                                            i2 = i2;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                            break;
                                        } else {
                                            zzewVar3 = (zzew) zzezVar2;
                                            iZzh11 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            zzewVar3.zze(zzej.zzb(zzdtVar4.zza));
                                            while (iZzh11 < i2) {
                                                iZzh12 = zzdu.zzh(bArr, iZzh11, zzdtVar4);
                                                if (i57 == zzdtVar4.zza) {
                                                    iZzh11 = zzdu.zzh(bArr, iZzh12, zzdtVar4);
                                                    zzewVar3.zze(zzej.zzb(zzdtVar4.zza));
                                                }
                                            }
                                        }
                                        iZzg = iZzh11;
                                        i30 = i30;
                                        i36 = i57;
                                        i67 = i67;
                                        i8 = i8;
                                        unsafe5 = unsafe4;
                                        i2 = i2;
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i11 == 2) {
                                            zzfmVar6 = (zzfm) zzezVar2;
                                            iZzh14 = zzdu.zzh(bArr, iZzi, zzdtVar4);
                                            i59 = zzdtVar4.zza + iZzh14;
                                            while (iZzh14 < i59) {
                                                iZzh14 = zzdu.zzk(bArr, iZzh14, zzdtVar4);
                                                zzfmVar6.zze(zzej.zzc(zzdtVar4.zzb));
                                            }
                                            if (iZzh14 == i59) {
                                                throw zzfb.zzf();
                                            }
                                            iZzi = iZzi;
                                            iZzg = iZzh14;
                                            i2 = i2;
                                            i30 = i30;
                                            i67 = i67;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        } else if (i11 == 0) {
                                            zzfmVar5 = (zzfm) zzezVar2;
                                            iZzh11 = zzdu.zzk(bArr, iZzi, zzdtVar4);
                                            zzfmVar5.zze(zzej.zzc(zzdtVar4.zzb));
                                            while (true) {
                                                if (iZzh11 < i2) {
                                                    iZzh13 = zzdu.zzh(bArr, iZzh11, zzdtVar4);
                                                    i57 = i29;
                                                    if (i57 == zzdtVar4.zza) {
                                                        iZzh11 = zzdu.zzk(bArr, iZzh13, zzdtVar4);
                                                        zzfmVar5.zze(zzej.zzc(zzdtVar4.zzb));
                                                        i29 = i57;
                                                    }
                                                } else {
                                                    i57 = i29;
                                                }
                                            }
                                            iZzg = iZzh11;
                                            i30 = i30;
                                            i36 = i57;
                                            i67 = i67;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            i2 = i2;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        } else {
                                            iZzi = iZzi;
                                            i2 = i2;
                                            i36 = i29;
                                            i8 = i8;
                                            unsafe5 = unsafe4;
                                            iZzg = iZzi;
                                            if (iZzg != iZzi) {
                                                i3 = i3;
                                                i70 = i36;
                                                unsafe9 = unsafe5;
                                                i68 = i30;
                                                i69 = i67;
                                                i71 = i8;
                                                i72 = i9;
                                                i67 = 0;
                                                obj5 = obj;
                                            } else {
                                                i7 = iZzg;
                                                i70 = i36;
                                                unsafe2 = unsafe5;
                                                i10 = i30;
                                                i2 = i2;
                                                obj5 = obj;
                                                i3 = i3;
                                            }
                                        }
                                        break;
                                    default:
                                        iZzi = iZzi;
                                        i2 = i2;
                                        i30 = i30;
                                        i67 = i67;
                                        i36 = i29;
                                        i8 = i8;
                                        unsafe5 = unsafe4;
                                        if (i11 == 3) {
                                            zzgiVarZzr = this.zzr(i67);
                                            i60 = (i36 & (-8)) | 4;
                                            iZzg = zzdu.zzc(zzgiVarZzr, bArr, iZzi, i2, i60, zzdtVar);
                                            zzezVar2.add(zzdtVar4.zzc);
                                            while (iZzg < i2) {
                                                iZzh15 = zzdu.zzh(bArr, iZzg, zzdtVar4);
                                                if (i36 == zzdtVar4.zza) {
                                                    iZzg = zzdu.zzc(zzgiVarZzr, bArr, iZzh15, i2, i60, zzdtVar);
                                                    zzezVar2.add(zzdtVar4.zzc);
                                                }
                                            }
                                        } else {
                                            iZzg = iZzi;
                                        }
                                        if (iZzg != iZzi) {
                                            i3 = i3;
                                            i70 = i36;
                                            unsafe9 = unsafe5;
                                            i68 = i30;
                                            i69 = i67;
                                            i71 = i8;
                                            i72 = i9;
                                            i67 = 0;
                                            obj5 = obj;
                                        } else {
                                            i7 = iZzg;
                                            i70 = i36;
                                            unsafe2 = unsafe5;
                                            i10 = i30;
                                            i2 = i2;
                                            obj5 = obj;
                                            i3 = i3;
                                        }
                                        break;
                                }
                            } else {
                                unsafe2 = unsafe9;
                                i8 = i8;
                                i33 = iZzi;
                                i34 = i28;
                                i31 = i30;
                                if (iZzn == 50) {
                                    unsafe8 = zzb;
                                    j3 = iArr[i34 + 2] & 1048575;
                                    switch (iZzn) {
                                        case 51:
                                            i26 = i29;
                                            i62 = i33;
                                            zzdtVar2 = zzdtVar4;
                                            i63 = i34;
                                            i10 = i31;
                                            obj5 = obj;
                                            i2 = i2;
                                            if (i11 == 1) {
                                                unsafe8.putObject(obj5, j, Double.valueOf(Double.longBitsToDouble(zzdu.zzn(bArr, i62))));
                                                iZzk = i62 + 8;
                                                unsafe8.putInt(obj5, j3, i10);
                                            } else {
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8111 = iZzk;
                                                i68 = i10;
                                                iZzg = i8111;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 52:
                                            i26 = i29;
                                            i62 = i33;
                                            zzdtVar2 = zzdtVar4;
                                            i63 = i34;
                                            i10 = i31;
                                            obj5 = obj;
                                            i2 = i2;
                                            if (i11 == 5) {
                                                unsafe8.putObject(obj5, j, Float.valueOf(Float.intBitsToFloat(zzdu.zzb(bArr, i62))));
                                                iZzk = i62 + 4;
                                                unsafe8.putInt(obj5, j3, i10);
                                            } else {
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8112 = iZzk;
                                                i68 = i10;
                                                iZzg = i8112;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i26 = i29;
                                            i62 = i33;
                                            zzdtVar2 = zzdtVar4;
                                            i63 = i34;
                                            i10 = i31;
                                            obj5 = obj;
                                            i2 = i2;
                                            if (i11 == 0) {
                                                iZzk = zzdu.zzk(bArr, i62, zzdtVar2);
                                                unsafe8.putObject(obj5, j, Long.valueOf(zzdtVar2.zzb));
                                                unsafe8.putInt(obj5, j3, i10);
                                            } else {
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8113 = iZzk;
                                                i68 = i10;
                                                iZzg = i8113;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i26 = i29;
                                            i62 = i33;
                                            zzdtVar2 = zzdtVar4;
                                            i63 = i34;
                                            i10 = i31;
                                            obj5 = obj;
                                            i2 = i2;
                                            if (i11 == 0) {
                                                iZzk = zzdu.zzh(bArr, i62, zzdtVar2);
                                                unsafe8.putObject(obj5, j, Integer.valueOf(zzdtVar2.zza));
                                                unsafe8.putInt(obj5, j3, i10);
                                            } else {
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8114 = iZzk;
                                                i68 = i10;
                                                iZzg = i8114;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i26 = i29;
                                            i62 = i33;
                                            zzdtVar2 = zzdtVar4;
                                            i63 = i34;
                                            i10 = i31;
                                            obj5 = obj;
                                            i2 = i2;
                                            if (i11 == 1) {
                                                unsafe8.putObject(obj5, j, Long.valueOf(zzdu.zzn(bArr, i62)));
                                                iZzk = i62 + 8;
                                                unsafe8.putInt(obj5, j3, i10);
                                            } else {
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8115 = iZzk;
                                                i68 = i10;
                                                iZzg = i8115;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i26 = i29;
                                            i62 = i33;
                                            zzdtVar2 = zzdtVar4;
                                            i63 = i34;
                                            i10 = i31;
                                            obj5 = obj;
                                            i2 = i2;
                                            if (i11 == 5) {
                                                unsafe8.putObject(obj5, j, Integer.valueOf(zzdu.zzb(bArr, i62)));
                                                iZzk = i62 + 4;
                                                unsafe8.putInt(obj5, j3, i10);
                                            } else {
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8116 = iZzk;
                                                i68 = i10;
                                                iZzg = i8116;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 58:
                                            i26 = i29;
                                            zzdtVar2 = zzdtVar4;
                                            i63 = i34;
                                            i10 = i31;
                                            obj5 = obj;
                                            i2 = i2;
                                            if (i11 == 0) {
                                                iZzk = zzdu.zzk(bArr, i33, zzdtVar2);
                                                i62 = i33;
                                                if (zzdtVar2.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                unsafe8.putObject(obj5, j, Boolean.valueOf(z5));
                                                unsafe8.putInt(obj5, j3, i10);
                                            } else {
                                                i62 = i33;
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8117 = iZzk;
                                                i68 = i10;
                                                iZzg = i8117;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 59:
                                            obj5 = obj;
                                            i2 = i2;
                                            i63 = i34;
                                            i10 = i31;
                                            zzdtVar2 = zzdtVar4;
                                            if (i11 == 2) {
                                                iZzk = zzdu.zzh(bArr, i33, zzdtVar2);
                                                i64 = zzdtVar2.zza;
                                                if (i64 == 0) {
                                                    unsafe8.putObject(obj5, j, obj2);
                                                } else {
                                                    if ((i12 & 536870912) == 0) {
                                                    }
                                                    unsafe8.putObject(obj5, j, new String(bArr, iZzk, i64, zzfa.zzb));
                                                    iZzk += i64;
                                                }
                                                unsafe8.putInt(obj5, j3, i10);
                                                i26 = i29;
                                                unsafe2 = unsafe2;
                                                i62 = i33;
                                            } else {
                                                i26 = i29;
                                                unsafe2 = unsafe2;
                                                i62 = i33;
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8118 = iZzk;
                                                i68 = i10;
                                                iZzg = i8118;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 60:
                                            obj5 = obj;
                                            if (i11 == 2) {
                                                Object objZzu3 = this.zzu(obj5, i31, i34);
                                                int iZzm3 = zzdu.zzm(objZzu3, this.zzr(i34), bArr, i33, i2, zzdtVar);
                                                this.zzC(obj5, i31, i34, objZzu3);
                                                zzdtVar2 = zzdtVar;
                                                iZzk = iZzm3;
                                                i63 = i34;
                                                i10 = i31;
                                                i62 = i33;
                                                i2 = i2;
                                            } else {
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i33;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar;
                                                iZzk = i62;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i8119 = iZzk;
                                                i68 = i10;
                                                iZzg = i8119;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 61:
                                            zzdtVar3 = zzdtVar4;
                                            obj5 = obj;
                                            i65 = i33;
                                            if (i11 == 2) {
                                                iZzk = zzdu.zza(bArr, i65, zzdtVar3);
                                                unsafe8.putObject(obj5, j, zzdtVar3.zzc);
                                                unsafe8.putInt(obj5, j3, i31);
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i81110 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i81110;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                            }
                                            i63 = i34;
                                            i10 = i31;
                                            i26 = i29;
                                            i62 = i65;
                                            i2 = i2;
                                            zzdtVar2 = zzdtVar3;
                                            iZzk = i62;
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i81111 = iZzk;
                                                i68 = i10;
                                                iZzg = i81111;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 63:
                                            zzdtVar3 = zzdtVar4;
                                            obj5 = obj;
                                            i65 = i33;
                                            if (i11 == 0) {
                                                iZzk = zzdu.zzh(bArr, i65, zzdtVar3);
                                                i66 = zzdtVar3.zza;
                                                zzeyVarZzq2 = this.zzq(i34);
                                                if (zzeyVarZzq2 != null) {
                                                    unsafe8.putObject(obj5, j, Integer.valueOf(i66));
                                                    unsafe8.putInt(obj5, j3, i31);
                                                } else {
                                                    unsafe8.putObject(obj5, j, Integer.valueOf(i66));
                                                    unsafe8.putInt(obj5, j3, i31);
                                                }
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i81112 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i81112;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                            }
                                            i63 = i34;
                                            i10 = i31;
                                            i26 = i29;
                                            i62 = i65;
                                            i2 = i2;
                                            zzdtVar2 = zzdtVar3;
                                            iZzk = i62;
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i81113 = iZzk;
                                                i68 = i10;
                                                iZzg = i81113;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 66:
                                            zzdtVar3 = zzdtVar4;
                                            obj5 = obj;
                                            i65 = i33;
                                            if (i11 == 0) {
                                                iZzk = zzdu.zzh(bArr, i65, zzdtVar3);
                                                unsafe8.putObject(obj5, j, Integer.valueOf(zzej.zzb(zzdtVar3.zza)));
                                                unsafe8.putInt(obj5, j3, i31);
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i81114 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i81114;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                            }
                                            i63 = i34;
                                            i10 = i31;
                                            i26 = i29;
                                            i62 = i65;
                                            i2 = i2;
                                            zzdtVar2 = zzdtVar3;
                                            iZzk = i62;
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i81115 = iZzk;
                                                i68 = i10;
                                                iZzg = i81115;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 67:
                                            zzdtVar3 = zzdtVar4;
                                            obj5 = obj;
                                            i65 = i33;
                                            if (i11 == 0) {
                                                iZzk = zzdu.zzk(bArr, i65, zzdtVar3);
                                                unsafe8.putObject(obj5, j, Long.valueOf(zzej.zzc(zzdtVar3.zzb)));
                                                unsafe8.putInt(obj5, j3, i31);
                                                i63 = i34;
                                                i10 = i31;
                                                i26 = i29;
                                                i62 = i65;
                                                i2 = i2;
                                                zzdtVar2 = zzdtVar3;
                                                if (iZzk != i62) {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i3 = i3;
                                                    zzdtVar4 = zzdtVar2;
                                                    i2 = i2;
                                                    i69 = i63;
                                                    i70 = i26;
                                                    i71 = i8;
                                                    unsafe9 = unsafe2;
                                                    i72 = i9;
                                                    i67 = 0;
                                                    int i81116 = iZzk;
                                                    i68 = i10;
                                                    iZzg = i81116;
                                                } else {
                                                    i26 = i29;
                                                    i26 = i29;
                                                    i7 = iZzk;
                                                    i67 = i63;
                                                    i70 = i26;
                                                }
                                            }
                                            i63 = i34;
                                            i10 = i31;
                                            i26 = i29;
                                            i62 = i65;
                                            i2 = i2;
                                            zzdtVar2 = zzdtVar3;
                                            iZzk = i62;
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i81117 = iZzk;
                                                i68 = i10;
                                                iZzg = i81117;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                        case 68:
                                            if (i11 == 3) {
                                                obj5 = obj;
                                                Object objZzu4 = this.zzu(obj5, i31, i34);
                                                int iZzl4 = zzdu.zzl(objZzu4, this.zzr(i34), bArr, i33, i2, (i29 & (-8)) | 4, zzdtVar);
                                                this.zzC(obj5, i31, i34, objZzu4);
                                                i63 = i34;
                                                i10 = i31;
                                                iZzk = iZzl4;
                                                zzdtVar2 = zzdtVar4;
                                                i62 = i33;
                                                i2 = i2;
                                            }
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                                break;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i81118 = iZzk;
                                                i68 = i10;
                                                iZzg = i81118;
                                                break;
                                            }
                                        default:
                                            obj5 = obj;
                                            i2 = i2;
                                            i63 = i34;
                                            i10 = i31;
                                            i26 = i29;
                                            i62 = i33;
                                            zzdtVar2 = zzdtVar4;
                                            iZzk = i62;
                                            if (iZzk != i62) {
                                                i26 = i29;
                                                i26 = i29;
                                                i3 = i3;
                                                zzdtVar4 = zzdtVar2;
                                                i2 = i2;
                                                i69 = i63;
                                                i70 = i26;
                                                i71 = i8;
                                                unsafe9 = unsafe2;
                                                i72 = i9;
                                                i67 = 0;
                                                int i81119 = iZzk;
                                                i68 = i10;
                                                iZzg = i81119;
                                            } else {
                                                i26 = i29;
                                                i26 = i29;
                                                i7 = iZzk;
                                                i67 = i63;
                                                i70 = i26;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i11 == 2) {
                                        unsafe7 = zzb;
                                        Object objZzs2 = this.zzs(i34);
                                        object = unsafe7.getObject(obj, j);
                                        if (!((zzfr) object).zze()) {
                                            zzfr zzfrVarZzb2 = zzfr.zza().zzb();
                                            zzfs.zza(zzfrVarZzb2, object);
                                            unsafe7.putObject(obj, j, zzfrVarZzb2);
                                        }
                                        throw null;
                                    }
                                    i32 = i29;
                                    obj5 = obj;
                                }
                            }
                        } else if (i11 == 2) {
                            zzezVarZzd = (zzez) unsafe9.getObject(obj5, j);
                            if (!zzezVarZzd.zzc()) {
                                size = zzezVarZzd.size();
                                if (size == 0) {
                                    i35 = 10;
                                } else {
                                    i35 = size + size;
                                }
                                zzezVarZzd = zzezVarZzd.zzd(i35);
                                unsafe9.putObject(obj5, j, zzezVarZzd);
                            }
                            zzez zzezVar4 = zzezVarZzd;
                            i68 = i30;
                            iZzg = zzdu.zze(this.zzr(i28), i29, bArr, iZzi, i2, zzezVar4, zzdtVar);
                            i3 = i3;
                            unsafe9 = unsafe9;
                            zzdtVar4 = zzdtVar4;
                            i69 = i28;
                            i2 = i2;
                            i70 = i29;
                            i71 = i8;
                            i72 = i9;
                            i67 = 0;
                        } else {
                            i31 = i30;
                            unsafe2 = unsafe9;
                            i32 = i29;
                            i8 = i8;
                            i33 = iZzi;
                            i34 = i28;
                        }
                        i3 = i3;
                        i67 = i34;
                        i10 = i31;
                        i70 = i32;
                        i7 = i33;
                    }
                }
                if (i70 == i3) {
                }
                int i91 = i10;
                iZzg = zzdu.zzg(i70, bArr, i7, i2, zzc(obj), zzdtVar);
                i2 = i2;
                i69 = i67;
                i68 = i91;
                i70 = i70;
                unsafe9 = unsafe2;
                i71 = i8;
                i72 = i9;
                i67 = 0;
                zzdtVar4 = zzdtVar;
                i3 = i3;
            } else {
                i3 = i3;
                i4 = i2;
                unsafe = unsafe9;
            }
        }
        if (i72 != 1048575) {
            unsafe.putInt(obj5, i72, i71);
        }
        for (int i92 = this.zzi; i92 < this.zzj; i92++) {
            int i93 = this.zzh[i92];
            int i94 = this.zzc[i93];
            Object objZzf = zzhj.zzf(obj5, this.zzo(i93) & 1048575);
            if (objZzf != null && this.zzq(i93) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (iZzg != i4) {
                throw zzfb.zzd();
            }
        } else if (iZzg > i4 || i70 != i3) {
            throw zzfb.zzd();
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final Object zzd() {
        return ((zzev) this.zzg).zzc();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzev) {
                zzev zzevVar = (zzev) obj;
                zzevVar.zzl(Integer.MAX_VALUE);
                zzevVar.zza = 0;
                zzevVar.zzj();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int iZzo = zzo(i);
                int i2 = 1048575 & iZzo;
                int iZzn = zzn(iZzo);
                long j = i2;
                if (iZzn != 9) {
                    if (iZzn != 60 && iZzn != 68) {
                        switch (iZzn) {
                            case 17:
                                if (zzE(obj, i)) {
                                    zzr(i).zze(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzk.zza(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzI(obj, this.zzc[i], i)) {
                        zzr(i).zze(zzb.getObject(obj, j));
                    }
                } else if (zzE(obj, i)) {
                    zzr(i).zze(zzb.getObject(obj, j));
                }
            }
            this.zzl.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzo = zzo(i);
            int i2 = this.zzc[i];
            long j = 1048575 & iZzo;
            switch (zzn(iZzo)) {
                case 0:
                    if (zzE(obj2, i)) {
                        zzhj.zzl(obj, j, zzhj.zza(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 1:
                    if (zzE(obj2, i)) {
                        zzhj.zzm(obj, j, zzhj.zzb(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 2:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 3:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 4:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 5:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 6:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 7:
                    if (zzE(obj2, i)) {
                        zzhj.zzk(obj, j, zzhj.zzt(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 8:
                    if (zzE(obj2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 9:
                    zzx(obj, obj2, i);
                    break;
                case 10:
                    if (zzE(obj2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 11:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 12:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 13:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 14:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 15:
                    if (zzE(obj2, i)) {
                        zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 16:
                    if (zzE(obj2, i)) {
                        zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                        zzz(obj, i);
                    }
                    break;
                case 17:
                    zzx(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzk.zzb(obj, obj2, j);
                    break;
                case 50:
                    int i3 = zzgk.zza;
                    zzhj.zzp(obj, j, zzfs.zza(zzhj.zzf(obj, j), zzhj.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzI(obj2, i2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzA(obj, i2, i);
                    }
                    break;
                case 60:
                    zzy(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzI(obj2, i2, i)) {
                        zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                        zzA(obj, i2, i);
                    }
                    break;
                case 68:
                    zzy(obj, obj2, i);
                    break;
            }
        }
        zzgk.zzd(this.zzl, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i, int i2, zzdt zzdtVar) throws IOException {
        zzb(obj, bArr, i, i2, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(Object obj, Object obj2) {
        boolean zZzf;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzo = zzo(i);
            long j = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzD(obj, obj2, i) || Double.doubleToLongBits(zzhj.zza(obj, j)) != Double.doubleToLongBits(zzhj.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzD(obj, obj2, i) || Float.floatToIntBits(zzhj.zzb(obj, j)) != Float.floatToIntBits(zzhj.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzD(obj, obj2, i) || zzhj.zzt(obj, j) != zzhj.zzt(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzD(obj, obj2, i) || zzhj.zzc(obj, j) != zzhj.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzD(obj, obj2, i) || zzhj.zzd(obj, j) != zzhj.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzD(obj, obj2, i) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j));
                    break;
                case 50:
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzl = zzl(i) & 1048575;
                    if (zzhj.zzc(obj, jZzl) != zzhj.zzc(obj2, jZzl) || !zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzf) {
                return false;
            }
        }
        return this.zzl.zzb(obj).equals(this.zzl.zzb(obj2));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2 A[LOOP:1: B:45:0x00b1->B:50:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00df A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        int i;
        int i2;
        List list;
        zzgi zzgiVarZzr;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzi) {
            int i7 = this.zzh[i6];
            int i8 = this.zzc[i7];
            int iZzo = zzo(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iZzo) != 0 && !zzF(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzn = zzn(iZzo);
            if (iZzn == 9 || iZzn == 17) {
                if (zzF(obj, i7, i, i2, i11) && !zzG(obj, iZzo, zzr(i7))) {
                    return false;
                }
            } else if (iZzn == 27) {
                list = (List) zzhj.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgiVarZzr = zzr(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzgiVarZzr.zzi(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzn == 60 || iZzn == 68) {
                if (zzI(obj, i8, i7) && !zzG(obj, iZzo, zzr(i7))) {
                    return false;
                }
            } else if (iZzn == 49) {
                list = (List) zzhj.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    zzgiVarZzr = zzr(i7);
                    while (i3 < list.size()) {
                        if (!zzgiVarZzr.zzi(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzn == 50 && !((zzfr) zzhj.zzf(obj, iZzo & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        return true;
    }
}
