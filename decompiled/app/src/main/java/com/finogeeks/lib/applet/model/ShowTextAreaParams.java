package com.finogeeks.lib.applet.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: TextAreaInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/model/ShowTextAreaParams;", "Lcom/finogeeks/lib/applet/model/ShowParams;", "autoHeight", "", "disableDefaultPadding", "fixed", "showConfirmBar", "(ZZZZ)V", "getAutoHeight", "()Z", "getDisableDefaultPadding", "getFixed", "getShowConfirmBar", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ShowTextAreaParams extends ShowParams {
    private final boolean autoHeight;
    private final boolean disableDefaultPadding;
    private final boolean fixed;
    private final boolean showConfirmBar;

    public ShowTextAreaParams(boolean z, boolean z2, boolean z3, boolean z4) {
        this.autoHeight = z;
        this.disableDefaultPadding = z2;
        this.fixed = z3;
        this.showConfirmBar = z4;
    }

    public static /* synthetic */ ShowTextAreaParams copy$default(ShowTextAreaParams showTextAreaParams, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = showTextAreaParams.autoHeight;
        }
        if ((i & 2) != 0) {
            z2 = showTextAreaParams.disableDefaultPadding;
        }
        if ((i & 4) != 0) {
            z3 = showTextAreaParams.fixed;
        }
        if ((i & 8) != 0) {
            z4 = showTextAreaParams.showConfirmBar;
        }
        return showTextAreaParams.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAutoHeight() {
        return this.autoHeight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDisableDefaultPadding() {
        return this.disableDefaultPadding;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFixed() {
        return this.fixed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowConfirmBar() {
        return this.showConfirmBar;
    }

    public final ShowTextAreaParams copy(boolean autoHeight, boolean disableDefaultPadding, boolean fixed, boolean showConfirmBar) {
        return new ShowTextAreaParams(autoHeight, disableDefaultPadding, fixed, showConfirmBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowTextAreaParams)) {
            return false;
        }
        ShowTextAreaParams showTextAreaParams = (ShowTextAreaParams) other;
        return this.autoHeight == showTextAreaParams.autoHeight && this.disableDefaultPadding == showTextAreaParams.disableDefaultPadding && this.fixed == showTextAreaParams.fixed && this.showConfirmBar == showTextAreaParams.showConfirmBar;
    }

    public final boolean getAutoHeight() {
        return this.autoHeight;
    }

    public final boolean getDisableDefaultPadding() {
        return this.disableDefaultPadding;
    }

    public final boolean getFixed() {
        return this.fixed;
    }

    public final boolean getShowConfirmBar() {
        return this.showConfirmBar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        boolean z = this.autoHeight;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.disableDefaultPadding;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.fixed;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 31;
        boolean z4 = this.showConfirmBar;
        return i3 + (z4 ? 1 : z4);
    }

    public String toString() {
        return "ShowTextAreaParams(autoHeight=" + this.autoHeight + ", disableDefaultPadding=" + this.disableDefaultPadding + ", fixed=" + this.fixed + ", showConfirmBar=" + this.showConfirmBar + ")";
    }
}
