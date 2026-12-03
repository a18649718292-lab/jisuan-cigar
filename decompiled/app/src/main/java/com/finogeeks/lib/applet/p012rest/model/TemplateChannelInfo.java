package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.network.ai.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTemplate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/TemplateChannelInfo;", "", "channelCode", "", "channelName", "channelStatus", "", a0.m, "", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getChannelCode", "()Ljava/lang/String;", "getChannelName", "getChannelStatus", "()I", "setChannelStatus", "(I)V", "getUpdateTime", "()J", "setUpdateTime", "(J)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class TemplateChannelInfo {

    @SerializedName("channelCode")
    private final String channelCode;

    @SerializedName("channelName")
    private final String channelName;

    @SerializedName("channelStatus")
    private int channelStatus;

    @SerializedName(a0.m)
    private long updateTime;

    public TemplateChannelInfo(String channelCode, String channelName, int i, long j) {
        Intrinsics.checkParameterIsNotNull(channelCode, "channelCode");
        Intrinsics.checkParameterIsNotNull(channelName, "channelName");
        this.channelCode = channelCode;
        this.channelName = channelName;
        this.channelStatus = i;
        this.updateTime = j;
    }

    public static /* synthetic */ TemplateChannelInfo copy$default(TemplateChannelInfo templateChannelInfo, String str, String str2, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = templateChannelInfo.channelCode;
        }
        if ((i2 & 2) != 0) {
            str2 = templateChannelInfo.channelName;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = templateChannelInfo.channelStatus;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            j = templateChannelInfo.updateTime;
        }
        return templateChannelInfo.copy(str, str3, i3, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getChannelStatus() {
        return this.channelStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final TemplateChannelInfo copy(String channelCode, String channelName, int channelStatus, long updateTime) {
        Intrinsics.checkParameterIsNotNull(channelCode, "channelCode");
        Intrinsics.checkParameterIsNotNull(channelName, "channelName");
        return new TemplateChannelInfo(channelCode, channelName, channelStatus, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateChannelInfo)) {
            return false;
        }
        TemplateChannelInfo templateChannelInfo = (TemplateChannelInfo) other;
        return Intrinsics.areEqual(this.channelCode, templateChannelInfo.channelCode) && Intrinsics.areEqual(this.channelName, templateChannelInfo.channelName) && this.channelStatus == templateChannelInfo.channelStatus && this.updateTime == templateChannelInfo.updateTime;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final int getChannelStatus() {
        return this.channelStatus;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        String str = this.channelCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.channelName;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.channelStatus) * 31;
        long j = this.updateTime;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final void setChannelStatus(int i) {
        this.channelStatus = i;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public String toString() {
        return "TemplateChannelInfo(channelCode=" + this.channelCode + ", channelName=" + this.channelName + ", channelStatus=" + this.channelStatus + ", updateTime=" + this.updateTime + ")";
    }
}
