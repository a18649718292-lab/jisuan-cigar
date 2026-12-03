package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.client.FinAppConfig;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.dn;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: MD5Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public class b0 {
    private static final String[] a = {"0", "1", "2", com.huawei.hms.network.ai.b.q, "4", "5", "6", "7", "8", "9", bt.at, "b", bt.aD, "d", "e", "f"};

    public static String a(String str) {
        return b(str.getBytes());
    }

    public static String b(byte[] bArr) {
        return a(bArr, FinAppConfig.ENCRYPTION_TYPE_MD5);
    }

    public static String a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return null;
            }
            messageDigest.update(bArr);
            return a(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static String a(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = i; i3 < i + i2; i3++) {
            sb.append(a(bArr[i3]));
        }
        return sb.toString();
    }

    public static String a(byte b) {
        StringBuilder sb = new StringBuilder();
        String[] strArr = a;
        sb.append(strArr[(b & 240) >> 4]);
        sb.append("");
        sb.append(strArr[b & dn.m]);
        return sb.toString();
    }
}
