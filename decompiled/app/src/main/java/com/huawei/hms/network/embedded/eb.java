package com.huawei.hms.network.embedded;

import com.finogeeks.lib.applet.client.FinAppConfig;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.dn;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public class eb implements Serializable, Comparable<eb> {
    public static final long e = 1;
    public final byte[] a;
    public transient int b;
    public transient String c;
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final eb f = e(new byte[0]);

    public eb(byte[] bArr) {
        this.a = bArr;
    }

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static int a(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    public static eb a(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + i);
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return new eb(bArr);
    }

    @Nullable
    public static eb a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrA = ab.a(str);
        if (bArrA != null) {
            return new eb(bArrA);
        }
        return null;
    }

    private eb a(String str, eb ebVar) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(ebVar.m(), str));
            return e(mac.doFinal(this.a));
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new AssertionError(e3);
        }
    }

    public static eb a(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        if (charset != null) {
            return new eb(str.getBytes(charset));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public static eb a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("data == null");
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new eb(bArr);
    }

    public static eb a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        cc.a(bArr.length, i, i2);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new eb(bArr2);
    }

    private void a(ObjectInputStream objectInputStream) throws IOException {
        eb ebVarA = a(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = eb.class.getDeclaredField(bt.at);
            declaredField.setAccessible(true);
            declaredField.set(this, ebVarA.a);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.a.length);
        objectOutputStream.write(this.a);
    }

    public static eb b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((a(str.charAt(i2)) << 4) + a(str.charAt(i2 + 1)));
        }
        return e(bArr);
    }

    private eb c(String str) {
        try {
            return e(MessageDigest.getInstance(str).digest(this.a));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public static eb d(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        eb ebVar = new eb(str.getBytes(cc.a));
        ebVar.c = str;
        return ebVar;
    }

    public static eb e(byte... bArr) {
        if (bArr != null) {
            return new eb((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public byte a(int i) {
        return this.a[i];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(eb ebVar) {
        int iJ = j();
        int iJ2 = ebVar.j();
        int iMin = Math.min(iJ, iJ2);
        for (int i = 0; i < iMin; i++) {
            int iA = a(i) & UByte.MAX_VALUE;
            int iA2 = ebVar.a(i) & UByte.MAX_VALUE;
            if (iA != iA2) {
                return iA < iA2 ? -1 : 1;
            }
        }
        if (iJ == iJ2) {
            return 0;
        }
        return iJ < iJ2 ? -1 : 1;
    }

    public final int a(eb ebVar, int i) {
        return a(ebVar.e(), i);
    }

    public int a(byte[] bArr, int i) {
        int length = this.a.length - bArr.length;
        for (int iMax = Math.max(i, 0); iMax <= length; iMax++) {
            if (cc.a(this.a, iMax, bArr, 0, bArr.length)) {
                return iMax;
            }
        }
        return -1;
    }

    public eb a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.a.length + ")");
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return new eb(bArr2);
    }

    public String a(Charset charset) {
        if (charset != null) {
            return new String(this.a, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public ByteBuffer a() {
        return ByteBuffer.wrap(this.a).asReadOnlyBuffer();
    }

    public void a(bb bbVar) {
        byte[] bArr = this.a;
        bbVar.write(bArr, 0, bArr.length);
    }

    public void a(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        outputStream.write(this.a);
    }

    public boolean a(int i, eb ebVar, int i2, int i3) {
        return ebVar.a(i2, this.a, i, i3);
    }

    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.a;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && cc.a(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(byte[] bArr) {
        return a(j() - bArr.length, bArr, 0, bArr.length);
    }

    public final int b(eb ebVar, int i) {
        return b(ebVar.e(), i);
    }

    public final int b(byte[] bArr) {
        return a(bArr, 0);
    }

    public int b(byte[] bArr, int i) {
        for (int iMin = Math.min(i, this.a.length - bArr.length); iMin >= 0; iMin--) {
            if (cc.a(this.a, iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public eb b(int i) {
        return a(i, this.a.length);
    }

    public String b() {
        return ab.a(this.a);
    }

    public final boolean b(eb ebVar) {
        return a(j() - ebVar.j(), ebVar, 0, ebVar.j());
    }

    public final int c(byte[] bArr) {
        return b(bArr, j());
    }

    public eb c(eb ebVar) {
        return a("HmacSHA1", ebVar);
    }

    public String c() {
        return ab.b(this.a);
    }

    public eb d(eb ebVar) {
        return a("HmacSHA256", ebVar);
    }

    public String d() {
        byte[] bArr = this.a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = d;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & dn.m];
        }
        return new String(cArr);
    }

    public final boolean d(byte[] bArr) {
        return a(0, bArr, 0, bArr.length);
    }

    public eb e(eb ebVar) {
        return a("HmacSHA512", ebVar);
    }

    public byte[] e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eb) {
            eb ebVar = (eb) obj;
            int iJ = ebVar.j();
            byte[] bArr = this.a;
            if (iJ == bArr.length && ebVar.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public final int f(eb ebVar) {
        return a(ebVar.e(), 0);
    }

    public eb f() {
        return c(FinAppConfig.ENCRYPTION_TYPE_MD5);
    }

    public final int g(eb ebVar) {
        return b(ebVar.e(), j());
    }

    public eb g() {
        return c("SHA-1");
    }

    public eb h() {
        return c("SHA-256");
    }

    public final boolean h(eb ebVar) {
        return a(0, ebVar, 0, ebVar.j());
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.a);
        this.b = iHashCode;
        return iHashCode;
    }

    public eb i() {
        return c("SHA-512");
    }

    public int j() {
        return this.a.length;
    }

    public eb k() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new eb(bArr2);
            }
            i++;
        }
    }

    public eb l() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 97 && b <= 122) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArr2[i2] = (byte) (b2 - 32);
                    }
                }
                return new eb(bArr2);
            }
            i++;
        }
    }

    public byte[] m() {
        return (byte[]) this.a.clone();
    }

    public String n() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.a, cc.a);
        this.c = str2;
        return str2;
    }

    public String toString() {
        StringBuilder sb;
        StringBuilder sb2;
        if (this.a.length == 0) {
            return "[size=0]";
        }
        String strN = n();
        int iA = a(strN, 64);
        if (iA == -1) {
            if (this.a.length <= 64) {
                sb2 = new StringBuilder("[hex=");
                sb2.append(d());
                sb2.append("]");
            } else {
                sb2 = new StringBuilder("[size=");
                sb2.append(this.a.length);
                sb2.append(" hex=");
                sb2.append(a(0, 64).d());
                sb2.append("…]");
            }
            return sb2.toString();
        }
        String strReplace = strN.substring(0, iA).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iA < strN.length()) {
            sb = new StringBuilder("[size=");
            sb.append(this.a.length);
            sb.append(" text=");
            sb.append(strReplace);
            sb.append("…]");
        } else {
            sb = new StringBuilder("[text=");
            sb.append(strReplace);
            sb.append("]");
        }
        return sb.toString();
    }
}
