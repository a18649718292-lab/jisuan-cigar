package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.rest.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Crt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/DomainCrtReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "organId", "", "validateDomainCrt", "", "Lcom/finogeeks/lib/applet/rest/model/ValidateDomainCrtValue;", "(Ljava/lang/String;Ljava/util/Map;)V", "getOrganId", "()Ljava/lang/String;", "getValidateDomainCrt", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class DomainCrtReq extends BaseReq {
    private final String organId;
    private final Map<String, ValidateDomainCrtValue> validateDomainCrt;

    public DomainCrtReq(String organId, Map<String, ValidateDomainCrtValue> map) {
        Intrinsics.checkParameterIsNotNull(organId, "organId");
        this.organId = organId;
        this.validateDomainCrt = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DomainCrtReq copy$default(DomainCrtReq domainCrtReq, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = domainCrtReq.organId;
        }
        if ((i & 2) != 0) {
            map = domainCrtReq.validateDomainCrt;
        }
        return domainCrtReq.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrganId() {
        return this.organId;
    }

    public final Map<String, ValidateDomainCrtValue> component2() {
        return this.validateDomainCrt;
    }

    public final DomainCrtReq copy(String organId, Map<String, ValidateDomainCrtValue> validateDomainCrt) {
        Intrinsics.checkParameterIsNotNull(organId, "organId");
        return new DomainCrtReq(organId, validateDomainCrt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainCrtReq)) {
            return false;
        }
        DomainCrtReq domainCrtReq = (DomainCrtReq) other;
        return Intrinsics.areEqual(this.organId, domainCrtReq.organId) && Intrinsics.areEqual(this.validateDomainCrt, domainCrtReq.validateDomainCrt);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setSign(f.a(sdkSecret, encryptionType, "organId=" + this.organId, "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
    }

    public final String getOrganId() {
        return this.organId;
    }

    public final Map<String, ValidateDomainCrtValue> getValidateDomainCrt() {
        return this.validateDomainCrt;
    }

    public int hashCode() {
        String str = this.organId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, ValidateDomainCrtValue> map = this.validateDomainCrt;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "DomainCrtReq(organId=" + this.organId + ", validateDomainCrt=" + this.validateDomainCrt + ")";
    }

    public /* synthetic */ DomainCrtReq(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : map);
    }
}
