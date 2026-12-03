package com.finogeeks.lib.applet.db.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsedApplet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/db/entity/UsedApplet;", "", "id", "", "timeLastUsed", "", "numberUsed", "", "userId", "(Ljava/lang/String;JILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getNumberUsed", "()I", "getTimeLastUsed", "()J", "getUserId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UsedApplet {
    private final String id;
    private final int numberUsed;
    private final long timeLastUsed;
    private final String userId;

    public UsedApplet(String id, long j, int i, String str) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        this.id = id;
        this.timeLastUsed = j;
        this.numberUsed = i;
        this.userId = str;
    }

    public static /* synthetic */ UsedApplet copy$default(UsedApplet usedApplet, String str, long j, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = usedApplet.id;
        }
        if ((i2 & 2) != 0) {
            j = usedApplet.timeLastUsed;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            i = usedApplet.numberUsed;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str2 = usedApplet.userId;
        }
        return usedApplet.copy(str, j2, i3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimeLastUsed() {
        return this.timeLastUsed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumberUsed() {
        return this.numberUsed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final UsedApplet copy(String id, long timeLastUsed, int numberUsed, String userId) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        return new UsedApplet(id, timeLastUsed, numberUsed, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsedApplet)) {
            return false;
        }
        UsedApplet usedApplet = (UsedApplet) other;
        return Intrinsics.areEqual(this.id, usedApplet.id) && this.timeLastUsed == usedApplet.timeLastUsed && this.numberUsed == usedApplet.numberUsed && Intrinsics.areEqual(this.userId, usedApplet.userId);
    }

    public final String getId() {
        return this.id;
    }

    public final int getNumberUsed() {
        return this.numberUsed;
    }

    public final long getTimeLastUsed() {
        return this.timeLastUsed;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.timeLastUsed;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.numberUsed) * 31;
        String str2 = this.userId;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UsedApplet(id=" + this.id + ", timeLastUsed=" + this.timeLastUsed + ", numberUsed=" + this.numberUsed + ", userId=" + this.userId + ")";
    }
}
