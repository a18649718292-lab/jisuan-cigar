package com.finogeeks.lib.applet.sdk.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletBackPressedHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AppletBackPressedInfo;", "", "isHomePage", "", "pagePath", "", "(ZLjava/lang/String;)V", "()Z", "getPagePath", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletBackPressedInfo {
    private final boolean isHomePage;
    private final String pagePath;

    public AppletBackPressedInfo(boolean z, String pagePath) {
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        this.isHomePage = z;
        this.pagePath = pagePath;
    }

    public static /* synthetic */ AppletBackPressedInfo copy$default(AppletBackPressedInfo appletBackPressedInfo, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = appletBackPressedInfo.isHomePage;
        }
        if ((i & 2) != 0) {
            str = appletBackPressedInfo.pagePath;
        }
        return appletBackPressedInfo.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsHomePage() {
        return this.isHomePage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPagePath() {
        return this.pagePath;
    }

    public final AppletBackPressedInfo copy(boolean isHomePage, String pagePath) {
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        return new AppletBackPressedInfo(isHomePage, pagePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletBackPressedInfo)) {
            return false;
        }
        AppletBackPressedInfo appletBackPressedInfo = (AppletBackPressedInfo) other;
        return this.isHomePage == appletBackPressedInfo.isHomePage && Intrinsics.areEqual(this.pagePath, appletBackPressedInfo.pagePath);
    }

    public final String getPagePath() {
        return this.pagePath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.isHomePage;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.pagePath;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final boolean isHomePage() {
        return this.isHomePage;
    }

    public String toString() {
        return "AppletBackPressedInfo(isHomePage=" + this.isHomePage + ", pagePath=" + this.pagePath + ")";
    }
}
