package com.finogeeks.lib.applet.api.device;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.WindowManager;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.i.a.c;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.k;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.b;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.f;
import com.finogeeks.lib.applet.utils.n;
import com.umeng.analytics.pro.bt;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SystemInfoHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class l {
    private static long k = -1;
    private final Activity a;
    private final Host b;
    private final Resources c;
    private final DeviceManager d;
    private final String e;
    private final String f;
    private final float g;
    private final String h;
    private final String i;
    private final String j;

    public l(Host host) {
        FragmentActivity l = host.getL();
        this.a = l;
        this.b = host;
        Resources resources = l.getResources();
        this.c = resources;
        this.d = new DeviceManager(l);
        this.g = resources.getDisplayMetrics().density;
        this.e = Build.BRAND;
        this.f = Build.MODEL;
        this.i = CommonKt.getAndroidSystemVersion();
        this.j = "android";
        this.h = f.c(l);
    }

    private long a(long j) {
        return System.nanoTime() - j;
    }

    private String a(int i) {
        return i == 2 ? AppConfig.PAGE_ORIENTATION_LANDSCAPE : AppConfig.PAGE_ORIENTATION_PORTRAIT;
    }

    private String b(long j) {
        return j >= 0 ? c(j) : "skip";
    }

    private String c(long j) {
        return String.format(Locale.US, "%.3fms", Double.valueOf(j / 1000000.0d));
    }

    private String d(long j) {
        return j >= 0 ? c(j) : "first_call";
    }

    private static synchronized long e(long j) {
        long j2;
        long j3 = k;
        j2 = j3 >= 0 ? j - j3 : -1L;
        k = j;
        return j2;
    }

    private float i() {
        MeasureManager c0;
        Page pageR = this.b.r();
        if ((pageR instanceof b) && !((b) pageR).w().booleanValue()) {
            return 0.0f;
        }
        Host host = this.b;
        if (!(host instanceof AppHost) || (c0 = ((AppHost) host).getC0()) == null) {
            return 0.0f;
        }
        return c0.d();
    }

    private int j() {
        if (ContextKt.isHideLandscapeStatusBar(this.a, this.b.getFinAppConfig().getUiConfig())) {
            return 0;
        }
        return m();
    }

    private int k() {
        return (int) Math.ceil(l() / this.g);
    }

    private int l() {
        Page pageR = this.b.r();
        if (pageR instanceof b) {
            return ((b) pageR).getTabBarHeight();
        }
        return 0;
    }

    private int m() {
        return (int) Math.ceil(ContextKt.getStatusBarHeightInPixel(this.a) / this.g);
    }

    private JSONObject n() {
        int iCeil;
        DisplayCutout cutout;
        int iJ = j();
        int iCeil2 = (int) Math.ceil(k.b(this.b) / this.g);
        int iCeil3 = (int) Math.ceil(k.a(this.b) / this.g);
        int iB = b(iCeil3);
        int iCeil4 = 0;
        if (Build.VERSION.SDK_INT >= 29 && (cutout = this.a.getWindowManager().getDefaultDisplay().getCutout()) != null) {
            int rotation = ((WindowManager) this.a.getApplication().getSystemService("window")).getDefaultDisplay().getRotation();
            if (rotation == 1) {
                iCeil4 = (int) Math.ceil(cutout.getSafeInsetLeft() / this.g);
            } else {
                iCeil = rotation == 3 ? (int) Math.ceil(cutout.getSafeInsetRight() / this.g) : 0;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("left", iCeil4);
            jSONObject.put("right", iCeil2 - iCeil);
            jSONObject.put("top", iJ);
            jSONObject.put("bottom", iCeil3);
            jSONObject.put("width", (iCeil2 - iCeil4) - iCeil);
            jSONObject.put("height", iCeil3 - iJ);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("windowWidth", iCeil2);
            jSONObject2.put("windowHeight", iB);
            jSONObject2.put("screenWidth", iCeil2);
            jSONObject2.put("screenHeight", iCeil3);
            jSONObject2.put("safeArea", jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            FLog.e("SystemInfoHandler", "windowSize assemble result error!", e);
            return null;
        }
    }

    public JSONObject f() {
        String str;
        String str2;
        String str3;
        String str4;
        long jA;
        long j;
        long j2;
        long j3;
        long j4;
        long jA2;
        String str5 = ", windowSize:";
        long jNanoTime = System.nanoTime();
        long jE = e(jNanoTime);
        try {
            String frameworkVersion = this.b.getC().getFrameworkVersion();
            Configuration configuration = this.c.getConfiguration();
            String strA = a(a(configuration));
            int iCeil = (int) Math.ceil(configuration.fontScale * 16.0f);
            int iScreenOrientation = ContextKt.screenOrientation(this.a);
            int iK = k();
            str3 = ", enableDebug:";
            try {
                float fI = i();
                str2 = ", theme:";
                str = ", deviceId:";
                try {
                    long jNanoTime2 = System.nanoTime();
                    JSONObject jSONObjectN = n();
                    jA = a(jNanoTime2);
                    if (jSONObjectN == null) {
                        try {
                            FLog.d("SystemInfoHandler", "getSystemInfo cost time:" + c(a(jNanoTime)) + ", intervalSinceLastCall:" + d(jE) + ", windowSize:" + b(jA) + ", result:null");
                            return null;
                        } catch (JSONException e) {
                            e = e;
                            str4 = "SystemInfoHandler";
                            str2 = str2;
                        }
                    } else {
                        str4 = "SystemInfoHandler";
                        jA = jA;
                        try {
                            jSONObjectN.put("bundleId", this.a.getPackageName());
                            long jNanoTime3 = System.nanoTime();
                            str5 = ", windowSize:";
                            try {
                                jSONObjectN.put("deviceId", this.d.b());
                                long jA3 = a(jNanoTime3);
                                try {
                                    jSONObjectN.put("brand", this.e);
                                    jSONObjectN.put("model", this.f);
                                    j4 = jA3;
                                    try {
                                        jSONObjectN.put("pixelRatio", this.g);
                                        jSONObjectN.put(bt.N, strA);
                                        jSONObjectN.put("version", this.h);
                                        jSONObjectN.put("appVersion", this.h);
                                        jSONObjectN.put("system", this.i);
                                        jSONObjectN.put("platform", this.j);
                                        jSONObjectN.put("fontSizeSetting", iCeil);
                                        jSONObjectN.put("SDKVersion", frameworkVersion);
                                        jSONObjectN.put("runtimeSDKVersion", "2.54.3");
                                        jSONObjectN.put("inFinChat", true);
                                        jSONObjectN.put("tabBarHeight", iK);
                                        jSONObjectN.put("statusBarHeight", j());
                                        jSONObjectN.put("navBarHeight", fI);
                                        if (this.b.getAppConfig().getDarkMode()) {
                                            try {
                                                long jNanoTime4 = System.nanoTime();
                                                jSONObjectN.put("theme", ThemeModeUtil.getCurrentThemeMode(this.a));
                                                jA2 = a(jNanoTime4);
                                            } catch (JSONException e2) {
                                                e = e2;
                                                j2 = j4;
                                                j = -1;
                                                j3 = -1;
                                            }
                                        } else {
                                            jA2 = -1;
                                        }
                                        try {
                                            jSONObjectN.put("deviceOrientation", a(iScreenOrientation));
                                            long jNanoTime5 = System.nanoTime();
                                            boolean zA = c.a(this.a, this.b.getFinAppConfig(), this.b.getC());
                                            long jA4 = a(jNanoTime5);
                                            try {
                                                jSONObjectN.put("enableDebug", zA);
                                                StringBuilder sb = new StringBuilder("getSystemInfo cost time:");
                                                sb.append(c(a(jNanoTime)));
                                                sb.append(", intervalSinceLastCall:");
                                                sb.append(d(jE));
                                                str5 = str5;
                                                try {
                                                    sb.append(str5);
                                                    try {
                                                        sb.append(b(jA));
                                                        try {
                                                            sb.append(str);
                                                            str = str;
                                                            jA = jA;
                                                            try {
                                                                sb.append(b(j4));
                                                                str2 = str2;
                                                                try {
                                                                    sb.append(str2);
                                                                    j4 = j4;
                                                                    try {
                                                                        sb.append(b(jA2));
                                                                        str3 = str3;
                                                                        try {
                                                                            sb.append(str3);
                                                                            sb.append(b(jA4));
                                                                            try {
                                                                                FLog.d(str4, sb.toString());
                                                                                try {
                                                                                    FLog.d(str4, "getSystemInfo:" + jSONObjectN);
                                                                                    return jSONObjectN;
                                                                                } catch (JSONException e3) {
                                                                                    e = e3;
                                                                                    str4 = str4;
                                                                                    j3 = jA4;
                                                                                    jA = jA;
                                                                                    j2 = j4;
                                                                                    long j5 = jA2;
                                                                                    str3 = str3;
                                                                                    j = j5;
                                                                                    FLog.e(str4, "systemInfo assemble result error! cost time:" + c(a(jNanoTime)) + ", intervalSinceLastCall:" + d(jE) + str5 + b(jA) + str + b(j2) + str2 + b(j) + str3 + b(j3), e);
                                                                                    return null;
                                                                                }
                                                                            } catch (JSONException e4) {
                                                                                e = e4;
                                                                            }
                                                                        } catch (JSONException e5) {
                                                                            e = e5;
                                                                            jA2 = jA2;
                                                                        }
                                                                    } catch (JSONException e6) {
                                                                        e = e6;
                                                                        jA2 = jA2;
                                                                        j3 = jA4;
                                                                        jA = jA;
                                                                        j2 = j4;
                                                                        long j6 = jA2;
                                                                        str3 = str3;
                                                                        j = j6;
                                                                        FLog.e(str4, "systemInfo assemble result error! cost time:" + c(a(jNanoTime)) + ", intervalSinceLastCall:" + d(jE) + str5 + b(jA) + str + b(j2) + str2 + b(j) + str3 + b(j3), e);
                                                                        return null;
                                                                    }
                                                                } catch (JSONException e7) {
                                                                    e = e7;
                                                                    j4 = j4;
                                                                }
                                                            } catch (JSONException e8) {
                                                                e = e8;
                                                                j4 = j4;
                                                                str2 = str2;
                                                                jA2 = jA2;
                                                                j3 = jA4;
                                                                jA = jA;
                                                                j2 = j4;
                                                                long j7 = jA2;
                                                                str3 = str3;
                                                                j = j7;
                                                                FLog.e(str4, "systemInfo assemble result error! cost time:" + c(a(jNanoTime)) + ", intervalSinceLastCall:" + d(jE) + str5 + b(jA) + str + b(j2) + str2 + b(j) + str3 + b(j3), e);
                                                                return null;
                                                            }
                                                        } catch (JSONException e9) {
                                                            e = e9;
                                                            str = str;
                                                            jA = jA;
                                                            str2 = str2;
                                                            jA2 = jA2;
                                                            j3 = jA4;
                                                            jA = jA;
                                                            j2 = j4;
                                                            long j8 = jA2;
                                                            str3 = str3;
                                                            j = j8;
                                                            FLog.e(str4, "systemInfo assemble result error! cost time:" + c(a(jNanoTime)) + ", intervalSinceLastCall:" + d(jE) + str5 + b(jA) + str + b(j2) + str2 + b(j) + str3 + b(j3), e);
                                                            return null;
                                                        }
                                                    } catch (JSONException e10) {
                                                        e = e10;
                                                    }
                                                } catch (JSONException e11) {
                                                    e = e11;
                                                }
                                            } catch (JSONException e12) {
                                                e = e12;
                                                str3 = str3;
                                                str2 = str2;
                                                str5 = str5;
                                            }
                                        } catch (JSONException e13) {
                                            e = e13;
                                            str3 = str3;
                                            str2 = str2;
                                            str5 = str5;
                                            jA2 = jA2;
                                            jA = jA;
                                            j2 = j4;
                                            j3 = -1;
                                        }
                                    } catch (JSONException e14) {
                                        e = e14;
                                        j2 = j4;
                                        j = -1;
                                        j3 = -1;
                                        FLog.e(str4, "systemInfo assemble result error! cost time:" + c(a(jNanoTime)) + ", intervalSinceLastCall:" + d(jE) + str5 + b(jA) + str + b(j2) + str2 + b(j) + str3 + b(j3), e);
                                        return null;
                                    }
                                } catch (JSONException e15) {
                                    e = e15;
                                    j4 = jA3;
                                }
                            } catch (JSONException e16) {
                                e = e16;
                                str5 = str5;
                                jA = jA;
                                j = -1;
                                j2 = -1;
                            }
                        } catch (JSONException e17) {
                            e = e17;
                        }
                    }
                } catch (JSONException e18) {
                    e = e18;
                    str2 = str2;
                    str4 = "SystemInfoHandler";
                    jA = -1;
                }
            } catch (JSONException e19) {
                e = e19;
                str = ", deviceId:";
                str2 = ", theme:";
            }
        } catch (JSONException e20) {
            e = e20;
            str = ", deviceId:";
            str2 = ", theme:";
            str3 = ", enableDebug:";
        }
        j = -1;
        j2 = -1;
        j3 = -1;
        FLog.e(str4, "systemInfo assemble result error! cost time:" + c(a(jNanoTime)) + ", intervalSinceLastCall:" + d(jE) + str5 + b(jA) + str + b(j2) + str2 + b(j) + str3 + b(j3), e);
        return null;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            int iCheckPermission = this.a.getPackageManager().checkPermission("android.permission.BLUETOOTH", this.a.getPackageName());
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            jSONObject.put("bluetoothEnabled", (defaultAdapter == null || iCheckPermission != 0) ? false : defaultAdapter.isEnabled());
            int iScreenOrientation = ContextKt.screenOrientation(this.a);
            boolean zIsWifiEnabled = ((WifiManager) this.a.getApplicationContext().getSystemService(AppConfig.PRELOAD_RULE_NETWORK_WIFI)).isWifiEnabled();
            jSONObject.put("locationEnabled", a(this.a.getApplicationContext()));
            jSONObject.put("wifiEnabled", zIsWifiEnabled);
            jSONObject.put("deviceOrientation", a(iScreenOrientation));
            return jSONObject;
        } catch (Throwable th) {
            FLog.e("SystemInfoHandler", "systemSetting assemble result error!", th);
            return null;
        }
    }

    public JSONObject h() {
        float fI = i();
        try {
            JSONObject jSONObjectN = n();
            if (jSONObjectN == null) {
                return null;
            }
            int iJ = j();
            jSONObjectN.put("pixelRatio", this.g);
            jSONObjectN.put("statusBarHeight", iJ);
            jSONObjectN.put("screenTop", iJ + fI);
            return jSONObjectN;
        } catch (Exception e) {
            FLog.e("SystemInfoHandler", "windowInfo assemble result error!", e);
            return null;
        }
    }

    private Locale a(Configuration configuration) {
        if (configuration == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 24) {
            return configuration.locale;
        }
        return configuration.getLocales().isEmpty() ? configuration.locale : configuration.getLocales().get(0);
    }

    public JSONObject b() {
        try {
            String frameworkVersion = this.b.getC().getFrameworkVersion();
            String packageName = this.a.getPackageName();
            boolean zA = c.a(this.a, this.b.getFinAppConfig(), this.b.getC());
            String strA = a(a(this.c.getConfiguration()));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", packageName);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("SDKVersion", frameworkVersion);
            jSONObject2.put("enableDebug", zA);
            jSONObject2.put("host", jSONObject);
            jSONObject2.put(bt.N, strA);
            jSONObject2.put("version", this.h);
            jSONObject2.put("appVersion", this.h);
            jSONObject2.put("runtimeSDKVersion", "2.54.3");
            jSONObject2.put("inFinChat", true);
            if (this.b.getAppConfig().getDarkMode()) {
                jSONObject2.put("theme", ThemeModeUtil.getCurrentThemeMode(this.a));
            } else {
                jSONObject2.put("theme", "undefined");
            }
            return jSONObject2;
        } catch (Exception e) {
            FLog.e("SystemInfoHandler", "appBaseInfo assemble result error!", e);
            return null;
        }
    }

    public JSONObject c() throws Throwable {
        try {
            JSONObject jSONObject = new JSONObject();
            String strA = n.a();
            long j = f.d(this.a).totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            String strA2 = f.a();
            String strB = n.b();
            if (TextUtils.isEmpty(strB) || strB.length() < 2) {
                strB = "undefined";
            }
            jSONObject.put("abi", strA2);
            jSONObject.put("deviceAbi", strA);
            jSONObject.put("brand", this.e);
            jSONObject.put("model", this.f);
            jSONObject.put("system", this.i);
            jSONObject.put("platform", this.j);
            jSONObject.put("memorySize", j);
            jSONObject.put("cpuType", strB);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject d() {
        return this.b.s();
    }

    public JSONObject e() {
        int iA = k.a(this.b);
        int iCeil = (int) Math.ceil(k.b(this.b) / this.g);
        int iCeil2 = (int) Math.ceil(iA / this.g);
        try {
            return new JSONObject().put("screenWidth", iCeil).put("screenHeight", iCeil2).put("windowWidth", iCeil).put("windowHeight", b(iCeil2));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String a(Locale locale) {
        if (locale != null) {
            if (!locale.getLanguage().equals("zh")) {
                return locale.getLanguage();
            }
            if (!locale.getCountry().equalsIgnoreCase("CN")) {
                return locale.getCountry().equalsIgnoreCase("TW") ? "zh_TW" : "zh_HK";
            }
        }
        return "zh_CN";
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (NotificationManagerCompat.from(this.a).areNotificationsEnabled()) {
                jSONObject.put("notificationAuthorized", "authorized");
            } else {
                jSONObject.put("notificationAuthorized", "denied");
            }
            jSONObject.put("albumAuthorized", "undefined");
            jSONObject.put("bluetoothAuthorized", "undefined");
            jSONObject.put("locationReducedAccuracy", "undefined");
            jSONObject.put("notificationAlertAuthorized", "undefined");
            jSONObject.put("notificationBadgeAuthorized", "undefined");
            jSONObject.put("notificationSoundAuthorized", "undefined");
            a("cameraAuthorized", "android.permission.CAMERA", jSONObject);
            a("locationAuthorized", "android.permission.ACCESS_FINE_LOCATION", jSONObject);
            a("microphoneAuthorized", "android.permission.RECORD_AUDIO", jSONObject);
            a("phoneCalendarAuthorized", "android.permission.READ_CALENDAR", jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private int b(int i) {
        Page pageR = this.b.r();
        return pageR != null ? (int) Math.ceil(pageR.getPageCore().getMeasuredHeight() / this.g) : i;
    }

    private void a(String str, String str2, JSONObject jSONObject) {
        int iCheckPermission = this.a.getPackageManager().checkPermission(str2, this.a.getPackageName());
        try {
            if (iCheckPermission == 0) {
                jSONObject.put(str, "authorized");
            } else if (iCheckPermission == -1) {
                jSONObject.put(str, "denied");
            } else {
                jSONObject.put(str, "not_determinded");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean a(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }
}
