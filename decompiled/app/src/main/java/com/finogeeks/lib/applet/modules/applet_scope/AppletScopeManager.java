package com.finogeeks.lib.applet.modules.applet_scope;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.b;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.chain.IScopeRequestChainCallback;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainParam;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainProcessor;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainResult;
import com.finogeeks.lib.applet.modules.applet_scope.chain.node.PrivacyRequestScopeStatus;
import com.finogeeks.lib.applet.modules.applet_scope.chain.node.ScopeAuthStrategyChainNode;
import com.finogeeks.lib.applet.modules.applet_scope.chain.node.ScopeCheckAutoAuthorizeChainNode;
import com.finogeeks.lib.applet.modules.applet_scope.chain.node.ScopeFilterChainNode;
import com.finogeeks.lib.applet.modules.applet_scope.chain.node.ScopeRequestChainNode;
import com.finogeeks.lib.applet.modules.auth.constant.AuthEnum;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.PrivacyPermission;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import com.finogeeks.lib.applet.sdk.api.IAuthRequestHandler;
import com.finogeeks.lib.applet.sdk.api.IAuthResultHandler;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.f1;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppletScopeManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0016\u0018\u0000 Q2\u00020\u0001:\u0002PQB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J'\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050!\"\u00020\u0005¢\u0006\u0002\u0010\"J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020&0(2\u0006\u0010)\u001a\u00020\u001fJ\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/J\u000e\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020&J\u0010\u00102\u001a\u0004\u0018\u00010&2\u0006\u00103\u001a\u00020\u0005J\u0010\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u0005H\u0002J\b\u00106\u001a\u00020\u001dH\u0002JB\u00107\u001a\u00020\u001d2\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050!\"\u00020\u00052!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001d09¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001bJ:\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010,\u001a\u00020-2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d09JD\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010,\u001a\u00020-2\u0006\u0010H\u001a\u00020\u001f2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d09H\u0002J8\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010,\u001a\u00020-2\u0006\u0010H\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020JH\u0002J*\u0010@\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020L2\u0006\u0010,\u001a\u00020-2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d09J\u0006\u0010M\u001a\u00020\u001dJ\u000e\u0010N\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "", f.X, "Landroid/content/Context;", "appId", "", "(Landroid/content/Context;Ljava/lang/String;)V", "iAuthRequestHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAuthRequestHandler;", "getIAuthRequestHandler", "()Lcom/finogeeks/lib/applet/sdk/api/IAuthRequestHandler;", "iAuthRequestHandler$delegate", "Lkotlin/Lazy;", "iAuthResultHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAuthResultHandler;", "getIAuthResultHandler", "()Lcom/finogeeks/lib/applet/sdk/api/IAuthResultHandler;", "iAuthResultHandler$delegate", "preferenceName", "getPreferenceName", "()Ljava/lang/String;", "receiver", "com/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager$receiver$2$1", "getReceiver", "()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager$receiver$2$1;", "receiver$delegate", "scopeListener", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager$AppletScopeListener;", "authResultCallback", "", WiseOpenHianalyticsData.UNION_RESULT, "", "requestAuths", "", "(Z[Ljava/lang/String;)V", "requestAuth", "deleteAppletScope", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "getAppletScopeList", "", "combineLocation", "getPrivacyRequestScopeStatus", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/PrivacyRequestScopeStatus;", "scopeRequest", "Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "privacySetting", "Lcom/finogeeks/lib/applet/rest/model/PrivacySetting;", "isAllowed", "bean", "isScopeValid", "scope", "migratePrefsDataV1", "storagePreferenceName", "migratePrefsDataV2", "preRequestAuth", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "preAllow", "([Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "registerScopeChange", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "requestScope", q2.b, "Landroidx/fragment/app/FragmentActivity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "requestCallback", "enablePreRequest", "chainCallback", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/IScopeRequestChainCallback;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "unregisterScopeChange", "updateAppletScope", "newBean", "AppletScopeListener", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeManager {
    private static final String ACTION_APPLET_SCOPE_CHANGE = "ACTION_APPLET_SCOPE_CHANGE";
    private static final String KEY_APPLET_SCOPE = "applet_scope";
    private static final String TAG = "AppletScopeManager";
    private final String appId;
    private final Context context;

    /* JADX INFO: renamed from: iAuthRequestHandler$delegate, reason: from kotlin metadata */
    private final Lazy iAuthRequestHandler;

    /* JADX INFO: renamed from: iAuthResultHandler$delegate, reason: from kotlin metadata */
    private final Lazy iAuthResultHandler;

    /* JADX INFO: renamed from: receiver$delegate, reason: from kotlin metadata */
    private final Lazy receiver;
    private AppletScopeListener scopeListener;
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeManager.class), "receiver", "getReceiver()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager$receiver$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeManager.class), "iAuthRequestHandler", "getIAuthRequestHandler()Lcom/finogeeks/lib/applet/sdk/api/IAuthRequestHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeManager.class), "iAuthResultHandler", "getIAuthResultHandler()Lcom/finogeeks/lib/applet/sdk/api/IAuthResultHandler;"))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AppletScopeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager$AppletScopeListener;", "", "onScopeChanged", "", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface AppletScopeListener {
        void onScopeChanged(AppletScopeBean scopeBean);
    }

    /* JADX INFO: compiled from: AppletScopeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager$Companion;", "", "()V", AppletScopeManager.ACTION_APPLET_SCOPE_CHANGE, "", "KEY_APPLET_SCOPE", "TAG", "getLocalMD5PreferenceName", "appId", "userId", "getLocalPreferenceName", "getScopePreferenceName", "oldPreferenceName", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final String getLocalMD5PreferenceName(String appId, String userId) {
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(userId, "userId");
            return appId + b0.a(userId);
        }

        @Deprecated(message = "本方法已废弃，仅仅用于兼容旧数据获取，建议使用getLocalMD5PreferenceName方法", replaceWith = @ReplaceWith(expression = "getLocalMD5PreferenceName(appId, userId)", imports = {}))
        public final String getLocalPreferenceName(String appId, String userId) {
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(userId, "userId");
            StringBuilder sb = new StringBuilder();
            sb.append(appId);
            String str = File.separator;
            Intrinsics.checkExpressionValueIsNotNull(str, "File.separator");
            sb.append(StringsKt.replace$default(userId, str, "_s_", false, 4, (Object) null));
            return sb.toString();
        }

        public final String getScopePreferenceName(String oldPreferenceName) {
            Intrinsics.checkParameterIsNotNull(oldPreferenceName, "oldPreferenceName");
            return oldPreferenceName + "_scope";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AppletScopeManager(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.context = context;
        this.appId = appId;
        this.receiver = LazyKt.lazy(new Function0<AppletScopeManager$receiver$2.AnonymousClass1>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$receiver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$receiver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                return new BroadcastReceiver() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$receiver$2.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        AppletScopeBean scope;
                        AppletScopeManager.AppletScopeListener appletScopeListener;
                        Intrinsics.checkParameterIsNotNull(context2, "context");
                        Intrinsics.checkParameterIsNotNull(intent, "intent");
                        if (!Intrinsics.areEqual(intent.getAction(), "ACTION_APPLET_SCOPE_CHANGE" + AppletScopeManager$receiver$2.this.this$0.appId) || (scope = (AppletScopeBean) intent.getParcelableExtra("scope")) == null || (appletScopeListener = AppletScopeManager$receiver$2.this.this$0.scopeListener) == null) {
                            return;
                        }
                        Intrinsics.checkExpressionValueIsNotNull(scope, "scope");
                        appletScopeListener.onScopeChanged(scope);
                    }
                };
            }
        });
        this.iAuthRequestHandler = LazyKt.lazy(new Function0<IAuthRequestHandler>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$iAuthRequestHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IAuthRequestHandler invoke() {
                try {
                    Object objNewInstance = Class.forName(FinAppEnv.INSTANCE.getFinAppConfig().getAuthRequestHandlerClass()).newInstance();
                    if (objNewInstance != null) {
                        return (IAuthRequestHandler) objNewInstance;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IAuthRequestHandler");
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        this.iAuthResultHandler = LazyKt.lazy(new Function0<IAuthResultHandler>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$iAuthResultHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IAuthResultHandler invoke() {
                try {
                    Object objNewInstance = Class.forName(FinAppEnv.INSTANCE.getFinAppConfig().getAuthResultHandlerClass()).newInstance();
                    if (objNewInstance != null) {
                        return (IAuthResultHandler) objNewInstance;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IAuthResultHandler");
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        Companion companion = INSTANCE;
        FinAppConfig finAppConfigA = b.a();
        String userId = finAppConfigA != null ? finAppConfigA.getUserId() : null;
        String localPreferenceName = companion.getLocalPreferenceName(appId, userId == null ? "" : userId);
        FinAppConfig finAppConfigA2 = b.a();
        String userId2 = finAppConfigA2 != null ? finAppConfigA2.getUserId() : null;
        String localMD5PreferenceName = companion.getLocalMD5PreferenceName(appId, userId2 != null ? userId2 : "");
        migratePrefsDataV1(localPreferenceName);
        migratePrefsDataV1(localMD5PreferenceName);
        migratePrefsDataV2();
    }

    private final IAuthRequestHandler getIAuthRequestHandler() {
        Lazy lazy = this.iAuthRequestHandler;
        KProperty kProperty = $$delegatedProperties[1];
        return (IAuthRequestHandler) lazy.getValue();
    }

    private final IAuthResultHandler getIAuthResultHandler() {
        Lazy lazy = this.iAuthResultHandler;
        KProperty kProperty = $$delegatedProperties[2];
        return (IAuthResultHandler) lazy.getValue();
    }

    private final String getPreferenceName() {
        Companion companion = INSTANCE;
        String str = this.appId;
        FinAppConfig finAppConfigA = b.a();
        String userId = finAppConfigA != null ? finAppConfigA.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        return companion.getScopePreferenceName(companion.getLocalMD5PreferenceName(str, userId));
    }

    private final AppletScopeManager$receiver$2.AnonymousClass1 getReceiver() {
        Lazy lazy = this.receiver;
        KProperty kProperty = $$delegatedProperties[0];
        return (AppletScopeManager$receiver$2.AnonymousClass1) lazy.getValue();
    }

    private final void migratePrefsDataV1(String storagePreferenceName) {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(storagePreferenceName, 4);
        if (sharedPreferences.contains(KEY_APPLET_SCOPE)) {
            String string = sharedPreferences.getString(KEY_APPLET_SCOPE, null);
            if (u.b((CharSequence) string)) {
                this.context.getSharedPreferences(getPreferenceName(), 4).edit().putString(KEY_APPLET_SCOPE, string).apply();
            }
            sharedPreferences.edit().remove(KEY_APPLET_SCOPE).apply();
        }
    }

    private final void migratePrefsDataV2() {
        Companion companion = INSTANCE;
        String str = this.appId;
        FinAppConfig finAppConfigA = b.a();
        String userId = finAppConfigA != null ? finAppConfigA.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        PrefDelegate.a.a(PrefDelegate.g, this.context, companion.getScopePreferenceName(companion.getLocalPreferenceName(str, userId)), getPreferenceName(), false, 8, null);
    }

    public final void authResultCallback(boolean result, String... requestAuths) {
        Intrinsics.checkParameterIsNotNull(requestAuths, "requestAuths");
        if (requestAuths.length == 0) {
            return;
        }
        for (String str : requestAuths) {
            authResultCallback(str, result);
        }
    }

    public final void deleteAppletScope(AppletScopeBean scopeBean) {
        Object next;
        Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
        List mutableList = CollectionsKt.toMutableList((Collection) getAppletScopeList(false));
        Iterator it = mutableList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AppletScopeBean) next).getScope(), scopeBean.getScope()));
        AppletScopeBean appletScopeBean = (AppletScopeBean) next;
        if (appletScopeBean != null) {
            mutableList.remove(appletScopeBean);
        }
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(getPreferenceName(), 4).edit();
        editorEdit.putString(KEY_APPLET_SCOPE, CommonKt.getGSon().toJson(mutableList));
        editorEdit.apply();
        Intent intent = new Intent(ACTION_APPLET_SCOPE_CHANGE + this.appId);
        intent.putExtra("scope", appletScopeBean);
        Context context = this.context;
        context.sendBroadcast(intent, CommonKt.broadcastPermission(context));
    }

    public final List<AppletScopeBean> getAppletScopeList(boolean combineLocation) {
        int iIndexOf;
        String string = this.context.getSharedPreferences(getPreferenceName(), 4).getString(KEY_APPLET_SCOPE, "");
        if (string == null || string.length() == 0) {
            return CollectionsKt.emptyList();
        }
        try {
            Object objFromJson = CommonKt.getGSon().fromJson(string, new TypeToken<List<? extends AppletScopeBean>>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$getAppletScopeList$type$1
            }.getType());
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson<List<AppletScopeBean>>(json, type)");
            List<AppletScopeBean> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith((Iterable) objFromJson, new Comparator<T>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$getAppletScopeList$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((AppletScopeBean) t).getScopeName(this.this$0.context), ((AppletScopeBean) t2).getScopeName(this.this$0.context));
                }
            }));
            if (!combineLocation) {
                return mutableList;
            }
            AppletScopeBean appletScopeBean = null;
            AppletScopeBean appletScopeBean2 = null;
            for (AppletScopeBean appletScopeBean3 : mutableList) {
                if (appletScopeBean3.isLocationScope()) {
                    appletScopeBean = appletScopeBean3;
                } else if (appletScopeBean3.isLocationBackgroundScope()) {
                    appletScopeBean2 = appletScopeBean3;
                }
            }
            if (appletScopeBean == null && appletScopeBean2 == null) {
                return mutableList;
            }
            if (appletScopeBean != null) {
                iIndexOf = mutableList.indexOf(appletScopeBean);
                mutableList.remove(appletScopeBean);
            } else {
                iIndexOf = 0;
            }
            if (appletScopeBean2 != null) {
                iIndexOf = mutableList.indexOf(appletScopeBean2);
                mutableList.remove(appletScopeBean2);
            }
            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_USER_LOCATION_BACKGROUND);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
            bean.setStatus(AppletScopeBean.INSTANCE.combineLocationScopeStatus(appletScopeBean, appletScopeBean2));
            mutableList.add(iIndexOf, bean);
            return mutableList;
        } catch (Exception e) {
            e.printStackTrace();
            return CollectionsKt.emptyList();
        }
    }

    public final PrivacyRequestScopeStatus getPrivacyRequestScopeStatus(ScopeRequest scopeRequest, PrivacySetting privacySetting) {
        List<PrivacyPermission> privacyPermission;
        Intrinsics.checkParameterIsNotNull(scopeRequest, "scopeRequest");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (privacySetting != null && (privacyPermission = privacySetting.getPrivacyPermission()) != null) {
            for (PrivacyPermission privacyPermission2 : privacyPermission) {
                if (privacyPermission2.alwaysRequest()) {
                    arrayList.add(privacyPermission2.getPermissionId());
                }
                if (privacyPermission2.requestOnce()) {
                    arrayList2.add(privacyPermission2.getPermissionId());
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (AppletScopeBean appletScopeBean : scopeRequest.getRequestScopeList()) {
            if (arrayList.contains(AppletScopeBean.INSTANCE.scopeToPermissionId(appletScopeBean.getScope()))) {
                arrayList3.add(appletScopeBean.getScope());
            }
            if (arrayList2.contains(AppletScopeBean.INSTANCE.scopeToPermissionId(appletScopeBean.getScope()))) {
                arrayList4.add(appletScopeBean.getScope());
            }
        }
        FLog.d$default(TAG, "alwaysRequestScopes: " + arrayList, null, 4, null);
        FLog.d$default(TAG, "requestOnceScopes: " + arrayList2, null, 4, null);
        return new PrivacyRequestScopeStatus(arrayList4, arrayList3);
    }

    public final boolean isAllowed(AppletScopeBean bean) {
        Object next;
        Intrinsics.checkParameterIsNotNull(bean, "bean");
        Iterator<T> it = getAppletScopeList(true).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AppletScopeBean) next).getScope(), bean.getScope()));
        AppletScopeBean appletScopeBean = (AppletScopeBean) next;
        if (appletScopeBean != null) {
            return appletScopeBean.isAllow();
        }
        return false;
    }

    public final AppletScopeBean isScopeValid(String scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return AppletScopeBean.INSTANCE.getBean(scope);
    }

    public final void preRequestAuth(final String[] requestAuths, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(requestAuths, "requestAuths");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        IAuthRequestHandler iAuthRequestHandler = getIAuthRequestHandler();
        if (iAuthRequestHandler == null) {
            callback.invoke(true);
            return;
        }
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        FinAppInfo finAppInfo = finContext != null ? finContext.getFinAppInfo() : null;
        if (finAppInfo == null || (!Intrinsics.areEqual(finAppInfo.getAppId(), this.appId))) {
            FLog.i$default(TAG, "appInfo is null or appId not match", null, 4, null);
            callback.invoke(false);
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        IAuthRequestHandler.IAuthRequestCallback iAuthRequestCallback = new IAuthRequestHandler.IAuthRequestCallback() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$preRequestAuth$$inlined$let$lambda$1
            @Override // com.finogeeks.lib.applet.sdk.api.IAuthRequestHandler.IAuthRequestCallback
            public void allowAuthRequest(final boolean preAllow) {
                f1.a().post(new Runnable() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$preRequestAuth$$inlined$let$lambda$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppletScopeManager$preRequestAuth$$inlined$let$lambda$1 appletScopeManager$preRequestAuth$$inlined$let$lambda$1 = AppletScopeManager$preRequestAuth$$inlined$let$lambda$1.this;
                        intRef.element++;
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        booleanRef2.element = booleanRef2.element && preAllow;
                        AppletScopeManager$preRequestAuth$$inlined$let$lambda$1 appletScopeManager$preRequestAuth$$inlined$let$lambda$2 = AppletScopeManager$preRequestAuth$$inlined$let$lambda$1.this;
                        if (intRef.element == requestAuths.length) {
                            callback.invoke(Boolean.valueOf(preAllow));
                        }
                    }
                });
            }
        };
        for (String str : requestAuths) {
            iAuthRequestHandler.onAuthRequest(this.context, finAppInfo, AuthEnum.INSTANCE.getAuthEnumFromValue(str), iAuthRequestCallback);
        }
    }

    public final void registerScopeChange(AppletScopeListener listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        ContextKt.registerReceiverCompat(this.context, getReceiver(), new IntentFilter(ACTION_APPLET_SCOPE_CHANGE + this.appId), CommonKt.broadcastPermission(this.context), null);
        this.scopeListener = listener;
    }

    public final void requestScope(Host host, ScopeRequest scopeRequest, Function1<? super Boolean, Unit> requestCallback) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(scopeRequest, "scopeRequest");
        Intrinsics.checkParameterIsNotNull(requestCallback, "requestCallback");
        requestScope(host.getL(), host.getC(), host.getFinAppConfig(), scopeRequest, requestCallback);
    }

    public final void unregisterScopeChange() {
        if (this.scopeListener != null) {
            this.context.unregisterReceiver(getReceiver());
            this.scopeListener = null;
        }
    }

    public final void updateAppletScope(AppletScopeBean newBean) {
        Object next;
        Intrinsics.checkParameterIsNotNull(newBean, "newBean");
        List mutableList = CollectionsKt.toMutableList((Collection) getAppletScopeList(false));
        Iterator it = mutableList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AppletScopeBean) next).getScope(), newBean.getScope()));
        AppletScopeBean appletScopeBean = (AppletScopeBean) next;
        if (appletScopeBean != null) {
            mutableList.remove(appletScopeBean);
        }
        mutableList.add(newBean);
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(getPreferenceName(), 4).edit();
        editorEdit.putString(KEY_APPLET_SCOPE, CommonKt.getGSon().toJson(mutableList));
        editorEdit.apply();
        Intent intent = new Intent(ACTION_APPLET_SCOPE_CHANGE + this.appId);
        intent.putExtra("scope", newBean);
        Context context = this.context;
        context.sendBroadcast(intent, CommonKt.broadcastPermission(context));
    }

    public final void requestScope(FragmentActivity activity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, ScopeRequest scopeRequest, Function1<? super Boolean, Unit> requestCallback) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(scopeRequest, "scopeRequest");
        Intrinsics.checkParameterIsNotNull(requestCallback, "requestCallback");
        requestScope(activity, finAppInfo, finAppConfig, scopeRequest, true, requestCallback);
    }

    private final void requestScope(FragmentActivity activity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, ScopeRequest scopeRequest, boolean enablePreRequest, final Function1<? super Boolean, Unit> requestCallback) {
        requestScope(activity, finAppInfo, finAppConfig, scopeRequest, enablePreRequest, new IScopeRequestChainCallback() { // from class: com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager$requestScope$chainCallback$1
            @Override // com.finogeeks.lib.applet.modules.applet_scope.chain.IScopeRequestChainCallback
            public void onRequestDone(ScopeRequestChainResult result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                requestCallback.invoke(Boolean.valueOf(result.getAllow()));
            }
        });
    }

    public final void authResultCallback(String requestAuth, boolean result) {
        FinAppInfo finAppInfo;
        Intrinsics.checkParameterIsNotNull(requestAuth, "requestAuth");
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        if (finContext == null || (finAppInfo = finContext.getFinAppInfo()) == null) {
            return;
        }
        if (!Intrinsics.areEqual(finAppInfo.getAppId(), this.appId)) {
            FLog.i$default(TAG, "appInfo is null or appId not match", null, 4, null);
            return;
        }
        AuthEnum authEnumFromValue = AuthEnum.INSTANCE.getAuthEnumFromValue(requestAuth);
        IAuthResultHandler iAuthResultHandler = getIAuthResultHandler();
        if (iAuthResultHandler != null) {
            iAuthResultHandler.onAuthResult(this.context, finAppInfo, authEnumFromValue, result);
        }
    }

    private final void requestScope(FragmentActivity activity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, ScopeRequest scopeRequest, boolean enablePreRequest, IScopeRequestChainCallback chainCallback) {
        ScopeRequestChainProcessor scopeRequestChainProcessor = new ScopeRequestChainProcessor();
        ScopeRequestChainParam scopeRequestChainParam = new ScopeRequestChainParam(activity, finAppInfo, finAppConfig, this, scopeRequest, false, 32, null);
        scopeRequestChainParam.setChainCallback(chainCallback);
        scopeRequestChainProcessor.addNode(new ScopeAuthStrategyChainNode());
        scopeRequestChainProcessor.addNode(new ScopeFilterChainNode());
        scopeRequestChainProcessor.addNode(new ScopeCheckAutoAuthorizeChainNode());
        ScopeRequestChainNode scopeRequestChainNode = new ScopeRequestChainNode();
        scopeRequestChainNode.setEnablePreRequest(enablePreRequest);
        scopeRequestChainProcessor.addNode(scopeRequestChainNode);
        scopeRequestChainProcessor.start(scopeRequestChainParam);
    }
}
