package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.Package;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: StreamLoadUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class d1 {
    public static WebResourceResponse a(Host host, String str, AppConfig appConfig) {
        byte[] bArrA = a(host, str, appConfig.getMiniAppSourcePathWithoutSeparator(host.getL()));
        if (bArrA != null) {
            return a(bArrA, s.g(str));
        }
        FLog.e("StreamLoadUtil", "return null when loading url: " + str);
        return null;
    }

    public static WebResourceResponse b(Context context, String str, AppConfig appConfig) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strSubstring = str.substring(str.indexOf(appConfig.getFrameworkDir(context).getAbsolutePath()) + 1 + appConfig.getFrameworkDir(context).getAbsolutePath().length());
        byte[] bArrC = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(appConfig.getStreamLoadFrameworkFile(context).getAbsolutePath()), strSubstring);
        if (bArrC != null) {
            return a(bArrC, s.g(strSubstring));
        }
        FLog.e("StreamLoadUtil", "return null when loading url: " + str);
        return null;
    }

    public static File c(Context context, String str, AppConfig appConfig) {
        String miniAppSourcePath = appConfig.getMiniAppSourcePath(context);
        return str.contains(miniAppSourcePath) ? appConfig.getMiniAppSourcePendingFile(context, str.substring(str.indexOf(miniAppSourcePath) + miniAppSourcePath.length())) : appConfig.getMiniAppSourcePendingFile(context, str);
    }

    public static File c(Host host, String str) {
        AppConfig appConfig = host.getAppConfig();
        File fileC = c(host.getL(), str, appConfig);
        if (fileC.exists()) {
            return fileC;
        }
        File fileB = b(host, str, appConfig);
        return (fileB == null || !fileB.exists()) ? new File(str) : fileB;
    }

    public static byte[] a(Host host, String str, String str2) {
        String miniAppFullPackageStreamLoadSourcePath;
        List<Package> packages;
        Package packageB;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strSubstring = str.contains(str2) ? str.substring(str.lastIndexOf(str2) + str2.length()) : str;
        PackageManager packageManager = host.v().packageManager;
        if (packageManager.getF()) {
            if (str.endsWith("appservice.app.js")) {
                String strReplace = strSubstring.replace("_appservice.app.js", "");
                strSubstring = strSubstring.replace(strReplace + "_", "");
                packageB = packageManager.c(strReplace.replace("/", ""));
            } else {
                packageB = packageManager.b(strSubstring);
                if (packageB == null) {
                    packageB = packageManager.a();
                }
            }
            miniAppFullPackageStreamLoadSourcePath = str2 + File.separator + packageB.getName() + c1.a;
        } else {
            miniAppFullPackageStreamLoadSourcePath = host.getAppConfig().getMiniAppFullPackageStreamLoadSourcePath(host.getL());
        }
        byte[] bArrC = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(miniAppFullPackageStreamLoadSourcePath), strSubstring);
        if (bArrC == null && (packages = host.getC().getPackages()) != null) {
            Iterator<Package> it = packages.iterator();
            while (it.hasNext()) {
                bArrC = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(str2 + File.separator + it.next().getName() + c1.a), strSubstring);
                if (bArrC != null) {
                    break;
                }
            }
        }
        return bArrC;
    }

    private static File b(Host host, String str, AppConfig appConfig) {
        String miniAppFullPackageStreamLoadSourcePath;
        FragmentActivity f0 = host.getL();
        String miniAppSourcePath = appConfig.getMiniAppSourcePath(f0);
        if (str.contains(miniAppSourcePath)) {
            str = str.substring(str.indexOf(miniAppSourcePath) + miniAppSourcePath.length());
        }
        PackageManager packageManager = host.v().packageManager;
        if (packageManager.getF()) {
            Package packageB = packageManager.b(str);
            if (packageB == null) {
                packageB = packageManager.a();
            }
            miniAppFullPackageStreamLoadSourcePath = miniAppSourcePath + packageB.getName() + c1.a;
        } else {
            miniAppFullPackageStreamLoadSourcePath = appConfig.getMiniAppFullPackageStreamLoadSourcePath(f0);
        }
        String absolutePath = appConfig.getMiniAppSourcePendingFile(f0, str).getAbsolutePath();
        if (com.finogeeks.lib.applet.m.a.a.a(com.finogeeks.lib.applet.m.a.a.b(miniAppFullPackageStreamLoadSourcePath), str, absolutePath) == 0) {
            return new File(absolutePath);
        }
        List<Package> packages = host.getC().getPackages();
        if (packages == null) {
            return null;
        }
        Iterator<Package> it = packages.iterator();
        while (it.hasNext()) {
            if (com.finogeeks.lib.applet.m.a.a.a(com.finogeeks.lib.applet.m.a.a.b(miniAppSourcePath + it.next().getName() + c1.a), str, absolutePath) == 0) {
                return new File(absolutePath);
            }
        }
        return null;
    }

    private static WebResourceResponse a(byte[] bArr, String str) {
        if (bArr == null) {
            FLog.e("StreamLoadUtil", "file is not exists");
            return null;
        }
        try {
            WebResourceResponse webResourceResponse = new WebResourceResponse(str, "UTF-8", new ByteArrayInputStream(bArr));
            HashMap map = new HashMap();
            map.put("Access-Control-Allow-Origin", "*");
            map.put("Access-Control-Allow-Headers", com.huawei.hms.network.embedded.x0.KEY_CONTENT_TYPE);
            map.put("Cache-Control", "no-store, no-cache");
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String b(Host host, String str) {
        FragmentActivity f0 = host.getL();
        PackageManager packageManager = host.v().packageManager;
        if (packageManager.getF()) {
            Package packageB = packageManager.b(str);
            if (packageB == null && (packageB = packageManager.a()) == null) {
                return null;
            }
            return host.getAppConfig().getMiniAppSourcePath(f0) + packageB.getName() + c1.a;
        }
        return host.getAppConfig().getMiniAppFullPackageStreamLoadSourcePath(f0);
    }

    public static String a(Context context, String str, AppConfig appConfig) {
        String miniAppSourcePath = appConfig.getMiniAppSourcePath(context);
        return str.contains(miniAppSourcePath) ? str.substring(str.indexOf(miniAppSourcePath) + miniAppSourcePath.length()) : str;
    }

    public static String a(Host host, String str) {
        String strA = a(host.getL(), str, host.getAppConfig());
        return com.finogeeks.lib.applet.m.a.a.b(com.finogeeks.lib.applet.m.a.a.b(b(host, strA)), strA);
    }

    public static File a(Context context, String str, AppConfig appConfig, Package r6) {
        String str2 = appConfig.getMiniAppSourcePath(context) + r6.getName() + File.separator + str;
        File file = new File(str2);
        return file.exists() ? file : a(context, str, str2, appConfig, r6);
    }

    private static File a(Context context, String str, String str2, AppConfig appConfig, Package r4) {
        if (com.finogeeks.lib.applet.m.a.a.a(com.finogeeks.lib.applet.m.a.a.b(appConfig.getMiniAppSourcePath(context) + r4.getName() + c1.a), str, str2) == 0) {
            return new File(str2);
        }
        return null;
    }

    public static boolean a(FinAppInfo finAppInfo, Context context) {
        File fileN = c1.n(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion());
        return fileN.exists() && fileN.length() > 0;
    }

    public static boolean a(FinAppInfo finAppInfo, Context context, String str) {
        FinClipSDKCoreManager.fc_pack_stat fc_pack_statVarA;
        File fileN = c1.n(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion());
        if (!fileN.exists() || fileN.length() <= 0 || (fc_pack_statVarA = com.finogeeks.lib.applet.m.a.a.a(com.finogeeks.lib.applet.m.a.a.b(fileN.getAbsolutePath()), str)) == null) {
            return false;
        }
        return fc_pack_statVarA.isFile();
    }

    public static byte[] a(Context context, FinAppInfo finAppInfo, String str) {
        File fileN = c1.n(context, finAppInfo.getFinStoreConfig().getStoreName(), finAppInfo.getFrameworkVersion());
        if (!fileN.exists() || fileN.length() <= 0) {
            return null;
        }
        return com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(fileN.getAbsolutePath()), str);
    }
}
