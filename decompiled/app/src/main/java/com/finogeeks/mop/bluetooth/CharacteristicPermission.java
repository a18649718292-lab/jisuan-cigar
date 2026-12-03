package com.finogeeks.mop.bluetooth;

import kotlin.Metadata;

/* JADX INFO: compiled from: BluetoothModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/mop/bluetooth/CharacteristicPermission;", "", "readable", "", "writeable", "readEncryptionRequired", "writeEncryptionRequired", "(ZZZZ)V", "getReadEncryptionRequired", "()Z", "getReadable", "getWriteEncryptionRequired", "getWriteable", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CharacteristicPermission {
    private final boolean readEncryptionRequired;
    private final boolean readable;
    private final boolean writeEncryptionRequired;
    private final boolean writeable;

    public CharacteristicPermission(boolean z, boolean z2, boolean z3, boolean z4) {
        this.readable = z;
        this.writeable = z2;
        this.readEncryptionRequired = z3;
        this.writeEncryptionRequired = z4;
    }

    public static /* synthetic */ CharacteristicPermission copy$default(CharacteristicPermission characteristicPermission, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = characteristicPermission.readable;
        }
        if ((i & 2) != 0) {
            z2 = characteristicPermission.writeable;
        }
        if ((i & 4) != 0) {
            z3 = characteristicPermission.readEncryptionRequired;
        }
        if ((i & 8) != 0) {
            z4 = characteristicPermission.writeEncryptionRequired;
        }
        return characteristicPermission.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getReadable() {
        return this.readable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWriteable() {
        return this.writeable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReadEncryptionRequired() {
        return this.readEncryptionRequired;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getWriteEncryptionRequired() {
        return this.writeEncryptionRequired;
    }

    public final CharacteristicPermission copy(boolean readable, boolean writeable, boolean readEncryptionRequired, boolean writeEncryptionRequired) {
        return new CharacteristicPermission(readable, writeable, readEncryptionRequired, writeEncryptionRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacteristicPermission)) {
            return false;
        }
        CharacteristicPermission characteristicPermission = (CharacteristicPermission) other;
        return this.readable == characteristicPermission.readable && this.writeable == characteristicPermission.writeable && this.readEncryptionRequired == characteristicPermission.readEncryptionRequired && this.writeEncryptionRequired == characteristicPermission.writeEncryptionRequired;
    }

    public final boolean getReadEncryptionRequired() {
        return this.readEncryptionRequired;
    }

    public final boolean getReadable() {
        return this.readable;
    }

    public final boolean getWriteEncryptionRequired() {
        return this.writeEncryptionRequired;
    }

    public final boolean getWriteable() {
        return this.writeable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        boolean z = this.readable;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.writeable;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.readEncryptionRequired;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 31;
        boolean z4 = this.writeEncryptionRequired;
        return i3 + (z4 ? 1 : z4);
    }

    public String toString() {
        return "CharacteristicPermission(readable=" + this.readable + ", writeable=" + this.writeable + ", readEncryptionRequired=" + this.readEncryptionRequired + ", writeEncryptionRequired=" + this.writeEncryptionRequired + ")";
    }
}
