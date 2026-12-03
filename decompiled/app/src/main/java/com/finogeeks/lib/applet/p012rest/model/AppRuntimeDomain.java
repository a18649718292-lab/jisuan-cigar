package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinStoreApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "", "service", "Lcom/finogeeks/lib/applet/rest/model/ServiceDomain;", "business", "Lcom/finogeeks/lib/applet/rest/model/Domain;", "whitelist", "blacklist", "(Lcom/finogeeks/lib/applet/rest/model/ServiceDomain;Lcom/finogeeks/lib/applet/rest/model/Domain;Lcom/finogeeks/lib/applet/rest/model/Domain;Lcom/finogeeks/lib/applet/rest/model/Domain;)V", "getBlacklist", "()Lcom/finogeeks/lib/applet/rest/model/Domain;", "getBusiness", "getService", "()Lcom/finogeeks/lib/applet/rest/model/ServiceDomain;", "getWhitelist", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppRuntimeDomain {

    @SerializedName("blacklist")
    private final Domain blacklist;

    @SerializedName("business")
    private final Domain business;

    @SerializedName("service")
    private final ServiceDomain service;

    @SerializedName("whitelist")
    private final Domain whitelist;

    public AppRuntimeDomain(ServiceDomain serviceDomain, Domain domain, Domain domain2, Domain domain3) {
        this.service = serviceDomain;
        this.business = domain;
        this.whitelist = domain2;
        this.blacklist = domain3;
    }

    public static /* synthetic */ AppRuntimeDomain copy$default(AppRuntimeDomain appRuntimeDomain, ServiceDomain serviceDomain, Domain domain, Domain domain2, Domain domain3, int i, Object obj) {
        if ((i & 1) != 0) {
            serviceDomain = appRuntimeDomain.service;
        }
        if ((i & 2) != 0) {
            domain = appRuntimeDomain.business;
        }
        if ((i & 4) != 0) {
            domain2 = appRuntimeDomain.whitelist;
        }
        if ((i & 8) != 0) {
            domain3 = appRuntimeDomain.blacklist;
        }
        return appRuntimeDomain.copy(serviceDomain, domain, domain2, domain3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ServiceDomain getService() {
        return this.service;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Domain getBusiness() {
        return this.business;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Domain getWhitelist() {
        return this.whitelist;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Domain getBlacklist() {
        return this.blacklist;
    }

    public final AppRuntimeDomain copy(ServiceDomain service, Domain business, Domain whitelist, Domain blacklist) {
        return new AppRuntimeDomain(service, business, whitelist, blacklist);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppRuntimeDomain)) {
            return false;
        }
        AppRuntimeDomain appRuntimeDomain = (AppRuntimeDomain) other;
        return Intrinsics.areEqual(this.service, appRuntimeDomain.service) && Intrinsics.areEqual(this.business, appRuntimeDomain.business) && Intrinsics.areEqual(this.whitelist, appRuntimeDomain.whitelist) && Intrinsics.areEqual(this.blacklist, appRuntimeDomain.blacklist);
    }

    public final Domain getBlacklist() {
        return this.blacklist;
    }

    public final Domain getBusiness() {
        return this.business;
    }

    public final ServiceDomain getService() {
        return this.service;
    }

    public final Domain getWhitelist() {
        return this.whitelist;
    }

    public int hashCode() {
        ServiceDomain serviceDomain = this.service;
        int iHashCode = (serviceDomain != null ? serviceDomain.hashCode() : 0) * 31;
        Domain domain = this.business;
        int iHashCode2 = (iHashCode + (domain != null ? domain.hashCode() : 0)) * 31;
        Domain domain2 = this.whitelist;
        int iHashCode3 = (iHashCode2 + (domain2 != null ? domain2.hashCode() : 0)) * 31;
        Domain domain3 = this.blacklist;
        return iHashCode3 + (domain3 != null ? domain3.hashCode() : 0);
    }

    public String toString() {
        return "AppRuntimeDomain(service=" + this.service + ", business=" + this.business + ", whitelist=" + this.whitelist + ", blacklist=" + this.blacklist + ")";
    }
}
