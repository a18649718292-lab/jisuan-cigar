package com.finogeeks.lib.applet.page.n.h.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.e.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RegionModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0000J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/picker/model/RegionModel;", "", "name", "", "postalCode", "areaCode", "city", "", "Lcom/finogeeks/lib/applet/page/components/picker/model/RegionModel$City;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAreaCode", "()Ljava/lang/String;", "getCity", "()Ljava/util/List;", "getName", "getPostalCode", "component1", "component2", "component3", "component4", "copy", "deepCopy", "equals", "", "other", "hashCode", "", "toString", "City", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class RegionModel {

    @SerializedName("n")
    private final String a;

    @SerializedName("pc")
    private final String b;

    @SerializedName("ac")
    private final String c;

    @SerializedName(bt.aD)
    private final List<a> d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.e.b$a */
    /* JADX INFO: compiled from: RegionModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0000J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/picker/model/RegionModel$City;", "", "name", "", "postalCode", "areaCode", "area", "", "Lcom/finogeeks/lib/applet/page/components/picker/model/RegionModel$City$Area;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getArea", "()Ljava/util/List;", "getAreaCode", "()Ljava/lang/String;", "getName", "getPostalCode", "component1", "component2", "component3", "component4", "copy", "deepCopy", "equals", "", "other", "hashCode", "", "toString", "Area", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final /* data */ class a {

        @SerializedName("n")
        private final String a;

        @SerializedName("pc")
        private final String b;

        @SerializedName("ac")
        private final String c;

        @SerializedName(bt.at)
        private final List<C0109a> d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.e.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RegionModel.kt */
        public static final class C0109a {

            @SerializedName("n")
            private final String a;

            @SerializedName("pc")
            private final String b;

            @SerializedName("ac")
            private final String c;

            public C0109a() {
                this(null, null, null, 7, null);
            }

            public C0109a(String name, String postalCode, String areaCode) {
                Intrinsics.checkParameterIsNotNull(name, "name");
                Intrinsics.checkParameterIsNotNull(postalCode, "postalCode");
                Intrinsics.checkParameterIsNotNull(areaCode, "areaCode");
                this.a = name;
                this.b = postalCode;
                this.c = areaCode;
            }

            public final C0109a a() {
                return new C0109a(this.a, this.b, this.c);
            }

            public final String b() {
                return this.c;
            }

            public final String c() {
                return this.a;
            }

            public final String d() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0109a)) {
                    return false;
                }
                C0109a c0109a = (C0109a) obj;
                return Intrinsics.areEqual(this.a, c0109a.a) && Intrinsics.areEqual(this.b, c0109a.b) && Intrinsics.areEqual(this.c, c0109a.c);
            }

            public int hashCode() {
                String str = this.a;
                int iHashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.b;
                int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.c;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "Area(name=" + this.a + ", postalCode=" + this.b + ", areaCode=" + this.c + ")";
            }

            public /* synthetic */ C0109a(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
            }
        }

        public a() {
            this(null, null, null, null, 15, null);
        }

        public a(String name, String postalCode, String areaCode, List<C0109a> area) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(postalCode, "postalCode");
            Intrinsics.checkParameterIsNotNull(areaCode, "areaCode");
            Intrinsics.checkParameterIsNotNull(area, "area");
            this.a = name;
            this.b = postalCode;
            this.c = areaCode;
            this.d = area;
        }

        public final a a() {
            String str = this.a;
            String str2 = this.b;
            String str3 = this.c;
            List<C0109a> list = this.d;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0109a) it.next()).a());
            }
            return new a(str, str2, str3, TypeIntrinsics.asMutableList(arrayList));
        }

        public final List<C0109a> b() {
            return this.d;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getB() {
            return this.b;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d);
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            List<C0109a> list = this.d;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "City(name=" + this.a + ", postalCode=" + this.b + ", areaCode=" + this.c + ", area=" + this.d + ")";
        }

        public /* synthetic */ a(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? new ArrayList() : list);
        }
    }

    public RegionModel() {
        this(null, null, null, null, 15, null);
    }

    public RegionModel(String name, String postalCode, String areaCode, List<a> city) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(postalCode, "postalCode");
        Intrinsics.checkParameterIsNotNull(areaCode, "areaCode");
        Intrinsics.checkParameterIsNotNull(city, "city");
        this.a = name;
        this.b = postalCode;
        this.c = areaCode;
        this.d = city;
    }

    public final RegionModel a() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        List<a> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).a());
        }
        return new RegionModel(str, str2, str3, TypeIntrinsics.asMutableList(arrayList));
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final List<a> c() {
        return this.d;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionModel)) {
            return false;
        }
        RegionModel regionModel = (RegionModel) other;
        return Intrinsics.areEqual(this.a, regionModel.a) && Intrinsics.areEqual(this.b, regionModel.b) && Intrinsics.areEqual(this.c, regionModel.c) && Intrinsics.areEqual(this.d, regionModel.d);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<a> list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "RegionModel(name=" + this.a + ", postalCode=" + this.b + ", areaCode=" + this.c + ", city=" + this.d + ")";
    }

    public /* synthetic */ RegionModel(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? new ArrayList() : list);
    }
}
