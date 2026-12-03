package com.finogeeks.lib.applet.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.ui.EasyCameraActivity;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.about.AboutAppletActivity;
import com.finogeeks.lib.applet.modules.applet_scope.config.AppletScopeManagerConfig;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletNoticeManageActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeLocationSettingActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeManageActivity;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.o;
import com.finogeeks.lib.applet.modules.ext.p;
import com.finogeeks.lib.applet.modules.feedback.FeedBackAppletActivity;
import com.finogeeks.lib.applet.modules.feedback.FeedBackCombineHintActivity;
import com.finogeeks.lib.applet.modules.feedback.FeedBackSubmitActivity;
import com.finogeeks.lib.applet.modules.feedback.FeedBackSubmitSuccessActivity;
import com.finogeeks.lib.applet.modules.feedback.FeedBackTypeListActivity;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerActivity;
import com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerData;
import com.finogeeks.lib.applet.modules.store.FinAppletTypeInfoActivity;
import com.finogeeks.lib.applet.modules.webview.WebViewActivity;
import com.finogeeks.lib.applet.p012rest.model.TemplateInfo;
import com.google.android.gms.common.internal.ImagesContract;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Intents.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b\u001a\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u0005H\u0007\u001a\f\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u0005\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u0005\u001a\u0012\u0010\u0012\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\u001a\u0012\u0010\u0014\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\u001a\u0016\u0010\u0015\u001a\u00020\u0013*\u00020\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u001a\u001c\u0010\u0018\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001\u001a\u0012\u0010\u0019\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\u001a\u0012\u0010\u001a\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\u001a$\u0010\u001b\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001\u001a\u001a\u0010\u001e\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0001\u001a\u001a\u0010\u001f\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0001\u001a2\u0010 \u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b\u001a\u001a\u0010 \u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&\u001a<\u0010'\u001a\u00020\u0013*\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\b\b\u0002\u0010.\u001a\u00020\u0001\u001a<\u0010'\u001a\u00020\u0013*\u00020/2\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\b\b\u0002\u0010.\u001a\u00020\u0001\u001aJ\u00100\u001a\u00020\u0013*\u00020(2\u0006\u0010\b\u001a\u00020\u00012\u001a\u00101\u001a\u0016\u0012\u0004\u0012\u000203\u0018\u000102j\n\u0012\u0004\u0012\u000203\u0018\u0001`42\u0006\u00105\u001a\u00020*2\u0006\u00106\u001a\u00020\u00012\n\b\u0002\u00107\u001a\u0004\u0018\u000108\u001a\"\u00109\u001a\u00020\u0013*\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010:\u001a\u00020;\u001aU\u0010<\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\b\u0010=\u001a\u0004\u0018\u00010\u000b2\u0006\u0010>\u001a\u00020\u00012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u00012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010@\u001a\u00020\u0001¢\u0006\u0002\u0010A\"\u0010\u0010\u0000\u001a\u00020\u00018\u0006X\u0087T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {IntentsKt.EXTRA_APP_ID, "", "EXTRA_APP_TITLE", "EXTRA_FIN_APP_INFO", "createAppletScopeSettingActivityIntent", "Landroid/content/Intent;", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "appId", "appTitle", "withSubscriptions", "", "fromOpenSetting", "createEasyCameraActivityIntent", "getAppId", "getAppTitle", "getFinAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "startAboutAppletActivity", "", "startAppletScopeLocationSettingActivity", "startAppletScopeManageActivity", "config", "Lcom/finogeeks/lib/applet/modules/applet_scope/config/AppletScopeManagerConfig;", "startAppletScopeSettingActivity", "startFeedBackAppletActivity", "startFeedBackCombineHintActivity", "startFeedBackSubmitActivity", "type", "subType", "startFeedBackSubmitSuccessActivity", "startFeedBackTypeListActivity", "startFinAppletTypeInfoActivity", "finAppInfo", "isSingleTask", "isSingleProcess", "enableMultiSameApplet", com.umeng.analytics.pro.f.U, "Lcom/finogeeks/lib/applet/model/Error;", "startImageEditeActivityForResult", "Landroid/app/Activity;", "requestCode", "", ImageEditeActivity.EXTRA_FILE_PATH, "cacheDir", "editeMode", "cropScale", "Landroidx/fragment/app/Fragment;", "startMediaViewerActivity", "data", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/modules/mediaviewer/MediaViewerData;", "Lkotlin/collections/ArrayList;", "index", MediaViewerActivity.EXTRA_MEDIA_FILE_CACHE_DIR, "shareElement", "Landroid/view/View;", "startNoticeManagerActivityForResult", "template", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "startWebViewActivity", "disableTbsFromRequest", ImagesContract.URL, ProtocolActivity.EXTRA_TITLE, "pageType", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class IntentsKt {
    public static final String EXTRA_APP_ID = "EXTRA_APP_ID";

    public static final String a(Intent getAppTitle) {
        Intrinsics.checkParameterIsNotNull(getAppTitle, "$this$getAppTitle");
        return getAppTitle.getStringExtra("EXTRA_APP_TITLE");
    }

    public static final FinAppInfo b(Intent getFinAppInfo) {
        Intrinsics.checkParameterIsNotNull(getFinAppInfo, "$this$getFinAppInfo");
        String stringExtra = getFinAppInfo.getStringExtra("EXTRA_FIN_APP_INFO");
        if (stringExtra != null) {
            Intrinsics.checkExpressionValueIsNotNull(stringExtra, "getStringExtra(EXTRA_FIN_APP_INFO) ?: return null");
            try {
                return (FinAppInfo) CommonKt.getGSon().fromJson(stringExtra, FinAppInfo.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static final void c(Context startAppletScopeLocationSettingActivity, String appId) {
        Intrinsics.checkParameterIsNotNull(startAppletScopeLocationSettingActivity, "$this$startAppletScopeLocationSettingActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startAppletScopeLocationSettingActivity.startActivity(p.a(startAppletScopeLocationSettingActivity, AppletScopeLocationSettingActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId)}));
    }

    public static final void d(Context startFeedBackAppletActivity, String appId) {
        Intrinsics.checkParameterIsNotNull(startFeedBackAppletActivity, "$this$startFeedBackAppletActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startFeedBackAppletActivity.startActivity(p.a(startFeedBackAppletActivity, FeedBackAppletActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId)}));
    }

    public static final void e(Context startFeedBackCombineHintActivity, String appId) {
        Intrinsics.checkParameterIsNotNull(startFeedBackCombineHintActivity, "$this$startFeedBackCombineHintActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startFeedBackCombineHintActivity.startActivity(p.a(startFeedBackCombineHintActivity, FeedBackCombineHintActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId)}));
    }

    public static final String getAppId(Intent getAppId) {
        Intrinsics.checkParameterIsNotNull(getAppId, "$this$getAppId");
        return getAppId.getStringExtra(EXTRA_APP_ID);
    }

    public static final Intent a(Context context, String appId, String str, boolean z, boolean z2) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intent intent = new Intent(context, (Class<?>) AppletScopeSettingActivity.class);
        intent.putExtra(EXTRA_APP_ID, appId);
        intent.putExtra("EXTRA_APP_TITLE", str);
        intent.putExtra(AppletScopeSettingActivity.EXTRA_WITH_SUBSCRIPTION, z);
        intent.putExtra(AppletScopeSettingActivity.EXTRA_FROM_OPEN_SETTING, z2);
        return intent;
    }

    public static final void b(Context startAboutAppletActivity, String appId) {
        Intrinsics.checkParameterIsNotNull(startAboutAppletActivity, "$this$startAboutAppletActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startAboutAppletActivity.startActivity(p.a(startAboutAppletActivity, AboutAppletActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId)}));
    }

    public static final void a(Context startAppletScopeSettingActivity, String appId, String str) {
        Intrinsics.checkParameterIsNotNull(startAppletScopeSettingActivity, "$this$startAppletScopeSettingActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        startAppletScopeSettingActivity.startActivity(a(startAppletScopeSettingActivity, appId, str, false, false));
    }

    public static /* synthetic */ void a(Context context, AppletScopeManagerConfig appletScopeManagerConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            appletScopeManagerConfig = null;
        }
        a(context, appletScopeManagerConfig);
    }

    public static final void a(Context startAppletScopeManageActivity, AppletScopeManagerConfig appletScopeManagerConfig) {
        Intrinsics.checkParameterIsNotNull(startAppletScopeManageActivity, "$this$startAppletScopeManageActivity");
        if (appletScopeManagerConfig != null) {
            startAppletScopeManageActivity.startActivity(p.a(startAppletScopeManageActivity, AppletScopeManageActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to("config", CommonKt.getGSon().toJson(appletScopeManagerConfig))}));
        } else {
            startAppletScopeManageActivity.startActivity(p.a(startAppletScopeManageActivity, AppletScopeManageActivity.class, (Pair<String, ? extends Object>[]) new Pair[0]));
        }
    }

    public static final void c(Context startFeedBackTypeListActivity, String appId, String type) {
        Intrinsics.checkParameterIsNotNull(startFeedBackTypeListActivity, "$this$startFeedBackTypeListActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(type, "type");
        startFeedBackTypeListActivity.startActivity(p.a(startFeedBackTypeListActivity, FeedBackTypeListActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId), TuplesKt.to("QUESTION_TYPE", type)}));
    }

    public static final void b(Context startFeedBackSubmitSuccessActivity, String appId, String type) {
        Intrinsics.checkParameterIsNotNull(startFeedBackSubmitSuccessActivity, "$this$startFeedBackSubmitSuccessActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(type, "type");
        startFeedBackSubmitSuccessActivity.startActivity(p.a(startFeedBackSubmitSuccessActivity, FeedBackSubmitSuccessActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId), TuplesKt.to("QUESTION_TYPE", type)}));
    }

    public static /* synthetic */ void a(Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        a(context, str, str2, str3);
    }

    public static final void a(Context startFeedBackSubmitActivity, String appId, String type, String subType) {
        Intrinsics.checkParameterIsNotNull(startFeedBackSubmitActivity, "$this$startFeedBackSubmitActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(subType, "subType");
        startFeedBackSubmitActivity.startActivity(p.a(startFeedBackSubmitActivity, FeedBackSubmitActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId), TuplesKt.to("QUESTION_TYPE", type), TuplesKt.to("QUESTION_SUB_TYPE_KEY", subType)}));
    }

    public static final void a(Context startWebViewActivity, String appId, Boolean bool, String url, String str, String type, String str2, String pageType) {
        Intrinsics.checkParameterIsNotNull(startWebViewActivity, "$this$startWebViewActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(pageType, "pageType");
        startWebViewActivity.startActivity(p.a(startWebViewActivity, WebViewActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId), TuplesKt.to(ImagesContract.URL, url), TuplesKt.to(ProtocolActivity.EXTRA_TITLE, str), TuplesKt.to("type", type), TuplesKt.to("data", str2), TuplesKt.to("disableTbsFromRequest", bool), TuplesKt.to("pageType", pageType)}));
    }

    public static /* synthetic */ void a(Activity activity, String str, ArrayList arrayList, int i, String str2, View view, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            view = null;
        }
        a(activity, str, (ArrayList<MediaViewerData>) arrayList, i, str2, view);
    }

    public static final void a(Activity startMediaViewerActivity, String appId, ArrayList<MediaViewerData> arrayList, int i, String mediaFileCacheDir, View view) {
        Intrinsics.checkParameterIsNotNull(startMediaViewerActivity, "$this$startMediaViewerActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(mediaFileCacheDir, "mediaFileCacheDir");
        Intent intent = new Intent(startMediaViewerActivity, (Class<?>) MediaViewerActivity.class);
        intent.putExtra(EXTRA_APP_ID, appId);
        intent.putParcelableArrayListExtra(MediaViewerActivity.EXTRA_MEDIA_DATA, arrayList);
        intent.putExtra("index", i);
        intent.putExtra(MediaViewerActivity.EXTRA_MEDIA_FILE_CACHE_DIR, mediaFileCacheDir);
        if (view != null) {
            String string = startMediaViewerActivity.getString(R.string.fin_applet_share_element);
            Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_applet_share_element)");
            ActivityCompat.startActivity(startMediaViewerActivity, intent, ActivityOptionsCompat.makeSceneTransitionAnimation(startMediaViewerActivity, view, string).toBundle());
            return;
        }
        startMediaViewerActivity.startActivity(intent);
    }

    public static final Intent a(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intent intent = new Intent(context, (Class<?>) EasyCameraActivity.class);
        intent.putExtra(EXTRA_APP_ID, appId);
        return intent;
    }

    public static final void a(Activity startImageEditeActivityForResult, int i, String appId, String filePath, String cacheDir, String editeMode, String cropScale) {
        Intrinsics.checkParameterIsNotNull(startImageEditeActivityForResult, "$this$startImageEditeActivityForResult");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(cacheDir, "cacheDir");
        Intrinsics.checkParameterIsNotNull(editeMode, "editeMode");
        Intrinsics.checkParameterIsNotNull(cropScale, "cropScale");
        Intent intent = new Intent(startImageEditeActivityForResult, (Class<?>) ImageEditeActivity.class);
        intent.putExtra(EXTRA_APP_ID, appId);
        intent.putExtra(ImageEditeActivity.EXTRA_FILE_PATH, filePath);
        intent.putExtra(ImageEditeActivity.EXTRA_IMG_FILE_CACHE_DIR, cacheDir);
        intent.putExtra(ImageEditeActivity.EXTRA_IMG_EDITE_MODE, editeMode);
        intent.putExtra(ImageEditeActivity.EXTRA_IMG_CROP_SCALE, cropScale);
        startImageEditeActivityForResult.startActivityForResult(intent, i);
    }

    public static final void a(Activity startNoticeManagerActivityForResult, int i, String appId, TemplateInfo template) {
        Intrinsics.checkParameterIsNotNull(startNoticeManagerActivityForResult, "$this$startNoticeManagerActivityForResult");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(template, "template");
        String json = CommonKt.getGSon().toJson(template);
        Intent intent = new Intent(startNoticeManagerActivityForResult, (Class<?>) AppletNoticeManageActivity.class);
        intent.putExtra(EXTRA_APP_ID, appId).putExtra(AppletScopeSettingActivity.EXTRA_TEMPLATE_JSON, json);
        startNoticeManagerActivityForResult.startActivityForResult(intent, i);
    }

    public static final void a(Context startFinAppletTypeInfoActivity, String appId, FinAppInfo finAppInfo, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkParameterIsNotNull(startFinAppletTypeInfoActivity, "$this$startFinAppletTypeInfoActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        startFinAppletTypeInfoActivity.startActivity(p.a(p.a(startFinAppletTypeInfoActivity, FinAppletTypeInfoActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId), TuplesKt.to("EXTRA_FIN_APP_INFO", CommonKt.getGSon().toJson(finAppInfo)), TuplesKt.to("isSingleTask", Boolean.valueOf(z)), TuplesKt.to("isSingleProcess", Boolean.valueOf(z2)), TuplesKt.to("enableMultiSameApplet", Boolean.valueOf(z3))}), 268435456, new o(startFinAppletTypeInfoActivity)));
    }

    public static final void a(Context startFinAppletTypeInfoActivity, String appId, Error error) {
        Intrinsics.checkParameterIsNotNull(startFinAppletTypeInfoActivity, "$this$startFinAppletTypeInfoActivity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(error, "error");
        startFinAppletTypeInfoActivity.startActivity(p.a(p.a(startFinAppletTypeInfoActivity, FinAppletTypeInfoActivity.class, (Pair<String, ? extends Object>[]) new Pair[]{TuplesKt.to(EXTRA_APP_ID, appId), TuplesKt.to(com.umeng.analytics.pro.f.U, error)}), 268435456, new o(startFinAppletTypeInfoActivity)));
    }
}
