package com.finogeeks.lib.applet.p012rest.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTemplateReq.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/TemplateReportAuthInfo;", "", "messageTemplateId", "", "authorizationStatus", "", "authorizationType", "acceptChannelCodes", "", "(Ljava/lang/String;IILjava/util/List;)V", "getAcceptChannelCodes", "()Ljava/util/List;", "getAuthorizationStatus", "()I", "getAuthorizationType", "getMessageTemplateId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class TemplateReportAuthInfo {
    private final List<String> acceptChannelCodes;
    private final int authorizationStatus;
    private final int authorizationType;
    private final String messageTemplateId;

    public TemplateReportAuthInfo(String messageTemplateId, int i, int i2, List<String> acceptChannelCodes) {
        Intrinsics.checkParameterIsNotNull(messageTemplateId, "messageTemplateId");
        Intrinsics.checkParameterIsNotNull(acceptChannelCodes, "acceptChannelCodes");
        this.messageTemplateId = messageTemplateId;
        this.authorizationStatus = i;
        this.authorizationType = i2;
        this.acceptChannelCodes = acceptChannelCodes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateReportAuthInfo copy$default(TemplateReportAuthInfo templateReportAuthInfo, String str, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = templateReportAuthInfo.messageTemplateId;
        }
        if ((i3 & 2) != 0) {
            i = templateReportAuthInfo.authorizationStatus;
        }
        if ((i3 & 4) != 0) {
            i2 = templateReportAuthInfo.authorizationType;
        }
        if ((i3 & 8) != 0) {
            list = templateReportAuthInfo.acceptChannelCodes;
        }
        return templateReportAuthInfo.copy(str, i, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageTemplateId() {
        return this.messageTemplateId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAuthorizationStatus() {
        return this.authorizationStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAuthorizationType() {
        return this.authorizationType;
    }

    public final List<String> component4() {
        return this.acceptChannelCodes;
    }

    public final TemplateReportAuthInfo copy(String messageTemplateId, int authorizationStatus, int authorizationType, List<String> acceptChannelCodes) {
        Intrinsics.checkParameterIsNotNull(messageTemplateId, "messageTemplateId");
        Intrinsics.checkParameterIsNotNull(acceptChannelCodes, "acceptChannelCodes");
        return new TemplateReportAuthInfo(messageTemplateId, authorizationStatus, authorizationType, acceptChannelCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateReportAuthInfo)) {
            return false;
        }
        TemplateReportAuthInfo templateReportAuthInfo = (TemplateReportAuthInfo) other;
        return Intrinsics.areEqual(this.messageTemplateId, templateReportAuthInfo.messageTemplateId) && this.authorizationStatus == templateReportAuthInfo.authorizationStatus && this.authorizationType == templateReportAuthInfo.authorizationType && Intrinsics.areEqual(this.acceptChannelCodes, templateReportAuthInfo.acceptChannelCodes);
    }

    public final List<String> getAcceptChannelCodes() {
        return this.acceptChannelCodes;
    }

    public final int getAuthorizationStatus() {
        return this.authorizationStatus;
    }

    public final int getAuthorizationType() {
        return this.authorizationType;
    }

    public final String getMessageTemplateId() {
        return this.messageTemplateId;
    }

    public int hashCode() {
        String str = this.messageTemplateId;
        int iHashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.authorizationStatus) * 31) + this.authorizationType) * 31;
        List<String> list = this.acceptChannelCodes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TemplateReportAuthInfo(messageTemplateId=" + this.messageTemplateId + ", authorizationStatus=" + this.authorizationStatus + ", authorizationType=" + this.authorizationType + ", acceptChannelCodes=" + this.acceptChannelCodes + ")";
    }
}
