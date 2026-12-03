package com.finogeeks.lib.applet.sdk.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAppletInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0002\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchPackageConfig;", "", "isLazyLoading", "", "entryPagePath", "", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getEntryPagePath", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/finogeeks/lib/applet/sdk/model/FetchPackageConfig;", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FetchPackageConfig {

    @SerializedName("entryPagePath")
    private final String entryPagePath;

    @SerializedName("isLazyLoading")
    private final Boolean isLazyLoading;

    public FetchPackageConfig(Boolean bool, String str) {
        this.isLazyLoading = bool;
        this.entryPagePath = str;
    }

    public static /* synthetic */ FetchPackageConfig copy$default(FetchPackageConfig fetchPackageConfig, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = fetchPackageConfig.isLazyLoading;
        }
        if ((i & 2) != 0) {
            str = fetchPackageConfig.entryPagePath;
        }
        return fetchPackageConfig.copy(bool, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsLazyLoading() {
        return this.isLazyLoading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntryPagePath() {
        return this.entryPagePath;
    }

    public final FetchPackageConfig copy(Boolean isLazyLoading, String entryPagePath) {
        return new FetchPackageConfig(isLazyLoading, entryPagePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchPackageConfig)) {
            return false;
        }
        FetchPackageConfig fetchPackageConfig = (FetchPackageConfig) other;
        return Intrinsics.areEqual(this.isLazyLoading, fetchPackageConfig.isLazyLoading) && Intrinsics.areEqual(this.entryPagePath, fetchPackageConfig.entryPagePath);
    }

    public final String getEntryPagePath() {
        return this.entryPagePath;
    }

    public int hashCode() {
        Boolean bool = this.isLazyLoading;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        String str = this.entryPagePath;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isLazyLoading() {
        return this.isLazyLoading;
    }

    public String toString() {
        return "FetchPackageConfig(isLazyLoading=" + this.isLazyLoading + ", entryPagePath=" + this.entryPagePath + ")";
    }
}
