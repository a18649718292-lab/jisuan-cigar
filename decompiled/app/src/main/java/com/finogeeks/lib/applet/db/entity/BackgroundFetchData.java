package com.finogeeks.lib.applet.db.entity;

import com.finogeeks.lib.applet.utils.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundFetchData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/db/entity/BackgroundFetchData;", "", "fetchType", "", "fetchedData", BackgroundFetchData.TOKEN, "timeStamp", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getFetchType", "()Ljava/lang/String;", "getFetchedData", "getTimeStamp", "()J", "getToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class BackgroundFetchData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PERIODIC = "periodic";
    public static final String PRE = "pre";
    public static final String TOKEN = "token";
    private final String fetchType;
    private final String fetchedData;
    private final long timeStamp;
    private final String token;

    /* JADX INFO: compiled from: BackgroundFetchData.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/db/entity/BackgroundFetchData$Companion;", "", "()V", "PERIODIC", "", "PRE", "TOKEN", "createId", "fetchType", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final String createId(String fetchType) {
            Intrinsics.checkParameterIsNotNull(fetchType, "fetchType");
            String strA = b0.a(fetchType);
            Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(fetchType)");
            return strA;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BackgroundFetchData() {
        this(null, null, null, 0L, 15, null);
    }

    public BackgroundFetchData(String fetchType, String str, String str2, long j) {
        Intrinsics.checkParameterIsNotNull(fetchType, "fetchType");
        this.fetchType = fetchType;
        this.fetchedData = str;
        this.token = str2;
        this.timeStamp = j;
    }

    public static /* synthetic */ BackgroundFetchData copy$default(BackgroundFetchData backgroundFetchData, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backgroundFetchData.fetchType;
        }
        if ((i & 2) != 0) {
            str2 = backgroundFetchData.fetchedData;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = backgroundFetchData.token;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = backgroundFetchData.timeStamp;
        }
        return backgroundFetchData.copy(str, str4, str5, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFetchType() {
        return this.fetchType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFetchedData() {
        return this.fetchedData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final BackgroundFetchData copy(String fetchType, String fetchedData, String token, long timeStamp) {
        Intrinsics.checkParameterIsNotNull(fetchType, "fetchType");
        return new BackgroundFetchData(fetchType, fetchedData, token, timeStamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundFetchData)) {
            return false;
        }
        BackgroundFetchData backgroundFetchData = (BackgroundFetchData) other;
        return Intrinsics.areEqual(this.fetchType, backgroundFetchData.fetchType) && Intrinsics.areEqual(this.fetchedData, backgroundFetchData.fetchedData) && Intrinsics.areEqual(this.token, backgroundFetchData.token) && this.timeStamp == backgroundFetchData.timeStamp;
    }

    public final String getFetchType() {
        return this.fetchType;
    }

    public final String getFetchedData() {
        return this.fetchedData;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.fetchType;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.fetchedData;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.token;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.timeStamp;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BackgroundFetchData(fetchType=" + this.fetchType + ", fetchedData=" + this.fetchedData + ", token=" + this.token + ", timeStamp=" + this.timeStamp + ")";
    }

    public /* synthetic */ BackgroundFetchData(String str, String str2, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TOKEN : str, (i & 2) != 0 ? null : str2, (i & 4) == 0 ? str3 : null, (i & 8) != 0 ? System.currentTimeMillis() : j);
    }
}
