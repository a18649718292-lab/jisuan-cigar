package com.finogeeks.lib.applet.rest;

import android.text.TextUtils;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.dn;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import kotlin.UByte;

/* JADX INFO: compiled from: FinSSLSocketUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static X509Certificate a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            if (certificateFactory == null) {
                return null;
            }
            X509Certificate x509Certificate = (X509Certificate) certificateFactory.generateCertificate(inputStream);
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            keyStore.setCertificateEntry(x509Certificate.getSubjectX500Principal().getName(), x509Certificate);
            inputStream.close();
            return x509Certificate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String a(Certificate certificate) {
        if (certificate == null) {
            return null;
        }
        try {
            return a(MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String a(javax.security.cert.Certificate certificate) {
        if (certificate == null) {
            return null;
        }
        try {
            return a(MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean a(X509Certificate x509Certificate, javax.security.cert.X509Certificate x509Certificate2) {
        if (x509Certificate == null || x509Certificate2 == null) {
            return false;
        }
        Principal subjectDN = x509Certificate.getSubjectDN();
        String string = subjectDN != null ? subjectDN.toString() : null;
        PublicKey publicKey = x509Certificate.getPublicKey();
        String string2 = publicKey != null ? publicKey.toString() : null;
        String strA = a(x509Certificate);
        FLog.d("FinSSLSocketUtil", "localPrincipalString : " + string);
        FLog.d("FinSSLSocketUtil", "localPublicKeyString : " + string2);
        FLog.d("FinSSLSocketUtil", "localSha256 : " + strA);
        Principal subjectDN2 = x509Certificate2.getSubjectDN();
        String string3 = subjectDN2 != null ? subjectDN2.toString() : null;
        PublicKey publicKey2 = x509Certificate2.getPublicKey();
        String string4 = publicKey2 != null ? publicKey2.toString() : null;
        String strA2 = a(x509Certificate2);
        FLog.d("FinSSLSocketUtil", "serverPrincipalString : " + string3);
        FLog.d("FinSSLSocketUtil", "serverPublicKeyString : " + string4);
        FLog.d("FinSSLSocketUtil", "serverSha256 : " + strA2);
        return TextUtils.equals(string, string3) && TextUtils.equals(string2, string4) && TextUtils.equals(strA, strA2);
    }

    public static byte[] a(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((((byte) "0123456789ABCDEF".indexOf(Character.toUpperCase(charArray[i2 + 1]))) & UByte.MAX_VALUE) | ((((byte) "0123456789ABCDEF".indexOf(Character.toUpperCase(charArray[i2]))) & UByte.MAX_VALUE) << 4));
        }
        return bArr;
    }

    public static String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            cArr2[i2] = cArr[(b & UByte.MAX_VALUE) >>> 4];
            cArr2[i2 + 1] = cArr[b & dn.m];
        }
        return new String(cArr2);
    }
}
