package com.finogeeks.lib.applet.p012rest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacySetting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jw\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u00032\u0006\u0010+\u001a\u00020\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/UserMessageType;", "", UserMessageType.USER_MES, "", UserMessageType.LOCATION_MES, UserMessageType.MICROPHONE, UserMessageType.CAMERA, UserMessageType.EQUIPMENT_MES, UserMessageType.ADDRESS_BOOK, UserMessageType.PHOTO_ALBUM, UserMessageType.CALENDAR, UserMessageType.OPERATION_LOG, UserMessageType.BLUETOOTH, "others", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressBook", "()Ljava/lang/String;", "getBluetooth", "getCalendar", "getCamera", "getEquipmentMes", "getLocationMes", "getMicrophone", "getOperationLog", "getOthers", "getPhotoAlbum", "getUserMes", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getPermissionDesc", "type", "hashCode", "", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UserMessageType {
    public static final String ADDRESS_BOOK = "addressBook";
    public static final String BLUETOOTH = "bluetooth";
    public static final String CALENDAR = "calendar";
    public static final String CAMERA = "camera";
    public static final String EQUIPMENT_MES = "equipmentMes";
    public static final String LOCATION_MES = "locationMes";
    public static final String MICROPHONE = "microphone";
    public static final String OPERATION_LOG = "operationLog";
    public static final String PHOTO_ALBUM = "photoAlbum";
    public static final String UNKNOWN = "UNKNOWN";
    public static final String USER_MES = "userMes";
    private final String addressBook;
    private final String bluetooth;
    private final String calendar;
    private final String camera;
    private final String equipmentMes;
    private final String locationMes;
    private final String microphone;
    private final String operationLog;
    private final String others;
    private final String photoAlbum;
    private final String userMes;

    public UserMessageType(String userMes, String locationMes, String microphone, String camera, String equipmentMes, String addressBook, String photoAlbum, String calendar, String operationLog, String bluetooth, String others) {
        Intrinsics.checkParameterIsNotNull(userMes, "userMes");
        Intrinsics.checkParameterIsNotNull(locationMes, "locationMes");
        Intrinsics.checkParameterIsNotNull(microphone, "microphone");
        Intrinsics.checkParameterIsNotNull(camera, "camera");
        Intrinsics.checkParameterIsNotNull(equipmentMes, "equipmentMes");
        Intrinsics.checkParameterIsNotNull(addressBook, "addressBook");
        Intrinsics.checkParameterIsNotNull(photoAlbum, "photoAlbum");
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        Intrinsics.checkParameterIsNotNull(operationLog, "operationLog");
        Intrinsics.checkParameterIsNotNull(bluetooth, "bluetooth");
        Intrinsics.checkParameterIsNotNull(others, "others");
        this.userMes = userMes;
        this.locationMes = locationMes;
        this.microphone = microphone;
        this.camera = camera;
        this.equipmentMes = equipmentMes;
        this.addressBook = addressBook;
        this.photoAlbum = photoAlbum;
        this.calendar = calendar;
        this.operationLog = operationLog;
        this.bluetooth = bluetooth;
        this.others = others;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserMes() {
        return this.userMes;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBluetooth() {
        return this.bluetooth;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOthers() {
        return this.others;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationMes() {
        return this.locationMes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMicrophone() {
        return this.microphone;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCamera() {
        return this.camera;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEquipmentMes() {
        return this.equipmentMes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAddressBook() {
        return this.addressBook;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhotoAlbum() {
        return this.photoAlbum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCalendar() {
        return this.calendar;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOperationLog() {
        return this.operationLog;
    }

    public final UserMessageType copy(String userMes, String locationMes, String microphone, String camera, String equipmentMes, String addressBook, String photoAlbum, String calendar, String operationLog, String bluetooth, String others) {
        Intrinsics.checkParameterIsNotNull(userMes, "userMes");
        Intrinsics.checkParameterIsNotNull(locationMes, "locationMes");
        Intrinsics.checkParameterIsNotNull(microphone, "microphone");
        Intrinsics.checkParameterIsNotNull(camera, "camera");
        Intrinsics.checkParameterIsNotNull(equipmentMes, "equipmentMes");
        Intrinsics.checkParameterIsNotNull(addressBook, "addressBook");
        Intrinsics.checkParameterIsNotNull(photoAlbum, "photoAlbum");
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        Intrinsics.checkParameterIsNotNull(operationLog, "operationLog");
        Intrinsics.checkParameterIsNotNull(bluetooth, "bluetooth");
        Intrinsics.checkParameterIsNotNull(others, "others");
        return new UserMessageType(userMes, locationMes, microphone, camera, equipmentMes, addressBook, photoAlbum, calendar, operationLog, bluetooth, others);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserMessageType)) {
            return false;
        }
        UserMessageType userMessageType = (UserMessageType) other;
        return Intrinsics.areEqual(this.userMes, userMessageType.userMes) && Intrinsics.areEqual(this.locationMes, userMessageType.locationMes) && Intrinsics.areEqual(this.microphone, userMessageType.microphone) && Intrinsics.areEqual(this.camera, userMessageType.camera) && Intrinsics.areEqual(this.equipmentMes, userMessageType.equipmentMes) && Intrinsics.areEqual(this.addressBook, userMessageType.addressBook) && Intrinsics.areEqual(this.photoAlbum, userMessageType.photoAlbum) && Intrinsics.areEqual(this.calendar, userMessageType.calendar) && Intrinsics.areEqual(this.operationLog, userMessageType.operationLog) && Intrinsics.areEqual(this.bluetooth, userMessageType.bluetooth) && Intrinsics.areEqual(this.others, userMessageType.others);
    }

    public final String getAddressBook() {
        return this.addressBook;
    }

    public final String getBluetooth() {
        return this.bluetooth;
    }

    public final String getCalendar() {
        return this.calendar;
    }

    public final String getCamera() {
        return this.camera;
    }

    public final String getEquipmentMes() {
        return this.equipmentMes;
    }

    public final String getLocationMes() {
        return this.locationMes;
    }

    public final String getMicrophone() {
        return this.microphone;
    }

    public final String getOperationLog() {
        return this.operationLog;
    }

    public final String getOthers() {
        return this.others;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String getPermissionDesc(String type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        switch (type.hashCode()) {
            case -1377816323:
                if (type.equals(ADDRESS_BOOK)) {
                    return this.addressBook;
                }
                return null;
            case -1367751899:
                if (type.equals(CAMERA)) {
                    return this.camera;
                }
                return null;
            case -535535779:
                if (type.equals(PHOTO_ALBUM)) {
                    return this.photoAlbum;
                }
                return null;
            case -489441939:
                if (type.equals(EQUIPMENT_MES)) {
                    return this.equipmentMes;
                }
                return null;
            case -274134947:
                if (type.equals(OPERATION_LOG)) {
                    return this.operationLog;
                }
                return null;
            case -178324674:
                if (type.equals(CALENDAR)) {
                    return this.calendar;
                }
                return null;
            case -147150320:
                if (type.equals(USER_MES)) {
                    return this.userMes;
                }
                return null;
            case 552302054:
                if (type.equals(LOCATION_MES)) {
                    return this.locationMes;
                }
                return null;
            case 1370921258:
                if (type.equals(MICROPHONE)) {
                    return this.microphone;
                }
                return null;
            case 1968882350:
                if (type.equals(BLUETOOTH)) {
                    return this.bluetooth;
                }
                return null;
            default:
                return null;
        }
    }

    public final String getPhotoAlbum() {
        return this.photoAlbum;
    }

    public final String getUserMes() {
        return this.userMes;
    }

    public int hashCode() {
        String str = this.userMes;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.locationMes;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.microphone;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.camera;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.equipmentMes;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.addressBook;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.photoAlbum;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.calendar;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.operationLog;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.bluetooth;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.others;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "UserMessageType(userMes=" + this.userMes + ", locationMes=" + this.locationMes + ", microphone=" + this.microphone + ", camera=" + this.camera + ", equipmentMes=" + this.equipmentMes + ", addressBook=" + this.addressBook + ", photoAlbum=" + this.photoAlbum + ", calendar=" + this.calendar + ", operationLog=" + this.operationLog + ", bluetooth=" + this.bluetooth + ", others=" + this.others + ")";
    }
}
