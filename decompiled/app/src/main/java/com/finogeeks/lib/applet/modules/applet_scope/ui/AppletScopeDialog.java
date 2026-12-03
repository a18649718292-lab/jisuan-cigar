package com.finogeeks.lib.applet.modules.applet_scope.ui;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.f.e.d;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.lifecycle.LifecycleExtKt;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletScopeRequestCallback;
import com.finogeeks.lib.applet.modules.applet_scope.factory.ScopeDialogCustomHandler;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.finogeeks.lib.applet.modules.ext.a;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.ext.v;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuHelper;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.PrivacyDoc;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.rest.api.b;
import com.finogeeks.lib.applet.sdk.api.IAuthInfoHandler;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.huawei.hms.network.embedded.q2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppletScopeDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r*\u0001-\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0014\u0010@\u001a\u00020A2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010CH\u0002J\b\u0010D\u001a\u00020AH\u0002J\u0010\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0002J\u0010\u0010I\u001a\u00020J2\u0006\u0010G\u001a\u00020HH\u0002J\u0012\u0010K\u001a\u00020A2\b\u0010L\u001a\u0004\u0018\u00010MH\u0014J2\u0010N\u001a\u00020A2\b\u0010O\u001a\u0004\u0018\u00010P2\b\u0010Q\u001a\u0004\u0018\u00010\f2\b\u0010R\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010T\u001a\u00020A2\u0006\u0010U\u001a\u00020VH\u0002J\b\u0010W\u001a\u00020AH\u0014J\b\u0010X\u001a\u00020AH\u0014J\u0010\u0010Y\u001a\u00020A2\u0006\u0010Z\u001a\u00020+H\u0016J\b\u0010[\u001a\u00020AH\u0002J$\u0010\\\u001a\u00020A2\u0006\u0010O\u001a\u00020P2\b\u0010]\u001a\u0004\u0018\u00010\f2\b\u0010^\u001a\u0004\u0018\u00010\fH\u0002J&\u0010_\u001a\u00020A2\b\u0010O\u001a\u0004\u0018\u00010P2\b\u0010]\u001a\u0004\u0018\u00010\f2\b\u0010^\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010`\u001a\u00020AH\u0002J\b\u0010a\u001a\u00020AH\u0002J\b\u0010b\u001a\u00020AH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\n \u001c*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b(\u0010%R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u001a\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001a\u001a\u0004\b2\u0010%R\u001b\u00104\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001a\u001a\u0004\b5\u0010%R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00107\u001a\u0004\u0018\u0001088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u001a\u001a\u0004\b9\u0010:R\u001b\u0010<\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u001a\u001a\u0004\b=\u0010>¨\u0006c"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeDialog;", "Landroid/app/Dialog;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "appletScopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "requestScopeMap", "", "", "", "Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletScopeRequestCallback;", "requestScopeKey", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;Ljava/util/Map;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;)V", "animationDuration", "", "animationInterpolator", "Landroid/view/animation/AccelerateDecelerateInterpolator;", "getAnimationInterpolator", "()Landroid/view/animation/AccelerateDecelerateInterpolator;", "animationInterpolator$delegate", "Lkotlin/Lazy;", "appId", "kotlin.jvm.PlatformType", "authViewConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig;", "getAuthViewConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig;", "authViewConfig$delegate", "inAnimationFromLeft", "Landroid/view/animation/TranslateAnimation;", "getInAnimationFromLeft", "()Landroid/view/animation/TranslateAnimation;", "inAnimationFromLeft$delegate", "inAnimationFromRight", "getInAnimationFromRight", "inAnimationFromRight$delegate", "isInAnimation", "", "lifecycleObserver", "com/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeDialog$lifecycleObserver$2$1", "getLifecycleObserver", "()Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeDialog$lifecycleObserver$2$1;", "lifecycleObserver$delegate", "outAnimationToLeft", "getOutAnimationToLeft", "outAnimationToLeft$delegate", "outAnimationToRight", "getOutAnimationToRight", "outAnimationToRight$delegate", "scopeDialogCustomHandler", "Lcom/finogeeks/lib/applet/modules/applet_scope/factory/ScopeDialogCustomHandler;", "getScopeDialogCustomHandler", "()Lcom/finogeeks/lib/applet/modules/applet_scope/factory/ScopeDialogCustomHandler;", "scopeDialogCustomHandler$delegate", "systemDarkMode", "getSystemDarkMode", "()Z", "systemDarkMode$delegate", "allow", "", "status", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "deny", "getButtonBackground", "Landroid/graphics/drawable/Drawable;", "config", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig$AuthButtonConfig;", "getButtonTextColor", "Landroid/content/res/ColorStateList;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDocLinkClicked", "authInfoHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler;", "docName", "docUrl", "data", "onOrientationChanged", "orientation", "", "onStart", "onStop", "onWindowFocusChanged", "hasFocus", "setAppType", "setAuthInfoWithCustom", "customDocName", "customDocUrl", "setAuthInfoWithDefault", "setNotice", "setScopeInfo", "show", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeDialog extends Dialog {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "systemDarkMode", "getSystemDarkMode()Z")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "lifecycleObserver", "getLifecycleObserver()Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeDialog$lifecycleObserver$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "animationInterpolator", "getAnimationInterpolator()Landroid/view/animation/AccelerateDecelerateInterpolator;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "inAnimationFromLeft", "getInAnimationFromLeft()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "outAnimationToRight", "getOutAnimationToRight()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "inAnimationFromRight", "getInAnimationFromRight()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "outAnimationToLeft", "getOutAnimationToLeft()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "authViewConfig", "getAuthViewConfig()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialog.class), "scopeDialogCustomHandler", "getScopeDialogCustomHandler()Lcom/finogeeks/lib/applet/modules/applet_scope/factory/ScopeDialogCustomHandler;"))};
    private final FragmentActivity activity;
    private final long animationDuration;

    /* JADX INFO: renamed from: animationInterpolator$delegate, reason: from kotlin metadata */
    private final Lazy animationInterpolator;
    private final String appId;
    private final AppletScopeManager appletScopeManager;

    /* JADX INFO: renamed from: authViewConfig$delegate, reason: from kotlin metadata */
    private final Lazy authViewConfig;
    private final FinAppConfig finAppConfig;
    private final FinAppInfo finAppInfo;

    /* JADX INFO: renamed from: inAnimationFromLeft$delegate, reason: from kotlin metadata */
    private final Lazy inAnimationFromLeft;

    /* JADX INFO: renamed from: inAnimationFromRight$delegate, reason: from kotlin metadata */
    private final Lazy inAnimationFromRight;
    private boolean isInAnimation;

    /* JADX INFO: renamed from: lifecycleObserver$delegate, reason: from kotlin metadata */
    private final Lazy lifecycleObserver;

    /* JADX INFO: renamed from: outAnimationToLeft$delegate, reason: from kotlin metadata */
    private final Lazy outAnimationToLeft;

    /* JADX INFO: renamed from: outAnimationToRight$delegate, reason: from kotlin metadata */
    private final Lazy outAnimationToRight;
    private final String requestScopeKey;
    private final Map<String, List<AppletScopeRequestCallback>> requestScopeMap;
    private final AppletScopeBean scopeBean;

    /* JADX INFO: renamed from: scopeDialogCustomHandler$delegate, reason: from kotlin metadata */
    private final Lazy scopeDialogCustomHandler;

    /* JADX INFO: renamed from: systemDarkMode$delegate, reason: from kotlin metadata */
    private final Lazy systemDarkMode;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$setAuthInfoWithCustom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppletScopeDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeDialog$setAuthInfoWithCustom$1", "Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler$IAuthInfoCallback;", "authInfoCallback", "", "authInfo", "Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler$AuthInfo;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class C03011 implements IAuthInfoHandler.IAuthInfoCallback {
        final /* synthetic */ IAuthInfoHandler $authInfoHandler;
        final /* synthetic */ String $customDocName;
        final /* synthetic */ String $customDocUrl;

        C03011(IAuthInfoHandler iAuthInfoHandler, String str, String str2) {
            this.$authInfoHandler = iAuthInfoHandler;
            this.$customDocName = str;
            this.$customDocUrl = str2;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAuthInfoHandler.IAuthInfoCallback
        public void authInfoCallback(final IAuthInfoHandler.AuthInfo authInfo) {
            Intrinsics.checkParameterIsNotNull(authInfo, "authInfo");
            f1.a().post(new Runnable() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$setAuthInfoWithCustom$1$authInfoCallback$1
                @Override // java.lang.Runnable
                public final void run() {
                    String title = authInfo.getTitle();
                    String copyWriting = authInfo.getCopyWriting();
                    if (title == null || title.length() == 0) {
                        ((TextView) AppletScopeDialog.this.findViewById(R.id.finTvAuthNoticeTitle)).setText(R.string.fin_applet_third_userinfo_auth);
                    } else {
                        TextView finTvAuthNoticeTitle = (TextView) AppletScopeDialog.this.findViewById(R.id.finTvAuthNoticeTitle);
                        Intrinsics.checkExpressionValueIsNotNull(finTvAuthNoticeTitle, "finTvAuthNoticeTitle");
                        finTvAuthNoticeTitle.setText(title);
                    }
                    if (copyWriting == null || copyWriting.length() == 0) {
                        AppletScopeDialog.C03011 c03011 = this.this$0;
                        AppletScopeDialog.this.setAuthInfoWithDefault(c03011.$authInfoHandler, c03011.$customDocName, c03011.$customDocUrl);
                        return;
                    }
                    final String strA = u.a(authInfo.getDocName(), u.g(this.this$0.$customDocName));
                    final String strA2 = u.a(authInfo.getDocUrl(), u.g(this.this$0.$customDocUrl));
                    String string = AppletScopeDialog.this.getContext().getString(R.string.fin_applet_complaint);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.string.fin_applet_complaint)");
                    int iIndexOf$default = strA.length() == 0 ? -1 : StringsKt.indexOf$default((CharSequence) copyWriting, strA, 0, false, 6, (Object) null);
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) copyWriting, string, 0, false, 6, (Object) null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(copyWriting);
                    if (strA.length() > 0 && iIndexOf$default != -1 && strA2.length() > 0) {
                        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$setAuthInfoWithCustom$1$authInfoCallback$1.1
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View widget) {
                                Intrinsics.checkParameterIsNotNull(widget, "widget");
                                AppletScopeDialog.C03011 c03012 = AppletScopeDialog$setAuthInfoWithCustom$1$authInfoCallback$1.this.this$0;
                                AppletScopeDialog.onDocLinkClicked$default(AppletScopeDialog.this, c03012.$authInfoHandler, strA, strA2, null, 8, null);
                            }

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public void updateDrawState(TextPaint ds) {
                                Intrinsics.checkParameterIsNotNull(ds, "ds");
                                ds.setColor(AppletScopeDialog.this.getSystemDarkMode() ? AppletScopeDialog.this.getAuthViewConfig().linkDarkColor : AppletScopeDialog.this.getAuthViewConfig().linkLightColor);
                            }
                        }, iIndexOf$default, strA.length() + iIndexOf$default, 33);
                    }
                    if (iIndexOf$default2 != -1) {
                        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$setAuthInfoWithCustom$1$authInfoCallback$1.2
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View widget) {
                                Intrinsics.checkParameterIsNotNull(widget, "widget");
                                FragmentActivity unused = AppletScopeDialog.this.activity;
                                MoreMenuHelper.goToFeedbackPage$finapplet_release$default(MoreMenuHelper.INSTANCE, AppletScopeDialog.this.activity, AppletScopeDialog.this.finAppInfo, null, 4, null);
                            }

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public void updateDrawState(TextPaint ds) {
                                Intrinsics.checkParameterIsNotNull(ds, "ds");
                                ds.setColor(AppletScopeDialog.this.getSystemDarkMode() ? AppletScopeDialog.this.getAuthViewConfig().linkDarkColor : AppletScopeDialog.this.getAuthViewConfig().linkLightColor);
                            }
                        }, iIndexOf$default2, string.length() + iIndexOf$default2, 33);
                    }
                    TextView finTvAuthNotice = (TextView) AppletScopeDialog.this.findViewById(R.id.finTvAuthNotice);
                    Intrinsics.checkExpressionValueIsNotNull(finTvAuthNotice, "finTvAuthNotice");
                    finTvAuthNotice.setMovementMethod(LinkMovementMethod.getInstance());
                    TextView finTvAuthNotice2 = (TextView) AppletScopeDialog.this.findViewById(R.id.finTvAuthNotice);
                    Intrinsics.checkExpressionValueIsNotNull(finTvAuthNotice2, "finTvAuthNotice");
                    finTvAuthNotice2.setText(spannableStringBuilder);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$setAuthInfoWithDefault$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppletScopeDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeDialog$setAuthInfoWithDefault$1", "Landroid/text/style/ClickableSpan;", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class C03021 extends ClickableSpan {
        final /* synthetic */ IAuthInfoHandler $authInfoHandler;
        final /* synthetic */ String $customDocUrl;
        final /* synthetic */ String $guideTitle;
        final /* synthetic */ boolean $isCustomDocValid;

        C03021(boolean z, IAuthInfoHandler iAuthInfoHandler, String str, String str2) {
            this.$isCustomDocValid = z;
            this.$authInfoHandler = iAuthInfoHandler;
            this.$guideTitle = str;
            this.$customDocUrl = str2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            if (this.$isCustomDocValid) {
                AppletScopeDialog.onDocLinkClicked$default(AppletScopeDialog.this, this.$authInfoHandler, this.$guideTitle, this.$customDocUrl, null, 8, null);
                return;
            }
            AppletApi appletApiA = b.a();
            String json = CommonKt.getGSon().toJson(AppletScopeDialog.this.finAppInfo.getFinStoreConfig());
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finAppInfo.finStoreConfig)");
            String appId = AppletScopeDialog.this.finAppInfo.getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            AppletApi.a.b(appletApiA, json, appId, 0L, null, null, 28, null).a(new d<ApiResponse<PrivacyDoc>>(this) { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$setAuthInfoWithDefault$1$onClick$$inlined$enqueueSimple$1
                @Override // com.finogeeks.lib.applet.f.e.d
                public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyDoc>> call, Throwable t) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(t, "t");
                    FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                    Context context = AppletScopeDialog.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    String string = AppletScopeDialog.this.getContext().getString(R.string.fin_applet_no_privacy_info_exists);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…t_no_privacy_info_exists)");
                    v.b(context, string);
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacyDoc>> call, l<ApiResponse<PrivacyDoc>> response) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(response, "response");
                    if (response.d()) {
                        ApiResponse<PrivacyDoc> apiResponseA = response.a();
                        if (apiResponseA == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.PrivacyDoc>");
                        }
                        AppletScopeDialog.C03021 c03021 = this.this$0;
                        AppletScopeDialog appletScopeDialog = AppletScopeDialog.this;
                        IAuthInfoHandler iAuthInfoHandler = c03021.$authInfoHandler;
                        String str = AppletScopeDialog.this.finAppInfo.getAppTitle() + AppletScopeDialog.this.getContext().getString(R.string.fin_applet_privacy_protect_guide);
                        PrivacyDoc data = apiResponseA.getData();
                        appletScopeDialog.onDocLinkClicked(iAuthInfoHandler, str, "", data != null ? data.getHtmlStr() : null);
                        return;
                    }
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.Companion.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    new Throwable(errorMsg);
                    Context context = AppletScopeDialog.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    String string = AppletScopeDialog.this.getContext().getString(R.string.fin_applet_no_privacy_info_exists);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…t_no_privacy_info_exists)");
                    v.b(context, string);
                }
            });
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkParameterIsNotNull(ds, "ds");
            ds.setColor(AppletScopeDialog.this.getSystemDarkMode() ? AppletScopeDialog.this.getAuthViewConfig().linkDarkColor : AppletScopeDialog.this.getAuthViewConfig().linkLightColor);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletScopeDialog(FragmentActivity activity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, AppletScopeManager appletScopeManager, Map<String, List<AppletScopeRequestCallback>> requestScopeMap, String requestScopeKey, AppletScopeBean scopeBean) {
        super(activity, R.style.FinCommonDialogTheme);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(appletScopeManager, "appletScopeManager");
        Intrinsics.checkParameterIsNotNull(requestScopeMap, "requestScopeMap");
        Intrinsics.checkParameterIsNotNull(requestScopeKey, "requestScopeKey");
        Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
        this.activity = activity;
        this.finAppInfo = finAppInfo;
        this.finAppConfig = finAppConfig;
        this.appletScopeManager = appletScopeManager;
        this.requestScopeMap = requestScopeMap;
        this.requestScopeKey = requestScopeKey;
        this.scopeBean = scopeBean;
        this.appId = finAppInfo.getAppId();
        this.systemDarkMode = LazyKt.lazy(new Function0<Boolean>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$systemDarkMode$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2() {
                return Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(this.this$0.activity), "dark");
            }
        });
        this.lifecycleObserver = LazyKt.lazy(new Function0<AppletScopeDialog$lifecycleObserver$2.AnonymousClass1>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$lifecycleObserver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$lifecycleObserver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                return new LifecycleObserverAdapter() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$lifecycleObserver$2.1
                    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
                    public void onDestroy() {
                        AppletScopeDialog$lifecycleObserver$2.this.this$0.dismiss();
                    }
                };
            }
        });
        this.animationInterpolator = LazyKt.lazy(new Function0<AccelerateDecelerateInterpolator>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$animationInterpolator$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AccelerateDecelerateInterpolator invoke() {
                return new AccelerateDecelerateInterpolator();
            }
        });
        this.animationDuration = 300L;
        this.inAnimationFromLeft = LazyKt.lazy(new Function0<TranslateAnimation>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$inAnimationFromLeft$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TranslateAnimation invoke() {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, 0.0f, 0, 0.0f);
                translateAnimation.setInterpolator(this.this$0.getAnimationInterpolator());
                translateAnimation.setDuration(this.this$0.animationDuration);
                return translateAnimation;
            }
        });
        this.outAnimationToRight = LazyKt.lazy(new AppletScopeDialog$outAnimationToRight$2(this));
        this.inAnimationFromRight = LazyKt.lazy(new AppletScopeDialog$inAnimationFromRight$2(this));
        this.outAnimationToLeft = LazyKt.lazy(new Function0<TranslateAnimation>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$outAnimationToLeft$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TranslateAnimation invoke() {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, 0.0f, 0, 0.0f);
                translateAnimation.setInterpolator(this.this$0.getAnimationInterpolator());
                translateAnimation.setDuration(this.this$0.animationDuration);
                return translateAnimation;
            }
        });
        this.authViewConfig = LazyKt.lazy(new Function0<FinAppConfig.UIConfig.AuthViewConfig>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$authViewConfig$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FinAppConfig.UIConfig.AuthViewConfig invoke() {
                FinAppConfig.UIConfig.AuthViewConfig authViewConfig;
                FinAppConfig.UIConfig uiConfig = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
                return (uiConfig == null || (authViewConfig = uiConfig.getAuthViewConfig()) == null) ? new FinAppConfig.UIConfig.AuthViewConfig() : authViewConfig;
            }
        });
        this.scopeDialogCustomHandler = LazyKt.lazy(new Function0<ScopeDialogCustomHandler>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog$scopeDialogCustomHandler$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ScopeDialogCustomHandler invoke() {
                ScopeDialogCustomHandler companion = ScopeDialogCustomHandler.INSTANCE.getInstance(this.this$0.finAppConfig.getScopeDialogCustomHandlerClass());
                if (companion == null) {
                    return null;
                }
                companion.setAllowInvoker$finapplet_release(new AppletScopeDialog$scopeDialogCustomHandler$2$1$1(this.this$0));
                companion.setDenyInvoker$finapplet_release(new AppletScopeDialog$scopeDialogCustomHandler$2$1$2(this.this$0));
                return companion;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void allow(AppletScopeBean.Status status) {
        if (status != null) {
            this.scopeBean.setStatus(status);
            this.appletScopeManager.updateAppletScope(this.scopeBean);
        } else if (this.scopeBean.isLocationBackgroundScope()) {
            ImageView finIvAllowUsing = (ImageView) findViewById(R.id.finIvAllowUsing);
            Intrinsics.checkExpressionValueIsNotNull(finIvAllowUsing, "finIvAllowUsing");
            if (w.b(finIvAllowUsing)) {
                this.scopeBean.setStatus(AppletScopeBean.Status.ALLOW_WHEN_USING);
            } else {
                ImageView finIvAllowBackground = (ImageView) findViewById(R.id.finIvAllowBackground);
                Intrinsics.checkExpressionValueIsNotNull(finIvAllowBackground, "finIvAllowBackground");
                if (w.b(finIvAllowBackground)) {
                    this.scopeBean.setStatus(AppletScopeBean.Status.ALLOW);
                }
            }
            this.appletScopeManager.updateAppletScope(this.scopeBean);
        } else {
            this.scopeBean.setStatus(AppletScopeBean.Status.ALLOW);
            this.appletScopeManager.updateAppletScope(this.scopeBean);
        }
        List<AppletScopeRequestCallback> list = this.requestScopeMap.get(this.requestScopeKey);
        if (list != null) {
            for (AppletScopeRequestCallback appletScopeRequestCallback : list) {
                if (appletScopeRequestCallback != null) {
                    appletScopeRequestCallback.allow(this.scopeBean.isAllow());
                }
            }
        }
        if (list != null) {
            list.clear();
        }
        dismiss();
    }

    static /* synthetic */ void allow$default(AppletScopeDialog appletScopeDialog, AppletScopeBean.Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            status = null;
        }
        appletScopeDialog.allow(status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deny() {
        this.scopeBean.setStatus(AppletScopeBean.Status.DISALLOW);
        this.appletScopeManager.updateAppletScope(this.scopeBean);
        List<AppletScopeRequestCallback> list = this.requestScopeMap.get(this.requestScopeKey);
        if (list != null) {
            for (AppletScopeRequestCallback appletScopeRequestCallback : list) {
                if (appletScopeRequestCallback != null) {
                    appletScopeRequestCallback.allow(false);
                }
            }
        }
        if (list != null) {
            list.clear();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccelerateDecelerateInterpolator getAnimationInterpolator() {
        Lazy lazy = this.animationInterpolator;
        KProperty kProperty = $$delegatedProperties[2];
        return (AccelerateDecelerateInterpolator) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppConfig.UIConfig.AuthViewConfig getAuthViewConfig() {
        Lazy lazy = this.authViewConfig;
        KProperty kProperty = $$delegatedProperties[7];
        return (FinAppConfig.UIConfig.AuthViewConfig) lazy.getValue();
    }

    private final Drawable getButtonBackground(FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig config) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        int iA = m.a((Context) this.activity, 0.5f);
        float fA = m.a(this.activity, config.cornerRadius);
        int[] iArr = {android.R.attr.state_pressed};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(config.pressedBackgroundColor);
        gradientDrawable.setStroke(iA, config.pressedBorderColor);
        gradientDrawable.setCornerRadius(fA);
        stateListDrawable.addState(iArr, gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(config.normalBackgroundColor);
        gradientDrawable2.setStroke(iA, config.normalBorderColor);
        gradientDrawable2.setCornerRadius(fA);
        stateListDrawable.addState(new int[]{-16842919}, gradientDrawable2);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation getInAnimationFromLeft() {
        Lazy lazy = this.inAnimationFromLeft;
        KProperty kProperty = $$delegatedProperties[3];
        return (TranslateAnimation) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation getInAnimationFromRight() {
        Lazy lazy = this.inAnimationFromRight;
        KProperty kProperty = $$delegatedProperties[5];
        return (TranslateAnimation) lazy.getValue();
    }

    private final AppletScopeDialog$lifecycleObserver$2.AnonymousClass1 getLifecycleObserver() {
        Lazy lazy = this.lifecycleObserver;
        KProperty kProperty = $$delegatedProperties[1];
        return (AppletScopeDialog$lifecycleObserver$2.AnonymousClass1) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation getOutAnimationToLeft() {
        Lazy lazy = this.outAnimationToLeft;
        KProperty kProperty = $$delegatedProperties[6];
        return (TranslateAnimation) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation getOutAnimationToRight() {
        Lazy lazy = this.outAnimationToRight;
        KProperty kProperty = $$delegatedProperties[4];
        return (TranslateAnimation) lazy.getValue();
    }

    private final ScopeDialogCustomHandler getScopeDialogCustomHandler() {
        Lazy lazy = this.scopeDialogCustomHandler;
        KProperty kProperty = $$delegatedProperties[8];
        return (ScopeDialogCustomHandler) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getSystemDarkMode() {
        Lazy lazy = this.systemDarkMode;
        KProperty kProperty = $$delegatedProperties[0];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDocLinkClicked(IAuthInfoHandler authInfoHandler, String docName, String docUrl, String data) {
        Boolean boolValueOf;
        if (authInfoHandler != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            boolValueOf = Boolean.valueOf(authInfoHandler.onDocLinkClicked(context, this.finAppInfo, docName, docUrl));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
            Context context2 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            String appId = this.appId;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            IntentsKt.a(context2, appId, this.finAppInfo.isDisableTbs(), u.g(docUrl), (80 & 8) != 0 ? null : docName, (80 & 16) != 0 ? "default" : null, (80 & 32) != 0 ? null : data, (80 & 64) != 0 ? "default" : null);
        }
    }

    static /* synthetic */ void onDocLinkClicked$default(AppletScopeDialog appletScopeDialog, IAuthInfoHandler iAuthInfoHandler, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        appletScopeDialog.onDocLinkClicked(iAuthInfoHandler, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrientationChanged(int orientation) {
        Window window = getWindow();
        if (window != null) {
            WindowKt.updateStatusBar$default(window, this.activity, com.finogeeks.lib.applet.main.b.b(), null, -1, false, false, 32, null);
        }
        if (orientation != 2) {
            Button finBtnDeny = (Button) findViewById(R.id.finBtnDeny);
            Intrinsics.checkExpressionValueIsNotNull(finBtnDeny, "finBtnDeny");
            ViewGroup.LayoutParams layoutParams = finBtnDeny.getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.weight = 1.0f;
            layoutParams2.width = 0;
            ((Button) findViewById(R.id.finBtnDeny)).requestLayout();
            Button finBtnAllow = (Button) findViewById(R.id.finBtnAllow);
            Intrinsics.checkExpressionValueIsNotNull(finBtnAllow, "finBtnAllow");
            ViewGroup.LayoutParams layoutParams3 = finBtnAllow.getLayoutParams();
            if (layoutParams3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.weight = 1.0f;
            layoutParams4.width = 0;
            ((Button) findViewById(R.id.finBtnAllow)).requestLayout();
            return;
        }
        Button finBtnDeny2 = (Button) findViewById(R.id.finBtnDeny);
        Intrinsics.checkExpressionValueIsNotNull(finBtnDeny2, "finBtnDeny");
        ViewGroup.LayoutParams layoutParams5 = finBtnDeny2.getLayoutParams();
        if (layoutParams5 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.weight = 0.0f;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        layoutParams6.width = m.a(context, 200);
        ((Button) findViewById(R.id.finBtnDeny)).requestLayout();
        Button finBtnAllow2 = (Button) findViewById(R.id.finBtnAllow);
        Intrinsics.checkExpressionValueIsNotNull(finBtnAllow2, "finBtnAllow");
        ViewGroup.LayoutParams layoutParams7 = finBtnAllow2.getLayoutParams();
        if (layoutParams7 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
        layoutParams8.weight = 0.0f;
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        layoutParams8.width = m.a(context2, 200);
        ((Button) findViewById(R.id.finBtnAllow)).requestLayout();
    }

    private final void setAppType() {
        if (Intrinsics.areEqual(this.finAppInfo.getAppType(), "release")) {
            TextView finTvAppType = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType, "finTvAppType");
            finTvAppType.setVisibility(8);
            TextView finTvAppType2 = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType2, "finTvAppType");
            finTvAppType2.setText("");
            return;
        }
        String appTypeText = this.finAppInfo.getAppTypeText(getContext());
        if (appTypeText == null || StringsKt.isBlank(appTypeText)) {
            TextView finTvAppType3 = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType3, "finTvAppType");
            finTvAppType3.setVisibility(8);
            TextView finTvAppType4 = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType4, "finTvAppType");
            finTvAppType4.setText("");
            return;
        }
        TextView finTvAppType5 = (TextView) findViewById(R.id.finTvAppType);
        Intrinsics.checkExpressionValueIsNotNull(finTvAppType5, "finTvAppType");
        finTvAppType5.setVisibility(0);
        TextView finTvAppType6 = (TextView) findViewById(R.id.finTvAppType);
        Intrinsics.checkExpressionValueIsNotNull(finTvAppType6, "finTvAppType");
        finTvAppType6.setText(appTypeText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAuthInfoWithCustom(IAuthInfoHandler authInfoHandler, String customDocName, String customDocUrl) {
        TextView finTvAuthNoticeTitle = (TextView) findViewById(R.id.finTvAuthNoticeTitle);
        Intrinsics.checkExpressionValueIsNotNull(finTvAuthNoticeTitle, "finTvAuthNoticeTitle");
        finTvAuthNoticeTitle.setText("");
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        authInfoHandler.customizeAuthInfo(context, this.scopeBean.getScope(), this.finAppInfo, new C03011(authInfoHandler, customDocName, customDocUrl));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAuthInfoWithDefault(IAuthInfoHandler authInfoHandler, String customDocName, String customDocUrl) {
        String string;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        boolean z = (customDocName == null || customDocName.length() == 0 || customDocUrl == null || customDocUrl.length() == 0) ? false : true;
        if (z) {
            string = "《" + customDocName + (char) 12299;
        } else {
            string = getContext().getString(R.string.fin_applet_privacy_protect_guide_title, this.finAppInfo.getAppTitle());
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…tle, finAppInfo.appTitle)");
        }
        String str = string;
        String string2 = getContext().getString(R.string.fin_applet_complaint);
        Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.string.fin_applet_complaint)");
        String strC = this.finAppInfo.getPrivacySettingType() == 2 ? u.c(getContext().getString(R.string.fin_applet_third_userinfo_auth_notice, this.scopeBean.getDesc(this.activity), str, string2), str) : u.c(getContext().getString(R.string.fin_applet_default_userinfo_auth_notice, this.scopeBean.getDesc(this.activity), string2), str);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strC);
        if (this.finAppInfo.getPrivacySettingType() == 2) {
            i = 33;
            spannableStringBuilder = spannableStringBuilder2;
            spannableStringBuilder.setSpan(new C03021(z, authInfoHandler, str, customDocUrl), StringsKt.indexOf$default((CharSequence) strC, str, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) strC, str, 0, false, 6, (Object) null) + str.length(), 33);
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            i = 33;
        }
        FinAppConfig.UIConfig uiConfig = this.finAppConfig.getUiConfig();
        if (uiConfig == null || h.a(Boolean.valueOf(uiConfig.isHideFeedbackAndComplaints()))) {
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.setAuthInfoWithDefault.2
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkParameterIsNotNull(widget, "widget");
                    FragmentActivity unused = AppletScopeDialog.this.activity;
                    MoreMenuHelper.goToFeedbackPage$finapplet_release$default(MoreMenuHelper.INSTANCE, AppletScopeDialog.this.activity, AppletScopeDialog.this.finAppInfo, null, 4, null);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkParameterIsNotNull(ds, "ds");
                    ds.setColor(AppletScopeDialog.this.getSystemDarkMode() ? AppletScopeDialog.this.getAuthViewConfig().linkDarkColor : AppletScopeDialog.this.getAuthViewConfig().linkLightColor);
                }
            }, StringsKt.indexOf$default((CharSequence) strC, string2, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) strC, string2, 0, false, 6, (Object) null) + string2.length(), i);
        }
        TextView finTvAuthNotice = (TextView) findViewById(R.id.finTvAuthNotice);
        Intrinsics.checkExpressionValueIsNotNull(finTvAuthNotice, "finTvAuthNotice");
        finTvAuthNotice.setMovementMethod(LinkMovementMethod.getInstance());
        TextView finTvAuthNotice2 = (TextView) findViewById(R.id.finTvAuthNotice);
        Intrinsics.checkExpressionValueIsNotNull(finTvAuthNotice2, "finTvAuthNotice");
        finTvAuthNotice2.setText(spannableStringBuilder);
    }

    private final void setNotice() {
        if (this.finAppInfo.isLocalApplet() || this.finAppInfo.isLocalInterfaceApplet()) {
            ImageView finIvAuthInfo = (ImageView) findViewById(R.id.finIvAuthInfo);
            Intrinsics.checkExpressionValueIsNotNull(finIvAuthInfo, "finIvAuthInfo");
            finIvAuthInfo.setVisibility(8);
        } else {
            ImageView finIvAuthInfo2 = (ImageView) findViewById(R.id.finIvAuthInfo);
            Intrinsics.checkExpressionValueIsNotNull(finIvAuthInfo2, "finIvAuthInfo");
            finIvAuthInfo2.setVisibility(0);
        }
        ((ImageView) findViewById(R.id.finIvAuthInfo)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.setNotice.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (AppletScopeDialog.this.isInAnimation) {
                    return;
                }
                ViewSwitcher finViewSwitcher = (ViewSwitcher) AppletScopeDialog.this.findViewById(R.id.finViewSwitcher);
                Intrinsics.checkExpressionValueIsNotNull(finViewSwitcher, "finViewSwitcher");
                finViewSwitcher.setInAnimation(AppletScopeDialog.this.getInAnimationFromRight());
                ViewSwitcher finViewSwitcher2 = (ViewSwitcher) AppletScopeDialog.this.findViewById(R.id.finViewSwitcher);
                Intrinsics.checkExpressionValueIsNotNull(finViewSwitcher2, "finViewSwitcher");
                finViewSwitcher2.setOutAnimation(AppletScopeDialog.this.getOutAnimationToLeft());
                AppletScopeDialog.this.isInAnimation = true;
                ((ViewSwitcher) AppletScopeDialog.this.findViewById(R.id.finViewSwitcher)).showNext();
                TextView finTvAuthNotice = (TextView) AppletScopeDialog.this.findViewById(R.id.finTvAuthNotice);
                Intrinsics.checkExpressionValueIsNotNull(finTvAuthNotice, "finTvAuthNotice");
                CharSequence text = finTvAuthNotice.getText();
                Intrinsics.checkExpressionValueIsNotNull(text, "finTvAuthNotice.text");
                if (text.length() > 0) {
                    return;
                }
                StoreManager.a aVar = StoreManager.n;
                Context context = AppletScopeDialog.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
                }
                com.finogeeks.lib.applet.d.filestore.h hVarC = StoreManager.a.a(aVar, (Application) applicationContext, false, 2, null).c();
                String appId = AppletScopeDialog.this.appId;
                Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
                PrivacySetting privacySettingE = hVarC.e(appId);
                String customDocName = privacySettingE != null ? privacySettingE.getCustomDocName() : null;
                String customDocUrl = privacySettingE != null ? privacySettingE.getCustomDocUrl() : null;
                IAuthInfoHandler companion = IAuthInfoHandler.INSTANCE.getInstance(AppletScopeDialog.this.finAppConfig.getAuthInfoHandlerClass());
                if (companion == null) {
                    AppletScopeDialog.this.setAuthInfoWithDefault(null, customDocName, customDocUrl);
                } else {
                    AppletScopeDialog.this.setAuthInfoWithCustom(companion, customDocName, customDocUrl);
                }
            }
        });
        ((ImageView) findViewById(R.id.finIvBack)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.setNotice.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (AppletScopeDialog.this.isInAnimation) {
                    return;
                }
                ViewSwitcher finViewSwitcher = (ViewSwitcher) AppletScopeDialog.this.findViewById(R.id.finViewSwitcher);
                Intrinsics.checkExpressionValueIsNotNull(finViewSwitcher, "finViewSwitcher");
                finViewSwitcher.setInAnimation(AppletScopeDialog.this.getInAnimationFromLeft());
                ViewSwitcher finViewSwitcher2 = (ViewSwitcher) AppletScopeDialog.this.findViewById(R.id.finViewSwitcher);
                Intrinsics.checkExpressionValueIsNotNull(finViewSwitcher2, "finViewSwitcher");
                finViewSwitcher2.setOutAnimation(AppletScopeDialog.this.getOutAnimationToRight());
                AppletScopeDialog.this.isInAnimation = true;
                ((ViewSwitcher) AppletScopeDialog.this.findViewById(R.id.finViewSwitcher)).showPrevious();
            }
        });
    }

    private final void setScopeInfo() {
        TextView finTvDesc = (TextView) findViewById(R.id.finTvDesc);
        Intrinsics.checkExpressionValueIsNotNull(finTvDesc, "finTvDesc");
        AppletScopeBean appletScopeBean = this.scopeBean;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        finTvDesc.setText(appletScopeBean.getDesc(context));
        StoreManager.a aVar = StoreManager.n;
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
        }
        com.finogeeks.lib.applet.d.filestore.h hVarC = StoreManager.a.a(aVar, (Application) applicationContext, false, 2, null).c();
        String appId = this.appId;
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        PrivacySetting privacySettingE = hVarC.e(appId);
        AppletScopeBean appletScopeBean2 = this.scopeBean;
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        String detailDesc = appletScopeBean2.getDetailDesc(context3, privacySettingE, this.finAppConfig.getAuthDescStrategy() == 1, this.finAppInfo.getAppJson());
        TextView finTvDetail = (TextView) findViewById(R.id.finTvDetail);
        Intrinsics.checkExpressionValueIsNotNull(finTvDetail, "finTvDetail");
        finTvDetail.setText(detailDesc);
        if (detailDesc == null || detailDesc.length() == 0) {
            TextView finTvDetail2 = (TextView) findViewById(R.id.finTvDetail);
            Intrinsics.checkExpressionValueIsNotNull(finTvDetail2, "finTvDetail");
            finTvDetail2.setVisibility(8);
        } else {
            TextView finTvDetail3 = (TextView) findViewById(R.id.finTvDetail);
            Intrinsics.checkExpressionValueIsNotNull(finTvDetail3, "finTvDetail");
            finTvDetail3.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        boolean zIsHideTitleAndDescription;
        boolean zIsHideLocationScopeOption;
        boolean zIsHideButton;
        setContentView(R.layout.fin_applet_applet_scope_dialog);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        ((OrientationListenLayout) findViewById(R.id.root)).setOnOrientationChangedListener(new OrientationListenLayout.a() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.onCreate.1
            @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
            public void onOrientationChanged(int orientation) {
                AppletScopeDialog.this.onOrientationChanged(orientation);
            }
        });
        TextView finTvAllowUsing = (TextView) findViewById(R.id.finTvAllowUsing);
        Intrinsics.checkExpressionValueIsNotNull(finTvAllowUsing, "finTvAllowUsing");
        View viewOnCustomView = null;
        finTvAllowUsing.setText(u.a(getContext().getString(R.string.fin_applet_scope_location_allow_using_short), null, 1, null));
        TextView finTvAllowBackground = (TextView) findViewById(R.id.finTvAllowBackground);
        Intrinsics.checkExpressionValueIsNotNull(finTvAllowBackground, "finTvAllowBackground");
        finTvAllowBackground.setText(u.a(getContext().getString(R.string.fin_applet_scope_location_allow_short), null, 1, null));
        TextView finTvTitle = (TextView) findViewById(R.id.finTvTitle);
        Intrinsics.checkExpressionValueIsNotNull(finTvTitle, "finTvTitle");
        finTvTitle.setTextSize(getAuthViewConfig().appletNameTextSize);
        TextView finTvApply = (TextView) findViewById(R.id.finTvApply);
        Intrinsics.checkExpressionValueIsNotNull(finTvApply, "finTvApply");
        finTvApply.setTextSize(getAuthViewConfig().appletNameTextSize);
        TextView finTvDesc = (TextView) findViewById(R.id.finTvDesc);
        Intrinsics.checkExpressionValueIsNotNull(finTvDesc, "finTvDesc");
        finTvDesc.setTextSize(getAuthViewConfig().authorizeTitleTextSize);
        TextView finTvAllowUsing2 = (TextView) findViewById(R.id.finTvAllowUsing);
        Intrinsics.checkExpressionValueIsNotNull(finTvAllowUsing2, "finTvAllowUsing");
        finTvAllowUsing2.setTextSize(getAuthViewConfig().authorizeTitleTextSize);
        TextView finTvAllowBackground2 = (TextView) findViewById(R.id.finTvAllowBackground);
        Intrinsics.checkExpressionValueIsNotNull(finTvAllowBackground2, "finTvAllowBackground");
        finTvAllowBackground2.setTextSize(getAuthViewConfig().authorizeTitleTextSize);
        TextView finTvDetail = (TextView) findViewById(R.id.finTvDetail);
        Intrinsics.checkExpressionValueIsNotNull(finTvDetail, "finTvDetail");
        finTvDetail.setTextSize(getAuthViewConfig().authorizeDescriptionTextSize);
        TextView finTvAuthNoticeTitle = (TextView) findViewById(R.id.finTvAuthNoticeTitle);
        Intrinsics.checkExpressionValueIsNotNull(finTvAuthNoticeTitle, "finTvAuthNoticeTitle");
        finTvAuthNoticeTitle.setTextSize(getAuthViewConfig().agreementTitleTextSize);
        TextView finTvAuthNotice = (TextView) findViewById(R.id.finTvAuthNotice);
        Intrinsics.checkExpressionValueIsNotNull(finTvAuthNotice, "finTvAuthNotice");
        finTvAuthNotice.setTextSize(getAuthViewConfig().agreementDescriptionTextSize);
        if (getSystemDarkMode()) {
            ((TextView) findViewById(R.id.finTvTitle)).setTextColor(getAuthViewConfig().appletNameDarkColor);
            ((TextView) findViewById(R.id.finTvApply)).setTextColor(getAuthViewConfig().appletNameDarkColor);
            ((TextView) findViewById(R.id.finTvDesc)).setTextColor(getAuthViewConfig().authorizeTitleDarkColor);
            ((TextView) findViewById(R.id.finTvAllowUsing)).setTextColor(getAuthViewConfig().authorizeTitleDarkColor);
            ((TextView) findViewById(R.id.finTvAllowBackground)).setTextColor(getAuthViewConfig().authorizeTitleDarkColor);
            ((TextView) findViewById(R.id.finTvDetail)).setTextColor(getAuthViewConfig().authorizeDescriptionDarkColor);
            ((TextView) findViewById(R.id.finTvAuthNoticeTitle)).setTextColor(getAuthViewConfig().agreementTitleDarkColor);
            ((TextView) findViewById(R.id.finTvAuthNotice)).setTextColor(getAuthViewConfig().agreementDescriptionDarkColor);
            ((ImageView) findViewById(R.id.finIvAuthInfo)).setImageResource(getAuthViewConfig().agreementDarkImage);
            ((ImageView) findViewById(R.id.finIvAllowUsing)).setImageResource(getAuthViewConfig().authorizeSelectedDarkImage);
            ((ImageView) findViewById(R.id.finIvAllowBackground)).setImageResource(getAuthViewConfig().authorizeSelectedDarkImage);
            Button button = (Button) findViewById(R.id.finBtnDeny);
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig = getAuthViewConfig().rejectButtonDarkConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig, "authViewConfig.rejectButtonDarkConfig");
            button.setTextColor(getButtonTextColor(authButtonConfig));
            Button finBtnDeny = (Button) findViewById(R.id.finBtnDeny);
            Intrinsics.checkExpressionValueIsNotNull(finBtnDeny, "finBtnDeny");
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig2 = getAuthViewConfig().rejectButtonDarkConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig2, "authViewConfig.rejectButtonDarkConfig");
            finBtnDeny.setBackground(getButtonBackground(authButtonConfig2));
            Button button2 = (Button) findViewById(R.id.finBtnAllow);
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig3 = getAuthViewConfig().allowButtonDarkConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig3, "authViewConfig.allowButtonDarkConfig");
            button2.setTextColor(getButtonTextColor(authButtonConfig3));
            Button finBtnAllow = (Button) findViewById(R.id.finBtnAllow);
            Intrinsics.checkExpressionValueIsNotNull(finBtnAllow, "finBtnAllow");
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig4 = getAuthViewConfig().allowButtonDarkConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig4, "authViewConfig.allowButtonDarkConfig");
            finBtnAllow.setBackground(getButtonBackground(authButtonConfig4));
        } else {
            ((TextView) findViewById(R.id.finTvTitle)).setTextColor(getAuthViewConfig().appletNameLightColor);
            ((TextView) findViewById(R.id.finTvApply)).setTextColor(getAuthViewConfig().appletNameLightColor);
            ((TextView) findViewById(R.id.finTvDesc)).setTextColor(getAuthViewConfig().authorizeTitleLightColor);
            ((TextView) findViewById(R.id.finTvAllowUsing)).setTextColor(getAuthViewConfig().authorizeTitleLightColor);
            ((TextView) findViewById(R.id.finTvAllowBackground)).setTextColor(getAuthViewConfig().authorizeTitleLightColor);
            ((TextView) findViewById(R.id.finTvDetail)).setTextColor(getAuthViewConfig().authorizeDescriptionLightColor);
            ((TextView) findViewById(R.id.finTvAuthNoticeTitle)).setTextColor(getAuthViewConfig().agreementTitleLightColor);
            ((TextView) findViewById(R.id.finTvAuthNotice)).setTextColor(getAuthViewConfig().agreementDescriptionLightColor);
            ((ImageView) findViewById(R.id.finIvAuthInfo)).setImageResource(getAuthViewConfig().agreementLightImage);
            ((ImageView) findViewById(R.id.finIvAllowUsing)).setImageResource(getAuthViewConfig().authorizeSelectedLightImage);
            ((ImageView) findViewById(R.id.finIvAllowBackground)).setImageResource(getAuthViewConfig().authorizeSelectedLightImage);
            Button button3 = (Button) findViewById(R.id.finBtnDeny);
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig5 = getAuthViewConfig().rejectButtonLightConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig5, "authViewConfig.rejectButtonLightConfig");
            button3.setTextColor(getButtonTextColor(authButtonConfig5));
            Button finBtnDeny2 = (Button) findViewById(R.id.finBtnDeny);
            Intrinsics.checkExpressionValueIsNotNull(finBtnDeny2, "finBtnDeny");
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig6 = getAuthViewConfig().rejectButtonLightConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig6, "authViewConfig.rejectButtonLightConfig");
            finBtnDeny2.setBackground(getButtonBackground(authButtonConfig6));
            Button button4 = (Button) findViewById(R.id.finBtnAllow);
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig7 = getAuthViewConfig().allowButtonLightConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig7, "authViewConfig.allowButtonLightConfig");
            button4.setTextColor(getButtonTextColor(authButtonConfig7));
            Button finBtnAllow2 = (Button) findViewById(R.id.finBtnAllow);
            Intrinsics.checkExpressionValueIsNotNull(finBtnAllow2, "finBtnAllow");
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig8 = getAuthViewConfig().allowButtonLightConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig8, "authViewConfig.allowButtonLightConfig");
            finBtnAllow2.setBackground(getButtonBackground(authButtonConfig8));
        }
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        RoundedImageView finIvAvatar = (RoundedImageView) findViewById(R.id.finIvAvatar);
        Intrinsics.checkExpressionValueIsNotNull(finIvAvatar, "finIvAvatar");
        ImageLoaderKt.loadImage(context, finIvAvatar, this.finAppInfo.getAppAvatar());
        String strG = u.g(this.finAppInfo.getAppTitle());
        if (strG.length() == 0) {
            TextView finTvTitle2 = (TextView) findViewById(R.id.finTvTitle);
            Intrinsics.checkExpressionValueIsNotNull(finTvTitle2, "finTvTitle");
            finTvTitle2.setText(u.a("小程序", null, 1, null));
        } else {
            TextView finTvTitle3 = (TextView) findViewById(R.id.finTvTitle);
            Intrinsics.checkExpressionValueIsNotNull(finTvTitle3, "finTvTitle");
            finTvTitle3.setText(strG);
        }
        setAppType();
        setScopeInfo();
        setNotice();
        if (this.scopeBean.isLocationBackgroundScope()) {
            LinearLayout finLlLocationBackground = (LinearLayout) findViewById(R.id.finLlLocationBackground);
            Intrinsics.checkExpressionValueIsNotNull(finLlLocationBackground, "finLlLocationBackground");
            finLlLocationBackground.setVisibility(0);
            ImageView finIvAllowUsing = (ImageView) findViewById(R.id.finIvAllowUsing);
            Intrinsics.checkExpressionValueIsNotNull(finIvAllowUsing, "finIvAllowUsing");
            finIvAllowUsing.setVisibility(8);
            ImageView finIvAllowBackground = (ImageView) findViewById(R.id.finIvAllowBackground);
            Intrinsics.checkExpressionValueIsNotNull(finIvAllowBackground, "finIvAllowBackground");
            finIvAllowBackground.setVisibility(0);
            ((RelativeLayout) findViewById(R.id.finRlAllowUsing)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.onCreate.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageView finIvAllowUsing2 = (ImageView) AppletScopeDialog.this.findViewById(R.id.finIvAllowUsing);
                    Intrinsics.checkExpressionValueIsNotNull(finIvAllowUsing2, "finIvAllowUsing");
                    finIvAllowUsing2.setVisibility(0);
                    ImageView finIvAllowBackground2 = (ImageView) AppletScopeDialog.this.findViewById(R.id.finIvAllowBackground);
                    Intrinsics.checkExpressionValueIsNotNull(finIvAllowBackground2, "finIvAllowBackground");
                    finIvAllowBackground2.setVisibility(8);
                }
            });
            ((RelativeLayout) findViewById(R.id.finRlAllowBackground)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.onCreate.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageView finIvAllowUsing2 = (ImageView) AppletScopeDialog.this.findViewById(R.id.finIvAllowUsing);
                    Intrinsics.checkExpressionValueIsNotNull(finIvAllowUsing2, "finIvAllowUsing");
                    finIvAllowUsing2.setVisibility(8);
                    ImageView finIvAllowBackground2 = (ImageView) AppletScopeDialog.this.findViewById(R.id.finIvAllowBackground);
                    Intrinsics.checkExpressionValueIsNotNull(finIvAllowBackground2, "finIvAllowBackground");
                    finIvAllowBackground2.setVisibility(0);
                }
            });
        }
        ((Button) findViewById(R.id.finBtnDeny)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.onCreate.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppletScopeDialog.this.deny();
            }
        });
        ((Button) findViewById(R.id.finBtnAllow)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.onCreate.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppletScopeDialog.allow$default(AppletScopeDialog.this, null, 1, null);
            }
        });
        ((RelativeLayout) findViewById(R.id.finRlAuthNotice)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog.onCreate.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        ScopeDialogCustomHandler scopeDialogCustomHandler = getScopeDialogCustomHandler();
        if (scopeDialogCustomHandler != null) {
            Context context2 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            zIsHideTitleAndDescription = scopeDialogCustomHandler.isHideTitleAndDescription(context2, this.finAppInfo, this.scopeBean);
        } else {
            zIsHideTitleAndDescription = false;
        }
        ScopeDialogCustomHandler scopeDialogCustomHandler2 = getScopeDialogCustomHandler();
        if (scopeDialogCustomHandler2 != null) {
            Context context3 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            zIsHideLocationScopeOption = scopeDialogCustomHandler2.isHideLocationScopeOption(context3, this.finAppInfo, this.scopeBean);
        } else {
            zIsHideLocationScopeOption = false;
        }
        ScopeDialogCustomHandler scopeDialogCustomHandler3 = getScopeDialogCustomHandler();
        if (scopeDialogCustomHandler3 != null) {
            Context context4 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context4, "context");
            zIsHideButton = scopeDialogCustomHandler3.isHideButton(context4, this.finAppInfo, this.scopeBean);
        } else {
            zIsHideButton = false;
        }
        if (zIsHideTitleAndDescription) {
            TextView finTvDesc2 = (TextView) findViewById(R.id.finTvDesc);
            Intrinsics.checkExpressionValueIsNotNull(finTvDesc2, "finTvDesc");
            finTvDesc2.setVisibility(8);
            TextView finTvDetail2 = (TextView) findViewById(R.id.finTvDetail);
            Intrinsics.checkExpressionValueIsNotNull(finTvDetail2, "finTvDetail");
            finTvDetail2.setVisibility(8);
        } else {
            TextView finTvDesc3 = (TextView) findViewById(R.id.finTvDesc);
            Intrinsics.checkExpressionValueIsNotNull(finTvDesc3, "finTvDesc");
            finTvDesc3.setVisibility(0);
            TextView finTvDetail3 = (TextView) findViewById(R.id.finTvDetail);
            Intrinsics.checkExpressionValueIsNotNull(finTvDetail3, "finTvDetail");
            finTvDetail3.setVisibility(0);
        }
        if (zIsHideLocationScopeOption) {
            LinearLayout finLlLocationBackground2 = (LinearLayout) findViewById(R.id.finLlLocationBackground);
            Intrinsics.checkExpressionValueIsNotNull(finLlLocationBackground2, "finLlLocationBackground");
            finLlLocationBackground2.setVisibility(8);
        }
        if (zIsHideButton) {
            LinearLayout finLlButton = (LinearLayout) findViewById(R.id.finLlButton);
            Intrinsics.checkExpressionValueIsNotNull(finLlButton, "finLlButton");
            finLlButton.setVisibility(8);
        } else {
            LinearLayout finLlButton2 = (LinearLayout) findViewById(R.id.finLlButton);
            Intrinsics.checkExpressionValueIsNotNull(finLlButton2, "finLlButton");
            finLlButton2.setVisibility(0);
        }
        ScopeDialogCustomHandler scopeDialogCustomHandler4 = getScopeDialogCustomHandler();
        if (scopeDialogCustomHandler4 != null) {
            Context context5 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context5, "context");
            viewOnCustomView = scopeDialogCustomHandler4.onCustomView(context5, this.finAppInfo, this.scopeBean);
        }
        if (viewOnCustomView == null) {
            FrameLayout finFlCustom = (FrameLayout) findViewById(R.id.finFlCustom);
            Intrinsics.checkExpressionValueIsNotNull(finFlCustom, "finFlCustom");
            finFlCustom.setVisibility(8);
        } else {
            ((FrameLayout) findViewById(R.id.finFlCustom)).addView(viewOnCustomView);
            FrameLayout finFlCustom2 = (FrameLayout) findViewById(R.id.finFlCustom);
            Intrinsics.checkExpressionValueIsNotNull(finFlCustom2, "finFlCustom");
            finFlCustom2.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        LifecycleExtKt.getLifecycleRegistry(this.activity).addObserver(getLifecycleObserver());
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        LifecycleExtKt.getLifecycleRegistry(this.activity).removeObserver(getLifecycleObserver());
        this.requestScopeMap.remove(this.requestScopeKey);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            onOrientationChanged(resources.getConfiguration().orientation);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (a.d(this.activity)) {
            return;
        }
        super.show();
    }

    private final ColorStateList getButtonTextColor(FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig config) {
        return new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[]{-16842919}}, new int[]{config.pressedTextColor, config.normalTextColor});
    }
}
