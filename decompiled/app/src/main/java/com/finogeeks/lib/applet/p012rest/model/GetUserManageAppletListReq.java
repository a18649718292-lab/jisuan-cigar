package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.report.model.ExtDataEventInfo;
import com.finogeeks.lib.applet.rest.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetUserManageAppletListReq.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/GetUserManageAppletListReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "appId", "", "extList", "", "Lcom/finogeeks/lib/applet/rest/model/AppletInfoReqExt;", "(Ljava/lang/String;Ljava/util/List;)V", "getAppId", "()Ljava/lang/String;", "getExtList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GetUserManageAppletListReq extends BaseReq {
    private final String appId;
    private final List<AppletInfoReqExt> extList;

    public GetUserManageAppletListReq(String appId, List<AppletInfoReqExt> extList) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(extList, "extList");
        this.appId = appId;
        this.extList = extList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetUserManageAppletListReq copy$default(GetUserManageAppletListReq getUserManageAppletListReq, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getUserManageAppletListReq.appId;
        }
        if ((i & 2) != 0) {
            list = getUserManageAppletListReq.extList;
        }
        return getUserManageAppletListReq.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    public final List<AppletInfoReqExt> component2() {
        return this.extList;
    }

    public final GetUserManageAppletListReq copy(String appId, List<AppletInfoReqExt> extList) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(extList, "extList");
        return new GetUserManageAppletListReq(appId, extList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetUserManageAppletListReq)) {
            return false;
        }
        GetUserManageAppletListReq getUserManageAppletListReq = (GetUserManageAppletListReq) other;
        return Intrinsics.areEqual(this.appId, getUserManageAppletListReq.appId) && Intrinsics.areEqual(this.extList, getUserManageAppletListReq.extList);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        String json = ExtDataEventInfo.INSTANCE.getExtGSon$finapplet_release().toJson(this.extList);
        setSign(f.a(sdkSecret, encryptionType, "appId=" + this.appId, "extList=" + json, "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
    }

    public final String getAppId() {
        return this.appId;
    }

    public final List<AppletInfoReqExt> getExtList() {
        return this.extList;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<AppletInfoReqExt> list = this.extList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetUserManageAppletListReq(appId=" + this.appId + ", extList=" + this.extList + ")";
    }
}
