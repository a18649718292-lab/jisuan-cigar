package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebRTC.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\n\"\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\r¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/model/WebRTCAudioParams;", "", "audioPlayerId", "", "domId", "muted", "", "src", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAudioPlayerId", "()Ljava/lang/String;", "getDomId", "setDomId", "(Ljava/lang/String;)V", "getMuted", "()Ljava/lang/Boolean;", "setMuted", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSrc", "setSrc", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/WebRTCAudioParams;", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class WebRTCAudioParams {
    private final String audioPlayerId;
    private String domId;
    private Boolean muted;
    private String src;

    public WebRTCAudioParams(String str, String str2, Boolean bool, String str3) {
        this.audioPlayerId = str;
        this.domId = str2;
        this.muted = bool;
        this.src = str3;
    }

    public static /* synthetic */ WebRTCAudioParams copy$default(WebRTCAudioParams webRTCAudioParams, String str, String str2, Boolean bool, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webRTCAudioParams.audioPlayerId;
        }
        if ((i & 2) != 0) {
            str2 = webRTCAudioParams.domId;
        }
        if ((i & 4) != 0) {
            bool = webRTCAudioParams.muted;
        }
        if ((i & 8) != 0) {
            str3 = webRTCAudioParams.src;
        }
        return webRTCAudioParams.copy(str, str2, bool, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAudioPlayerId() {
        return this.audioPlayerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDomId() {
        return this.domId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    public final WebRTCAudioParams copy(String audioPlayerId, String domId, Boolean muted, String src) {
        return new WebRTCAudioParams(audioPlayerId, domId, muted, src);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebRTCAudioParams)) {
            return false;
        }
        WebRTCAudioParams webRTCAudioParams = (WebRTCAudioParams) other;
        return Intrinsics.areEqual(this.audioPlayerId, webRTCAudioParams.audioPlayerId) && Intrinsics.areEqual(this.domId, webRTCAudioParams.domId) && Intrinsics.areEqual(this.muted, webRTCAudioParams.muted) && Intrinsics.areEqual(this.src, webRTCAudioParams.src);
    }

    public final String getAudioPlayerId() {
        return this.audioPlayerId;
    }

    public final String getDomId() {
        return this.domId;
    }

    public final Boolean getMuted() {
        return this.muted;
    }

    public final String getSrc() {
        return this.src;
    }

    public int hashCode() {
        String str = this.audioPlayerId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.domId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.muted;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str3 = this.src;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setDomId(String str) {
        this.domId = str;
    }

    public final void setMuted(Boolean bool) {
        this.muted = bool;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public String toString() {
        return "WebRTCAudioParams(audioPlayerId=" + this.audioPlayerId + ", domId=" + this.domId + ", muted=" + this.muted + ", src=" + this.src + ")";
    }
}
