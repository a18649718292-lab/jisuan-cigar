package com.finogeeks.lib.applet.p009page.components.p010coverview.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverParams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0000J\u0018\u0010 \u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0015H\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "width", "", "height", "(Ljava/lang/Float;Ljava/lang/Float;)V", "getHeight", "()Ljava/lang/Float;", "setHeight", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getWidth", "setWidth", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/lang/Float;)Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "update", "", "contentSize", "writeToParcel", "flags", "CREATOR", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ContentSize implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Float height;
    private Float width;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.coverview.model.ContentSize$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoverParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/finogeeks/lib/applet/page/components/coverview/model/ContentSize;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion implements Parcelable.Creator<ContentSize> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentSize createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new ContentSize(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentSize[] newArray(int size) {
            return new ContentSize[size];
        }
    }

    public ContentSize(Float f, Float f2) {
        this.width = f;
        this.height = f2;
    }

    public static /* synthetic */ ContentSize copy$default(ContentSize contentSize, Float f, Float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = contentSize.width;
        }
        if ((i & 2) != 0) {
            f2 = contentSize.height;
        }
        return contentSize.copy(f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getHeight() {
        return this.height;
    }

    public final ContentSize copy(Float width, Float height) {
        return new ContentSize(width, height);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentSize)) {
            return false;
        }
        ContentSize contentSize = (ContentSize) other;
        return Intrinsics.areEqual((Object) this.width, (Object) contentSize.width) && Intrinsics.areEqual((Object) this.height, (Object) contentSize.height);
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Float getWidth() {
        return this.width;
    }

    public int hashCode() {
        Float f = this.width;
        int iHashCode = (f != null ? f.hashCode() : 0) * 31;
        Float f2 = this.height;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public String toString() {
        return "ContentSize(width=" + this.width + ", height=" + this.height + ")";
    }

    public final void update(ContentSize contentSize) {
        Intrinsics.checkParameterIsNotNull(contentSize, "contentSize");
        Float f = contentSize.width;
        if (f != null) {
            this.width = Float.valueOf(f.floatValue());
        }
        Float f2 = contentSize.height;
        if (f2 != null) {
            this.height = Float.valueOf(f2.floatValue());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeValue(this.width);
        parcel.writeValue(this.height);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentSize(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        Object value = parcel.readValue(Float.TYPE.getClassLoader());
        Float f = (Float) (value instanceof Float ? value : null);
        Object value2 = parcel.readValue(Float.TYPE.getClassLoader());
        this(f, (Float) (value2 instanceof Float ? value2 : null));
    }
}
