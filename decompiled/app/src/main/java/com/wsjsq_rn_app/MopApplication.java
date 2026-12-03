package com.wsjsq_rn_app;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;
import androidx.multidex.MultiDexApplication;
import com.finogeeks.lib.applet.anim.SlideFromTopToBottomAnim;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.umeng.commonsdk.UMConfigure;
import com.wsjsq_rn_app.customapi.CustomApi;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MopApplication extends MultiDexApplication {
    private static final String SUNMI_ACTION_SCAN_RESULT = "com.sunmi.scanner.ACTION_DATA_CODE_RECEIVED";
    private static final String SUNMI_EXTRA_CODE = "code";
    private static final String SUNMI_EXTRA_DATA = "data";
    private static final String SUNMI_EXTRA_SCAN_DATA = "scannerdata";
    private static final String SUNMI_SCANNER_PKG = "com.sunmi.scanner";
    private static final String SUNMI_SCANNER_PKG_LEGACY = "com.sunmi.sunmiqrcodescanner";
    private static final String TAG = "MopApplication";
    public ICallback ftCallback;
    private boolean isScanReceiverRegistered = false;
    private final BroadcastReceiver sunmiScanReceiver = new BroadcastReceiver() { // from class: com.wsjsq_rn_app.MopApplication.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !MopApplication.SUNMI_ACTION_SCAN_RESULT.equals(intent.getAction())) {
                return;
            }
            String stringExtra = intent.getStringExtra(MopApplication.SUNMI_EXTRA_DATA);
            if (stringExtra == null || stringExtra.isEmpty()) {
                stringExtra = intent.getStringExtra(MopApplication.SUNMI_EXTRA_CODE);
            }
            if (stringExtra == null || stringExtra.isEmpty()) {
                stringExtra = intent.getStringExtra(MopApplication.SUNMI_EXTRA_SCAN_DATA);
            }
            if (stringExtra == null) {
                stringExtra = "";
            }
            Log.d(MopApplication.TAG, "Sunmi scan result received: " + stringExtra);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", "sunmi_scanner_listen");
                jSONObject.put(MopApplication.SUNMI_EXTRA_DATA, stringExtra);
                FinAppClient.INSTANCE.getAppletApiManager().sendCustomEvent("fc2418974955192773", jSONObject.toString());
            } catch (JSONException e) {
                Log.e(MopApplication.TAG, "Build scan event payload failed", e);
            }
        }
    };
    private IWXAPI wxApi;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        try {
            SharedPreferences sharedPreferences = getSharedPreferences("is", 0);
            final boolean z = sharedPreferences.getBoolean("isFirstEnter", true);
            if (z) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean("isFirstEnter", false);
                editorEdit.commit();
            }
            UMConfigure.preInit(this, "61cdc153e014255fcbd15abc", "Android");
            if (FinAppClient.INSTANCE.isFinAppProcess(this)) {
                return;
            }
            if (isSunmiPdaDevice()) {
                registerSunmiScanReceiver();
            } else {
                Log.d(TAG, "Skip Sunmi scanner receiver on non-Sunmi device");
            }
            FinAppConfig.UIConfig uIConfig = new FinAppConfig.UIConfig();
            uIConfig.setHideBackHome(true);
            uIConfig.setMoreMenuStyle(1);
            uIConfig.setHideRefreshMenu(true);
            uIConfig.setHideTransitionCloseButton(true);
            uIConfig.setDisableSlideCloseAppletGesture(true);
            uIConfig.setLoadingLayoutCls(CustomLoadingPage.class);
            uIConfig.setHideFeedbackAndComplaints(true);
            uIConfig.setHideSettingMenu(true);
            FinAppClient.INSTANCE.init(this, new FinAppConfig.Builder().setAppletText("微商计算器").setSdkKey("REPLACE_WITH_FINCLIP_SDK_KEY").setSdkSecret("REPLACE_WITH_FINCLIP_SDK_SECRET").setApiUrl("http://finclip.wsjsq.net").setApiPrefix(FinStoreConfig.API_PREFIX).setWebViewMixedContentMode(2).setAppletAutoAuthorize(false).setUiConfig(uIConfig).setScopeDialogCustomHandlerClass(ScopeDialogCustomHandlerClass.class).setAuthRequestHandlerClass(AuthRequestHandler.class).build(), new FinCallback<Object>() { // from class: com.wsjsq_rn_app.MopApplication.2
                @Override // com.finogeeks.lib.applet.interfaces.FinCallback
                public void onProgress(int i, String str) {
                }

                @Override // com.finogeeks.lib.applet.interfaces.FinCallback
                public void onSuccess(Object obj) {
                    Log.d("finclip", "SDK初始化成功:" + z);
                    FinAppClient.INSTANCE.getAppletApiManager().setActivityTransitionAnim(SlideFromTopToBottomAnim.INSTANCE);
                    FinAppClient.INSTANCE.getExtensionApiManager().registerApi(new CustomApi(MopApplication.this));
                }

                @Override // com.finogeeks.lib.applet.interfaces.FinCallback
                public void onError(int i, String str) {
                    Toast.makeText(MopApplication.this, "SDK初始化失败", 0).show();
                }
            });
        } catch (SecurityException e) {
            Log.e(TAG, "SecurityException in onCreate", e);
        }
    }

    public void loadFinApplet(Context context) {
        FinAppClient.INSTANCE.getAppletApiManager().startApplet(context, IFinAppletRequest.INSTANCE.fromAppId("fc2418974955192773").setSingleTask(true).setSingleProcess(true), (FinCallback<String>) null);
    }

    public void initWxSdk() {
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this, "wxee72fb1ce9cfcca0", true);
        this.wxApi = iwxapiCreateWXAPI;
        iwxapiCreateWXAPI.registerApp("wxee72fb1ce9cfcca0");
    }

    public IWXAPI getWxApi() {
        if (this.wxApi == null) {
            initWxSdk();
        }
        return this.wxApi;
    }

    public ICallback takeFtCallback() {
        ICallback iCallback = this.ftCallback;
        this.ftCallback = null;
        return iCallback;
    }

    public void handleWxIntent(Activity activity, Intent intent, IWXAPIEventHandler iWXAPIEventHandler) {
        if (getWxApi().handleIntent(intent, iWXAPIEventHandler)) {
            return;
        }
        activity.finish();
    }

    public void initSunmiScanner() {
        if (!isSunmiPdaDevice()) {
            Log.w(TAG, "initSunmiScanner ignored: non-Sunmi PDA device");
            return;
        }
        Intent intent = new Intent("com.summi.scan");
        if (hasScanner(getApplicationContext())) {
            intent.setAction("com.sunmi.scanner.qrscanner");
        }
        intent.putExtra("PLAY_SOUND", true);
        intent.putExtra("PLAY_VIBRATE", false);
        intent.putExtra("IDENTIFY_MORE_CODE", false);
        intent.putExtra("IS_SHOW_SETTING", true);
        intent.putExtra("IS_SHOW_ALBUM", true);
        intent.putExtra("IDENTIFY_INVERSE", true);
        intent.putExtra("IS_EAN_8_ENABLE", true);
        intent.putExtra("IS_UPC_E_ENABLE", true);
        intent.putExtra("IS_ISBN_10_ENABLE", false);
        intent.putExtra("IS_CODE_11_ENABLE", true);
        intent.putExtra("IS_UPC_A_ENABLE", true);
        intent.putExtra("IS_EAN_13_ENABLE", true);
        intent.putExtra("IS_ISBN_13_ENABLE", true);
        intent.putExtra("IS_INTERLEAVED_2_OF_5_ENABLE", true);
        intent.putExtra("IS_CODE_128_ENABLE", true);
        intent.putExtra("IS_CODABAR_ENABLE", true);
        intent.putExtra("IS_CODE_39_ENABLE", true);
        intent.putExtra("IS_CODE_93_ENABLE", true);
        intent.putExtra("IS_DATABAR_ENABLE", true);
        intent.putExtra("IS_DATABAR_EXP_ENABLE", true);
        intent.putExtra("IS_Micro_PDF417_ENABLE", true);
        intent.putExtra("IS_MicroQR_ENABLE", true);
        intent.putExtra("IS_OPEN_LIGHT", true);
        intent.putExtra("SCAN_MODE", false);
        intent.putExtra("IS_QR_CODE_ENABLE", true);
        intent.putExtra("IS_PDF417_ENABLE", true);
        intent.putExtra("IS_DATA_MATRIX_ENABLE", true);
        intent.putExtra("IS_AZTEC_ENABLE", true);
        intent.putExtra("IS_Hanxin_ENABLE", false);
        intent.addFlags(268435456);
        startActivity(intent);
    }

    private void registerSunmiScanReceiver() {
        if (this.isScanReceiverRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter(SUNMI_ACTION_SCAN_RESULT);
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.sunmiScanReceiver, intentFilter, 2);
        } else {
            registerReceiver(this.sunmiScanReceiver, intentFilter);
        }
        this.isScanReceiverRegistered = true;
    }

    private void unregisterSunmiScanReceiver() {
        if (this.isScanReceiverRegistered) {
            try {
                unregisterReceiver(this.sunmiScanReceiver);
            } catch (IllegalArgumentException unused) {
            } finally {
                this.isScanReceiverRegistered = false;
            }
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        unregisterSunmiScanReceiver();
        super.onTerminate();
    }

    public static PackageInfo getPackageInfo(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean hasScanner(Context context) {
        PackageInfo packageInfo = getPackageInfo(context, SUNMI_SCANNER_PKG);
        return packageInfo != null && compareVer(packageInfo.versionName, "4.4.4", true, 3);
    }

    private boolean hasAnySunmiScannerApp(Context context) {
        return (getPackageInfo(context, SUNMI_SCANNER_PKG) == null && getPackageInfo(context, SUNMI_SCANNER_PKG_LEGACY) == null) ? false : true;
    }

    public boolean isSunmiPdaDevice() {
        return ((Build.MANUFACTURER == null ? "" : Build.MANUFACTURER.toLowerCase(Locale.ROOT)).contains("sunmi") || (Build.BRAND != null ? Build.BRAND.toLowerCase(Locale.ROOT) : "").contains("sunmi")) && hasAnySunmiScannerApp(getApplicationContext());
    }

    public boolean compareVer(String str, String str2, boolean z, int i) {
        if (str.isEmpty() || str2.isEmpty()) {
            return false;
        }
        String[] strArrSplit = str.split("[.]");
        String[] strArrSplit2 = str2.split("[.]");
        if (strArrSplit.length < i || strArrSplit2.length < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = Integer.parseInt(strArrSplit[i2]);
            int i4 = Integer.parseInt(strArrSplit2[i2]);
            if (i3 < i4) {
                return false;
            }
            if (i3 > i4 || (z && i2 == i - 1)) {
                return true;
            }
        }
        return false;
    }
}
