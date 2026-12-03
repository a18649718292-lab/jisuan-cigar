package com.finogeeks.lib.applet.api.media.backgroundaudio;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import androidx.core.app.NotificationManagerCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.umeng.analytics.AnalyticsConfig;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: BackgroundAudioService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\b*\u0001?\u0018\u00002\u00020\u00012\u00020\u0002:\u0001EB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J)\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010\u0015J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004J\u001b\u0010,\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u0010\u0015J\u0017\u00100\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010-J\u000f\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0002¢\u0006\u0004\b5\u0010\u0004R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010BR\u0016\u0010D\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00108¨\u0006F"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioService;", "Landroid/app/Service;", "Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager$Callback;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "onError", "Landroid/app/Notification;", "createNotification", "()Landroid/app/Notification;", "", ProtocolActivity.EXTRA_TITLE, "text", "Landroid/app/PendingIntent;", "pendingIntent0", "pendingIntent1", "pendingIntent2", "pendingIntent3", "createNotificationUseAndroidX", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Landroid/app/Notification;", "createSimpleNotification", "info", "logd", "(Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "bitmap", "onCoverImageLoaded", "(Landroid/graphics/Bitmap;)V", "onPlayCompletion", "onPlayPauseByFocusLoss", "onPlayStart", "pause", "play", "(Landroid/content/Intent;)V", "registerReceiver", "safetyCreateNotification", "seek", "startForeground", "stop", "stopIfNotPause", "unregisterReceiver", "updateNotification", "", "actionPlaying", "Z", "Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager;", "backgroundAudioManager$delegate", "Lkotlin/Lazy;", "getBackgroundAudioManager", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager;", "backgroundAudioManager", "com/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioService$broadcastReceiver$2$1", "broadcastReceiver$delegate", "getBroadcastReceiver", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioService$broadcastReceiver$2$1;", "broadcastReceiver", "isLogEnable", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundAudioService extends Service implements BackgroundAudioManager.a {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundAudioService.class), "backgroundAudioManager", "getBackgroundAudioManager()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundAudioService.class), "broadcastReceiver", "getBroadcastReceiver()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioService$broadcastReceiver$2$1;"))};
    private boolean b;
    private boolean d;
    private final Lazy c = LazyKt.lazy(new b());
    private final Lazy e = LazyKt.lazy(new c());

    /* JADX INFO: compiled from: BackgroundAudioService.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: BackgroundAudioService.kt */
    static final class b extends Lambda implements Function0<BackgroundAudioManager> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final BackgroundAudioManager invoke() {
            BackgroundAudioManager.b bVar = BackgroundAudioManager.E;
            BackgroundAudioService backgroundAudioService = BackgroundAudioService.this;
            return bVar.a(backgroundAudioService, backgroundAudioService);
        }
    }

    /* JADX INFO: compiled from: BackgroundAudioService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioService$broadcastReceiver$2$1", "invoke", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioService$broadcastReceiver$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function0<a> {

        /* JADX INFO: compiled from: BackgroundAudioService.kt */
        public static final class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if (action == null) {
                    return;
                }
                int iHashCode = action.hashCode();
                if (iHashCode == 227824637) {
                    if (action.equals("finclip.backgroundaudio.PAUSE")) {
                        BackgroundAudioService.this.h();
                    }
                } else if (iHashCode == 422685207) {
                    if (action.equals("finclip.backgroundaudio.EXIT")) {
                        BackgroundAudioService.this.l();
                    }
                } else if (iHashCode == 423001133 && action.equals("finclip.backgroundaudio.PLAY")) {
                    BackgroundAudioService.a(BackgroundAudioService.this, null, 1, null);
                }
            }
        }

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    static {
        new a(null);
    }

    private final Notification d() {
        String i = f().getI();
        String k = f().getK();
        if (k == null) {
            k = "";
        }
        if (k.length() > 0) {
            k = k + " - ";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(k);
        String j = f().getJ();
        if (j == null) {
            j = "";
        }
        sb.append((Object) j);
        String string = sb.toString();
        String packageName = getPackageName();
        Intent intent = new Intent("finclip.backgroundaudio.PREVIOUS").setPackage(packageName);
        Intrinsics.checkExpressionValueIsNotNull(intent, "Intent(NOTIFICATION_ACTI…).setPackage(packageName)");
        Intent intent2 = this.d ? new Intent("finclip.backgroundaudio.PAUSE").setPackage(packageName) : new Intent("finclip.backgroundaudio.PLAY").setPackage(packageName);
        Intrinsics.checkExpressionValueIsNotNull(intent2, "if (actionPlaying) {\n   …ge(packageName)\n        }");
        Intent intent3 = new Intent("finclip.backgroundaudio.NEXT").setPackage(packageName);
        Intrinsics.checkExpressionValueIsNotNull(intent3, "Intent(NOTIFICATION_ACTI…).setPackage(packageName)");
        Intent intent4 = new Intent("finclip.backgroundaudio.EXIT").setPackage(packageName);
        Intrinsics.checkExpressionValueIsNotNull(intent4, "Intent(NOTIFICATION_ACTI…).setPackage(packageName)");
        int i2 = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, intent, i2);
        PendingIntent broadcast2 = PendingIntent.getBroadcast(this, 0, intent2, i2);
        PendingIntent broadcast3 = PendingIntent.getBroadcast(this, 0, intent3, i2);
        PendingIntent broadcast4 = PendingIntent.getBroadcast(this, 0, intent4, i2);
        if (Build.VERSION.SDK_INT < 26) {
            int i3 = R.drawable.fin_applet_notification_previous;
            int i4 = this.d ? R.drawable.fin_applet_notification_pause : R.drawable.fin_applet_notification_play;
            int i5 = R.drawable.fin_applet_notification_next;
            int i6 = R.drawable.fin_applet_notification_exit;
            Notification.Action actionBuild = new Notification.Action.Builder(i3, "", broadcast).build();
            Intrinsics.checkExpressionValueIsNotNull(actionBuild, "Notification.Action.Buil…, pendingIntent0).build()");
            Notification.Action actionBuild2 = new Notification.Action.Builder(i4, "", broadcast2).build();
            Intrinsics.checkExpressionValueIsNotNull(actionBuild2, "Notification.Action.Buil…, pendingIntent1).build()");
            Notification.Action actionBuild3 = new Notification.Action.Builder(i5, "", broadcast3).build();
            Intrinsics.checkExpressionValueIsNotNull(actionBuild3, "Notification.Action.Buil…, pendingIntent2).build()");
            Notification.Action actionBuild4 = new Notification.Action.Builder(i6, "", broadcast4).build();
            Intrinsics.checkExpressionValueIsNotNull(actionBuild4, "Notification.Action.Buil…, pendingIntent3).build()");
            Notification.Builder builder = new Notification.Builder(this);
            builder.setPriority(-1);
            builder.setStyle(new Notification.MediaStyle().setShowActionsInCompactView(1, 2, 3));
            builder.setSound(null);
            builder.setSmallIcon(R.drawable.fin_applet_notification_logo);
            builder.setContentTitle(i);
            builder.setContentText(string);
            Bitmap p = f().getP();
            if (p != null) {
                builder.setLargeIcon(p);
            }
            builder.addAction(actionBuild);
            builder.addAction(actionBuild2);
            builder.addAction(actionBuild3);
            builder.addAction(actionBuild4);
            Notification notificationBuild = builder.build();
            Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "build()");
            return notificationBuild;
        }
        NotificationChannel notificationChannelM = NotificationCompat$$ExternalSyntheticApiModelOutline0.m("audio", "audio", 2);
        notificationChannelM.setSound(null, null);
        Object systemService = getSystemService("notification");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        ((NotificationManager) systemService).createNotificationChannel(notificationChannelM);
        Icon iconCreateWithResource = Icon.createWithResource(this, R.drawable.fin_applet_notification_previous);
        Intrinsics.checkExpressionValueIsNotNull(iconCreateWithResource, "Icon.createWithResource(…et_notification_previous)");
        Icon iconCreateWithResource2 = this.d ? Icon.createWithResource(this, R.drawable.fin_applet_notification_pause) : Icon.createWithResource(this, R.drawable.fin_applet_notification_play);
        Intrinsics.checkExpressionValueIsNotNull(iconCreateWithResource2, "if (actionPlaying) {\n   …n_play)\n                }");
        Icon iconCreateWithResource3 = Icon.createWithResource(this, R.drawable.fin_applet_notification_next);
        Intrinsics.checkExpressionValueIsNotNull(iconCreateWithResource3, "Icon.createWithResource(…applet_notification_next)");
        Icon iconCreateWithResource4 = Icon.createWithResource(this, R.drawable.fin_applet_notification_exit);
        Intrinsics.checkExpressionValueIsNotNull(iconCreateWithResource4, "Icon.createWithResource(…applet_notification_exit)");
        Notification.Action actionBuild5 = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(iconCreateWithResource, "", broadcast).build();
        Intrinsics.checkExpressionValueIsNotNull(actionBuild5, "Notification.Action.Buil…, pendingIntent0).build()");
        Notification.Action actionBuild6 = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(iconCreateWithResource2, "", broadcast2).build();
        Intrinsics.checkExpressionValueIsNotNull(actionBuild6, "Notification.Action.Buil…, pendingIntent1).build()");
        Notification.Action actionBuild7 = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(iconCreateWithResource3, "", broadcast3).build();
        Intrinsics.checkExpressionValueIsNotNull(actionBuild7, "Notification.Action.Buil…, pendingIntent2).build()");
        Notification.Action actionBuild8 = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(iconCreateWithResource4, "", broadcast4).build();
        Intrinsics.checkExpressionValueIsNotNull(actionBuild8, "Notification.Action.Buil…, pendingIntent3).build()");
        Notification.Builder builderM = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(this, "audio");
        builderM.setStyle(new Notification.MediaStyle().setShowActionsInCompactView(1, 2, 3));
        builderM.setSmallIcon(R.drawable.fin_applet_notification_logo);
        builderM.setContentTitle(i);
        builderM.setContentText(string);
        Bitmap p2 = f().getP();
        if (p2 != null) {
            builderM.setLargeIcon(p2);
        }
        builderM.addAction(actionBuild5);
        builderM.addAction(actionBuild6);
        builderM.addAction(actionBuild7);
        builderM.addAction(actionBuild8);
        Notification notificationBuild2 = builderM.build();
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild2, "build()");
        return notificationBuild2;
    }

    private final Notification e() {
        Notification.Builder builder;
        String i = f().getI();
        String k = f().getK();
        if (k == null) {
            k = "";
        }
        if (k.length() > 0) {
            k = k + " - ";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(k);
        String j = f().getJ();
        sb.append((Object) (j != null ? j : ""));
        String string = sb.toString();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM = NotificationCompat$$ExternalSyntheticApiModelOutline0.m("audio", "audio", 2);
            notificationChannelM.setSound(null, null);
            Object systemService = getSystemService("notification");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
            }
            ((NotificationManager) systemService).createNotificationChannel(notificationChannelM);
            builder = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(this, "audio");
        } else {
            builder = new Notification.Builder(this);
        }
        builder.setPriority(-1);
        builder.setSound(null);
        builder.setSmallIcon(R.drawable.fin_applet_notification_logo);
        builder.setContentTitle(i);
        builder.setContentText(string);
        Bitmap p = f().getP();
        if (p != null) {
            builder.setLargeIcon(p);
        }
        Notification notificationBuild = builder.build();
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "build()");
        return notificationBuild;
    }

    private final BackgroundAudioManager f() {
        Lazy lazy = this.c;
        KProperty kProperty = f[0];
        return (BackgroundAudioManager) lazy.getValue();
    }

    private final c.a g() {
        Lazy lazy = this.e;
        KProperty kProperty = f[1];
        return (c.a) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.d = false;
        f().g();
        o();
    }

    private final void i() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("finclip.backgroundaudio.PLAY");
        intentFilter.addAction("finclip.backgroundaudio.PAUSE");
        intentFilter.addAction("finclip.backgroundaudio.EXIT");
        ContextKt.registerReceiverCompat(this, g(), intentFilter, CommonKt.broadcastPermission(this), null);
    }

    private final Notification j() {
        try {
            return d();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("BackgroundAudioService", "createNotification failed! to create simple Notification");
            return e();
        }
    }

    private final void k() {
        Notification notificationJ = j();
        if (Build.VERSION.SDK_INT < 29) {
            startForeground(1001, notificationJ);
            return;
        }
        try {
            startForeground(1001, notificationJ, 2);
        } catch (IllegalArgumentException unused) {
            startForeground(1001, notificationJ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        this.d = false;
        f().i();
        stopSelf();
    }

    private final void m() {
        if (f().getS()) {
            return;
        }
        l();
    }

    private final void n() {
        unregisterReceiver(g());
    }

    private final void o() {
        NotificationManagerCompat.from(this).notify(1001, j());
    }

    @Override // com.finogeeks.lib.applet.api.media.backgroundaudio.BackgroundAudioManager.a
    public void c() {
        this.d = false;
        o();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        a("onBind intent:" + intent);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        k();
        i();
    }

    @Override // android.app.Service
    public void onDestroy() {
        a("onDestroy");
        l();
        f().a((BackgroundAudioManager.a) null);
        n();
        stopForeground(true);
    }

    @Override // com.finogeeks.lib.applet.api.media.backgroundaudio.BackgroundAudioManager.a
    public void onError() {
        this.d = false;
        o();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String stringExtra;
        Bundle extras;
        String string = null;
        f().a(intent != null ? intent.getStringExtra("appId") : null);
        boolean z = false;
        if (intent != null && intent.hasExtra("isLogEnable")) {
            this.b = intent.getBooleanExtra("isLogEnable", false);
            z = true;
        }
        StringBuilder sb = new StringBuilder("onStartCommand flags:");
        sb.append(flags);
        sb.append(" startId:");
        sb.append(startId);
        sb.append(" extras:");
        if (intent != null && (extras = intent.getExtras()) != null) {
            string = extras.toString();
        }
        sb.append(string);
        a(sb.toString());
        k();
        if (intent == null || (stringExtra = intent.getStringExtra(com.umeng.ccg.a.z)) == null) {
            return 2;
        }
        if (z) {
            f().a(this.b);
        }
        f().a(this);
        switch (stringExtra.hashCode()) {
            case 3443508:
                if (stringExtra.equals("play")) {
                    a(intent);
                }
                break;
            case 3526264:
                if (stringExtra.equals("seek")) {
                    b(intent);
                }
                break;
            case 3540994:
                if (stringExtra.equals("stop")) {
                    l();
                }
                break;
            case 106440182:
                if (stringExtra.equals("pause")) {
                    h();
                }
                break;
            case 557950146:
                if (stringExtra.equals("stopIfNotPause")) {
                    m();
                }
                break;
        }
        return 2;
    }

    private final void a(String str) {
        if (this.b) {
            Log.d("BackgroundAudioService", str);
        }
    }

    private final void b(Intent intent) {
        f().a(intent.getDoubleExtra("currentTime", 0.0d), true);
    }

    private final Notification a(String str, String str2, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4) {
        int i;
        try {
            Class<?> cls = Class.forName("androidx.core.app.NotificationCompat$Builder");
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(this);
            cls.getMethod("setPriority", Integer.TYPE).invoke(objNewInstance, -1);
            Method method = cls.getMethod("setStyle", Class.forName("androidx.core.app.NotificationCompat$Style"));
            Class<?> cls2 = Class.forName("androidx.media.app.NotificationCompat$MediaStyle");
            Object objNewInstance2 = cls2.newInstance();
            cls2.getMethod("setShowActionsInCompactView", int[].class).invoke(objNewInstance2, new int[]{1, 2, 3});
            method.invoke(objNewInstance, objNewInstance2);
            cls.getMethod("setSound", Uri.class).invoke(objNewInstance, null);
            cls.getMethod("setSmallIcon", Integer.TYPE).invoke(objNewInstance, Integer.valueOf(R.drawable.fin_applet_notification_logo));
            cls.getMethod("setContentTitle", CharSequence.class).invoke(objNewInstance, str);
            cls.getMethod("setContentText", CharSequence.class).invoke(objNewInstance, str2);
            Bitmap p = f().getP();
            if (p != null) {
                cls.getMethod("setLargeIcon", Bitmap.class).invoke(objNewInstance, p);
            }
            Method method2 = cls.getMethod("addAction", Integer.TYPE, CharSequence.class, PendingIntent.class);
            method2.invoke(objNewInstance, Integer.valueOf(R.drawable.fin_applet_notification_previous), "", pendingIntent);
            if (this.d) {
                i = R.drawable.fin_applet_notification_pause;
            } else {
                i = R.drawable.fin_applet_notification_play;
            }
            method2.invoke(objNewInstance, Integer.valueOf(i), "", pendingIntent2);
            method2.invoke(objNewInstance, Integer.valueOf(R.drawable.fin_applet_notification_next), "", pendingIntent3);
            method2.invoke(objNewInstance, Integer.valueOf(R.drawable.fin_applet_notification_exit), "", pendingIntent4);
            Object objInvoke = cls.getMethod("build", null).invoke(objNewInstance, null);
            if (objInvoke != null) {
                return (Notification) objInvoke;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Notification");
        } catch (Throwable th) {
            Log.e("BackgroundAudioService", th.toString());
            Log.e("BackgroundAudioService", "createNotificationUseAndroidX failed! please implementation 'appcompat-v7' or 'androidx'");
            Log.e("BackgroundAudioService", "createNotificationUseAndroidX failed! to create simple Notification");
            return e();
        }
    }

    @Override // com.finogeeks.lib.applet.api.media.backgroundaudio.BackgroundAudioManager.a
    public void b() {
        this.d = true;
        o();
    }

    static /* synthetic */ void a(BackgroundAudioService backgroundAudioService, Intent intent, int i, Object obj) {
        if ((i & 1) != 0) {
            intent = null;
        }
        backgroundAudioService.a(intent);
    }

    private final void a(Intent intent) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("src");
            if (stringExtra != null) {
                Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(\"src\") ?: return");
                String stringExtra2 = intent.getStringExtra(ProtocolActivity.EXTRA_TITLE);
                if (stringExtra2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(stringExtra2, "intent.getStringExtra(\"title\") ?: return");
                    String stringExtra3 = intent.getStringExtra("epname");
                    String stringExtra4 = intent.getStringExtra("singer");
                    String stringExtra5 = intent.getStringExtra("coverImgUrl");
                    double doubleExtra = intent.getDoubleExtra(AnalyticsConfig.RTD_START_TIME, 0.0d);
                    float floatExtra = intent.getFloatExtra("playbackRate", 1.0f);
                    this.d = true;
                    f().a(stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, doubleExtra, floatExtra);
                    o();
                    return;
                }
                return;
            }
            return;
        }
        this.d = true;
        f().h();
        o();
    }

    @Override // com.finogeeks.lib.applet.api.media.backgroundaudio.BackgroundAudioManager.a
    public void a(Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        o();
    }

    @Override // com.finogeeks.lib.applet.api.media.backgroundaudio.BackgroundAudioManager.a
    public void a() {
        this.d = false;
        o();
    }
}
