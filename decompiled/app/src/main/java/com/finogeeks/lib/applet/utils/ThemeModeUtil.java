package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.about.AboutAppletActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeLocationSettingActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeManageActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.feedback.FeedBackBaseActivity;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerActivity;
import com.finogeeks.lib.applet.modules.store.FinAppletTypeInfoActivity;
import com.finogeeks.lib.applet.modules.webview.WebViewActivity;
import com.finogeeks.lib.applet.service.AppService;
import com.huawei.hms.network.embedded.q2;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ThemeModeUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0015J \u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J&\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\fH\u0007J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$H\u0007J\u0012\u0010&\u001a\u00020'2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010(\u001a\u00020'2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0012\u0010)\u001a\u00020'2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u0010\u0010*\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0004H\u0007J\u0013\u0010-\u001a\u00020\f*\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0002\b.J\u0014\u0010/\u001a\u00020\u000f*\u0002002\u0006\u00101\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/utils/ThemeModeUtil;", "", "()V", "DARK", "", "EVENT_NOTIFY_THEME_CHANGE", "KEY_JSON_THEME", "KEY_THEME_MODE", "LIGHT", "TAG", "hostNightModeMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "checkConfigActivityDarkMode", "", q2.b, "Lcom/finogeeks/lib/applet/modules/base/BaseActivity;", "uiConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "homeAppId", "checkConfigActivityDarkMode$finapplet_release", "checkSystemThemeModeChange", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "appService", "Lcom/finogeeks/lib/applet/service/AppService;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "configActivityDarkMode", "getBottomSheetStyle", "getCurrentThemeMode", "getNightModeString", "uiMode", "getStoredThemeMode", "getThemeModeConfig", "Lorg/json/JSONObject;", "config", "isAutoAdapterDarkMode", "", "isNeedSetDarkMode", "isThemeStyleAuto", "shouldConfig", "storeThemeMode", "themeMode", "getThemeStyleMode", "getThemeStyleMode$finapplet_release", "setLocalNightMode", "Landroidx/appcompat/app/AppCompatActivity;", "nightMode", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ThemeModeUtil {
    public static final String DARK = "dark";
    private static final String EVENT_NOTIFY_THEME_CHANGE = "onThemeUpdate";
    private static final String KEY_JSON_THEME = "__theme__";
    private static final String KEY_THEME_MODE = "theme_mode";
    public static final String LIGHT = "light";
    private static final String TAG = "ThemeModeUtil";
    public static final ThemeModeUtil INSTANCE = new ThemeModeUtil();
    private static final HashMap<String, Integer> hostNightModeMap = new HashMap<>();

    private ThemeModeUtil() {
    }

    public static /* synthetic */ void checkConfigActivityDarkMode$finapplet_release$default(ThemeModeUtil themeModeUtil, BaseActivity baseActivity, FinAppConfig.UIConfig uIConfig, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        themeModeUtil.checkConfigActivityDarkMode$finapplet_release(baseActivity, uIConfig, str);
    }

    @JvmStatic
    public static final void checkSystemThemeModeChange(Context context, AppService appService, AppConfig appConfig) throws JSONException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        if (appConfig.getDarkMode()) {
            String currentThemeMode = getCurrentThemeMode(context);
            String storedThemeMode = getStoredThemeMode(context);
            if (storedThemeMode.length() > 0 && (!Intrinsics.areEqual(currentThemeMode, storedThemeMode))) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("theme", currentThemeMode);
                IJSBridgeEventSender.a.b(appService, EVENT_NOTIFY_THEME_CHANGE, jSONObject.toString(), null, null, 12, null);
            }
            storeThemeMode(context, currentThemeMode);
        }
    }

    @JvmStatic
    public static final void configActivityDarkMode(BaseActivity activity, FinAppConfig.UIConfig uiConfig, String homeAppId) {
        int iIntValue;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        ThemeModeUtil themeModeUtil = INSTANCE;
        int themeStyleMode$finapplet_release = themeModeUtil.getThemeStyleMode$finapplet_release(uiConfig);
        FLog.d$default(TAG, "activity:" + activity.getClass().getSimpleName() + " configActivityDarkMode:" + themeStyleMode$finapplet_release + " uiConfig:" + CommonKt.getGSon().toJson(uiConfig), null, 4, null);
        if (themeStyleMode$finapplet_release == 0) {
            themeModeUtil.setLocalNightMode(activity, 1);
            return;
        }
        if (themeStyleMode$finapplet_release == 1) {
            themeModeUtil.setLocalNightMode(activity, 2);
            return;
        }
        if (themeStyleMode$finapplet_release != 2) {
            return;
        }
        if (activity instanceof FinAppHomeActivity) {
            iIntValue = ((FinAppHomeActivity) activity).getIntent().getIntExtra("hostAppNightMode", AppCompatDelegate.getDefaultNightMode());
            HashMap<String, Integer> map = hostNightModeMap;
            if (homeAppId == null) {
                Intrinsics.throwNpe();
            }
            map.put(homeAppId, Integer.valueOf(iIntValue));
        } else {
            Intent intent = activity.getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "activity.intent");
            Integer num = hostNightModeMap.get(IntentsKt.getAppId(intent));
            iIntValue = num != null ? num.intValue() : AppCompatDelegate.getDefaultNightMode();
        }
        themeModeUtil.setLocalNightMode(activity, iIntValue);
    }

    public static /* synthetic */ void configActivityDarkMode$default(BaseActivity baseActivity, FinAppConfig.UIConfig uIConfig, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        configActivityDarkMode(baseActivity, uIConfig, str);
    }

    @JvmStatic
    public static final int getBottomSheetStyle(FinAppConfig.UIConfig uiConfig, Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return isNeedSetDarkMode(uiConfig, context) ? R.style.FinAppletTheme_BottomSheet_Dark : R.style.FinAppletTheme_BottomSheet;
    }

    @JvmStatic
    public static final String getCurrentThemeMode(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        return (resources.getConfiguration().uiMode & 48) == 32 ? "dark" : "light";
    }

    @JvmStatic
    public static final String getNightModeString(int uiMode) {
        int i = uiMode & 48;
        if (i == 0) {
            return "UNDEFINED";
        }
        if (i != 16) {
            return i != 32 ? "Unknown" : "YES";
        }
        return "NO";
    }

    @JvmStatic
    public static final String getStoredThemeMode(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        String string = context.getSharedPreferences(context.getPackageName(), 0).getString(KEY_THEME_MODE, null);
        return string != null ? string : "";
    }

    @JvmStatic
    public static final JSONObject getThemeModeConfig(Context context, JSONObject config) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(config, "config");
        FinAppConfig.UIConfig uiConfig = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
        if (uiConfig == null || (jSONObjectOptJSONObject = config.optJSONObject(KEY_JSON_THEME)) == null) {
            return null;
        }
        return isNeedSetDarkMode(uiConfig, context) ? jSONObjectOptJSONObject.optJSONObject("dark") : jSONObjectOptJSONObject.optJSONObject("light");
    }

    @Deprecated(message = "使用 isNeedSetDarkMode 判断现在需要设置的主题模式或者isThemeStyleAuto判断是不是跟随系统。 之前的版本此方法false代表设置为浅色，现在false.是可以指定设置暗黑或者浅色")
    @JvmStatic
    public static final boolean isAutoAdapterDarkMode(FinAppConfig.UIConfig uiConfig) {
        return isThemeStyleAuto(uiConfig);
    }

    @JvmStatic
    public static final boolean isNeedSetDarkMode(FinAppConfig.UIConfig uiConfig, Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        int themeStyleMode$finapplet_release = INSTANCE.getThemeStyleMode$finapplet_release(uiConfig);
        return (themeStyleMode$finapplet_release == 2 && Intrinsics.areEqual(getCurrentThemeMode(context), "dark")) || themeStyleMode$finapplet_release == 1;
    }

    @JvmStatic
    public static final boolean isThemeStyleAuto(FinAppConfig.UIConfig uiConfig) {
        return INSTANCE.getThemeStyleMode$finapplet_release(uiConfig) == 2;
    }

    private final void setLocalNightMode(AppCompatActivity appCompatActivity, int i) {
        int defaultNightMode = AppCompatDelegate.getDefaultNightMode();
        FLog.d$default(TAG, "setLocalNightMode: " + i + ", defaultNightMode: " + defaultNightMode, null, 4, null);
        if (i != defaultNightMode) {
            appCompatActivity.getDelegate().setLocalNightMode(i);
        }
    }

    private final boolean shouldConfig(BaseActivity activity) {
        return (activity instanceof AboutAppletActivity) || (activity instanceof AppletScopeLocationSettingActivity) || (activity instanceof AppletScopeManageActivity) || (activity instanceof AppletScopeSettingActivity) || (activity instanceof FeedBackBaseActivity) || (activity instanceof FinAppletTypeInfoActivity) || (activity instanceof WebViewActivity) || (activity instanceof MediaViewerActivity);
    }

    @JvmStatic
    public static final void storeThemeMode(Context context, String themeMode) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(themeMode, "themeMode");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(context.getPackageName(), 0).edit();
        editorEdit.putString(KEY_THEME_MODE, themeMode);
        editorEdit.apply();
    }

    public final void checkConfigActivityDarkMode$finapplet_release(BaseActivity activity, FinAppConfig.UIConfig uiConfig, String homeAppId) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (shouldConfig(activity)) {
            configActivityDarkMode(activity, uiConfig, homeAppId);
        }
    }

    public final int getThemeStyleMode$finapplet_release(FinAppConfig.UIConfig uIConfig) {
        if (uIConfig == null) {
            return 0;
        }
        return uIConfig.getThemeStyle();
    }
}
