package com.finogeeks.lib.applet.p012rest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrayAppletVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionResp;", "", "appId", "", "version", "", "(Ljava/lang/String;I)V", "getAppId", "()Ljava/lang/String;", "getVersion", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GrayAppletVersionResp {
    private final String appId;
    private final int version;

    public GrayAppletVersionResp(String appId, int i) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.appId = appId;
        this.version = i;
    }

    public static /* synthetic */ GrayAppletVersionResp copy$default(GrayAppletVersionResp grayAppletVersionResp, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = grayAppletVersionResp.appId;
        }
        if ((i2 & 2) != 0) {
            i = grayAppletVersionResp.version;
        }
        return grayAppletVersionResp.copy(str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final GrayAppletVersionResp copy(String appId, int version) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return new GrayAppletVersionResp(appId, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrayAppletVersionResp)) {
            return false;
        }
        GrayAppletVersionResp grayAppletVersionResp = (GrayAppletVersionResp) other;
        return Intrinsics.areEqual(this.appId, grayAppletVersionResp.appId) && this.version == grayAppletVersionResp.version;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.appId;
        return ((str != null ? str.hashCode() : 0) * 31) + this.version;
    }

    public String toString() {
        return "GrayAppletVersionResp(appId=" + this.appId + ", version=" + this.version + ")";
    }
}
