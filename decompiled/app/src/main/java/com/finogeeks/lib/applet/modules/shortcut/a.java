package com.finogeeks.lib.applet.modules.shortcut;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.ColorKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.graphics.drawable.IconCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.ext.g;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.shortcut.ui.ShortcutHintDialog;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShortcutHelper.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a a = new a();

    private a() {
    }

    @JvmStatic
    public static final /* synthetic */ void a(FinAppHomeActivity activity, FinAppInfo appInfo, String appletCurrentPath, CustomShortcutInfo customShortcutInfo) {
        ShortcutHandler shortcutHandler;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(appletCurrentPath, "appletCurrentPath");
        String shortcutHandlerClass = activity.a().getFinAppConfig().getShortcutHandlerClass();
        if (shortcutHandlerClass == null || shortcutHandlerClass.length() == 0) {
            if (Build.VERSION.SDK_INT < 26) {
                a.b(activity, appInfo, appletCurrentPath, customShortcutInfo);
                return;
            } else {
                a.a((Context) activity, appInfo, appletCurrentPath, customShortcutInfo);
                return;
            }
        }
        try {
            Object objNewInstance = Class.forName(shortcutHandlerClass).newInstance();
            if (objNewInstance == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.modules.shortcut.ShortcutHandler");
            }
            shortcutHandler = (ShortcutHandler) objNewInstance;
            if (shortcutHandler != null) {
                shortcutHandler.addToDesktop(activity, appInfo, appletCurrentPath);
            }
        } catch (Exception e) {
            FLog.w("ShortcutHelper", null, e);
            shortcutHandler = null;
        }
    }

    private final void b(Context context, FinAppInfo finAppInfo, String str, CustomShortcutInfo customShortcutInfo) {
        IconCompat iconCompatCreateWithBitmap;
        String string;
        String activityClassName;
        String appType = finAppInfo.getAppType();
        if (appType == null) {
            appType = "";
        }
        if (!Intrinsics.areEqual(appType, "release")) {
            return;
        }
        String appTitle = finAppInfo.getAppTitle();
        if (appTitle == null) {
            appTitle = "";
        }
        if (StringsKt.isBlank(appTitle)) {
            return;
        }
        try {
            String appAvatar = finAppInfo.getAppAvatar();
            if (appAvatar == null) {
                appAvatar = "";
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(ImageLoader.INSTANCE.get(context).getDiskCacheFile(appAvatar).getAbsolutePath());
            iconCompatCreateWithBitmap = IconCompat.createWithBitmap(bitmapDecodeFile != null ? g.a(bitmapDecodeFile, 102400) : null);
        } catch (Exception unused) {
            iconCompatCreateWithBitmap = null;
        }
        String apiServer = finAppInfo.getFinStoreConfig().getApiServer();
        if (customShortcutInfo == null || (string = customShortcutInfo.getSchema()) == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getString(R.string.fin_applet_router_url_scheme));
            sb.append("://applet/appid/");
            String appId = finAppInfo.getAppId();
            if (appId == null) {
                appId = "";
            }
            sb.append(appId);
            sb.append("?path=");
            sb.append(str);
            sb.append("&apiServer=");
            sb.append(apiServer);
            string = sb.toString();
        }
        Intent intent = new Intent();
        String packageName = context.getPackageName();
        if (customShortcutInfo == null || (activityClassName = customShortcutInfo.getActivityClassName()) == null) {
            activityClassName = "com.finogeeks.lib.applet.modules.urlrouter.UrlRouterActivity";
        }
        intent.setComponent(new ComponentName(packageName, activityClassName));
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(string));
        try {
            String appId2 = finAppInfo.getAppId();
            ShortcutInfoCompat.Builder builder = new ShortcutInfoCompat.Builder(context, appId2 != null ? appId2 : "");
            if (iconCompatCreateWithBitmap != null) {
                builder.setIcon(iconCompatCreateWithBitmap);
            }
            ShortcutInfoCompat shortcutInfoCompatBuild = builder.setIntent(intent).setLongLabel(appTitle).setShortLabel(appTitle).build();
            Intrinsics.checkExpressionValueIsNotNull(shortcutInfoCompatBuild, "ShortcutInfoCompat.Build…\n                .build()");
            ShortcutManagerCompat.requestPinShortcut(context, shortcutInfoCompatBuild, null);
            a(context, finAppInfo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void a(Context context, FinAppInfo finAppInfo, String str, CustomShortcutInfo customShortcutInfo) {
        Icon iconCreateWithBitmap;
        String string;
        String activityClassName;
        String appType = finAppInfo.getAppType();
        if (appType == null) {
            appType = "";
        }
        if (!Intrinsics.areEqual(appType, "release")) {
            return;
        }
        String appTitle = finAppInfo.getAppTitle();
        if (appTitle == null) {
            appTitle = "";
        }
        if (StringsKt.isBlank(appTitle)) {
            return;
        }
        try {
            String appAvatar = finAppInfo.getAppAvatar();
            if (appAvatar == null) {
                appAvatar = "";
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(ImageLoader.INSTANCE.get(context).getDiskCacheFile(appAvatar).getAbsolutePath());
            iconCreateWithBitmap = Icon.createWithBitmap(bitmapDecodeFile != null ? g.a(bitmapDecodeFile, 102400) : null);
        } catch (Exception unused) {
            iconCreateWithBitmap = null;
        }
        String apiServer = finAppInfo.getFinStoreConfig().getApiServer();
        if (customShortcutInfo == null || (string = customShortcutInfo.getSchema()) == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getString(R.string.fin_applet_router_url_scheme));
            sb.append("://applet/appid/");
            String appId = finAppInfo.getAppId();
            if (appId == null) {
                appId = "";
            }
            sb.append(appId);
            sb.append("?path=");
            sb.append(str);
            sb.append("&apiServer=");
            sb.append(apiServer);
            string = sb.toString();
        }
        Intent intent = new Intent();
        String packageName = context.getPackageName();
        if (customShortcutInfo == null || (activityClassName = customShortcutInfo.getActivityClassName()) == null) {
            activityClassName = "com.finogeeks.lib.applet.modules.urlrouter.UrlRouterActivity";
        }
        intent.setComponent(new ComponentName(packageName, activityClassName));
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(string));
        try {
            String appId2 = finAppInfo.getAppId();
            if (appId2 == null) {
                appId2 = "";
            }
            ColorKt$$ExternalSyntheticApiModelOutline0.m77m();
            ShortcutInfo.Builder builderM = ColorKt$$ExternalSyntheticApiModelOutline0.m(context, appId2);
            if (iconCreateWithBitmap != null) {
                builderM.setIcon(iconCreateWithBitmap);
            }
            ShortcutInfo shortcutInfoBuild = builderM.setIntent(intent).setLongLabel(appTitle).setShortLabel(appTitle).build();
            Intrinsics.checkExpressionValueIsNotNull(shortcutInfoBuild, "ShortcutInfo.Builder(con…\n                .build()");
            String appId3 = finAppInfo.getAppId();
            boolean zB = b(context, appId3 != null ? appId3 : "");
            ShortcutManager shortcutManagerM63m = ColorKt$$ExternalSyntheticApiModelOutline0.m63m(context.getSystemService(ColorKt$$ExternalSyntheticApiModelOutline0.m$1()));
            if (zB) {
                shortcutManagerM63m.updateShortcuts(CollectionsKt.mutableListOf(shortcutInfoBuild));
            } else {
                shortcutManagerM63m.requestPinShortcut(shortcutInfoBuild, null);
            }
            a(context, finAppInfo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final boolean b(Context context, String str) {
        return a(context, str) != null;
    }

    private final ShortcutInfo a(Context context, String str) {
        Object obj = null;
        if (Build.VERSION.SDK_INT < 25) {
            return null;
        }
        ShortcutManager shortcutManager = ColorKt$$ExternalSyntheticApiModelOutline0.m63m(context.getSystemService(ColorKt$$ExternalSyntheticApiModelOutline0.m$1()));
        Intrinsics.checkExpressionValueIsNotNull(shortcutManager, "shortcutManager");
        List pinnedShortcuts = shortcutManager.getPinnedShortcuts();
        Intrinsics.checkExpressionValueIsNotNull(pinnedShortcuts, "shortcutManager.pinnedShortcuts");
        for (Object obj2 : pinnedShortcuts) {
            ShortcutInfo shortcutInfo = ColorKt$$ExternalSyntheticApiModelOutline0.m(obj2);
            Intrinsics.checkExpressionValueIsNotNull(shortcutInfo, "shortcutInfo");
            if (Intrinsics.areEqual(shortcutInfo.getId(), str)) {
                obj = obj2;
                break;
            }
        }
        return ColorKt$$ExternalSyntheticApiModelOutline0.m(obj);
    }

    private final void a(Context context, FinAppInfo finAppInfo) {
        new ShortcutHintDialog(context, finAppInfo).show();
    }
}
