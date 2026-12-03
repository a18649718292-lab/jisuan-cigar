package com.finogeeks.lib.applet.utils;

import android.graphics.Color;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ColorUtil {
    private ColorUtil() {
    }

    public static int calculateColor(int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        float f = 1.0f - (i2 / 255.0f);
        return ((int) (((double) ((i & 255) * f)) + 0.5d)) | (((int) (((double) (((i >> 16) & 255) * f)) + 0.5d)) << 16) | (-16777216) | (((int) (((double) (((i >> 8) & 255) * f)) + 0.5d)) << 8);
    }

    public static int composeColor(int i, int i2) {
        float fAlpha = Color.alpha(i) / 255.0f;
        float f = 1.0f - fAlpha;
        return (((int) (((double) (Color.blue(i) * fAlpha)) + 0.5d)) + ((int) (((double) (Color.blue(i2) * f)) + 0.5d))) | ((((int) (((double) (Color.red(i) * fAlpha)) + 0.5d)) + ((int) (((double) (Color.red(i2) * f)) + 0.5d))) << 16) | (-16777216) | ((((int) (((double) (Color.green(i) * fAlpha)) + 0.5d)) + ((int) (((double) (Color.green(i2) * f)) + 0.5d))) << 8);
    }

    public static boolean isLightColor(int i) {
        return 1.0d - ((((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d)) / 255.0d) < 0.5d;
    }

    public static int parseColor(String str) {
        return parseColor(str, 0);
    }

    private static int parseRGB(String str, int i) {
        if (TextUtils.isEmpty(str) || !str.startsWith("#")) {
            return i;
        }
        String strSubstring = str.substring(1);
        if (!strSubstring.matches("[0-9A-Fa-f]+")) {
            return i;
        }
        if (strSubstring.length() == 3 || strSubstring.length() == 4) {
            StringBuilder sb = new StringBuilder("#");
            for (int i2 = 0; i2 < 3; i2++) {
                sb.append(strSubstring.charAt(i2));
                sb.append(strSubstring.charAt(i2));
            }
            return Color.parseColor(sb.toString());
        }
        if (strSubstring.length() == 6) {
            return Color.parseColor(str);
        }
        if (strSubstring.length() != 8) {
            return i;
        }
        return Color.parseColor("#" + strSubstring.substring(0, 6));
    }

    public static int parseRGBA(String str) {
        return parseRGBA(str, 0);
    }

    public static int parseRGBSafely(String str) {
        return parseRGBSafely(str, 0);
    }

    public static int rgba2argb(int i) {
        return (i << 24) | (i >> 8);
    }

    public static int parseColor(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        if (str.charAt(0) == '#' && str.length() == 4) {
            char cCharAt = str.charAt(1);
            char cCharAt2 = str.charAt(2);
            char cCharAt3 = str.charAt(3);
            return Color.parseColor("#" + cCharAt + cCharAt + cCharAt2 + cCharAt2 + cCharAt3 + cCharAt3);
        }
        if (str.charAt(0) != '#' || str.length() != 5) {
            try {
                return Color.parseColor(str);
            } catch (Exception unused) {
                return i;
            }
        }
        char cCharAt4 = str.charAt(1);
        char cCharAt5 = str.charAt(2);
        char cCharAt6 = str.charAt(3);
        char cCharAt7 = str.charAt(4);
        return Color.parseColor("#" + cCharAt4 + cCharAt4 + cCharAt5 + cCharAt5 + cCharAt6 + cCharAt6 + cCharAt7 + cCharAt7);
    }

    public static int parseRGBA(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        if (str.charAt(0) == '#' && str.length() == 4) {
            char cCharAt = str.charAt(1);
            char cCharAt2 = str.charAt(2);
            char cCharAt3 = str.charAt(3);
            return Color.parseColor("#" + cCharAt + cCharAt + cCharAt2 + cCharAt2 + cCharAt3 + cCharAt3);
        }
        if (str.charAt(0) != '#' || str.length() != 5) {
            if (str.charAt(0) != '#' || str.length() != 9) {
                try {
                    return Color.parseColor(str);
                } catch (Exception unused) {
                    return i;
                }
            }
            return Color.parseColor(str.charAt(0) + str.substring(7, 9) + str.substring(1, 7));
        }
        char cCharAt4 = str.charAt(1);
        char cCharAt5 = str.charAt(2);
        char cCharAt6 = str.charAt(3);
        char cCharAt7 = str.charAt(4);
        return Color.parseColor("#" + cCharAt7 + cCharAt7 + cCharAt4 + cCharAt4 + cCharAt5 + cCharAt5 + cCharAt6 + cCharAt6);
    }

    private static int parseRGBSafely(String str, int i) {
        try {
            return parseRGB(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }
}
