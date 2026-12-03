package com.finogeeks.lib.applet.modules.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ForegroundService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/modules/service/ForegroundService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Landroid/app/Notification;", "createNotification", "()Landroid/app/Notification;", "startForeground", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ForegroundService extends Service {
    public static final a b = new a(null);

    /* JADX INFO: compiled from: ForegroundService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/service/ForegroundService$Companion;", "", "()V", "NOTIFICATION_ID", "", "TAG", "", "start", "", f.X, "Landroid/content/Context;", "stop", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.service.ForegroundService$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ForegroundService.kt */
        static final class C0180a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Context b;
            final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0180a(Context context, int i) {
                super(0);
                this.b = context;
                this.c = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Intent intent = new Intent(this.b, (Class<?>) ForegroundService.class);
                int i = Build.VERSION.SDK_INT;
                if (i < 26) {
                    try {
                        this.b.startService(intent);
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
                if (i < 28) {
                    try {
                        this.b.startForegroundService(intent);
                        return;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return;
                    }
                }
                if (this.c >= 28 && !ContextKt.isPermissionDeclared(this.b, "android.permission.FOREGROUND_SERVICE")) {
                    FLog.e$default("ForegroundService", "ForegroundService need uses-permission:android.permission.FOREGROUND_SERVICE", null, 4, null);
                    return;
                }
                if (Build.VERSION.SDK_INT >= 34 && this.c >= 34 && !ContextKt.isPermissionDeclared(this.b, "android.permission.FOREGROUND_SERVICE_DATA_SYNC")) {
                    FLog.e$default("ForegroundService", "ForegroundService need uses-permission:android.permission.FOREGROUND_SERVICE_DATA_SYNC", null, 4, null);
                    return;
                }
                try {
                    this.b.startForegroundService(intent);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        }

        private a() {
        }

        public final void a(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            int i = context.getApplicationInfo().targetSdkVersion;
            C0180a c0180a = new C0180a(context, i);
            if (i < 33 || Build.VERSION.SDK_INT < 33) {
                c0180a.invoke2();
            } else {
                c0180a.invoke2();
            }
        }

        public final void b(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            try {
                context.stopService(new Intent(context, (Class<?>) ForegroundService.class));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final Notification a() {
        String str;
        Notification.Builder builder;
        String strA;
        String str2;
        String str3;
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        FinAppConfig.ForegroundServiceConfig foregroundServiceConfig = finAppConfig != null ? finAppConfig.getForegroundServiceConfig() : null;
        if (foregroundServiceConfig == null || (str = foregroundServiceConfig.notificationChannelId) == null) {
            str = "notification_channel_id_01";
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (foregroundServiceConfig == null || (str2 = foregroundServiceConfig.notificationChannelName) == null) {
                str2 = "Foreground Service Notification";
            }
            NotificationChannel notificationChannelM = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(str, str2, 1);
            if (foregroundServiceConfig == null || (str3 = foregroundServiceConfig.notificationChannelDesc) == null) {
                str3 = "Channel description";
            }
            notificationChannelM.setDescription(str3);
            notificationChannelM.setSound(null, null);
            Object systemService = getSystemService("notification");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
            }
            ((NotificationManager) systemService).createNotificationChannel(notificationChannelM);
            builder = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(this, str);
        } else {
            builder = new Notification.Builder(this);
            builder.setPriority(-2);
            builder.setSound(null);
        }
        if (foregroundServiceConfig == null || (strA = foregroundServiceConfig.notificationTitle) == null) {
            strA = u.a(getString(R.string.fin_applet_applet_running), null, 1, null);
        }
        builder.setSmallIcon(foregroundServiceConfig != null ? foregroundServiceConfig.notificationIcon : 0);
        builder.setContentTitle(strA);
        builder.setContentText(u.g(foregroundServiceConfig != null ? foregroundServiceConfig.notificationContent : null));
        Notification notificationBuild = builder.build();
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "build()");
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "builder.run {\n          …        build()\n        }");
        return notificationBuild;
    }

    private final void b() {
        Notification notificationA = a();
        if (Build.VERSION.SDK_INT < 29) {
            startForeground(12, notificationA);
            return;
        }
        try {
            startForeground(12, notificationA, 1);
        } catch (IllegalArgumentException unused) {
            startForeground(12, notificationA);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        FLog.d$default("ForegroundService", "onBind intent:" + intent, null, 4, null);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        FLog.d$default("ForegroundService", "onCreate", null, 4, null);
        b();
    }

    @Override // android.app.Service
    public void onDestroy() {
        FLog.d$default("ForegroundService", "onDestroy", null, 4, null);
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        FLog.d$default("ForegroundService", "onStartCommand", null, 4, null);
        b();
        return 2;
    }
}
