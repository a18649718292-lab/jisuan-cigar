package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.report.model.ExtDataEventInfo;
import com.finogeeks.lib.applet.rest.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Applet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0016J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/AppletInfoReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "apiServer", "", "codeId", "confList", "", "Lcom/finogeeks/lib/applet/rest/model/AppletInfoReqConf;", "extList", "Lcom/finogeeks/lib/applet/rest/model/AppletInfoReqExt;", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getApiServer", "()Ljava/lang/String;", "getCodeId", "getConfList", "()Ljava/util/List;", "getExtList", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletInfoReq extends BaseReq {
    private final String apiServer;
    private final String codeId;
    private final List<AppletInfoReqConf> confList;
    private final List<AppletInfoReqExt> extList;
    private final String type;

    public AppletInfoReq(String apiServer, String codeId, List<AppletInfoReqConf> confList, List<AppletInfoReqExt> extList, String type) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(codeId, "codeId");
        Intrinsics.checkParameterIsNotNull(confList, "confList");
        Intrinsics.checkParameterIsNotNull(extList, "extList");
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.apiServer = apiServer;
        this.codeId = codeId;
        this.confList = confList;
        this.extList = extList;
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppletInfoReq copy$default(AppletInfoReq appletInfoReq, String str, String str2, List list, List list2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appletInfoReq.apiServer;
        }
        if ((i & 2) != 0) {
            str2 = appletInfoReq.codeId;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            list = appletInfoReq.confList;
        }
        List list3 = list;
        if ((i & 8) != 0) {
            list2 = appletInfoReq.extList;
        }
        List list4 = list2;
        if ((i & 16) != 0) {
            str3 = appletInfoReq.type;
        }
        return appletInfoReq.copy(str, str4, list3, list4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiServer() {
        return this.apiServer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCodeId() {
        return this.codeId;
    }

    public final List<AppletInfoReqConf> component3() {
        return this.confList;
    }

    public final List<AppletInfoReqExt> component4() {
        return this.extList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final AppletInfoReq copy(String apiServer, String codeId, List<AppletInfoReqConf> confList, List<AppletInfoReqExt> extList, String type) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(codeId, "codeId");
        Intrinsics.checkParameterIsNotNull(confList, "confList");
        Intrinsics.checkParameterIsNotNull(extList, "extList");
        Intrinsics.checkParameterIsNotNull(type, "type");
        return new AppletInfoReq(apiServer, codeId, confList, extList, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletInfoReq)) {
            return false;
        }
        AppletInfoReq appletInfoReq = (AppletInfoReq) other;
        return Intrinsics.areEqual(this.apiServer, appletInfoReq.apiServer) && Intrinsics.areEqual(this.codeId, appletInfoReq.codeId) && Intrinsics.areEqual(this.confList, appletInfoReq.confList) && Intrinsics.areEqual(this.extList, appletInfoReq.extList) && Intrinsics.areEqual(this.type, appletInfoReq.type);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        String json = ExtDataEventInfo.INSTANCE.getExtGSon$finapplet_release().toJson(this.extList);
        setSign(f.a(sdkSecret, encryptionType, "apiServer=" + this.apiServer, "codeId=" + this.codeId, "confList=" + CommonKt.getGSon().toJson(this.confList), "extList=" + json, "timestamp=" + getTimestamp(), "type=" + this.type, "uuid=" + getUuid()));
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final String getCodeId() {
        return this.codeId;
    }

    public final List<AppletInfoReqConf> getConfList() {
        return this.confList;
    }

    public final List<AppletInfoReqExt> getExtList() {
        return this.extList;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.apiServer;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.codeId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<AppletInfoReqConf> list = this.confList;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        List<AppletInfoReqExt> list2 = this.extList;
        int iHashCode4 = (iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str3 = this.type;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AppletInfoReq(apiServer=" + this.apiServer + ", codeId=" + this.codeId + ", confList=" + this.confList + ", extList=" + this.extList + ", type=" + this.type + ")";
    }
}
