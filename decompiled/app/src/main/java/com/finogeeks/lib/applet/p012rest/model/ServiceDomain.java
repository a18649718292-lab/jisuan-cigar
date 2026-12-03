package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinStoreApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/ServiceDomain;", "", FLogCommonTag.DOWNLOAD, "", "", FLogCommonTag.REQUEST, "socket", "upload", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDownload", "()Ljava/util/List;", "getRequest", "getSocket", "getUpload", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ServiceDomain {

    @SerializedName(FLogCommonTag.DOWNLOAD)
    private final List<String> download;

    @SerializedName(FLogCommonTag.REQUEST)
    private final List<String> request;

    @SerializedName("socket")
    private final List<String> socket;

    @SerializedName("upload")
    private final List<String> upload;

    public ServiceDomain(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.download = list;
        this.request = list2;
        this.socket = list3;
        this.upload = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceDomain copy$default(ServiceDomain serviceDomain, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = serviceDomain.download;
        }
        if ((i & 2) != 0) {
            list2 = serviceDomain.request;
        }
        if ((i & 4) != 0) {
            list3 = serviceDomain.socket;
        }
        if ((i & 8) != 0) {
            list4 = serviceDomain.upload;
        }
        return serviceDomain.copy(list, list2, list3, list4);
    }

    public final List<String> component1() {
        return this.download;
    }

    public final List<String> component2() {
        return this.request;
    }

    public final List<String> component3() {
        return this.socket;
    }

    public final List<String> component4() {
        return this.upload;
    }

    public final ServiceDomain copy(List<String> download, List<String> request, List<String> socket, List<String> upload) {
        return new ServiceDomain(download, request, socket, upload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceDomain)) {
            return false;
        }
        ServiceDomain serviceDomain = (ServiceDomain) other;
        return Intrinsics.areEqual(this.download, serviceDomain.download) && Intrinsics.areEqual(this.request, serviceDomain.request) && Intrinsics.areEqual(this.socket, serviceDomain.socket) && Intrinsics.areEqual(this.upload, serviceDomain.upload);
    }

    public final List<String> getDownload() {
        return this.download;
    }

    public final List<String> getRequest() {
        return this.request;
    }

    public final List<String> getSocket() {
        return this.socket;
    }

    public final List<String> getUpload() {
        return this.upload;
    }

    public int hashCode() {
        List<String> list = this.download;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        List<String> list2 = this.request;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<String> list3 = this.socket;
        int iHashCode3 = (iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<String> list4 = this.upload;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "ServiceDomain(download=" + this.download + ", request=" + this.request + ", socket=" + this.socket + ", upload=" + this.upload + ")";
    }
}
