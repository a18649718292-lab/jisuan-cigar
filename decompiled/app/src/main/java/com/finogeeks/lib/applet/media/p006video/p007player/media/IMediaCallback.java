package com.finogeeks.lib.applet.media.p006video.p007player.media;

import kotlin.Metadata;

/* JADX INFO: compiled from: IMediaCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH&¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;", "", "onBufferingUpdate", "", "iMediaControl", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;", "percent", "", "onCompletion", "onError", "what", "", "extra", "onInfo", "onPrepared", "onSeekComplete", "onVideoSizeChanged", "width", "height", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IMediaCallback {
    void onBufferingUpdate(IMediaControl iMediaControl, float percent);

    void onCompletion(IMediaControl iMediaControl);

    void onError(IMediaControl iMediaControl, int what, int extra);

    void onInfo(IMediaControl iMediaControl, int what, int extra);

    void onPrepared(IMediaControl iMediaControl);

    void onSeekComplete(IMediaControl iMediaControl);

    void onVideoSizeChanged(IMediaControl iMediaControl, int width, int height);
}
