package com.finogeeks.lib.applet.client;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.i.framework.FrameworkManager;
import com.finogeeks.lib.applet.i.sdk.SDKKeyInfo;
import com.finogeeks.lib.applet.i.sdk.b;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.IAppletConfigFactory;
import com.finogeeks.lib.applet.ipc.FinAppAIDLRouter;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.m.a.a;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogUtilsKt;
import com.finogeeks.lib.applet.sdk.api.AbsComponentRegister;
import com.finogeeks.lib.applet.sdk.api.AppletGrayVersionHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletApiManager;
import com.finogeeks.lib.applet.sdk.api.IAppletHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletLifecycleCallback;
import com.finogeeks.lib.applet.sdk.api.IAppletLifecycleObserver;
import com.finogeeks.lib.applet.sdk.api.IAppletOpenTypeHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletToolManager;
import com.finogeeks.lib.applet.sdk.api.IAppletTraceManager;
import com.finogeeks.lib.applet.sdk.api.IExtensionApiManager;
import com.finogeeks.lib.applet.sdk.api.IExtensionWebApiManager;
import com.finogeeks.lib.applet.sdk.api.IInitConfigVerifyHandler;
import com.finogeeks.lib.applet.sdk.api.INativeViewManager;
import com.finogeeks.lib.applet.sdk.api.IUserInfoHandler;
import com.finogeeks.lib.applet.sdk.impl.AppletApiManagerImpl;
import com.finogeeks.lib.applet.sdk.impl.AppletToolManagerImpl;
import com.finogeeks.lib.applet.sdk.impl.AppletTraceManagerImpl;
import com.finogeeks.lib.applet.sdk.impl.DefaultAppletHandler;
import com.finogeeks.lib.applet.sdk.impl.DefaultAppletLifecycleCallback;
import com.finogeeks.lib.applet.sdk.impl.ExtensionApiManagerImpl;
import com.finogeeks.lib.applet.sdk.impl.NativeViewManagerImpl;
import com.finogeeks.lib.applet.sdk.impl.WebApiManagerImpl;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.p0;
import com.finogeeks.xlog.XLogLevel;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FinAppClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010p\u001a\u00020q2\u000e\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010SH\u0000¢\u0006\u0002\bsJ\u0012\u0010t\u001a\u0004\u0018\u00010\u00042\u0006\u0010u\u001a\u00020vH\u0002J0\u0010w\u001a\u00020Y2\u0006\u0010u\u001a\u00020v2\n\b\u0002\u0010x\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010y\u001a\u0004\u0018\u00010z2\u0006\u0010{\u001a\u00020|H\u0007J\b\u0010}\u001a\u00020\u0004H\u0002J\u000f\u0010~\u001a\u0004\u0018\u00010:H\u0000¢\u0006\u0002\b\u007fJ\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010HJ\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010JH\u0000¢\u0006\u0003\b\u0082\u0001J\u001d\u0010\u0083\u0001\u001a\u0004\u0018\u00010H2\u0006\u0010x\u001a\u00020\u00042\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001J\u001f\u0010\u0086\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00012\u0006\u0010u\u001a\u00020v2\u0006\u0010x\u001a\u00020\u0004J*\u0010\u0089\u0001\u001a\u00020q2\u0006\u00109\u001a\u00020:2\u0006\u0010G\u001a\u00020H2\u0011\u0010\u008a\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010SJ\u001e\u0010\u008b\u0001\u001a\u00020q2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0004H\u0002J\u001e\u0010\u008f\u0001\u001a\u00020q2\b\u0010\u0090\u0001\u001a\u00030\u008d\u00012\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0004H\u0002J\u0014\u0010\u0092\u0001\u001a\u00020q2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0001H\u0002J\u0007\u0010\u0094\u0001\u001a\u00020YJ\u000f\u0010\u0095\u0001\u001a\u00020Y2\u0006\u0010u\u001a\u00020vJ\u0007\u0010\u0096\u0001\u001a\u00020YJ\u000f\u0010\u0097\u0001\u001a\u00020Y2\u0006\u0010u\u001a\u00020vJ\u001c\u0010\u0098\u0001\u001a\u00020q2\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u0004H\u0002J\u0019\u0010\u009c\u0001\u001a\u00020q2\u0006\u0010G\u001a\u00020H2\u0006\u00109\u001a\u00020:H\u0002J\u001f\u0010\u009d\u0001\u001a\u00020q2\u000e\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010SH\u0000¢\u0006\u0003\b\u009e\u0001J\u0012\u0010\u009f\u0001\u001a\u00020q2\u0007\u0010 \u0001\u001a\u00020<H\u0002J>\u0010¡\u0001\u001a\u00020q2\u0006\u0010u\u001a\u00020v2\u0007\u0010¢\u0001\u001a\u00020Y2\u0007\u0010£\u0001\u001a\u00020Y2\b\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010¦\u0001\u001a\u00020|2\b\u0010§\u0001\u001a\u00030¨\u0001J*\u0010©\u0001\u001a\u00020Y2\u0006\u0010u\u001a\u00020v2\u0006\u0010x\u001a\u00020\u00042\u0007\u0010ª\u0001\u001a\u00020\u00042\b\u0010\u0090\u0001\u001a\u00030«\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u0010/\u001a\u0002008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\n\u001a\u0004\b1\u00102R\u001b\u00104\u001a\u0002058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\n\u001a\u0004\b6\u00107R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010=\u001a\u00020>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\n\u001a\u0004\b?\u0010@R\u001b\u0010B\u001a\u00020C8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\n\u001a\u0004\bD\u0010ER\u0010\u0010G\u001a\u0004\u0018\u00010HX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010K\u001a\u0004\u0018\u00010LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR;\u0010Q\u001a\"\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010S0Rj\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010S`T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\n\u001a\u0004\bU\u0010VR\u001a\u0010X\u001a\u00020YX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u000e\u0010^\u001a\u00020YX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020YX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010`\u001a\u00020a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\n\u001a\u0004\bb\u0010cR\u001a\u0010e\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010j\u001a\u0004\u0018\u00010kX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006¬\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppClient;", "", "()V", "TAG", "", "appletApiManager", "Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager;", "getAppletApiManager", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager;", "appletApiManager$delegate", "Lkotlin/Lazy;", "appletHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler;", "getAppletHandler", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler;", "setAppletHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler;)V", "appletLifecycleCallback", "Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleCallback;", "getAppletLifecycleCallback$finapplet_release", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleCallback;", "setAppletLifecycleCallback$finapplet_release", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleCallback;)V", "appletLifecycleObserver", "Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleObserver;", "getAppletLifecycleObserver$finapplet_release", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleObserver;", "setAppletLifecycleObserver$finapplet_release", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletLifecycleObserver;)V", "appletOpenTypeHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAppletOpenTypeHandler;", "getAppletOpenTypeHandler", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletOpenTypeHandler;", "setAppletOpenTypeHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletOpenTypeHandler;)V", "appletProcessCallHandler", "Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletProcessCallHandler;", "getAppletProcessCallHandler$finapplet_release", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletProcessCallHandler;", "setAppletProcessCallHandler$finapplet_release", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletProcessCallHandler;)V", "appletSessionCallback", "Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletSessionCallback;", "getAppletSessionCallback$finapplet_release", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletSessionCallback;", "setAppletSessionCallback$finapplet_release", "(Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager$AppletSessionCallback;)V", "appletToolManager", "Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager;", "getAppletToolManager", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager;", "appletToolManager$delegate", "appletTraceManager", "Lcom/finogeeks/lib/applet/sdk/api/IAppletTraceManager;", "getAppletTraceManager", "()Lcom/finogeeks/lib/applet/sdk/api/IAppletTraceManager;", "appletTraceManager$delegate", "application", "Landroid/app/Application;", "configuration", "Landroid/content/res/Configuration;", "extensionApiManager", "Lcom/finogeeks/lib/applet/sdk/api/IExtensionApiManager;", "getExtensionApiManager", "()Lcom/finogeeks/lib/applet/sdk/api/IExtensionApiManager;", "extensionApiManager$delegate", "extensionWebApiManager", "Lcom/finogeeks/lib/applet/sdk/api/IExtensionWebApiManager;", "getExtensionWebApiManager", "()Lcom/finogeeks/lib/applet/sdk/api/IExtensionWebApiManager;", "extensionWebApiManager$delegate", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppManager", "Lcom/finogeeks/lib/applet/client/FinAppManager;", "grayVersionHandler", "Lcom/finogeeks/lib/applet/sdk/api/AppletGrayVersionHandler;", "getGrayVersionHandler", "()Lcom/finogeeks/lib/applet/sdk/api/AppletGrayVersionHandler;", "setGrayVersionHandler", "(Lcom/finogeeks/lib/applet/sdk/api/AppletGrayVersionHandler;)V", "initStatusObservers", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Lkotlin/collections/ArrayList;", "getInitStatusObservers", "()Ljava/util/ArrayList;", "initStatusObservers$delegate", "initSuccess", "", "getInitSuccess$finapplet_release", "()Z", "setInitSuccess$finapplet_release", "(Z)V", "isFirstInit", "isLicensed", "nativeViewManager", "Lcom/finogeeks/lib/applet/sdk/api/INativeViewManager;", "getNativeViewManager", "()Lcom/finogeeks/lib/applet/sdk/api/INativeViewManager;", "nativeViewManager$delegate", "sessionId", "getSessionId$finapplet_release", "()Ljava/lang/String;", "setSessionId$finapplet_release", "(Ljava/lang/String;)V", "userInfoHandler", "Lcom/finogeeks/lib/applet/sdk/api/IUserInfoHandler;", "getUserInfoHandler", "()Lcom/finogeeks/lib/applet/sdk/api/IUserInfoHandler;", "setUserInfoHandler", "(Lcom/finogeeks/lib/applet/sdk/api/IUserInfoHandler;)V", "addInitStatusObserver", "", "callback", "addInitStatusObserver$finapplet_release", "checkSDKKey", f.X, "Landroid/content/Context;", "exportLogFile", "appId", "date", "Ljava/util/Date;", "exportDir", "Ljava/io/File;", "generateSessionId", "getApplication", "getApplication$finapplet_release", "getFinAppConfig", "getFinAppManager", "getFinAppManager$finapplet_release", "getMergedFinAppConfig", "startParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "getScopeList", "", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "init", "finCallback", "initCallbackError", "code", "", f.U, "initCallbackProgress", "status", "info", "initCallbackSuccess", WiseOpenHianalyticsData.UNION_RESULT, "isDebugMode", "isFinAppProcess", "isInitSuccess", "isX5InitFinished", "onComponentRegister", "param", "Lcom/finogeeks/lib/applet/sdk/api/AbsComponentRegister$ComponentRegisterParam;", "className", "preloadFramework", "removeInitStatusObserver", "removeInitStatusObserver$finapplet_release", "resetSessionIdByConfiguration", "newConfig", "updateLogConfig", "enableLog", "enableXLogConsole", "logLevel", "Lcom/finogeeks/xlog/XLogLevel;", "logDir", "logMaxAliveSec", "", "updateScopeStatus", "scope", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppClient {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppClient.class), "appletApiManager", "getAppletApiManager()Lcom/finogeeks/lib/applet/sdk/api/IAppletApiManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppClient.class), "appletToolManager", "getAppletToolManager()Lcom/finogeeks/lib/applet/sdk/api/IAppletToolManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppClient.class), "appletTraceManager", "getAppletTraceManager()Lcom/finogeeks/lib/applet/sdk/api/IAppletTraceManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppClient.class), "extensionWebApiManager", "getExtensionWebApiManager()Lcom/finogeeks/lib/applet/sdk/api/IExtensionWebApiManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppClient.class), "extensionApiManager", "getExtensionApiManager()Lcom/finogeeks/lib/applet/sdk/api/IExtensionApiManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppClient.class), "nativeViewManager", "getNativeViewManager()Lcom/finogeeks/lib/applet/sdk/api/INativeViewManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppClient.class), "initStatusObservers", "getInitStatusObservers()Ljava/util/ArrayList;"))};
    public static final FinAppClient INSTANCE;
    private static final String TAG = "FinAppClient";

    /* JADX INFO: renamed from: appletApiManager$delegate, reason: from kotlin metadata */
    private static final Lazy appletApiManager;
    private static IAppletHandler appletHandler;
    private static IAppletLifecycleCallback appletLifecycleCallback;
    private static IAppletLifecycleObserver appletLifecycleObserver;
    private static IAppletOpenTypeHandler appletOpenTypeHandler;
    private static IAppletApiManager.AppletProcessCallHandler appletProcessCallHandler;
    private static IAppletApiManager.AppletSessionCallback appletSessionCallback;

    /* JADX INFO: renamed from: appletToolManager$delegate, reason: from kotlin metadata */
    private static final Lazy appletToolManager;

    /* JADX INFO: renamed from: appletTraceManager$delegate, reason: from kotlin metadata */
    private static final Lazy appletTraceManager;
    private static Application application;
    private static Configuration configuration;

    /* JADX INFO: renamed from: extensionApiManager$delegate, reason: from kotlin metadata */
    private static final Lazy extensionApiManager;

    /* JADX INFO: renamed from: extensionWebApiManager$delegate, reason: from kotlin metadata */
    private static final Lazy extensionWebApiManager;
    private static FinAppConfig finAppConfig;
    private static FinAppManager finAppManager;
    private static AppletGrayVersionHandler grayVersionHandler;

    /* JADX INFO: renamed from: initStatusObservers$delegate, reason: from kotlin metadata */
    private static final Lazy initStatusObservers;
    private static boolean initSuccess;
    private static boolean isFirstInit;
    private static boolean isLicensed;

    /* JADX INFO: renamed from: nativeViewManager$delegate, reason: from kotlin metadata */
    private static final Lazy nativeViewManager;
    private static String sessionId;
    private static IUserInfoHandler userInfoHandler;

    static {
        FinAppClient finAppClient = new FinAppClient();
        INSTANCE = finAppClient;
        appletApiManager = LazyKt.lazy(new Function0<AppletApiManagerImpl>() { // from class: com.finogeeks.lib.applet.client.FinAppClient$appletApiManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AppletApiManagerImpl invoke() {
                return new AppletApiManagerImpl();
            }
        });
        appletToolManager = LazyKt.lazy(new Function0<AppletToolManagerImpl>() { // from class: com.finogeeks.lib.applet.client.FinAppClient$appletToolManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AppletToolManagerImpl invoke() {
                return new AppletToolManagerImpl();
            }
        });
        appletTraceManager = LazyKt.lazy(new Function0<AppletTraceManagerImpl>() { // from class: com.finogeeks.lib.applet.client.FinAppClient$appletTraceManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AppletTraceManagerImpl invoke() {
                return new AppletTraceManagerImpl();
            }
        });
        extensionWebApiManager = LazyKt.lazy(new Function0<WebApiManagerImpl>() { // from class: com.finogeeks.lib.applet.client.FinAppClient$extensionWebApiManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final WebApiManagerImpl invoke() {
                return new WebApiManagerImpl();
            }
        });
        extensionApiManager = LazyKt.lazy(new Function0<ExtensionApiManagerImpl>() { // from class: com.finogeeks.lib.applet.client.FinAppClient$extensionApiManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ExtensionApiManagerImpl invoke() {
                return new ExtensionApiManagerImpl();
            }
        });
        appletHandler = new DefaultAppletHandler();
        nativeViewManager = LazyKt.lazy(new Function0<NativeViewManagerImpl>() { // from class: com.finogeeks.lib.applet.client.FinAppClient$nativeViewManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final NativeViewManagerImpl invoke() {
                return new NativeViewManagerImpl();
            }
        });
        appletLifecycleCallback = new DefaultAppletLifecycleCallback();
        isFirstInit = true;
        sessionId = finAppClient.generateSessionId();
        initStatusObservers = LazyKt.lazy(new Function0<ArrayList<FinCallback<Object>>>() { // from class: com.finogeeks.lib.applet.client.FinAppClient$initStatusObservers$2
            @Override // kotlin.jvm.functions.Function0
            public final ArrayList<FinCallback<Object>> invoke() {
                return new ArrayList<>();
            }
        });
    }

    private FinAppClient() {
    }

    public static final /* synthetic */ Configuration access$getConfiguration$p(FinAppClient finAppClient) {
        return configuration;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x003b  */
    private final String checkSDKKey(Context context) {
        boolean z;
        List<FinStoreConfig> finStoreConfigs;
        if (isLicensed) {
            return null;
        }
        FinAppConfig finAppConfig2 = finAppConfig;
        List<FinStoreConfig> finStoreConfigs2 = finAppConfig2 != null ? finAppConfig2.getFinStoreConfigs() : null;
        if (finStoreConfigs2 == null || finStoreConfigs2.isEmpty()) {
            Log.e(TAG, "finStoreConfigs is null or empty!");
            return "finStoreConfigs is null or empty!";
        }
        FinAppConfig finAppConfig3 = finAppConfig;
        IInitConfigVerifyHandler initConfigVerifyHandler = finAppConfig3 != null ? finAppConfig3.getInitConfigVerifyHandler() : null;
        if (initConfigVerifyHandler == null) {
            z = false;
        } else {
            FinAppConfig finAppConfig4 = finAppConfig;
            if (b.a(finAppConfig4 != null ? finAppConfig4.getFinkey() : null)) {
                z = true;
            } else {
                z = false;
            }
        }
        ArrayList<FinStoreConfig> arrayList = new ArrayList();
        ArrayList<FinStoreConfig> arrayList2 = new ArrayList();
        FinAppConfig finAppConfig5 = finAppConfig;
        if (finAppConfig5 != null && (finStoreConfigs = finAppConfig5.getFinStoreConfigs()) != null) {
            for (FinStoreConfig it : finStoreConfigs) {
                if (z && it.getExternalVerify()) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    arrayList.add(it);
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    arrayList2.add(it);
                }
            }
        }
        FinClipSDKCoreManager finClipSDKCoreManagerA = FinClipSDKCoreUtil.b.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z && (!arrayList.isEmpty())) {
            if (initConfigVerifyHandler == null) {
                Intrinsics.throwNpe();
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
            String strMessageDigestBySHA = finClipSDKCoreManagerA.messageDigestBySHA(string);
            FinClipSDKCoreManager finClipSDKCoreManagerB = a.b();
            Intrinsics.checkExpressionValueIsNotNull(finClipSDKCoreManagerB, "FinClipSDKCoreManagerHolder.getInstance()");
            String strEncodeBySM2 = finClipSDKCoreManagerA.encodeBySM2(string, finClipSDKCoreManagerB.getSDKCoreSecretKey());
            for (FinStoreConfig finStoreConfig : arrayList) {
                if (b.a.a(context, finStoreConfig, initConfigVerifyHandler, string, strMessageDigestBySHA, strEncodeBySM2)) {
                    isLicensed = true;
                } else {
                    Log.e(TAG, "FinStoreConfig(" + finStoreConfig.getApiServer() + ") external verify error");
                    linkedHashMap.put(finStoreConfig.getApiServer(), "external verify error");
                }
            }
        }
        for (FinStoreConfig finStoreConfig2 : arrayList2) {
            String sdkKey = finStoreConfig2.getSdkKey();
            String apiServer = finStoreConfig2.getApiServer();
            SDKKeyInfo sDKKeyInfoA = SDKKeyInfo.j.a(sdkKey);
            if (sDKKeyInfoA == null) {
                Log.e(TAG, "FinStoreConfig(" + apiServer + ") verify error");
                linkedHashMap.put(apiServer, "sdk Key is invalid");
            } else {
                String b = sDKKeyInfoA.getB();
                Application application2 = application;
                if (!Intrinsics.areEqual(b, application2 != null ? application2.getPackageName() : null)) {
                    Log.e(TAG, "FinStoreConfig(" + apiServer + ") sdkKey is not match bundleId");
                    StringBuilder sb = new StringBuilder("sdk key is not match application id:");
                    sb.append(b);
                    linkedHashMap.put(apiServer, sb.toString());
                } else {
                    isLicensed = true;
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return CommonKt.getGSon().toJson(linkedHashMap);
    }

    public static /* synthetic */ boolean exportLogFile$default(FinAppClient finAppClient, Context context, String str, Date date, File file, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            date = null;
        }
        return finAppClient.exportLogFile(context, str, date, file);
    }

    private final String generateSessionId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        return string;
    }

    private final ArrayList<FinCallback<Object>> getInitStatusObservers() {
        Lazy lazy = initStatusObservers;
        KProperty kProperty = $$delegatedProperties[6];
        return (ArrayList) lazy.getValue();
    }

    private final void initCallbackError(int code, String error) {
        Iterator<T> it = getInitStatusObservers().iterator();
        while (it.hasNext()) {
            ((FinCallback) it.next()).onError(code, error);
        }
        getInitStatusObservers().clear();
    }

    private final void initCallbackProgress(int status, String info) {
        Iterator<T> it = getInitStatusObservers().iterator();
        while (it.hasNext()) {
            ((FinCallback) it.next()).onProgress(status, info);
        }
    }

    private final void initCallbackSuccess(Object result) {
        Iterator<T> it = getInitStatusObservers().iterator();
        while (it.hasNext()) {
            ((FinCallback) it.next()).onSuccess(result);
        }
        getInitStatusObservers().clear();
    }

    private final void onComponentRegister(AbsComponentRegister.ComponentRegisterParam param, String className) {
        AbsComponentRegister absComponentRegister;
        try {
            Object objNewInstance = Class.forName(className).newInstance();
            if (!(objNewInstance instanceof AbsComponentRegister)) {
                objNewInstance = null;
            }
            absComponentRegister = (AbsComponentRegister) objNewInstance;
        } catch (Exception unused) {
            FLog.d$default(TAG, "ComponentRegister " + className + " 未使用", null, 4, null);
            absComponentRegister = null;
        }
        if (absComponentRegister != null) {
            absComponentRegister.onComponentRegister(param);
            FLog.d$default(TAG, "ComponentRegister " + className + " 已初始化", null, 4, null);
        }
    }

    private final void preloadFramework(final FinAppConfig finAppConfig2, final Application application2) {
        if (finAppConfig2.getFinStoreConfigs().isEmpty()) {
            return;
        }
        List<FinStoreConfig> finStoreConfigs = finAppConfig2.getFinStoreConfigs();
        Intrinsics.checkExpressionValueIsNotNull(finStoreConfigs, "finAppConfig.finStoreConfigs");
        final ArrayList arrayList = new ArrayList();
        for (Object obj : finStoreConfigs) {
            FinStoreConfig finStoreConfig = (FinStoreConfig) obj;
            if (finStoreConfig.getEnablePreloadFramework() && !finStoreConfig.isOffline()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            d.a(this, null, new Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppClient>, Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppClient.preloadFramework.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppClient> bVar) {
                    invoke2(bVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(com.finogeeks.lib.applet.modules.ext.b<FinAppClient> receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    for (FinStoreConfig config : arrayList) {
                        try {
                            FrameworkManager frameworkManager = new FrameworkManager(application2, finAppConfig2, null, 4, null);
                            Intrinsics.checkExpressionValueIsNotNull(config, "config");
                            frameworkManager.a(config);
                        } catch (Throwable th) {
                            FLog.e(FinAppClient.TAG, "preloadFramework getFramework error", th);
                        }
                    }
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetSessionIdByConfiguration(Configuration newConfig) {
        Configuration configuration2 = configuration;
        if (configuration2 == null) {
            sessionId = generateSessionId();
            Log.d(TAG, "onConfigurationChanged " + sessionId);
            return;
        }
        if (configuration2.equals(newConfig)) {
            Log.d(TAG, "onConfigurationChanged no change");
            return;
        }
        if (configuration2.orientation == newConfig.orientation && configuration2.keyboardHidden == newConfig.keyboardHidden && configuration2.screenWidthDp == newConfig.screenWidthDp && configuration2.screenHeightDp == newConfig.screenHeightDp) {
            sessionId = generateSessionId();
            Log.d(TAG, "onConfigurationChanged " + sessionId);
        }
    }

    public final void addInitStatusObserver$finapplet_release(FinCallback<Object> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        getInitStatusObservers().add(callback);
    }

    public final boolean exportLogFile(Context context, File file) {
        return exportLogFile$default(this, context, null, null, file, 6, null);
    }

    public final boolean exportLogFile(Context context, String str, File file) {
        return exportLogFile$default(this, context, str, null, file, 4, null);
    }

    public final boolean exportLogFile(Context context, String appId, Date date, File exportDir) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(exportDir, "exportDir");
        return FLog.INSTANCE.exportLogFile$finapplet_release(context, appId, date, exportDir);
    }

    public final IAppletApiManager getAppletApiManager() {
        Lazy lazy = appletApiManager;
        KProperty kProperty = $$delegatedProperties[0];
        return (IAppletApiManager) lazy.getValue();
    }

    public final IAppletHandler getAppletHandler() {
        return appletHandler;
    }

    public final IAppletLifecycleCallback getAppletLifecycleCallback$finapplet_release() {
        return appletLifecycleCallback;
    }

    public final IAppletLifecycleObserver getAppletLifecycleObserver$finapplet_release() {
        return appletLifecycleObserver;
    }

    public final IAppletOpenTypeHandler getAppletOpenTypeHandler() {
        return appletOpenTypeHandler;
    }

    public final IAppletApiManager.AppletProcessCallHandler getAppletProcessCallHandler$finapplet_release() {
        return appletProcessCallHandler;
    }

    public final IAppletApiManager.AppletSessionCallback getAppletSessionCallback$finapplet_release() {
        return appletSessionCallback;
    }

    public final IAppletToolManager getAppletToolManager() {
        Lazy lazy = appletToolManager;
        KProperty kProperty = $$delegatedProperties[1];
        return (IAppletToolManager) lazy.getValue();
    }

    public final IAppletTraceManager getAppletTraceManager() {
        Lazy lazy = appletTraceManager;
        KProperty kProperty = $$delegatedProperties[2];
        return (IAppletTraceManager) lazy.getValue();
    }

    public final Application getApplication$finapplet_release() {
        return application;
    }

    public final IExtensionApiManager getExtensionApiManager() {
        Lazy lazy = extensionApiManager;
        KProperty kProperty = $$delegatedProperties[4];
        return (IExtensionApiManager) lazy.getValue();
    }

    public final IExtensionWebApiManager getExtensionWebApiManager() {
        Lazy lazy = extensionWebApiManager;
        KProperty kProperty = $$delegatedProperties[3];
        return (IExtensionWebApiManager) lazy.getValue();
    }

    public final FinAppConfig getFinAppConfig() {
        return finAppConfig;
    }

    public final FinAppManager getFinAppManager$finapplet_release() {
        return finAppManager;
    }

    public final AppletGrayVersionHandler getGrayVersionHandler() {
        return grayVersionHandler;
    }

    public final boolean getInitSuccess$finapplet_release() {
        return initSuccess;
    }

    public final FinAppConfig getMergedFinAppConfig(String appId, FinAppInfo.StartParams startParams) {
        IAppletConfigFactory appletConfigFactory;
        FinSpecifiedAppletConfig finSpecifiedAppletConfigCreateAppletConfig;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppConfig finAppConfig2 = finAppConfig;
        return (finAppConfig2 == null || (appletConfigFactory = finAppConfig2.getAppletConfigFactory()) == null || (finSpecifiedAppletConfigCreateAppletConfig = appletConfigFactory.createAppletConfig(appId, startParams)) == null) ? finAppConfig : finSpecifiedAppletConfigCreateAppletConfig.merge$finapplet_release(finAppConfig2);
    }

    public final INativeViewManager getNativeViewManager() {
        Lazy lazy = nativeViewManager;
        KProperty kProperty = $$delegatedProperties[5];
        return (INativeViewManager) lazy.getValue();
    }

    public final List<AppletScopeBean> getScopeList(Context context, String appId) {
        Object obj;
        Object next;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        List<AppletScopeBean> mutableList = CollectionsKt.toMutableList((Collection) new AppletScopeManager(context, appId).getAppletScopeList(false));
        Iterator<T> it = mutableList.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AppletScopeBean) next).getScope(), AppletScopeBean.SCOPE_USER_LOCATION));
        AppletScopeBean appletScopeBean = (AppletScopeBean) next;
        for (Object obj2 : mutableList) {
            if (Intrinsics.areEqual(((AppletScopeBean) obj2).getScope(), AppletScopeBean.SCOPE_USER_LOCATION_BACKGROUND)) {
                obj = obj2;
                break;
            }
        }
        AppletScopeBean appletScopeBean2 = (AppletScopeBean) obj;
        AppletScopeBean.Status statusCombineLocationScopeStatus = AppletScopeBean.INSTANCE.combineLocationScopeStatus(appletScopeBean, appletScopeBean2);
        if (appletScopeBean != null && appletScopeBean2 != null) {
            appletScopeBean2.setStatus(statusCombineLocationScopeStatus);
            appletScopeBean.setStatus(statusCombineLocationScopeStatus.isAtLeastAllowWhenUsing() ? AppletScopeBean.Status.ALLOW : AppletScopeBean.Status.DISALLOW);
        } else if (appletScopeBean2 != null) {
            mutableList.add(new AppletScopeBean(AppletScopeBean.SCOPE_USER_LOCATION, statusCombineLocationScopeStatus.isAtLeastAllowWhenUsing() ? AppletScopeBean.Status.ALLOW : AppletScopeBean.Status.DISALLOW));
        }
        return mutableList;
    }

    public final String getSessionId$finapplet_release() {
        return sessionId;
    }

    public final IUserInfoHandler getUserInfoHandler() {
        return userInfoHandler;
    }

    public final void init(Application application2, final FinAppConfig finAppConfig2, FinCallback<Object> finCallback) {
        Intrinsics.checkParameterIsNotNull(application2, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig2, "finAppConfig");
        if (p0.c(application2)) {
            try {
                application = application2;
                com.finogeeks.lib.applet.utils.f.e(application2);
                Resources resources = application2.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "application.resources");
                configuration = resources.getConfiguration();
                Application application3 = application;
                if (application3 != null) {
                    application3.registerComponentCallbacks(new ComponentCallbacks() { // from class: com.finogeeks.lib.applet.client.FinAppClient.init.1
                        @Override // android.content.ComponentCallbacks
                        public void onConfigurationChanged(Configuration newConfig) {
                            Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
                            Log.d(FinAppClient.TAG, "onConfigurationChanged \r\n " + FinAppClient.access$getConfiguration$p(FinAppClient.INSTANCE) + " \r\n " + newConfig);
                            FinAppClient.INSTANCE.resetSessionIdByConfiguration(newConfig);
                            FinAppClient finAppClient = FinAppClient.INSTANCE;
                            FinAppClient.configuration = newConfig;
                        }

                        @Override // android.content.ComponentCallbacks
                        public void onLowMemory() {
                            Log.d(FinAppClient.TAG, "onLowMemory");
                        }
                    });
                }
                finAppConfig = finAppConfig2;
                if (finAppConfig2 != null) {
                    finAppConfig2.onUpdate = new Function0<Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppClient.init.2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            FinAppAIDLRouter.h.a(finAppConfig2.getUserId(), finAppConfig2.getChannel(), finAppConfig2.getPhone(), finAppConfig2.getMemberUserId());
                        }
                    };
                }
                finAppManager = new FinAppManager(application2, finAppConfig2);
                isLicensed = false;
                if (finCallback != null) {
                    INSTANCE.getInitStatusObservers().add(finCallback);
                }
                if (Build.VERSION.SDK_INT < finAppConfig2.getMinAndroidSdkVersion()) {
                    initCallbackError(Error.ErrorCodeInvalidSdkVersion, u.a(ContextKt.getLocalResString(application2, R.string.fin_applet_min_sdk_version_error, new Object[0]), null, 1, null));
                    return;
                }
                String strCheckSDKKey = checkSDKKey(application2);
                Log.d(TAG, "init isLicensed:" + isLicensed + " error:" + strCheckSDKKey);
                if (!isLicensed) {
                    initCallbackError(10000, ContextKt.getLocalResString(application2, R.string.fin_applet_sdk_init_fail, new Object[0]));
                    return;
                }
                FinAppInitializer finAppInitializer = new FinAppInitializer();
                FinAppManager finAppManager2 = finAppManager;
                if (finAppManager2 == null) {
                    Intrinsics.throwNpe();
                }
                finAppInitializer.start(application2, finAppConfig2, finAppManager2, isFirstInit);
                com.finogeeks.lib.applet.modules.log_delegate.a.b.a(finAppConfig2);
                onComponentRegister(new AbsComponentRegister.ComponentRegisterParam(application2, finAppConfig2), "com.finogeeks.mop.wechat.WeChatComponentRegister");
                preloadFramework(finAppConfig2, application2);
                initSuccess = true;
                isFirstInit = false;
                FLogUtilsKt.logFinSdkInit(finAppConfig2);
                initCallbackSuccess(strCheckSDKKey);
            } catch (Throwable th) {
                th.printStackTrace();
                Log.e(TAG, "init failed, error:" + th.getMessage());
                initCallbackError(10000, ContextKt.getLocalResString(application2, R.string.fin_applet_sdk_init_fail, new Object[0]));
            }
        }
    }

    public final boolean isDebugMode() {
        FinAppConfig finAppConfig2 = finAppConfig;
        return Intrinsics.areEqual((Object) (finAppConfig2 != null ? Boolean.valueOf(finAppConfig2.isDebugMode()) : null), (Object) true);
    }

    public final boolean isFinAppProcess(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return FinAppProcess.INSTANCE.a(context);
    }

    public final boolean isInitSuccess() {
        return initSuccess;
    }

    public final boolean isX5InitFinished(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        com.finogeeks.lib.applet.webview.b bVar = com.finogeeks.lib.applet.webview.b.a;
        FinAppConfig finAppConfig2 = finAppConfig;
        return bVar.a(context, finAppConfig2 != null ? Boolean.valueOf(finAppConfig2.isDisableTbs()) : null, null);
    }

    public final void removeInitStatusObserver$finapplet_release(FinCallback<Object> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        getInitStatusObservers().remove(callback);
    }

    public final void setAppletHandler(IAppletHandler iAppletHandler) {
        Intrinsics.checkParameterIsNotNull(iAppletHandler, "<set-?>");
        appletHandler = iAppletHandler;
    }

    public final void setAppletLifecycleCallback$finapplet_release(IAppletLifecycleCallback iAppletLifecycleCallback) {
        Intrinsics.checkParameterIsNotNull(iAppletLifecycleCallback, "<set-?>");
        appletLifecycleCallback = iAppletLifecycleCallback;
    }

    public final void setAppletLifecycleObserver$finapplet_release(IAppletLifecycleObserver iAppletLifecycleObserver) {
        appletLifecycleObserver = iAppletLifecycleObserver;
    }

    public final void setAppletOpenTypeHandler(IAppletOpenTypeHandler iAppletOpenTypeHandler) {
        appletOpenTypeHandler = iAppletOpenTypeHandler;
    }

    public final void setAppletProcessCallHandler$finapplet_release(IAppletApiManager.AppletProcessCallHandler appletProcessCallHandler2) {
        appletProcessCallHandler = appletProcessCallHandler2;
    }

    public final void setAppletSessionCallback$finapplet_release(IAppletApiManager.AppletSessionCallback appletSessionCallback2) {
        appletSessionCallback = appletSessionCallback2;
    }

    public final void setGrayVersionHandler(AppletGrayVersionHandler appletGrayVersionHandler) {
        grayVersionHandler = appletGrayVersionHandler;
    }

    public final void setInitSuccess$finapplet_release(boolean z) {
        initSuccess = z;
    }

    public final void setSessionId$finapplet_release(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        sessionId = str;
    }

    public final void setUserInfoHandler(IUserInfoHandler iUserInfoHandler) {
        userInfoHandler = iUserInfoHandler;
    }

    public final void updateLogConfig(Context context, boolean enableLog, boolean enableXLogConsole, XLogLevel logLevel, File logDir, long logMaxAliveSec) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(logLevel, "logLevel");
        Intrinsics.checkParameterIsNotNull(logDir, "logDir");
        FinAppConfig finAppConfig2 = finAppConfig;
        if (finAppConfig2 != null) {
            finAppConfig2.setEnableLog(enableLog);
            finAppConfig2.setEnableXLogConsole(enableXLogConsole);
            finAppConfig2.setLogLevel(logLevel);
            finAppConfig2.setXLogDir(logDir.getAbsolutePath());
            finAppConfig2.setLogMaxAliveSec(logMaxAliveSec);
        }
        FLog.INSTANCE.updateLogConfig$finapplet_release(context, enableLog, enableXLogConsole, logLevel, logDir, logMaxAliveSec);
    }

    public final boolean updateScopeStatus(Context context, String appId, String scope, AppletScopeBean.Status status) {
        Object next;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(status, "status");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, appId);
        Iterator<T> it = appletScopeManager.getAppletScopeList(false).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AppletScopeBean) next).getScope(), scope));
        AppletScopeBean appletScopeBean = (AppletScopeBean) next;
        if (appletScopeBean == null) {
            if (status == AppletScopeBean.Status.UNSET) {
                return false;
            }
            appletScopeBean = new AppletScopeBean(scope, status);
        }
        if (status == AppletScopeBean.Status.UNSET) {
            appletScopeManager.deleteAppletScope(appletScopeBean);
            return true;
        }
        appletScopeBean.setStatus(status);
        appletScopeManager.updateAppletScope(appletScopeBean);
        return true;
    }
}
