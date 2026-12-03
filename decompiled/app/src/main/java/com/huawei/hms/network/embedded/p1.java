package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.Headers;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class p1 {
    public static final int m = -1;
    public static final boolean n = false;
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public p1(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8) {
        this.a = z;
        this.b = z2;
        this.e = z3;
        this.c = i;
        this.d = i2;
        this.f = z4;
        this.k = z7;
        this.g = z5;
        this.h = i3;
        this.i = i4;
        this.l = z8;
        this.j = z6;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x014a  */
    public static p1 parse(Headers headers) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        String strTrim;
        int iSkipUntil;
        String str = headers.get("Pragma");
        boolean z10 = !TextUtils.isEmpty(str) && str.trim().toLowerCase(Locale.ROOT).equals("no-cache");
        String str2 = headers.get("Cache-Control");
        if (TextUtils.isEmpty(str2)) {
            z = z10;
            z2 = false;
            i = -1;
            i2 = -1;
            z3 = false;
            z4 = false;
            z5 = false;
            i3 = -1;
            i4 = -1;
            z6 = false;
            z7 = false;
            z8 = false;
        } else {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int seconds = -1;
            int seconds2 = -1;
            int seconds3 = -1;
            int seconds4 = -1;
            for (int i5 = 0; i5 < lowerCase.length(); i5 = iSkipUntil) {
                int iSkipUntil2 = u1.skipUntil(lowerCase, i5, "=,;");
                String strTrim2 = StringUtils.substring(lowerCase, i5, iSkipUntil2).trim();
                if (iSkipUntil2 != lowerCase.length()) {
                    z9 = z10;
                    if (lowerCase.charAt(iSkipUntil2) != ',' && lowerCase.charAt(iSkipUntil2) != ';') {
                        int iSkipWhitespace = u1.skipWhitespace(lowerCase, iSkipUntil2 + 1);
                        if (iSkipWhitespace >= lowerCase.length() || lowerCase.charAt(iSkipWhitespace) != '\"') {
                            iSkipUntil = u1.skipUntil(lowerCase, iSkipWhitespace, ",;");
                            strTrim = StringUtils.substring(lowerCase, iSkipWhitespace, iSkipUntil).trim();
                        } else {
                            int i6 = iSkipWhitespace + 1;
                            int iSkipUntil3 = u1.skipUntil(lowerCase, i6, "\"");
                            strTrim = StringUtils.substring(lowerCase, i6, iSkipUntil3);
                            iSkipUntil = iSkipUntil3 + 1;
                        }
                    }
                    if ("no-cache".equals(strTrim2)) {
                        z10 = true;
                    } else if ("no-store".equals(strTrim2)) {
                        z10 = z9;
                        z11 = true;
                    } else {
                        if ("max-age".equals(strTrim2)) {
                            seconds = u1.parseSeconds(strTrim, -1);
                        } else if ("s-maxage".equals(strTrim2)) {
                            seconds2 = u1.parseSeconds(strTrim, -1);
                        } else {
                            if ("private".equals(strTrim2)) {
                                z10 = z9;
                                z12 = true;
                            } else if ("public".equals(strTrim2)) {
                                z10 = z9;
                                z13 = true;
                            } else if ("must-revalidate".equals(strTrim2)) {
                                z10 = z9;
                                z14 = true;
                            } else if ("max-stale".equals(strTrim2)) {
                                seconds3 = u1.parseSeconds(strTrim, Integer.MAX_VALUE);
                                z10 = z9;
                            } else if ("min-fresh".equals(strTrim2)) {
                                seconds4 = u1.parseSeconds(strTrim, -1);
                            } else if ("only-if-cached".equals(strTrim2)) {
                                z10 = z9;
                                z15 = true;
                            } else if ("no-transform".equals(strTrim2)) {
                                z10 = z9;
                                z16 = true;
                            } else if ("immutable".equals(strTrim2)) {
                                z10 = z9;
                                z17 = true;
                            }
                        }
                        z10 = z9;
                    }
                } else {
                    z9 = z10;
                }
                strTrim = null;
                iSkipUntil = iSkipUntil2 + 1;
                if ("no-cache".equals(strTrim2)) {
                    z10 = true;
                } else if ("no-store".equals(strTrim2)) {
                    z10 = z9;
                    z11 = true;
                } else {
                    if ("max-age".equals(strTrim2)) {
                        seconds = u1.parseSeconds(strTrim, -1);
                    } else if ("s-maxage".equals(strTrim2)) {
                        seconds2 = u1.parseSeconds(strTrim, -1);
                    } else {
                        if ("private".equals(strTrim2)) {
                            z10 = z9;
                            z12 = true;
                        } else if ("public".equals(strTrim2)) {
                            z10 = z9;
                            z13 = true;
                        } else if ("must-revalidate".equals(strTrim2)) {
                            z10 = z9;
                            z14 = true;
                        } else if ("max-stale".equals(strTrim2)) {
                            seconds3 = u1.parseSeconds(strTrim, Integer.MAX_VALUE);
                            z10 = z9;
                        } else if ("min-fresh".equals(strTrim2)) {
                            seconds4 = u1.parseSeconds(strTrim, -1);
                        } else if ("only-if-cached".equals(strTrim2)) {
                            z10 = z9;
                            z15 = true;
                        } else if ("no-transform".equals(strTrim2)) {
                            z10 = z9;
                            z16 = true;
                        } else if ("immutable".equals(strTrim2)) {
                            z10 = z9;
                            z17 = true;
                        }
                    }
                    z10 = z9;
                }
            }
            z2 = z11;
            z3 = z12;
            z4 = z13;
            z5 = z14;
            z6 = z15;
            z7 = z16;
            z8 = z17;
            i = seconds;
            i2 = seconds2;
            i3 = seconds3;
            i4 = seconds4;
            z = z10;
        }
        return new p1(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8);
    }

    public boolean immutable() {
        return this.l;
    }

    public boolean isPrivate() {
        return this.e;
    }

    public boolean isPublic() {
        return this.f;
    }

    public int maxAgeSeconds() {
        return this.c;
    }

    public int maxStaleSeconds() {
        return this.h;
    }

    public int minFreshSeconds() {
        return this.i;
    }

    public boolean mustRevalidate() {
        return this.g;
    }

    public boolean noCache() {
        return this.a;
    }

    public boolean noStore() {
        return this.b;
    }

    public boolean noTransform() {
        return this.k;
    }

    public boolean onlyIfCached() {
        return this.j;
    }

    public int sMaxAgeSeconds() {
        return this.d;
    }
}
