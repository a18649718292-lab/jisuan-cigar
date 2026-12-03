package com.finogeeks.lib.applet.db.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletExtInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/db/entity/FinAppletExtInfo;", "", "id", "", "enableDebug", "", "(Ljava/lang/String;Z)V", "getEnableDebug", "()Z", "setEnableDebug", "(Z)V", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FinAppletExtInfo {
    private boolean enableDebug;
    private final String id;

    public FinAppletExtInfo(String id, boolean z) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        this.id = id;
        this.enableDebug = z;
    }

    public static /* synthetic */ FinAppletExtInfo copy$default(FinAppletExtInfo finAppletExtInfo, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = finAppletExtInfo.id;
        }
        if ((i & 2) != 0) {
            z = finAppletExtInfo.enableDebug;
        }
        return finAppletExtInfo.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnableDebug() {
        return this.enableDebug;
    }

    public final FinAppletExtInfo copy(String id, boolean enableDebug) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        return new FinAppletExtInfo(id, enableDebug);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinAppletExtInfo)) {
            return false;
        }
        FinAppletExtInfo finAppletExtInfo = (FinAppletExtInfo) other;
        return Intrinsics.areEqual(this.id, finAppletExtInfo.id) && this.enableDebug == finAppletExtInfo.enableDebug;
    }

    public final boolean getEnableDebug() {
        return this.enableDebug;
    }

    public final String getId() {
        return this.id;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.enableDebug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final void setEnableDebug(boolean z) {
        this.enableDebug = z;
    }

    public String toString() {
        return "FinAppletExtInfo(id=" + this.id + ", enableDebug=" + this.enableDebug + ")";
    }
}
