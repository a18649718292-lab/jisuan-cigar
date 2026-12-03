package com.finogeeks.lib.applet.model;

import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.modules.ext.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÂ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000eHÖ\u0001J\u0006\u0010/\u001a\u00020\fJ\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/model/CameraParams;", "", "cameraId", "", "mode", "resolution", "devicePosition", "flash", "frameSize", "position", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", AppConfig.NAVIGATION_STYLE_HIDE, "", "webviewId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;ZI)V", "getCameraId", "()Ljava/lang/String;", "getDevicePosition", "devicePositionCompat", "getDevicePositionCompat", "getFlash", "setFlash", "(Ljava/lang/String;)V", "getFrameSize", "getHide", "()Z", "getMode", "getPosition", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "resolutionCompat", "getResolutionCompat", "getWebviewId", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "isScanCodeMode", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CameraParams {
    public static final String DEVICE_POSITION_FACING_BACK = "back";
    public static final String DEVICE_POSITION_FACING_FRONT = "front";
    private final String cameraId;
    private final String devicePosition;
    private String flash;
    private final String frameSize;
    private final boolean hide;
    private final String mode;
    private final com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position;
    private final String resolution;
    private final int webviewId;

    public CameraParams(String cameraId, String mode, String resolution, String devicePosition, String flash, String frameSize, com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position, boolean z, int i) {
        Intrinsics.checkParameterIsNotNull(cameraId, "cameraId");
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        Intrinsics.checkParameterIsNotNull(resolution, "resolution");
        Intrinsics.checkParameterIsNotNull(devicePosition, "devicePosition");
        Intrinsics.checkParameterIsNotNull(flash, "flash");
        Intrinsics.checkParameterIsNotNull(frameSize, "frameSize");
        Intrinsics.checkParameterIsNotNull(position, "position");
        this.cameraId = cameraId;
        this.mode = mode;
        this.resolution = resolution;
        this.devicePosition = devicePosition;
        this.flash = flash;
        this.frameSize = frameSize;
        this.position = position;
        this.hide = z;
        this.webviewId = i;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getResolution() {
        return this.resolution;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCameraId() {
        return this.cameraId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDevicePosition() {
        return this.devicePosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFlash() {
        return this.flash;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFrameSize() {
        return this.frameSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHide() {
        return this.hide;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getWebviewId() {
        return this.webviewId;
    }

    public final CameraParams copy(String cameraId, String mode, String resolution, String devicePosition, String flash, String frameSize, com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position, boolean hide, int webviewId) {
        Intrinsics.checkParameterIsNotNull(cameraId, "cameraId");
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        Intrinsics.checkParameterIsNotNull(resolution, "resolution");
        Intrinsics.checkParameterIsNotNull(devicePosition, "devicePosition");
        Intrinsics.checkParameterIsNotNull(flash, "flash");
        Intrinsics.checkParameterIsNotNull(frameSize, "frameSize");
        Intrinsics.checkParameterIsNotNull(position, "position");
        return new CameraParams(cameraId, mode, resolution, devicePosition, flash, frameSize, position, hide, webviewId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraParams)) {
            return false;
        }
        CameraParams cameraParams = (CameraParams) other;
        return Intrinsics.areEqual(this.cameraId, cameraParams.cameraId) && Intrinsics.areEqual(this.mode, cameraParams.mode) && Intrinsics.areEqual(this.resolution, cameraParams.resolution) && Intrinsics.areEqual(this.devicePosition, cameraParams.devicePosition) && Intrinsics.areEqual(this.flash, cameraParams.flash) && Intrinsics.areEqual(this.frameSize, cameraParams.frameSize) && Intrinsics.areEqual(this.position, cameraParams.position) && this.hide == cameraParams.hide && this.webviewId == cameraParams.webviewId;
    }

    public final String getCameraId() {
        return this.cameraId;
    }

    public final String getDevicePosition() {
        return this.devicePosition;
    }

    public final String getDevicePositionCompat() {
        return c.a(this.devicePosition, DEVICE_POSITION_FACING_BACK, DEVICE_POSITION_FACING_FRONT) ? this.devicePosition : DEVICE_POSITION_FACING_BACK;
    }

    public final String getFlash() {
        return this.flash;
    }

    public final String getFrameSize() {
        return this.frameSize;
    }

    public final boolean getHide() {
        return this.hide;
    }

    public final String getMode() {
        return this.mode;
    }

    public final com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position getPosition() {
        return this.position;
    }

    public final String getResolutionCompat() {
        return c.a(this.resolution, "high", "medium", "low") ? this.resolution : "medium";
    }

    public final int getWebviewId() {
        return this.webviewId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        String str = this.cameraId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.resolution;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.devicePosition;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.flash;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.frameSize;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position = this.position;
        int iHashCode7 = (iHashCode6 + (position != null ? position.hashCode() : 0)) * 31;
        boolean z = this.hide;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode7 + r1) * 31) + this.webviewId;
    }

    public final boolean isScanCodeMode() {
        return Intrinsics.areEqual("scanCode", this.mode);
    }

    public final void setFlash(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.flash = str;
    }

    public String toString() {
        return "CameraParams(cameraId=" + this.cameraId + ", mode=" + this.mode + ", resolution=" + this.resolution + ", devicePosition=" + this.devicePosition + ", flash=" + this.flash + ", frameSize=" + this.frameSize + ", position=" + this.position + ", hide=" + this.hide + ", webviewId=" + this.webviewId + ")";
    }

    public /* synthetic */ CameraParams(String str, String str2, String str3, String str4, String str5, String str6, com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, position, (i2 & 128) != 0 ? false : z, i);
    }
}
