package com.finogeeks.lib.applet.config;

import android.content.Context;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppConfigPriority;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.TabItemInfo;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.d1;
import com.google.gson.JsonSyntaxException;
import com.huawei.hms.network.embedded.k;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppConfig {
    public static final String BLACK = "black";
    public static final String COLOR_000000 = "#000000";
    public static final String COLOR_BLUE = "#4285F4";
    public static final String COLOR_C6C6C6 = "#c6c6c6";
    public static final String COLOR_CHRYSANTHEMUM_END_DARK_GREY = "#cc888888";
    public static final String COLOR_CHRYSANTHEMUM_END_LIGHT_GREY = "#99ffffff";
    public static final String COLOR_CHRYSANTHEMUM_START_DARK_GREY = "#1a888888";
    public static final String COLOR_CHRYSANTHEMUM_START_LIGHT_GREY = "#1affffff";
    public static final String COLOR_DARK_GREY = "#73000000";
    public static final String COLOR_F8F8F8 = "#f8f8f8";
    public static final String COLOR_FFFFFF = "#ffffff";
    public static final String COLOR_LIGHT_GREY = "#99ffffff";
    public static final String COLOR_TAB_BAR_BORDER_BLACK = "#1A000000";
    public static final String COLOR_TAB_BAR_BORDER_WHITE = "#26FFFFFF";
    public static final int COLOR_TEXT_BLACK = -16777216;
    public static final int COLOR_TEXT_WHITE = -1;
    public static final String DARK = "dark";
    public static final String HANDLE_WEB_VIEW_PRELOAD_AUTO = "auto";
    public static final String HANDLE_WEB_VIEW_PRELOAD_MANUAL = "manual";
    public static final String HANDLE_WEB_VIEW_PRELOAD_STATIC = "static";
    public static final String LIGHT = "light";
    public static final String NAVIGATION_STYLE_CUSTOM = "custom";
    public static final String NAVIGATION_STYLE_CUSTOM_V2 = "customV2";
    public static final String NAVIGATION_STYLE_DEFAULT = "default";
    public static final String NAVIGATION_STYLE_HIDE = "hide";
    public static final String PAGE_ORIENTATION_AUTO = "auto";
    public static final String PAGE_ORIENTATION_LANDSCAPE = "landscape";
    public static final String PAGE_ORIENTATION_PORTRAIT = "portrait";
    public static final String PRELOAD_RULE_NETWORK_ALL = "all";
    public static final String PRELOAD_RULE_NETWORK_WIFI = "wifi";
    private static final String TAG = "AppConfig";
    public static final String WHITE = "white";
    private final String appId;
    private JSONObject config;
    private b domainsConfig;
    private boolean enableScreenShot;
    private Boolean enableScreenShotByApi;
    private boolean enableWatermark;
    private final FinAppConfig finAppConfig;
    private final String finAppletStoreName;
    private final String frameworkVersion;
    private final Host host;
    private JSONObject plugins;
    private JSONObject preloadRule;
    private boolean showBackToHomePage;
    private d tabBarConfig;
    private e windowConfig;
    private JSONObject watermarkExtra = null;
    private final List<c> initializeCallbacks = new LinkedList();
    private boolean isInitialized = false;

    public static class PreloadRuleItem {
        private final String network = AppConfig.PRELOAD_RULE_NETWORK_WIFI;
        private List<String> packages;

        public String getNetwork() {
            return AppConfig.PRELOAD_RULE_NETWORK_WIFI;
        }

        public List<String> getPackages() {
            return this.packages;
        }

        public String toString() {
            return "PreloadRuleItem{network='wifi', packages=" + this.packages + '}';
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FinAppConfigPriority.values().length];
            a = iArr;
            try {
                iArr[FinAppConfigPriority.GLOBAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FinAppConfigPriority.SPECIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FinAppConfigPriority.APPLET_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class b {
        List<String> a;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public interface c {
        void a(AppConfig appConfig);
    }

    private static class d {
        boolean a;
        String b;
        String c;
        String d;
        String e;
        String f;
        JSONArray g;

        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private static class e {
        String a;
        String b;
        String c;
        String d;
        String e;
        String f;
        String g;
        String h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        JSONObject m;
        boolean n;
        String o;
        boolean p;

        private e() {
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    public AppConfig(Host host) {
        String storeName = host.x().getStoreName();
        String frameworkVersion = host.getC().getFrameworkVersion();
        String appId = host.getAppId();
        if (TextUtils.isEmpty(appId)) {
            throw new IllegalArgumentException("appId must not be empty!");
        }
        if (TextUtils.isEmpty(storeName)) {
            throw new IllegalArgumentException("finAppletStoreName must not be empty!");
        }
        if (TextUtils.isEmpty(frameworkVersion)) {
            throw new IllegalArgumentException("frameworkVersion must not be empty!");
        }
        this.host = host;
        this.appId = appId;
        this.finAppletStoreName = storeName;
        this.frameworkVersion = frameworkVersion;
        this.finAppConfig = host.getFinAppConfig();
    }

    public static String getPath(String str) {
        return getPath(str, false);
    }

    private boolean isInvalidNavigationStyle(String str) {
        return ("default".equals(str) || NAVIGATION_STYLE_CUSTOM.equals(str) || NAVIGATION_STYLE_CUSTOM_V2.equals(str) || NAVIGATION_STYLE_HIDE.equals(str)) ? false : true;
    }

    private boolean isPluginUrl(String str) {
        return str != null && str.startsWith("plugin://");
    }

    public void addOnInitializeCallback(c cVar) {
        if (this.isInitialized) {
            cVar.a(this);
        } else {
            if (this.initializeCallbacks.contains(cVar)) {
                return;
            }
            this.initializeCallbacks.add(cVar);
        }
    }

    public boolean containsPage(String str) {
        e eVar;
        JSONObject jSONObject;
        return (TextUtils.isEmpty(str) || (eVar = this.windowConfig) == null || (jSONObject = eVar.m) == null || jSONObject.optJSONObject(getPath(str)) == null) ? false : true;
    }

    public String getAppId() {
        return this.appId;
    }

    public Boolean getAppletAutoAuthorize() {
        JSONObject jSONObject = this.config;
        if (jSONObject != null && (jSONObject.opt("autoAuthorize") instanceof Boolean)) {
            return Boolean.valueOf(this.config.optBoolean("autoAuthorize"));
        }
        return null;
    }

    public int getBackgroundColor(Context context, String str) {
        JSONObject jSONObjectOptJSONObject;
        int color = getDarkMode() ? ContextCompat.getColor(context, R.color.fin_color_bg_page_auto) : ContextCompat.getColor(context, R.color.finColorAccent);
        e eVar = this.windowConfig;
        if (eVar == null) {
            return color;
        }
        String str2 = eVar.a;
        if (!TextUtils.isEmpty(str2)) {
            color = ColorUtil.parseRGBSafely(str2);
        }
        JSONObject jSONObject = this.windowConfig.m;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) {
            return color;
        }
        String strOptString = jSONObjectOptJSONObject.optString("backgroundColor", str2);
        if (!TextUtils.isEmpty(strOptString)) {
            color = ColorUtil.parseRGBSafely(strOptString);
        }
        JSONObject themeModeConfig = ThemeModeUtil.getThemeModeConfig(context, jSONObjectOptJSONObject);
        if (themeModeConfig == null) {
            return color;
        }
        String strOptString2 = themeModeConfig.optString("backgroundColor", strOptString);
        return !TextUtils.isEmpty(strOptString2) ? ColorUtil.parseRGBSafely(strOptString2) : color;
    }

    public String getBackgroundColorContent(Context context, String str) {
        JSONObject jSONObjectOptJSONObject;
        e eVar = this.windowConfig;
        if (eVar == null) {
            return null;
        }
        String str2 = eVar.b;
        String str3 = TextUtils.isEmpty(str2) ? null : str2;
        JSONObject jSONObject = this.windowConfig.m;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) {
            return str3;
        }
        String strOptString = jSONObjectOptJSONObject.optString("backgroundColorContent");
        if (!TextUtils.isEmpty(strOptString)) {
            str3 = strOptString;
        }
        JSONObject themeModeConfig = ThemeModeUtil.getThemeModeConfig(context, jSONObjectOptJSONObject);
        if (themeModeConfig == null) {
            return str3;
        }
        String strOptString2 = themeModeConfig.optString("backgroundColorContent");
        return !TextUtils.isEmpty(strOptString2) ? strOptString2 : str3;
    }

    public String getBackgroundTextStyle(Context context, String str) {
        JSONObject jSONObjectOptJSONObject;
        e eVar = this.windowConfig;
        if (eVar == null) {
            return COLOR_DARK_GREY;
        }
        String str2 = "light".equals(eVar.c) ? "#99ffffff" : COLOR_DARK_GREY;
        JSONObject jSONObject = this.windowConfig.m;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) {
            return str2;
        }
        String strOptString = jSONObjectOptJSONObject.optString("backgroundTextStyle", str2);
        if (!"#99ffffff".equals(strOptString) && !COLOR_DARK_GREY.equals(strOptString)) {
            strOptString = "light".equals(strOptString) ? "#99ffffff" : COLOR_DARK_GREY;
        }
        JSONObject themeModeConfig = ThemeModeUtil.getThemeModeConfig(context, jSONObjectOptJSONObject);
        if (themeModeConfig == null) {
            return strOptString;
        }
        String strOptString2 = themeModeConfig.optString("backgroundTextStyle", strOptString);
        if ("#99ffffff".equals(strOptString2) || COLOR_DARK_GREY.equals(strOptString2)) {
            return strOptString2;
        }
        return "light".equals(strOptString2) ? "#99ffffff" : COLOR_DARK_GREY;
    }

    public boolean getDarkMode() {
        JSONObject jSONObject = this.config;
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.optBoolean("darkmode", false);
    }

    public List<String> getDomains() {
        b bVar = this.domainsConfig;
        if (bVar == null) {
            return null;
        }
        return bVar.a;
    }

    public boolean getEnableScreenShot() {
        return this.enableScreenShot;
    }

    public boolean getEnableScreenShotIncludeApi() {
        Boolean bool = this.enableScreenShotByApi;
        return bool != null ? bool.booleanValue() : this.enableScreenShot;
    }

    public boolean getEnableWatermark() {
        return this.enableWatermark;
    }

    public String getFinAppletStoreName() {
        return this.finAppletStoreName;
    }

    public String getFinFileAbsolutePath(Context context, String str) {
        if (str.startsWith(FinFileResourceUtil.SCHEME)) {
            return AbsAppletDirProvider.convertFinFilePath(context, this, str);
        }
        return null;
    }

    public File getFrameworkDir(Context context) {
        return c1.c(context, this.finAppletStoreName, this.frameworkVersion);
    }

    public File getFrameworkGameAdaptJs(Context context) {
        return c1.d(context, this.finAppletStoreName, this.frameworkVersion);
    }

    public File getFrameworkGameFrameHtml(Context context) {
        return c1.e(context, this.finAppletStoreName, this.frameworkVersion);
    }

    public File getFrameworkGameServiceJs(Context context) {
        return c1.f(context, this.finAppletStoreName, this.frameworkVersion);
    }

    public File getFrameworkScriptDir(Context context) {
        return c1.g(context, this.finAppletStoreName, this.frameworkVersion);
    }

    public String getFrameworkVersion() {
        return this.frameworkVersion;
    }

    public File getGameJsFile(Context context) {
        return new File(getMiniAppSourcePath(context), "game.js");
    }

    public File getGameJsonFile(Context context) {
        return new File(getMiniAppSourcePath(context), "game.json");
    }

    public String getHandleWebViewPreload(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        e eVar = this.windowConfig;
        if (eVar == null) {
            return HANDLE_WEB_VIEW_PRELOAD_STATIC;
        }
        String str2 = eVar.o;
        String path = getPath(str);
        if (TextUtils.isEmpty(path) || (jSONObject = this.windowConfig.m) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(path)) == null) {
            return str2;
        }
        String strOptString = jSONObjectOptJSONObject.optString("handleWebviewPreload");
        return (HANDLE_WEB_VIEW_PRELOAD_STATIC.equals(strOptString) || "auto".equals(strOptString) || HANDLE_WEB_VIEW_PRELOAD_MANUAL.equals(strOptString)) ? strOptString : str2;
    }

    public File getLocalFile(Context context, String str) {
        String localFileAbsolutePath = getLocalFileAbsolutePath(context, str);
        if (TextUtils.isEmpty(localFileAbsolutePath)) {
            return null;
        }
        return new File(localFileAbsolutePath);
    }

    public String getLocalFileAbsolutePath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.startsWith(FinFileResourceUtil.SCHEME)) {
            return AbsAppletDirProvider.convertFinFilePath(context, this, str);
        }
        if (str.startsWith("./")) {
            str = str.substring(2);
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.getAbsolutePath();
            }
            if (com.finogeeks.lib.applet.m.a.a.a(this.appId)) {
                try {
                    file = d1.c(this.host, str);
                } catch (Throwable th) {
                    FLog.e(TAG, "getStreamLoadAppletResPath error, filePath:" + str, th);
                }
                if (file.exists()) {
                    return file.getAbsolutePath();
                }
            }
            String str2 = getMiniAppSourcePath(context) + StringsKt.removePrefix(str, (CharSequence) "/");
            try {
                File file2 = new File(str2);
                return file2.exists() ? file2.getAbsolutePath() : "";
            } catch (Exception e2) {
                FLog.e(TAG, "getLocalFileAbsolutePath error, filePath:" + str2, e2);
                return "";
            }
        } catch (Exception e3) {
            FLog.e(TAG, "getLocalFileAbsolutePath error, filePath:" + str, e3);
            return "";
        }
    }

    public String getMiniAppFullPackageStreamLoadSourcePath(Context context) {
        return c1.c(context, this.finAppletStoreName, this.frameworkVersion, this.appId).getAbsolutePath();
    }

    public File getMiniAppResourcePath(Context context, String str) {
        return new File(c1.b(context, this.finAppletStoreName, this.frameworkVersion, this.appId), str);
    }

    public String getMiniAppSourcePath(Context context) {
        return c1.b(context, this.finAppletStoreName, this.frameworkVersion, this.appId).getAbsolutePath() + File.separator;
    }

    public String getMiniAppSourcePathWithoutSeparator(Context context) {
        return c1.b(context, this.finAppletStoreName, this.frameworkVersion, this.appId).getAbsolutePath();
    }

    public File getMiniAppSourcePendingFile(Context context, String str) {
        return new File(getMiniAppSourcePath(context), str);
    }

    public String getNavigationBarBackgroundColor(String str) {
        JSONObject jSONObjectOptJSONObject;
        e eVar = this.windowConfig;
        if (eVar == null) {
            return COLOR_000000;
        }
        String str2 = eVar.d;
        if (TextUtils.isEmpty(str2)) {
            str2 = COLOR_000000;
        }
        JSONObject jSONObject = this.windowConfig.m;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) {
            return str2;
        }
        String strOptString = jSONObjectOptJSONObject.optString("navigationBarBackgroundColor", str2);
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = COLOR_000000;
        }
        JSONObject themeModeConfig = ThemeModeUtil.getThemeModeConfig(this.host.getF0(), jSONObjectOptJSONObject);
        if (themeModeConfig == null) {
            return strOptString;
        }
        String strOptString2 = themeModeConfig.optString("navigationBarBackgroundColor", strOptString);
        return TextUtils.isEmpty(strOptString2) ? COLOR_000000 : strOptString2;
    }

    public String getNavigationBarTextStyle(String str) {
        JSONObject jSONObjectOptJSONObject;
        e eVar = this.windowConfig;
        if (eVar == null) {
            return WHITE;
        }
        String str2 = BLACK.equals(eVar.e) ? BLACK : WHITE;
        JSONObject jSONObject = this.windowConfig.m;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) {
            return str2;
        }
        String str3 = BLACK.equals(jSONObjectOptJSONObject.optString("navigationBarTextStyle", str2)) ? BLACK : WHITE;
        JSONObject themeModeConfig = ThemeModeUtil.getThemeModeConfig(this.host.getF0(), jSONObjectOptJSONObject);
        if (themeModeConfig == null) {
            return str3;
        }
        return BLACK.equals(themeModeConfig.optString("navigationBarTextStyle", str3)) ? BLACK : WHITE;
    }

    public String getNavigationBarTitleText(String str) {
        JSONObject jSONObjectOptJSONObject;
        e eVar = this.windowConfig;
        if (eVar == null) {
            return "";
        }
        String str2 = eVar.f;
        JSONObject jSONObject = eVar.m;
        return (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) ? str2 : jSONObjectOptJSONObject.optString("navigationBarTitleText", str2);
    }

    public String getNavigationStyle(String str) {
        e eVar;
        String strOptString;
        if (TextUtils.isEmpty(str) || (eVar = this.windowConfig) == null) {
            return "default";
        }
        JSONObject jSONObject = eVar.m;
        if (jSONObject == null) {
            strOptString = eVar.g;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str));
            if (jSONObjectOptJSONObject == null) {
                strOptString = this.windowConfig.g;
            } else {
                strOptString = jSONObjectOptJSONObject.optString("navigationStyle");
                if (isInvalidNavigationStyle(strOptString)) {
                    strOptString = this.windowConfig.g;
                }
            }
        }
        return isInvalidNavigationStyle(strOptString) ? "default" : strOptString;
    }

    public String getPageOrientation(String str) {
        e eVar;
        String strOptString;
        if (TextUtils.isEmpty(str) || (eVar = this.windowConfig) == null) {
            return PAGE_ORIENTATION_PORTRAIT;
        }
        JSONObject jSONObject = eVar.m;
        if (jSONObject == null) {
            strOptString = eVar.h;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str));
            if (jSONObjectOptJSONObject == null) {
                strOptString = this.windowConfig.h;
            } else {
                strOptString = jSONObjectOptJSONObject.optString("pageOrientation");
                if (!"auto".equals(strOptString) && !PAGE_ORIENTATION_PORTRAIT.equals(strOptString) && !PAGE_ORIENTATION_LANDSCAPE.equals(strOptString)) {
                    strOptString = this.windowConfig.h;
                }
            }
        }
        return ("auto".equals(strOptString) || PAGE_ORIENTATION_PORTRAIT.equals(strOptString) || PAGE_ORIENTATION_LANDSCAPE.equals(strOptString)) ? strOptString : PAGE_ORIENTATION_PORTRAIT;
    }

    public PreloadRuleItem getPreloadRuleItem(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String path = getPath(str);
        if (TextUtils.isEmpty(path) || (jSONObject = this.preloadRule) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(path)) == null) {
            return null;
        }
        try {
            return (PreloadRuleItem) CommonKt.getGSon().fromJson(jSONObjectOptJSONObject.toString(), PreloadRuleItem.class);
        } catch (JsonSyntaxException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String getRootPath() {
        String entryPagePath = this.host.getC().getEntryPagePath();
        if (!TextUtils.isEmpty(entryPagePath)) {
            if (entryPagePath.endsWith(".html")) {
                return entryPagePath;
            }
            return entryPagePath + ".html";
        }
        JSONObject jSONObject = this.config;
        if (jSONObject == null) {
            return "";
        }
        String strOptString = jSONObject.optString("root");
        if (TextUtils.isEmpty(strOptString)) {
            return "";
        }
        return strOptString + ".html";
    }

    public File getStreamLoadFrameworkFile(Context context) {
        return c1.n(context, this.finAppletStoreName, this.frameworkVersion);
    }

    public String getTabBarBackgroundColor() {
        d dVar = this.tabBarConfig;
        return (dVar == null || TextUtils.isEmpty(dVar.d)) ? COLOR_FFFFFF : this.tabBarConfig.d;
    }

    public String getTabBarBorderStyle() {
        d dVar = this.tabBarConfig;
        return getTabBarBorderStyle(dVar != null ? dVar.e : null);
    }

    public List<TabItemInfo> getTabItemList() {
        d dVar = this.tabBarConfig;
        if (dVar == null || dVar.g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = this.tabBarConfig.g.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = this.tabBarConfig.g.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                TabItemInfo tabItemInfo = new TabItemInfo();
                d dVar2 = this.tabBarConfig;
                tabItemInfo.color = dVar2.b;
                tabItemInfo.selectedColor = dVar2.c;
                tabItemInfo.iconPath = jSONObjectOptJSONObject.optString("iconPath");
                tabItemInfo.selectedIconPath = jSONObjectOptJSONObject.optString("selectedIconPath");
                tabItemInfo.text = jSONObjectOptJSONObject.optString("text");
                tabItemInfo.pagePath = jSONObjectOptJSONObject.optString("pagePath");
                if (!TextUtils.isEmpty(tabItemInfo.pagePath)) {
                    tabItemInfo.pagePath += ".html";
                }
                arrayList.add(tabItemInfo);
            }
        }
        return arrayList;
    }

    public JSONObject getWatermarkExtra() {
        return this.watermarkExtra;
    }

    public boolean getWindowFullscreen() {
        e eVar = this.windowConfig;
        if (eVar == null) {
            return false;
        }
        return eVar.p;
    }

    public String getWindowNavigationStyle() {
        e eVar = this.windowConfig;
        if (eVar == null) {
            return "default";
        }
        String str = eVar.g;
        return isInvalidNavigationStyle(str) ? "default" : str;
    }

    public boolean hasRequiredBackgroundAudio() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = this.config;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("requiredBackgroundModes")) == null) {
            return false;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            if ("audio".equals(jSONArrayOptJSONArray.optString(i, null))) {
                return true;
            }
        }
        return false;
    }

    public void initConfig(Context context, Host host, String str) {
        if (this.isInitialized) {
            return;
        }
        this.isInitialized = true;
        FLog.d(TAG, "initConfig:" + str);
        try {
            host.getC().setAppJson(str);
        } catch (Exception e2) {
            FLog.e(TAG, "set app.json to FinAppInfo fail", e2);
        }
        try {
            this.config = new JSONObject(str);
        } catch (JSONException unused) {
            FLog.e(TAG, String.format("config is not JSON format! config=%s", str));
        }
        JSONObject jSONObject = this.config;
        if (jSONObject == null) {
            FLog.e(TAG, "config is not initialized!");
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("window");
        a aVar = null;
        if (jSONObjectOptJSONObject != null) {
            e eVar = new e(aVar);
            this.windowConfig = eVar;
            eVar.a = jSONObjectOptJSONObject.optString("backgroundColor");
            this.windowConfig.b = jSONObjectOptJSONObject.optString("backgroundColorContent");
            this.windowConfig.c = jSONObjectOptJSONObject.optString("backgroundTextStyle");
            this.windowConfig.d = jSONObjectOptJSONObject.optString("navigationBarBackgroundColor");
            this.windowConfig.e = jSONObjectOptJSONObject.optString("navigationBarTextStyle", WHITE);
            this.windowConfig.f = jSONObjectOptJSONObject.optString("navigationBarTitleText");
            this.windowConfig.g = jSONObjectOptJSONObject.optString("navigationStyle");
            this.windowConfig.j = jSONObjectOptJSONObject.optBoolean("enablePullDownRefresh");
            this.windowConfig.l = jSONObjectOptJSONObject.optBoolean("navigationBarHideMoreButton");
            this.windowConfig.k = jSONObjectOptJSONObject.optBoolean("navigationBarHideCloseButton");
            this.windowConfig.h = jSONObjectOptJSONObject.optString("pageOrientation");
            this.windowConfig.i = jSONObjectOptJSONObject.optBoolean("disableBackForwardGesture");
            this.windowConfig.m = jSONObjectOptJSONObject.optJSONObject(f.t);
            this.windowConfig.n = jSONObjectOptJSONObject.optBoolean("homeButton");
            String strOptString = jSONObjectOptJSONObject.optString("handleWebviewPreload");
            if (!HANDLE_WEB_VIEW_PRELOAD_STATIC.equals(strOptString) && !"auto".equals(strOptString) && !HANDLE_WEB_VIEW_PRELOAD_MANUAL.equals(strOptString)) {
                strOptString = HANDLE_WEB_VIEW_PRELOAD_STATIC;
            }
            this.windowConfig.o = strOptString;
            if (host.getC().isOfflineWeb()) {
                this.windowConfig.p = jSONObjectOptJSONObject.optBoolean("fullscreen");
            }
        }
        JSONObject themeModeConfig = ThemeModeUtil.getThemeModeConfig(context, this.config);
        if (themeModeConfig != null && this.windowConfig != null) {
            String strOptString2 = themeModeConfig.optString("navigationBarBackgroundColor");
            if (!TextUtils.isEmpty(strOptString2)) {
                this.windowConfig.d = strOptString2;
            }
            String strOptString3 = themeModeConfig.optString("navigationBarTextStyle");
            if (!TextUtils.isEmpty(strOptString3)) {
                this.windowConfig.e = strOptString3;
            }
            String strOptString4 = themeModeConfig.optString("backgroundColor");
            if (!TextUtils.isEmpty(strOptString4)) {
                this.windowConfig.a = strOptString4;
            }
            String strOptString5 = themeModeConfig.optString("backgroundColorContent");
            if (!TextUtils.isEmpty(strOptString5)) {
                this.windowConfig.b = strOptString5;
            }
            String strOptString6 = themeModeConfig.optString("backgroundTextStyle");
            if (!TextUtils.isEmpty(strOptString6)) {
                this.windowConfig.c = strOptString6;
            }
        }
        JSONObject jSONObjectOptJSONObject2 = this.config.optJSONObject("tabBar");
        if (jSONObjectOptJSONObject2 != null) {
            d dVar = new d(aVar);
            this.tabBarConfig = dVar;
            dVar.a = jSONObjectOptJSONObject2.optBoolean(NAVIGATION_STYLE_CUSTOM);
            this.tabBarConfig.b = jSONObjectOptJSONObject2.optString(TypedValues.Custom.S_COLOR);
            this.tabBarConfig.c = jSONObjectOptJSONObject2.optString("selectedColor");
            this.tabBarConfig.d = jSONObjectOptJSONObject2.optString("backgroundColor");
            this.tabBarConfig.e = jSONObjectOptJSONObject2.optString("borderStyle");
            this.tabBarConfig.f = jSONObjectOptJSONObject2.optString("position");
            this.tabBarConfig.g = jSONObjectOptJSONObject2.optJSONArray("list");
        }
        JSONObject jSONObjectOptJSONObject3 = themeModeConfig != null ? themeModeConfig.optJSONObject("tabBar") : null;
        if (jSONObjectOptJSONObject3 != null && this.tabBarConfig != null) {
            String strOptString7 = jSONObjectOptJSONObject3.optString(TypedValues.Custom.S_COLOR);
            if (!TextUtils.isEmpty(strOptString7)) {
                this.tabBarConfig.b = strOptString7;
            }
            String strOptString8 = jSONObjectOptJSONObject3.optString("selectedColor");
            if (!TextUtils.isEmpty(strOptString8)) {
                this.tabBarConfig.c = strOptString8;
            }
            String strOptString9 = jSONObjectOptJSONObject3.optString("backgroundColor");
            if (!TextUtils.isEmpty(strOptString9)) {
                this.tabBarConfig.d = strOptString9;
            }
            String strOptString10 = jSONObjectOptJSONObject3.optString("borderStyle");
            if (!TextUtils.isEmpty(strOptString10)) {
                this.tabBarConfig.e = strOptString10;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("list");
            if (jSONArrayOptJSONArray != null) {
                this.tabBarConfig.g = jSONArrayOptJSONArray;
            }
        }
        JSONArray jSONArrayOptJSONArray2 = this.config.optJSONArray("domains");
        if (jSONArrayOptJSONArray2 != null) {
            b bVar = new b(aVar);
            this.domainsConfig = bVar;
            bVar.a = q.a(jSONArrayOptJSONArray2);
        }
        this.plugins = this.config.optJSONObject("plugins");
        this.preloadRule = this.config.optJSONObject("preloadRule");
        int i = a.a[this.finAppConfig.getScreenShotPriority().ordinal()];
        if (i == 1 || i == 2) {
            this.enableScreenShot = this.finAppConfig.isEnableScreenShot();
        } else if (i == 3) {
            if (this.config.has("disableRecordScreen")) {
                this.enableScreenShot = !this.config.optBoolean("disableRecordScreen", false);
            } else {
                this.enableScreenShot = this.finAppConfig.isEnableScreenShot();
            }
        }
        int i2 = a.a[this.finAppConfig.getWatermarkPriority().ordinal()];
        if (i2 == 1 || i2 == 2) {
            this.enableWatermark = this.finAppConfig.isEnableWatermark();
        } else if (i2 == 3) {
            JSONObject jSONObjectOptJSONObject4 = this.config.optJSONObject("watermark");
            if (jSONObjectOptJSONObject4 == null || !jSONObjectOptJSONObject4.has(k.g)) {
                this.enableWatermark = this.finAppConfig.isEnableWatermark();
            } else {
                this.enableWatermark = jSONObjectOptJSONObject4.optBoolean(k.g);
                this.watermarkExtra = jSONObjectOptJSONObject4.optJSONObject("extra");
            }
        }
        RefererUtil.b(this.config.optString("referer"));
        Iterator<c> it = this.initializeCallbacks.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        this.initializeCallbacks.clear();
    }

    public boolean isCustomTabBar() {
        d dVar = this.tabBarConfig;
        return dVar != null && dVar.a;
    }

    public boolean isEnableHomeButton(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = this.windowConfig.m;
        return (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null || !jSONObjectOptJSONObject.has("homeButton")) ? this.windowConfig.n : jSONObjectOptJSONObject.optBoolean("homeButton", false);
    }

    public boolean isEnablePullDownRefresh(String str) {
        e eVar;
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(str) || (eVar = this.windowConfig) == null) {
            return false;
        }
        boolean z = eVar.j;
        JSONObject jSONObject = eVar.m;
        return (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) ? z : jSONObjectOptJSONObject.optBoolean("enablePullDownRefresh", z);
    }

    public boolean isHideNavigationBarCloseButton() {
        FinAppConfig.UIConfig uiConfig = this.finAppConfig.getUiConfig();
        return (uiConfig == null || !uiConfig.isHideCapsuleCloseButton()) ? this.host.getC().isHideMiniProgramCloseButton() : uiConfig.isHideCapsuleCloseButton();
    }

    public boolean isHideNavigationBarMoreButton() {
        return this.host.getC().isHideMiniProgramMoreButton();
    }

    public boolean isNavigationBarTitleFixed(String str) {
        e eVar;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(str) || (eVar = this.windowConfig) == null || (jSONObject = eVar.m) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str))) == null) {
            return false;
        }
        return jSONObjectOptJSONObject.optBoolean("navigationBarTitleFixed");
    }

    public boolean isPageDisableBackForwardGesture(String str) {
        if (this.windowConfig == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return this.windowConfig.i;
        }
        e eVar = this.windowConfig;
        JSONObject jSONObject = eVar.m;
        if (jSONObject == null) {
            return eVar.i;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str));
        if (jSONObjectOptJSONObject == null) {
            return this.windowConfig.i;
        }
        return jSONObjectOptJSONObject.has("disableBackForwardGesture") ? jSONObjectOptJSONObject.optBoolean("disableBackForwardGesture") : this.windowConfig.i;
    }

    public boolean isRootPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String rootPath = getRootPath();
        if (TextUtils.isEmpty(rootPath)) {
            return false;
        }
        return str.contains(rootPath);
    }

    public boolean isShowBackToHomePage() {
        return this.showBackToHomePage;
    }

    public boolean isTabBarPage(String str) {
        d dVar;
        JSONArray jSONArray;
        int length;
        if (TextUtils.isEmpty(str) || (dVar = this.tabBarConfig) == null || (jSONArray = dVar.g) == null || (length = jSONArray.length()) < 1) {
            return false;
        }
        String path = getPath(str);
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && path.equals(jSONObjectOptJSONObject.optString("pagePath"))) {
                return true;
            }
        }
        return false;
    }

    public boolean isTopTabBar() {
        d dVar = this.tabBarConfig;
        return dVar != null && "top".equals(dVar.f);
    }

    public String replacePluginUrl(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (!isPluginUrl(str)) {
            return str;
        }
        if (this.plugins == null) {
            return null;
        }
        String strSubstringAfter = StringsKt.substringAfter(str, "plugin://", "");
        if (strSubstringAfter.isEmpty()) {
            return null;
        }
        String strSubstringBefore = StringsKt.substringBefore(strSubstringAfter, "/", "");
        if (strSubstringBefore.isEmpty()) {
            return null;
        }
        String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.substringAfter(strSubstringAfter, "/", ""), (CharSequence) ".html");
        if (strRemoveSuffix.isEmpty() || (jSONObjectOptJSONObject = this.plugins.optJSONObject(strSubstringBefore)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(f.t)) == null) {
            return null;
        }
        String strOptString = jSONObjectOptJSONObject2.optString(strRemoveSuffix);
        if (strOptString.isEmpty()) {
            return null;
        }
        String str2 = "plugin/" + strSubstringBefore + "/" + strOptString;
        if (!str2.endsWith(".html")) {
            str2 = str2 + ".html";
        }
        FLog.d(TAG, "replacePluginUrl result:" + str2);
        return str2;
    }

    public void setEnableScreenShotByApi(boolean z) {
        this.enableScreenShotByApi = Boolean.valueOf(z);
    }

    public void setShowBackToHomePage(boolean z) {
        this.showBackToHomePage = z;
    }

    public static String getPath(String str, boolean z) {
        int iIndexOf;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf2 = str.indexOf("?");
        if (iIndexOf2 > 0) {
            str = str.substring(0, iIndexOf2);
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!z && (iIndexOf = str.indexOf(".")) > 0) {
            str = str.substring(0, iIndexOf);
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static String getTabBarBorderStyle(String str) {
        return WHITE.equals(str) ? COLOR_TAB_BAR_BORDER_WHITE : COLOR_TAB_BAR_BORDER_BLACK;
    }

    public boolean isHideNavigationBarMoreButton(String str) {
        if (isHideNavigationBarMoreButton()) {
            return true;
        }
        e eVar = this.windowConfig;
        if (eVar == null) {
            return false;
        }
        boolean z = eVar.l;
        JSONObject jSONObject = eVar.m;
        if (jSONObject == null) {
            return z;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str));
        return jSONObjectOptJSONObject == null ? z : jSONObjectOptJSONObject.optBoolean("navigationBarHideMoreButton", z);
    }

    public boolean isHideNavigationBarCloseButton(String str) {
        if (isHideNavigationBarCloseButton()) {
            return true;
        }
        e eVar = this.windowConfig;
        if (eVar == null) {
            return false;
        }
        boolean z = eVar.k;
        JSONObject jSONObject = eVar.m;
        if (jSONObject == null) {
            return z;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(getPath(str));
        return jSONObjectOptJSONObject == null ? z : jSONObjectOptJSONObject.optBoolean("navigationBarHideCloseButton", z);
    }
}
