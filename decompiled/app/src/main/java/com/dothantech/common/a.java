package com.dothantech.common;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.multidex.MultiDex;
import com.finogeeks.lib.applet.config.AppConfig;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.bt;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: DzApplication.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Application {
    public static final w a = w.a("DzApplication");
    public static final f b;
    public static final Object c;
    protected static b d;
    protected static int e;
    protected static Activity f;
    private static Application g;
    private static volatile int h;
    private static X500Principal i;
    private static List<Activity> j;
    private static boolean k;
    private static Object l;
    private static boolean m;
    private static EnumC0008a n;
    private static Locale o;

    /* JADX INFO: compiled from: DzApplication.java */
    public enum b {
        Hidden,
        Visible,
        Locked
    }

    static {
        f fVar = new f();
        b = fVar;
        c = fVar;
        g = null;
        h = 0;
        d = b.Visible;
        i = new X500Principal("CN=Android Debug,O=Android,C=US");
        j = null;
        k = false;
        l = new Object();
        e = 0;
        m = false;
        f = null;
        new f();
        n = EnumC0008a.SIMPLIFIED_CHINESE;
        o = null;
    }

    public static Application a() {
        if (g == null) {
            try {
                Method methodA = l.a(Class.forName("android.app.ActivityThread"), "currentApplication", (Class<?>[]) null);
                if (methodA == null) {
                    a.f("Get method android.app.ActivityThread.currentApplication failed!");
                } else {
                    g = (Application) methodA.invoke(null, null);
                }
            } catch (ClassNotFoundException unused) {
                a.f("ClassNotFoundException: android.app.ActivityThread");
            } catch (Throwable th) {
                a.d("DzApplication.getApplication() failed for %s", th.toString());
            }
        }
        return g;
    }

    public static Context b() {
        return a();
    }

    public static String a(boolean z) {
        String absolutePath;
        try {
            String strA = com.dothantech.view.b.a(au.a.c);
            if (TextUtils.isEmpty(strA)) {
                strA = com.dothantech.view.b.a(au.a.E);
            }
            absolutePath = r.b(a().getExternalFilesDir(strA).getAbsolutePath());
            String strA2 = com.dothantech.view.b.a(au.a.u);
            if (!TextUtils.isEmpty(strA2)) {
                String str = absolutePath + strA2;
                if (p.b(str) && !p.b(absolutePath)) {
                    p.a(str, absolutePath);
                }
            }
        } catch (Throwable unused) {
            absolutePath = a().getFilesDir().getAbsolutePath();
        }
        return r.b(absolutePath);
    }

    private static PackageInfo a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (context == null && (context = a()) == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            a.d("DzApplication.getPackageInfo(%s) failed for NameNotFoundException", str);
            return null;
        }
    }

    public static String b(boolean z) {
        PackageInfo packageInfoC = c();
        if (packageInfoC == null) {
            return null;
        }
        return packageInfoC.versionName + "(" + packageInfoC.versionCode + ")";
    }

    public static boolean d() {
        ComponentName componentName;
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.pid != 0 && runningAppProcessInfo.importance <= 200) {
                return true;
            }
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) a().getSystemService(q2.b)).getRunningTasks(1);
            if (runningTasks != null && !runningTasks.isEmpty()) {
                ActivityManager.RunningTaskInfo runningTaskInfo = runningTasks.get(0);
                if (runningTaskInfo.toString().contains("isVisible=false") || (componentName = runningTaskInfo.baseActivity) == null) {
                    return false;
                }
                return componentName.getPackageName().equals(a().getPackageName());
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static b e() {
        return d;
    }

    public static boolean f() {
        return a().getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public static boolean g() {
        try {
            return a().getPackageManager().hasSystemFeature("android.hardware.usb.host");
        } catch (Throwable th) {
            a.f(th.getMessage());
            return false;
        }
    }

    public static void a(long j2) {
        try {
            Thread.sleep(j2);
        } catch (InterruptedException e2) {
            a.f(e2.getMessage());
        }
    }

    public static boolean h() {
        if (g == null) {
            return false;
        }
        if (o()) {
            return true;
        }
        if (g != null ? j.a(com.dothantech.view.b.a(au.a.d), false) : false) {
            return true;
        }
        return p();
    }

    private static boolean o() {
        Application application = g;
        if (application == null) {
            return false;
        }
        try {
            return (application.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable unused) {
        }
    }

    private static boolean p() {
        Application application = g;
        if (application == null) {
            return false;
        }
        try {
            for (Signature signature : application.getPackageManager().getPackageInfo(g.getPackageName(), 64).signatures) {
                if (((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()))).getSubjectX500Principal().equals(i)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String a(String str) {
        FileInputStream fileInputStreamOpenFileInput;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            fileInputStreamOpenFileInput = a().openFileInput(str);
            try {
                byte[] bArr = new byte[fileInputStreamOpenFileInput.available()];
                fileInputStreamOpenFileInput.read(bArr);
                fileInputStreamOpenFileInput.close();
                return new String(bArr, "UTF-8");
            } catch (Throwable unused) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (Throwable unused2) {
                    }
                }
                return null;
            }
        } catch (Throwable unused3) {
            fileInputStreamOpenFileInput = null;
        }
    }

    public static boolean a(String str, String str2) {
        FileOutputStream fileOutputStreamOpenFileOutput;
        if (!TextUtils.isEmpty(str) && str2 != null) {
            try {
                fileOutputStreamOpenFileOutput = a().openFileOutput(str, 0);
                try {
                    fileOutputStreamOpenFileOutput.write(str2.getBytes("UTF-8"));
                    if (fileOutputStreamOpenFileOutput == null) {
                        return true;
                    }
                    try {
                        fileOutputStreamOpenFileOutput.close();
                        return true;
                    } catch (Throwable unused) {
                        return true;
                    }
                } catch (Throwable unused2) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return false;
                }
            } catch (Throwable unused4) {
                fileOutputStreamOpenFileOutput = null;
            }
        }
        return false;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return a().deleteFile(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void q() {
        if (k) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            a().registerActivityLifecycleCallbacks(new com.dothantech.common.b());
        }
        k = true;
    }

    public static void a(Handler handler) {
        i();
        b.a(handler);
    }

    public static void i() {
        synchronized (c) {
            if (m) {
                return;
            }
            if (a() == null) {
                return;
            }
            m = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            a().registerReceiver(new c(), intentFilter);
            q();
        }
    }

    private static Activity r() {
        synchronized (l) {
        }
        return null;
    }

    public static void b(long j2) {
        synchronized (c) {
            if (e > 0) {
                return;
            }
            e = 5;
            com.dothantech.view.a.a().postDelayed(new d(), j2);
        }
    }

    public static b j() {
        if (((PowerManager) a().getSystemService("power")).isScreenOn()) {
            if (((KeyguardManager) a().getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
                return b.Locked;
            }
            return b.Visible;
        }
        return b.Hidden;
    }

    @Override // android.app.Application
    public final void onCreate() {
        int i2;
        EnumC0008a enumC0008aA;
        w.f();
        w.b.a(1);
        super.onCreate();
        aa.a.a(this);
        a.c("Application onCreate()");
        n.a((n.a) null);
        av.a();
        Locale.getDefault();
        EnumC0008a[] enumC0008aArrK = k();
        String strA = com.dothantech.b.s.a(au.a.w, (String) null);
        String[] strArrSplit = !ab.a((CharSequence) strA) ? strA.split(";") : null;
        if (f.a(strArrSplit) || f.a(enumC0008aArrK)) {
            i2 = 0;
        } else {
            i2 = 0;
            for (int i3 = 0; i3 < enumC0008aArrK.length; i3++) {
                EnumC0008a enumC0008a = enumC0008aArrK[i3];
                if (enumC0008a != null && ab.a((CharSequence) enumC0008a.name(), (CharSequence) strArrSplit[0])) {
                    i2 = i3;
                }
            }
        }
        z zVarA = z.a();
        EnumC0008a enumC0008a2 = f.a(enumC0008aArrK) ? EnumC0008a.AUTO : enumC0008aArrK[i2];
        Locale locale = ((EnumC0008a) q.a(enumC0008aArrK, zVarA.a("dz_language", enumC0008a2 == null ? null : enumC0008a2.toString()), enumC0008a2)).d;
        o = locale;
        if (locale == null) {
            if (Build.VERSION.SDK_INT >= 24) {
                LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
                if (locales == null || locales.size() <= 0 || (enumC0008aA = EnumC0008a.a(locales.get(0))) == null) {
                    enumC0008aA = EnumC0008a.ENGLISH;
                }
            } else {
                enumC0008aA = EnumC0008a.a(Locale.getDefault());
                if (enumC0008aA == null) {
                    enumC0008aA = EnumC0008a.ENGLISH;
                }
            }
            o = enumC0008aA.d;
        }
        Resources resources = a().getResources();
        Configuration configuration = resources.getConfiguration();
        Locale locale2 = o;
        if (locale2 != null && !a(locale2, configuration.locale)) {
            if (Build.VERSION.SDK_INT >= 24) {
                configuration.setLocale(o);
            } else {
                configuration.locale = o;
            }
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        EnumC0008a[] enumC0008aArrK2 = k();
        int i4 = au.a.b;
        EnumC0008a enumC0008a3 = EnumC0008a.ENGLISH;
        EnumC0008a enumC0008a4 = (EnumC0008a) q.a(enumC0008aArrK2, com.dothantech.b.s.a(i4, enumC0008a3 != null ? enumC0008a3.toString() : null), enumC0008a3);
        n = enumC0008a4;
        if (enumC0008a4 == null || enumC0008a4 == EnumC0008a.AUTO) {
            n = EnumC0008a.ENGLISH;
        }
        b(2000L);
        i();
    }

    @Override // android.content.ContextWrapper
    protected final void attachBaseContext(Context context) {
        Log.d(null, "Application attachBaseContext()");
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        a.c("Application onLowMemory()");
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        a.c("Application onConfigurationChanged()");
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Application
    public final void onTerminate() {
        a.c("Application onTerminate()");
        super.onTerminate();
    }

    public static EnumC0008a[] k() {
        ArrayList arrayList = new ArrayList();
        EnumC0008a[] enumC0008aArrValues = EnumC0008a.values();
        String strA = com.dothantech.b.s.a(au.a.w, (String) null);
        String[] strArrSplit = !ab.a((CharSequence) strA) ? strA.split(";") : null;
        if (!f.a(strArrSplit)) {
            int length = enumC0008aArrValues.length;
            for (int i2 = 0; i2 < length; i2++) {
                EnumC0008a enumC0008a = enumC0008aArrValues[i2];
                if (f.a(strArrSplit, enumC0008a == null ? null : enumC0008a.name())) {
                    arrayList.add(enumC0008a);
                }
            }
        }
        return (EnumC0008a[]) arrayList.toArray(new EnumC0008a[0]);
    }

    /* JADX INFO: renamed from: com.dothantech.common.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DzApplication.java */
    public enum EnumC0008a {
        AUTO(null, au.a.t, null, null),
        SIMPLIFIED_CHINESE(new Locale.Builder().setLanguage("zh").setScript("Hans").setRegion("CN").build(), au.a.p, "zh", "GBK"),
        TRADITIONAL_CHINESE(new Locale.Builder().setLanguage("zh").setScript("Hant").setRegion("TW").build(), au.a.r, "tc", "BIG5"),
        ENGLISH(Locale.US, au.a.f, "en", "ISO8859-1"),
        KOREAN(Locale.KOREA, au.a.k, "kr", "EUC-KR"),
        PORTUGAL(new Locale("pt", "PT"), au.a.n, "pt", "ISO-8859-1"),
        JAPANESE(Locale.JAPAN, au.a.j, "jp", "Shift_JIS"),
        GERMAN(Locale.GERMANY, au.a.h, "de", "ISO-8859-1"),
        ITALIAN(Locale.ITALIAN, au.a.i, "it", "ISO-8859-1"),
        FRANCE(Locale.FRANCE, au.a.g, "fr", "ISO-8859-1"),
        SPANISH(new Locale("es", "ES"), au.a.q, "es", "ISO-8859-1"),
        RUSSIA(new Locale("ru", "RU"), au.a.o, "ru", "ISO-8859-1"),
        NEDERLANDS(new Locale("nl", "NL"), au.a.l, "nl", "ISO8859-1"),
        NORWAY(new Locale("no", "NO"), au.a.m, "no", "ISO8859-1"),
        VIETNAM(new Locale("vi", "VN"), au.a.s, "vi", "ISO8859-1");

        public final Locale d;
        public final String e;

        EnumC0008a(Locale locale, int i, String str, String str2) {
            this.d = locale;
            this.e = str2;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x004e  */
        public static EnumC0008a a(Locale locale) {
            byte b;
            if (locale == null) {
                return null;
            }
            String strA = com.dothantech.b.s.a(au.a.v, (String) null);
            for (EnumC0008a enumC0008a : a.k()) {
                if (!ab.a((CharSequence) strA)) {
                    int iHashCode = strA.hashCode();
                    if (iHashCode != -1613589672) {
                        if (iHashCode != -934795532) {
                            if (iHashCode == 96673 && strA.equals(AppConfig.PRELOAD_RULE_NETWORK_ALL)) {
                                b = 3;
                            } else {
                                b = -1;
                            }
                        } else if (strA.equals(AgConnectInfo.AgConnectKey.REGION)) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (strA.equals(bt.N)) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        if (a.c(locale, enumC0008a.d)) {
                            return enumC0008a;
                        }
                    } else if (b == 1) {
                        if (a.b(locale, enumC0008a.d)) {
                            return enumC0008a;
                        }
                    } else if (a.a(locale, enumC0008a.d)) {
                        return enumC0008a;
                    }
                } else if (a.a(locale, enumC0008a.d)) {
                    return enumC0008a;
                }
            }
            return null;
        }

        public static boolean b(Locale locale) {
            return locale != null && f.a(new String[]{"zh"}, locale.getLanguage());
        }

        private static boolean c(Locale locale) {
            if (locale != null && f.a(new String[]{"zh"}, locale.getLanguage())) {
                String script = locale.getScript();
                if (f.a(new String[]{"Hans"}, script)) {
                    return true;
                }
                if (!f.a(new String[]{"Hant"}, script) && !f.a(new String[]{"HK", "MO", "TW"}, locale.getCountry())) {
                    return true;
                }
            }
            return false;
        }

        private static boolean d(Locale locale) {
            if (locale != null && f.a(new String[]{"zh"}, locale.getLanguage())) {
                String script = locale.getScript();
                if (f.a(new String[]{"Hant"}, script)) {
                    return true;
                }
                if (!f.a(new String[]{"Hans"}, script) && f.a(new String[]{"HK", "MO", "TW"}, locale.getCountry())) {
                    return true;
                }
            }
            return false;
        }

        public static boolean a(Locale locale, Locale locale2) {
            if (locale != null && locale2 != null && b(locale) && b(locale2)) {
                if (c(locale) && c(locale2)) {
                    return true;
                }
                if (d(locale) && d(locale2)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean a(Locale locale, Locale locale2) {
        if (locale == null) {
            return locale2 == null;
        }
        return locale2 != null && ab.a((CharSequence) locale.getLanguage(), (CharSequence) locale2.getLanguage()) && ab.a((CharSequence) locale.getCountry(), (CharSequence) locale2.getCountry());
    }

    public static boolean b(Locale locale, Locale locale2) {
        if (locale == null) {
            return locale2 == null;
        }
        return locale2 != null && ab.a((CharSequence) locale.getCountry(), (CharSequence) locale2.getCountry());
    }

    public static boolean c(Locale locale, Locale locale2) {
        if (locale == null) {
            return locale2 == null;
        }
        if (locale2 != null && ab.a((CharSequence) locale.getLanguage(), (CharSequence) locale2.getLanguage())) {
            return (EnumC0008a.b(locale) && EnumC0008a.b(locale2) && !EnumC0008a.a(locale, locale2)) ? false : true;
        }
        return false;
    }

    public static Locale l() {
        return o;
    }

    public static String m() {
        EnumC0008a enumC0008a = n;
        if (enumC0008a == null || enumC0008a == EnumC0008a.AUTO) {
            return "GBK";
        }
        return n.e;
    }

    public static void n() {
        Intent launchIntentForPackage;
        try {
            Activity activityR = r();
            if (activityR != null && (launchIntentForPackage = activityR.getPackageManager().getLaunchIntentForPackage(activityR.getPackageName())) != null) {
                launchIntentForPackage.addFlags(268435456);
                launchIntentForPackage.addFlags(32768);
                activityR.startActivity(launchIntentForPackage);
                activityR.finish();
            }
            j.a(com.dothantech.view.b.a(au.a.e), false);
            Process.killProcess(Process.myPid());
            System.exit(1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static PackageInfo c() {
        Application applicationA = a();
        if (applicationA == null) {
            return null;
        }
        return a(applicationA, applicationA.getPackageName());
    }
}
