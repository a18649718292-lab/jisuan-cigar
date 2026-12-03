package com.finogeeks.lib.applet.api.file;

import com.finogeeks.lib.applet.utils.x;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: compiled from: FileTypeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public static int a(File file) {
        return b(b(file));
    }

    public static String b(File file) {
        try {
            return a(a(new FileInputStream(file), 16));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String a(String str) {
        int iA = a(new File(str));
        if (iA == 9) {
            return "pdf";
        }
        if (iA != 16) {
            return iA != 167 ? "" : "doc";
        }
        return "xls";
    }

    private static String a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static int b(String str) {
        if (str == null) {
            return -1;
        }
        String upperCase = str.toUpperCase();
        if (upperCase.startsWith("FFD8FF")) {
            return 1;
        }
        if (upperCase.startsWith("D0CF11E0")) {
            return 16;
        }
        if (upperCase.startsWith("89504E")) {
            return 2;
        }
        if (upperCase.startsWith("474946")) {
            return 4;
        }
        if (upperCase.startsWith("524946")) {
            return 3;
        }
        if (upperCase.startsWith("49492A00")) {
            return 5;
        }
        if (upperCase.startsWith("424D")) {
            return 6;
        }
        if (upperCase.startsWith("3C3F786D6C")) {
            return 7;
        }
        if (upperCase.startsWith("68746D6C3E")) {
            return 8;
        }
        if (upperCase.startsWith("255044462D312E")) {
            return 9;
        }
        if (upperCase.startsWith("504B0304")) {
            return (upperCase.length() >= 14 && upperCase.substring(12, 14).equals("06")) ? 167 : 10;
        }
        if (upperCase.startsWith("52617221")) {
            return 11;
        }
        if (upperCase.startsWith("57415645")) {
            return 12;
        }
        if (upperCase.startsWith("41564920")) {
            return 13;
        }
        if (upperCase.startsWith("2E524D46")) {
            return 14;
        }
        return upperCase.startsWith("000001B") ? 15 : 0;
    }

    public static byte[] a(InputStream inputStream, int i) {
        if (inputStream == null) {
            return null;
        }
        if (i <= 0) {
            try {
                i = inputStream.available();
            } catch (Exception e) {
                e.printStackTrace();
                x.a(inputStream);
                return null;
            }
        }
        byte[] bArr = new byte[i];
        int i2 = 10000;
        int i3 = 0;
        while (i3 < i) {
            if (i2 >= 0) {
                int i4 = inputStream.read(bArr, i3, i - i3);
                if (i4 < 0) {
                    break;
                }
                i3 += i4;
                i2--;
            } else {
                throw new IOException("failed to complete after 10000 reads;");
            }
        }
        return bArr;
    }
}
