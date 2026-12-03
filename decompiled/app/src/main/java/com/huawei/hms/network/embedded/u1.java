package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class u1 {
    public static final String a = "HttpHeadersUtils";
    public static final TimeZone UTC = TimeZone.getTimeZone("GMT");
    public static final ThreadLocal<DateFormat> b = new a();
    public static final ThreadLocal<DateFormat> c = new b();

    public class a extends ThreadLocal<DateFormat> {
        @Override // java.lang.ThreadLocal
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(u1.UTC);
            return simpleDateFormat;
        }
    }

    public class b extends ThreadLocal<DateFormat> {
        @Override // java.lang.ThreadLocal
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    }

    public static Date parse(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        DateFormat dateFormat = b.get();
        if (dateFormat == null) {
            Logger.w(a, "dateFormat == null");
            return null;
        }
        Date date = dateFormat.parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return date;
        }
        return null;
    }

    public static String parseCurrentUTCTime() {
        return c.get().format(new Date());
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000b A[PHI: r0
  0x000b: PHI (r0v2 long) = (r0v0 long), (r0v1 long) binds: [B:4:0x0009, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    public static int parseSeconds(String str, int i) {
        try {
            long j = Long.parseLong(str);
            long j2 = 2147483647L;
            if (j > 2147483647L) {
                j = j2;
            } else {
                j2 = 0;
                if (j < 0) {
                    j = j2;
                }
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int skipUntil(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int skipWhitespace(String str, int i) {
        for (int i2 = i; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i2;
            }
        }
        return i;
    }

    public static int stringToInteger(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            Logger.w(a, "String to Integer catch NumberFormatException.", e);
            return i;
        }
    }

    public static long stringToLong(String str, long j) {
        if (str == null) {
            return j;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            Logger.w(a, "String to Long catch NumberFormatException.", e);
            return j;
        }
    }
}
