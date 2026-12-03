package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.text.TextUtils;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.model.FinAppUnzippedInfo;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: StorageUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class c1 {
    public static String a = "/app.ftpkg";

    public static String a() {
        String productIdentification;
        if (FinAppEnv.INSTANCE.isAppletProcess()) {
            productIdentification = FinAppEnv.INSTANCE.getFinAppConfig().getProductIdentification();
        } else {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            productIdentification = finAppConfig != null ? finAppConfig.getProductIdentification() : "";
        }
        return !TextUtils.isEmpty(productIdentification) ? productIdentification : "finapplet";
    }

    public static String b() {
        return "finUnZippedFrameworkInfo";
    }

    public static String b(Context context) {
        return g(context) + "j2v8So" + File.separator;
    }

    public static String c(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + File.separator + a() + File.separator;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String d(Context context, String str) {
        return b(context) + str + File.separator + "libj2v8.so";
    }

    public static File e(Context context, String str) {
        File file = new File(f(context, str));
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    public static String f(Context context, String str) {
        return b(context, str) + "framework" + File.separator;
    }

    public static String g(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + File.separator + "j2v8" + File.separator;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String h(Context context, String str) {
        return i(context, str) + File.separator;
    }

    public static String i(Context context, String str) {
        return c(context, str) + "js" + File.separator;
    }

    public static boolean j(Context context) {
        return new File(d(context, n.a())).exists();
    }

    public static String k(Context context, String str, String str2) {
        return i(context, str) + "environment-" + str2 + File.separator;
    }

    public static boolean l(Context context, String str) {
        return new File(d(context, str)).exists();
    }

    public static String m(Context context, String str, String str2) {
        return (k(context, str, str2) + "framework") + File.separator + "streamload_downloading.ftpkg";
    }

    public static File n(Context context, String str, String str2) {
        File file = new File(k(context, str, str2), "framework" + File.separator + "streamload.ftpkg");
        if (!file.exists()) {
            try {
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
            } catch (Throwable th) {
                FLog.e("StorageUtil", "getStreamLoadFrameworkFile failed", th);
            }
        }
        return file;
    }

    public static File o(Context context, String str, String str2) {
        return new File(c(context, str, str2), b());
    }

    public static boolean p(Context context, String str, String str2) {
        return o(context, str, str2).exists();
    }

    public static List<File> q(Context context, String str, String str2) {
        File[] fileArrListFiles = new File(i(context, str)).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (!file.getAbsolutePath().endsWith("/app")) {
                file = new File(file, "app");
            }
            arrayList.add(new File(new File(file, str2), "temp"));
        }
        return arrayList;
    }

    public static String b(Context context, String str) {
        return c(context, str) + "archives" + File.separator;
    }

    public static File d(Context context, String str, String str2) {
        return new File(g(context, str, str2), "game-adapt.js");
    }

    public static File f(Context context, String str, String str2) {
        return new File(g(context, str, str2), "game-service.js");
    }

    public static File h(Context context, String str, String str2) {
        return new File(g(context, str, str2), "service.html");
    }

    public static File i(Context context, String str, String str2) {
        return new File(g(context, str, str2), "service.js");
    }

    public static String k(Context context, String str) {
        return c(context, str) + "framework.info";
    }

    public static File b(Context context, String str, String str2) {
        File file = new File(a(context, str), str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File d(Context context, FinAppInfo finAppInfo, Package r4) {
        if (r4 == null) {
            return null;
        }
        return new File(b(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion(), finAppInfo.getAppId()), a(r4, false));
    }

    public static boolean f(Context context, FinAppInfo finAppInfo, Package r4) {
        File fileB = b(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion(), finAppInfo.getAppId(), r4);
        return fileB != null && fileB.exists();
    }

    public static File e(Context context, String str, String str2) {
        return new File(g(context, str, str2), "game-frame.html");
    }

    public static File h(Context context) {
        return new File(i(context), "tbs_core_download_cache_info.json");
    }

    public static File i(Context context) {
        File file = new File(c(context), "tbs");
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    public static File j(Context context, String str) {
        return new File(k(context, str));
    }

    public static File l(Context context, String str, String str2) {
        File file = new File(g(context, str), str2);
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    public static String c(Context context, String str) {
        return c(context) + str + File.separator;
    }

    public static boolean e(Context context, FinAppInfo finAppInfo, Package r2) {
        File fileD = d(context, finAppInfo, r2);
        return fileD != null && fileD.exists();
    }

    public static File g(Context context, String str, String str2) {
        return new File(c(context, str, str2), "script");
    }

    public static String j(Context context, String str, String str2) {
        return k(context, str, str2) + "app" + File.separator;
    }

    public static File c(Context context, FinAppInfo finAppInfo, Package r3) {
        File fileA = a(context, finAppInfo);
        String filename = r3.getFilename();
        if (filename == null || filename.trim().isEmpty()) {
            filename = r3.getName() + ".zip";
        }
        return new File(fileA, filename);
    }

    public static String b(Context context, FinAppInfo finAppInfo) {
        return a(context, finAppInfo).getAbsolutePath() + File.separator;
    }

    public static String e(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "applet_trace" + File.separator;
    }

    public static String g(Context context, String str) {
        return h(context, str) + "app" + File.separator;
    }

    public static File b(Context context, FinAppInfo finAppInfo, Package r2) {
        return new File(a(context, finAppInfo), r2.getName() + ".ftpkg.z");
    }

    public static String a(Context context) {
        return g(context) + "j2v8download" + File.separator;
    }

    private static File a(Context context, String str) {
        File file = new File(b(context, str) + "app" + File.separator);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static String b(Context context, String str, String str2, String str3, String str4, String str5) {
        return a(context, str, str2, str3, str4, str5).getAbsolutePath() + File.separator;
    }

    public static String b(Context context, String str, String str2, Integer num, Boolean bool) {
        String str3;
        String str4 = bool.booleanValue() ? ".ftpkg.z" : ".zip";
        if (num == null) {
            str3 = "framework-" + str2 + str4;
        } else {
            str3 = "framework-" + str2 + com.huawei.hms.network.ai.a0.n + Math.max(num.intValue(), 0) + str4;
        }
        return b(context, str) + "framework" + File.separator + str3;
    }

    public static File c(Context context, String str, String str2) {
        File file = new File(k(context, str, str2), "framework");
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    public static String f(Context context) {
        return c(context) + "imageloader" + File.separator;
    }

    public static File d(Context context) {
        File file = new File(c(context), "temp");
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    public static File a(Context context, FinAppInfo finAppInfo) {
        return a(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getAppId(), finAppInfo.getAppType(), finAppInfo.getAppVersion(), finAppInfo.getMd5());
    }

    public static File c(Context context, String str, String str2, String str3) {
        return new File(b(context, str, str2, str3).getAbsolutePath() + File.separator + "whole" + a);
    }

    public static FinAppUnzippedInfo d(Context context, String str, String str2, String str3) {
        File file = new File(a(context, str, str2, str3), "finAppUnZippedInfo.json");
        if (!file.exists()) {
            return null;
        }
        String text = FilesKt.readText(file, Charsets.UTF_8);
        if (TextUtils.isEmpty(text)) {
            return null;
        }
        try {
            return (FinAppUnzippedInfo) CommonKt.getGSon().fromJson(text, FinAppUnzippedInfo.class);
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static File a(Context context, String str, String str2, String str3, String str4, String str5) {
        File file = new File(new File(new File(new File(a(context, str), str2), str3), str4), str5);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File b(Context context, String str, String str2, String str3) {
        File file = new File(a(context, str, str2, str3), com.huawei.hms.network.embedded.c0.j);
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    public static File b(Context context, String str, String str2, String str3, String str4) {
        File file = new File(a(context, str, str2, str3), com.huawei.hms.network.embedded.c0.j);
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return new File(file.getAbsolutePath() + File.separator + str4 + a);
    }

    public static File a(Context context, String str, String str2, Integer num, Boolean bool) {
        File file = new File(b(context, str, str2, num, bool));
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return file;
    }

    public static File a(Context context, String str, String str2, String str3) {
        File file = new File(j(context, str, str2), str3);
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    private static File b(Context context, String str, String str2, String str3, Package r4) {
        if (r4 == null) {
            return null;
        }
        return new File(b(context, str, str2, str3), a(r4, true));
    }

    public static String a(Package r3, boolean z) {
        String str = Boolean.TRUE.equals(r3.getIndependent()) ? ".independent" : "";
        String fileMd5 = r3.getFileMd5();
        if (z) {
            fileMd5 = r3.getFtpkgSha256();
        }
        return "finUnZippedPackInfo" + str + "." + r3.getName() + "." + fileMd5;
    }

    public static Boolean a(Context context, FinAppInfo finAppInfo, Package r4) {
        return a(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion(), finAppInfo.getAppId(), r4);
    }

    public static Boolean a(Context context, String str, String str2, String str3, Package r4) {
        try {
            return Boolean.valueOf(b(context, str, str2, str3, r4).createNewFile());
        } catch (IOException unused) {
            return false;
        }
    }

    public static void a(Context context, String str, String str2) {
        Iterator<File> it = q(context, str, str2).iterator();
        while (it.hasNext()) {
            s.b(it.next().getAbsolutePath());
        }
    }

    public static void a(Context context, String str, String str2, String str3, FinAppUnzippedInfo finAppUnzippedInfo) {
        try {
            FilesKt.writeText(new File(a(context, str, str2, str3), "finAppUnZippedInfo.json"), CommonKt.getGSon().toJson(finAppUnzippedInfo), Charsets.UTF_8);
        } catch (Exception e) {
            FLog.e("StorageUtil", "writeFinAppUnzippedInfoToFile failed", e);
        }
    }

    public static String a(Context context, String str, String str2, String str3, boolean z) {
        String str4 = (context.getFilesDir().getAbsolutePath() + File.separator + "applet_trace" + File.separator + str + File.separator + str2 + File.separator) + (TextUtils.isEmpty(str3) ? "finapplet_default_user" : b0.a(str3)) + File.separator;
        if (z) {
            File file = new File(str4);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return str4;
    }

    public static String a(Context context, String str, String str2, String str3, String str4) {
        return a(context, str, str2, str3, true) + str4 + ".trace";
    }
}
