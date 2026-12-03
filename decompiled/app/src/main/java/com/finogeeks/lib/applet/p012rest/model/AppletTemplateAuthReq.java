package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.rest.f;
import com.huawei.hms.network.embedded.c0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTemplateReq.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/AppletTemplateAuthReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "miniAppId", "", "userId", c0.j, "", "list", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateReportAuthInfo;", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getList", "()Ljava/util/List;", "getMiniAppId", "()Ljava/lang/String;", "getSource", "()I", "getUserId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletTemplateAuthReq extends BaseReq {
    private final List<TemplateReportAuthInfo> list;
    private final String miniAppId;
    private final int source;
    private final String userId;

    public AppletTemplateAuthReq(String miniAppId, String userId, int i, List<TemplateReportAuthInfo> list) {
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        Intrinsics.checkParameterIsNotNull(list, "list");
        this.miniAppId = miniAppId;
        this.userId = userId;
        this.source = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppletTemplateAuthReq copy$default(AppletTemplateAuthReq appletTemplateAuthReq, String str, String str2, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appletTemplateAuthReq.miniAppId;
        }
        if ((i2 & 2) != 0) {
            str2 = appletTemplateAuthReq.userId;
        }
        if ((i2 & 4) != 0) {
            i = appletTemplateAuthReq.source;
        }
        if ((i2 & 8) != 0) {
            list = appletTemplateAuthReq.list;
        }
        return appletTemplateAuthReq.copy(str, str2, i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMiniAppId() {
        return this.miniAppId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSource() {
        return this.source;
    }

    public final List<TemplateReportAuthInfo> component4() {
        return this.list;
    }

    public final AppletTemplateAuthReq copy(String miniAppId, String userId, int source, List<TemplateReportAuthInfo> list) {
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        Intrinsics.checkParameterIsNotNull(list, "list");
        return new AppletTemplateAuthReq(miniAppId, userId, source, list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletTemplateAuthReq)) {
            return false;
        }
        AppletTemplateAuthReq appletTemplateAuthReq = (AppletTemplateAuthReq) other;
        return Intrinsics.areEqual(this.miniAppId, appletTemplateAuthReq.miniAppId) && Intrinsics.areEqual(this.userId, appletTemplateAuthReq.userId) && this.source == appletTemplateAuthReq.source && Intrinsics.areEqual(this.list, appletTemplateAuthReq.list);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setTimestamp(System.currentTimeMillis());
        setSign(f.a(sdkSecret, encryptionType, "miniAppId=" + this.miniAppId, "source=" + this.source, "timestamp=" + getTimestamp(), "userId=" + this.userId, "uuid=" + getUuid()));
    }

    public final List<TemplateReportAuthInfo> getList() {
        return this.list;
    }

    public final String getMiniAppId() {
        return this.miniAppId;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.miniAppId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.userId;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.source) * 31;
        List<TemplateReportAuthInfo> list = this.list;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AppletTemplateAuthReq(miniAppId=" + this.miniAppId + ", userId=" + this.userId + ", source=" + this.source + ", list=" + this.list + ")";
    }
}
