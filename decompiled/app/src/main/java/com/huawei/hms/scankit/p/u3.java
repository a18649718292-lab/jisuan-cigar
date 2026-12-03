package com.huawei.hms.scankit.p;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import com.finogeeks.lib.applet.modules.barcode.zxing.integration.android.IntentIntegrator;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
abstract class u3 {
    static String d = "FORMAT_UNKNOWN";
    static String e = "OTHER";
    static SparseArray f = new a();
    static SparseArray g = new b();
    Context a;
    LinkedHashMap b = new LinkedHashMap();
    volatile long c;

    private void b(Bundle bundle) {
        try {
            String packageName = this.a.getPackageName();
            this.b.put(WiseOpenHianalyticsData.UNION_PACKAGE, packageName);
            if (bundle == null || !bundle.containsKey(MLApplicationSetting.BundleKeyConstants.AppInfo.APPID)) {
                this.b.put(MLApplicationSetting.BundleKeyConstants.AppInfo.APPID, packageName);
            } else {
                this.b.put(MLApplicationSetting.BundleKeyConstants.AppInfo.APPID, bundle.getString(MLApplicationSetting.BundleKeyConstants.AppInfo.APPID));
            }
            PackageManager packageManager = this.a.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 128);
            this.b.put(MLApplicationSetting.BundleKeyConstants.AppInfo.APP_NAME, applicationInfo.loadLabel(packageManager).toString());
            this.b.put("version", a(applicationInfo.metaData));
            String strD = d();
            this.b.put("hmscoreVersion", strD);
            this.b.put("isHMSCore", "unknown".equals(strD) ? "0" : "1");
        } catch (PackageManager.NameNotFoundException unused) {
            o4.b("HaLog", "PackageManager.NameNotFoundException");
        } catch (Exception unused2) {
            o4.b("HaLog", "initValue Exception");
        }
        try {
            this.b.put("sdkName", "scankit");
            this.b.put("algopt", b());
            this.b.put("isFullSdk", "FULLSDK");
            this.b.put(WiseOpenHianalyticsData.UNION_APP_VERSION, c());
            if (b4.a) {
                this.b.put("apkVersion", b4.b);
            } else {
                this.b.put("apkVersion", "unknown");
            }
            this.b.put("service", "com.huawei.hms.scankit");
            this.b.put("operator", b4.b(this.a));
            this.b.put("networkType", b4.a(this.a));
            this.b.put(MLApplicationSetting.BundleKeyConstants.AppInfo.COUNTRY_CODE, b4.a(this.a, false));
            this.b.put("deviceType", b4.c());
            this.b.put("emuiVersion", b4.d());
            this.b.put("androidVersion", b4.a());
            this.b.put("deviceCategory", b4.b());
        } catch (RuntimeException unused3) {
            o4.b("HaLog", "initValue RuntimeException");
        } catch (Exception unused4) {
            o4.b("HaLog", "initValue Exception");
        }
    }

    private String c() {
        try {
            return this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    private String d() {
        try {
            return this.a.getPackageManager().getPackageInfo("com.huawei.hwid", 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    private boolean e() {
        try {
            String property = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
            TelephonyManager telephonyManager = (TelephonyManager) this.a.getApplicationContext().getSystemService("phone");
            return "CN".equalsIgnoreCase(property) && "CN".equalsIgnoreCase(telephonyManager.getNetworkCountryIso()) && "CN".equalsIgnoreCase(telephonyManager.getSimCountryIso());
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    private boolean f() {
        return true;
    }

    void g() {
        String str;
        o4.d("HaLog", "update HiAnalyticsLogUtils.apk_mode " + b4.a + " HiAnalyticsLogUtils.apkVersion " + b4.b);
        if (!b4.a || (str = b4.b) == null) {
            return;
        }
        this.b.put("apkVersion", str);
    }

    class a extends SparseArray {
        a() {
            put(HmsScanBase.AZTEC_SCAN_TYPE, IntentIntegrator.AZTEC);
            put(HmsScanBase.CODABAR_SCAN_TYPE, IntentIntegrator.CODABAR);
            put(HmsScanBase.CODE39_SCAN_TYPE, "CODE39");
            put(HmsScanBase.CODE93_SCAN_TYPE, "CODE93");
            put(HmsScanBase.CODE128_SCAN_TYPE, "CODE128");
            put(HmsScanBase.DATAMATRIX_SCAN_TYPE, "DATAMATRIX");
            put(HmsScanBase.EAN8_SCAN_TYPE, "EAN8");
            put(HmsScanBase.EAN13_SCAN_TYPE, "EAN13");
            put(HmsScanBase.ITF14_SCAN_TYPE, "ITF14");
            put(HmsScanBase.PDF417_SCAN_TYPE, "PDF417");
            put(HmsScanBase.QRCODE_SCAN_TYPE, "QRCODE");
            put(HmsScanBase.UPCCODE_A_SCAN_TYPE, "UPCCODE_A");
            put(HmsScanBase.UPCCODE_E_SCAN_TYPE, "UPCCODE_E");
            put(HmsScanBase.FORMAT_UNKNOWN, u3.d);
        }
    }

    class b extends SparseArray {
        b() {
            put(HmsScan.ARTICLE_NUMBER_FORM, "ARTICLE_NUMBER");
            put(HmsScan.EMAIL_CONTENT_FORM, "EMAIL_CONTENT");
            put(HmsScan.TEL_PHONE_NUMBER_FORM, "TEL_PHONE_NUMBER");
            put(HmsScan.PURE_TEXT_FORM, "PURE_TEXT");
            put(HmsScan.SMS_FORM, "SMS");
            put(HmsScan.URL_FORM, "URL");
            put(HmsScan.WIFI_CONNECT_INFO_FORM, "WIFI_CONNECT_INFO");
            put(HmsScan.EVENT_INFO_FORM, "EVENT_INFO");
            put(HmsScan.CONTACT_DETAIL_FORM, "CONTACT_DETAIL");
            put(HmsScan.DRIVER_INFO_FORM, "DRIVER_INFO");
            put(HmsScan.LOCATION_COORDINATE_FORM, "LOCATION_COORDINATE");
            put(HmsScan.ISBN_NUMBER_FORM, "ISBN_NUMBER");
            put(-1, u3.e);
        }
    }

    u3(Bundle bundle, Context context) {
        this.a = context;
        if (w7.a()) {
            b(bundle);
        }
    }

    private String b() {
        if (Build.VERSION.SDK_INT == 24) {
            return "full-noso";
        }
        return "full";
    }

    boolean a() {
        if (!w7.c(this.a) && w7.a()) {
            Log.i("HaLog", "allowLog: allowLog ");
            try {
                return f() || e() || Settings.Secure.getInt(this.a.getContentResolver(), "hw_app_analytics_state", 0) == 1;
            } catch (RuntimeException | Exception unused) {
                return false;
            }
        }
        Log.i("HaLog", "allowLog: forbidLog ");
        return false;
    }

    static String b(int i) {
        return (String) g.get(i, e);
    }

    private String a(Bundle bundle) {
        String[] strArr = {"huawei_module_scankit_sdk_version", "com.huawei.hms.client.service.name:scan", "com.huawei.hms.client.service.name:scanplus", "com.huawei.hms.client.service.name:scankit"};
        if (bundle != null) {
            for (int i = 0; i < 4; i++) {
                String str = strArr[i];
                if (bundle.getString(str) != null) {
                    return bundle.getString(str);
                }
            }
            return "scankit:1.0.2.300";
        }
        return "scankit:1.0.2.300";
    }

    static String a(int i) {
        return (String) f.get(i, d);
    }
}
