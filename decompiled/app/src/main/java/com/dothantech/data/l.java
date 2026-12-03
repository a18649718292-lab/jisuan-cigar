package com.dothantech.data;

import android.content.Context;
import android.text.TextUtils;
import com.dothantech.common.ab;
import com.dothantech.common.u;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import kotlin.UByte;

/* JADX INFO: compiled from: UpgradeInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    private static b e = new b();
    public int a;
    public final ArrayList<a> b = new ArrayList<>();
    private String c;
    private String d;

    /* JADX INFO: compiled from: UpgradeInfo.java */
    public static class a extends i.a {
        int a;
        int b;
        int c;
        int d;
        int e;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: UpgradeInfo.java */
    public static final class c {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        private static int e = 5;
        private static final /* synthetic */ int[] f = {1, 2, 3, 4, 5};
    }

    private int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return c.b;
        }
        try {
            return a((InputStream) new FileInputStream(str));
        } catch (Exception unused) {
            return c.c;
        }
    }

    private int a(InputStream inputStream) {
        if (inputStream == null) {
            return c.b;
        }
        try {
            return a(new BufferedReader(new InputStreamReader(inputStream)));
        } catch (Exception unused) {
            return c.c;
        }
    }

    private int a(BufferedReader bufferedReader) {
        try {
            byte[] bArr = {f.a};
            byte[] bArr2 = {-120};
            ab abVar = new ab();
            ab abVar2 = new ab();
            u uVar = new u();
            u uVar2 = new u();
            while (true) {
                a aVar = null;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        String strTrim = line.trim();
                        if (strTrim.isEmpty()) {
                            if (aVar != null && (aVar.d != uVar.a || aVar.e != uVar2.a)) {
                                throw e;
                            }
                            break;
                            break;
                        }
                        char cCharAt = strTrim.charAt(0);
                        if (cCharAt != '!') {
                            if (cCharAt == '#') {
                                if (aVar != null && (aVar.d != uVar.a || aVar.e != uVar2.a)) {
                                    throw e;
                                }
                                break;
                                break;
                            }
                            if (cCharAt == '*') {
                                if (!ab.a(strTrim.substring(1), abVar, abVar2)) {
                                    return c.d;
                                }
                                if (abVar.a.equalsIgnoreCase("DeviceSeries")) {
                                    this.c = abVar2.a;
                                } else if (abVar.a.equalsIgnoreCase("Software")) {
                                    this.d = abVar2.a;
                                } else if (abVar.a.equalsIgnoreCase("Hardware")) {
                                    this.a = a(abVar2);
                                } else if (abVar.a.equalsIgnoreCase("UpgradeVer")) {
                                    a(abVar2);
                                } else if (abVar.a.equalsIgnoreCase("UpgradeCRC")) {
                                    a(abVar2);
                                }
                            } else {
                                if (cCharAt != ':') {
                                    return c.d;
                                }
                                if (aVar == null) {
                                    return c.d;
                                }
                                if (strTrim.length() < 5) {
                                    return c.d;
                                }
                                if ((strTrim.length() & 1) != 1) {
                                    return c.d;
                                }
                                byte[] bArrB = b(strTrim.substring(1));
                                aVar.a(bArr, bArrB, bArr2);
                                for (int i = 0; i < bArrB.length; i++) {
                                    int i2 = bArrB[i] & UByte.MAX_VALUE;
                                    uVar.a ^= i2 << ((i & 3) << 3);
                                    uVar2.a += ((i & 255) + 1) * i2;
                                }
                            }
                        } else {
                            if (!ab.a(strTrim.substring(1), abVar, abVar2)) {
                                return c.d;
                            }
                            if (aVar == null) {
                                aVar = new a();
                                this.b.add(aVar);
                                uVar2.a = 0;
                                uVar.a = 0;
                            }
                            if (abVar.a.equalsIgnoreCase("PostAction")) {
                                if (abVar2.a.equalsIgnoreCase("None")) {
                                    aVar.a = 0;
                                } else if (abVar2.a.equalsIgnoreCase("RomUpgrade")) {
                                    aVar.a |= 1;
                                } else if (abVar2.a.equalsIgnoreCase("RebootDevice")) {
                                    aVar.a |= 2;
                                } else if (abVar2.a.equalsIgnoreCase("SaveManuParam")) {
                                    aVar.a |= 4;
                                } else if (abVar2.a.equalsIgnoreCase("SaveUserParam")) {
                                    aVar.a |= 8;
                                }
                            } else if (abVar.a.equalsIgnoreCase("FlashBase")) {
                                aVar.b = a(abVar2);
                            } else if (abVar.a.equalsIgnoreCase("FlashLen")) {
                                a(abVar2);
                            } else if (abVar.a.equalsIgnoreCase("CheckSum1")) {
                                a(abVar2);
                            } else if (abVar.a.equalsIgnoreCase("CheckSum2")) {
                                a(abVar2);
                            } else if (abVar.a.equalsIgnoreCase("RomOffset")) {
                                aVar.c = a(abVar2);
                            } else if (abVar.a.equalsIgnoreCase("ContentCRC1")) {
                                aVar.d = a(abVar2);
                            } else if (abVar.a.equalsIgnoreCase("ContentCRC2")) {
                                aVar.e = a(abVar2);
                            }
                        }
                    } else {
                        if (aVar != null && (aVar.d != uVar.a || aVar.e != uVar2.a)) {
                            throw e;
                        }
                        int size = this.b.size();
                        if (size <= 0) {
                            return c.d;
                        }
                        for (int i3 = 0; i3 < size; i3++) {
                            a aVar2 = this.b.get(i3);
                            if ((aVar2.a & 1) != 0 && (TextUtils.isEmpty(this.c) || TextUtils.isEmpty(this.d))) {
                                return c.d;
                            }
                            if (aVar2.c() <= 0) {
                                return c.d;
                            }
                            if (aVar2.c > 0) {
                                if (aVar2.b != 16640) {
                                    return c.d;
                                }
                            } else if ((aVar2.b & 4095) != 0) {
                                return c.d;
                            }
                        }
                        return c.a;
                    }
                }
            }
        } catch (b unused) {
            return c.d;
        } catch (Exception unused2) {
            return c.c;
        }
    }

    public final int a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return c.b;
        }
        try {
            Context contextB = com.dothantech.common.a.b();
            if (ab.e(str, "/\\:") >= 0) {
                return a(str);
            }
            return a(contextB.getAssets().open(str));
        } catch (Exception unused) {
            return c.c;
        }
    }

    /* JADX INFO: compiled from: UpgradeInfo.java */
    static class b extends Exception {
        b() {
        }
    }

    private static int a(Object obj) throws b {
        u uVarA = u.a(obj);
        if (uVarA == null) {
            throw e;
        }
        return uVarA.a;
    }

    private static byte[] b(String str) throws b {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        if ((str.length() & 1) != 0) {
            throw e;
        }
        try {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i << 1;
                bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
            }
            return bArr;
        } catch (Exception unused) {
            throw e;
        }
    }
}
