package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.network.ai.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTemplate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/TemplateChannelAuthInfo;", "", "templateId", "", "channelName", "channelCode", "isChecked", "", a0.m, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getChannelCode", "()Ljava/lang/String;", "getChannelName", "()Z", "setChecked", "(Z)V", "getTemplateId", "getUpdateTime", "()J", "setUpdateTime", "(J)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class TemplateChannelAuthInfo {

    @SerializedName("channelCode")
    private final String channelCode;

    @SerializedName("channelName")
    private final String channelName;

    @SerializedName("isChecked")
    private boolean isChecked;

    @SerializedName("templateId")
    private final String templateId;

    @SerializedName(a0.m)
    private long updateTime;

    public TemplateChannelAuthInfo(String templateId, String channelName, String channelCode, boolean z, long j) {
        Intrinsics.checkParameterIsNotNull(templateId, "templateId");
        Intrinsics.checkParameterIsNotNull(channelName, "channelName");
        Intrinsics.checkParameterIsNotNull(channelCode, "channelCode");
        this.templateId = templateId;
        this.channelName = channelName;
        this.channelCode = channelCode;
        this.isChecked = z;
        this.updateTime = j;
    }

    public static /* synthetic */ TemplateChannelAuthInfo copy$default(TemplateChannelAuthInfo templateChannelAuthInfo, String str, String str2, String str3, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateChannelAuthInfo.templateId;
        }
        if ((i & 2) != 0) {
            str2 = templateChannelAuthInfo.channelName;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = templateChannelAuthInfo.channelCode;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = templateChannelAuthInfo.isChecked;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            j = templateChannelAuthInfo.updateTime;
        }
        return templateChannelAuthInfo.copy(str, str4, str5, z2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final TemplateChannelAuthInfo copy(String templateId, String channelName, String channelCode, boolean isChecked, long updateTime) {
        Intrinsics.checkParameterIsNotNull(templateId, "templateId");
        Intrinsics.checkParameterIsNotNull(channelName, "channelName");
        Intrinsics.checkParameterIsNotNull(channelCode, "channelCode");
        return new TemplateChannelAuthInfo(templateId, channelName, channelCode, isChecked, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateChannelAuthInfo)) {
            return false;
        }
        TemplateChannelAuthInfo templateChannelAuthInfo = (TemplateChannelAuthInfo) other;
        return Intrinsics.areEqual(this.templateId, templateChannelAuthInfo.templateId) && Intrinsics.areEqual(this.channelName, templateChannelAuthInfo.channelName) && Intrinsics.areEqual(this.channelCode, templateChannelAuthInfo.channelCode) && this.isChecked == templateChannelAuthInfo.isChecked && this.updateTime == templateChannelAuthInfo.updateTime;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.channelName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.channelCode;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z = this.isChecked;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode3 + r1) * 31;
        long j = this.updateTime;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public String toString() {
        return "TemplateChannelAuthInfo(templateId=" + this.templateId + ", channelName=" + this.channelName + ", channelCode=" + this.channelCode + ", isChecked=" + this.isChecked + ", updateTime=" + this.updateTime + ")";
    }
}
