package com.finogeeks.lib.applet.sdk.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAppletInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000eJJ\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0007\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchMenuInfoItem;", "", "id", "", "name", "image", "darkImage", "isBuiltin", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDarkImage", "()Ljava/lang/String;", "getId", "getImage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/finogeeks/lib/applet/sdk/model/FetchMenuInfoItem;", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FetchMenuInfoItem {

    @SerializedName("darkImage")
    private final String darkImage;

    @SerializedName("id")
    private final String id;

    @SerializedName("image")
    private final String image;

    @SerializedName("isBuiltin")
    private final Boolean isBuiltin;

    @SerializedName("name")
    private final String name;

    public FetchMenuInfoItem(String str, String str2, String str3, String str4, Boolean bool) {
        this.id = str;
        this.name = str2;
        this.image = str3;
        this.darkImage = str4;
        this.isBuiltin = bool;
    }

    public static /* synthetic */ FetchMenuInfoItem copy$default(FetchMenuInfoItem fetchMenuInfoItem, String str, String str2, String str3, String str4, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fetchMenuInfoItem.id;
        }
        if ((i & 2) != 0) {
            str2 = fetchMenuInfoItem.name;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = fetchMenuInfoItem.image;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = fetchMenuInfoItem.darkImage;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            bool = fetchMenuInfoItem.isBuiltin;
        }
        return fetchMenuInfoItem.copy(str, str5, str6, str7, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDarkImage() {
        return this.darkImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsBuiltin() {
        return this.isBuiltin;
    }

    public final FetchMenuInfoItem copy(String id, String name, String image, String darkImage, Boolean isBuiltin) {
        return new FetchMenuInfoItem(id, name, image, darkImage, isBuiltin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchMenuInfoItem)) {
            return false;
        }
        FetchMenuInfoItem fetchMenuInfoItem = (FetchMenuInfoItem) other;
        return Intrinsics.areEqual(this.id, fetchMenuInfoItem.id) && Intrinsics.areEqual(this.name, fetchMenuInfoItem.name) && Intrinsics.areEqual(this.image, fetchMenuInfoItem.image) && Intrinsics.areEqual(this.darkImage, fetchMenuInfoItem.darkImage) && Intrinsics.areEqual(this.isBuiltin, fetchMenuInfoItem.isBuiltin);
    }

    public final String getDarkImage() {
        return this.darkImage;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.image;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.darkImage;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Boolean bool = this.isBuiltin;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isBuiltin() {
        return this.isBuiltin;
    }

    public String toString() {
        return "FetchMenuInfoItem(id=" + this.id + ", name=" + this.name + ", image=" + this.image + ", darkImage=" + this.darkImage + ", isBuiltin=" + this.isBuiltin + ")";
    }
}
