package com.finogeeks.mop.bluetooth;

import kotlin.Metadata;

/* JADX INFO: compiled from: BluetoothModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/mop/bluetooth/CharacteristicProperties;", "", "write", "", "writeNoResponse", "read", "notify", "indicate", "(ZZZZZ)V", "getIndicate", "()Z", "getNotify", "getRead", "getWrite", "getWriteNoResponse", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CharacteristicProperties {
    private final boolean indicate;
    private final boolean notify;
    private final boolean read;
    private final boolean write;
    private final boolean writeNoResponse;

    public CharacteristicProperties(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.write = z;
        this.writeNoResponse = z2;
        this.read = z3;
        this.notify = z4;
        this.indicate = z5;
    }

    public static /* synthetic */ CharacteristicProperties copy$default(CharacteristicProperties characteristicProperties, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 1) != 0) {
            z = characteristicProperties.write;
        }
        if ((i & 2) != 0) {
            z2 = characteristicProperties.writeNoResponse;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = characteristicProperties.read;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = characteristicProperties.notify;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            z5 = characteristicProperties.indicate;
        }
        return characteristicProperties.copy(z, z6, z7, z8, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getWrite() {
        return this.write;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWriteNoResponse() {
        return this.writeNoResponse;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRead() {
        return this.read;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNotify() {
        return this.notify;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIndicate() {
        return this.indicate;
    }

    public final CharacteristicProperties copy(boolean write, boolean writeNoResponse, boolean read, boolean notify, boolean indicate) {
        return new CharacteristicProperties(write, writeNoResponse, read, notify, indicate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacteristicProperties)) {
            return false;
        }
        CharacteristicProperties characteristicProperties = (CharacteristicProperties) other;
        return this.write == characteristicProperties.write && this.writeNoResponse == characteristicProperties.writeNoResponse && this.read == characteristicProperties.read && this.notify == characteristicProperties.notify && this.indicate == characteristicProperties.indicate;
    }

    public final boolean getIndicate() {
        return this.indicate;
    }

    public final boolean getNotify() {
        return this.notify;
    }

    public final boolean getRead() {
        return this.read;
    }

    public final boolean getWrite() {
        return this.write;
    }

    public final boolean getWriteNoResponse() {
        return this.writeNoResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z = this.write;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.writeNoResponse;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.read;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 31;
        boolean z4 = this.notify;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int i4 = (i3 + r4) * 31;
        boolean z5 = this.indicate;
        return i4 + (z5 ? 1 : z5);
    }

    public String toString() {
        return "CharacteristicProperties(write=" + this.write + ", writeNoResponse=" + this.writeNoResponse + ", read=" + this.read + ", notify=" + this.notify + ", indicate=" + this.indicate + ")";
    }
}
