package com.finogeeks.lib.applet.modules.applet_scope;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.d.filestore.h;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletScopeRequestCallback;
import com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeDialog;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import com.finogeeks.lib.applet.sdk.api.AppletDelegateHandlerFactory;
import com.finogeeks.lib.applet.sdk.api.ICustomScopeRequestHandler;
import com.finogeeks.lib.applet.sdk.api.ScopeInfo;
import com.huawei.hms.network.embedded.q2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppletScopeDialogHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u001d\u001a\u00020\u0014J\u0012\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0006\u0010&\u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeDialogHelper;", "", q2.b, "Landroidx/fragment/app/FragmentActivity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "appletScopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "requestCallback", "Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletScopeRequestCallback;", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletScopeRequestCallback;)V", "getRequestCallback", "()Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletScopeRequestCallback;", "setRequestCallback", "(Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletScopeRequestCallback;)V", "requestScopeKey", "", "scopeRequestHandler", "Lcom/finogeeks/lib/applet/sdk/api/ICustomScopeRequestHandler;", "getScopeRequestHandler", "()Lcom/finogeeks/lib/applet/sdk/api/ICustomScopeRequestHandler;", "scopeRequestHandler$delegate", "Lkotlin/Lazy;", "showMethodInvoked", "", "getScopeString", "handlerCustomScopeRequest", "handler", "scopeResult", "", "status", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "scopeInfo", "Lcom/finogeeks/lib/applet/sdk/api/ScopeInfo;", "show", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeDialogHelper {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeDialogHelper.class), "scopeRequestHandler", "getScopeRequestHandler()Lcom/finogeeks/lib/applet/sdk/api/ICustomScopeRequestHandler;"))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy requestScopeMap$delegate = LazyKt.lazy(new Function0<Map<String, List<AppletScopeRequestCallback>>>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeDialogHelper$Companion$requestScopeMap$2
        @Override // kotlin.jvm.functions.Function0
        public final Map<String, List<AppletScopeRequestCallback>> invoke() {
            return new LinkedHashMap();
        }
    });
    private final FragmentActivity activity;
    private final AppletScopeManager appletScopeManager;
    private final FinAppConfig finAppConfig;
    private final FinAppInfo finAppInfo;
    private AppletScopeRequestCallback requestCallback;
    private final String requestScopeKey;
    private final AppletScopeBean scopeBean;

    /* JADX INFO: renamed from: scopeRequestHandler$delegate, reason: from kotlin metadata */
    private final Lazy scopeRequestHandler;
    private boolean showMethodInvoked;

    /* JADX INFO: compiled from: AppletScopeDialogHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R/\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeDialogHelper$Companion;", "", "()V", "requestScopeMap", "", "", "", "Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletScopeRequestCallback;", "getRequestScopeMap", "()Ljava/util/Map;", "requestScopeMap$delegate", "Lkotlin/Lazy;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "requestScopeMap", "getRequestScopeMap()Ljava/util/Map;"))};

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, List<AppletScopeRequestCallback>> getRequestScopeMap() {
            Lazy lazy = AppletScopeDialogHelper.requestScopeMap$delegate;
            Companion companion = AppletScopeDialogHelper.INSTANCE;
            KProperty kProperty = $$delegatedProperties[0];
            return (Map) lazy.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AppletScopeDialogHelper(FragmentActivity activity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, AppletScopeManager appletScopeManager, AppletScopeBean scopeBean, AppletScopeRequestCallback appletScopeRequestCallback) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(appletScopeManager, "appletScopeManager");
        Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
        this.activity = activity;
        this.finAppInfo = finAppInfo;
        this.finAppConfig = finAppConfig;
        this.appletScopeManager = appletScopeManager;
        this.scopeBean = scopeBean;
        this.requestCallback = appletScopeRequestCallback;
        this.requestScopeKey = finAppInfo.getAppId() + "_" + scopeBean.getScope();
        this.scopeRequestHandler = LazyKt.lazy(new Function0<ICustomScopeRequestHandler>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeDialogHelper$scopeRequestHandler$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ICustomScopeRequestHandler invoke() {
                AppletDelegateHandlerFactory appletDelegateHandlerFactory = AppletDelegateHandlerFactory.INSTANCE;
                String customScopeRequestHandlerClass = this.this$0.finAppConfig.getCustomScopeRequestHandlerClass();
                if (customScopeRequestHandlerClass == null) {
                    return null;
                }
                try {
                    if (StringsKt.isBlank(customScopeRequestHandlerClass)) {
                        return null;
                    }
                    Class<?> cls = Class.forName(customScopeRequestHandlerClass);
                    if (ICustomScopeRequestHandler.class.isAssignableFrom(cls)) {
                        Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                        if (objNewInstance != null) {
                            return (ICustomScopeRequestHandler) objNewInstance;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.ICustomScopeRequestHandler");
                    }
                    FLog.d$default("createInstance", "Class " + customScopeRequestHandlerClass + " is not assignable to " + Reflection.getOrCreateKotlinClass(ICustomScopeRequestHandler.class).getQualifiedName(), null, 4, null);
                    return null;
                } catch (Throwable th) {
                    FLog.d("newInstance", "Failed to create instance for class: " + customScopeRequestHandlerClass, th);
                    return null;
                }
            }
        });
    }

    private final ICustomScopeRequestHandler getScopeRequestHandler() {
        Lazy lazy = this.scopeRequestHandler;
        KProperty kProperty = $$delegatedProperties[0];
        return (ICustomScopeRequestHandler) lazy.getValue();
    }

    private final boolean handlerCustomScopeRequest(ICustomScopeRequestHandler handler) {
        if (handler == null) {
            return false;
        }
        StoreManager.a aVar = StoreManager.n;
        Context applicationContext = this.activity.getApplicationContext();
        if (applicationContext == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
        }
        h hVarC = StoreManager.a.a(aVar, (Application) applicationContext, false, 2, null).c();
        String appId = this.finAppInfo.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        PrivacySetting privacySettingE = hVarC.e(appId);
        final ScopeInfo scopeInfo = new ScopeInfo(this.scopeBean.getScope(), this.scopeBean.getDesc(this.activity), this.scopeBean.getDetailDesc(this.activity, privacySettingE, this.finAppConfig.getAuthDescStrategy() == 1, this.finAppInfo.getAppJson()), privacySettingE != null ? privacySettingE.getCustomDocName() : null, privacySettingE != null ? privacySettingE.getCustomDocUrl() : null);
        return handler.onScopeRequest(this.activity, this.finAppInfo, scopeInfo, new Function1<AppletScopeBean.Status, Unit>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeDialogHelper.handlerCustomScopeRequest.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppletScopeBean.Status status) {
                invoke2(status);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AppletScopeBean.Status status) {
                Intrinsics.checkParameterIsNotNull(status, "status");
                AppletScopeDialogHelper.this.scopeResult(status, scopeInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scopeResult(AppletScopeBean.Status status, ScopeInfo scopeInfo) {
        this.scopeBean.setStatus(status);
        ICustomScopeRequestHandler scopeRequestHandler = getScopeRequestHandler();
        if (Intrinsics.areEqual((Object) (scopeRequestHandler != null ? Boolean.valueOf(scopeRequestHandler.autoWriteScopeAfterRequest(this.activity, this.finAppInfo, scopeInfo)) : null), (Object) true)) {
            this.appletScopeManager.updateAppletScope(this.scopeBean);
        }
        List<AppletScopeRequestCallback> list = (List) INSTANCE.getRequestScopeMap().get(this.requestScopeKey);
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
    }

    public final AppletScopeRequestCallback getRequestCallback() {
        return this.requestCallback;
    }

    public final String getScopeString() {
        return this.scopeBean.getScope();
    }

    public final void setRequestCallback(AppletScopeRequestCallback appletScopeRequestCallback) {
        this.requestCallback = appletScopeRequestCallback;
    }

    public final void show() {
        if (this.showMethodInvoked) {
            return;
        }
        this.showMethodInvoked = true;
        Companion companion = INSTANCE;
        List arrayList = (List) companion.getRequestScopeMap().get(this.requestScopeKey);
        if (arrayList == null) {
            arrayList = new ArrayList();
            companion.getRequestScopeMap().put(this.requestScopeKey, arrayList);
        }
        arrayList.add(this.requestCallback);
        if (arrayList.size() <= 1 && !handlerCustomScopeRequest(getScopeRequestHandler())) {
            new AppletScopeDialog(this.activity, this.finAppInfo, this.finAppConfig, this.appletScopeManager, companion.getRequestScopeMap(), this.requestScopeKey, this.scopeBean).show();
        }
    }
}
