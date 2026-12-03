package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Canvas.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/model/CanvasParams;", "", "canvasId", "", "type", "position", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "disableScroll", "", "zIndex", "", "isNewCanvasSupported", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;ZIZ)V", "getCanvasId", "()Ljava/lang/String;", "getDisableScroll", "()Z", "getPosition", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "getType", "getZIndex", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CanvasParams {
    private final String canvasId;
    private final boolean disableScroll;
    private final boolean isNewCanvasSupported;
    private final com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position;
    private final String type;
    private final int zIndex;

    public CanvasParams(String str, String str2, com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position, boolean z, int i, boolean z2) {
        Intrinsics.checkParameterIsNotNull(position, "position");
        this.canvasId = str;
        this.type = str2;
        this.position = position;
        this.disableScroll = z;
        this.zIndex = i;
        this.isNewCanvasSupported = z2;
    }

    public static /* synthetic */ CanvasParams copy$default(CanvasParams canvasParams, String str, String str2, com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = canvasParams.canvasId;
        }
        if ((i2 & 2) != 0) {
            str2 = canvasParams.type;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            position = canvasParams.position;
        }
        com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position2 = position;
        if ((i2 & 8) != 0) {
            z = canvasParams.disableScroll;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            i = canvasParams.zIndex;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            z2 = canvasParams.isNewCanvasSupported;
        }
        return canvasParams.copy(str, str3, position2, z3, i3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCanvasId() {
        return this.canvasId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDisableScroll() {
        return this.disableScroll;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsNewCanvasSupported() {
        return this.isNewCanvasSupported;
    }

    public final CanvasParams copy(String canvasId, String type, com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position, boolean disableScroll, int zIndex, boolean isNewCanvasSupported) {
        Intrinsics.checkParameterIsNotNull(position, "position");
        return new CanvasParams(canvasId, type, position, disableScroll, zIndex, isNewCanvasSupported);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CanvasParams)) {
            return false;
        }
        CanvasParams canvasParams = (CanvasParams) other;
        return Intrinsics.areEqual(this.canvasId, canvasParams.canvasId) && Intrinsics.areEqual(this.type, canvasParams.type) && Intrinsics.areEqual(this.position, canvasParams.position) && this.disableScroll == canvasParams.disableScroll && this.zIndex == canvasParams.zIndex && this.isNewCanvasSupported == canvasParams.isNewCanvasSupported;
    }

    public final String getCanvasId() {
        return this.canvasId;
    }

    public final boolean getDisableScroll() {
        return this.disableScroll;
    }

    public final com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position getPosition() {
        return this.position;
    }

    public final String getType() {
        return this.type;
    }

    public final int getZIndex() {
        return this.zIndex;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public int hashCode() {
        String str = this.canvasId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position position = this.position;
        int iHashCode3 = (iHashCode2 + (position != null ? position.hashCode() : 0)) * 31;
        boolean z = this.disableScroll;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (((iHashCode3 + r1) * 31) + this.zIndex) * 31;
        boolean z2 = this.isNewCanvasSupported;
        return i + (z2 ? 1 : z2);
    }

    public final boolean isNewCanvasSupported() {
        return this.isNewCanvasSupported;
    }

    public String toString() {
        return "CanvasParams(canvasId=" + this.canvasId + ", type=" + this.type + ", position=" + this.position + ", disableScroll=" + this.disableScroll + ", zIndex=" + this.zIndex + ", isNewCanvasSupported=" + this.isNewCanvasSupported + ")";
    }
}
