package com.dothantech.printer;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.usb.UsbDevice;
import android.nfc.NdefMessage;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public interface IDzPrinter {

    public enum GeneralProgress {
        Start,
        Success,
        Success2,
        Failed,
        Cancelled,
        Timeout,
        Info
    }

    public interface IActionCallback {
        void onProgress(GeneralProgress generalProgress, Object obj);
    }

    public interface IActionWithResponseCallback extends IActionCallback {
        void onResponse(byte[] bArr);
    }

    public interface IDzPrinterCallback {
        void onPrintProgress(PrinterAddress printerAddress, PrintData printData, PrintProgress printProgress, Object obj);

        void onPrinterDiscovery(PrinterAddress printerAddress, Object obj);

        void onProgressInfo(ProgressInfo progressInfo, Object obj);

        void onStateChange(PrinterAddress printerAddress, PrinterState printerState);
    }

    public enum PrintFailReason {
        OK,
        IsPrinting,
        IsRotating,
        Cancelled,
        EnvNotReady,
        VolTooLow,
        VolTooHigh,
        TphNotFound,
        TphTooHot,
        CoverOpened,
        No_Paper,
        TphOpened,
        No_Ribbon,
        Unmatched_Ribbon,
        TphTooCold,
        Usedup_Ribbon,
        Usedup_Ribbon2,
        No_Label,
        Unmatched_Label,
        Usedup_Label,
        No_Ribbon2,
        Unmatched_Ribbon2,
        LabelCanOpend,
        Disconnected,
        Timeout,
        Other
    }

    public interface PrintParamName {
        public static final String ANTI_COLOR = "ANTI_COLOR";
        public static final String BOTTOM_MARGIN_01MM = "BOTTOM_MARGIN_01MM";
        public static final String BOTTOM_MARGIN_PX = "BOTTOM_MARGIN_PX";
        public static final String GAP_LENGTH = "GAP_LENGTH_01MM";
        public static final String GAP_LENGTH_01MM = "GAP_LENGTH_01MM";
        public static final String GAP_LENGTH_PX = "GAP_LENGTH_PX";
        public static final String GAP_TYPE = "GAP_TYPE";
        public static final String HORIZONTAL_OFFSET_01MM = "HORIZONTAL_OFFSET_01MM";
        public static final String HORIZONTAL_OFFSET_PX = "HORIZONTAL_OFFSET_PX";
        public static final String HOR_FLIP = "HOR_FLIP";
        public static final String IMAGE_THRESHOLD = "IMAGE_THRESHOLD";
        public static final String LEFT_MARGIN_01MM = "LEFT_MARGIN_01MM";
        public static final String LEFT_MARGIN_PX = "LEFT_MARGIN_PX";
        public static final String PAGE_KEY = "PAGE_KEY";
        public static final String PRINT_ALIGNMENT = "PRINT_ALIGNMENT";
        public static final String PRINT_BLE = "PRINT_BLE";
        public static final String PRINT_COPIES = "PRINT_COPIES";
        public static final String PRINT_CT = "PRINT_CT";
        public static final String PRINT_DARKNESS = "PRINT_DENSITY";
        public static final String PRINT_DENSITY = "PRINT_DENSITY";
        public static final String PRINT_DIRECTION = "PRINT_DIRECTION";
        public static final String PRINT_DPI = "PRINT_DPI";
        public static final String PRINT_SEPARATE_LINE = "PRINT_SEPARATE_LINE";
        public static final String PRINT_SPEED = "PRINT_SPEED";
        public static final String RIGHT_MARGIN_01MM = "RIGHT_MARGIN_01MM";
        public static final String RIGHT_MARGIN_PX = "RIGHT_MARGIN_PX";
        public static final String SUPPORT_PAGE_KEY = "SUPPORT_PAGE_KEY";
        public static final String TOP_MARGIN_01MM = "TOP_MARGIN_01MM";
        public static final String TOP_MARGIN_PX = "TOP_MARGIN_PX";
        public static final String VERTICAL_OFFSET_01MM = "VERTICAL_OFFSET_01MM";
        public static final String VERTICAL_OFFSET_PX = "VERTICAL_OFFSET_PX";
    }

    public interface PrintParamValue {
        public static final int DEFAULT_PRINT_DARKNESS = 5;
        public static final int DEFAULT_PRINT_SPEED = 2;
        public static final int GAP_BLACK = 3;
        public static final int GAP_GAP = 2;
        public static final int GAP_HOLE = 1;
        public static final int GAP_NONE = 0;
        public static final int MAX_PRINT_DARKNESS = 14;
        public static final int MAX_PRINT_SPEED = 4;
        public static final int MIN_PRINT_DARKNESS = 0;
        public static final int MIN_PRINT_SPEED = 0;
        public static final int PRINT_ALIGNMENT_CENTER = 512;
        public static final int PRINT_ALIGNMENT_LEFT = 1024;
        public static final int PRINT_ALIGNMENT_RIGHT = 0;
    }

    public enum PrintProgress {
        Connected,
        StartCopy,
        DataEnded,
        Success,
        Failed
    }

    public enum ProgressInfo {
        AdapterEnabling,
        AdapterEnabled,
        AdapterDisabled,
        DeviceBonding,
        DeviceBonded,
        DeviceUnbonded,
        DeviceLocateWrong
    }

    void cancel();

    void cancel(int i);

    boolean command(byte[] bArr);

    boolean command(byte[] bArr, IActionCallback iActionCallback);

    boolean connect(BluetoothDevice bluetoothDevice);

    boolean connect(BluetoothDevice bluetoothDevice, IActionCallback iActionCallback);

    boolean connect(PrinterAddress printerAddress);

    boolean connect(PrinterAddress printerAddress, IActionCallback iActionCallback);

    boolean connect(String str);

    boolean connect(String str, IActionCallback iActionCallback);

    boolean connectSync(PrinterAddress printerAddress);

    boolean connectSync(String str);

    void disconnect();

    boolean discovery();

    boolean discovery(AddressType addressType);

    boolean discovery(AddressType addressType, IActionCallback iActionCallback);

    boolean discovery(IActionCallback iActionCallback);

    int generatePageKey();

    List<PrinterAddress> getDiscoveriedPrinterAddresses();

    PrinterInfo getPrinterInfo();

    PrinterState getPrinterState();

    boolean init(Context context, IDzPrinterCallback iDzPrinterCallback);

    boolean print(Bitmap bitmap, Bundle bundle);

    boolean print(Bitmap bitmap, Bundle bundle, IActionCallback iActionCallback);

    boolean print(aa aaVar, Bundle bundle);

    boolean print(aa aaVar, Bundle bundle, IActionCallback iActionCallback);

    boolean print(z zVar, Bundle bundle);

    boolean print(z zVar, Bundle bundle, IActionCallback iActionCallback);

    void quit();

    boolean reconnect();

    boolean reconnect(IActionCallback iActionCallback);

    boolean reconnectSync();

    void setPrinterConfigParams(Bundle bundle);

    boolean upgrade(String str);

    boolean upgrade(String str, IActionCallback iActionCallback);

    boolean waitPrinterState(PrinterState printerState, long j);

    public static class Factory {
        public static IDzPrinter getInstance() {
            return DzPrinter.getInstance();
        }

        public static IDzPrinter getInstance(Bundle bundle) {
            return DzPrinter.a(bundle);
        }

        public static boolean isPrinterSupported(BluetoothDevice bluetoothDevice) {
            return com.dothantech.b.b.a(bluetoothDevice, (String) null);
        }

        public static boolean isPrinterSupported(String str) {
            return com.dothantech.b.b.a(str, (String) null);
        }

        public static boolean isPrinterSupported(BluetoothDevice bluetoothDevice, String str) {
            return com.dothantech.b.b.a(bluetoothDevice, str);
        }

        public static boolean isPrinterSupported(String str, String str2) {
            return com.dothantech.b.b.a(str, str2);
        }

        public static PrinterAddress getFirstPrinter() {
            return getFirstPrinter(null);
        }

        public static PrinterAddress getFirstPrinter(String str) {
            List<PrinterAddress> listA = com.dothantech.b.b.a(str, 0);
            if (!listA.isEmpty()) {
                return listA.get(0);
            }
            List<PrinterAddress> listA2 = com.dothantech.b.b.a(str, 2);
            if (listA2.isEmpty()) {
                return null;
            }
            return listA2.get(0);
        }

        public static List<PrinterAddress> getAllPrinters() {
            return getAllPrinters(null);
        }

        public static List<PrinterAddress> getAllPrinters(String str) {
            return com.dothantech.b.b.a(str, 2);
        }

        public static boolean hasUsbPrinter() {
            return hasUsbPrinter(null);
        }

        public static boolean hasUsbPrinter(String str) {
            return com.dothantech.common.a.g() && DzPrinter.b().b(str, true) != null;
        }

        public static PrinterAddress getUsbPrinter() {
            return getUsbPrinter(null);
        }

        public static PrinterAddress getUsbPrinter(String str) {
            UsbDevice usbDeviceB;
            if (com.dothantech.common.a.g() && (usbDeviceB = DzPrinter.b().b(str, true)) != null) {
                return new PrinterAddress(usbDeviceB);
            }
            return null;
        }

        public static void enableAutoDisconnect(boolean z) {
            DzPrinter.a(z);
        }

        public static int generatePageKey() {
            return getInstance().generatePageKey();
        }

        public static boolean setPrintPageGapType(int i) {
            return getInstance().command(new com.dothantech.data.f((byte) 66, (byte) i).e());
        }

        public static boolean setPrintPageGapLength(int i) {
            byte[] bArrE;
            if (i > 16383) {
                int iMin = Math.min(i, 4194303);
                bArrE = new com.dothantech.data.f((byte) 69, new byte[]{(byte) ((iMin >>> 16) | 192), (byte) (iMin >>> 8), (byte) iMin}).e();
            } else {
                bArrE = new com.dothantech.data.f((byte) 69, (short) i, true).e();
            }
            return getInstance().command(bArrE);
        }

        public static boolean setPrintDarkness(int i) {
            return getInstance().command(new com.dothantech.data.f((byte) 67, (byte) i).e());
        }

        public static boolean setPrintSpeed(int i) {
            return getInstance().command(new com.dothantech.data.f((byte) 68, (byte) i).e());
        }
    }

    public enum AddressType implements com.dothantech.common.q.a {
        SPP(16),
        BLE(20),
        DUAL(31),
        WiFi(240),
        USB(248);

        private final int mValue;

        AddressType(int i) {
            this.mValue = i;
        }

        @Override // com.dothantech.common.q.a
        public final int value() {
            return this.mValue;
        }

        public static int value(AddressType addressType) {
            if (addressType == null) {
                return 0;
            }
            return addressType.value();
        }

        public static AddressType valueOf(byte b) {
            return valueOf(b & UByte.MAX_VALUE);
        }

        public static AddressType valueOf(int i) {
            if (i >= 240) {
                if (i < 248) {
                    return WiFi;
                }
                if (i == 248) {
                    return USB;
                }
            }
            int i2 = i & 15;
            if (i2 == 4) {
                return BLE;
            }
            if (i2 == 15) {
                return DUAL;
            }
            return SPP;
        }

        public static boolean isBluetooth(AddressType addressType) {
            if (addressType == null) {
                return false;
            }
            int i = AnonymousClass1.$SwitchMap$com$dothantech$printer$IDzPrinter$AddressType[addressType.ordinal()];
            return i == 1 || i == 2 || i == 3;
        }

        public static boolean isWiFi(AddressType addressType) {
            return addressType != null && addressType == WiFi;
        }

        public static boolean isUSB(AddressType addressType) {
            return addressType != null && addressType == USB;
        }
    }

    /* JADX INFO: renamed from: com.dothantech.printer.IDzPrinter$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dothantech$printer$IDzPrinter$AddressType;

        static {
            int[] iArr = new int[AddressType.values().length];
            $SwitchMap$com$dothantech$printer$IDzPrinter$AddressType = iArr;
            try {
                iArr[AddressType.SPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dothantech$printer$IDzPrinter$AddressType[AddressType.BLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dothantech$printer$IDzPrinter$AddressType[AddressType.DUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum PrinterState {
        Connecting(1),
        Connected(2),
        Connected2(2),
        Printing(2),
        Working(2),
        Disconnected(0);

        private final int mGroup;

        PrinterState(int i) {
            this.mGroup = i;
        }

        public final int group() {
            return this.mGroup;
        }

        public static PrinterState valuesOfOrdinal(int i) {
            PrinterState[] printerStateArrValues;
            if (i >= 0 && (printerStateArrValues = values()) != null && i < printerStateArrValues.length) {
                return printerStateArrValues[i];
            }
            return null;
        }
    }

    public static class PrinterAddress implements Cloneable {
        public static PrinterAddress USB = new PrinterAddress("USB Label Printer", "/dev/usb", AddressType.USB);
        public final AddressType addressType;
        public final String macAddress;
        public final String shownName;

        public PrinterAddress(PrinterAddress printerAddress) {
            this(printerAddress.shownName, printerAddress.macAddress, printerAddress.addressType);
        }

        public PrinterAddress(String str, AddressType addressType) {
            this(null, str, addressType);
        }

        public PrinterAddress(PrinterAddress printerAddress, String str) {
            this(printerAddress.shownName, str, printerAddress.addressType);
        }

        public PrinterAddress(String str, String str2, AddressType addressType) {
            this.macAddress = str2;
            this.addressType = addressType;
            this.shownName = str;
        }

        public PrinterAddress(UsbDevice usbDevice) {
            this.macAddress = com.dothantech.g.c.d(usbDevice);
            this.addressType = AddressType.USB;
            this.shownName = USB.shownName;
        }

        public PrinterAddress(UsbDevice usbDevice, String str) {
            this.macAddress = com.dothantech.g.c.d(usbDevice);
            this.addressType = AddressType.USB;
            this.shownName = TextUtils.isEmpty(str) ? usbDevice.getProductName() : str;
        }

        public static boolean isBluetooth(PrinterAddress printerAddress) {
            if (printerAddress == null) {
                return false;
            }
            return AddressType.isBluetooth(printerAddress.addressType);
        }

        public static boolean isWiFi(PrinterAddress printerAddress) {
            if (printerAddress == null) {
                return false;
            }
            return AddressType.isWiFi(printerAddress.addressType);
        }

        public static boolean isUSB(PrinterAddress printerAddress) {
            if (printerAddress == null) {
                return false;
            }
            return AddressType.isUSB(printerAddress.addressType);
        }

        public boolean isValid() {
            return !TextUtils.isEmpty(this.macAddress);
        }

        public String key() {
            return com.dothantech.common.ab.e(this.shownName);
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public PrinterAddress m204clone() {
            try {
                return (PrinterAddress) super.clone();
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
                return null;
            }
        }

        public String toString() {
            return "PrinterAddress [shownName=" + this.shownName + ", macAddress=" + this.macAddress + ", addressType=" + this.addressType + "]";
        }

        public boolean equals(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.equalsIgnoreCase(this.macAddress);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            try {
                if (obj instanceof PrinterAddress) {
                    PrinterAddress printerAddress = (PrinterAddress) obj;
                    if (this.addressType != printerAddress.addressType) {
                        return false;
                    }
                    return equals(printerAddress.macAddress);
                }
                if (obj instanceof String) {
                    return equals((String) obj);
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static class PrintData {
        public final int pageKey;
        public final int printCopy;
        public final Object printObj;
        public final Bundle printParam;

        public PrintData(Object obj, Bundle bundle) {
            this.printObj = obj;
            this.printParam = bundle;
            this.printCopy = 0;
            this.pageKey = 0;
        }

        public PrintData(Object obj, Bundle bundle, int i, int i2) {
            this.printObj = obj;
            this.printParam = bundle;
            this.printCopy = i;
            this.pageKey = i2;
        }

        public PrintData cloneWith(int i, int i2) {
            return new PrintData(this.printObj, this.printParam, i, i2);
        }

        public String toString() {
            return "PrintData [printObj=" + this.printObj + ", printCopy=" + this.printCopy + ", pageKey=" + this.pageKey + "]";
        }
    }

    public static class PrinterInfo implements Cloneable {
        public final String devIntName;
        public final int deviceAddrType;
        public final String deviceAddress;
        public final int deviceDPI;
        public final String deviceName;
        public final int deviceType;
        public final String deviceVersion;
        public final int deviceWidth;
        public final int hardwareFlags;
        public final String manufacturer;
        public final String mcuId;
        public final int peripheralFlags;
        public final String seriesName;
        public final int softwareFlags;
        public final String softwareVersion;

        protected PrinterInfo(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, String str5, String str6, String str7, int i5, int i6, int i7, String str8) {
            this.deviceType = i;
            this.deviceName = str;
            this.deviceVersion = str2;
            this.softwareVersion = str3;
            this.deviceAddress = str4;
            this.deviceAddrType = i2;
            this.deviceDPI = i3;
            this.deviceWidth = i4;
            this.manufacturer = str5;
            this.seriesName = str6;
            this.devIntName = str7;
            this.peripheralFlags = i5;
            this.hardwareFlags = i6;
            this.softwareFlags = i7;
            this.mcuId = str8;
        }

        public AddressType getAddressType() {
            return AddressType.valueOf(this.deviceAddrType);
        }

        public PrinterAddress getPrinterAddress() {
            return new PrinterAddress(this.deviceName, this.deviceAddress, AddressType.valueOf(this.deviceAddrType));
        }

        public static PrinterInfo valueOf(Intent intent) {
            Parcelable[] parcelableArrayExtra;
            Parcelable parcelable;
            byte[] payload;
            if (intent != null && (parcelableArrayExtra = intent.getParcelableArrayExtra("android.nfc.extra.NDEF_MESSAGES")) != null && parcelableArrayExtra.length > 0 && (parcelable = parcelableArrayExtra[0]) != null && (payload = ((NdefMessage) parcelable).getRecords()[0].getPayload()) != null && payload[0] == -86 && payload[payload.length - 1] == -69 && payload.length >= 9 && (payload[1] & UByte.MAX_VALUE) == payload.length - 3 && payload.length > 25) {
                return new PrinterInfo(payload[10] & UByte.MAX_VALUE, com.dothantech.common.ab.a(payload, 24, payload.length - 1), null, null, String.format("%02X:%02X:%02X:%02X:%02X:%02X", Integer.valueOf(payload[7] & UByte.MAX_VALUE), Integer.valueOf(payload[6] & UByte.MAX_VALUE), Integer.valueOf(payload[5] & UByte.MAX_VALUE), Integer.valueOf(payload[4] & UByte.MAX_VALUE), Integer.valueOf(payload[3] & UByte.MAX_VALUE), Integer.valueOf(payload[2] & UByte.MAX_VALUE)), payload[15] & UByte.MAX_VALUE, com.dothantech.common.u.a(payload[11], payload[12]), com.dothantech.common.u.a(payload[13], payload[14]), null, null, null, 0, 0, 0, null);
            }
            return null;
        }

        public String toString() {
            return "PrinterNfcInfo [deviceType=" + this.deviceType + ", deviceName=" + this.deviceName + ", deviceVersion=" + this.deviceVersion + ", softwareVersion=" + this.softwareVersion + ", deviceAddress=" + this.deviceAddress + ", deviceAddrType=" + this.deviceAddrType + ", deviceDPI=" + this.deviceDPI + ", deviceWidth=" + this.deviceWidth + ", manufacturer=" + this.manufacturer + ", seriesName=" + this.seriesName + ", devIntName=" + this.devIntName + ", peripheralFlags=" + this.peripheralFlags + ", hardwareFlags=" + this.hardwareFlags + ", softwareFlags=" + this.softwareFlags + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            try {
                PrinterInfo printerInfo = (PrinterInfo) obj;
                return this.deviceAddrType == printerInfo.deviceAddrType && com.dothantech.common.ab.a(this.deviceName, printerInfo.deviceName) && com.dothantech.common.ab.a(this.deviceVersion, printerInfo.deviceVersion) && com.dothantech.common.ab.a(this.softwareVersion, printerInfo.softwareVersion) && com.dothantech.common.ab.a(this.deviceAddress, printerInfo.deviceAddress) && this.deviceDPI == printerInfo.deviceDPI && this.deviceType == printerInfo.deviceType && this.deviceWidth == printerInfo.deviceWidth && com.dothantech.common.ab.a(this.manufacturer, printerInfo.manufacturer) && com.dothantech.common.ab.a(this.seriesName, printerInfo.seriesName) && com.dothantech.common.ab.a(this.devIntName, printerInfo.devIntName) && this.peripheralFlags == printerInfo.peripheralFlags && this.hardwareFlags == printerInfo.hardwareFlags && this.softwareFlags == printerInfo.softwareFlags;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public PrinterInfo m205clone() {
            try {
                return (PrinterInfo) super.clone();
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
                return null;
            }
        }
    }
}
