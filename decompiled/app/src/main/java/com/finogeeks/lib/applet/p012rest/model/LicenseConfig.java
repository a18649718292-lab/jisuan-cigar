package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.huawei.hms.network.embedded.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LicenseConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/LicenseConfig;", "", "config", "Lcom/finogeeks/lib/applet/rest/model/LicenseConfigInfo;", "cacheTime", "", "(Lcom/finogeeks/lib/applet/rest/model/LicenseConfigInfo;J)V", "getCacheTime", "()J", "setCacheTime", "(J)V", j.m, "()Lcom/finogeeks/lib/applet/rest/model/LicenseConfigInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isCacheTimeout", "toJson", "", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class LicenseConfig {
    private static final int CACHE_TIMEOUT = 86400000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private long cacheTime;
    private final LicenseConfigInfo config;

    /* JADX INFO: compiled from: LicenseConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/LicenseConfig$Companion;", "", "()V", "CACHE_TIMEOUT", "", "fromJson", "Lcom/finogeeks/lib/applet/rest/model/LicenseConfig;", "json", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final LicenseConfig fromJson(String json) {
            Intrinsics.checkParameterIsNotNull(json, "json");
            if (json.length() == 0) {
                return null;
            }
            try {
                return (LicenseConfig) CommonKt.getGSon().fromJson(json, LicenseConfig.class);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LicenseConfig(LicenseConfigInfo config, long j) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        this.config = config;
        this.cacheTime = j;
    }

    public static /* synthetic */ LicenseConfig copy$default(LicenseConfig licenseConfig, LicenseConfigInfo licenseConfigInfo, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            licenseConfigInfo = licenseConfig.config;
        }
        if ((i & 2) != 0) {
            j = licenseConfig.cacheTime;
        }
        return licenseConfig.copy(licenseConfigInfo, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LicenseConfigInfo getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final LicenseConfig copy(LicenseConfigInfo config, long cacheTime) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        return new LicenseConfig(config, cacheTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LicenseConfig)) {
            return false;
        }
        LicenseConfig licenseConfig = (LicenseConfig) other;
        return Intrinsics.areEqual(this.config, licenseConfig.config) && this.cacheTime == licenseConfig.cacheTime;
    }

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final LicenseConfigInfo getConfig() {
        return this.config;
    }

    public int hashCode() {
        LicenseConfigInfo licenseConfigInfo = this.config;
        int iHashCode = licenseConfigInfo != null ? licenseConfigInfo.hashCode() : 0;
        long j = this.cacheTime;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final boolean isCacheTimeout() {
        return System.currentTimeMillis() - this.cacheTime >= ((long) 86400000);
    }

    public final void setCacheTime(long j) {
        this.cacheTime = j;
    }

    public final String toJson() {
        String json = CommonKt.getGSon().toJson(this);
        Intrinsics.checkExpressionValueIsNotNull(json, "com.finogeeks.lib.applet….common.gSon.toJson(this)");
        return json;
    }

    public String toString() {
        return "LicenseConfig(config=" + this.config + ", cacheTime=" + this.cacheTime + ")";
    }
}
