package com.dothantech.common;

import android.text.TextUtils;
import kotlin.UByte;

/* JADX INFO: compiled from: DzInteger.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public int a;

    public static int a(byte b, byte b2) {
        return (b & UByte.MAX_VALUE) | ((b2 & UByte.MAX_VALUE) << 8);
    }

    public static int a(byte b, byte b2, byte b3, byte b4) {
        return (b & UByte.MAX_VALUE) | ((b2 & UByte.MAX_VALUE) << 8) | ((b3 & UByte.MAX_VALUE) << 16) | ((b4 & UByte.MAX_VALUE) << 24);
    }

    public static byte b(int i) {
        return (byte) (i >>> 8);
    }

    public static String a(byte b) {
        return a(b, false, f.a.a);
    }

    public static String a(byte b, boolean z, int i) {
        return a(b & UByte.MAX_VALUE, z, i);
    }

    public static String a(int i) {
        return a(i, false, f.a.a);
    }

    public static String a(int i, boolean z) {
        return a(i, true, f.a.a);
    }

    public static String a(int i, boolean z, int i2) {
        String str;
        int i3 = v.a[i2 - 1];
        if (i3 == 1) {
            str = " ";
        } else {
            str = i3 != 2 ? "" : "0x";
        }
        if (i >= 65536 || i < 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("%08");
            sb.append(z ? "X" : "x");
            return String.format(sb.toString(), Integer.valueOf(i));
        }
        if (i >= 256) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("%04");
            sb2.append(z ? "X" : "x");
            return String.format(sb2.toString(), Integer.valueOf(i));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append("%02");
        sb3.append(z ? "X" : "x");
        return String.format(sb3.toString(), Integer.valueOf(i));
    }

    public static int a(byte[] bArr, boolean z) {
        if (bArr == null) {
            return 0;
        }
        byte[] bArr2 = new byte[4];
        f.a(bArr2, 4 - bArr.length, bArr, 0, bArr.length);
        if (z) {
            return a(bArr2[3], bArr2[2], bArr2[1], bArr2[0]);
        }
        return a(bArr2[0], bArr2[1], bArr2[2], bArr2[3]);
    }

    public static int a(String str, int i, int i2) {
        if (str != null && !str.isEmpty()) {
            try {
                return Integer.parseInt(str, 16);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static int a(String str, int i) {
        u uVarA = a((Object) str);
        return uVarA == null ? i : uVarA.a;
    }

    public static u a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return new u(((Integer) obj).intValue());
        }
        if (obj instanceof u) {
            return new u(((u) obj).a);
        }
        if (obj instanceof ab) {
            obj = ((ab) obj).a;
        }
        if (obj instanceof String) {
            String strTrim = ((String) obj).trim();
            if (!TextUtils.isEmpty(strTrim)) {
                try {
                    if (strTrim.length() > 2) {
                        String strSubstring = strTrim.substring(0, 2);
                        if (strSubstring.compareToIgnoreCase("0x") == 0) {
                            return new u(Long.parseLong(strTrim.substring(2), 16));
                        }
                        if (strSubstring.compareToIgnoreCase("0b") == 0) {
                            return new u(Long.parseLong(strTrim.substring(2), 2));
                        }
                    }
                    return new u(Integer.parseInt(strTrim));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    public u() {
    }

    public u(int i) {
        this.a = i;
    }

    private u(long j) {
        this.a = (int) j;
    }

    private boolean a(String str) {
        return !TextUtils.isEmpty(str) && toString() == str;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            return num != null && this.a == num.intValue();
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            return uVar != null && this.a == uVar.a;
        }
        if (obj instanceof ab) {
            return a(((ab) obj).a);
        }
        if (obj instanceof String) {
            return a((String) obj);
        }
        return super.equals(obj);
    }

    public final String toString() {
        return Integer.toString(this.a);
    }

    public final int hashCode() {
        return this.a;
    }
}
