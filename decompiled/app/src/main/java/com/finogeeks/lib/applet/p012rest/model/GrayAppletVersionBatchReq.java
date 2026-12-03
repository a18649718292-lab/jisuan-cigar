package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.rest.f;
import com.google.gson.Gson;
import com.umeng.analytics.pro.bd;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrayAppletVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionBatchReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "reqList", "", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionBatchReqListItem;", bd.b, "Lcom/finogeeks/lib/applet/rest/model/Exp;", "(Ljava/util/List;Lcom/finogeeks/lib/applet/rest/model/Exp;)V", "getExp", "()Lcom/finogeeks/lib/applet/rest/model/Exp;", "getReqList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "generateSignV2", "", "sdkSecret", "", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GrayAppletVersionBatchReq extends BaseReq {
    private final Exp exp;
    private final List<GrayAppletVersionBatchReqListItem> reqList;

    public GrayAppletVersionBatchReq(List<GrayAppletVersionBatchReqListItem> reqList, Exp exp) {
        Intrinsics.checkParameterIsNotNull(reqList, "reqList");
        Intrinsics.checkParameterIsNotNull(exp, "exp");
        this.reqList = reqList;
        this.exp = exp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrayAppletVersionBatchReq copy$default(GrayAppletVersionBatchReq grayAppletVersionBatchReq, List list, Exp exp, int i, Object obj) {
        if ((i & 1) != 0) {
            list = grayAppletVersionBatchReq.reqList;
        }
        if ((i & 2) != 0) {
            exp = grayAppletVersionBatchReq.exp;
        }
        return grayAppletVersionBatchReq.copy(list, exp);
    }

    public final List<GrayAppletVersionBatchReqListItem> component1() {
        return this.reqList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Exp getExp() {
        return this.exp;
    }

    public final GrayAppletVersionBatchReq copy(List<GrayAppletVersionBatchReqListItem> reqList, Exp exp) {
        Intrinsics.checkParameterIsNotNull(reqList, "reqList");
        Intrinsics.checkParameterIsNotNull(exp, "exp");
        return new GrayAppletVersionBatchReq(reqList, exp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrayAppletVersionBatchReq)) {
            return false;
        }
        GrayAppletVersionBatchReq grayAppletVersionBatchReq = (GrayAppletVersionBatchReq) other;
        return Intrinsics.areEqual(this.reqList, grayAppletVersionBatchReq.reqList) && Intrinsics.areEqual(this.exp, grayAppletVersionBatchReq.exp);
    }

    public final void generateSignV2(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        StringBuilder sb = new StringBuilder("reqList=");
        Gson gSon = CommonKt.getGSon();
        List<GrayAppletVersionBatchReqListItem> list = this.reqList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GrayAppletVersionBatchReqListItem grayAppletVersionBatchReqListItem : list) {
            arrayList.add(new GrayAppletVersionBatchReqListItem(grayAppletVersionBatchReqListItem.getAppId(), CollectionsKt.sortedWith(grayAppletVersionBatchReqListItem.getConfList(), new Comparator<T>() { // from class: com.finogeeks.lib.applet.rest.model.GrayAppletVersionBatchReq$$special$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((GrayAppletVersionConfig) t).getKey(), ((GrayAppletVersionConfig) t2).getKey());
                }
            })));
        }
        sb.append(gSon.toJson(CollectionsKt.sortedWith(arrayList, new Comparator<T>() { // from class: com.finogeeks.lib.applet.rest.model.GrayAppletVersionBatchReq$generateSignV2$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((GrayAppletVersionBatchReqListItem) t).getAppId(), ((GrayAppletVersionBatchReqListItem) t2).getAppId());
            }
        })));
        setSign(f.a(sdkSecret, encryptionType, sb.toString(), "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
    }

    public final Exp getExp() {
        return this.exp;
    }

    public final List<GrayAppletVersionBatchReqListItem> getReqList() {
        return this.reqList;
    }

    public int hashCode() {
        List<GrayAppletVersionBatchReqListItem> list = this.reqList;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        Exp exp = this.exp;
        return iHashCode + (exp != null ? exp.hashCode() : 0);
    }

    public String toString() {
        return "GrayAppletVersionBatchReq(reqList=" + this.reqList + ", exp=" + this.exp + ")";
    }
}
