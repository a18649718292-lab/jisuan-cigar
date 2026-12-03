package com.finogeeks.lib.applet.modules.applet_scope.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.lifecycle.LifecycleExtKt;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeChannelRVAdapter;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletSubscribeDialogCallback;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelAuthInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateInfo;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.huawei.hms.network.embedded.q2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: AppletSubscribeMessageDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\b\f\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t*\u0001-\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0018\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020CH\u0002J\b\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020EH\u0002J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0002J\u0018\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020+H\u0002J\u0010\u0010L\u001a\u00020M2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010N\u001a\u00020E2\u0006\u0010O\u001a\u00020\bH\u0002J\b\u0010P\u001a\u00020EH\u0002J\b\u0010Q\u001a\u00020EH\u0002J\u0012\u0010R\u001a\u00020E2\b\u0010S\u001a\u0004\u0018\u00010TH\u0014J\u0010\u0010U\u001a\u00020E2\u0006\u0010V\u001a\u00020@H\u0002J\b\u0010W\u001a\u00020EH\u0014J\b\u0010X\u001a\u00020EH\u0014J\u0010\u0010Y\u001a\u00020E2\u0006\u0010Z\u001a\u00020+H\u0016J\b\u0010[\u001a\u00020EH\u0002J\b\u0010\\\u001a\u00020EH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0015\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0015\u001a\u0004\b(\u0010%R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0015\u001a\u0004\b2\u0010%R\u001b\u00104\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0015\u001a\u0004\b5\u0010%R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020\b0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:09X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010;\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u0015\u001a\u0004\b<\u0010=R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletSubscribeMessageDialog;", "Landroid/app/Dialog;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "tmplList", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "callback", "Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletSubscribeDialogCallback;", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;Ljava/util/List;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletSubscribeDialogCallback;)V", "animationDuration", "", "animationInterpolator", "Landroid/view/animation/AccelerateDecelerateInterpolator;", "getAnimationInterpolator", "()Landroid/view/animation/AccelerateDecelerateInterpolator;", "animationInterpolator$delegate", "Lkotlin/Lazy;", "authViewConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig;", "getAuthViewConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig;", "authViewConfig$delegate", "channelItems", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateChannelAuthInfo;", "channelRVAdapter", "Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletNoticeChannelRVAdapter;", "currentTemplateInfo", "finalTmpAuthList", "inAnimationFromLeft", "Landroid/view/animation/TranslateAnimation;", "getInAnimationFromLeft", "()Landroid/view/animation/TranslateAnimation;", "inAnimationFromLeft$delegate", "inAnimationFromRight", "getInAnimationFromRight", "inAnimationFromRight$delegate", "isInAnimation", "", "lifecycleObserver", "com/finogeeks/lib/applet/modules/applet_scope/ui/AppletSubscribeMessageDialog$lifecycleObserver$2$1", "getLifecycleObserver", "()Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletSubscribeMessageDialog$lifecycleObserver$2$1;", "lifecycleObserver$delegate", "outAnimationToLeft", "getOutAnimationToLeft", "outAnimationToLeft$delegate", "outAnimationToRight", "getOutAnimationToRight", "outAnimationToRight$delegate", "showTmpList", "showTmpTitleMap", "", "", "systemDarkMode", "getSystemDarkMode", "()Z", "systemDarkMode$delegate", "adjustAlpha", "", TypedValues.Custom.S_COLOR, "factor", "", "allow", "", "deny", "getButtonBackground", "Landroid/graphics/drawable/StateListDrawable;", "config", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig$AuthButtonConfig;", "addDisableState", "getButtonTextColor", "Landroid/content/res/ColorStateList;", "gotoSecondSwitcher", "templateInfo", "handleNoticeAuthResult", "handleTemplateList", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onOrientationChanged", "orientation", "onStart", "onStop", "onWindowFocusChanged", "hasFocus", "setupAuthViews", "updateViewsAfterUpdateAuth", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletSubscribeMessageDialog extends Dialog {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "systemDarkMode", "getSystemDarkMode()Z")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "lifecycleObserver", "getLifecycleObserver()Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletSubscribeMessageDialog$lifecycleObserver$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "animationInterpolator", "getAnimationInterpolator()Landroid/view/animation/AccelerateDecelerateInterpolator;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "inAnimationFromLeft", "getInAnimationFromLeft()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "outAnimationToRight", "getOutAnimationToRight()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "inAnimationFromRight", "getInAnimationFromRight()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "outAnimationToLeft", "getOutAnimationToLeft()Landroid/view/animation/TranslateAnimation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletSubscribeMessageDialog.class), "authViewConfig", "getAuthViewConfig()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$AuthViewConfig;"))};
    private final FragmentActivity activity;
    private final long animationDuration;

    /* JADX INFO: renamed from: animationInterpolator$delegate, reason: from kotlin metadata */
    private final Lazy animationInterpolator;

    /* JADX INFO: renamed from: authViewConfig$delegate, reason: from kotlin metadata */
    private final Lazy authViewConfig;
    private final AppletSubscribeDialogCallback callback;
    private final List<TemplateChannelAuthInfo> channelItems;
    private AppletNoticeChannelRVAdapter channelRVAdapter;
    private TemplateInfo currentTemplateInfo;
    private final FinAppConfig finAppConfig;
    private final FinAppInfo finAppInfo;
    private final List<TemplateInfo> finalTmpAuthList;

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
    private final List<TemplateInfo> showTmpList;
    private final Map<String, String> showTmpTitleMap;

    /* JADX INFO: renamed from: systemDarkMode$delegate, reason: from kotlin metadata */
    private final Lazy systemDarkMode;
    private final List<TemplateInfo> tmplList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletSubscribeMessageDialog(FragmentActivity activity, FinAppInfo finAppInfo, List<TemplateInfo> tmplList, FinAppConfig finAppConfig, AppletSubscribeDialogCallback callback) {
        super(activity, R.style.FinCommonDialogTheme);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(tmplList, "tmplList");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.activity = activity;
        this.finAppInfo = finAppInfo;
        this.tmplList = tmplList;
        this.finAppConfig = finAppConfig;
        this.callback = callback;
        this.systemDarkMode = LazyKt.lazy(new Function0<Boolean>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$systemDarkMode$2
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
        this.showTmpTitleMap = new LinkedHashMap();
        this.showTmpList = new ArrayList();
        this.finalTmpAuthList = new ArrayList();
        this.channelItems = new ArrayList();
        this.lifecycleObserver = LazyKt.lazy(new Function0<AppletSubscribeMessageDialog$lifecycleObserver$2.AnonymousClass1>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$lifecycleObserver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$lifecycleObserver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                return new LifecycleObserverAdapter() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$lifecycleObserver$2.1
                    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
                    public void onDestroy() {
                        AppletSubscribeMessageDialog$lifecycleObserver$2.this.this$0.dismiss();
                    }
                };
            }
        });
        this.animationInterpolator = LazyKt.lazy(new Function0<AccelerateDecelerateInterpolator>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$animationInterpolator$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AccelerateDecelerateInterpolator invoke() {
                return new AccelerateDecelerateInterpolator();
            }
        });
        this.animationDuration = 300L;
        this.inAnimationFromLeft = LazyKt.lazy(new Function0<TranslateAnimation>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$inAnimationFromLeft$2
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
        this.outAnimationToRight = LazyKt.lazy(new AppletSubscribeMessageDialog$outAnimationToRight$2(this));
        this.inAnimationFromRight = LazyKt.lazy(new AppletSubscribeMessageDialog$inAnimationFromRight$2(this));
        this.outAnimationToLeft = LazyKt.lazy(new Function0<TranslateAnimation>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$outAnimationToLeft$2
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
        this.authViewConfig = LazyKt.lazy(new Function0<FinAppConfig.UIConfig.AuthViewConfig>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog$authViewConfig$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FinAppConfig.UIConfig.AuthViewConfig invoke() {
                FinAppConfig.UIConfig.AuthViewConfig authViewConfig;
                FinAppConfig.UIConfig uiConfig = this.this$0.finAppConfig.getUiConfig();
                return (uiConfig == null || (authViewConfig = uiConfig.getAuthViewConfig()) == null) ? new FinAppConfig.UIConfig.AuthViewConfig() : authViewConfig;
            }
        });
    }

    private final int adjustAlpha(int color, float factor) {
        return Color.argb(RangesKt.coerceIn((int) (Color.alpha(color) * factor), 0, 255), Color.red(color), Color.green(color), Color.blue(color));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void allow() {
        for (TemplateInfo templateInfo : this.showTmpList) {
            CheckBox finCheckBox = (CheckBox) findViewById(R.id.finCheckBox);
            Intrinsics.checkExpressionValueIsNotNull(finCheckBox, "finCheckBox");
            templateInfo.setAuthorizationType(finCheckBox.isChecked() ? 2 : 1);
            templateInfo.updateAuthResult();
        }
        this.callback.onComplete(this.finalTmpAuthList);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deny() {
        for (TemplateInfo templateInfo : this.showTmpList) {
            CheckBox finCheckBox = (CheckBox) findViewById(R.id.finCheckBox);
            Intrinsics.checkExpressionValueIsNotNull(finCheckBox, "finCheckBox");
            templateInfo.setAuthorizationType(finCheckBox.isChecked() ? 2 : 1);
            Iterator<TemplateChannelInfo> it = templateInfo.getChannels().iterator();
            while (it.hasNext()) {
                it.next().setChannelStatus(2);
            }
            templateInfo.updateAuthResult();
        }
        this.callback.onComplete(this.finalTmpAuthList);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccelerateDecelerateInterpolator getAnimationInterpolator() {
        Lazy lazy = this.animationInterpolator;
        KProperty kProperty = $$delegatedProperties[2];
        return (AccelerateDecelerateInterpolator) lazy.getValue();
    }

    private final FinAppConfig.UIConfig.AuthViewConfig getAuthViewConfig() {
        Lazy lazy = this.authViewConfig;
        KProperty kProperty = $$delegatedProperties[7];
        return (FinAppConfig.UIConfig.AuthViewConfig) lazy.getValue();
    }

    private final StateListDrawable getButtonBackground(FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig config) {
        return getButtonBackground(config, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation getInAnimationFromLeft() {
        Lazy lazy = this.inAnimationFromLeft;
        KProperty kProperty = $$delegatedProperties[3];
        return (TranslateAnimation) lazy.getValue();
    }

    private final TranslateAnimation getInAnimationFromRight() {
        Lazy lazy = this.inAnimationFromRight;
        KProperty kProperty = $$delegatedProperties[5];
        return (TranslateAnimation) lazy.getValue();
    }

    private final AppletSubscribeMessageDialog$lifecycleObserver$2.AnonymousClass1 getLifecycleObserver() {
        Lazy lazy = this.lifecycleObserver;
        KProperty kProperty = $$delegatedProperties[1];
        return (AppletSubscribeMessageDialog$lifecycleObserver$2.AnonymousClass1) lazy.getValue();
    }

    private final TranslateAnimation getOutAnimationToLeft() {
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

    private final boolean getSystemDarkMode() {
        Lazy lazy = this.systemDarkMode;
        KProperty kProperty = $$delegatedProperties[0];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:358)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v13 java.util.Collection<?>
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final void gotoSecondSwitcher(com.finogeeks.lib.applet.p012rest.model.TemplateInfo r15) {
        /*
            r14 = this;
            boolean r0 = r14.isInAnimation
            if (r0 == 0) goto L5
            return
        L5:
            r14.currentTemplateInfo = r15
            int r0 = com.finogeeks.lib.applet.R.id.finViewSwitcher
            android.view.View r0 = r14.findViewById(r0)
            android.widget.ViewSwitcher r0 = (android.widget.ViewSwitcher) r0
            java.lang.String r1 = "finViewSwitcher"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            android.view.animation.TranslateAnimation r2 = r14.getInAnimationFromRight()
            r0.setInAnimation(r2)
            int r0 = com.finogeeks.lib.applet.R.id.finViewSwitcher
            android.view.View r0 = r14.findViewById(r0)
            android.widget.ViewSwitcher r0 = (android.widget.ViewSwitcher) r0
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            android.view.animation.TranslateAnimation r1 = r14.getOutAnimationToLeft()
            r0.setOutAnimation(r1)
            r0 = 1
            r14.isInAnimation = r0
            int r1 = com.finogeeks.lib.applet.R.id.finViewSwitcher
            android.view.View r1 = r14.findViewById(r1)
            android.widget.ViewSwitcher r1 = (android.widget.ViewSwitcher) r1
            r1.showNext()
            com.finogeeks.lib.applet.rest.model.TemplateInfo r1 = r14.currentTemplateInfo
            if (r1 == 0) goto L46
            java.lang.String r1 = r1.getTitle()
            if (r1 == 0) goto L46
            goto L48
        L46:
            java.lang.String r1 = ""
        L48:
            int r2 = com.finogeeks.lib.applet.R.id.finTvMessageTitle
            android.view.View r2 = r14.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.lang.String r3 = "finTvMessageTitle"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)
            android.content.Context r3 = r14.getContext()
            int r4 = com.finogeeks.lib.applet.R.string.fat_message_x_authorization
            java.lang.Object[] r5 = new java.lang.Object[r0]
            r6 = 0
            r5[r6] = r1
            java.lang.String r1 = r3.getString(r4, r5)
            r2.setText(r1)
            java.util.List<com.finogeeks.lib.applet.rest.model.TemplateChannelAuthInfo> r1 = r14.channelItems
            r1.removeAll(r1)
            java.util.List r1 = r15.getChannels()
            java.util.Iterator r1 = r1.iterator()
        L74:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La5
            java.lang.Object r2 = r1.next()
            com.finogeeks.lib.applet.rest.model.TemplateChannelInfo r2 = (com.finogeeks.lib.applet.p012rest.model.TemplateChannelInfo) r2
            java.util.List<com.finogeeks.lib.applet.rest.model.TemplateChannelAuthInfo> r3 = r14.channelItems
            com.finogeeks.lib.applet.rest.model.TemplateChannelAuthInfo r4 = new com.finogeeks.lib.applet.rest.model.TemplateChannelAuthInfo
            java.lang.String r8 = r15.getMessageTemplateId()
            java.lang.String r9 = r2.getChannelName()
            java.lang.String r10 = r2.getChannelCode()
            int r5 = r2.getChannelStatus()
            if (r5 != r0) goto L98
            r11 = 1
            goto L99
        L98:
            r11 = 0
        L99:
            long r12 = r2.getUpdateTime()
            r7 = r4
            r7.<init>(r8, r9, r10, r11, r12)
            r3.add(r4)
            goto L74
        La5:
            com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeChannelRVAdapter r15 = r14.channelRVAdapter
            if (r15 != 0) goto Lae
            java.lang.String r0 = "channelRVAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        Lae:
            java.util.List<com.finogeeks.lib.applet.rest.model.TemplateChannelAuthInfo> r0 = r14.channelItems
            r15.updateItems(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.gotoSecondSwitcher(com.finogeeks.lib.applet.rest.model.TemplateInfo):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNoticeAuthResult() {
        if (this.currentTemplateInfo == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TemplateInfo templateInfo = this.currentTemplateInfo;
        if (templateInfo == null) {
            Intrinsics.throwNpe();
        }
        for (TemplateChannelInfo templateChannelInfo : templateInfo.getChannels()) {
            if (templateChannelInfo.getChannelStatus() == 1) {
                arrayList2.add(templateChannelInfo.getChannelName());
                arrayList.add(templateChannelInfo.getChannelCode());
            }
        }
        if (arrayList2.size() > 0) {
            TemplateInfo templateInfo2 = this.currentTemplateInfo;
            if (templateInfo2 == null) {
                Intrinsics.throwNpe();
            }
            templateInfo2.setAuthResult("accept");
            TemplateInfo templateInfo3 = this.currentTemplateInfo;
            if (templateInfo3 == null) {
                Intrinsics.throwNpe();
            }
            templateInfo3.setAuthTipText(CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null));
        } else {
            TemplateInfo templateInfo4 = this.currentTemplateInfo;
            if (templateInfo4 == null) {
                Intrinsics.throwNpe();
            }
            templateInfo4.setAuthResult("reject");
            TemplateInfo templateInfo5 = this.currentTemplateInfo;
            if (templateInfo5 == null) {
                Intrinsics.throwNpe();
            }
            String string = getContext().getString(R.string.fat_message_not_receive);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri….fat_message_not_receive)");
            templateInfo5.setAuthTipText(string);
        }
        updateViewsAfterUpdateAuth();
        this.currentTemplateInfo = null;
    }

    private final void handleTemplateList() {
        for (TemplateInfo templateInfo : this.tmplList) {
            templateInfo.updateAuthResult();
            if (templateInfo.getTitle().length() == 0 || templateInfo.getMessageTemplateId().length() == 0) {
                templateInfo.setAuthResult("filter");
                this.finalTmpAuthList.add(templateInfo);
            } else if (templateInfo.getAuthorizationType() == 2 || templateInfo.getEnableStatus() == 2) {
                this.finalTmpAuthList.add(templateInfo);
            } else if (this.showTmpTitleMap.get(templateInfo.getTitle()) != null) {
                templateInfo.setAuthResult("filter");
                this.finalTmpAuthList.add(templateInfo);
            } else {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (TemplateChannelInfo templateChannelInfo : templateInfo.getChannels()) {
                    if (templateChannelInfo.getChannelStatus() == 1) {
                        arrayList2.add(templateChannelInfo.getChannelName());
                        arrayList.add(templateChannelInfo.getChannelCode());
                    }
                }
                if (arrayList2.size() > 0) {
                    templateInfo.setAuthResult("accept");
                    templateInfo.setAuthTipText(CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null));
                } else {
                    templateInfo.setAuthResult("reject");
                    String string = getContext().getString(R.string.fat_message_not_receive);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri….fat_message_not_receive)");
                    templateInfo.setAuthTipText(string);
                }
                this.showTmpTitleMap.put(templateInfo.getTitle(), templateInfo.getMessageTemplateId());
                this.showTmpList.add(templateInfo);
                this.finalTmpAuthList.add(templateInfo);
            }
        }
    }

    private final void setupAuthViews() {
        ((ImageView) findViewById(R.id.finIvBack)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.setupAuthViews.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (AppletSubscribeMessageDialog.this.isInAnimation) {
                    return;
                }
                ViewSwitcher finViewSwitcher = (ViewSwitcher) AppletSubscribeMessageDialog.this.findViewById(R.id.finViewSwitcher);
                Intrinsics.checkExpressionValueIsNotNull(finViewSwitcher, "finViewSwitcher");
                finViewSwitcher.setInAnimation(AppletSubscribeMessageDialog.this.getInAnimationFromLeft());
                ViewSwitcher finViewSwitcher2 = (ViewSwitcher) AppletSubscribeMessageDialog.this.findViewById(R.id.finViewSwitcher);
                Intrinsics.checkExpressionValueIsNotNull(finViewSwitcher2, "finViewSwitcher");
                finViewSwitcher2.setOutAnimation(AppletSubscribeMessageDialog.this.getOutAnimationToRight());
                AppletSubscribeMessageDialog.this.isInAnimation = true;
                ((ViewSwitcher) AppletSubscribeMessageDialog.this.findViewById(R.id.finViewSwitcher)).showPrevious();
                AppletSubscribeMessageDialog.this.handleNoticeAuthResult();
            }
        });
    }

    private final void updateViewsAfterUpdateAuth() {
        int i = 0;
        boolean z = false;
        for (TemplateInfo templateInfo : this.showTmpList) {
            if (i <= 2) {
                if (i == 0) {
                    TextView finTvTemplateTitle1 = (TextView) findViewById(R.id.finTvTemplateTitle1);
                    Intrinsics.checkExpressionValueIsNotNull(finTvTemplateTitle1, "finTvTemplateTitle1");
                    finTvTemplateTitle1.setText(templateInfo.getTitle());
                    TextView finTvDetail1 = (TextView) findViewById(R.id.finTvDetail1);
                    Intrinsics.checkExpressionValueIsNotNull(finTvDetail1, "finTvDetail1");
                    finTvDetail1.setText(templateInfo.getAuthTipText());
                } else if (i == 1) {
                    TextView finTvTemplateTitle2 = (TextView) findViewById(R.id.finTvTemplateTitle2);
                    Intrinsics.checkExpressionValueIsNotNull(finTvTemplateTitle2, "finTvTemplateTitle2");
                    finTvTemplateTitle2.setText(templateInfo.getTitle());
                    TextView finTvDetail2 = (TextView) findViewById(R.id.finTvDetail2);
                    Intrinsics.checkExpressionValueIsNotNull(finTvDetail2, "finTvDetail2");
                    finTvDetail2.setText(templateInfo.getAuthTipText());
                } else if (i == 2) {
                    TextView finTvTemplateTitle3 = (TextView) findViewById(R.id.finTvTemplateTitle3);
                    Intrinsics.checkExpressionValueIsNotNull(finTvTemplateTitle3, "finTvTemplateTitle3");
                    finTvTemplateTitle3.setText(templateInfo.getTitle());
                    TextView finTvDetail3 = (TextView) findViewById(R.id.finTvDetail3);
                    Intrinsics.checkExpressionValueIsNotNull(finTvDetail3, "finTvDetail3");
                    finTvDetail3.setText(templateInfo.getAuthTipText());
                }
                if ("accept".equals(templateInfo.getAuthResult())) {
                    z = true;
                }
                Button finBtnAllow = (Button) findViewById(R.id.finBtnAllow);
                Intrinsics.checkExpressionValueIsNotNull(finBtnAllow, "finBtnAllow");
                finBtnAllow.setEnabled(z);
            }
            i++;
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.fin_applet_subscribe_message_dialog);
        int i = 0;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        ((OrientationListenLayout) findViewById(R.id.root)).setOnOrientationChangedListener(new OrientationListenLayout.a() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.1
            @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
            public void onOrientationChanged(int orientation) {
                AppletSubscribeMessageDialog.this.onOrientationChanged(orientation);
            }
        });
        handleTemplateList();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rvNotificationPermissions);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        AppletNoticeChannelRVAdapter appletNoticeChannelRVAdapter = new AppletNoticeChannelRVAdapter(this.channelItems, new Function2<TemplateChannelAuthInfo, Boolean, Unit>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(TemplateChannelAuthInfo templateChannelAuthInfo, Boolean bool) {
                invoke(templateChannelAuthInfo, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(TemplateChannelAuthInfo item, boolean z) {
                Intrinsics.checkParameterIsNotNull(item, "item");
                TemplateInfo templateInfo = AppletSubscribeMessageDialog.this.currentTemplateInfo;
                if (templateInfo == null) {
                    Intrinsics.throwNpe();
                }
                for (TemplateChannelInfo templateChannelInfo : templateInfo.getChannels()) {
                    if (Intrinsics.areEqual(templateChannelInfo.getChannelCode(), item.getChannelCode())) {
                        templateChannelInfo.setChannelStatus(z ? 1 : 2);
                    }
                }
            }
        });
        this.channelRVAdapter = appletNoticeChannelRVAdapter;
        recyclerView.setAdapter(appletNoticeChannelRVAdapter);
        TextView finTvTitle = (TextView) findViewById(R.id.finTvTitle);
        Intrinsics.checkExpressionValueIsNotNull(finTvTitle, "finTvTitle");
        finTvTitle.setTextSize(getAuthViewConfig().appletNameTextSize);
        TextView finTvApply = (TextView) findViewById(R.id.finTvApply);
        Intrinsics.checkExpressionValueIsNotNull(finTvApply, "finTvApply");
        finTvApply.setTextSize(getAuthViewConfig().appletNameTextSize);
        TextView finTvSubTitle = (TextView) findViewById(R.id.finTvSubTitle);
        Intrinsics.checkExpressionValueIsNotNull(finTvSubTitle, "finTvSubTitle");
        finTvSubTitle.setTextSize(getAuthViewConfig().authorizeTitleTextSize);
        TextView finTvTemplateTitle1 = (TextView) findViewById(R.id.finTvTemplateTitle1);
        Intrinsics.checkExpressionValueIsNotNull(finTvTemplateTitle1, "finTvTemplateTitle1");
        finTvTemplateTitle1.setTextSize(getAuthViewConfig().authorizeTitleTextSize);
        TextView finTvTemplateTitle2 = (TextView) findViewById(R.id.finTvTemplateTitle2);
        Intrinsics.checkExpressionValueIsNotNull(finTvTemplateTitle2, "finTvTemplateTitle2");
        finTvTemplateTitle2.setTextSize(getAuthViewConfig().agreementTitleTextSize);
        TextView finTvTemplateTitle3 = (TextView) findViewById(R.id.finTvTemplateTitle3);
        Intrinsics.checkExpressionValueIsNotNull(finTvTemplateTitle3, "finTvTemplateTitle3");
        finTvTemplateTitle3.setTextSize(getAuthViewConfig().agreementTitleTextSize);
        if (getSystemDarkMode()) {
            ((TextView) findViewById(R.id.finTvTitle)).setTextColor(getAuthViewConfig().appletNameDarkColor);
            ((TextView) findViewById(R.id.finTvApply)).setTextColor(getAuthViewConfig().appletNameDarkColor);
            ((TextView) findViewById(R.id.finTvSubTitle)).setTextColor(getAuthViewConfig().authorizeTitleDarkColor);
            ((TextView) findViewById(R.id.finTvTemplateTitle1)).setTextColor(getAuthViewConfig().authorizeTitleDarkColor);
            ((TextView) findViewById(R.id.finTvTemplateTitle2)).setTextColor(getAuthViewConfig().authorizeTitleDarkColor);
            ((TextView) findViewById(R.id.finTvTemplateTitle3)).setTextColor(getAuthViewConfig().authorizeTitleDarkColor);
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
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig4 = getAuthViewConfig().allowButtonDarkConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig4, "authViewConfig.allowButtonDarkConfig");
            StateListDrawable buttonBackground = getButtonBackground(authButtonConfig4, true);
            Button finBtnAllow = (Button) findViewById(R.id.finBtnAllow);
            Intrinsics.checkExpressionValueIsNotNull(finBtnAllow, "finBtnAllow");
            finBtnAllow.setBackground(buttonBackground);
        } else {
            ((TextView) findViewById(R.id.finTvTitle)).setTextColor(getAuthViewConfig().appletNameLightColor);
            ((TextView) findViewById(R.id.finTvApply)).setTextColor(getAuthViewConfig().appletNameLightColor);
            ((TextView) findViewById(R.id.finTvSubTitle)).setTextColor(getAuthViewConfig().authorizeTitleLightColor);
            ((TextView) findViewById(R.id.finTvTemplateTitle1)).setTextColor(getAuthViewConfig().authorizeTitleLightColor);
            ((TextView) findViewById(R.id.finTvTemplateTitle2)).setTextColor(getAuthViewConfig().authorizeTitleLightColor);
            ((TextView) findViewById(R.id.finTvTemplateTitle3)).setTextColor(getAuthViewConfig().authorizeTitleLightColor);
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
            FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig authButtonConfig8 = getAuthViewConfig().allowButtonLightConfig;
            Intrinsics.checkExpressionValueIsNotNull(authButtonConfig8, "authViewConfig.allowButtonLightConfig");
            StateListDrawable buttonBackground2 = getButtonBackground(authButtonConfig8, true);
            Button finBtnAllow2 = (Button) findViewById(R.id.finBtnAllow);
            Intrinsics.checkExpressionValueIsNotNull(finBtnAllow2, "finBtnAllow");
            finBtnAllow2.setBackground(buttonBackground2);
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
        TextView finTvSubTitle2 = (TextView) findViewById(R.id.finTvSubTitle);
        Intrinsics.checkExpressionValueIsNotNull(finTvSubTitle2, "finTvSubTitle");
        finTvSubTitle2.setText(getContext().getString(R.string.fat_message_send_methods));
        if (this.showTmpList.size() < 2) {
            RelativeLayout finRlTemplate2 = (RelativeLayout) findViewById(R.id.finRlTemplate2);
            Intrinsics.checkExpressionValueIsNotNull(finRlTemplate2, "finRlTemplate2");
            finRlTemplate2.setVisibility(8);
            View finBottomLine2 = findViewById(R.id.finBottomLine2);
            Intrinsics.checkExpressionValueIsNotNull(finBottomLine2, "finBottomLine2");
            finBottomLine2.setVisibility(8);
            RelativeLayout finRlTemplate3 = (RelativeLayout) findViewById(R.id.finRlTemplate3);
            Intrinsics.checkExpressionValueIsNotNull(finRlTemplate3, "finRlTemplate3");
            finRlTemplate3.setVisibility(8);
            View finBottomLine3 = findViewById(R.id.finBottomLine3);
            Intrinsics.checkExpressionValueIsNotNull(finBottomLine3, "finBottomLine3");
            finBottomLine3.setVisibility(8);
        } else if (this.showTmpList.size() < 3) {
            RelativeLayout finRlTemplate4 = (RelativeLayout) findViewById(R.id.finRlTemplate3);
            Intrinsics.checkExpressionValueIsNotNull(finRlTemplate4, "finRlTemplate3");
            finRlTemplate4.setVisibility(8);
            View finBottomLine4 = findViewById(R.id.finBottomLine3);
            Intrinsics.checkExpressionValueIsNotNull(finBottomLine4, "finBottomLine3");
            finBottomLine4.setVisibility(8);
        }
        for (final TemplateInfo templateInfo : this.showTmpList) {
            if (i <= 2) {
                if (i == 0) {
                    ((RelativeLayout) findViewById(R.id.finRlTemplate1)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AppletSubscribeMessageDialog.this.gotoSecondSwitcher(templateInfo);
                        }
                    });
                } else if (i == 1) {
                    ((RelativeLayout) findViewById(R.id.finRlTemplate2)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.4
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AppletSubscribeMessageDialog.this.gotoSecondSwitcher(templateInfo);
                        }
                    });
                } else if (i == 2) {
                    ((RelativeLayout) findViewById(R.id.finRlTemplate3)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AppletSubscribeMessageDialog.this.gotoSecondSwitcher(templateInfo);
                        }
                    });
                }
            }
            i++;
        }
        ((TextView) findViewById(R.id.finTvDetail1)).post(new Runnable() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.6
            @Override // java.lang.Runnable
            public final void run() {
                TextView finTvDetail1 = (TextView) AppletSubscribeMessageDialog.this.findViewById(R.id.finTvDetail1);
                Intrinsics.checkExpressionValueIsNotNull(finTvDetail1, "finTvDetail1");
                Object parent = finTvDetail1.getParent();
                if (parent == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.View");
                }
                int width = ((View) parent).getWidth();
                TextView finTvDetail2 = (TextView) AppletSubscribeMessageDialog.this.findViewById(R.id.finTvDetail1);
                Intrinsics.checkExpressionValueIsNotNull(finTvDetail2, "finTvDetail1");
                int i2 = (width / 2) - 30;
                finTvDetail2.setMaxWidth(i2);
                TextView finTvDetail3 = (TextView) AppletSubscribeMessageDialog.this.findViewById(R.id.finTvDetail2);
                Intrinsics.checkExpressionValueIsNotNull(finTvDetail3, "finTvDetail2");
                finTvDetail3.setMaxWidth(i2);
                TextView finTvDetail4 = (TextView) AppletSubscribeMessageDialog.this.findViewById(R.id.finTvDetail3);
                Intrinsics.checkExpressionValueIsNotNull(finTvDetail4, "finTvDetail3");
                finTvDetail4.setMaxWidth(i2);
            }
        });
        updateViewsAfterUpdateAuth();
        setupAuthViews();
        ((Button) findViewById(R.id.finBtnDeny)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppletSubscribeMessageDialog.this.deny();
            }
        });
        ((Button) findViewById(R.id.finBtnAllow)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppletSubscribeMessageDialog.this.allow();
            }
        });
        ((LinearLayout) findViewById(R.id.finRlNoticeTypes)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletSubscribeMessageDialog.onCreate.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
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

    private final StateListDrawable getButtonBackground(FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig config, boolean addDisableState) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        int iA = m.a((Context) this.activity, 0.5f);
        float fA = m.a(this.activity, config.cornerRadius);
        if (addDisableState) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(adjustAlpha(config.normalBackgroundColor, 0.5f));
            gradientDrawable.setStroke(iA, adjustAlpha(config.normalBorderColor, 0.7f));
            gradientDrawable.setCornerRadius(fA);
            stateListDrawable.addState(new int[]{-16842910}, gradientDrawable);
        }
        int[] iArr = {android.R.attr.state_pressed};
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(config.pressedBackgroundColor);
        gradientDrawable2.setStroke(iA, config.pressedBorderColor);
        gradientDrawable2.setCornerRadius(fA);
        stateListDrawable.addState(iArr, gradientDrawable2);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setColor(config.normalBackgroundColor);
        gradientDrawable3.setStroke(iA, config.normalBorderColor);
        gradientDrawable3.setCornerRadius(fA);
        stateListDrawable.addState(new int[0], gradientDrawable3);
        return stateListDrawable;
    }

    private final ColorStateList getButtonTextColor(FinAppConfig.UIConfig.AuthViewConfig.AuthButtonConfig config) {
        return new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[]{-16842919}}, new int[]{config.pressedTextColor, config.normalTextColor});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrientationChanged(int orientation) {
        if (orientation != 2) {
            Window window = getWindow();
            if (window != null) {
                WindowKt.setStatusBarTransparent(window, null, -1, false);
            }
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
        Window window2 = getWindow();
        if (window2 != null) {
            WindowKt.fullScreenOnBySystemUiFlags$default(window2, null, -1, false, 4, null);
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
}
