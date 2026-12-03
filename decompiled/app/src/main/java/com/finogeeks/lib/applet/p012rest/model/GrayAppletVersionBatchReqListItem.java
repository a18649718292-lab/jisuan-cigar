package com.finogeeks.lib.applet.p012rest.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrayAppletVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionBatchReqListItem;", "", "appId", "", "confList", "", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionConfig;", "(Ljava/lang/String;Ljava/util/List;)V", "getAppId", "()Ljava/lang/String;", "getConfList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GrayAppletVersionBatchReqListItem {
    private final String appId;
    private final List<GrayAppletVersionConfig> confList;

    public GrayAppletVersionBatchReqListItem(String appId, List<GrayAppletVersionConfig> confList) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(confList, "confList");
        this.appId = appId;
        this.confList = confList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrayAppletVersionBatchReqListItem copy$default(GrayAppletVersionBatchReqListItem grayAppletVersionBatchReqListItem, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grayAppletVersionBatchReqListItem.appId;
        }
        if ((i & 2) != 0) {
            list = grayAppletVersionBatchReqListItem.confList;
        }
        return grayAppletVersionBatchReqListItem.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    public final List<GrayAppletVersionConfig> component2() {
        return this.confList;
    }

    public final GrayAppletVersionBatchReqListItem copy(String appId, List<GrayAppletVersionConfig> confList) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(confList, "confList");
        return new GrayAppletVersionBatchReqListItem(appId, confList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrayAppletVersionBatchReqListItem)) {
            return false;
        }
        GrayAppletVersionBatchReqListItem grayAppletVersionBatchReqListItem = (GrayAppletVersionBatchReqListItem) other;
        return Intrinsics.areEqual(this.appId, grayAppletVersionBatchReqListItem.appId) && Intrinsics.areEqual(this.confList, grayAppletVersionBatchReqListItem.confList);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final List<GrayAppletVersionConfig> getConfList() {
        return this.confList;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<GrayAppletVersionConfig> list = this.confList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GrayAppletVersionBatchReqListItem(appId=" + this.appId + ", confList=" + this.confList + ")";
    }
}
