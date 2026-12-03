package com.huawei.hms.feature.dynamic;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.ExtractNativeUtils;
import com.huawei.hms.common.util.FileUtils;
import com.huawei.hms.common.util.Logger;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class AssetLoadManager {
    private static final String a = "AssetLoadManager";
    private static final String b = "dynamic_modules";
    private static final String c = ".apk";
    private static final String d = "com.huawei.hms.feature.dynamic.descriptors.";
    private static final String e = ".AssetModuleDescriptor";

    private static int a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.e(a, "Invalid context or moduleName.");
            return 0;
        }
        try {
            return context.getClassLoader().loadClass(d + str + e).getDeclaredField("MODULE_VERSION").getInt(null);
        } catch (ClassNotFoundException unused) {
            Logger.w(a, "Cannot get the class of module descriptor for " + str);
            return 0;
        } catch (Exception e2) {
            Logger.w(a, "Get local asset module info failed.", e2);
            return 0;
        }
    }

    private static Bundle a(Context context, File file, String str) {
        String[] list = file.list();
        if (list == null || list.length == 0) {
            Logger.w(a, "No version in module path.");
            return new Bundle();
        }
        int iMax = 0;
        for (String str2 : list) {
            iMax = Math.max(Integer.parseInt(str2), iMax);
        }
        if (iMax == 0) {
            Logger.w(a, "Cannot get module version path.");
            return new Bundle();
        }
        try {
            String canonicalPath = file.getCanonicalPath();
            ModuleCopy.clearLowVersionModule(iMax, canonicalPath, list, a);
            if (a(context, str) > iMax) {
                Logger.i(a, "There is a higher loader version in assets.");
                return new Bundle();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(canonicalPath);
            String str3 = File.separator;
            sb.append(str3);
            sb.append(iMax);
            sb.append(str3);
            sb.append(str);
            sb.append(c);
            String string = sb.toString();
            if (!new File(string).exists()) {
                Logger.w(a, "Cannot find module apk in asset decompressed path.");
                return new Bundle();
            }
            Bundle bundle = new Bundle();
            bundle.putString(b.j, str);
            bundle.putString(b.n, string);
            bundle.putInt(b.m, iMax);
            Logger.i(a, "Get module info from decompressed asset path success: ModuleName:" + str + ", ModuleVersion:" + iMax + ", ModulePath:" + string);
            return bundle;
        } catch (IOException e2) {
            Logger.w(a, "request modulePath error: " + e2.getMessage());
            return new Bundle();
        }
    }

    private static String a(Context context, String str, int i, String str2) throws Throwable {
        InputStream inputStreamOpen;
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            AssetManager assets = context.getAssets();
            StringBuilder sb = new StringBuilder(b);
            String str3 = File.separator;
            sb.append(str3);
            sb.append(str);
            sb.append(str3);
            sb.append(str2);
            inputStreamOpen = assets.open(sb.toString());
            try {
                bufferedInputStream = new BufferedInputStream(inputStreamOpen);
                try {
                    String str4 = ModuleCopy.getProtectedPath(context) + str3 + b + str3 + str + str3 + i;
                    if (!new File(str4).exists() && !new File(str4).mkdirs()) {
                        Logger.w(a, "mkdirs local loaderPath failed.");
                        FileUtils.a(bufferedInputStream);
                        FileUtils.a((Closeable) null);
                        FileUtils.a(inputStreamOpen);
                        return null;
                    }
                    String str5 = str4 + str3 + str + c;
                    fileOutputStream = new FileOutputStream(str5);
                    try {
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = bufferedInputStream.read(bArr, 0, 4096);
                                if (i2 == -1) {
                                    Logger.i(a, "Decompress module:" + str + " from assets success.");
                                    FileUtils.a(bufferedInputStream);
                                    FileUtils.a(fileOutputStream);
                                    FileUtils.a(inputStreamOpen);
                                    return str5;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                                th = th;
                                fileOutputStream2 = fileOutputStream;
                                FileUtils.a(bufferedInputStream);
                                FileUtils.a(fileOutputStream2);
                                FileUtils.a(inputStreamOpen);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            Logger.w(a, "Cannot find module:" + str + " in assets.", e);
                            FileUtils.a(bufferedInputStream);
                            FileUtils.a(fileOutputStream);
                            FileUtils.a(inputStreamOpen);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream2 = fileOutputStream;
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
                bufferedInputStream = null;
                Logger.w(a, "Cannot find module:" + str + " in assets.", e);
                FileUtils.a(bufferedInputStream);
                FileUtils.a(fileOutputStream);
                FileUtils.a(inputStreamOpen);
                return null;
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            inputStreamOpen = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpen = null;
        }
    }

    private static Bundle b(Context context, String str) throws Throwable {
        try {
            String[] list = context.getAssets().list(b + File.separator + str);
            if (list != null && list.length != 0) {
                String str2 = list[0];
                int iA = a(context, str);
                String strA = a(context, str, iA, str2);
                if (!TextUtils.isEmpty(strA) && new File(strA).exists()) {
                    if (ExtractNativeUtils.a(context, strA) && ExtractNativeUtils.a(new File(strA), FileUtils.c(strA)) != 0) {
                        Logger.w(a, "Extract native to current dir failed.");
                        return new Bundle();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString(b.j, str);
                    bundle.putString(b.n, strA);
                    bundle.putInt(b.m, iA);
                    Logger.i(a, "Get dynamic module info from asset success: ModuleName:" + str + ", ModuleVersion:" + iA + ", ModulePath:" + strA);
                    return bundle;
                }
                Logger.w(a, "Decompress module from assets failed.");
                return new Bundle();
            }
            Logger.w(a, "No module apk in asset path.");
            return new Bundle();
        } catch (Exception e2) {
            Logger.i(a, "getModuleFromAsset failed.", e2);
            return new Bundle();
        }
    }

    public static Bundle getAssetModuleInfo(Context context, String str) throws Throwable {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.w(a, "The context or moduleName is null.");
            return new Bundle();
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(ModuleCopy.getProtectedPath(context));
            String str2 = File.separator;
            sb.append(str2);
            sb.append(b);
            sb.append(str2);
            sb.append(str);
            File file = new File(sb.toString());
            if (file.exists()) {
                Bundle bundleA = a(context, file, str);
                if (bundleA.getInt(b.m) > 0) {
                    Logger.i(a, "Successfully get module info from decompressed asset path.");
                    return bundleA;
                }
            }
            Bundle bundleB = b(context, str);
            if (bundleB.getInt(b.m) > 0) {
                Logger.i(a, "Successfully get module info from asset.");
                return bundleB;
            }
        } catch (Exception e2) {
            Logger.i(a, "getDataModuleInfo failed.", e2);
        }
        return new Bundle();
    }
}
