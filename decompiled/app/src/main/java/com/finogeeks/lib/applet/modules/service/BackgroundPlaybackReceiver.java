package com.finogeeks.lib.applet.modules.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BackgroundPlaybackReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/service/BackgroundPlaybackReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", f.X, "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundPlaybackReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: BackgroundPlaybackReceiver.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == 244595164 && action.equals("com.finogeeks.lib.applet.media.video.background.ACTION_CONTROL")) {
            int intExtra = intent.getIntExtra(com.umeng.ccg.a.z, -1);
            FLog.d$default("BackgroundPlaybackReceiver", "Received background control action: " + intExtra, null, 4, null);
            Intent intent2 = new Intent(context, (Class<?>) BackgroundPlaybackService.class);
            intent2.putExtra("control_action", intExtra);
            if (context != null) {
                context.startService(intent2);
            }
        }
    }
}
