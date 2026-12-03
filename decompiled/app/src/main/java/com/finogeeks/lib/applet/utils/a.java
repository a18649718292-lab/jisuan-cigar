package com.finogeeks.lib.applet.utils;

import android.util.Base64;
import android.util.Log;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AESEncrypt.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String a = "a";
    private static final Charset b = StandardCharsets.UTF_8;

    public static String a(String str, String str2) {
        try {
            byte[] bArrA = a(str);
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
            cipher.init(2, b(str2));
            return new String(cipher.doFinal(bArrA), b);
        } catch (Exception e) {
            a(e);
            return null;
        }
    }

    public static String b(String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
            cipher.init(1, b(str2));
            return a(cipher.doFinal(str.getBytes(b)));
        } catch (Exception e) {
            a(e);
            return null;
        }
    }

    public static SecretKeySpec b(String str) {
        return new SecretKeySpec(a(str, 32, "0").getBytes(b), "AES");
    }

    private static String a(String str, int i, String str2) {
        int length = str.length();
        if (length >= i) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        for (int i2 = 0; i2 < i - length; i2++) {
            sb.append(str2);
        }
        return sb.toString();
    }

    public static byte[] a(String str) {
        return Base64.decode(str, 2);
    }

    public static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    private static void a(Exception exc) {
        exc.printStackTrace();
        String str = a;
        Log.e(str, str + exc);
    }
}
