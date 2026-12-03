package com.finogeeks.lib.applet.api;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeCustomDialog;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.q2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ScopeApi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 $2\u00020\u0001:\u0001$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0014\u0010 \u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0019\u0010\u001a¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/api/ScopeApi;", "Lcom/finogeeks/lib/applet/api/BaseApi;", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "getActivity", "()Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "activity$delegate", "Lkotlin/Lazy;", "appId", "", "getAppId", "()Ljava/lang/String;", "appId$delegate", "dialog", "Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeCustomDialog;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo$delegate", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "getScopeManager", "()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager$delegate", "checkScope", "", "view", "Landroid/view/View;", "dismiss", "list", "", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class ScopeApi extends BaseApi {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScopeApi.class), "appId", "getAppId()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScopeApi.class), q2.b, "getActivity()Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScopeApi.class), "scopeManager", "getScopeManager()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScopeApi.class), "finAppInfo", "getFinAppInfo()Lcom/finogeeks/lib/applet/client/FinAppInfo;"))};
    private static final String TAG = "ScopeApi";

    /* JADX INFO: renamed from: activity$delegate, reason: from kotlin metadata */
    private final Lazy activity;

    /* JADX INFO: renamed from: appId$delegate, reason: from kotlin metadata */
    private final Lazy appId;
    private AppletScopeCustomDialog dialog;

    /* JADX INFO: renamed from: finAppInfo$delegate, reason: from kotlin metadata */
    private final Lazy finAppInfo;

    /* JADX INFO: renamed from: scopeManager$delegate, reason: from kotlin metadata */
    private final Lazy scopeManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScopeApi(final Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.appId = LazyKt.lazy(new Function0<String>() { // from class: com.finogeeks.lib.applet.api.ScopeApi$appId$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                if (FinAppClient.INSTANCE.isFinAppProcess(context)) {
                    String currentAppletId = FinAppProcessClient.INSTANCE.getAppletProcessApiManager().getCurrentAppletId();
                    if (currentAppletId != null) {
                        return currentAppletId;
                    }
                } else {
                    String currentAppletId2 = FinAppClient.INSTANCE.getAppletApiManager().getCurrentAppletId();
                    if (currentAppletId2 != null) {
                        return currentAppletId2;
                    }
                }
                return "";
            }
        });
        this.activity = LazyKt.lazy(new Function0<FinAppHomeActivity>() { // from class: com.finogeeks.lib.applet.api.ScopeApi$activity$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FinAppHomeActivity invoke() {
                Activity appletActivity = FinAppEnv.INSTANCE.getAppletActivity(this.this$0.getAppId());
                if (!(appletActivity instanceof FinAppHomeActivity)) {
                    appletActivity = null;
                }
                return (FinAppHomeActivity) appletActivity;
            }
        });
        this.scopeManager = LazyKt.lazy(new Function0<AppletScopeManager>() { // from class: com.finogeeks.lib.applet.api.ScopeApi$scopeManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AppletScopeManager invoke() {
                return new AppletScopeManager(context, this.this$0.getAppId());
            }
        });
        this.finAppInfo = LazyKt.lazy(new Function0<FinAppInfo>() { // from class: com.finogeeks.lib.applet.api.ScopeApi$finAppInfo$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FinAppInfo invoke() {
                FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
                if (finContext != null) {
                    return finContext.getFinAppInfo();
                }
                return null;
            }
        });
    }

    private final FinAppHomeActivity getActivity() {
        Lazy lazy = this.activity;
        KProperty kProperty = $$delegatedProperties[1];
        return (FinAppHomeActivity) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAppId() {
        Lazy lazy = this.appId;
        KProperty kProperty = $$delegatedProperties[0];
        return (String) lazy.getValue();
    }

    private final AppletScopeManager getScopeManager() {
        Lazy lazy = this.scopeManager;
        KProperty kProperty = $$delegatedProperties[2];
        return (AppletScopeManager) lazy.getValue();
    }

    public final void checkScope(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        FinAppHomeActivity activity = getActivity();
        if (activity == null) {
            FLog.w$default(TAG, "activity is null", null, 4, null);
            return;
        }
        AppletScopeCustomDialog appletScopeCustomDialog = this.dialog;
        if (appletScopeCustomDialog != null) {
            appletScopeCustomDialog.dismiss();
        }
        AppletScopeCustomDialog appletScopeCustomDialog2 = new AppletScopeCustomDialog(activity.a(), view);
        this.dialog = appletScopeCustomDialog2;
        appletScopeCustomDialog2.show();
    }

    public final void dismiss(List<AppletScopeBean> list) {
        Intrinsics.checkParameterIsNotNull(list, "list");
        AppletScopeCustomDialog appletScopeCustomDialog = this.dialog;
        if (appletScopeCustomDialog == null || appletScopeCustomDialog == null || !appletScopeCustomDialog.isShowing()) {
            FLog.w$default(TAG, "dismiss when dialog is not showing", null, 4, null);
            return;
        }
        for (AppletScopeBean appletScopeBean : list) {
            FLog.i$default(TAG, "update " + appletScopeBean.getScope() + ", status: " + appletScopeBean.getStatus(), null, 4, null);
            if (!AppletScopeBean.INSTANCE.getINTERNAL_SCOPE_LIST().contains(appletScopeBean.getScope())) {
                getScopeManager().updateAppletScope(appletScopeBean);
            }
        }
        AppletScopeCustomDialog appletScopeCustomDialog2 = this.dialog;
        if (appletScopeCustomDialog2 != null) {
            appletScopeCustomDialog2.dismiss();
        }
    }

    public final FinAppInfo getFinAppInfo() {
        Lazy lazy = this.finAppInfo;
        KProperty kProperty = $$delegatedProperties[3];
        return (FinAppInfo) lazy.getValue();
    }
}
