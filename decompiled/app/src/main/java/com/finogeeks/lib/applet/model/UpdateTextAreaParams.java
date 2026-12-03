package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextAreaInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/model/UpdateTextAreaParams;", "Lcom/finogeeks/lib/applet/model/UpdateParams;", "autoHeight", "", "defaultValue", "", "disableDefaultPadding", "fixed", "showConfirmBar", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAutoHeight", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDefaultValue", "()Ljava/lang/String;", "getDisableDefaultPadding", "getFixed", "getShowConfirmBar", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/finogeeks/lib/applet/model/UpdateTextAreaParams;", "equals", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UpdateTextAreaParams extends UpdateParams {
    private final Boolean autoHeight;
    private final String defaultValue;
    private final Boolean disableDefaultPadding;
    private final Boolean fixed;
    private final Boolean showConfirmBar;

    public UpdateTextAreaParams(Boolean bool, String str, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.autoHeight = bool;
        this.defaultValue = str;
        this.disableDefaultPadding = bool2;
        this.fixed = bool3;
        this.showConfirmBar = bool4;
    }

    public static /* synthetic */ UpdateTextAreaParams copy$default(UpdateTextAreaParams updateTextAreaParams, Boolean bool, String str, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = updateTextAreaParams.autoHeight;
        }
        if ((i & 2) != 0) {
            str = updateTextAreaParams.defaultValue;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            bool2 = updateTextAreaParams.disableDefaultPadding;
        }
        Boolean bool5 = bool2;
        if ((i & 8) != 0) {
            bool3 = updateTextAreaParams.fixed;
        }
        Boolean bool6 = bool3;
        if ((i & 16) != 0) {
            bool4 = updateTextAreaParams.showConfirmBar;
        }
        return updateTextAreaParams.copy(bool, str2, bool5, bool6, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAutoHeight() {
        return this.autoHeight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getDisableDefaultPadding() {
        return this.disableDefaultPadding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getFixed() {
        return this.fixed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getShowConfirmBar() {
        return this.showConfirmBar;
    }

    public final UpdateTextAreaParams copy(Boolean autoHeight, String defaultValue, Boolean disableDefaultPadding, Boolean fixed, Boolean showConfirmBar) {
        return new UpdateTextAreaParams(autoHeight, defaultValue, disableDefaultPadding, fixed, showConfirmBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateTextAreaParams)) {
            return false;
        }
        UpdateTextAreaParams updateTextAreaParams = (UpdateTextAreaParams) other;
        return Intrinsics.areEqual(this.autoHeight, updateTextAreaParams.autoHeight) && Intrinsics.areEqual(this.defaultValue, updateTextAreaParams.defaultValue) && Intrinsics.areEqual(this.disableDefaultPadding, updateTextAreaParams.disableDefaultPadding) && Intrinsics.areEqual(this.fixed, updateTextAreaParams.fixed) && Intrinsics.areEqual(this.showConfirmBar, updateTextAreaParams.showConfirmBar);
    }

    public final Boolean getAutoHeight() {
        return this.autoHeight;
    }

    public final String getDefaultValue() {
        return this.defaultValue;
    }

    public final Boolean getDisableDefaultPadding() {
        return this.disableDefaultPadding;
    }

    public final Boolean getFixed() {
        return this.fixed;
    }

    public final Boolean getShowConfirmBar() {
        return this.showConfirmBar;
    }

    public int hashCode() {
        Boolean bool = this.autoHeight;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        String str = this.defaultValue;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool2 = this.disableDefaultPadding;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.fixed;
        int iHashCode4 = (iHashCode3 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.showConfirmBar;
        return iHashCode4 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public String toString() {
        return "UpdateTextAreaParams(autoHeight=" + this.autoHeight + ", defaultValue=" + this.defaultValue + ", disableDefaultPadding=" + this.disableDefaultPadding + ", fixed=" + this.fixed + ", showConfirmBar=" + this.showConfirmBar + ")";
    }
}
