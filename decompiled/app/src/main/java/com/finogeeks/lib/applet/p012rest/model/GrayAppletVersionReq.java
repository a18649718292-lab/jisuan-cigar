package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.rest.f;
import com.umeng.analytics.pro.bd;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrayAppletVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "appId", "", "confList", "", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionConfig;", bd.b, "Lcom/finogeeks/lib/applet/rest/model/Exp;", "(Ljava/lang/String;Ljava/util/List;Lcom/finogeeks/lib/applet/rest/model/Exp;)V", "getAppId", "()Ljava/lang/String;", "getConfList", "()Ljava/util/List;", "getExp", "()Lcom/finogeeks/lib/applet/rest/model/Exp;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "generateSignV2", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GrayAppletVersionReq extends BaseReq {
    private final String appId;
    private final List<GrayAppletVersionConfig> confList;
    private final Exp exp;

    public GrayAppletVersionReq(String appId, List<GrayAppletVersionConfig> confList, Exp exp) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(confList, "confList");
        Intrinsics.checkParameterIsNotNull(exp, "exp");
        this.appId = appId;
        this.confList = confList;
        this.exp = exp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrayAppletVersionReq copy$default(GrayAppletVersionReq grayAppletVersionReq, String str, List list, Exp exp, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grayAppletVersionReq.appId;
        }
        if ((i & 2) != 0) {
            list = grayAppletVersionReq.confList;
        }
        if ((i & 4) != 0) {
            exp = grayAppletVersionReq.exp;
        }
        return grayAppletVersionReq.copy(str, list, exp);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    public final List<GrayAppletVersionConfig> component2() {
        return this.confList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Exp getExp() {
        return this.exp;
    }

    public final GrayAppletVersionReq copy(String appId, List<GrayAppletVersionConfig> confList, Exp exp) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(confList, "confList");
        Intrinsics.checkParameterIsNotNull(exp, "exp");
        return new GrayAppletVersionReq(appId, confList, exp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrayAppletVersionReq)) {
            return false;
        }
        GrayAppletVersionReq grayAppletVersionReq = (GrayAppletVersionReq) other;
        return Intrinsics.areEqual(this.appId, grayAppletVersionReq.appId) && Intrinsics.areEqual(this.confList, grayAppletVersionReq.confList) && Intrinsics.areEqual(this.exp, grayAppletVersionReq.exp);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setSign(f.a(sdkSecret, encryptionType, "appId=" + this.appId, "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
    }

    public final String getAppId() {
        return this.appId;
    }

    public final List<GrayAppletVersionConfig> getConfList() {
        return this.confList;
    }

    public final Exp getExp() {
        return this.exp;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<GrayAppletVersionConfig> list = this.confList;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        Exp exp = this.exp;
        return iHashCode2 + (exp != null ? exp.hashCode() : 0);
    }

    public String toString() {
        return "GrayAppletVersionReq(appId=" + this.appId + ", confList=" + this.confList + ", exp=" + this.exp + ")";
    }

    public final void generateSignV2(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setSign(f.a(sdkSecret, encryptionType, "appId=" + this.appId, "confList=" + CommonKt.getGSon().toJson(CollectionsKt.sortedWith(this.confList, new Comparator<T>() { // from class: com.finogeeks.lib.applet.rest.model.GrayAppletVersionReq$generateSignV2$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((GrayAppletVersionConfig) t).getKey(), ((GrayAppletVersionConfig) t2).getKey());
            }
        })), "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
    }
}
