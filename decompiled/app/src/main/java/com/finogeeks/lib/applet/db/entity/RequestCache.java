package com.finogeeks.lib.applet.db.entity;

import com.finogeeks.lib.applet.utils.b0;
import com.huawei.hms.network.embedded.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/db/entity/RequestCache;", "", "cacheId", "", c0.e, "", "maxAge", "data", "ruleId", "(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V", "getCacheId", "()Ljava/lang/String;", "getCreateTime", "()J", "getData", "getMaxAge", "getRuleId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class RequestCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cacheId;
    private final long createTime;
    private final String data;
    private final long maxAge;
    private final String ruleId;

    /* JADX INFO: compiled from: RequestCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/db/entity/RequestCache$Companion;", "", "()V", "createId", "", "cacheId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final String createId(String cacheId) {
            Intrinsics.checkParameterIsNotNull(cacheId, "cacheId");
            return b0.a(cacheId) + ".cache";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RequestCache(String cacheId, long j, long j2, String data, String ruleId) {
        Intrinsics.checkParameterIsNotNull(cacheId, "cacheId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(ruleId, "ruleId");
        this.cacheId = cacheId;
        this.createTime = j;
        this.maxAge = j2;
        this.data = data;
        this.ruleId = ruleId;
    }

    public static /* synthetic */ RequestCache copy$default(RequestCache requestCache, String str, long j, long j2, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = requestCache.cacheId;
        }
        if ((i & 2) != 0) {
            j = requestCache.createTime;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = requestCache.maxAge;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            str2 = requestCache.data;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            str3 = requestCache.ruleId;
        }
        return requestCache.copy(str, j3, j4, str4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCacheId() {
        return this.cacheId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMaxAge() {
        return this.maxAge;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRuleId() {
        return this.ruleId;
    }

    public final RequestCache copy(String cacheId, long createTime, long maxAge, String data, String ruleId) {
        Intrinsics.checkParameterIsNotNull(cacheId, "cacheId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(ruleId, "ruleId");
        return new RequestCache(cacheId, createTime, maxAge, data, ruleId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestCache)) {
            return false;
        }
        RequestCache requestCache = (RequestCache) other;
        return Intrinsics.areEqual(this.cacheId, requestCache.cacheId) && this.createTime == requestCache.createTime && this.maxAge == requestCache.maxAge && Intrinsics.areEqual(this.data, requestCache.data) && Intrinsics.areEqual(this.ruleId, requestCache.ruleId);
    }

    public final String getCacheId() {
        return this.cacheId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getData() {
        return this.data;
    }

    public final long getMaxAge() {
        return this.maxAge;
    }

    public final String getRuleId() {
        return this.ruleId;
    }

    public int hashCode() {
        String str = this.cacheId;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.createTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.maxAge;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.data;
        int iHashCode2 = (i2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.ruleId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RequestCache(cacheId=" + this.cacheId + ", createTime=" + this.createTime + ", maxAge=" + this.maxAge + ", data=" + this.data + ", ruleId=" + this.ruleId + ")";
    }
}
