package com.dothantech.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: DzResource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static TypedValue a = new TypedValue();

    public static String a(int i) {
        return a(com.dothantech.common.a.l(), i);
    }

    private static String a(Locale locale, int i) {
        Resources resources;
        Configuration configuration;
        if (i == 0) {
            return null;
        }
        synchronized (a) {
            try {
                Context contextB = com.dothantech.common.a.b();
                if (contextB == null) {
                    resources = null;
                } else {
                    resources = contextB.getResources();
                    if (resources != null && (configuration = resources.getConfiguration()) != null && !Objects.equals(configuration.locale, locale)) {
                        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                        configuration.locale = locale;
                        resources.updateConfiguration(configuration, displayMetrics);
                    }
                }
                resources.getValue(i, a, true);
                if (a.type != 3) {
                    return null;
                }
                if (a.string == null) {
                    return null;
                }
                return a.string.toString();
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static String a(int i, Object... objArr) {
        String strB = b(i, objArr);
        return TextUtils.isEmpty(strB) ? strB : strB.replace("\\r", "\r").replace("\\n", "\n").replace("\\t", "\t");
    }

    private static String b(int i, Object... objArr) {
        try {
            String strA = a(com.dothantech.common.a.l(), i);
            if (strA == null) {
                return null;
            }
            return String.format(strA, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
