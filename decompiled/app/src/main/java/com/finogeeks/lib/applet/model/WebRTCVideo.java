package com.finogeeks.lib.applet.model;

import android.view.SurfaceView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebRTC.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/model/WebRTCVideo;", "", "id", "", "params", "Lcom/finogeeks/lib/applet/model/WebRTCVideoParams;", "surfaceView", "Landroid/view/SurfaceView;", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/model/WebRTCVideoParams;Landroid/view/SurfaceView;)V", "getId", "()Ljava/lang/String;", "getParams", "()Lcom/finogeeks/lib/applet/model/WebRTCVideoParams;", "setParams", "(Lcom/finogeeks/lib/applet/model/WebRTCVideoParams;)V", "getSurfaceView", "()Landroid/view/SurfaceView;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class WebRTCVideo {
    private final String id;
    private WebRTCVideoParams params;
    private final SurfaceView surfaceView;

    public WebRTCVideo(String id, WebRTCVideoParams params, SurfaceView surfaceView) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(surfaceView, "surfaceView");
        this.id = id;
        this.params = params;
        this.surfaceView = surfaceView;
    }

    public static /* synthetic */ WebRTCVideo copy$default(WebRTCVideo webRTCVideo, String str, WebRTCVideoParams webRTCVideoParams, SurfaceView surfaceView, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webRTCVideo.id;
        }
        if ((i & 2) != 0) {
            webRTCVideoParams = webRTCVideo.params;
        }
        if ((i & 4) != 0) {
            surfaceView = webRTCVideo.surfaceView;
        }
        return webRTCVideo.copy(str, webRTCVideoParams, surfaceView);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WebRTCVideoParams getParams() {
        return this.params;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SurfaceView getSurfaceView() {
        return this.surfaceView;
    }

    public final WebRTCVideo copy(String id, WebRTCVideoParams params, SurfaceView surfaceView) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(surfaceView, "surfaceView");
        return new WebRTCVideo(id, params, surfaceView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebRTCVideo)) {
            return false;
        }
        WebRTCVideo webRTCVideo = (WebRTCVideo) other;
        return Intrinsics.areEqual(this.id, webRTCVideo.id) && Intrinsics.areEqual(this.params, webRTCVideo.params) && Intrinsics.areEqual(this.surfaceView, webRTCVideo.surfaceView);
    }

    public final String getId() {
        return this.id;
    }

    public final WebRTCVideoParams getParams() {
        return this.params;
    }

    public final SurfaceView getSurfaceView() {
        return this.surfaceView;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        WebRTCVideoParams webRTCVideoParams = this.params;
        int iHashCode2 = (iHashCode + (webRTCVideoParams != null ? webRTCVideoParams.hashCode() : 0)) * 31;
        SurfaceView surfaceView = this.surfaceView;
        return iHashCode2 + (surfaceView != null ? surfaceView.hashCode() : 0);
    }

    public final void setParams(WebRTCVideoParams webRTCVideoParams) {
        Intrinsics.checkParameterIsNotNull(webRTCVideoParams, "<set-?>");
        this.params = webRTCVideoParams;
    }

    public String toString() {
        return "WebRTCVideo(id=" + this.id + ", params=" + this.params + ", surfaceView=" + this.surfaceView + ")";
    }
}
