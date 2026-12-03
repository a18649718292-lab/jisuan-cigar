package com.finogeeks.lib.applet.p012rest.model;

import com.huawei.hms.network.ai.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacySetting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/PrivacyInfoRest;", "", "htmlStr", "", "customDocName", "customDocUrl", a0.m, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getCustomDocName", "()Ljava/lang/String;", "getCustomDocUrl", "getHtmlStr", "getUpdateTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PrivacyInfoRest {
    private final String customDocName;
    private final String customDocUrl;
    private final String htmlStr;
    private final long updateTime;

    public PrivacyInfoRest(String htmlStr, String customDocName, String customDocUrl, long j) {
        Intrinsics.checkParameterIsNotNull(htmlStr, "htmlStr");
        Intrinsics.checkParameterIsNotNull(customDocName, "customDocName");
        Intrinsics.checkParameterIsNotNull(customDocUrl, "customDocUrl");
        this.htmlStr = htmlStr;
        this.customDocName = customDocName;
        this.customDocUrl = customDocUrl;
        this.updateTime = j;
    }

    public static /* synthetic */ PrivacyInfoRest copy$default(PrivacyInfoRest privacyInfoRest, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = privacyInfoRest.htmlStr;
        }
        if ((i & 2) != 0) {
            str2 = privacyInfoRest.customDocName;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = privacyInfoRest.customDocUrl;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = privacyInfoRest.updateTime;
        }
        return privacyInfoRest.copy(str, str4, str5, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHtmlStr() {
        return this.htmlStr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomDocName() {
        return this.customDocName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomDocUrl() {
        return this.customDocUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final PrivacyInfoRest copy(String htmlStr, String customDocName, String customDocUrl, long updateTime) {
        Intrinsics.checkParameterIsNotNull(htmlStr, "htmlStr");
        Intrinsics.checkParameterIsNotNull(customDocName, "customDocName");
        Intrinsics.checkParameterIsNotNull(customDocUrl, "customDocUrl");
        return new PrivacyInfoRest(htmlStr, customDocName, customDocUrl, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyInfoRest)) {
            return false;
        }
        PrivacyInfoRest privacyInfoRest = (PrivacyInfoRest) other;
        return Intrinsics.areEqual(this.htmlStr, privacyInfoRest.htmlStr) && Intrinsics.areEqual(this.customDocName, privacyInfoRest.customDocName) && Intrinsics.areEqual(this.customDocUrl, privacyInfoRest.customDocUrl) && this.updateTime == privacyInfoRest.updateTime;
    }

    public final String getCustomDocName() {
        return this.customDocName;
    }

    public final String getCustomDocUrl() {
        return this.customDocUrl;
    }

    public final String getHtmlStr() {
        return this.htmlStr;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        String str = this.htmlStr;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.customDocName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.customDocUrl;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.updateTime;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "PrivacyInfoRest(htmlStr=" + this.htmlStr + ", customDocName=" + this.customDocName + ", customDocUrl=" + this.customDocUrl + ", updateTime=" + this.updateTime + ")";
    }
}
