package com.finogeeks.lib.applet.client;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.Log;
import com.finogeeks.lib.applet.i.backgroudfetch.BackgroundFetchInitializer;
import com.finogeeks.lib.applet.i.f.a;
import com.finogeeks.lib.applet.i.sdk.SDKKeyInfo;
import com.finogeeks.lib.applet.i.tbs.TbsInitializer;
import com.finogeeks.lib.applet.ipc.FinAppAIDLRouter;
import com.finogeeks.lib.applet.main.PreLaunchService;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.b;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log_delegate.LogDelegateManager;
import com.finogeeks.lib.applet.modules.report.CommonReporter;
import com.finogeeks.lib.applet.modules.webview.WebViewCookieManager;
import com.finogeeks.lib.applet.rest.g;
import com.finogeeks.lib.applet.service.j2v8.download.J2V8Downloader;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.n;
import com.finogeeks.lib.applet.webview.WebView;
import com.umeng.analytics.pro.f;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J&\u0010\u0018\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppInitializer;", "", "()V", "checkCallLicenseConfig", "", "finAppManager", "Lcom/finogeeks/lib/applet/client/FinAppManager;", "checkCommonApmReport", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "application", "Landroid/app/Application;", "checkPrivateApmReport", "downloadJ2V8", f.X, "Landroid/content/Context;", "initAIDLRouter", "initBackgroundFetchTask", "initGrayVersionManager", "initLog", "initRetrofit", "initWebView", "preLaunchAppletProcess", "sendRebindBroadcast", "start", "isFirstInit", "", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppInitializer {
    private static final String TAG = "FinAppInitializer";

    private final void checkCallLicenseConfig(FinAppManager finAppManager) {
        finAppManager.checkLicenseConfigWhenInit();
    }

    private final void checkCommonApmReport(FinAppConfig finAppConfig, Application application) {
        List<FinStoreConfig> finStoreConfigs = finAppConfig.getFinStoreConfigs();
        Intrinsics.checkExpressionValueIsNotNull(finStoreConfigs, "finAppConfig.finStoreConfigs");
        Iterator<T> it = finStoreConfigs.iterator();
        while (it.hasNext()) {
            SDKKeyInfo sDKKeyInfoA = SDKKeyInfo.j.a(((FinStoreConfig) it.next()).getSdkKey());
            if (sDKKeyInfoA == null || (!Intrinsics.areEqual((Object) sDKKeyInfoA.getC(), (Object) true))) {
                return;
            }
        }
        new CommonReporter(application).a();
    }

    private final void checkPrivateApmReport(FinAppManager finAppManager) {
        finAppManager.checkPrivateApmReportWhenInit();
    }

    private final void downloadJ2V8(final Context context, FinAppConfig finAppConfig) {
        if (c1.l(context, n.a()) || !finAppConfig.isEnableJ2V8()) {
            return;
        }
        d.a(this, null, new Function1<b<FinAppInitializer>, Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppInitializer.downloadJ2V8.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b<FinAppInitializer> bVar) {
                invoke2(bVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(b<FinAppInitializer> receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                try {
                    new J2V8Downloader(context).a();
                } catch (Throwable th) {
                    FLog.e(FinAppInitializer.TAG, "downloadJ2V8So failed", th);
                }
            }
        }, 1, null);
    }

    private final void initAIDLRouter(Application application) {
        FinAppAIDLRouter.h.a(application);
    }

    private final void initBackgroundFetchTask(FinAppConfig finAppConfig, Application application) {
        int backgroundFetchPeriod = finAppConfig.getBackgroundFetchPeriod();
        if (backgroundFetchPeriod != 0) {
            new BackgroundFetchInitializer().a(backgroundFetchPeriod, application);
        }
    }

    private final void initGrayVersionManager() {
        a.b.a();
    }

    private final void initLog(Application application, FinAppConfig finAppConfig) {
        FLog.INSTANCE.init$finapplet_release(application, null, finAppConfig);
        LogDelegateManager.d.a(finAppConfig);
    }

    private final void initRetrofit() {
        g.d.a();
    }

    private final void initWebView(final Context context, final FinAppConfig finAppConfig) {
        d.a(context, new Function1<Context, Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppInitializer.initWebView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context2) {
                invoke2(context2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.finogeeks.lib.applet.client.FinAppInitializer.initWebView.1.1
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        try {
                            if (!finAppConfig.isDebugMode()) {
                                return false;
                            }
                            WebView.INSTANCE.a(true);
                            return false;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return false;
                        }
                    }
                });
            }
        });
        final List<String> needToRemoveCookiesDomains = finAppConfig.getNeedToRemoveCookiesDomains();
        final boolean zA = Build.VERSION.SDK_INT > 33 ? false : com.finogeeks.lib.applet.webview.b.a.a();
        if (needToRemoveCookiesDomains != null || zA) {
            d.a(this, null, new Function1<b<FinAppInitializer>, Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppInitializer.initWebView.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(b<FinAppInitializer> bVar) {
                    invoke2(bVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(b<FinAppInitializer> receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    try {
                        List<String> list = needToRemoveCookiesDomains;
                        if (list != null) {
                            new WebViewCookieManager().a(list);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (zA) {
                        TbsInitializer.a(new TbsInitializer(context), finAppConfig, null, 2, null);
                    }
                }
            }, 1, null);
        }
    }

    private final void preLaunchAppletProcess(FinAppConfig finAppConfig, Context context) {
        if (finAppConfig.isEnablePreNewProcess()) {
            try {
                context.startService(new Intent(context, PreLaunchService.c.a().get(0)));
                Log.d("PreLaunchService", "launch PreLaunchService0");
            } catch (Throwable unused) {
            }
        }
    }

    private final void sendRebindBroadcast(Application application) {
        Intent intent = new Intent("com.finogeeks.lib.applet.ipc.FinAppAIDLService.Rebind");
        intent.setPackage(application.getPackageName());
        application.sendBroadcast(intent, CommonKt.broadcastPermission(application));
    }

    public final void start(Application application, FinAppConfig finAppConfig, FinAppManager finAppManager, boolean isFirstInit) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(finAppManager, "finAppManager");
        initLog(application, finAppConfig);
        FLog.d$default(TAG, "start " + isFirstInit, null, 4, null);
        if (isFirstInit) {
            initAIDLRouter(application);
            initWebView(application, finAppConfig);
            downloadJ2V8(application, finAppConfig);
            initGrayVersionManager();
            preLaunchAppletProcess(finAppConfig, application);
            initBackgroundFetchTask(finAppConfig, application);
            checkCommonApmReport(finAppConfig, application);
        }
        checkPrivateApmReport(finAppManager);
        checkCallLicenseConfig(finAppManager);
        initRetrofit();
        sendRebindBroadcast(application);
    }
}
