package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyboardAccessory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/model/KeyboardAccessoryStyle;", "", "height", "", "width", "(Ljava/lang/Float;Ljava/lang/Float;)V", "getHeight", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getWidth", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/lang/Float;)Lcom/finogeeks/lib/applet/model/KeyboardAccessoryStyle;", "equals", "", "other", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class KeyboardAccessoryStyle {
    private final Float height;
    private final Float width;

    public KeyboardAccessoryStyle(Float f, Float f2) {
        this.height = f;
        this.width = f2;
    }

    public static /* synthetic */ KeyboardAccessoryStyle copy$default(KeyboardAccessoryStyle keyboardAccessoryStyle, Float f, Float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = keyboardAccessoryStyle.height;
        }
        if ((i & 2) != 0) {
            f2 = keyboardAccessoryStyle.width;
        }
        return keyboardAccessoryStyle.copy(f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getWidth() {
        return this.width;
    }

    public final KeyboardAccessoryStyle copy(Float height, Float width) {
        return new KeyboardAccessoryStyle(height, width);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyboardAccessoryStyle)) {
            return false;
        }
        KeyboardAccessoryStyle keyboardAccessoryStyle = (KeyboardAccessoryStyle) other;
        return Intrinsics.areEqual((Object) this.height, (Object) keyboardAccessoryStyle.height) && Intrinsics.areEqual((Object) this.width, (Object) keyboardAccessoryStyle.width);
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Float getWidth() {
        return this.width;
    }

    public int hashCode() {
        Float f = this.height;
        int iHashCode = (f != null ? f.hashCode() : 0) * 31;
        Float f2 = this.width;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public String toString() {
        return "KeyboardAccessoryStyle(height=" + this.height + ", width=" + this.width + ")";
    }
}
