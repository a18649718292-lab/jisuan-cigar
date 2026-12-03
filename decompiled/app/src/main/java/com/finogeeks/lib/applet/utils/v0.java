package com.finogeeks.lib.applet.utils;

import android.webkit.URLUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: QRCodeUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 {
    public static final v0 c = new v0();
    private static final Regex a = new Regex("[一-龥]");
    private static final Charset b = Charset.forName("GBK");

    private v0() {
    }

    public final QRScanResult a(String str) {
        QRScanResult qRScanResult = new QRScanResult(str, null, 2, null);
        String result = qRScanResult.getResult();
        if (result == null || result.length() == 0 || URLUtil.isNetworkUrl(qRScanResult.getResult()) || b(qRScanResult.getResult())) {
            return qRScanResult;
        }
        try {
            String result2 = qRScanResult.getResult();
            Charset charset = StandardCharsets.ISO_8859_1;
            Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.ISO_8859_1");
            if (result2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = result2.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            Charset CHARSET_GBK = b;
            Intrinsics.checkExpressionValueIsNotNull(CHARSET_GBK, "CHARSET_GBK");
            String str2 = new String(bytes, CHARSET_GBK);
            if (b(str2)) {
                String result3 = qRScanResult.getResult();
                Charset charset2 = StandardCharsets.ISO_8859_1;
                Intrinsics.checkExpressionValueIsNotNull(charset2, "StandardCharsets.ISO_8859_1");
                Intrinsics.checkExpressionValueIsNotNull(CHARSET_GBK, "CHARSET_GBK");
                if (a(result3, str2, charset2, CHARSET_GBK)) {
                    Intrinsics.checkExpressionValueIsNotNull(CHARSET_GBK, "CHARSET_GBK");
                    return new QRScanResult(str2, CHARSET_GBK);
                }
            }
            return qRScanResult;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean b(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a.containsMatchIn(str);
    }

    private final boolean a(String str, String str2, Charset charset, Charset charset2) {
        try {
            if (str2 != null) {
                byte[] bytes = str2.getBytes(charset2);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                return Intrinsics.areEqual(str, new String(bytes, charset));
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
