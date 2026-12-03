package com.finogeeks.lib.applet.utils;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRCodeUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/utils/QRScanResult;", "", WiseOpenHianalyticsData.UNION_RESULT, "", "charset", "Ljava/nio/charset/Charset;", "(Ljava/lang/String;Ljava/nio/charset/Charset;)V", "getCharset", "()Ljava/nio/charset/Charset;", "getResult", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class QRScanResult {
    private final Charset charset;
    private final String result;

    public QRScanResult(String str, Charset charset) {
        Intrinsics.checkParameterIsNotNull(charset, "charset");
        this.result = str;
        this.charset = charset;
    }

    public static /* synthetic */ QRScanResult copy$default(QRScanResult qRScanResult, String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qRScanResult.result;
        }
        if ((i & 2) != 0) {
            charset = qRScanResult.charset;
        }
        return qRScanResult.copy(str, charset);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Charset getCharset() {
        return this.charset;
    }

    public final QRScanResult copy(String result, Charset charset) {
        Intrinsics.checkParameterIsNotNull(charset, "charset");
        return new QRScanResult(result, charset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRScanResult)) {
            return false;
        }
        QRScanResult qRScanResult = (QRScanResult) other;
        return Intrinsics.areEqual(this.result, qRScanResult.result) && Intrinsics.areEqual(this.charset, qRScanResult.charset);
    }

    public final Charset getCharset() {
        return this.charset;
    }

    public final String getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.result;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Charset charset = this.charset;
        return iHashCode + (charset != null ? charset.hashCode() : 0);
    }

    public String toString() {
        return "QRScanResult(result=" + this.result + ", charset=" + this.charset + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QRScanResult(String str, Charset charset, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            charset = StandardCharsets.UTF_8;
            Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.UTF_8");
        }
        this(str, charset);
    }
}
