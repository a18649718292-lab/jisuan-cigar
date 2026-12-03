package com.finogeeks.lib.applet.media.p006video.p007player.videoview;

import android.media.MediaScannerConnection;
import android.net.Uri;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.g4;

/* JADX INFO: compiled from: VideoPlayer.kt */
/* JADX INFO: loaded from: classes.dex */
final class d implements MediaScannerConnection.OnScanCompletedListener {
    public static final d a = new d();

    d() {
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        FLog.d$default("VideoPlayer", "capture scanFile(path=" + str + ", scanUri=" + uri + g4.l, null, 4, null);
    }
}
