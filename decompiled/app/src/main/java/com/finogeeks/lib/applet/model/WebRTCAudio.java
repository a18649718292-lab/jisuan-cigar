package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebRTC.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/model/WebRTCAudio;", "", "id", "", "params", "Lcom/finogeeks/lib/applet/model/WebRTCAudioParams;", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/model/WebRTCAudioParams;)V", "getId", "()Ljava/lang/String;", "getParams", "()Lcom/finogeeks/lib/applet/model/WebRTCAudioParams;", "setParams", "(Lcom/finogeeks/lib/applet/model/WebRTCAudioParams;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class WebRTCAudio {
    private final String id;
    private WebRTCAudioParams params;

    public WebRTCAudio(String id, WebRTCAudioParams params) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(params, "params");
        this.id = id;
        this.params = params;
    }

    public static /* synthetic */ WebRTCAudio copy$default(WebRTCAudio webRTCAudio, String str, WebRTCAudioParams webRTCAudioParams, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webRTCAudio.id;
        }
        if ((i & 2) != 0) {
            webRTCAudioParams = webRTCAudio.params;
        }
        return webRTCAudio.copy(str, webRTCAudioParams);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WebRTCAudioParams getParams() {
        return this.params;
    }

    public final WebRTCAudio copy(String id, WebRTCAudioParams params) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(params, "params");
        return new WebRTCAudio(id, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebRTCAudio)) {
            return false;
        }
        WebRTCAudio webRTCAudio = (WebRTCAudio) other;
        return Intrinsics.areEqual(this.id, webRTCAudio.id) && Intrinsics.areEqual(this.params, webRTCAudio.params);
    }

    public final String getId() {
        return this.id;
    }

    public final WebRTCAudioParams getParams() {
        return this.params;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        WebRTCAudioParams webRTCAudioParams = this.params;
        return iHashCode + (webRTCAudioParams != null ? webRTCAudioParams.hashCode() : 0);
    }

    public final void setParams(WebRTCAudioParams webRTCAudioParams) {
        Intrinsics.checkParameterIsNotNull(webRTCAudioParams, "<set-?>");
        this.params = webRTCAudioParams;
    }

    public String toString() {
        return "WebRTCAudio(id=" + this.id + ", params=" + this.params + ")";
    }
}
