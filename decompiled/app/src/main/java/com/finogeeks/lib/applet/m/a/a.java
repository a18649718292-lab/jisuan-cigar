package com.finogeeks.lib.applet.m.a;

import android.text.TextUtils;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinClipSDKCoreManagerHolder.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final FinClipSDKCoreManager a = new FinClipSDKCoreManager.Builder().build();
    private static final ConcurrentHashMap<String, Boolean> b = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> c = new ConcurrentHashMap<>();

    public static void a(String str, boolean z) {
        b.put(str, Boolean.valueOf(z));
    }

    public static FinClipSDKCoreManager b() {
        return a;
    }

    public static byte[] c(long j, String str) {
        return a.makeFileReadInFtpkg(j, StringsKt.removePrefix(str, (CharSequence) "/"));
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Boolean.TRUE.equals(b.get(str));
    }

    public static long b(String str) {
        String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "/");
        synchronized (a.class) {
            ConcurrentHashMap<String, Long> concurrentHashMap = c;
            if (concurrentHashMap.containsKey(strRemovePrefix)) {
                return concurrentHashMap.get(strRemovePrefix).longValue();
            }
            long jMakeOpenFtpkg = a.makeOpenFtpkg(strRemovePrefix);
            if (jMakeOpenFtpkg != 0) {
                concurrentHashMap.put(strRemovePrefix, Long.valueOf(jMakeOpenFtpkg));
            }
            return jMakeOpenFtpkg;
        }
    }

    public static void c() {
        synchronized (a.class) {
            c.clear();
        }
    }

    public static int a(long j, String str, String str2) {
        return a.makeFileStoreInFtpkg(j, StringsKt.removePrefix(str, (CharSequence) "/"), str2);
    }

    public static void c(String str) {
        b.remove(str);
    }

    public static FinClipSDKCoreManager.fc_pack_stat a(long j, String str) {
        return a.makeFileStatInFtpkg(j, StringsKt.removePrefix(str, (CharSequence) "/"));
    }

    public static void a() {
        synchronized (a.class) {
            c.clear();
        }
    }

    public static String b(long j, String str) {
        return a.makeGetFsJson(j, StringsKt.removePrefix(str, (CharSequence) "/"));
    }
}
