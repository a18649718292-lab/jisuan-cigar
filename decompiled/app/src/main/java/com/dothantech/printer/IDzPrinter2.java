package com.dothantech.printer;

import android.content.Intent;
import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface IDzPrinter2 extends IDzPrinter {

    public interface IDzPrinterCallback2 extends IDzPrinter.IDzPrinterCallback {
        void onBondProgress(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.GeneralProgress generalProgress);

        void onPrinterManuInfoChanged(IDzPrinter.PrinterAddress printerAddress, com.dothantech.data.k kVar);

        void onPrinterParamChanged(IDzPrinter.PrinterAddress printerAddress, PrinterParam printerParam, PrinterParam printerParam2);

        void onSendDataProgress$6a46bbdb(com.dothantech.common.aa aaVar, IDzPrinter.GeneralProgress generalProgress);

        void onSetParamProgress(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.GeneralProgress generalProgress);
    }

    public interface PrinterParamName extends IDzPrinter.PrintParamName {
        public static final String AUTO_POWEROFF = "AUTO_POWEROFF";
        public static final String LANGUAGE = "LANGUAGE";
        public static final String MOTOR_MODE = "MOTOR_MODE";
    }

    boolean bond(String str);

    com.dothantech.b.b.a getPrinterCapability();

    com.dothantech.data.k getPrinterManuInfo();

    PrinterParam getPrinterParam();

    boolean onNfcDiscovery(Intent intent);

    boolean refreshPrinterParam();

    boolean sendDataPackage(com.dothantech.data.i.a aVar);

    boolean sendDataPackage(com.dothantech.data.i.a aVar, IDzPrinter.IActionCallback iActionCallback);

    boolean setPrinterParam(Bundle bundle);

    boolean setPrinterParam(Bundle bundle, IDzPrinter.IActionCallback iActionCallback);

    boolean startDeviceDiscovery(IDzPrinter.AddressType addressType);

    boolean startDeviceDiscovery(IDzPrinter.AddressType addressType, IDzPrinter.IActionCallback iActionCallback);

    public static class PrinterParam implements Cloneable {
        public int attributeFlags;
        public boolean autoOutPage;
        public int autoPowerOffMins;
        public int batteryCount;
        public double batteryVoltage;
        public String batteryVoltageCount;
        public boolean canSetGenFlags;
        public int chargeStatus;
        public int darknessCount;
        public int darknessMinSuggested;
        public String devIntName;
        public int deviceAddrType;
        public String deviceAddress;
        public String deviceName;
        public int deviceType;
        public String deviceVersion;
        public int gapLength;
        public int gapType;
        public int hardwareFlags;
        public String heapHead;
        public int heapMinUnused;
        public String heapTail;
        public int heapUnused;
        public boolean isConnectedAdapter;
        public int language;
        public String manuShipTime;
        public String manufacturer;
        public int maxStack;
        public String mcuId;
        public int motorMode;
        public int nullLines;
        public boolean openHintVoice;
        public int paperWidth;
        public int peripheralFlags;
        public int printDarkness;
        public int printDarknessLevel;
        public int printLines;
        public int printPages;
        public int printSpeed;
        public int printSpeedLevel;
        public int printerDPI;
        public double printerHeadTem;
        public int printerLocateArea;
        public int printerStatus;
        public int printerWidth;
        public int receiverPhy;
        public String seriesName;
        public int softwareFlags;
        public String softwareVersion;
        public int speedCount;
        public String stackHead;
        public String stackTail;
        public int[] supportedGapTypes;
        public int[] supportedLanguages;
        public int[] supportedMotorModes;
        public int transmitPhy;
        public int upgradeCRC;
        public int workLines;

        public static int getAddressGroup(int i) {
            int i2 = i & 240;
            return i2 == 240 ? i : i2;
        }

        public PrinterParam(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int[] iArr, int[] iArr2, int[] iArr3, String str5, String str6, String str7, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
            this.deviceType = i;
            this.deviceName = str;
            this.deviceVersion = str2;
            this.softwareVersion = str3;
            this.deviceAddress = str4;
            this.deviceAddrType = i2;
            this.printerDPI = i3;
            this.printerWidth = i4;
            this.printDarkness = i5;
            this.printDarknessLevel = i6;
            this.darknessCount = i7;
            this.darknessMinSuggested = i8;
            this.printSpeed = i9;
            this.printSpeedLevel = i10;
            this.speedCount = i11;
            this.gapType = i12;
            this.gapLength = i13;
            this.motorMode = i14;
            this.autoPowerOffMins = i15;
            this.language = i16;
            setSupportedGapTypes(iArr);
            setSupportedMotorModes(iArr2);
            setSupportedLanguages(iArr3);
            this.manufacturer = str5;
            this.seriesName = str6;
            this.devIntName = str7;
            this.peripheralFlags = i17;
            this.hardwareFlags = i18;
            this.softwareFlags = i19;
            this.attributeFlags = i20;
            this.upgradeCRC = i21;
            this.transmitPhy = i22;
            this.receiverPhy = i23;
        }

        public void setSupportedGapTypes(int[] iArr) {
            if (iArr != null && iArr.length > 0) {
                int[] iArr2 = new int[iArr.length];
                this.supportedGapTypes = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                return;
            }
            this.supportedGapTypes = new int[0];
        }

        public void setSupportedMotorModes(int[] iArr) {
            if (iArr != null && iArr.length > 0) {
                int[] iArr2 = new int[iArr.length];
                this.supportedMotorModes = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                return;
            }
            this.supportedMotorModes = new int[0];
        }

        public void setSupportedLanguages(int[] iArr) {
            if (iArr != null && iArr.length > 0) {
                int[] iArr2 = new int[iArr.length];
                this.supportedLanguages = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                return;
            }
            this.supportedLanguages = new int[0];
        }

        public IDzPrinter.AddressType getAddressType() {
            return IDzPrinter.AddressType.valueOf(this.deviceAddrType);
        }

        public String toString() {
            return "PrinterParam [deviceType=" + this.deviceType + ", deviceName=" + this.deviceName + ", deviceVersion=" + this.deviceVersion + ", softwareVersion=" + this.softwareVersion + ", deviceAddress=" + this.deviceAddress + ", deviceAddrType=" + com.dothantech.common.u.a(this.deviceAddrType, true, com.dothantech.common.f.a.c) + ", printerDPI=" + this.printerDPI + ", printerWidth=" + this.printerWidth + ", printDarkness=" + this.printDarkness + ", printDarknessLevel=" + this.printDarknessLevel + ", darknessCount=" + this.darknessCount + ", darknessMinSuggested=" + this.darknessMinSuggested + ", printSpeed=" + this.printSpeed + ", printSpeedLevel=" + this.printSpeedLevel + ", speedCount=" + this.speedCount + ", gapType=" + this.gapType + ", gapLength=" + this.gapLength + ", motorMode=" + this.motorMode + ", autoPowerOffMins=" + this.autoPowerOffMins + ", language=" + this.language + ", supportedGapTypes=" + Arrays.toString(this.supportedGapTypes) + ", supportedMotorModes=" + Arrays.toString(this.supportedMotorModes) + ", supportedLanguages=" + Arrays.toString(this.supportedLanguages) + ", manufacturer=" + this.manufacturer + ", seriesName = " + this.seriesName + ", devIntName = " + this.devIntName + ", peripheralFlags = " + com.dothantech.common.u.a(this.peripheralFlags) + ", hardwareFlags = " + com.dothantech.common.u.a(this.hardwareFlags) + ", softwareFlags = " + com.dothantech.common.u.a(this.softwareFlags) + ", attributeFlags = " + com.dothantech.common.u.a(this.attributeFlags) + ", upgradeCRC = " + com.dothantech.common.u.a(this.upgradeCRC) + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            try {
                PrinterParam printerParam = (PrinterParam) obj;
                return this.deviceType == printerParam.deviceType && com.dothantech.common.ab.a((CharSequence) this.deviceName, (CharSequence) printerParam.deviceName) && com.dothantech.common.ab.a((CharSequence) this.deviceVersion, (CharSequence) printerParam.deviceVersion) && com.dothantech.common.ab.a((CharSequence) this.softwareVersion, (CharSequence) printerParam.softwareVersion) && com.dothantech.common.ab.a((CharSequence) this.deviceAddress, (CharSequence) printerParam.deviceAddress) && this.deviceAddrType == printerParam.deviceAddrType && this.printerDPI == printerParam.printerDPI && this.printerWidth == printerParam.printerWidth && this.paperWidth == printerParam.paperWidth && this.printerLocateArea == printerParam.printerLocateArea && this.printDarkness == printerParam.printDarkness && this.printDarknessLevel == printerParam.printDarknessLevel && this.darknessCount == printerParam.darknessCount && this.darknessMinSuggested == printerParam.darknessMinSuggested && this.printSpeed == printerParam.printSpeed && this.printSpeedLevel == printerParam.printSpeedLevel && this.speedCount == printerParam.speedCount && this.gapType == printerParam.gapType && this.gapLength == printerParam.gapLength && this.motorMode == printerParam.motorMode && this.autoPowerOffMins == printerParam.autoPowerOffMins && this.language == printerParam.language && Arrays.equals(this.supportedGapTypes, printerParam.supportedGapTypes) && Arrays.equals(this.supportedMotorModes, printerParam.supportedMotorModes) && Arrays.equals(this.supportedLanguages, printerParam.supportedLanguages) && com.dothantech.common.ab.a((CharSequence) this.manufacturer, (CharSequence) printerParam.manufacturer) && com.dothantech.common.ab.a((CharSequence) this.seriesName, (CharSequence) printerParam.seriesName) && com.dothantech.common.ab.a((CharSequence) this.devIntName, (CharSequence) printerParam.devIntName) && this.peripheralFlags == printerParam.peripheralFlags && this.hardwareFlags == printerParam.hardwareFlags && this.softwareFlags == printerParam.softwareFlags && this.attributeFlags == printerParam.attributeFlags && this.upgradeCRC == printerParam.upgradeCRC && this.openHintVoice == printerParam.openHintVoice && this.autoOutPage == printerParam.autoOutPage && this.canSetGenFlags == printerParam.canSetGenFlags && this.printerHeadTem == printerParam.printerHeadTem && this.batteryVoltage == printerParam.batteryVoltage && com.dothantech.common.ab.a((CharSequence) this.manuShipTime, (CharSequence) printerParam.manuShipTime) && com.dothantech.common.ab.a((CharSequence) this.mcuId, (CharSequence) printerParam.mcuId) && com.dothantech.common.ab.a((CharSequence) this.stackHead, (CharSequence) printerParam.stackHead) && com.dothantech.common.ab.a((CharSequence) this.stackTail, (CharSequence) printerParam.stackTail) && com.dothantech.common.ab.a((CharSequence) this.heapHead, (CharSequence) printerParam.heapHead) && com.dothantech.common.ab.a((CharSequence) this.heapTail, (CharSequence) printerParam.heapTail) && this.maxStack == printerParam.maxStack && this.heapUnused == printerParam.heapUnused && this.heapMinUnused == printerParam.heapMinUnused && com.dothantech.common.ab.a((CharSequence) this.batteryVoltageCount, (CharSequence) printerParam.batteryVoltageCount) && this.workLines == printerParam.workLines && this.printLines == printerParam.printLines && this.nullLines == printerParam.nullLines && this.printPages == printerParam.printPages && this.chargeStatus == printerParam.chargeStatus && this.printerStatus == printerParam.printerStatus && this.batteryCount == printerParam.batteryCount;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public PrinterParam m206clone() {
            try {
                return (PrinterParam) super.clone();
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class DiscoveriedPrinter extends IDzPrinter.PrinterAddress {
        public final IDzPrinter.AddressType discoveriedType;
        public final Integer rssi;

        public DiscoveriedPrinter(String str, String str2, IDzPrinter.AddressType addressType, IDzPrinter.AddressType addressType2, Integer num) {
            super(str, str2, addressType);
            this.discoveriedType = addressType2;
            this.rssi = num;
        }

        public DiscoveriedPrinter(IDzPrinter.PrinterAddress printerAddress) {
            this(printerAddress, printerAddress.addressType, null);
        }

        public DiscoveriedPrinter(DiscoveriedPrinter discoveriedPrinter) {
            super(discoveriedPrinter.shownName, discoveriedPrinter.macAddress, discoveriedPrinter.addressType);
            this.discoveriedType = discoveriedPrinter.discoveriedType;
            this.rssi = discoveriedPrinter.rssi;
        }

        public DiscoveriedPrinter(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.AddressType addressType, Integer num) {
            super(printerAddress.shownName, printerAddress.macAddress, printerAddress.addressType);
            this.discoveriedType = addressType;
            this.rssi = num;
        }

        public DiscoveriedPrinter(DiscoveriedPrinter discoveriedPrinter, IDzPrinter.AddressType addressType) {
            super(discoveriedPrinter.shownName, discoveriedPrinter.macAddress, addressType);
            this.discoveriedType = discoveriedPrinter.discoveriedType;
            this.rssi = discoveriedPrinter.rssi;
        }

        public DiscoveriedPrinter(DiscoveriedPrinter discoveriedPrinter, Integer num) {
            super(discoveriedPrinter.shownName, discoveriedPrinter.macAddress, discoveriedPrinter.addressType);
            this.discoveriedType = discoveriedPrinter.discoveriedType;
            this.rssi = num;
        }

        public int getShownRssiLevel() {
            return getShownRssiLevel(this.rssi);
        }

        public static int getShownRssiLevel(Integer num) {
            if (num == null || num.intValue() >= 0 || num.intValue() < -125) {
                return -1;
            }
            if (num.intValue() < -110) {
                return 0;
            }
            if (num.intValue() < -95) {
                return 1;
            }
            if (num.intValue() < -80) {
                return 2;
            }
            if (num.intValue() < -65) {
                return 3;
            }
            return num.intValue() < -50 ? 4 : 5;
        }

        public int getRssiLevel() {
            return getRssiLevel(this.rssi);
        }

        public static int getRssiLevel(Integer num) {
            if (num == null) {
                return -1;
            }
            if (num.intValue() > 0 || num.intValue() < -90) {
                return 0;
            }
            if (num.intValue() < -75) {
                return 1;
            }
            return num.intValue() < -60 ? 2 : 3;
        }

        @Override // com.dothantech.printer.IDzPrinter.PrinterAddress
        public String toString() {
            return "PrinterAddress [shownName=" + this.shownName + ", macAddress=" + this.macAddress + ", addressType=" + this.addressType + ", rssi=" + this.rssi + "]";
        }

        @Override // com.dothantech.printer.IDzPrinter.PrinterAddress
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !super.equals(obj)) {
                return false;
            }
            try {
                if (!(obj instanceof DiscoveriedPrinter)) {
                    return (obj instanceof IDzPrinter.PrinterAddress) || (obj instanceof String);
                }
                DiscoveriedPrinter discoveriedPrinter = (DiscoveriedPrinter) obj;
                if (this.discoveriedType != discoveriedPrinter.discoveriedType) {
                    return false;
                }
                Integer num = this.rssi;
                if (num == null) {
                    return discoveriedPrinter.rssi == null;
                }
                Integer num2 = discoveriedPrinter.rssi;
                if (num2 == null) {
                    return false;
                }
                return num.equals(num2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public boolean equals(DiscoveriedPrinter discoveriedPrinter, boolean z) {
            if (z) {
                return super.equals(discoveriedPrinter) && getShownRssiLevel() == discoveriedPrinter.getShownRssiLevel();
            }
            return equals(discoveriedPrinter);
        }
    }
}
