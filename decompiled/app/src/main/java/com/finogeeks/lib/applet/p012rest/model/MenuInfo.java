package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinStoreApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R \u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "", "list", "", "Lcom/finogeeks/lib/applet/rest/model/MenuInfoItem;", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class MenuInfo {

    @SerializedName("list")
    private final List<MenuInfoItem> list;

    public MenuInfo(List<MenuInfoItem> list) {
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MenuInfo copy$default(MenuInfo menuInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = menuInfo.list;
        }
        return menuInfo.copy(list);
    }

    public final List<MenuInfoItem> component1() {
        return this.list;
    }

    public final MenuInfo copy(List<MenuInfoItem> list) {
        return new MenuInfo(list);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof MenuInfo) && Intrinsics.areEqual(this.list, ((MenuInfo) other).list);
        }
        return true;
    }

    public final List<MenuInfoItem> getList() {
        return this.list;
    }

    public int hashCode() {
        List<MenuInfoItem> list = this.list;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "MenuInfo(list=" + this.list + ")";
    }
}
