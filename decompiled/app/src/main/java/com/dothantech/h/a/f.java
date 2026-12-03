package com.dothantech.h.a;

import com.google.zxing.common.StringUtils;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final Charset c;
    private static final Charset b = Charset.defaultCharset();
    public static final Charset a = Charset.forName(StringUtils.SHIFT_JIS);

    static {
        try {
            Charset.forName(StringUtils.GB2312);
        } catch (UnsupportedCharsetException unused) {
        }
        Charset charsetForName = Charset.forName("EUC_JP");
        c = charsetForName;
        Charset charset = a;
        Charset charset2 = b;
        if (charset.equals(charset2)) {
            return;
        }
        charsetForName.equals(charset2);
    }
}
