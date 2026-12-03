package com.finogeeks.lib.applet.sdk.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ICustomScopeRequestHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/ScopeInfo;", "", "scopeName", "", "scopeDesc", "scopeDetailDesc", "customPrivacyDocName", "customPrivacyDocUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomPrivacyDocName", "()Ljava/lang/String;", "getCustomPrivacyDocUrl", "getScopeDesc", "getScopeDetailDesc", "getScopeName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ScopeInfo {
    private final String customPrivacyDocName;
    private final String customPrivacyDocUrl;
    private final String scopeDesc;
    private final String scopeDetailDesc;
    private final String scopeName;

    public ScopeInfo(String scopeName, String str, String str2, String str3, String str4) {
        Intrinsics.checkParameterIsNotNull(scopeName, "scopeName");
        this.scopeName = scopeName;
        this.scopeDesc = str;
        this.scopeDetailDesc = str2;
        this.customPrivacyDocName = str3;
        this.customPrivacyDocUrl = str4;
    }

    public static /* synthetic */ ScopeInfo copy$default(ScopeInfo scopeInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scopeInfo.scopeName;
        }
        if ((i & 2) != 0) {
            str2 = scopeInfo.scopeDesc;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = scopeInfo.scopeDetailDesc;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = scopeInfo.customPrivacyDocName;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = scopeInfo.customPrivacyDocUrl;
        }
        return scopeInfo.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScopeName() {
        return this.scopeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScopeDesc() {
        return this.scopeDesc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScopeDetailDesc() {
        return this.scopeDetailDesc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomPrivacyDocName() {
        return this.customPrivacyDocName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustomPrivacyDocUrl() {
        return this.customPrivacyDocUrl;
    }

    public final ScopeInfo copy(String scopeName, String scopeDesc, String scopeDetailDesc, String customPrivacyDocName, String customPrivacyDocUrl) {
        Intrinsics.checkParameterIsNotNull(scopeName, "scopeName");
        return new ScopeInfo(scopeName, scopeDesc, scopeDetailDesc, customPrivacyDocName, customPrivacyDocUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScopeInfo)) {
            return false;
        }
        ScopeInfo scopeInfo = (ScopeInfo) other;
        return Intrinsics.areEqual(this.scopeName, scopeInfo.scopeName) && Intrinsics.areEqual(this.scopeDesc, scopeInfo.scopeDesc) && Intrinsics.areEqual(this.scopeDetailDesc, scopeInfo.scopeDetailDesc) && Intrinsics.areEqual(this.customPrivacyDocName, scopeInfo.customPrivacyDocName) && Intrinsics.areEqual(this.customPrivacyDocUrl, scopeInfo.customPrivacyDocUrl);
    }

    public final String getCustomPrivacyDocName() {
        return this.customPrivacyDocName;
    }

    public final String getCustomPrivacyDocUrl() {
        return this.customPrivacyDocUrl;
    }

    public final String getScopeDesc() {
        return this.scopeDesc;
    }

    public final String getScopeDetailDesc() {
        return this.scopeDetailDesc;
    }

    public final String getScopeName() {
        return this.scopeName;
    }

    public int hashCode() {
        String str = this.scopeName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.scopeDesc;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.scopeDetailDesc;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.customPrivacyDocName;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.customPrivacyDocUrl;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "ScopeInfo(scopeName=" + this.scopeName + ", scopeDesc=" + this.scopeDesc + ", scopeDetailDesc=" + this.scopeDetailDesc + ", customPrivacyDocName=" + this.customPrivacyDocName + ", customPrivacyDocUrl=" + this.customPrivacyDocUrl + ")";
    }
}
