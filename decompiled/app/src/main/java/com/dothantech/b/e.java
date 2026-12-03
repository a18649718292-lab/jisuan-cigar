package com.dothantech.b;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.os.Build;
import androidx.core.view.InputDeviceCompat;
import com.dothantech.common.as;
import com.dothantech.common.w;
import com.dothantech.printer.IDzPrinter;
import com.dothantech.printer.IDzPrinter2;
import com.dothantech.printer.ab;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: DataChannelBLE.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends as implements com.dothantech.data.e, com.dothantech.data.e.a, com.dothantech.data.e.b, com.dothantech.data.e.c {
    private int A;
    private int B;
    private boolean C;
    private byte[] D;
    private int E;
    private int F;
    private boolean G;
    protected final Context b;
    protected BluetoothDevice c;
    protected BluetoothGatt d;
    protected BluetoothGattCharacteristic e;
    protected BluetoothGattCharacteristic f;
    protected int g;
    protected int h;
    protected int i;
    protected BluetoothGattCharacteristic j;
    protected int k;
    protected int l;
    private int t;
    private List<BluetoothGattDescriptor> u;
    private com.dothantech.b.a.C0006a v;
    private int[] w;
    private int[] x;
    private com.dothantech.data.j y;
    private byte[] z;
    public static final w a = w.a("Printer.DataChannelBLE");
    private static boolean n = s.a(ab.a.i, true);
    private static UUID o = UUID.fromString(b("2902"));
    private static UUID p = UUID.fromString(b("FF00"));
    private static UUID q = UUID.fromString(b("FF01"));
    private static UUID r = UUID.fromString(b("FF02"));
    private static UUID s = UUID.fromString(b("FF03"));
    private static int[] H = {183, 153, 123, 63, 23};
    private static int[] I = {15, 15, 15, 15, 5};

    private static boolean l() {
        return true;
    }

    public e(Context context) {
        super("DzPrinter.DataChannelBLE");
        this.g = 23;
        this.h = 20;
        this.i = 5;
        this.b = context == null ? com.dothantech.common.a.b() : context;
        a(16777216);
    }

    public final boolean a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !com.dothantech.common.a.f()) {
            return false;
        }
        try {
            k();
            a();
            a(new f(this, bluetoothDevice), 1L);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.dothantech.data.e
    public final void a() {
        if (this.d != null) {
            synchronized (this) {
                if (this.t != 0) {
                    return;
                }
                this.t = 1;
                a(new g(this));
            }
        }
    }

    protected final void b() {
        BluetoothGatt bluetoothGatt = this.d;
        synchronized (this) {
            this.t = 2;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.j = null;
            this.z = null;
            this.D = null;
        }
        if (bluetoothGatt != null) {
            try {
                bluetoothGatt.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        a(16777216);
    }

    public final boolean c() {
        boolean z;
        synchronized (this) {
            z = this.y != null;
        }
        return z;
    }

    @Override // com.dothantech.data.e
    public final String d() {
        String strA;
        synchronized (this) {
            strA = b.a(this.c);
        }
        return strA;
    }

    @Override // com.dothantech.data.e
    public final boolean a(IDzPrinter2.PrinterParam printerParam) {
        return (printerParam.attributeFlags & 1) != 0;
    }

    @Override // com.dothantech.data.e
    public final boolean b(IDzPrinter2.PrinterParam printerParam) {
        return com.dothantech.common.ab.f(printerParam.softwareVersion, "20230704") < 0;
    }

    @Override // com.dothantech.data.e
    public final void a(com.dothantech.data.j.a aVar) {
        this.y.a(aVar);
    }

    @Override // com.dothantech.data.e.a
    public final int e() {
        if (this.z == null) {
            return com.dothantech.data.e.a.EnumC0010a.c;
        }
        if (this.D == null) {
            return com.dothantech.data.e.a.EnumC0010a.b;
        }
        return com.dothantech.data.e.a.EnumC0010a.a;
    }

    @Override // com.dothantech.data.e
    public final boolean a(byte[] bArr, int i, int i2, boolean z) {
        if (bArr == null || i2 <= 0 || i2 > bArr.length || !c()) {
            return false;
        }
        if (this.z != null) {
            if (this.D != null) {
                return false;
            }
            this.D = bArr;
            this.E = 0;
            this.F = i2;
            this.G = z;
            w wVar = a;
            if (wVar.c()) {
                wVar.d("DataChannelBLE.write(" + i2 + ") is pending successfully");
            }
            return true;
        }
        this.z = bArr;
        this.A = 0;
        this.B = i2;
        this.C = z;
        if (b(InputDeviceCompat.SOURCE_DPAD, 0, null) == 0) {
            this.z = null;
            return false;
        }
        w wVar2 = a;
        if (wVar2.c()) {
            wVar2.d("DataChannelBLE.write(" + i2 + ") is submitted successfully");
        }
        return true;
    }

    @Override // com.dothantech.data.e.c
    public final boolean a(boolean z) {
        return c() && b(514, z ? 1 : 0, null) != 0;
    }

    /* JADX INFO: compiled from: DataChannelBLE.java */
    public class a extends BluetoothGattCallback {
        protected a() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onConnectionStateChange(bluetoothGatt, i, i2);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback.onConnectionStateChange(" + bluetoothGatt.getDevice() + ", " + i + ", " + i2 + ")");
                }
                e.this.a(new j(this, bluetoothGatt, i, i2));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onPhyRead(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
            super.onPhyRead(bluetoothGatt, i, i2, i3);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback.onPhyRead(" + bluetoothGatt.getDevice() + ", " + i + ", " + i2 + ", " + i3 + ")");
                }
                e.this.a(new k(this, bluetoothGatt, i3, i, i2));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            super.onServicesDiscovered(bluetoothGatt, i);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback.onServicesDiscovered(" + bluetoothGatt.getDevice() + ", " + i + ")");
                    e.a.c("MyBluetoothGattCallback.onServicesDiscovered(" + bluetoothGatt.getServices() + ", " + i + ")");
                }
                e.this.a(new l(this, bluetoothGatt, i));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback.onCharacteristicRead(" + bluetoothGatt.getDevice() + ", " + i + ")");
                }
                e.this.a(new m(this, bluetoothGatt, i));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback.onDescriptorWrite(" + bluetoothGatt.getDevice() + ", " + i + ")");
                }
                e.this.a(new n(this, bluetoothGatt, i));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onMtuChanged(bluetoothGatt, i, i2);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback.onMtuChanged(" + bluetoothGatt.getDevice() + ", " + i + ", " + i2 + ")");
                }
                e.this.a(new o(this, bluetoothGatt, i2, i));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onReadRemoteRssi(bluetoothGatt, i, i2);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.b()) {
                    e.a.c("MyBluetoothGattCallback.onReadRemoteRssi(" + bluetoothGatt.getDevice() + ", " + i + ", " + i2 + ")");
                }
                e.this.a(new p(this, bluetoothGatt, i2, i));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
            if (e.this.a(bluetoothGatt)) {
                if (e.a.a()) {
                    e.a.b("MyBluetoothGattCallback.onCharacteristicWrite(" + bluetoothGatt.getDevice() + ", " + i + ")");
                }
                e.this.a(new q(this, bluetoothGatt, i));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            byte[] value;
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            if (!e.this.a(bluetoothGatt) || (value = bluetoothGattCharacteristic.getValue()) == null || value.length <= 0) {
                return;
            }
            if (e.a.a()) {
                e.a.b("MyBluetoothGattCallback.onCharacteristicChanged(" + bluetoothGatt.getDevice() + ", " + value.length + ")");
            }
            e.this.a(new r(this, bluetoothGatt, bluetoothGattCharacteristic, value));
        }
    }

    private static String a(String str) {
        if (com.dothantech.common.ab.a((CharSequence) str)) {
            return str;
        }
        String strC = com.dothantech.common.ab.c(str);
        return (strC.startsWith("0000") && strC.endsWith("-0000-1000-8000-00805F9B34FB")) ? com.dothantech.common.ab.a(strC, 4, 8) : strC;
    }

    private static String b(String str) {
        if (com.dothantech.common.ab.a((CharSequence) str)) {
            return str;
        }
        if (str.length() == 4) {
            return "0000" + str + "-0000-1000-8000-00805F9B34FB";
        }
        if (str.length() != 8) {
            return str;
        }
        return str + "-0000-1000-8000-00805F9B34FB";
    }

    private static String a(BluetoothGatt bluetoothGatt, String str, String str2) {
        BluetoothGattService service;
        BluetoothGattCharacteristic characteristic;
        if (bluetoothGatt == null || com.dothantech.common.ab.a((CharSequence) str) || com.dothantech.common.ab.a((CharSequence) str2) || (service = bluetoothGatt.getService(UUID.fromString(b(str)))) == null || (characteristic = service.getCharacteristic(UUID.fromString(b(str2)))) == null) {
            return null;
        }
        return characteristic.getStringValue(0);
    }

    private static boolean a(BluetoothGattService bluetoothGattService) {
        if (bluetoothGattService == null) {
            return false;
        }
        String strA = a(bluetoothGattService.getUuid().toString());
        if (strA.length() <= 4) {
            if ((strA.compareTo("1800") >= 0 && strA.compareTo("2AFF") <= 0) || "FFC0".equals(strA)) {
                return false;
            }
        } else if ("E7810A71-73AE-499D-8C15-FAA9AEF0C3F2".equalsIgnoreCase(strA)) {
            return false;
        }
        List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
        return characteristics != null && characteristics.size() > 0;
    }

    private boolean b(BluetoothGattService bluetoothGattService) {
        List<BluetoothGattCharacteristic> characteristics;
        if (bluetoothGattService == null || (characteristics = bluetoothGattService.getCharacteristics()) == null) {
            return false;
        }
        if (bluetoothGattService.getUuid().equals(p)) {
            BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(q);
            BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(r);
            BluetoothGattCharacteristic characteristic3 = bluetoothGattService.getCharacteristic(s);
            if (characteristic != null && characteristic2 != null && (characteristic.getProperties() & 32) == 0 && (characteristic.getProperties() & 16) != 0 && ((characteristic2.getProperties() & 4) != 0 || (characteristic2.getProperties() & 8) != 0)) {
                this.f = characteristic;
                this.e = characteristic2;
                if (n && characteristic3 != null && (characteristic3.getProperties() & 16) != 0) {
                    this.j = characteristic3;
                } else {
                    this.j = null;
                }
                return true;
            }
        }
        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : characteristics) {
            if (this.e == null && (((bluetoothGattCharacteristic.getProperties() & 4) != 0 || (bluetoothGattCharacteristic.getProperties() & 8) != 0) && (!"FFE0".equalsIgnoreCase(a(bluetoothGattService.getUuid().toString())) || "FFE1".equalsIgnoreCase(a(bluetoothGattCharacteristic.getUuid().toString()))))) {
                this.e = bluetoothGattCharacteristic;
            }
            if (this.f == null && (bluetoothGattCharacteristic.getProperties() & 32) == 0 && (bluetoothGattCharacteristic.getProperties() & 16) != 0) {
                this.f = bluetoothGattCharacteristic;
            }
            if (this.e != null && this.f != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.dothantech.common.as
    public final int a(int i, int i2, int i3, Object obj) {
        String str;
        switch (i) {
            case 268435456:
                switch (i2) {
                    case 515:
                        d(30000L);
                        return 1;
                    case 2130706673:
                        a(IDzPrinter.PrinterState.Connecting);
                        d(PreConnectManager.CONNECT_INTERNAL);
                        return 0;
                    case 2130706674:
                        i();
                        return 0;
                    case 2130706678:
                        a(16777216);
                        return 1;
                    default:
                        return 0;
                }
            case 269484032:
                return b(i2, i3);
            case 270532608:
                if (i2 == 2) {
                    if (i3 == 0) {
                        a(270598144);
                        return 1;
                    }
                    a(16777216);
                    return 1;
                }
                switch (i2) {
                    case 2130706673:
                        a(IDzPrinter.PrinterState.Connected2);
                        a(PreConnectManager.CONNECT_INTERNAL);
                        return 0;
                    case 2130706674:
                        f();
                        return 0;
                    case 2130706675:
                        a(16777216);
                        return 1;
                    default:
                        return 0;
                }
            case 270598144:
                if (i2 != 6) {
                    switch (i2) {
                        case 2130706673:
                            BluetoothGattService service = this.d.getService(UUID.fromString(b("180A")));
                            if (service == null) {
                                a(270663680);
                                return 1;
                            }
                            BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID.fromString(b("2A24")));
                            if (characteristic == null) {
                                a(270663680);
                                return 1;
                            }
                            this.d.readCharacteristic(characteristic);
                            a(1000L);
                            return 0;
                        case 2130706674:
                            f();
                            return 0;
                        case 2130706675:
                            break;
                        default:
                            return 0;
                    }
                }
                a(270663680);
                return 1;
            case 270663680:
                if (i2 != 6) {
                    switch (i2) {
                        case 2130706673:
                            BluetoothGattService service2 = this.d.getService(UUID.fromString(b("180A")));
                            if (service2 == null) {
                                a(271581184);
                                return 1;
                            }
                            BluetoothGattCharacteristic characteristic2 = service2.getCharacteristic(UUID.fromString(b("2A28")));
                            if (characteristic2 == null) {
                                a(271581184);
                                return 1;
                            }
                            this.d.readCharacteristic(characteristic2);
                            a(1000L);
                            return 0;
                        case 2130706674:
                            f();
                            return 0;
                        case 2130706675:
                            break;
                        default:
                            return 0;
                    }
                }
                a(271581184);
                return 1;
            case 271581184:
                return c(i2);
            case 272629760:
                return d(i2);
            case 273678336:
                return c(i2, i3);
            case 536870912:
                return b(i2, obj);
            case 537919488:
                switch (i2) {
                    case InputDeviceCompat.SOURCE_DPAD /* 513 */:
                        a(538968320);
                        return 1;
                    case 514:
                        if (i3 != 0) {
                            a(537920512);
                        }
                        return 1;
                    case 2130706673:
                        d(PreConnectManager.CONNECT_INTERNAL);
                        return 0;
                    case 2130706674:
                        i();
                        return 0;
                    case 2130706678:
                        if (this.l != this.k) {
                            w wVar = a;
                            if (wVar.d()) {
                                wVar.e("MyBluetoothGattCallback Credit Count is restored to " + this.l);
                            }
                            this.l = this.k;
                        }
                        return 1;
                    default:
                        return 0;
                }
            case 537920512:
                return d(i2, i3, obj);
            case 538968064:
                switch (i2) {
                    case 257:
                        if (this.z != null && i3 != 0) {
                            c(false);
                        }
                        return 1;
                    case 512:
                        return 2;
                    case 2130706673:
                        w wVar2 = a;
                        if (wVar2.b()) {
                            StringBuilder sb = new StringBuilder("mBluetoothGatt.writeCharacteristic() start ");
                            sb.append(this.B);
                            if (this.B >= 2) {
                                str = ", command " + com.dothantech.common.u.a(this.z[this.A + 1]);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            wVar2.c(sb.toString());
                        }
                        d((this.B * 3) + 3000);
                        return 0;
                    case 2130706674:
                        w wVar3 = a;
                        if (wVar3.b()) {
                            wVar3.c("mBluetoothGatt.writeCharacteristic() finished.");
                        }
                        this.D = null;
                        this.z = null;
                        i();
                        return 0;
                    case 2130706678:
                        c(false);
                        return 1;
                    default:
                        return 0;
                }
            case 538968320:
                return e(i2);
            case 538968576:
                if (i2 != 257) {
                    switch (i2) {
                        case 2130706673:
                            a((this.h * 3) + 2000);
                            return 0;
                        case 2130706674:
                            f();
                            return 0;
                        case 2130706675:
                            a(538968320);
                            return 1;
                        default:
                            return 0;
                    }
                }
                if (this.z != null && i3 == 0) {
                    if (m()) {
                        if (this.l > 0) {
                            a(538968320);
                        } else {
                            a(538968832);
                        }
                    } else if (this.C) {
                        a(Math.max(5, this.i));
                    } else {
                        a(this.i);
                    }
                }
                return 0;
            case 538968832:
                if (i2 != 260) {
                    switch (i2) {
                        case 2130706673:
                            a(7000L);
                            b(0L);
                            return 0;
                        case 2130706674:
                            f();
                            g();
                            return 0;
                        case 2130706675:
                            this.l = this.k;
                            a(538968320);
                            return 1;
                        case 2130706676:
                            break;
                        default:
                            return 0;
                    }
                }
                if (this.l > 0) {
                    a(538968320);
                } else {
                    b(100L);
                }
                return 1;
            default:
                return 0;
        }
    }

    private int b(int i, int i2) {
        if (i != 1) {
            switch (i) {
                case 2130706673:
                    a(PreConnectManager.CONNECT_INTERNAL);
                    return 0;
                case 2130706674:
                    f();
                    return 0;
                case 2130706675:
                    a(16777216);
                    return 1;
                default:
                    return 0;
            }
        }
        if (i2 == 2) {
            try {
                this.d.requestConnectionPriority(1);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                if (this.d.discoverServices()) {
                    a(270532608);
                    return 1;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            a(16777216);
        }
        return 1;
    }

    private static List<BluetoothGattDescriptor> a(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<BluetoothGattDescriptor> descriptors = bluetoothGattCharacteristic.getDescriptors();
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(o);
        if (descriptor != null) {
            arrayList2.add(descriptor);
            arrayList.addAll(descriptors);
            arrayList.remove(descriptor);
        } else {
            arrayList.addAll(descriptors);
        }
        arrayList2.addAll(arrayList);
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:83:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0086 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00ab A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private int c(int i) {
        if (i != 3) {
            if (i != 515) {
                switch (i) {
                    case 2130706673:
                        if (this.v == null) {
                            this.v = com.dothantech.b.a.C0006a.a(a(this.d, "180A", "2A28"));
                        }
                        List<BluetoothGattService> services = this.d.getServices();
                        if (services != null && services.size() > 0 && this.d != null) {
                            com.dothantech.b.a.C0006a c0006a = this.v;
                            if (c0006a != null && !com.dothantech.common.ab.a((CharSequence) c0006a.f)) {
                                UUID uuidFromString = UUID.fromString(b(this.v.f));
                                for (BluetoothGattService bluetoothGattService : services) {
                                    if (bluetoothGattService.getUuid().equals(uuidFromString)) {
                                        if (!b(bluetoothGattService)) {
                                            while (r6.hasNext()) {
                                                this.e = null;
                                                this.f = null;
                                                if (a(bluetoothGattService)) {
                                                }
                                            }
                                            this.e = null;
                                            this.f = null;
                                            while (r11.hasNext()) {
                                                if (a(bluetoothGattService)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                while (r6.hasNext()) {
                                    this.e = null;
                                    this.f = null;
                                    if (a(bluetoothGattService)) {
                                    }
                                }
                                this.e = null;
                                this.f = null;
                                while (r11.hasNext()) {
                                    if (a(bluetoothGattService)) {
                                    }
                                }
                            } else {
                                for (BluetoothGattService bluetoothGattService2 : services) {
                                    this.e = null;
                                    this.f = null;
                                    if (a(bluetoothGattService2) || !b(bluetoothGattService2)) {
                                    }
                                }
                                this.e = null;
                                this.f = null;
                                for (BluetoothGattService bluetoothGattService3 : services) {
                                    if (a(bluetoothGattService3) || !b(bluetoothGattService3)) {
                                    }
                                }
                            }
                            this.d.setCharacteristicNotification(this.f, true);
                            this.u = a(this.f);
                            a(3000L);
                            b(2L);
                            break;
                        }
                        a(16777216);
                        return 1;
                    case 2130706674:
                        this.u = null;
                        f();
                        g();
                        break;
                    case 2130706675:
                        a(16777216);
                        return 1;
                }
            } else {
                a(30000L);
            }
            return 0;
        }
        List<BluetoothGattDescriptor> list = this.u;
        if (list == null || list.isEmpty()) {
            if (m()) {
                a(272629760);
            } else if (l()) {
                a(273678336);
            } else {
                a(537919744);
            }
        } else {
            BluetoothGattDescriptor bluetoothGattDescriptor = this.u.get(0);
            this.u.remove(0);
            try {
                if (bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE) && this.d.writeDescriptor(bluetoothGattDescriptor)) {
                    a(3000L);
                    return 1;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            b(10L);
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int d(int i) {
        if (i != 3) {
            if (i == 259) {
                this.m |= 2;
                if (this.m == 7) {
                    a(537919744);
                }
                return 1;
            }
            if (i != 260) {
                switch (i) {
                    case 2130706673:
                        this.d.setCharacteristicNotification(this.j, true);
                        this.u = a(this.j);
                        this.m = 0;
                        this.l = 0;
                        a(3000L);
                        b(2L);
                        return 0;
                    case 2130706674:
                        this.u = null;
                        f();
                        g();
                        return 0;
                    case 2130706675:
                        this.j = null;
                        if (l()) {
                            a(273678336);
                        } else {
                            a(537919744);
                        }
                        return 1;
                    case 2130706676:
                        break;
                    default:
                        return 0;
                }
            } else {
                this.k = this.l;
                this.m |= 4;
                if (this.m == 7) {
                    a(537919744);
                }
                return 1;
            }
        }
        List<BluetoothGattDescriptor> list = this.u;
        if (list == null || list.isEmpty()) {
            this.m |= 1;
            if (this.m == 7) {
                a(537919744);
            }
        } else {
            BluetoothGattDescriptor bluetoothGattDescriptor = this.u.get(0);
            this.u.remove(0);
            try {
                if (bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE) && this.d.writeDescriptor(bluetoothGattDescriptor)) {
                    a(3000L);
                    return 1;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            b(10L);
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    private int c(int i, int i2) {
        if (i != 4) {
            switch (i) {
                case 2130706673:
                    com.dothantech.b.a.C0006a c0006a = this.v;
                    int i3 = 3;
                    if (c0006a != null && c0006a.d > 0) {
                        this.w = new int[]{this.v.d + 3, 183, 63, 23};
                        this.x = new int[]{this.v.e, 0, 0, 0};
                    } else {
                        this.w = H;
                        this.x = I;
                        if (Build.VERSION.SDK_INT >= 23 && !com.dothantech.common.ab.a(Build.MANUFACTURER, "LeMobile")) {
                            String strA = a(this.d, "180A", "2A24");
                            if (!com.dothantech.common.ab.a((CharSequence) strA)) {
                                int iLastIndexOf = strA.lastIndexOf(45);
                                if (iLastIndexOf >= 0) {
                                    strA = strA.substring(iLastIndexOf + 1);
                                }
                                if ("MT_DF1".equalsIgnoreCase(strA)) {
                                    this.w = new int[]{123, 63, 23};
                                    this.x = new int[]{15, 7, 4};
                                } else if (com.dothantech.common.ab.d(strA, "DF")) {
                                    int iA = com.dothantech.common.u.a(strA.substring(2), 0);
                                    if ((iA & 5) == 5) {
                                        this.w = new int[]{503, 243, 183, 63, 23};
                                        this.x = new int[]{0, 0, 0, 0, 0};
                                    } else if ((iA & 4) != 0) {
                                        this.w = new int[]{243, 63, 23};
                                        this.x = new int[]{1, 0, 0};
                                    } else if ((iA & 2) != 0) {
                                        this.w = new int[]{123, 63, 23};
                                        this.x = new int[]{6, 4, 0};
                                    } else if ((iA & 1) != 0) {
                                        this.w = new int[]{183, 63, 23};
                                        this.x = new int[]{15, 7, 4};
                                    }
                                }
                            }
                        }
                        this.m = i3;
                        b(1L);
                        return 0;
                    }
                    i3 = 0;
                    this.m = i3;
                    b(1L);
                    return 0;
                case 2130706674:
                    int i4 = this.m;
                    int[] iArr = this.x;
                    if (i4 < iArr.length) {
                        this.i = iArr[this.m];
                    } else {
                        this.i = 5;
                    }
                    this.w = null;
                    this.x = null;
                    f();
                    g();
                    return 0;
                case 2130706675:
                    break;
                case 2130706676:
                    try {
                        BluetoothGatt bluetoothGatt = this.d;
                        int i5 = this.w[this.m];
                        this.g = i5;
                        if (bluetoothGatt.requestMtu(i5)) {
                            a(3000L);
                            return 1;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    a(537919744);
                    return 1;
                default:
                    return 0;
            }
        }
        if (i != 4 || i2 != 0) {
            int i6 = this.m + 1;
            this.m = i6;
            if (i6 < this.w.length) {
                b(1L);
            } else {
                a(537919744);
            }
        } else {
            a(537919744);
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int b(int i, Object obj) {
        if (i != 258) {
            switch (i) {
                case 2130706673:
                    synchronized (this) {
                        this.y = new h(this);
                        break;
                    }
                    a(IDzPrinter.PrinterState.Connected);
                    return 0;
                case 2130706674:
                    synchronized (this) {
                        this.y = null;
                        break;
                    }
                    return 0;
                default:
                    return 0;
            }
        }
        com.dothantech.data.j jVar = this.y;
        byte[] bArr = (byte[]) obj;
        if (bArr == null || bArr.length <= 0) {
            return 1;
        }
        for (byte b : bArr) {
            jVar.a(b);
        }
        return 1;
    }

    private int d(int i, int i2, Object obj) {
        int iIntValue;
        if (i == 5) {
            if (i2 == 0 && (obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue()) < 0) {
                a_(iIntValue);
            }
            a(300L);
            return 1;
        }
        if (i == 514) {
            if (i2 != 0) {
                return 0;
            }
            a(537919744);
            return 0;
        }
        switch (i) {
            case 2130706673:
                a(10L);
                return 0;
            case 2130706674:
                f();
                return 0;
            case 2130706675:
                try {
                    if (this.d.readRemoteRssi()) {
                        return 1;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                a(3000L);
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int e(int i) {
        switch (i) {
            case 2130706673:
                if (m() && this.l <= 0) {
                    a(538968832);
                } else {
                    a(0L);
                }
                return 0;
            case 2130706674:
                f();
                return 0;
            case 2130706675:
                int i2 = this.B;
                if (i2 <= 0) {
                    if (this.t != 0) {
                        b();
                        return 1;
                    }
                    c(true);
                    byte[] bArr = this.D;
                    if (bArr != null) {
                        this.z = bArr;
                        this.A = this.E;
                        this.B = this.F;
                        this.C = this.G;
                        this.D = null;
                        w wVar = a;
                        if (wVar.c()) {
                            wVar.d("DataChannelBLE.write(" + this.B + ") for pending data");
                        }
                        a(0L);
                    } else {
                        a(537919744);
                    }
                } else {
                    try {
                        int iMin = Math.min(i2, this.h);
                        if (this.C && iMin > 20) {
                            iMin = 20;
                        }
                        byte[] bArr2 = this.z;
                        int i3 = this.A;
                        byte[] bArrB = com.dothantech.common.f.b(bArr2, i3, i3 + iMin);
                        w wVar2 = a;
                        if (wVar2.b()) {
                            wVar2.c("mBluetoothGatt.writeCharacteristic() count = " + iMin);
                        }
                        this.e.setWriteType(1);
                        if (this.e.setValue(bArrB) && this.d.writeCharacteristic(this.e)) {
                            this.A += iMin;
                            this.B -= iMin;
                            if (m()) {
                                this.l--;
                                if (wVar2.b()) {
                                    wVar2.c("MyBluetoothGattCallback Credit Count is redused to    " + this.l);
                                }
                            }
                            a(538968576);
                            return 1;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    c(false);
                }
                return 1;
            default:
                return 0;
        }
    }

    protected final boolean a(BluetoothGatt bluetoothGatt) {
        boolean z;
        synchronized (this) {
            z = bluetoothGatt == this.d;
        }
        return z;
    }

    private void c(boolean z) {
        byte[] bArr = this.z;
        this.z = null;
        if (z) {
            a.d("DataChannelBLE.writeFinished() success.");
        } else {
            a.e("DataChannelBLE.writeFinished() failed.");
        }
        a(new i(this, bArr, z));
        if (z) {
            return;
        }
        a(537919744);
    }

    private boolean m() {
        return this.j != null;
    }
}
