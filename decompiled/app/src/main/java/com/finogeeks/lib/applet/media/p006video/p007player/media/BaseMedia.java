package com.finogeeks.lib.applet.media.p006video.p007player.media;

import android.os.Handler;
import android.view.Surface;
import com.finogeeks.lib.applet.utils.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseMedia.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u000b8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/media/BaseMedia;", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;", "iMediaCallback", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;", "(Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;)V", "getIMediaCallback", "()Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;", "setIMediaCallback", "innerSurface", "Landroid/view/Surface;", "isLoop", "", "isPrepared", "()Z", "setPrepared", "(Z)V", "mainThreadHandler", "Landroid/os/Handler;", "getMainThreadHandler", "()Landroid/os/Handler;", "setMainThreadHandler", "(Landroid/os/Handler;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class BaseMedia implements IMediaControl {
    private IMediaCallback iMediaCallback;
    protected Surface innerSurface;
    protected boolean isLoop;
    private boolean isPrepared;
    private Handler mainThreadHandler;

    public BaseMedia(IMediaCallback iMediaCallback) {
        Intrinsics.checkParameterIsNotNull(iMediaCallback, "iMediaCallback");
        this.iMediaCallback = iMediaCallback;
        this.mainThreadHandler = f1.a();
    }

    protected final IMediaCallback getIMediaCallback() {
        return this.iMediaCallback;
    }

    protected final Handler getMainThreadHandler() {
        return this.mainThreadHandler;
    }

    /* JADX INFO: renamed from: isPrepared, reason: from getter */
    protected final boolean getIsPrepared() {
        return this.isPrepared;
    }

    protected final void setIMediaCallback(IMediaCallback iMediaCallback) {
        Intrinsics.checkParameterIsNotNull(iMediaCallback, "<set-?>");
        this.iMediaCallback = iMediaCallback;
    }

    protected final void setMainThreadHandler(Handler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "<set-?>");
        this.mainThreadHandler = handler;
    }

    protected final void setPrepared(boolean z) {
        this.isPrepared = z;
    }
}
