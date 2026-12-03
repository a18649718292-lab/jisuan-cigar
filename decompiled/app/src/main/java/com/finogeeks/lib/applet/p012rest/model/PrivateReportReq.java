package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.report.model.PrivateReportRecord;
import com.umeng.analytics.pro.bd;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: report.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\t\u0010\u0019\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/PrivateReportReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "data", "Lcom/finogeeks/lib/applet/modules/report/model/PrivateReportRecord;", bd.b, "Lcom/finogeeks/lib/applet/rest/model/PrivateReportExp;", "(Lcom/finogeeks/lib/applet/modules/report/model/PrivateReportRecord;Lcom/finogeeks/lib/applet/rest/model/PrivateReportExp;)V", "getData", "()Lcom/finogeeks/lib/applet/modules/report/model/PrivateReportRecord;", "getExp", "()Lcom/finogeeks/lib/applet/rest/model/PrivateReportExp;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "resetData", "", "sdkSecret", "", "encryptionType", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PrivateReportReq extends BaseReq {
    private final PrivateReportRecord data;
    private final PrivateReportExp exp;

    public PrivateReportReq(PrivateReportRecord data, PrivateReportExp exp) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(exp, "exp");
        this.data = data;
        this.exp = exp;
    }

    public static /* synthetic */ PrivateReportReq copy$default(PrivateReportReq privateReportReq, PrivateReportRecord privateReportRecord, PrivateReportExp privateReportExp, int i, Object obj) {
        if ((i & 1) != 0) {
            privateReportRecord = privateReportReq.data;
        }
        if ((i & 2) != 0) {
            privateReportExp = privateReportReq.exp;
        }
        return privateReportReq.copy(privateReportRecord, privateReportExp);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PrivateReportRecord getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PrivateReportExp getExp() {
        return this.exp;
    }

    public final PrivateReportReq copy(PrivateReportRecord data, PrivateReportExp exp) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(exp, "exp");
        return new PrivateReportReq(data, exp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivateReportReq)) {
            return false;
        }
        PrivateReportReq privateReportReq = (PrivateReportReq) other;
        return Intrinsics.areEqual(this.data, privateReportReq.data) && Intrinsics.areEqual(this.exp, privateReportReq.exp);
    }

    public final PrivateReportRecord getData() {
        return this.data;
    }

    public final PrivateReportExp getExp() {
        return this.exp;
    }

    public int hashCode() {
        PrivateReportRecord privateReportRecord = this.data;
        int iHashCode = (privateReportRecord != null ? privateReportRecord.hashCode() : 0) * 31;
        PrivateReportExp privateReportExp = this.exp;
        return iHashCode + (privateReportExp != null ? privateReportExp.hashCode() : 0);
    }

    public final void resetData(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setTimestamp(System.currentTimeMillis() / ((long) 1000));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        setUuid(string);
        generateSign(sdkSecret, encryptionType);
    }

    public String toString() {
        return "PrivateReportReq(data=" + this.data + ", exp=" + this.exp + ")";
    }
}
