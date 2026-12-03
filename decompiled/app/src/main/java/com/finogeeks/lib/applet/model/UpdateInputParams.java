package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/model/UpdateInputParams;", "Lcom/finogeeks/lib/applet/model/UpdateParams;", "password", "", "type", "", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getPassword", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/UpdateInputParams;", "equals", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UpdateInputParams extends UpdateParams {
    private final Boolean password;
    private final String type;

    public UpdateInputParams(Boolean bool, String str) {
        this.password = bool;
        this.type = str;
    }

    public static /* synthetic */ UpdateInputParams copy$default(UpdateInputParams updateInputParams, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = updateInputParams.password;
        }
        if ((i & 2) != 0) {
            str = updateInputParams.type;
        }
        return updateInputParams.copy(bool, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final UpdateInputParams copy(Boolean password, String type) {
        return new UpdateInputParams(password, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateInputParams)) {
            return false;
        }
        UpdateInputParams updateInputParams = (UpdateInputParams) other;
        return Intrinsics.areEqual(this.password, updateInputParams.password) && Intrinsics.areEqual(this.type, updateInputParams.type);
    }

    public final Boolean getPassword() {
        return this.password;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Boolean bool = this.password;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        String str = this.type;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "UpdateInputParams(password=" + this.password + ", type=" + this.type + ")";
    }
}
