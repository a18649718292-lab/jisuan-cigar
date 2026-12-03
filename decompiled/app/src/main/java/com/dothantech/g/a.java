package com.dothantech.g;

import android.hardware.usb.UsbConfiguration;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.text.TextUtils;
import com.dothantech.b.s;
import com.dothantech.common.u;
import com.dothantech.common.w;
import com.dothantech.data.j;
import com.dothantech.printer.IDzPrinter2;
import com.dothantech.printer.ab;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DataChannelUSB.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements com.dothantech.data.e {
    public static final w a = w.a("DzPrinter.DataChannelUSB");
    private static boolean c = s.a(ab.a.g, false);
    private static final Pattern d = Pattern.compile("#([0-9A-Fa-f])(#|$)", 2);
    private static int[] e = {10, 20, 30, 50, 100};
    protected final int b;
    private UsbDevice f;
    private UsbDeviceConnection g;
    private UsbInterface h;
    private UsbInterface i;
    private int j;
    private UsbEndpoint k;
    private int l;
    private f m;
    private byte[] n;

    /* JADX INFO: renamed from: com.dothantech.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataChannelUSB.java */
    public static class C0011a {
        public final String a;
        public final UsbInterface b;
        public final UsbEndpoint c;
        public final UsbInterface d;
        public final UsbEndpoint e;

        public C0011a(String str, UsbInterface usbInterface, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
            this.a = str;
            this.b = usbInterface;
            this.c = usbEndpoint;
            this.d = usbInterface;
            this.e = usbEndpoint2;
        }

        public C0011a(String str, UsbInterface usbInterface, UsbEndpoint usbEndpoint, UsbInterface usbInterface2, UsbEndpoint usbEndpoint2) {
            this.a = str;
            this.b = usbInterface;
            this.c = usbEndpoint;
            this.d = usbInterface2;
            this.e = usbEndpoint2;
        }

        public final String toString() {
            return ("USBChannelInfo[mFriendlyName=" + this.a + ", mReadInterface=" + this.b + ", mReadPoint=" + this.c + ", mWriteInterface=" + this.d + ", mWritePoint=" + this.e) + "]";
        }
    }

    public static C0011a a(UsbDevice usbDevice) {
        char c2;
        int i;
        int iA;
        UsbEndpoint usbEndpoint;
        UsbEndpoint usbEndpoint2;
        UsbEndpoint usbEndpoint3;
        UsbEndpoint usbEndpoint4;
        UsbEndpoint usbEndpoint5;
        UsbEndpoint usbEndpoint6;
        UsbEndpoint usbEndpoint7;
        char c3;
        int interfaceCount = usbDevice.getInterfaceCount();
        UsbInterface[] usbInterfaceArr = new UsbInterface[4];
        UsbEndpoint[] usbEndpointArr = new UsbEndpoint[4];
        UsbEndpoint[] usbEndpointArr2 = new UsbEndpoint[4];
        String productName = usbDevice.getProductName();
        int i2 = 0;
        while (true) {
            if (i2 >= interfaceCount) {
                break;
            }
            UsbInterface usbInterface = usbDevice.getInterface(i2);
            int interfaceClass = usbInterface.getInterfaceClass();
            if (interfaceClass == 7) {
                c3 = 0;
            } else if (interfaceClass == 3) {
                c3 = 1;
            } else if (interfaceClass == 10) {
                c3 = 2;
            } else {
                if (interfaceClass == 255) {
                    c3 = 3;
                }
                i2++;
            }
            if (usbInterfaceArr[c3] == null) {
                if (TextUtils.isEmpty(productName)) {
                    productName = usbInterface.getName();
                }
                int i3 = c3 == 1 ? 3 : 2;
                int endpointCount = usbInterface.getEndpointCount();
                UsbEndpoint usbEndpoint8 = null;
                UsbEndpoint usbEndpoint9 = null;
                for (int i4 = 0; i4 < endpointCount; i4++) {
                    UsbEndpoint endpoint = usbInterface.getEndpoint(i4);
                    if (endpoint.getType() == i3) {
                        if (endpoint.getDirection() == 128) {
                            if (usbEndpoint9 == null) {
                                usbEndpoint9 = endpoint;
                            }
                        } else if (usbEndpoint8 == null) {
                            usbEndpoint8 = endpoint;
                        }
                    }
                }
                UsbEndpoint usbEndpoint10 = (usbEndpoint8 != null && c3 == 0 && usbEndpoint8.getEndpointNumber() == 4) ? null : usbEndpoint9;
                usbInterfaceArr[c3] = usbInterface;
                usbEndpointArr[c3] = usbEndpoint10;
                usbEndpointArr2[c3] = usbEndpoint8;
            }
            i2++;
        }
        if (TextUtils.isEmpty(productName)) {
            productName = usbDevice.getDeviceName();
        }
        if (c) {
            c2 = 0;
            if (usbInterfaceArr[0] == null) {
                return null;
            }
        } else {
            c2 = 0;
        }
        w wVar = a;
        if (wVar.c()) {
            wVar.b("DataChannelUSB.findChannelInfo() interface [ Prt(%b), HID(%b), CDC(%b), WinUSB(%b) ]", Boolean.valueOf(usbInterfaceArr[c2] != null), Boolean.valueOf(usbInterfaceArr[1] != null), Boolean.valueOf(usbInterfaceArr[2] != null), Boolean.valueOf(usbInterfaceArr[3] != null));
            wVar.b("DataChannelUSB.findChannelInfo() readPoint [ Prt(%b), HID(%b), CDC(%b), WinUSB(%b) ]", Boolean.valueOf(usbEndpointArr[0] != null), Boolean.valueOf(usbEndpointArr[1] != null), Boolean.valueOf(usbEndpointArr[2] != null), Boolean.valueOf(usbEndpointArr[3] != null));
            wVar.b("DataChannelUSB.findChannelInfo() writePoint[ Prt(%b), HID(%b), CDC(%b), WinUSB(%b) ]", Boolean.valueOf(usbEndpointArr2[0] != null), Boolean.valueOf(usbEndpointArr2[1] != null), Boolean.valueOf(usbEndpointArr2[2] != null), Boolean.valueOf(usbEndpointArr2[3] != null));
        }
        List<String> listB = b(usbDevice);
        if (listB == null || listB.size() <= 0) {
            i = 0;
            iA = 0;
        } else {
            if (wVar.c()) {
                i = 0;
                wVar.b("DataChannelUSB.getUsbFuncVersionFromConfig() params = %s", TextUtils.join(", ", listB));
            } else {
                i = 0;
            }
            iA = u.a(listB.get(i), 16, i);
        }
        if (wVar.c()) {
            Object[] objArr = new Object[1];
            objArr[i] = Integer.valueOf(iA);
            wVar.b("Usb FuncVersion : %d", objArr);
        }
        UsbEndpoint usbEndpoint11 = usbEndpointArr[i];
        if (usbEndpoint11 != null && (usbEndpoint7 = usbEndpointArr2[i]) != null && iA >= 13) {
            return new C0011a(productName, usbInterfaceArr[i], usbEndpoint11, usbEndpoint7);
        }
        UsbEndpoint usbEndpoint12 = usbEndpointArr[3];
        if (usbEndpoint12 != null && (usbEndpoint6 = usbEndpointArr2[3]) != null) {
            return new C0011a(productName, usbInterfaceArr[3], usbEndpoint12, usbEndpoint6);
        }
        UsbEndpoint usbEndpoint13 = usbEndpointArr2[0];
        if (usbEndpoint13 != null && (usbEndpoint5 = usbEndpointArr[1]) != null && iA >= 5 && iA <= 7) {
            return new C0011a(productName, usbInterfaceArr[1], usbEndpoint5, usbInterfaceArr[0], usbEndpoint13);
        }
        UsbEndpoint usbEndpoint14 = usbEndpointArr2[3];
        if (usbEndpoint14 != null && (usbEndpoint4 = usbEndpointArr[1]) != null) {
            return new C0011a(productName, usbInterfaceArr[1], usbEndpoint4, usbInterfaceArr[3], usbEndpoint14);
        }
        if (usbEndpoint12 != null && (usbEndpoint3 = usbEndpointArr2[1]) != null) {
            return new C0011a(productName, usbInterfaceArr[3], usbEndpoint12, usbInterfaceArr[1], usbEndpoint3);
        }
        UsbEndpoint usbEndpoint15 = usbEndpointArr[2];
        if (usbEndpoint15 != null && (usbEndpoint2 = usbEndpointArr2[2]) != null) {
            return new C0011a(productName, usbInterfaceArr[2], usbEndpoint15, usbEndpoint2);
        }
        UsbEndpoint usbEndpoint16 = usbEndpointArr[1];
        if (usbEndpoint16 != null && (usbEndpoint = usbEndpointArr2[1]) != null) {
            return new C0011a(productName, usbInterfaceArr[1], usbEndpoint16, usbEndpoint);
        }
        if (usbEndpoint13 != null) {
            return new C0011a(productName, usbInterfaceArr[0], null, usbEndpoint13);
        }
        UsbEndpoint usbEndpoint17 = usbEndpointArr2[1];
        if (usbEndpoint17 != null) {
            return new C0011a(productName, usbInterfaceArr[1], null, usbEndpoint17);
        }
        if (usbEndpoint16 != null) {
            return new C0011a(productName, usbInterfaceArr[1], usbEndpoint16, null);
        }
        if (wVar.c()) {
            wVar.d("No available USB channel was found");
        }
        return null;
    }

    public a(UsbDevice usbDevice, UsbDeviceConnection usbDeviceConnection, C0011a c0011a) {
        this(usbDevice, usbDeviceConnection, c0011a.a, c0011a.b, c0011a.c, c0011a.d, c0011a.e);
    }

    private a(UsbDevice usbDevice, UsbDeviceConnection usbDeviceConnection, String str, UsbInterface usbInterface, UsbEndpoint usbEndpoint, UsbInterface usbInterface2, UsbEndpoint usbEndpoint2) {
        this.f = usbDevice;
        this.g = usbDeviceConnection;
        this.h = usbInterface;
        this.i = usbInterface2;
        this.k = usbEndpoint2;
        int interfaceClass = usbInterface == null ? 0 : usbInterface.getInterfaceClass();
        this.b = interfaceClass;
        if (usbEndpoint != null) {
            usbEndpoint.getMaxPacketSize();
        }
        this.j = usbInterface2 == null ? 0 : usbInterface2.getInterfaceClass();
        this.l = usbEndpoint2 == null ? 0 : usbEndpoint2.getMaxPacketSize();
        w wVar = a;
        if (wVar.c()) {
            wVar.b("DataChannelUSB.DataChannelUSB() mReadInterfaceClass = %d, mWriteInterfaceClass = %d", Integer.valueOf(interfaceClass), Integer.valueOf(this.l));
        }
        if (usbInterface != null) {
            usbDeviceConnection.claimInterface(usbInterface, true);
        }
        if (usbInterface2 != null && usbInterface2 != usbInterface) {
            usbDeviceConnection.claimInterface(usbInterface2, true);
        }
        byte[] bArr = null;
        this.m = usbEndpoint == null ? null : new b(this, usbDeviceConnection, usbEndpoint);
        int i = this.l;
        if (i > 0 && this.j == 3) {
            bArr = new byte[i];
        }
        this.n = bArr;
    }

    private boolean b() {
        return this.g != null;
    }

    @Override // com.dothantech.data.e
    public final String d() {
        UsbDevice usbDevice = this.f;
        if (usbDevice == null) {
            return null;
        }
        return c.d(usbDevice);
    }

    @Override // com.dothantech.data.e
    public final boolean a(IDzPrinter2.PrinterParam printerParam) {
        return this.j == 7;
    }

    @Override // com.dothantech.data.e
    public final boolean b(IDzPrinter2.PrinterParam printerParam) {
        return com.dothantech.common.ab.f(printerParam.softwareVersion, "20210118") < 0;
    }

    @Override // com.dothantech.data.e
    public final void a(j.a aVar) {
        f fVar = this.m;
        if (fVar != null) {
            fVar.a(aVar);
        }
    }

    @Override // com.dothantech.data.e
    public final boolean a(byte[] bArr, int i, int i2, boolean z) {
        if (!b() || this.l <= 0) {
            return false;
        }
        while (i2 > 0) {
            try {
                int iA = 20;
                if (this.j == 3) {
                    int i3 = this.l;
                    int i4 = i3 >= 194 ? i3 - 3 : i3 - 2;
                    if (i4 > i2) {
                        i4 = i2;
                    }
                    if (!z || i4 <= 20) {
                        iA = i4;
                    }
                    byte[] bArr2 = this.n;
                    bArr2[0] = 30;
                    if (iA >= 192) {
                        bArr2[1] = (byte) (192 | (iA >>> 8));
                        bArr2[2] = (byte) iA;
                        com.dothantech.common.f.a(bArr2, 3, bArr, i, i + iA);
                        com.dothantech.common.f.a(this.n, iA + 3, (byte) 0);
                    } else {
                        bArr2[1] = (byte) iA;
                        com.dothantech.common.f.a(bArr2, 2, bArr, i, i + iA);
                        com.dothantech.common.f.a(this.n, iA + 2, (byte) 0);
                    }
                    int iA2 = a(this.n, 0, this.l);
                    if (iA2 < 0) {
                        return false;
                    }
                    if (iA2 <= 0) {
                        iA = 0;
                    } else if (iA2 != this.l) {
                        return false;
                    }
                } else {
                    int i5 = this.l;
                    if (i5 > i2) {
                        i5 = i2;
                    }
                    if (!z || i5 <= 20) {
                        iA = i5;
                    }
                    iA = a(bArr, i, iA);
                    if (iA < 0) {
                        return false;
                    }
                }
                if (z && iA > 0) {
                    com.dothantech.common.a.a(5L);
                }
                i += iA;
                i2 -= iA;
            } catch (Throwable unused) {
                a.d("writeData() exception!");
                return false;
            }
        }
        return true;
    }

    @Override // com.dothantech.data.e
    public final void a() {
        if (b()) {
            UsbInterface usbInterface = this.h;
            if (usbInterface != null) {
                this.g.releaseInterface(usbInterface);
            }
            UsbInterface usbInterface2 = this.i;
            if (usbInterface2 != null && usbInterface2 != this.h) {
                this.g.releaseInterface(usbInterface2);
            }
            c.a(this.g);
            this.g = null;
            this.m.b();
        }
    }

    private static List<String> b(UsbDevice usbDevice) {
        if (usbDevice == null) {
            return null;
        }
        try {
            UsbConfiguration configuration = usbDevice.getConfiguration(0);
            Matcher matcher = d.matcher(configuration == null ? null : configuration.getName());
            if (!matcher.find()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 1; i < matcher.groupCount(); i++) {
                arrayList.add(matcher.group(i));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private int a(byte[] bArr, int i, int i2) {
        if (!b()) {
            w wVar = a;
            if (wVar.d()) {
                wVar.e("DataChannelUSB.bulkPackage() USB disconnect ");
            }
            return -1;
        }
        int i3 = 0;
        while (true) {
            int iBulkTransfer = this.g.bulkTransfer(this.k, bArr, i, i2, 1000);
            if (iBulkTransfer >= 0) {
                return iBulkTransfer;
            }
            if (a(this.g, this.k)) {
                w wVar2 = a;
                if (wVar2.c()) {
                    wVar2.d("DataChannelUSB.bulkPackage() retry");
                }
                com.dothantech.common.a.a(i3 < 5 ? e[i3] : e[4]);
                i3++;
            } else {
                w wVar3 = a;
                if (wVar3.d()) {
                    wVar3.e("DataChannelUSB.bulkPackage() ping failed!");
                }
                return -1;
            }
        }
    }

    private static boolean a(UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint) {
        if (usbDeviceConnection != null && usbEndpoint != null) {
            int iControlTransfer = usbDeviceConnection.controlTransfer(0, 1, 0, usbEndpoint.getAddress(), null, 0, 100);
            w wVar = a;
            if (wVar.c()) {
                wVar.d("DataChannelUSB.clearEndpointHalt() ret = " + iControlTransfer);
            }
            if (iControlTransfer >= 0) {
                return true;
            }
        }
        return false;
    }
}
