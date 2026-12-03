package com.dothantech.common;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DzAssets.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    private static w a = w.a("DzCommon");

    public static String a(String str, int i) {
        return a((Context) null, str, 5601);
    }

    private static String a(Context context, String str, int i) {
        Context contextB;
        String str2;
        String absolutePath;
        if (TextUtils.isEmpty(str) || (contextB = a.b()) == null) {
            return null;
        }
        if (i == 0) {
            str2 = "assets";
        } else if (i == 5601) {
            str2 = "fonts";
            i = 0;
        } else {
            str2 = "assets_pub";
        }
        synchronized (h.class) {
            try {
                absolutePath = contextB.getDir(str2, i).getAbsolutePath();
            } catch (Exception unused) {
                return null;
            }
        }
        return a(contextB, str, p.a(absolutePath) + str);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    private static String a(Context context, String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        ?? r1 = 0;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (r.c(str2)) {
            return str2;
        }
        if (context == null && (context = a.b()) == null) {
            return null;
        }
        String str3 = str2 + ".tmp";
        try {
            try {
                inputStreamOpen = context.getAssets().open(str);
                try {
                    if (r.a(inputStreamOpen, str3)) {
                        new File(str3).renameTo(new File(str2));
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        return str2;
                    }
                    r.d(str3);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    return null;
                } catch (IOException e3) {
                    e = e3;
                    a.c("DzAssets.getClonedFile(%s) failed for %s", str, e.toString());
                    r.d(str3);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r1 = context;
                if (r1 != 0) {
                    try {
                        r1.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }
}
