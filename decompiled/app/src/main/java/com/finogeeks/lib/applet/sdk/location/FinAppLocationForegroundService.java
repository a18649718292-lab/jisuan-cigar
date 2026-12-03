package com.finogeeks.lib.applet.sdk.location;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\u0006\u0017\u0018\u0019\u001a\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Landroid/app/Notification;", "createNotification", "()Landroid/app/Notification;", "getNotificationId", "()I", "startForeground", "Companion", "FinApp0", "FinApp1", "FinApp2", "FinApp3", "FinApp4", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class FinAppLocationForegroundService extends Service {
    public static final a b = new a(null);

    /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService$FinApp0;", "Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class FinApp0 extends FinAppLocationForegroundService {
    }

    /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService$FinApp1;", "Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class FinApp1 extends FinAppLocationForegroundService {
    }

    /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService$FinApp2;", "Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class FinApp2 extends FinAppLocationForegroundService {
    }

    /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService$FinApp3;", "Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class FinApp3 extends FinAppLocationForegroundService {
    }

    /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService$FinApp4;", "Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class FinApp4 extends FinAppLocationForegroundService {
    }

    /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/FinAppLocationForegroundService$Companion;", "", "()V", "NOTIFICATION_CHANNEL_ID", "", "NOTIFICATION_CHANNEL_NAME", "NOTIFICATION_ID", "", "NOTIFICATION_ID0", "NOTIFICATION_ID1", "NOTIFICATION_ID2", "NOTIFICATION_ID3", "NOTIFICATION_ID4", "TAG", "getForegroundService", "Ljava/lang/Class;", q2.b, "Landroid/app/Activity;", "start", "", "stop", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.location.FinAppLocationForegroundService$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
        static final class C0207a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Activity b;
            final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0207a(Activity activity, int i) {
                super(0);
                this.b = activity;
                this.c = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Activity activity = this.b;
                Intent intent = new Intent(activity, (Class<?>) FinAppLocationForegroundService.b.c(activity));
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
                    FLog.e$default("FinAppLocationForegroundService", "startLocationUpdateBackground need uses-permission:android.permission.FOREGROUND_SERVICE", null, 4, null);
                    return;
                }
                if (Build.VERSION.SDK_INT >= 34 && this.c >= 34 && !ContextKt.isPermissionDeclared(this.b, "android.permission.FOREGROUND_SERVICE_LOCATION")) {
                    FLog.e$default("FinAppLocationForegroundService", "startLocationUpdateBackground need uses-permission:android.permission.FOREGROUND_SERVICE_LOCATION", null, 4, null);
                    return;
                }
                try {
                    this.b.startForegroundService(intent);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        }

        /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ C0207a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(C0207a c0207a) {
                super(0);
                this.b = c0207a;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.b.invoke2();
            }
        }

        /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
        static final class c extends Lambda implements Function1<String[], Unit> {
            final /* synthetic */ C0207a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C0207a c0207a) {
                super(1);
                this.b = c0207a;
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FLog.d$default("FinAppLocationForegroundService", "user not granted permission POST_NOTIFICATIONS", null, 4, null);
                this.b.invoke2();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: FinAppLocationForegroundService.kt */
        static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ C0207a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(C0207a c0207a) {
                super(0);
                this.b = c0207a;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FLog.d$default("FinAppLocationForegroundService", "applet not granted permission POST_NOTIFICATIONS", null, 4, null);
                this.b.invoke2();
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> c(Activity activity) {
            if (activity instanceof FinAppHomeActivity.AppHome0) {
                return FinApp0.class;
            }
            if (activity instanceof FinAppHomeActivity.AppHome1) {
                return FinApp1.class;
            }
            if (activity instanceof FinAppHomeActivity.AppHome2) {
                return FinApp2.class;
            }
            if (activity instanceof FinAppHomeActivity.AppHome3) {
                return FinApp3.class;
            }
            return activity instanceof FinAppHomeActivity.AppHome4 ? FinApp4.class : FinAppLocationForegroundService.class;
        }

        public final void b(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            try {
                activity.stopService(new Intent(activity, c(activity)));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            int i = activity.getApplicationInfo().targetSdkVersion;
            C0207a c0207a = new C0207a(activity, i);
            if (i < 33 || Build.VERSION.SDK_INT < 33) {
                c0207a.invoke2();
            } else {
                PermissionKt.askForPermissions(activity, null, "android.permission.POST_NOTIFICATIONS").onGranted(new b(c0207a)).onDenied(new c(c0207a)).onDisallowByApplet((Function0<Unit>) new d(c0207a)).go();
            }
        }
    }

    private final Notification a() {
        Notification.Builder builder;
        String appTitle;
        FinAppInfo finAppInfo;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM = NotificationCompat$$ExternalSyntheticApiModelOutline0.m("location", "location", 3);
            notificationChannelM.setSound(null, null);
            Object systemService = getSystemService("notification");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
            }
            ((NotificationManager) systemService).createNotificationChannel(notificationChannelM);
            builder = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(this, "location");
        } else {
            builder = new Notification.Builder(this);
            builder.setPriority(0);
            builder.setSound(null);
        }
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        if (finContext == null || (finAppInfo = finContext.getFinAppInfo()) == null || (appTitle = finAppInfo.getAppTitle()) == null) {
            appTitle = "";
        }
        String strA = u.a(getString(R.string.fin_applet_location_notification_title, new Object[]{appTitle}), null, 1, null);
        String string = getString(R.string.fin_applet_location_notification_text);
        Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_a…cation_notification_text)");
        builder.setSmallIcon(R.drawable.fin_applet_notification_logo);
        builder.setContentTitle(strA);
        builder.setContentText(string);
        builder.setShowWhen(true);
        Notification notificationBuild = builder.build();
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "build()");
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "builder.run {\n          …        build()\n        }");
        return notificationBuild;
    }

    private final int b() {
        if (this instanceof FinApp0) {
            return 1002;
        }
        if (this instanceof FinApp1) {
            return 1003;
        }
        if (this instanceof FinApp2) {
            return 1004;
        }
        if (this instanceof FinApp3) {
            return 1005;
        }
        return this instanceof FinApp4 ? 1006 : 1001;
    }

    private final void c() {
        Notification notificationA = a();
        if (Build.VERSION.SDK_INT < 29) {
            startForeground(b(), notificationA);
            return;
        }
        try {
            startForeground(b(), notificationA, 8);
        } catch (IllegalArgumentException unused) {
            startForeground(b(), notificationA);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        FLog.d$default("FinAppLocationForegroundService", "onBind intent:" + intent, null, 4, null);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        FLog.d$default("FinAppLocationForegroundService", "onCreate", null, 4, null);
        c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        FLog.d$default("FinAppLocationForegroundService", "onDestroy", null, 4, null);
        stopForeground(true);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Bundle extras;
        StringBuilder sb = new StringBuilder("onStartCommand flags:");
        sb.append(flags);
        sb.append(" startId:");
        sb.append(startId);
        sb.append(" extras:");
        sb.append((intent == null || (extras = intent.getExtras()) == null) ? null : extras.toString());
        FLog.d$default("FinAppLocationForegroundService", sb.toString(), null, 4, null);
        c();
        return 2;
    }
}
