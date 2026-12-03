package com.dothantech.h.a;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ECIEncoderSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static final List<CharsetEncoder> a = new ArrayList();
    private static /* synthetic */ boolean d = true;
    private final CharsetEncoder[] b;
    private final int c;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i = 0; i < 20; i++) {
            String str = strArr[i];
            if (c.a(str) != null) {
                try {
                    a.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    public d(String str, Charset charset, int i) {
        int i2;
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        boolean z2 = charset != null && charset.name().startsWith("UTF");
        for (int i3 = 0; i3 < str.length(); i3++) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                CharsetEncoder charsetEncoder = (CharsetEncoder) it.next();
                char cCharAt = str.charAt(i3);
                if (cCharAt == i || charsetEncoder.canEncode(cCharAt)) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                for (CharsetEncoder charsetEncoder2 : a) {
                    if (charsetEncoder2.canEncode(str.charAt(i3))) {
                        arrayList.add(charsetEncoder2);
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                z2 = true;
            }
        }
        if (arrayList.size() != 1 || z2) {
            this.b = new CharsetEncoder[arrayList.size() + 2];
            Iterator it2 = arrayList.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                this.b[i4] = (CharsetEncoder) it2.next();
                i4++;
            }
            this.b[i4] = StandardCharsets.UTF_8.newEncoder();
            this.b[i4 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        } else {
            this.b = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        }
        if (charset == null) {
            i2 = -1;
            break;
        }
        i2 = 0;
        while (true) {
            CharsetEncoder[] charsetEncoderArr = this.b;
            if (i2 >= charsetEncoderArr.length) {
                i2 = -1;
                break;
            } else if (charsetEncoderArr[i2] != null && charset.name().equals(this.b[i2].charset().name())) {
                break;
            } else {
                i2++;
            }
        }
        this.c = i2;
        if (!d && !this.b[0].charset().equals(StandardCharsets.ISO_8859_1)) {
            throw new AssertionError();
        }
    }

    public final int a() {
        return this.b.length;
    }

    public final Charset a(int i) {
        if (!d && i >= this.b.length) {
            throw new AssertionError();
        }
        return this.b[i].charset();
    }

    public final int b(int i) {
        return c.a(this.b[i].charset()).a();
    }

    public final int b() {
        return this.c;
    }

    public final boolean a(char c, int i) {
        if (!d && i >= this.b.length) {
            throw new AssertionError();
        }
        CharsetEncoder charsetEncoder = this.b[i];
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        return charsetEncoder.canEncode(sb.toString());
    }

    public final byte[] b(char c, int i) {
        boolean z = d;
        if (!z && i >= this.b.length) {
            throw new AssertionError();
        }
        CharsetEncoder charsetEncoder = this.b[i];
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            if (!charsetEncoder.canEncode(sb.toString())) {
                throw new AssertionError();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c);
        return sb2.toString().getBytes(charsetEncoder.charset());
    }

    public final byte[] a(String str, int i) {
        if (!d && i >= this.b.length) {
            throw new AssertionError();
        }
        return str.getBytes(this.b[i].charset());
    }
}
