package com.finogeeks.lib.applet.modules.applet_scope.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.e.d;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeRVAdapter;
import com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletScopeRVAdapter;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletScopeCheckCallback;
import com.finogeeks.lib.applet.modules.base.b;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.AppletTemplateAuthReq;
import com.finogeeks.lib.applet.p012rest.model.AppletTemplateListResp;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateReportAuthInfo;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.IScopeStatusChangeHandler;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.widget.LoadingDialog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppletScopeSettingActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 :2\u00020\u0001:\u0001:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0002J\"\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\u0012\u0010+\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\u0010\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u0019H\u0002J\b\u00100\u001a\u00020\"H\u0015J\u0010\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0019H\u0002J\b\u00103\u001a\u00020\"H\u0002J\u0010\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020'H\u0002J\b\u00106\u001a\u00020\"H\u0002J\u0010\u00107\u001a\u00020\"2\u0006\u00108\u001a\u000209H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b\u001f\u0010\u0011¨\u0006;"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeSettingActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "()V", "adapter", "Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletScopeRVAdapter;", "appId", "", "getAppId", "()Ljava/lang/String;", "appId$delegate", "Lkotlin/Lazy;", "appTitle", "getAppTitle", "appTitle$delegate", "fromOpenSetting", "", "getFromOpenSetting", "()Z", "fromOpenSetting$delegate", "loadingDialog", "Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "noticeAdapter", "Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletNoticeRVAdapter;", "noticeList", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "scopeList", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "withSubscriptions", "getWithSubscriptions", "withSubscriptions$delegate", "dismissLoadingDialog", "", "finish", "initView", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onItemCLicked", "item", "onResume", "reportTemplateAuthInfo", "template", "requestSubscribeList", "showLoadingDialog", "textId", "updateHint", "updateListData", "templateListResp", "Lcom/finogeeks/lib/applet/rest/model/AppletTemplateListResp;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeSettingActivity extends b {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeSettingActivity.class), "appId", "getAppId()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeSettingActivity.class), "appTitle", "getAppTitle()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeSettingActivity.class), "withSubscriptions", "getWithSubscriptions()Z")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeSettingActivity.class), "fromOpenSetting", "getFromOpenSetting()Z"))};
    public static final String EXTRA_FROM_OPEN_SETTING = "EXTRA_FROM_OPEN_SETTING";
    public static final String EXTRA_OPEN_SETTING_RESULT = "EXTRA_OPEN_SETTING_RESULT";
    public static final String EXTRA_TEMPLATE_JSON = "EXTRA_TEMPLATE_JSON";
    public static final String EXTRA_WITH_SUBSCRIPTION = "EXTRA_WITH_SUBSCRIPTION";
    public static final int REQUEST_TEMPLATE_CODE = 666;
    private HashMap _$_findViewCache;
    private AppletScopeRVAdapter adapter;
    private LoadingDialog loadingDialog;
    private AppletNoticeRVAdapter noticeAdapter;
    private List<TemplateInfo> noticeList;
    private List<AppletScopeBean> scopeList;
    private AppletScopeManager scopeManager;

    /* JADX INFO: renamed from: appId$delegate, reason: from kotlin metadata */
    private final Lazy appId = LazyKt.lazy(new Function0<String>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity$appId$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Intent intent = this.this$0.getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            return IntentsKt.getAppId(intent);
        }
    });

    /* JADX INFO: renamed from: appTitle$delegate, reason: from kotlin metadata */
    private final Lazy appTitle = LazyKt.lazy(new Function0<String>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity$appTitle$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Intent intent = this.this$0.getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            return IntentsKt.a(intent);
        }
    });

    /* JADX INFO: renamed from: withSubscriptions$delegate, reason: from kotlin metadata */
    private final Lazy withSubscriptions = LazyKt.lazy(new Function0<Boolean>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity$withSubscriptions$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return this.this$0.getIntent().getBooleanExtra(AppletScopeSettingActivity.EXTRA_WITH_SUBSCRIPTION, false);
        }
    });

    /* JADX INFO: renamed from: fromOpenSetting$delegate, reason: from kotlin metadata */
    private final Lazy fromOpenSetting = LazyKt.lazy(new Function0<Boolean>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity$fromOpenSetting$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return this.this$0.getIntent().getBooleanExtra(AppletScopeSettingActivity.EXTRA_FROM_OPEN_SETTING, false);
        }
    });

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity$finish$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppletScopeSettingActivity.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    final /* synthetic */ class AnonymousClass1 extends MutablePropertyReference0 {
        AnonymousClass1(AppletScopeSettingActivity appletScopeSettingActivity) {
            super(appletScopeSettingActivity);
        }

        @Override // kotlin.reflect.KProperty0
        public Object get() {
            return AppletScopeSettingActivity.access$getScopeManager$p((AppletScopeSettingActivity) this.receiver);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public String getName() {
            return "scopeManager";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(AppletScopeSettingActivity.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getScopeManager()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;";
        }

        @Override // kotlin.reflect.KMutableProperty0
        public void set(Object obj) {
            ((AppletScopeSettingActivity) this.receiver).scopeManager = (AppletScopeManager) obj;
        }
    }

    public static final /* synthetic */ AppletScopeManager access$getScopeManager$p(AppletScopeSettingActivity appletScopeSettingActivity) {
        AppletScopeManager appletScopeManager = appletScopeSettingActivity.scopeManager;
        if (appletScopeManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scopeManager");
        }
        return appletScopeManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissLoadingDialog() {
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        this.loadingDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAppId() {
        Lazy lazy = this.appId;
        KProperty kProperty = $$delegatedProperties[0];
        return (String) lazy.getValue();
    }

    private final String getAppTitle() {
        Lazy lazy = this.appTitle;
        KProperty kProperty = $$delegatedProperties[1];
        return (String) lazy.getValue();
    }

    private final boolean getFromOpenSetting() {
        Lazy lazy = this.fromOpenSetting;
        KProperty kProperty = $$delegatedProperties[3];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    private final boolean getWithSubscriptions() {
        Lazy lazy = this.withSubscriptions;
        KProperty kProperty = $$delegatedProperties[2];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    private final void initView() {
        ViewCompat.setOnApplyWindowInsetsListener((NavigationBar) _$_findCachedViewById(R.id.navigationBar), new OnApplyWindowInsetsListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity.initView.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                LinearLayout linearLayout = (LinearLayout) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
                LinearLayout root = (LinearLayout) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(root, "root");
                int paddingTop = root.getPaddingTop();
                int systemWindowInsetRight = insets.getSystemWindowInsetRight();
                LinearLayout root2 = (LinearLayout) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.root);
                Intrinsics.checkExpressionValueIsNotNull(root2, "root");
                linearLayout.setPadding(systemWindowInsetLeft, paddingTop, systemWindowInsetRight, root2.getPaddingBottom());
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                v.setPadding(v.getPaddingLeft(), insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
                int systemWindowInsetBottom = insets.getSystemWindowInsetBottom();
                RecyclerView recyclerView = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.rv);
                RecyclerView rv = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.rv);
                Intrinsics.checkExpressionValueIsNotNull(rv, "rv");
                int paddingLeft = rv.getPaddingLeft();
                RecyclerView rv2 = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.rv);
                Intrinsics.checkExpressionValueIsNotNull(rv2, "rv");
                int paddingTop2 = rv2.getPaddingTop();
                RecyclerView rv3 = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.rv);
                Intrinsics.checkExpressionValueIsNotNull(rv3, "rv");
                recyclerView.setPadding(paddingLeft, paddingTop2, rv3.getPaddingRight(), systemWindowInsetBottom);
                RecyclerView recyclerView2 = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.noticeRv);
                RecyclerView noticeRv = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.noticeRv);
                Intrinsics.checkExpressionValueIsNotNull(noticeRv, "noticeRv");
                int paddingLeft2 = noticeRv.getPaddingLeft();
                RecyclerView noticeRv2 = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.noticeRv);
                Intrinsics.checkExpressionValueIsNotNull(noticeRv2, "noticeRv");
                int paddingTop3 = noticeRv2.getPaddingTop();
                RecyclerView noticeRv3 = (RecyclerView) AppletScopeSettingActivity.this._$_findCachedViewById(R.id.noticeRv);
                Intrinsics.checkExpressionValueIsNotNull(noticeRv3, "noticeRv");
                recyclerView2.setPadding(paddingLeft2, paddingTop3, noticeRv3.getPaddingRight(), systemWindowInsetBottom);
                return insets;
            }
        });
        ((NavigationBar) _$_findCachedViewById(R.id.navigationBar)).setTitle(getString(R.string.fin_applet_setting));
        if (getAppId() != null) {
            String appId = getAppId();
            if (appId == null) {
                Intrinsics.throwNpe();
            }
            this.scopeManager = new AppletScopeManager(this, appId);
            String appId2 = getAppId();
            if (appId2 == null) {
                Intrinsics.throwNpe();
            }
            this.adapter = new AppletScopeRVAdapter(appId2, CollectionsKt.emptyList(), new AppletScopeCheckCallback() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity.initView.2
                @Override // com.finogeeks.lib.applet.modules.applet_scope.callback.AppletScopeCheckCallback
                public void onCheckChanged(AppletScopeBean bean) {
                    Intrinsics.checkParameterIsNotNull(bean, "bean");
                    AppletScopeSettingActivity.access$getScopeManager$p(AppletScopeSettingActivity.this).updateAppletScope(bean);
                    AppletScopeSettingActivity appletScopeSettingActivity = AppletScopeSettingActivity.this;
                    IScopeStatusChangeHandler instance$finapplet_release = IScopeStatusChangeHandler.INSTANCE.getInstance$finapplet_release(appletScopeSettingActivity);
                    if (instance$finapplet_release != null) {
                        String appId3 = AppletScopeSettingActivity.this.getAppId();
                        if (appId3 == null) {
                            Intrinsics.throwNpe();
                        }
                        instance$finapplet_release.onScopeStatusChange(appletScopeSettingActivity, appId3, bean.getScope(), bean.getStatus());
                    }
                }
            });
            RecyclerView rv = (RecyclerView) _$_findCachedViewById(R.id.rv);
            Intrinsics.checkExpressionValueIsNotNull(rv, "rv");
            AppletScopeRVAdapter appletScopeRVAdapter = this.adapter;
            if (appletScopeRVAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            rv.setAdapter(appletScopeRVAdapter);
            this.noticeList = CollectionsKt.emptyList();
            String appId3 = getAppId();
            if (appId3 == null) {
                Intrinsics.throwNpe();
            }
            List<TemplateInfo> list = this.noticeList;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeList");
            }
            this.noticeAdapter = new AppletNoticeRVAdapter(appId3, list, new Function1<TemplateInfo, Unit>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity.initView.3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TemplateInfo templateInfo) {
                    invoke2(templateInfo);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TemplateInfo it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    AppletScopeSettingActivity.this.onItemCLicked(it);
                }
            });
            RecyclerView noticeRv = (RecyclerView) _$_findCachedViewById(R.id.noticeRv);
            Intrinsics.checkExpressionValueIsNotNull(noticeRv, "noticeRv");
            AppletNoticeRVAdapter appletNoticeRVAdapter = this.noticeAdapter;
            if (appletNoticeRVAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeAdapter");
            }
            noticeRv.setAdapter(appletNoticeRVAdapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemCLicked(TemplateInfo item) {
        String appId = getAppId();
        if (appId == null) {
            Intrinsics.throwNpe();
        }
        IntentsKt.a(this, REQUEST_TEMPLATE_CODE, appId, item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void reportTemplateAuthInfo(TemplateInfo template) {
        FinAppInfo finAppInfo;
        FinStoreConfig finStoreConfig;
        ArrayList arrayList = new ArrayList();
        int i = template.getAuthResult().equals("accept") ? 1 : 2;
        ArrayList arrayList2 = new ArrayList();
        for (TemplateChannelInfo templateChannelInfo : template.getChannels()) {
            if (templateChannelInfo.getChannelStatus() == 1) {
                arrayList2.add(templateChannelInfo.getChannelCode());
            }
        }
        arrayList.add(new TemplateReportAuthInfo(template.getMessageTemplateId(), i, template.getAuthorizationType(), arrayList2));
        String userId = FinAppEnv.INSTANCE.getFinAppConfig().getUserId();
        FinAppEnv finAppEnv = FinAppEnv.INSTANCE;
        String appId = getAppId();
        if (appId == null) {
            Intrinsics.throwNpe();
        }
        FinContext finContext = finAppEnv.getFinContext(appId);
        if (finContext == null || (finAppInfo = finContext.getFinAppInfo()) == null || (finStoreConfig = finAppInfo.getFinStoreConfig()) == null) {
            return;
        }
        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(userId);
        if (strEncodeContentBySM == null) {
            strEncodeContentBySM = "";
        }
        AppletTemplateAuthReq appletTemplateAuthReq = new AppletTemplateAuthReq(u.g(getAppId()), strEncodeContentBySM, 2, arrayList);
        appletTemplateAuthReq.generateSign(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType());
        showLoadingDialog(R.string.fin_applet_loading_tip);
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(finStoreConfig);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        appletApiA.a(json, appletTemplateAuthReq).a(new d<ApiResponse<Map<String, ? extends Integer>>>(this) { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity$reportTemplateAuthInfo$$inlined$enqueueSimple$1
            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<Map<String, ? extends Integer>>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                this.this$0.requestSubscribeList();
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<Map<String, ? extends Integer>>> call, l<ApiResponse<Map<String, ? extends Integer>>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    if (response.a() == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<kotlin.collections.Map<kotlin.String, kotlin.Int>?>");
                    }
                    this.this$0.requestSubscribeList();
                    return;
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg);
                this.this$0.requestSubscribeList();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestSubscribeList() {
        FinAppInfo finAppInfo;
        FinAppEnv finAppEnv = FinAppEnv.INSTANCE;
        String appId = getAppId();
        if (appId == null) {
            Intrinsics.throwNpe();
        }
        FinContext finContext = finAppEnv.getFinContext(appId);
        if (finContext == null || (finAppInfo = finContext.getFinAppInfo()) == null) {
            return;
        }
        showLoadingDialog(R.string.fin_applet_loading_tip);
        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(FinAppEnv.INSTANCE.getFinAppConfig().getUserId());
        if (strEncodeContentBySM == null) {
            strEncodeContentBySM = "";
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(finAppInfo.getFinStoreConfig());
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(appInfo.finStoreConfig)");
        String appId2 = finAppInfo.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId2, "appInfo.appId");
        AppletApi.a.a(appletApiA, json, appId2, strEncodeContentBySM, 0L, (String) null, (String) null, 56, (Object) null).a(new d<ApiResponse<AppletTemplateListResp>>(this) { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeSettingActivity$requestSubscribeList$$inlined$enqueueSimple$1
            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletTemplateListResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                this.this$0.dismissLoadingDialog();
                this.this$0.updateHint();
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletTemplateListResp>> call, l<ApiResponse<AppletTemplateListResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    ApiResponse<AppletTemplateListResp> apiResponseA = response.a();
                    if (apiResponseA == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.AppletTemplateListResp>");
                    }
                    this.this$0.dismissLoadingDialog();
                    AppletTemplateListResp data = apiResponseA.getData();
                    if (data == null) {
                        this.this$0.updateHint();
                        return;
                    } else {
                        this.this$0.updateListData(data);
                        return;
                    }
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg);
                this.this$0.dismissLoadingDialog();
                this.this$0.updateHint();
            }
        });
    }

    private final void showLoadingDialog(int textId) {
        dismissLoadingDialog();
        LoadingDialog loadingDialogA = new LoadingDialog(this, null).a(textId);
        this.loadingDialog = loadingDialogA;
        if (loadingDialogA != null) {
            loadingDialogA.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateHint() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        List<AppletScopeBean> list = this.scopeList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scopeList");
        }
        if (list.isEmpty()) {
            List<TemplateInfo> list2 = this.noticeList;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeList");
            }
            if (list2.isEmpty()) {
                layoutParams.topMargin = m.a((Context) this, 140);
                layoutParams.addRule(14);
                TextView tvHint = (TextView) _$_findCachedViewById(R.id.tvHint);
                Intrinsics.checkExpressionValueIsNotNull(tvHint, "tvHint");
                tvHint.setLayoutParams(layoutParams);
                TextView tvHint2 = (TextView) _$_findCachedViewById(R.id.tvHint);
                Intrinsics.checkExpressionValueIsNotNull(tvHint2, "tvHint");
                tvHint2.setText(getString(R.string.fin_applet_applet_scope_empty, new Object[]{u.g(getAppTitle())}));
                return;
            }
        }
        TextView tvNoticeHint = (TextView) _$_findCachedViewById(R.id.tvNoticeHint);
        Intrinsics.checkExpressionValueIsNotNull(tvNoticeHint, "tvNoticeHint");
        tvNoticeHint.setText(getString(R.string.fat_message_allow_x_to_send_notifications, new Object[]{u.g(getAppTitle())}));
        List<AppletScopeBean> list3 = this.scopeList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scopeList");
        }
        if (!(!list3.isEmpty())) {
            LinearLayout scopeLinearLayout = (LinearLayout) _$_findCachedViewById(R.id.scopeLinearLayout);
            Intrinsics.checkExpressionValueIsNotNull(scopeLinearLayout, "scopeLinearLayout");
            scopeLinearLayout.setVisibility(8);
            LinearLayout noticeLinearLayout = (LinearLayout) _$_findCachedViewById(R.id.noticeLinearLayout);
            Intrinsics.checkExpressionValueIsNotNull(noticeLinearLayout, "noticeLinearLayout");
            noticeLinearLayout.setVisibility(0);
            return;
        }
        layoutParams.leftMargin = m.a((Context) this, 16);
        layoutParams.topMargin = m.a((Context) this, 16);
        layoutParams.bottomMargin = m.a((Context) this, 5);
        TextView tvHint3 = (TextView) _$_findCachedViewById(R.id.tvHint);
        Intrinsics.checkExpressionValueIsNotNull(tvHint3, "tvHint");
        tvHint3.setLayoutParams(layoutParams);
        TextView tvHint4 = (TextView) _$_findCachedViewById(R.id.tvHint);
        Intrinsics.checkExpressionValueIsNotNull(tvHint4, "tvHint");
        tvHint4.setText(getString(R.string.fin_applet_applet_scope_not_empty, new Object[]{u.g(getAppTitle())}));
        List<TemplateInfo> list4 = this.noticeList;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeList");
        }
        if (!list4.isEmpty()) {
            LinearLayout noticeLinearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.noticeLinearLayout);
            Intrinsics.checkExpressionValueIsNotNull(noticeLinearLayout2, "noticeLinearLayout");
            noticeLinearLayout2.setVisibility(0);
        } else {
            LinearLayout noticeLinearLayout3 = (LinearLayout) _$_findCachedViewById(R.id.noticeLinearLayout);
            Intrinsics.checkExpressionValueIsNotNull(noticeLinearLayout3, "noticeLinearLayout");
            noticeLinearLayout3.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateListData(AppletTemplateListResp templateListResp) {
        if (templateListResp.getList() == null) {
            updateHint();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TemplateInfo templateInfo : templateListResp.getList()) {
            if (templateInfo.getMessageTemplateId().length() != 0 && templateInfo.getTitle().length() != 0 && templateInfo.getEnableStatus() != 2 && templateInfo.getAuthorizationType() == 2 && templateInfo.getChannels() != null && templateInfo.getChannels().size() != 0) {
                templateInfo.updateAuthResult();
                arrayList.add(templateInfo);
            }
        }
        this.noticeList = arrayList;
        AppletNoticeRVAdapter appletNoticeRVAdapter = this.noticeAdapter;
        if (appletNoticeRVAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeAdapter");
        }
        List<TemplateInfo> list = this.noticeList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeList");
        }
        appletNoticeRVAdapter.updateItems(list);
        updateHint();
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, android.app.Activity
    public void finish() throws JSONException {
        Object next;
        if (getFromOpenSetting()) {
            AppletScopeManager appletScopeManager = this.scopeManager;
            if (appletScopeManager == null) {
                super.finish();
                return;
            }
            if (appletScopeManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scopeManager");
            }
            List<AppletScopeBean> appletScopeList = appletScopeManager.getAppletScopeList(true);
            Iterator<T> it = appletScopeList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AppletScopeBean) next).getScope(), AppletScopeBean.SCOPE_USER_LOCATION));
            boolean z = next != null;
            JSONObject jSONObject = new JSONObject();
            for (AppletScopeBean appletScopeBean : appletScopeList) {
                if (appletScopeBean.isLocationScope() || appletScopeBean.isLocationBackgroundScope()) {
                    AppletScopeBean.Status combineLocationScopeStatus = AppletScopeBean.INSTANCE.getCombineLocationScopeStatus(appletScopeList);
                    if (!appletScopeBean.isLocationScope()) {
                        if (!z && combineLocationScopeStatus.isAtLeastAllowWhenUsing()) {
                            jSONObject.put(AppletScopeBean.SCOPE_USER_LOCATION, true);
                        }
                        jSONObject.put(appletScopeBean.getScope(), appletScopeBean.isAllow());
                    } else if (combineLocationScopeStatus.isAtLeastAllowWhenUsing()) {
                        jSONObject.put(appletScopeBean.getScope(), true);
                    } else {
                        jSONObject.put(appletScopeBean.getScope(), appletScopeBean.isAllow());
                    }
                } else {
                    jSONObject.put(appletScopeBean.getScope(), appletScopeBean.isAllow());
                }
            }
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("openSetting");
            jSONObjectApiOk.put("authSetting", jSONObject);
            if (getWithSubscriptions()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mainSwitch", true);
                JSONObject jSONObject3 = new JSONObject();
                List<TemplateInfo> list = this.noticeList;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noticeList");
                }
                for (TemplateInfo templateInfo : list) {
                    if (templateInfo.getMessageTemplateId().length() != 0) {
                        templateInfo.updateAuthResult();
                        jSONObject3.put(templateInfo.getMessageTemplateId(), templateInfo.getAuthResult());
                    }
                }
                jSONObject2.put("itemSettings", jSONObject3);
                jSONObjectApiOk.put("subscriptionsSetting", jSONObject2);
            }
            Intent intent = new Intent();
            intent.putExtra(EXTRA_OPEN_SETTING_RESULT, jSONObjectApiOk.toString());
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 666 && resultCode == -1) {
            TemplateInfo template = (TemplateInfo) CommonKt.getGSon().fromJson(data != null ? data.getStringExtra(EXTRA_TEMPLATE_JSON) : null, TemplateInfo.class);
            Intrinsics.checkExpressionValueIsNotNull(template, "template");
            reportTemplateAuthInfo(template);
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws JSONException {
        super.onCreate(savedInstanceState);
        if (getAppId() == null) {
            finish();
            return;
        }
        setContentView(R.layout.fin_applet_activity_applet_scope_setting);
        initView();
        requestSubscribeList();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() throws JSONException {
        super.onResume();
        if (getAppId() == null) {
            finish();
            return;
        }
        AppletScopeManager appletScopeManager = this.scopeManager;
        if (appletScopeManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scopeManager");
        }
        this.scopeList = appletScopeManager.getAppletScopeList(true);
        updateHint();
        AppletScopeRVAdapter appletScopeRVAdapter = this.adapter;
        if (appletScopeRVAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        List<AppletScopeBean> list = this.scopeList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scopeList");
        }
        appletScopeRVAdapter.setList(list);
        AppletScopeRVAdapter appletScopeRVAdapter2 = this.adapter;
        if (appletScopeRVAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        appletScopeRVAdapter2.notifyDataSetChanged();
    }
}
