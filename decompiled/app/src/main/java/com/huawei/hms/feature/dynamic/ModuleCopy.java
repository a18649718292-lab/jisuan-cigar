package com.huawei.hms.feature.dynamic;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.FileUtils;
import com.huawei.hms.common.util.Logger;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class ModuleCopy {
    private static final String a = "ModuleCopy";
    private static final int b = 2048;
    private static final int c = 0;
    private static final int d = 1;
    private static final String e = "module_uri_path";
    private static final String f = "loader_uri_path";
    private static final String g = "dynamic_modules";
    private static final String h = ".apk";
    private static final String i = "0";

    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                FileUtils.a(this.a);
            } catch (SecurityException unused) {
                Logger.w(ModuleCopy.a, "Delete file failed: SecurityException.");
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String[] a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public b(String[] strArr, int i, String str) {
            this.a = strArr;
            this.b = i;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (String str : this.a) {
                if (Integer.parseInt(str) < this.b) {
                    Logger.i(ModuleCopy.a, "Delete low version:" + this.b + " in modulePath.");
                    FileUtils.a(this.c + File.separator + str);
                }
            }
        }
    }

    private static int a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            Logger.i(a, "No version dirs in module path, need mkdir.");
            return 0;
        }
        int iMax = 0;
        for (String str : strArr) {
            iMax = Math.max(Integer.parseInt(str), iMax);
        }
        return iMax;
    }

    private static String a(Context context, Bundle bundle, int i2, Uri uri) {
        String str;
        String string;
        String strValueOf;
        StringBuilder sb;
        String[] list;
        int iA;
        if (i2 == 0) {
            str = com.huawei.hms.feature.dynamic.b.j;
            string = bundle.getString(com.huawei.hms.feature.dynamic.b.j);
            strValueOf = String.valueOf(bundle.getInt(com.huawei.hms.feature.dynamic.b.k));
            sb = new StringBuilder();
        } else {
            str = com.huawei.hms.feature.dynamic.b.p;
            string = bundle.getString(com.huawei.hms.feature.dynamic.b.p);
            strValueOf = String.valueOf(bundle.getInt(com.huawei.hms.feature.dynamic.b.q));
            sb = new StringBuilder();
        }
        sb.append(bundle.getString(str));
        sb.append(h);
        String string2 = sb.toString();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getProtectedPath(context));
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(g);
            sb2.append(str2);
            sb2.append(string);
            String string3 = sb2.toString();
            if (new File(string3).exists() && (iA = a((list = new File(string3).list()))) >= Integer.parseInt(strValueOf)) {
                clearLowVersionModule(iA, string3, list, a);
                return string3 + str2 + iA + str2 + string2;
            }
            return a(context, string3, uri, string2, strValueOf);
        } catch (IOException | IllegalArgumentException e2) {
            Logger.w(a, "request modulePath error: " + e2.getMessage());
            return null;
        }
    }

    private static String a(Context context, String str, Uri uri, String str2, String str3) throws Throwable {
        boolean zRenameTo;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str4 = File.separator;
        sb.append(str4);
        sb.append("0");
        String string = sb.toString();
        String str5 = string + str4 + str2;
        if (!FileUtils.b(string)) {
            Logger.e(a, "makeDirectory:tmpModuleFileDir return false.");
            return null;
        }
        a(context, uri, str5);
        if (!com.huawei.hms.feature.dynamic.f.d.b(context, str5)) {
            Logger.w(a, "The coped tmp module apk is invalid.");
            a(str5);
            return null;
        }
        String str6 = str + str4 + str3;
        String str7 = str6 + str4 + str2;
        if (!FileUtils.b(str6)) {
            Logger.w(a, "makeDirectory:finalModuleFileDir return false.");
            a(str5);
            return null;
        }
        try {
            zRenameTo = new File(str5).renameTo(new File(str7));
        } catch (SecurityException unused) {
            Logger.w(a, "rename SecurityException.");
            zRenameTo = false;
        }
        if (zRenameTo) {
            return str7;
        }
        Logger.w(a, "rename the apk file to the final path failed, should return null.");
        a(str5);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v9 */
    private static void a(Context context, Uri uri, String str) throws Throwable {
        IOException e2;
        FileNotFoundException e3;
        StringBuilder sb;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                context = context.getContentResolver().openInputStream(uri);
                try {
                    if (context == 0) {
                        Logger.w(a, "Get input stream failed: null.");
                        FileUtils.a((Closeable) context);
                        FileUtils.a((Closeable) null);
                        return;
                    }
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str));
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i2 = context.read(bArr);
                            if (i2 == -1) {
                                FileUtils.a((Closeable) context);
                                FileUtils.a(bufferedOutputStream2);
                                return;
                            }
                            bufferedOutputStream2.write(bArr, 0, i2);
                        }
                    } catch (FileNotFoundException e4) {
                        bufferedOutputStream = bufferedOutputStream2;
                        e3 = e4;
                        sb = new StringBuilder();
                        sb.append("FileNotFoundException:");
                        sb.append(e3.getMessage());
                        context = context;
                        Logger.e(a, sb.toString());
                        FileUtils.a((Closeable) context);
                        FileUtils.a(bufferedOutputStream);
                    } catch (IOException e5) {
                        bufferedOutputStream = bufferedOutputStream2;
                        e2 = e5;
                        sb = new StringBuilder();
                        sb.append("IOException ");
                        sb.append(e2.getMessage());
                        context = context;
                        Logger.e(a, sb.toString());
                        FileUtils.a((Closeable) context);
                        FileUtils.a(bufferedOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        FileUtils.a((Closeable) context);
                        FileUtils.a(bufferedOutputStream);
                        throw th;
                    }
                } catch (FileNotFoundException e6) {
                    e3 = e6;
                } catch (IOException e7) {
                    e2 = e7;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    FileUtils.a((Closeable) context);
                    FileUtils.a(bufferedOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e8) {
            e3 = e8;
            context = 0;
        } catch (IOException e9) {
            e2 = e9;
            context = 0;
        } catch (Throwable th4) {
            th = th4;
            context = 0;
        }
    }

    private static void a(Context context, Bundle bundle, int i2) {
        String string = bundle.getString(i2 == 0 ? e : f);
        Logger.i(a, "path:" + string);
        String strA = a(context, bundle, i2, Uri.parse(string));
        if (TextUtils.isEmpty(strA)) {
            Logger.w(a, "checkModulePath failed: null.");
        } else {
            bundle.putString(i2 == 0 ? com.huawei.hms.feature.dynamic.b.n : com.huawei.hms.feature.dynamic.b.r, strA);
        }
    }

    private static void a(String str) {
        c.a(1, "DeleteFile").execute(new a(str));
    }

    private static boolean a(Bundle bundle) {
        return TextUtils.equals(bundle.getString(com.huawei.hms.feature.dynamic.b.n), bundle.getString(com.huawei.hms.feature.dynamic.b.r));
    }

    public static void clearLowVersionModule(int i2, String str, String[] strArr, String str2) {
        c.a(1, str2).execute(new b(strArr, i2, str));
    }

    public static void copyModule(Context context, Bundle bundle) {
        if (context == null || bundle == null) {
            Logger.e(a, "The context or module info bundle is null.");
            return;
        }
        boolean zA = a(bundle);
        a(context, bundle, 0);
        if (zA) {
            bundle.putString(com.huawei.hms.feature.dynamic.b.r, bundle.getString(com.huawei.hms.feature.dynamic.b.n));
        } else {
            a(context, bundle, 1);
        }
    }

    public static String getProtectedPath(Context context) throws IOException, IllegalArgumentException {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext().getDataDir().getCanonicalPath();
        }
        String canonicalPath = context.getFilesDir().getCanonicalPath();
        int iLastIndexOf = canonicalPath.lastIndexOf(File.separator);
        return iLastIndexOf <= 0 ? canonicalPath : canonicalPath.substring(0, iLastIndexOf);
    }

    public static boolean isLocalModuleFile(Context context, String str) {
        if (context == null) {
            Logger.w(a, "context is null.");
            return false;
        }
        if (isPathInvalid(str)) {
            return false;
        }
        try {
            return new File(str).getCanonicalPath().startsWith(getProtectedPath(context) + File.separator + g);
        } catch (IOException | IllegalArgumentException unused) {
            return false;
        }
    }

    public static boolean isPathInvalid(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("..")) {
            return false;
        }
        Logger.e(a, "The path is invalid.");
        return true;
    }
}
