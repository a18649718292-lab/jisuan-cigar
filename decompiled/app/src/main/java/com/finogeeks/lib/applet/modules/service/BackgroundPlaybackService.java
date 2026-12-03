package com.finogeeks.lib.applet.modules.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.IBinder;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.f1;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundPlaybackService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J1\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J-\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/modules/service/BackgroundPlaybackService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "createNotificationChannel", com.umeng.ccg.a.z, "Landroid/app/PendingIntent;", "createPendingIntent", "(I)Landroid/app/PendingIntent;", "handleControlAction", "(I)V", "hideBackgroundPlaybackNotification", "setDefaultIcon", "", ProtocolActivity.EXTRA_TITLE, "posterUrl", "duration", "", "isPlaying", "showBackgroundPlaybackNotificationInternal", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "updateNotification", "updatePlaybackStateInternal", "(ZLjava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "currentPosterBitmap", "Landroid/graphics/Bitmap;", "Landroid/app/NotificationManager;", "notificationManager", "Landroid/app/NotificationManager;", "Lkotlin/Function1;", "onPlayPauseClick", "Lkotlin/jvm/functions/Function1;", "Landroid/widget/RemoteViews;", "remoteViews", "Landroid/widget/RemoteViews;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundPlaybackService extends Service {
    public static final a f = new a(null);
    private NotificationManager b;
    private RemoteViews c;
    private Bitmap d;
    private Function1<? super Boolean, Unit> e;

    /* JADX INFO: compiled from: BackgroundPlaybackService.kt */
    public static final class a {
        private a() {
        }

        public final void a(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.stopService(new Intent(context, (Class<?>) BackgroundPlaybackService.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: BackgroundPlaybackService.kt */
    static final class b implements Runnable {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;
        final /* synthetic */ BackgroundPlaybackService f;

        b(String str, String str2, int i, boolean z, BackgroundPlaybackService backgroundPlaybackService) {
            this.b = str;
            this.c = str2;
            this.d = i;
            this.e = z;
            this.f = backgroundPlaybackService;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f.a(this.b, this.c, this.d, this.e);
        }
    }

    /* JADX INFO: compiled from: BackgroundPlaybackService.kt */
    static final class c implements Runnable {
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ BackgroundPlaybackService e;

        c(boolean z, String str, String str2, BackgroundPlaybackService backgroundPlaybackService) {
            this.b = z;
            this.c = str;
            this.d = str2;
            this.e = backgroundPlaybackService;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.e.a(this.b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: BackgroundPlaybackService.kt */
    public static final class d implements BitmapCallback {
        d() {
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            FLog.d$default("PlaybackService", "Poster image loaded successfully", null, 4, null);
            RemoteViews remoteViews = BackgroundPlaybackService.this.c;
            if (remoteViews != null) {
                remoteViews.setImageViewBitmap(R.id.fin_applet_video_cover, r);
            }
            BackgroundPlaybackService.this.d();
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            FLog.e$default("PlaybackService", "load cover failed", null, 4, null);
            BackgroundPlaybackService.this.c();
            BackgroundPlaybackService.this.d();
        }
    }

    /* JADX INFO: compiled from: BackgroundPlaybackService.kt */
    public static final class e implements BitmapCallback {
        final /* synthetic */ RemoteViews a;
        final /* synthetic */ BackgroundPlaybackService b;

        e(RemoteViews remoteViews, BackgroundPlaybackService backgroundPlaybackService, boolean z, String str, String str2) {
            this.a = remoteViews;
            this.b = backgroundPlaybackService;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            FLog.d$default("PlaybackService", "Poster image updated successfully", null, 4, null);
            this.a.setImageViewBitmap(R.id.fin_applet_video_cover, r);
            this.b.d();
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            FLog.e$default("PlaybackService", "load cover failed", null, 4, null);
            int i = this.b.getPackageManager().getApplicationInfo(this.b.getPackageName(), 0).icon;
            try {
                this.a.setImageViewResource(R.id.fin_applet_video_cover, i);
                FLog.d$default("PlaybackService", "Using app icon: " + i, null, 4, null);
            } catch (Exception unused) {
                this.a.setImageViewResource(R.id.fin_applet_video_cover, android.R.drawable.ic_media_play);
                FLog.d$default("PlaybackService", "Using system default icon", null, 4, null);
            }
            this.b.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Notification notificationBuild;
        int i = getPackageManager().getApplicationInfo(getPackageName(), 0).icon;
        RemoteViews remoteViews = this.c;
        if (remoteViews == null) {
            FLog.w$default("PlaybackService", "RemoteViews is null, cannot update notification", null, 4, null);
            return;
        }
        FLog.d$default("PlaybackService", "Updating notification with custom RemoteViews", null, 4, null);
        if (Build.VERSION.SDK_INT >= 26) {
            a();
            notificationBuild = NotificationCompat$$ExternalSyntheticApiModelOutline0.m(this, "Media").setSmallIcon(i).setCustomContentView(remoteViews).setStyle(NotificationCompat$$ExternalSyntheticApiModelOutline0.m()).setOngoing(true).build();
        } else {
            notificationBuild = new Notification.Builder(this).setSmallIcon(i).setContent(remoteViews).setOngoing(true).build();
        }
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "if (Build.VERSION.SDK_IN…   .build()\n            }");
        FLog.d$default("PlaybackService", "Starting foreground service with notification, API level: " + Build.VERSION.SDK_INT, null, 4, null);
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                FLog.d$default("PlaybackService", "Using foreground service type: FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK", null, 4, null);
                startForeground(1001, notificationBuild, 2);
            } else {
                startForeground(1001, notificationBuild);
            }
            FLog.d$default("PlaybackService", "Foreground service started successfully with notification", null, 4, null);
        } catch (Exception e2) {
            FLog.e("PlaybackService", "Failed to start foreground service with notification", e2);
            stopSelf();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Object systemService = getSystemService("notification");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        this.b = (NotificationManager) systemService;
        FLog.d$default("PlaybackService", "BackgroundPlaybackService created, API level: " + Build.VERSION.SDK_INT, null, 4, null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        b();
        FLog.d$default("PlaybackService", "BackgroundPlaybackService destroyed", null, 4, null);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String stringExtra;
        int intExtra;
        FLog.d$default("PlaybackService", "BackgroundPlaybackService started with intent: " + intent, null, 4, null);
        if (intent != null && (intExtra = intent.getIntExtra("control_action", -1)) != -1) {
            b(intExtra);
            return 2;
        }
        if (intent != null && (stringExtra = intent.getStringExtra(com.umeng.ccg.a.z)) != null) {
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != -597564005) {
                if (iHashCode == 2045156077 && stringExtra.equals("show_notification")) {
                    String stringExtra2 = intent.getStringExtra(ProtocolActivity.EXTRA_TITLE);
                    if (stringExtra2 == null) {
                        stringExtra2 = "视频播放";
                    }
                    Intrinsics.checkExpressionValueIsNotNull(stringExtra2, "serviceIntent.getStringExtra(\"title\") ?: \"视频播放\"");
                    String stringExtra3 = intent.getStringExtra("posterUrl");
                    int intExtra2 = intent.getIntExtra("duration", 0);
                    boolean booleanExtra = intent.getBooleanExtra("isPlaying", false);
                    FLog.d$default("PlaybackService", "Processing show_notification action: title=" + stringExtra2 + ", posterUrl=" + stringExtra3 + ", isPlaying=" + booleanExtra, null, 4, null);
                    f1.a().postDelayed(new b(stringExtra2, stringExtra3, intExtra2, booleanExtra, this), 100L);
                }
            } else if (stringExtra.equals("update_state")) {
                boolean booleanExtra2 = intent.getBooleanExtra("isPlaying", false);
                String stringExtra4 = intent.getStringExtra(ProtocolActivity.EXTRA_TITLE);
                String stringExtra5 = intent.getStringExtra("posterUrl");
                FLog.d$default("PlaybackService", "Processing update_state action: isPlaying=" + booleanExtra2 + ", title=" + stringExtra4 + ", posterUrl=" + stringExtra5, null, 4, null);
                f1.a().postDelayed(new c(booleanExtra2, stringExtra4, stringExtra5, this), 100L);
            }
        }
        return 2;
    }

    private final void b() {
        NotificationManager notificationManager = this.b;
        if (notificationManager != null) {
            notificationManager.cancel(1001);
        }
        this.c = null;
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.d = null;
        this.e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        int i = getPackageManager().getApplicationInfo(getPackageName(), 0).icon;
        try {
            RemoteViews remoteViews = this.c;
            if (remoteViews != null) {
                remoteViews.setImageViewResource(R.id.fin_applet_video_cover, i);
            }
            FLog.d$default("PlaybackService", "Using app icon: " + i, null, 4, null);
        } catch (Exception unused) {
            RemoteViews remoteViews2 = this.c;
            if (remoteViews2 != null) {
                remoteViews2.setImageViewResource(R.id.fin_applet_video_cover, android.R.drawable.ic_media_play);
            }
            FLog.d$default("PlaybackService", "Using system default icon", null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            FLog.w$default("PlaybackService", "POST_NOTIFICATIONS permission not granted, cannot show notification", null, 4, null);
            return;
        }
        RemoteViews remoteViews = new RemoteViews(getPackageName(), R.layout.fin_applet_video_notification);
        remoteViews.setTextViewText(R.id.fin_applet_video_title, str);
        remoteViews.setImageViewResource(R.id.fin_applet_video_action_btn, z ? R.drawable.fin_ic_pause : R.drawable.fin_ic_play);
        remoteViews.setOnClickPendingIntent(R.id.fin_applet_video_action_btn, a(z ? 2 : 1));
        this.c = remoteViews;
        if (u.b((CharSequence) str2)) {
            ImageLoader.Companion companion = ImageLoader.INSTANCE;
            Context baseContext = getBaseContext();
            Intrinsics.checkExpressionValueIsNotNull(baseContext, "baseContext");
            companion.get(baseContext).load(str2, new d());
        } else {
            c();
        }
        d();
    }

    private final void b(int i) {
        if (i == 1) {
            Function1<? super Boolean, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(true);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            b();
            stopSelf();
            return;
        }
        Function1<? super Boolean, Unit> function2 = this.e;
        if (function2 != null) {
            function2.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, String str, String str2) {
        RemoteViews remoteViews = this.c;
        if (remoteViews != null) {
            remoteViews.setImageViewResource(R.id.fin_applet_video_action_btn, z ? R.drawable.fin_ic_pause : R.drawable.fin_ic_play);
            remoteViews.setOnClickPendingIntent(R.id.fin_applet_video_action_btn, a(z ? 2 : 1));
            if (str != null) {
                remoteViews.setTextViewText(R.id.fin_applet_video_title, str);
            }
            if (u.b((CharSequence) str2)) {
                ImageLoader.Companion companion = ImageLoader.INSTANCE;
                Context baseContext = getBaseContext();
                Intrinsics.checkExpressionValueIsNotNull(baseContext, "baseContext");
                companion.get(baseContext).load(str2, new e(remoteViews, this, z, str, str2));
            }
        }
        d();
    }

    private final void a() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM = NotificationCompat$$ExternalSyntheticApiModelOutline0.m("Media", "Media", 2);
            notificationChannelM.setLockscreenVisibility(1);
            notificationChannelM.setDescription("视频后台播放通知");
            notificationChannelM.setSound(null, null);
            notificationChannelM.enableVibration(false);
            notificationChannelM.enableLights(false);
            NotificationManager notificationManager = this.b;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelM);
            }
            FLog.d$default("PlaybackService", "Notification channel created: Media", null, 4, null);
        }
    }

    private final PendingIntent a(int i) {
        Intent intent = new Intent("com.finogeeks.lib.applet.media.video.background.ACTION_CONTROL");
        intent.putExtra(com.umeng.ccg.a.z, i);
        intent.setPackage(getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(this, i, intent, 201326592);
        Intrinsics.checkExpressionValueIsNotNull(broadcast, "PendingIntent.getBroadca…ndroid 12+ 幾乎必加\n        )");
        return broadcast;
    }
}
