package com.finogeeks.lib.applet.model;

import com.finogeeks.lib.applet.client.FinAppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StartAppletDecryptInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0010HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0084\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u00102\u001a\u0004\u0018\u000103J\t\u00104\u001a\u00020\u0007HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0013\"\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0013¨\u00066"}, d2 = {"Lcom/finogeeks/lib/applet/model/StartAppletDecryptInfo;", "", "apiServer", "", "appId", "codeId", "sequence", "", "type", "uuid", "startParams", "Lcom/finogeeks/lib/applet/model/StartParams;", "mopQrCodeSign", "debugInfo", "Lcom/finogeeks/lib/applet/model/DebugInfo;", "isFromManager", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/model/StartParams;Ljava/lang/String;Lcom/finogeeks/lib/applet/model/DebugInfo;Z)V", "getApiServer", "()Ljava/lang/String;", "getAppId", "setAppId", "(Ljava/lang/String;)V", "getCodeId", "getDebugInfo", "()Lcom/finogeeks/lib/applet/model/DebugInfo;", "()Z", "setFromManager", "(Z)V", "getMopQrCodeSign", "setMopQrCodeSign", "getSequence", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "getUuid", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/model/StartParams;Ljava/lang/String;Lcom/finogeeks/lib/applet/model/DebugInfo;Z)Lcom/finogeeks/lib/applet/model/StartAppletDecryptInfo;", "equals", "other", "getStartParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class StartAppletDecryptInfo {
    private final String apiServer;
    private String appId;
    private final String codeId;
    private final DebugInfo debugInfo;
    private boolean isFromManager;
    private String mopQrCodeSign;
    private final Integer sequence;
    public final StartParams startParams;
    private final String type;
    private final String uuid;

    public StartAppletDecryptInfo(String str, String str2, String str3, Integer num, String str4, String str5, StartParams startParams, String str6, DebugInfo debugInfo, boolean z) {
        this.apiServer = str;
        this.appId = str2;
        this.codeId = str3;
        this.sequence = num;
        this.type = str4;
        this.uuid = str5;
        this.startParams = startParams;
        this.mopQrCodeSign = str6;
        this.debugInfo = debugInfo;
        this.isFromManager = z;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiServer() {
        return this.apiServer;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsFromManager() {
        return this.isFromManager;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCodeId() {
        return this.codeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StartParams getStartParams() {
        return this.startParams;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMopQrCodeSign() {
        return this.mopQrCodeSign;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DebugInfo getDebugInfo() {
        return this.debugInfo;
    }

    public final StartAppletDecryptInfo copy(String apiServer, String appId, String codeId, Integer sequence, String type, String uuid, StartParams startParams, String mopQrCodeSign, DebugInfo debugInfo, boolean isFromManager) {
        return new StartAppletDecryptInfo(apiServer, appId, codeId, sequence, type, uuid, startParams, mopQrCodeSign, debugInfo, isFromManager);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartAppletDecryptInfo)) {
            return false;
        }
        StartAppletDecryptInfo startAppletDecryptInfo = (StartAppletDecryptInfo) other;
        return Intrinsics.areEqual(this.apiServer, startAppletDecryptInfo.apiServer) && Intrinsics.areEqual(this.appId, startAppletDecryptInfo.appId) && Intrinsics.areEqual(this.codeId, startAppletDecryptInfo.codeId) && Intrinsics.areEqual(this.sequence, startAppletDecryptInfo.sequence) && Intrinsics.areEqual(this.type, startAppletDecryptInfo.type) && Intrinsics.areEqual(this.uuid, startAppletDecryptInfo.uuid) && Intrinsics.areEqual(this.startParams, startAppletDecryptInfo.startParams) && Intrinsics.areEqual(this.mopQrCodeSign, startAppletDecryptInfo.mopQrCodeSign) && Intrinsics.areEqual(this.debugInfo, startAppletDecryptInfo.debugInfo) && this.isFromManager == startAppletDecryptInfo.isFromManager;
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getCodeId() {
        return this.codeId;
    }

    public final DebugInfo getDebugInfo() {
        return this.debugInfo;
    }

    public final String getMopQrCodeSign() {
        return this.mopQrCodeSign;
    }

    public final Integer getSequence() {
        return this.sequence;
    }

    public final FinAppInfo.StartParams getStartParams() {
        StartParams startParams = this.startParams;
        if (startParams == null) {
            return null;
        }
        String path = startParams.getPath();
        String query = this.startParams.getQuery();
        if ((path == null || StringsKt.isBlank(path)) && (query == null || StringsKt.isBlank(query))) {
            return null;
        }
        return new FinAppInfo.StartParams(path, query);
    }

    public final String getType() {
        return this.type;
    }

    public final String getUuid() {
        return this.uuid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.apiServer;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.appId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.codeId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.sequence;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.type;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.uuid;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        StartParams startParams = this.startParams;
        int iHashCode7 = (iHashCode6 + (startParams != null ? startParams.hashCode() : 0)) * 31;
        String str6 = this.mopQrCodeSign;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        DebugInfo debugInfo = this.debugInfo;
        int iHashCode9 = (iHashCode8 + (debugInfo != null ? debugInfo.hashCode() : 0)) * 31;
        boolean z = this.isFromManager;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode9 + r1;
    }

    public final boolean isFromManager() {
        return this.isFromManager;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setFromManager(boolean z) {
        this.isFromManager = z;
    }

    public final void setMopQrCodeSign(String str) {
        this.mopQrCodeSign = str;
    }

    public String toString() {
        return "StartAppletDecryptInfo(apiServer=" + this.apiServer + ", appId=" + this.appId + ", codeId=" + this.codeId + ", sequence=" + this.sequence + ", type=" + this.type + ", uuid=" + this.uuid + ", startParams=" + this.startParams + ", mopQrCodeSign=" + this.mopQrCodeSign + ", debugInfo=" + this.debugInfo + ", isFromManager=" + this.isFromManager + ")";
    }

    public /* synthetic */ StartAppletDecryptInfo(String str, String str2, String str3, Integer num, String str4, String str5, StartParams startParams, String str6, DebugInfo debugInfo, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, num, str4, str5, startParams, str6, debugInfo, (i & 512) != 0 ? false : z);
    }
}
