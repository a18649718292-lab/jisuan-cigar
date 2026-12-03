package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.network.ai.a0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppletTemplate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/TemplateAuthInfo;", "", "authorizationStatus", "", a0.m, "", "(IJ)V", "getAuthorizationStatus", "()I", "setAuthorizationStatus", "(I)V", "getUpdateTime", "()J", "setUpdateTime", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class TemplateAuthInfo {

    @SerializedName("authorizationStatus")
    private int authorizationStatus;

    @SerializedName(a0.m)
    private long updateTime;

    public TemplateAuthInfo(int i, long j) {
        this.authorizationStatus = i;
        this.updateTime = j;
    }

    public static /* synthetic */ TemplateAuthInfo copy$default(TemplateAuthInfo templateAuthInfo, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = templateAuthInfo.authorizationStatus;
        }
        if ((i2 & 2) != 0) {
            j = templateAuthInfo.updateTime;
        }
        return templateAuthInfo.copy(i, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAuthorizationStatus() {
        return this.authorizationStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final TemplateAuthInfo copy(int authorizationStatus, long updateTime) {
        return new TemplateAuthInfo(authorizationStatus, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateAuthInfo)) {
            return false;
        }
        TemplateAuthInfo templateAuthInfo = (TemplateAuthInfo) other;
        return this.authorizationStatus == templateAuthInfo.authorizationStatus && this.updateTime == templateAuthInfo.updateTime;
    }

    public final int getAuthorizationStatus() {
        return this.authorizationStatus;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int i = this.authorizationStatus * 31;
        long j = this.updateTime;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final void setAuthorizationStatus(int i) {
        this.authorizationStatus = i;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public String toString() {
        return "TemplateAuthInfo(authorizationStatus=" + this.authorizationStatus + ", updateTime=" + this.updateTime + ")";
    }
}
