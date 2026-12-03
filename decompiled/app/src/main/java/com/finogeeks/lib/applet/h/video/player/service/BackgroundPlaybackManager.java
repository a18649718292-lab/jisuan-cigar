package com.finogeeks.lib.applet.h.video.player.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.service.BackgroundPlaybackService;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.h.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: BackgroundPlaybackManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u001d\u0018\u00002\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJC\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ+\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/service/BackgroundPlaybackManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "videoPlayerId", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;)V", "", "hideBackgroundPlaybackNotification", "()V", "registerReceiver", "release", ProtocolActivity.EXTRA_TITLE, "posterUrl", "", "duration", "", "isPlaying", "Lkotlin/Function1;", "onPlayPauseClick", "showBackgroundPlaybackNotification", "(Ljava/lang/String;Ljava/lang/String;IZLkotlin/jvm/functions/Function1;)V", "unregisterReceiver", "updatePlaybackState", "(ZLjava/lang/String;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentActivity;", f.X, "Landroidx/fragment/app/FragmentActivity;", "com/finogeeks/lib/applet/media/video/player/service/BackgroundPlaybackManager$controlReceiver$1", "controlReceiver", "Lcom/finogeeks/lib/applet/media/video/player/service/BackgroundPlaybackManager$controlReceiver$1;", "Lkotlin/Function0;", "onCloseClick", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundPlaybackManager {
    private final FragmentActivity a;
    private Function1<? super Boolean, Unit> b;
    private Function0<Unit> c;
    private final b d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.h.a$a */
    /* JADX INFO: compiled from: BackgroundPlaybackManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.h.a$b */
    /* JADX INFO: compiled from: BackgroundPlaybackManager.kt */
    public static final class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Function0 function0;
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.finogeeks.lib.applet.media.video.background.ACTION_CONTROL")) {
                int intExtra = intent.getIntExtra(com.umeng.ccg.a.z, 0);
                if (intExtra == 1) {
                    Function1 function1 = BackgroundPlaybackManager.this.b;
                    if (function1 != null) {
                        return;
                    }
                    return;
                }
                if (intExtra != 2) {
                    if (intExtra == 3 && (function0 = BackgroundPlaybackManager.this.c) != null) {
                        return;
                    }
                    return;
                }
                Function1 function2 = BackgroundPlaybackManager.this.b;
                if (function2 != null) {
                }
            }
        }
    }

    static {
        new a(null);
    }

    public BackgroundPlaybackManager(Host host, String videoPlayerId) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        this.a = host.getL();
        this.d = new b();
        c();
    }

    private final void c() {
        try {
            IntentFilter intentFilter = new IntentFilter("com.finogeeks.lib.applet.media.video.background.ACTION_CONTROL");
            if (Build.VERSION.SDK_INT >= 33) {
                this.a.registerReceiver(this.d, intentFilter, 4);
            } else {
                this.a.registerReceiver(this.d, intentFilter);
            }
        } catch (Exception e) {
            Log.e("PlaybackManager", "Failed to register background control receiver", e);
        }
    }

    private final void d() {
        try {
            this.a.unregisterReceiver(this.d);
        } catch (Exception e) {
            Log.e("PlaybackManager", "Failed to unregister background control receiver", e);
        }
    }

    public final void a(String title, String str, int i, boolean z, Function1<? super Boolean, Unit> onPlayPauseClick) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(onPlayPauseClick, "onPlayPauseClick");
        this.b = onPlayPauseClick;
        FLog.d$default("PlaybackManager", "Starting background playback service with direct parameters", null, 4, null);
        Intent intent = new Intent(this.a, (Class<?>) BackgroundPlaybackService.class);
        intent.putExtra(com.umeng.ccg.a.z, "show_notification");
        intent.putExtra(ProtocolActivity.EXTRA_TITLE, title);
        intent.putExtra("posterUrl", str);
        intent.putExtra("duration", i);
        intent.putExtra("isPlaying", z);
        if (Build.VERSION.SDK_INT >= 26) {
            this.a.startForegroundService(intent);
        } else {
            this.a.startService(intent);
        }
    }

    public final void b() {
        a();
        d();
    }

    public final void a(boolean z, String str, String str2) {
        Log.d("PlaybackManager", "Updating playback state through service intent");
        Intent intent = new Intent(this.a, (Class<?>) BackgroundPlaybackService.class);
        intent.putExtra(com.umeng.ccg.a.z, "update_state");
        intent.putExtra("isPlaying", z);
        intent.putExtra(ProtocolActivity.EXTRA_TITLE, str);
        intent.putExtra("posterUrl", str2);
        if (Build.VERSION.SDK_INT >= 26) {
            this.a.startForegroundService(intent);
        } else {
            this.a.startService(intent);
        }
    }

    public final void a() {
        BackgroundPlaybackService.f.a(this.a);
        this.b = null;
        this.c = null;
    }
}
