package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Hashtable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c5 implements l8 {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            a = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x01ff A[Catch: Exception -> 0x0291, IllegalArgumentException -> 0x0293, OutOfMemoryError -> 0x02c1, TryCatch #3 {OutOfMemoryError -> 0x02c1, blocks: (B:106:0x012d, B:109:0x0133, B:111:0x0137, B:113:0x0155, B:116:0x015c, B:120:0x01b1, B:122:0x01b5, B:124:0x01b9, B:126:0x01bd, B:128:0x01c1, B:133:0x01e2, B:129:0x01d1, B:131:0x01d7, B:132:0x01dd, B:134:0x01e5, B:135:0x01e8, B:136:0x01ff, B:139:0x0213, B:143:0x0225, B:145:0x022b, B:147:0x0236, B:146:0x0231, B:148:0x0239, B:149:0x023c, B:157:0x026e, B:159:0x0276, B:160:0x027d), top: B:186:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0212 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x0213 A[Catch: Exception -> 0x0291, IllegalArgumentException -> 0x0293, OutOfMemoryError -> 0x02c1, TryCatch #3 {OutOfMemoryError -> 0x02c1, blocks: (B:106:0x012d, B:109:0x0133, B:111:0x0137, B:113:0x0155, B:116:0x015c, B:120:0x01b1, B:122:0x01b5, B:124:0x01b9, B:126:0x01bd, B:128:0x01c1, B:133:0x01e2, B:129:0x01d1, B:131:0x01d7, B:132:0x01dd, B:134:0x01e5, B:135:0x01e8, B:136:0x01ff, B:139:0x0213, B:143:0x0225, B:145:0x022b, B:147:0x0236, B:146:0x0231, B:148:0x0239, B:149:0x023c, B:157:0x026e, B:159:0x0276, B:160:0x027d), top: B:186:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0222  */
    /* JADX WARN: Code duplicated, block: B:143:0x0225 A[Catch: Exception -> 0x0291, IllegalArgumentException -> 0x0293, OutOfMemoryError -> 0x02c1, TryCatch #3 {OutOfMemoryError -> 0x02c1, blocks: (B:106:0x012d, B:109:0x0133, B:111:0x0137, B:113:0x0155, B:116:0x015c, B:120:0x01b1, B:122:0x01b5, B:124:0x01b9, B:126:0x01bd, B:128:0x01c1, B:133:0x01e2, B:129:0x01d1, B:131:0x01d7, B:132:0x01dd, B:134:0x01e5, B:135:0x01e8, B:136:0x01ff, B:139:0x0213, B:143:0x0225, B:145:0x022b, B:147:0x0236, B:146:0x0231, B:148:0x0239, B:149:0x023c, B:157:0x026e, B:159:0x0276, B:160:0x027d), top: B:186:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x022b A[Catch: Exception -> 0x0291, IllegalArgumentException -> 0x0293, OutOfMemoryError -> 0x02c1, TryCatch #3 {OutOfMemoryError -> 0x02c1, blocks: (B:106:0x012d, B:109:0x0133, B:111:0x0137, B:113:0x0155, B:116:0x015c, B:120:0x01b1, B:122:0x01b5, B:124:0x01b9, B:126:0x01bd, B:128:0x01c1, B:133:0x01e2, B:129:0x01d1, B:131:0x01d7, B:132:0x01dd, B:134:0x01e5, B:135:0x01e8, B:136:0x01ff, B:139:0x0213, B:143:0x0225, B:145:0x022b, B:147:0x0236, B:146:0x0231, B:148:0x0239, B:149:0x023c, B:157:0x026e, B:159:0x0276, B:160:0x027d), top: B:186:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0231 A[Catch: Exception -> 0x0291, IllegalArgumentException -> 0x0293, OutOfMemoryError -> 0x02c1, TryCatch #3 {OutOfMemoryError -> 0x02c1, blocks: (B:106:0x012d, B:109:0x0133, B:111:0x0137, B:113:0x0155, B:116:0x015c, B:120:0x01b1, B:122:0x01b5, B:124:0x01b9, B:126:0x01bd, B:128:0x01c1, B:133:0x01e2, B:129:0x01d1, B:131:0x01d7, B:132:0x01dd, B:134:0x01e5, B:135:0x01e8, B:136:0x01ff, B:139:0x0213, B:143:0x0225, B:145:0x022b, B:147:0x0236, B:146:0x0231, B:148:0x0239, B:149:0x023c, B:157:0x026e, B:159:0x0276, B:160:0x027d), top: B:186:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0263  */
    /* JADX WARN: Code duplicated, block: B:160:0x027d A[Catch: Exception -> 0x0291, IllegalArgumentException -> 0x0293, OutOfMemoryError -> 0x02c1, TRY_LEAVE, TryCatch #3 {OutOfMemoryError -> 0x02c1, blocks: (B:106:0x012d, B:109:0x0133, B:111:0x0137, B:113:0x0155, B:116:0x015c, B:120:0x01b1, B:122:0x01b5, B:124:0x01b9, B:126:0x01bd, B:128:0x01c1, B:133:0x01e2, B:129:0x01d1, B:131:0x01d7, B:132:0x01dd, B:134:0x01e5, B:135:0x01e8, B:136:0x01ff, B:139:0x0213, B:143:0x0225, B:145:0x022b, B:147:0x0236, B:146:0x0231, B:148:0x0239, B:149:0x023c, B:157:0x026e, B:159:0x0276, B:160:0x027d), top: B:186:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0286  */
    /* JADX WARN: Code duplicated, block: B:163:0x028b  */
    public Bitmap a(String str, int i, int i2, int i3, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        int i4;
        int i5;
        int i6;
        int i7;
        BarcodeFormat barcodeFormat;
        BarcodeFormat barcodeFormat2;
        BarcodeFormat barcodeFormat3;
        boolean z;
        BarcodeFormat barcodeFormat4;
        BarcodeFormat barcodeFormat5;
        s sVarA;
        int iD;
        int iB;
        int[] iArr;
        int i8;
        Bitmap bitmapCreateBitmap;
        float f;
        Bitmap bitmapA;
        int i9;
        Bundle bundleA = com.huawei.hms.hmsscankit.f.a(str, i, i2, i3, hmsBuildBitmapOption);
        if (i2 > 0 && i3 > 0 && i2 <= 5120 && i3 <= 5120) {
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 2953) {
                    int i10 = HmsScanBase.QRCODE_SCAN_TYPE;
                    if (i == i10) {
                        i4 = 1;
                    } else if (i == HmsScanBase.PDF417_SCAN_TYPE) {
                        i4 = i2 / 30;
                    } else if (i == HmsScanBase.EAN13_SCAN_TYPE || i == HmsScanBase.EAN8_SCAN_TYPE || i == HmsScanBase.CODE39_SCAN_TYPE || i == HmsScanBase.CODE93_SCAN_TYPE || i == HmsScanBase.CODE128_SCAN_TYPE || i == HmsScanBase.CODABAR_SCAN_TYPE || i == HmsScanBase.ITF14_SCAN_TYPE || i == HmsScanBase.UPCCODE_A_SCAN_TYPE || i == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
                        i4 = 6;
                    } else {
                        i4 = 1;
                    }
                    b3 b3Var = b3.L;
                    String string = b3Var.toString();
                    if (hmsBuildBitmapOption != null) {
                        int i11 = hmsBuildBitmapOption.margin;
                        if (i11 != 1) {
                            i4 = i11;
                        }
                        int i12 = hmsBuildBitmapOption.bimapColor;
                        int i13 = i12 != -1 ? i12 : -16777216;
                        int i14 = hmsBuildBitmapOption.bitmapBackgroundColor;
                        int i15 = i14 != -1 ? i14 : -197381;
                        HmsBuildBitmapOption.ErrorCorrectionLevel errorCorrectionLevel = hmsBuildBitmapOption.QRErrorCorrection;
                        string = errorCorrectionLevel == null ? b3Var.toString() : errorCorrectionLevel.value;
                        i7 = i15;
                        i6 = i13;
                        i5 = i4;
                    } else {
                        i5 = i4;
                        i6 = -16777216;
                        i7 = -197381;
                    }
                    Hashtable hashtable = new Hashtable();
                    hashtable.put(u2.CHARACTER_SET, "utf-8");
                    hashtable.put(u2.MARGIN, Integer.valueOf(i5));
                    try {
                        try {
                            try {
                                if (i == HmsScanBase.AZTEC_SCAN_TYPE) {
                                    barcodeFormat = BarcodeFormat.AZTEC;
                                } else if (i == HmsScanBase.DATAMATRIX_SCAN_TYPE) {
                                    barcodeFormat = BarcodeFormat.DATA_MATRIX;
                                } else {
                                    if (i == HmsScanBase.PDF417_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.PDF_417;
                                        hashtable.put(u2.ERROR_CORRECTION, 2);
                                    } else if (i == i10) {
                                        barcodeFormat = BarcodeFormat.QR_CODE;
                                        hashtable.put(u2.ERROR_CORRECTION, string);
                                    } else if (i == HmsScanBase.CODABAR_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODABAR;
                                    } else if (i == HmsScanBase.CODE39_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_39;
                                    } else if (i == HmsScanBase.CODE93_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_93;
                                    } else if (i == HmsScanBase.CODE128_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_128;
                                    } else if (i == HmsScanBase.EAN8_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.EAN_8;
                                    } else if (i == HmsScanBase.EAN13_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.EAN_13;
                                    } else if (i == HmsScanBase.ITF14_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.ITF;
                                    } else if (i == HmsScanBase.UPCCODE_A_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.UPC_A;
                                    } else if (i == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.UPC_E;
                                    } else {
                                        barcodeFormat = BarcodeFormat.QR_CODE;
                                        hashtable.put(u2.ERROR_CORRECTION, string);
                                    }
                                    barcodeFormat3 = barcodeFormat2;
                                    z = true;
                                    if (hmsBuildBitmapOption == null && hmsBuildBitmapOption.logoBitmap != null && barcodeFormat3 != BarcodeFormat.QR_CODE) {
                                        throw new WriterException("Non-QR code should not contains logos");
                                    }
                                    if (barcodeFormat3 != BarcodeFormat.QR_CODE && hmsBuildBitmapOption != null && hmsBuildBitmapOption.logoBitmap != null) {
                                        hashtable.put(u2.ERROR_CORRECTION, b3.H.toString());
                                        hashtable.put(u2.LOGO, Boolean.TRUE);
                                        s sVarA2 = a(str, barcodeFormat3, i2, i3, hashtable);
                                        if (sVarA2 == null) {
                                            return null;
                                        }
                                        int iD2 = (sVarA2.d() - (i5 * 2)) / 8;
                                        int iD3 = sVarA2.d() / 2;
                                        int iB2 = sVarA2.b() / 2;
                                        Matrix matrix = new Matrix();
                                        float f2 = iD2 * 2.0f;
                                        matrix.setScale(f2 / hmsBuildBitmapOption.logoBitmap.getWidth(), f2 / hmsBuildBitmapOption.logoBitmap.getHeight());
                                        Bitmap bitmap = hmsBuildBitmapOption.logoBitmap;
                                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), hmsBuildBitmapOption.logoBitmap.getHeight(), matrix, false);
                                        int[] iArr2 = new int[i2 * i2];
                                        for (int i16 = 0; i16 < i2; i16++) {
                                            for (int i17 = 0; i17 < i2; i17++) {
                                                if (i17 > iD3 - iD2 && i17 < iD3 + iD2 && i16 > iB2 - iD2 && i16 < iB2 + iD2) {
                                                    iArr2[(i16 * i2) + i17] = bitmapCreateBitmap2.getPixel((i17 - iD3) + iD2, (i16 - iB2) + iD2);
                                                } else if (sVarA2.b(i17, i16)) {
                                                    iArr2[(i16 * i2) + i17] = i6;
                                                } else {
                                                    iArr2[(i16 * i2) + i17] = i7;
                                                }
                                            }
                                        }
                                        bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                                        bitmapCreateBitmap.setPixels(iArr2, 0, i2, 0, 0, i2, i2);
                                    } else {
                                        sVarA = a(str, barcodeFormat3, i2, i3, hashtable);
                                        if (sVarA == null) {
                                            return null;
                                        }
                                        iD = sVarA.d();
                                        iB = sVarA.b();
                                        iArr = new int[iD * iB];
                                        for (i8 = 0; i8 < iB; i8++) {
                                            for (i9 = 0; i9 < iD; i9++) {
                                                if (sVarA.b(i9, i8)) {
                                                    iArr[(i8 * iD) + i9] = i6;
                                                } else {
                                                    iArr[(i8 * iD) + i9] = i7;
                                                }
                                            }
                                        }
                                        bitmapCreateBitmap = Bitmap.createBitmap(iD, iB, Bitmap.Config.ARGB_8888);
                                        bitmapCreateBitmap.setPixels(iArr, 0, iD, 0, 0, iD, iB);
                                        float f3 = iD;
                                        f = f3 / i2;
                                        float f4 = iB;
                                        float f5 = f4 / i3;
                                        if (f == 1.0f && f5 != 1.0f && z) {
                                            if (f > f5) {
                                                bitmapA = w7.a(bitmapCreateBitmap, i2, (int) (f4 / f));
                                            } else {
                                                bitmapA = w7.a(bitmapCreateBitmap, (int) (f3 / f5), i3);
                                            }
                                            bitmapCreateBitmap = bitmapA;
                                        } else {
                                            o4.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                        }
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        com.huawei.hms.hmsscankit.f.a(0, bitmapCreateBitmap, bundleA);
                                    } else {
                                        com.huawei.hms.hmsscankit.f.a(-1015, bitmapCreateBitmap, bundleA);
                                    }
                                    return bitmapCreateBitmap;
                                }
                                if (barcodeFormat3 != BarcodeFormat.QR_CODE) {
                                    sVarA = a(str, barcodeFormat3, i2, i3, hashtable);
                                    if (sVarA == null) {
                                        return null;
                                    }
                                    iD = sVarA.d();
                                    iB = sVarA.b();
                                    iArr = new int[iD * iB];
                                    while (i8 < iB) {
                                        while (i9 < iD) {
                                            if (sVarA.b(i9, i8)) {
                                                iArr[(i8 * iD) + i9] = i6;
                                            } else {
                                                iArr[(i8 * iD) + i9] = i7;
                                            }
                                        }
                                    }
                                    bitmapCreateBitmap = Bitmap.createBitmap(iD, iB, Bitmap.Config.ARGB_8888);
                                    bitmapCreateBitmap.setPixels(iArr, 0, iD, 0, 0, iD, iB);
                                    float f6 = iD;
                                    f = f6 / i2;
                                    float f7 = iB;
                                    float f8 = f7 / i3;
                                    if (f == 1.0f) {
                                        o4.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                    } else {
                                        o4.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                    }
                                } else {
                                    sVarA = a(str, barcodeFormat3, i2, i3, hashtable);
                                    if (sVarA == null) {
                                        return null;
                                    }
                                    iD = sVarA.d();
                                    iB = sVarA.b();
                                    iArr = new int[iD * iB];
                                    while (i8 < iB) {
                                        while (i9 < iD) {
                                            if (sVarA.b(i9, i8)) {
                                                iArr[(i8 * iD) + i9] = i6;
                                            } else {
                                                iArr[(i8 * iD) + i9] = i7;
                                            }
                                        }
                                    }
                                    bitmapCreateBitmap = Bitmap.createBitmap(iD, iB, Bitmap.Config.ARGB_8888);
                                    bitmapCreateBitmap.setPixels(iArr, 0, iD, 0, 0, iD, iB);
                                    float f9 = iD;
                                    f = f9 / i2;
                                    float f10 = iB;
                                    float f11 = f10 / i3;
                                    if (f == 1.0f) {
                                        o4.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                    } else {
                                        o4.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                    }
                                }
                                if (bitmapCreateBitmap != null) {
                                    com.huawei.hms.hmsscankit.f.a(0, bitmapCreateBitmap, bundleA);
                                } else {
                                    com.huawei.hms.hmsscankit.f.a(-1015, bitmapCreateBitmap, bundleA);
                                }
                                return bitmapCreateBitmap;
                            } catch (IllegalArgumentException e) {
                                e = e;
                                com.huawei.hms.hmsscankit.f.a(-1016, (Bitmap) null, bundleA);
                                throw new WriterException(e.getMessage(), barcodeFormat5.toString());
                            } catch (Exception e2) {
                                e = e2;
                                com.huawei.hms.hmsscankit.f.a(-1013, (Bitmap) null, bundleA);
                                throw new WriterException(e.getMessage(), barcodeFormat4.toString());
                            }
                        } catch (OutOfMemoryError e3) {
                            com.huawei.hms.hmsscankit.f.a(-1014, (Bitmap) null, bundleA);
                            throw new WriterException(e3.getMessage());
                        }
                    } catch (IllegalArgumentException e4) {
                        e = e4;
                        barcodeFormat5 = barcodeFormat3;
                    } catch (Exception e5) {
                        e = e5;
                        barcodeFormat4 = barcodeFormat3;
                    }
                    barcodeFormat3 = barcodeFormat;
                    z = false;
                    if (hmsBuildBitmapOption == null) {
                    }
                } else {
                    com.huawei.hms.hmsscankit.f.a(-1012, (Bitmap) null, bundleA);
                    throw new WriterException("IllegalArgumentException:contents.length > 2953");
                }
            } else {
                com.huawei.hms.hmsscankit.f.a(-1011, (Bitmap) null, bundleA);
                throw new WriterException("Content is empty");
            }
        } else {
            com.huawei.hms.hmsscankit.f.a(-1010, (Bitmap) null, bundleA);
            throw new WriterException("IllegalArgumentException:width & height should >0 & <5120");
        }
    }

    @Override // com.huawei.hms.scankit.p.l8
    public s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        l8 r2Var;
        switch (a.a[barcodeFormat.ordinal()]) {
            case 1:
                r2Var = new r2();
                break;
            case 2:
                r2Var = new t7();
                break;
            case 3:
                r2Var = new p2();
                break;
            case 4:
                r2Var = new m7();
                break;
            case 5:
                r2Var = new k6();
                break;
            case 6:
                r2Var = new u0();
                break;
            case 7:
                r2Var = new w0();
                break;
            case 8:
                r2Var = new s0();
                break;
            case 9:
                r2Var = new k4();
                break;
            case 10:
                r2Var = new u5();
                break;
            case 11:
                r2Var = new q0();
                break;
            case 12:
                r2Var = new k1();
                break;
            case 13:
                r2Var = new i();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + barcodeFormat);
        }
        return r2Var.a(str, barcodeFormat, i, i2, map);
    }
}
