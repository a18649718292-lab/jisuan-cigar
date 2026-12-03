package com.finogeeks.lib.applet.media.p006video.cast.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastPositionInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/bean/CastPositionInfo;", "", "trackElapsedSeconds", "", "trackDurationSeconds", "relTime", "", "trackDuration", "(JJLjava/lang/String;Ljava/lang/String;)V", "getRelTime", "()Ljava/lang/String;", "getTrackDuration", "getTrackDurationSeconds", "()J", "getTrackElapsedSeconds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CastPositionInfo {
    private final String relTime;
    private final String trackDuration;
    private final long trackDurationSeconds;
    private final long trackElapsedSeconds;

    public CastPositionInfo(long j, long j2, String relTime, String trackDuration) {
        Intrinsics.checkParameterIsNotNull(relTime, "relTime");
        Intrinsics.checkParameterIsNotNull(trackDuration, "trackDuration");
        this.trackElapsedSeconds = j;
        this.trackDurationSeconds = j2;
        this.relTime = relTime;
        this.trackDuration = trackDuration;
    }

    public static /* synthetic */ CastPositionInfo copy$default(CastPositionInfo castPositionInfo, long j, long j2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = castPositionInfo.trackElapsedSeconds;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = castPositionInfo.trackDurationSeconds;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = castPositionInfo.relTime;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = castPositionInfo.trackDuration;
        }
        return castPositionInfo.copy(j3, j4, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTrackElapsedSeconds() {
        return this.trackElapsedSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTrackDurationSeconds() {
        return this.trackDurationSeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRelTime() {
        return this.relTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrackDuration() {
        return this.trackDuration;
    }

    public final CastPositionInfo copy(long trackElapsedSeconds, long trackDurationSeconds, String relTime, String trackDuration) {
        Intrinsics.checkParameterIsNotNull(relTime, "relTime");
        Intrinsics.checkParameterIsNotNull(trackDuration, "trackDuration");
        return new CastPositionInfo(trackElapsedSeconds, trackDurationSeconds, relTime, trackDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastPositionInfo)) {
            return false;
        }
        CastPositionInfo castPositionInfo = (CastPositionInfo) other;
        return this.trackElapsedSeconds == castPositionInfo.trackElapsedSeconds && this.trackDurationSeconds == castPositionInfo.trackDurationSeconds && Intrinsics.areEqual(this.relTime, castPositionInfo.relTime) && Intrinsics.areEqual(this.trackDuration, castPositionInfo.trackDuration);
    }

    public final String getRelTime() {
        return this.relTime;
    }

    public final String getTrackDuration() {
        return this.trackDuration;
    }

    public final long getTrackDurationSeconds() {
        return this.trackDurationSeconds;
    }

    public final long getTrackElapsedSeconds() {
        return this.trackElapsedSeconds;
    }

    public int hashCode() {
        long j = this.trackElapsedSeconds;
        long j2 = this.trackDurationSeconds;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.relTime;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.trackDuration;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CastPositionInfo(trackElapsedSeconds=" + this.trackElapsedSeconds + ", trackDurationSeconds=" + this.trackDurationSeconds + ", relTime=" + this.relTime + ", trackDuration=" + this.trackDuration + ")";
    }
}
