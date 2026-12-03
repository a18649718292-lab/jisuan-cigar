package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/model/CameraHideParams;", "", "flash", "", "(Ljava/lang/String;)V", "getFlash", "()Ljava/lang/String;", "setFlash", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CameraHideParams {
    private String flash;

    public CameraHideParams(String flash) {
        Intrinsics.checkParameterIsNotNull(flash, "flash");
        this.flash = flash;
    }

    public static /* synthetic */ CameraHideParams copy$default(CameraHideParams cameraHideParams, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cameraHideParams.flash;
        }
        return cameraHideParams.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFlash() {
        return this.flash;
    }

    public final CameraHideParams copy(String flash) {
        Intrinsics.checkParameterIsNotNull(flash, "flash");
        return new CameraHideParams(flash);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof CameraHideParams) && Intrinsics.areEqual(this.flash, ((CameraHideParams) other).flash);
        }
        return true;
    }

    public final String getFlash() {
        return this.flash;
    }

    public int hashCode() {
        String str = this.flash;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setFlash(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.flash = str;
    }

    public String toString() {
        return "CameraHideParams(flash=" + this.flash + ")";
    }
}
