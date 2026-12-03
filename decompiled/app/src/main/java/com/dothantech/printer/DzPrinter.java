package com.dothantech.printer;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.dothantech.common.WorkThread;
import com.dothantech.common.as;
import com.dothantech.data.f.a;
import com.finogeeks.lib.applet.model.Error;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class DzPrinter extends WorkThread implements IDzPrinter2, IDzPrinter2.IDzPrinterCallback2 {
    private static long[] G;
    private static IDzPrinter.IActionCallback ak;
    protected static DzPrinter d;
    private static com.dothantech.g.c s;
    private static boolean t;
    private static byte[] u;
    private static byte[] v;
    private int A;
    private byte[] B;
    private byte C;
    private boolean D;
    private int E;
    private boolean F;
    private IDzPrinter.PrintData H;
    private Object I;
    private Bundle J;
    private Bundle K;
    private com.dothantech.common.aa L;
    private int M;
    private int N;
    private byte O;
    private Context P;
    private IDzPrinter.IDzPrinterCallback Q;
    private short R;
    private int S;
    private IDzPrinter.IActionCallback T;
    private BroadcastReceiver U;
    private com.dothantech.data.f V;
    private PowerManager.WakeLock W;
    private Runnable X;
    private int Y;
    private IDzPrinter.IActionCallback Z;
    private IDzPrinter.PrinterState aa;
    private com.dothantech.common.m ab;
    private IDzPrinter.PrinterAddress ac;
    private f ad;
    private IDzPrinter.AddressType ae;
    private IDzPrinter.PrinterAddress af;
    private com.dothantech.b.b.a ag;
    private com.dothantech.data.k ah;
    private IDzPrinter2.PrinterParam ai;
    private ArrayList<Message> aj;
    protected Thread e;
    protected com.dothantech.data.e f;
    protected final g g;
    protected as h;
    protected as i;
    protected BroadcastReceiver j;
    protected BluetoothAdapter.LeScanCallback k;
    protected IDzPrinter.PrinterAddress l;
    protected IDzPrinter2.PrinterParam m;
    private Handler w;
    private int x;
    private byte y;
    private int z;
    public static final com.dothantech.common.w a = com.dothantech.common.w.a("Bluetooth.Printer");
    private static boolean n = com.dothantech.b.s.a(ab.a.k, false);
    private static boolean o = com.dothantech.b.s.a(ab.a.h, false);
    private static String p = "^[\\x00-\\xFF]$";
    public static String b = null;
    private static int q = com.dothantech.b.s.a(ab.a.c, 200);
    protected static int c = com.dothantech.b.s.a(ab.a.j, -90);
    private static boolean r = com.dothantech.b.s.a(ab.a.d, true);

    static {
        com.dothantech.b.s.a(ab.a.l, false);
        switch ((byte) (SystemClock.uptimeMillis() & 7)) {
            case 0:
                u = new byte[]{0, 0, 0, 0};
                v = new byte[]{-81, 8, -85, 87};
                break;
            case 1:
                u = new byte[]{0, 0, 0, 1};
                v = new byte[]{-81, 8, -86, 87};
                break;
            case 2:
                u = new byte[]{0, 0, 0, 2};
                v = new byte[]{-72, 8, -83, 96};
                break;
            case 3:
                u = new byte[]{0, 0, 0, 3};
                v = new byte[]{-90, 8, -84, 96};
                break;
            case 4:
                u = new byte[]{0, 1, 2, 3};
                v = new byte[]{-67, -41, -85, -127};
                break;
            case 5:
                u = new byte[]{3, 2, 1, 0};
                v = new byte[]{-107, 48, -85, 86};
                break;
            case 6:
                u = new byte[]{1, 2, 3, 4};
                v = new byte[]{-96, 13, -81, -42};
                break;
            case 7:
                u = new byte[]{4, 3, 2, 1};
                v = new byte[]{114, 121, -81, -87};
                break;
        }
        t = true;
        G = new long[]{2, 5, 11, 23, 47};
        ak = new m();
    }

    public static boolean a() {
        return n;
    }

    public static void a(boolean z) {
        if (z) {
            int iA = com.dothantech.b.s.a(ab.a.c, 200);
            q = iA;
            if (iA <= 0) {
                q = 200;
                return;
            }
            return;
        }
        q = 0;
    }

    public static IDzPrinter2 getInstance() {
        return a((Bundle) null);
    }

    public static IDzPrinter2 a(Bundle bundle) {
        DzPrinter dzPrinter;
        synchronized (DzPrinter.class) {
            if (d == null) {
                DzPrinter dzPrinter2 = new DzPrinter();
                d = dzPrinter2;
                dzPrinter2.setPrinterConfigParams(bundle);
                a.c("DzPrinter.getInstance() created.");
            }
            dzPrinter = d;
        }
        return dzPrinter;
    }

    public static com.dothantech.g.c b() {
        com.dothantech.g.c cVar;
        synchronized (DzPrinter.class) {
            if (s == null) {
                s = new h(com.dothantech.common.a.b());
                a.c("DzPrinter.getUsbMonitor() created.");
            }
            cVar = s;
        }
        return cVar;
    }

    public static class h extends com.dothantech.g.c {
        public h(Context context) {
            super(context);
        }

        @Override // com.dothantech.g.c
        protected final void a(UsbDevice usbDevice) {
            if (DzPrinter.d != null) {
                DzPrinter.d.sendMessage(8388608, usbDevice);
            }
        }

        @Override // com.dothantech.g.c
        protected final void b(UsbDevice usbDevice) {
            if (DzPrinter.d != null) {
                DzPrinter.d.sendMessage(9437184, usbDevice);
            }
        }

        @Override // com.dothantech.g.c
        public final boolean c(UsbDevice usbDevice) {
            int productId;
            return super.c(usbDevice) && (productId = usbDevice.getProductId()) >= 16 && productId < 49152;
        }
    }

    private DzPrinter() {
        this.w = q > 0 ? new com.dothantech.printer.c(this, Looper.getMainLooper()) : null;
        this.x = 0;
        this.y = (byte) 0;
        this.z = -1;
        this.A = 0;
        this.B = v;
        this.C = (byte) 0;
        this.D = true;
        this.E = 0;
        this.F = true;
        this.O = (byte) 0;
        this.g = new g();
        this.R = (short) 0;
        this.W = null;
        this.X = null;
        this.Y = 0;
        this.aa = IDzPrinter.PrinterState.Disconnected;
        this.ab = new com.dothantech.common.m();
        this.ae = IDzPrinter.AddressType.SPP;
        this.l = null;
        this.af = null;
        this.ag = new com.dothantech.b.b.a();
        this.ai = com.dothantech.data.d.a(null);
        this.m = com.dothantech.data.d.a(null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean init(Context context, IDzPrinter.IDzPrinterCallback iDzPrinterCallback) {
        if (context == null && (context = com.dothantech.common.a.b()) == null) {
            return false;
        }
        if (t) {
            t = false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            this.P = context.getApplicationContext();
            if (iDzPrinterCallback == this) {
                iDzPrinterCallback = null;
            }
            this.Q = iDzPrinterCallback;
        }
        if (isValid()) {
            return true;
        }
        synchronized (DzPrinter.class) {
            if (this == d && s == null && com.dothantech.common.a.g()) {
                s = new h(this.P);
            }
        }
        if (!start(10)) {
            a.f("DzPrinter.init() start thread failed!");
            fini();
            return false;
        }
        a.b("DzPrinter.init() success.");
        return sendMessage(1);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public void setPrinterConfigParams(Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey(IDzPrinter.PrintParamName.PRINT_CT)) {
                this.R = bundle.getShort(IDzPrinter.PrintParamName.PRINT_CT);
            } else {
                this.R = (short) 0;
            }
            if (bundle.containsKey(IDzPrinter.PrintParamName.PRINT_BLE)) {
                r = bundle.getBoolean(IDzPrinter.PrintParamName.PRINT_BLE);
            }
            if (bundle.containsKey(IDzPrinter.PrintParamName.SUPPORT_PAGE_KEY)) {
                bundle.getBoolean(IDzPrinter.PrintParamName.SUPPORT_PAGE_KEY);
                return;
            }
            return;
        }
        this.R = (short) 0;
    }

    @Override // com.dothantech.common.WorkThread, com.dothantech.printer.IDzPrinter
    public void quit() {
        synchronized (this.LOCK$50ec9bf9) {
            this.Q = null;
        }
        synchronized (DzPrinter.class) {
            if (this == d) {
                d = null;
                com.dothantech.g.c cVar = s;
                if (cVar != null) {
                    cVar.a();
                    s = null;
                }
            }
        }
        if (isValid()) {
            removeAllMessages();
            synchronized (this.LOCK$50ec9bf9) {
                this.Y = (this.Y | 1048575) & (-9);
            }
            b(true);
            sendMessage(8);
            a.b("DzPrinter.quit() ...");
        }
        super.quit();
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean discovery() {
        IDzPrinter.AddressType addressType = IDzPrinter.AddressType.BLE;
        return startDeviceDiscovery(IDzPrinter.AddressType.DUAL);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean discovery(IDzPrinter.IActionCallback iActionCallback) {
        IDzPrinter.AddressType addressType = IDzPrinter.AddressType.BLE;
        return startDeviceDiscovery(IDzPrinter.AddressType.DUAL, iActionCallback);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean discovery(IDzPrinter.AddressType addressType) {
        return startDeviceDiscovery(addressType);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean discovery(IDzPrinter.AddressType addressType, IDzPrinter.IActionCallback iActionCallback) {
        return startDeviceDiscovery(addressType, iActionCallback);
    }

    public static class a extends b {
        public final IDzPrinter.AddressType a;

        protected a(IDzPrinter.AddressType addressType, IDzPrinter.PrinterAddress printerAddress, IDzPrinter.IActionCallback iActionCallback) {
            super(printerAddress, iActionCallback);
            this.a = addressType;
        }
    }

    private static a a(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.IActionCallback iActionCallback) {
        if (printerAddress == null || !printerAddress.isValid()) {
            return null;
        }
        IDzPrinter.AddressType addressType = printerAddress.addressType;
        String strC = com.dothantech.common.ab.c(printerAddress.macAddress);
        if (IDzPrinter.AddressType.isBluetooth(addressType)) {
            int i = n.a[com.dothantech.b.b.e(printerAddress.shownName) - 1];
            if (i == 1) {
                if (!com.dothantech.common.a.f()) {
                    return null;
                }
                addressType = IDzPrinter.AddressType.BLE;
            } else if (i == 2 && com.dothantech.common.a.f() && r) {
                addressType = IDzPrinter.AddressType.BLE;
            } else {
                addressType = IDzPrinter.AddressType.SPP;
            }
        }
        String strB = printerAddress.shownName;
        if (TextUtils.isEmpty(strB)) {
            strB = com.dothantech.b.b.b(strC);
        }
        return new a(addressType, new IDzPrinter.PrinterAddress(strB, strC, addressType), iActionCallback);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connect(IDzPrinter.PrinterAddress printerAddress) {
        return connect(printerAddress, (IDzPrinter.IActionCallback) null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connect(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.IActionCallback iActionCallback) {
        a aVarA;
        IDzPrinter.PrinterAddress printerAddress2;
        if (!isValid() || (aVarA = a(printerAddress, iActionCallback)) == null || (printerAddress2 = (IDzPrinter.PrinterAddress) aVarA.b) == null) {
            return false;
        }
        if (!IDzPrinter.PrinterAddress.isUSB(printerAddress2) && !com.dothantech.b.b.f(printerAddress2.shownName)) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            if (this.ac == null || !printerAddress2.equals(this.ai.deviceAddress)) {
                this.ai = com.dothantech.data.d.a(printerAddress2);
            }
            this.ac = printerAddress2;
        }
        int i = iActionCallback == ak ? 1 : 0;
        com.dothantech.common.w wVar = a;
        if (wVar.a()) {
            wVar.b("DzPrinter.connect(" + printerAddress2 + ", " + i + ")");
        }
        return sendMessage(4, i, aVarA);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connect(BluetoothDevice bluetoothDevice) {
        return connect(bluetoothDevice, (IDzPrinter.IActionCallback) null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connect(BluetoothDevice bluetoothDevice, IDzPrinter.IActionCallback iActionCallback) {
        IDzPrinter.PrinterAddress printerAddressC = com.dothantech.b.b.c(bluetoothDevice);
        if (printerAddressC == null) {
            return false;
        }
        return connect(printerAddressC, iActionCallback);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connect(String str) {
        return connect(str, (IDzPrinter.IActionCallback) null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connect(String str, IDzPrinter.IActionCallback iActionCallback) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        com.dothantech.e.d dVarC = com.dothantech.e.d.c(str);
        if (dVarC == null) {
            return connect(com.dothantech.b.b.g(str), iActionCallback);
        }
        if (!(dVarC instanceof com.dothantech.e.a)) {
            return false;
        }
        com.dothantech.e.a aVar = (com.dothantech.e.a) dVarC;
        List<IDzPrinter.PrinterAddress> allPrinters = IDzPrinter.Factory.getAllPrinters();
        if (!allPrinters.isEmpty()) {
            for (IDzPrinter.PrinterAddress printerAddress : allPrinters) {
                if (printerAddress != null && aVar.a(printerAddress.shownName)) {
                    return connect(printerAddress, iActionCallback);
                }
            }
        }
        return startDeviceDiscovery(IDzPrinter.AddressType.DUAL, new com.dothantech.printer.a(this, iActionCallback, aVar));
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connectSync(IDzPrinter.PrinterAddress printerAddress) {
        if (!connect(printerAddress)) {
            return false;
        }
        int i = n.c[getPrinterState().ordinal()];
        if (i != 1) {
            if (i == 2) {
            }
        }
        if (TextUtils.isEmpty(getPrinterInfo().deviceAddress) && IDzPrinter.Factory.getFirstPrinter() == null) {
            return false;
        }
        return waitPrinterState(IDzPrinter.PrinterState.Connected, 4500L);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean connectSync(String str) {
        return connectSync(com.dothantech.b.b.g(str));
    }

    @Override // com.dothantech.printer.IDzPrinter
    public void disconnect() {
        if (isValid()) {
            a.b("DzPrinter.disconnect()");
            cancel(65300);
            sendMessage(8);
        }
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean reconnect() {
        return reconnect(null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean reconnect(IDzPrinter.IActionCallback iActionCallback) {
        IDzPrinter.PrinterAddress printerAddressG;
        a aVarA;
        if (!isValid() || (printerAddressG = g()) == null || (aVarA = a(printerAddressG, iActionCallback)) == null) {
            return false;
        }
        IDzPrinter.PrinterAddress printerAddress = (IDzPrinter.PrinterAddress) aVarA.b;
        int i = iActionCallback == ak ? 1 : 0;
        com.dothantech.common.w wVar = a;
        if (wVar.a()) {
            wVar.b("DzPrinter.reconnect(" + printerAddress + ", " + i + ")");
        }
        return sendMessage(16, i, aVarA);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean reconnectSync() {
        if (!reconnect()) {
            return false;
        }
        int i = n.c[getPrinterState().ordinal()];
        if (i != 1) {
            if (i == 2) {
            }
        }
        if (TextUtils.isEmpty(getPrinterInfo().deviceAddress) && IDzPrinter.Factory.getFirstPrinter() == null) {
            return false;
        }
        return waitPrinterState(IDzPrinter.PrinterState.Connected, 4500L);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public IDzPrinter.PrinterState getPrinterState() {
        IDzPrinter.PrinterState printerState;
        synchronized (this.LOCK$50ec9bf9) {
            printerState = this.aa;
        }
        return printerState;
    }

    @Override // com.dothantech.printer.IDzPrinter
    public int generatePageKey() {
        if (this.A <= 0) {
            this.A = new Random().nextInt(65532) + 1;
        }
        int i = this.A + 1;
        this.A = i;
        if (i >= 65535) {
            this.A = 1;
        }
        return this.A;
    }

    public static class c extends b {
        public final Bundle a;

        public c(Bitmap bitmap, Bundle bundle, IDzPrinter.IActionCallback iActionCallback) {
            super(bitmap, iActionCallback);
            this.a = bundle;
        }

        public c(aa aaVar, Bundle bundle, IDzPrinter.IActionCallback iActionCallback) {
            super(aaVar, iActionCallback);
            this.a = bundle;
        }
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean print(Bitmap bitmap, Bundle bundle) {
        return print(bitmap, bundle, (IDzPrinter.IActionCallback) null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean print(Bitmap bitmap, Bundle bundle, IDzPrinter.IActionCallback iActionCallback) {
        if (bitmap == null) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            if (!isValid()) {
                return false;
            }
            if (this.ac == null) {
                return false;
            }
            return sendMessage(256, new c(bitmap, bundle, iActionCallback));
        }
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean print(z zVar, Bundle bundle) {
        return print(zVar, bundle, (IDzPrinter.IActionCallback) null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean print(z zVar, Bundle bundle, IDzPrinter.IActionCallback iActionCallback) {
        if (zVar == null) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            if (!isValid()) {
                return false;
            }
            if (this.ac == null) {
                return false;
            }
            List<Bitmap> listA = zVar.a();
            if (listA == null || listA.size() <= 0) {
                return false;
            }
            Iterator<Bitmap> it = listA.iterator();
            while (it.hasNext()) {
                if (!print(it.next(), bundle, iActionCallback)) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean print(aa aaVar, Bundle bundle) {
        return print(aaVar, bundle, (IDzPrinter.IActionCallback) null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean print(aa aaVar, Bundle bundle, IDzPrinter.IActionCallback iActionCallback) {
        if (aaVar == null) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            if (!isValid()) {
                return false;
            }
            if (this.ac == null) {
                return false;
            }
            return sendMessage(256, new c(aaVar, bundle, iActionCallback));
        }
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean command(byte[] bArr) {
        return command(bArr, null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean command(byte[] bArr, IDzPrinter.IActionCallback iActionCallback) {
        if (bArr == null || bArr.length <= 0 || !isValid()) {
            return false;
        }
        com.dothantech.data.i.a aVar = new com.dothantech.data.i.a();
        if (aVar.a(bArr)) {
            return sendDataPackage(aVar, iActionCallback);
        }
        return false;
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean upgrade(String str) {
        return upgrade(str, null);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean upgrade(String str, IDzPrinter.IActionCallback iActionCallback) {
        if (!isValid()) {
            return false;
        }
        com.dothantech.data.l lVar = new com.dothantech.data.l();
        if (lVar.a(null, str) == com.dothantech.data.l.c.a && getPrinterInfo().hardwareFlags == lVar.a) {
            return sendDataPackage(lVar.b.get(0), iActionCallback);
        }
        return false;
    }

    @Override // com.dothantech.printer.IDzPrinter
    public void cancel() {
        cancel(256);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public void cancel(int i) {
        synchronized (this.LOCK$50ec9bf9) {
            if (isValid()) {
                synchronized (this.LOCK$50ec9bf9) {
                    this.Y |= i;
                }
                sendMessage(2, i);
            }
        }
    }

    public class f {
        public final IDzPrinter.PrinterAddress a;

        public f(DzPrinter dzPrinter, String str) {
            this(dzPrinter, new IDzPrinter.PrinterAddress(str, IDzPrinter.AddressType.SPP));
        }

        private f(DzPrinter dzPrinter, IDzPrinter.PrinterAddress printerAddress) {
            this.a = printerAddress;
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean bond(String str) {
        if (!TextUtils.isEmpty(str) && isValid()) {
            return sendMessage(65536, new f(this, str));
        }
        return false;
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean onNfcDiscovery(Intent intent) {
        if (intent != null && isValid()) {
            return sendMessage(32, intent);
        }
        return false;
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public com.dothantech.b.b.a getPrinterCapability() {
        com.dothantech.b.b.a aVar;
        synchronized (this.LOCK$50ec9bf9) {
            aVar = this.ag;
        }
        return aVar;
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public com.dothantech.data.k getPrinterManuInfo() {
        com.dothantech.data.k kVar;
        synchronized (this.LOCK$50ec9bf9) {
            kVar = this.ah;
        }
        return kVar;
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public IDzPrinter2.PrinterParam getPrinterParam() {
        IDzPrinter2.PrinterParam printerParam;
        synchronized (this.LOCK$50ec9bf9) {
            printerParam = this.ai;
        }
        return printerParam;
    }

    @Override // com.dothantech.printer.IDzPrinter
    public IDzPrinter.PrinterInfo getPrinterInfo() {
        IDzPrinter2.PrinterParam printerParam = getPrinterParam();
        return new IDzPrinter.PrinterInfo(printerParam.deviceType, printerParam.deviceName, printerParam.deviceVersion, printerParam.softwareVersion, printerParam.deviceAddress, printerParam.deviceAddrType, printerParam.printerDPI, printerParam.printerWidth, printerParam.manufacturer, printerParam.seriesName, printerParam.devIntName, printerParam.peripheralFlags, printerParam.hardwareFlags, printerParam.softwareFlags, printerParam.mcuId);
    }

    @Override // com.dothantech.printer.IDzPrinter
    public List<IDzPrinter.PrinterAddress> getDiscoveriedPrinterAddresses() {
        g gVar = this.g;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(gVar.a.values());
        return arrayList;
    }

    @Override // com.dothantech.printer.IDzPrinter
    public boolean waitPrinterState(IDzPrinter.PrinterState printerState, long j) {
        if (j >= 0) {
            j += SystemClock.uptimeMillis();
        }
        while (printerState != getPrinterState()) {
            long j2 = 100;
            if (j >= 0) {
                long jUptimeMillis = j - SystemClock.uptimeMillis();
                if (jUptimeMillis < 0) {
                    return false;
                }
                if (jUptimeMillis == 0) {
                    j2 = 1;
                } else if (jUptimeMillis <= 100) {
                    j2 = jUptimeMillis;
                }
            }
            this.ab.a(j2);
        }
        return true;
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean refreshPrinterParam() {
        synchronized (this.LOCK$50ec9bf9) {
            if (!isValid()) {
                return false;
            }
            if (this.ac == null) {
                return false;
            }
            return sendMessage(512);
        }
    }

    public static class e extends b {
        protected e(Bundle bundle, IDzPrinter.IActionCallback iActionCallback) {
            super(bundle, iActionCallback);
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean setPrinterParam(Bundle bundle) {
        return setPrinterParam(bundle, null);
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean setPrinterParam(Bundle bundle, IDzPrinter.IActionCallback iActionCallback) {
        if (bundle == null || bundle.size() <= 0) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            if (!isValid()) {
                return false;
            }
            if (this.ac == null) {
                return false;
            }
            return sendMessage(1024, new e(bundle, iActionCallback));
        }
    }

    public static class d extends b {
        public d(com.dothantech.data.i.a aVar, IDzPrinter.IActionCallback iActionCallback) {
            super(aVar, iActionCallback);
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean sendDataPackage(com.dothantech.data.i.a aVar) {
        return sendDataPackage(aVar, null);
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean sendDataPackage(com.dothantech.data.i.a aVar, IDzPrinter.IActionCallback iActionCallback) {
        if (aVar == null || aVar.c() <= 0) {
            return false;
        }
        return sendMessage(2048, new d(aVar, iActionCallback));
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean startDeviceDiscovery(IDzPrinter.AddressType addressType) {
        return startDeviceDiscovery(addressType, null);
    }

    @Override // com.dothantech.printer.IDzPrinter2
    public boolean startDeviceDiscovery(IDzPrinter.AddressType addressType, IDzPrinter.IActionCallback iActionCallback) {
        synchronized (this.LOCK$50ec9bf9) {
            if (!isValid()) {
                return false;
            }
            int i = n.d[addressType.ordinal()];
            if (i == 1) {
                return sendMessage(131072, 1, iActionCallback);
            }
            if (i == 2) {
                if (com.dothantech.common.a.f()) {
                    return sendMessage(131072, 2, iActionCallback);
                }
                return sendMessage(131072, 1, iActionCallback);
            }
            if (i != 3) {
                return false;
            }
            if (com.dothantech.common.a.f() && com.dothantech.b.s.a(ab.a.e, true)) {
                return sendMessage(131072, 2, iActionCallback);
            }
            return sendMessage(131072, 1, iActionCallback);
        }
    }

    @Override // com.dothantech.printer.IDzPrinter.IDzPrinterCallback
    public void onProgressInfo(IDzPrinter.ProgressInfo progressInfo, Object obj) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            wVar.b("onProgressInfo(%s, %s)", progressInfo, obj);
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD != null) {
            try {
                iDzPrinterCallbackD.onProgressInfo(progressInfo, obj);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter.IDzPrinterCallback
    public void onStateChange(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.PrinterState printerState) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            wVar.b("onStateChange(%s, %s)", printerAddress, printerState);
        }
        this.ab.c();
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD != null) {
            try {
                iDzPrinterCallbackD.onStateChange(printerAddress, printerState);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter.IDzPrinterCallback
    public void onPrintProgress(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.PrintData printData, IDzPrinter.PrintProgress printProgress, Object obj) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            if (printProgress == IDzPrinter.PrintProgress.Failed) {
                wVar.c("onPrintProgress(%s, %s, %s, %s)", printerAddress, printData, printProgress, obj);
            } else {
                wVar.b("onPrintProgress(%s, %s, %s, %s)", printerAddress, printData, printProgress, obj);
            }
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD != null) {
            try {
                iDzPrinterCallbackD.onPrintProgress(printerAddress, printData, printProgress, obj);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter.IDzPrinterCallback
    public void onPrinterDiscovery(IDzPrinter.PrinterAddress printerAddress, Object obj) {
        if (obj == IDzPrinter.GeneralProgress.Timeout && printerAddress == null) {
            obj = IDzPrinter.GeneralProgress.Failed;
        }
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            wVar.b("onPrinterDiscovery(%s, %s)", printerAddress, obj);
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD != null) {
            try {
                iDzPrinterCallbackD.onPrinterDiscovery(printerAddress, obj);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2.IDzPrinterCallback2
    public void onBondProgress(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.GeneralProgress generalProgress) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            int i = n.b[generalProgress.ordinal()];
            if (i == 3 || i == 5) {
                wVar.c("onBondProgress(%s, %s)", printerAddress, generalProgress);
            } else {
                wVar.b("onBondProgress(%s, %s)", printerAddress, generalProgress);
            }
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD instanceof IDzPrinter2.IDzPrinterCallback2) {
            try {
                ((IDzPrinter2.IDzPrinterCallback2) iDzPrinterCallbackD).onBondProgress(printerAddress, generalProgress);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2.IDzPrinterCallback2
    public void onSetParamProgress(IDzPrinter.PrinterAddress printerAddress, IDzPrinter.GeneralProgress generalProgress) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            int i = n.b[generalProgress.ordinal()];
            if (i == 3 || i == 5) {
                wVar.c("onSetParamProgress(%s, %s)", printerAddress, generalProgress);
            } else {
                wVar.b("onSetParamProgress(%s, %s)", printerAddress, generalProgress);
            }
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD instanceof IDzPrinter2.IDzPrinterCallback2) {
            try {
                ((IDzPrinter2.IDzPrinterCallback2) iDzPrinterCallbackD).onSetParamProgress(printerAddress, generalProgress);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2.IDzPrinterCallback2
    public void onSendDataProgress$6a46bbdb(com.dothantech.common.aa aaVar, IDzPrinter.GeneralProgress generalProgress) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            int i = n.b[generalProgress.ordinal()];
            if (i == 3 || i == 5) {
                wVar.c("onSendDataProgress(%s)", generalProgress);
            } else {
                wVar.b("onSendDataProgress(%s)", generalProgress);
            }
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD instanceof IDzPrinter2.IDzPrinterCallback2) {
            try {
                ((IDzPrinter2.IDzPrinterCallback2) iDzPrinterCallbackD).onSendDataProgress$6a46bbdb(this.L, generalProgress);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2.IDzPrinterCallback2
    public void onPrinterParamChanged(IDzPrinter.PrinterAddress printerAddress, IDzPrinter2.PrinterParam printerParam, IDzPrinter2.PrinterParam printerParam2) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            wVar.b("onPrinterParamChanged(%s, %s, %s)", printerAddress, printerParam, printerParam2);
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD instanceof IDzPrinter2.IDzPrinterCallback2) {
            try {
                ((IDzPrinter2.IDzPrinterCallback2) iDzPrinterCallbackD).onPrinterParamChanged(printerAddress, printerParam, printerParam2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.dothantech.printer.IDzPrinter2.IDzPrinterCallback2
    public void onPrinterManuInfoChanged(IDzPrinter.PrinterAddress printerAddress, com.dothantech.data.k kVar) {
        com.dothantech.common.w wVar = a;
        if (wVar.c()) {
            wVar.b("onPrinterManuInfoChanged(%s, %s)", printerAddress, kVar);
        }
        IDzPrinter.IDzPrinterCallback iDzPrinterCallbackD = d();
        if (iDzPrinterCallbackD instanceof IDzPrinter2.IDzPrinterCallback2) {
            try {
                ((IDzPrinter2.IDzPrinterCallback2) iDzPrinterCallbackD).onPrinterManuInfoChanged(this.l, kVar);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private IDzPrinter.IDzPrinterCallback d() {
        synchronized (this.LOCK$50ec9bf9) {
            if (!isValid()) {
                return null;
            }
            return this.Q;
        }
    }

    @Override // com.dothantech.common.WorkThread
    protected void init2() {
        com.dothantech.g.c cVar;
        UsbDevice usbDeviceB;
        super.init2();
        this.h = new o(this, "DzPrinter.MainFsm");
        this.i = new p(this, "DzPrinter.BondFsm");
        this.h.a(16777216);
        this.i.a(16777216);
        this.U = new q(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
        com.dothantech.b.s.a(this.P, this.U, intentFilter);
        synchronized (DzPrinter.class) {
            if (this == d && (cVar = s) != null && (usbDeviceB = cVar.b()) != null) {
                cVar.e(usbDeviceB);
            }
        }
    }

    @Override // com.dothantech.common.WorkThread
    protected void fini() {
        as asVar = this.i;
        if (asVar != null) {
            asVar.a(0);
            this.i = null;
        }
        as asVar2 = this.h;
        if (asVar2 != null) {
            asVar2.a(0);
            this.h = null;
        }
        BroadcastReceiver broadcastReceiver = this.U;
        if (broadcastReceiver != null) {
            com.dothantech.b.s.a(this.P, broadcastReceiver);
            this.U = null;
        }
        if (this.w != null) {
            com.dothantech.common.a.b.b(this.w);
        }
        synchronized (this.LOCK$50ec9bf9) {
            this.aa = IDzPrinter.PrinterState.Disconnected;
            this.P = null;
            this.Q = null;
        }
        super.fini();
    }

    @Override // com.dothantech.common.WorkThread
    protected boolean handleMessage(Message message) {
        IDzPrinter.PrinterInfo printerInfoValueOf;
        int i = message.what;
        if (i == 2) {
            synchronized (this.LOCK$50ec9bf9) {
                message.arg1 |= this.Y;
                this.Y = 0;
            }
        } else {
            if (i == 4 || i == 8 || i == 16) {
                if (message.arg1 != 1) {
                    this.af = null;
                }
            } else {
                if (i == 32) {
                    if ((message.obj instanceof Intent) && (printerInfoValueOf = IDzPrinter.PrinterInfo.valueOf((Intent) message.obj)) != null && printerInfoValueOf.deviceType > 0 && printerInfoValueOf.deviceType <= 63) {
                        postRunnableDelayed(new r(this, printerInfoValueOf), 600L);
                    }
                    return true;
                }
                if (i == 536870912) {
                    if (message.obj instanceof com.dothantech.data.f) {
                        this.V = (com.dothantech.data.f) message.obj;
                    }
                }
            }
            synchronized (this.LOCK$50ec9bf9) {
                if ((this.Y & message.what) != 0) {
                    a(message, IDzPrinter.GeneralProgress.Cancelled);
                    return true;
                }
            }
        }
        int iB = this.h.b(message.what, message.arg1, message.obj);
        if (iB != 2) {
            if (iB == 0 && message.what == 8388608 && (message.obj instanceof BluetoothSocket)) {
                com.dothantech.b.b.a((BluetoothSocket) message.obj);
            }
        } else {
            Message messageA = com.dothantech.a.a.a.C0005a.a(message);
            if (messageA != null) {
                if (this.aj == null) {
                    this.aj = new ArrayList<>();
                }
                this.aj.add(messageA);
            }
        }
        return true;
    }

    private void a(Message message, IDzPrinter.GeneralProgress generalProgress) {
        com.dothantech.common.w wVar = a;
        if (wVar.a()) {
            wVar.a("DzPrinter.onCancelMessage(%s)", message.toString());
        }
        if (message.obj instanceof b) {
            b bVar = (b) message.obj;
            if (bVar.c != null) {
                try {
                    bVar.c.onProgress(generalProgress, bVar.b);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        int i = message.what;
        if (i == 4 || i == 16) {
            if (message.obj instanceof a) {
                onStateChange(a((IDzPrinter.PrinterAddress) ((a) message.obj).b, false), IDzPrinter.PrinterState.Disconnected);
                return;
            }
            return;
        }
        if (i == 256) {
            if (this.l == null || !(message.obj instanceof c)) {
                return;
            }
            c cVar = (c) message.obj;
            onPrintProgress(this.l, new IDzPrinter.PrintData(cVar.b, cVar.a), IDzPrinter.PrintProgress.Failed, IDzPrinter.PrintFailReason.Cancelled);
            return;
        }
        if (i == 1024) {
            IDzPrinter.PrinterAddress printerAddress = this.l;
            if (printerAddress != null) {
                onSetParamProgress(printerAddress, generalProgress);
                return;
            }
            return;
        }
        if (i == 2048) {
            if (message.obj instanceof d) {
                onSendDataProgress$6a46bbdb(this.L, generalProgress);
            }
        } else if (i == 65536) {
            if (message.obj instanceof f) {
                onBondProgress(((f) message.obj).a, generalProgress);
            }
        } else if (i == 131072 || i == 262144) {
            onPrinterDiscovery(null, IDzPrinter.GeneralProgress.Cancelled);
        }
    }

    protected final void a(int i) {
        switch (i) {
            case 11:
                onProgressInfo(IDzPrinter.ProgressInfo.AdapterEnabling, Boolean.valueOf(this.i.b(1048576, 0, null) == 0 ? this.h.b(1048576, 0, null) != 0 : true));
                break;
            case 12:
                onProgressInfo(IDzPrinter.ProgressInfo.AdapterEnabled, Boolean.valueOf(this.i.b(2097152, 0, null) == 0 ? this.h.b(2097152, 0, null) != 0 : true));
                break;
            case 13:
                onProgressInfo(IDzPrinter.ProgressInfo.AdapterDisabled, Boolean.valueOf(this.i.b(3145728, 0, null) == 0 ? this.h.b(3145728, 0, null) != 0 : true));
                break;
        }
    }

    protected final void a(BluetoothDevice bluetoothDevice, int i, int i2) {
        if (i != 10000) {
            switch (i) {
                case 10:
                    this.h.a(16777216);
                    if (this.i.b(6291456, i2, bluetoothDevice) != 0) {
                        onProgressInfo(IDzPrinter.ProgressInfo.DeviceUnbonded, a(bluetoothDevice.getName(), com.dothantech.b.b.a(bluetoothDevice)));
                    }
                    break;
                case 11:
                    if (this.i.b(4194304, 0, bluetoothDevice) != 0) {
                        onProgressInfo(IDzPrinter.ProgressInfo.DeviceBonding, a(bluetoothDevice.getName(), com.dothantech.b.b.a(bluetoothDevice)));
                    }
                    break;
                case 12:
                    if (this.i.b(5242880, 0, bluetoothDevice) != 0) {
                        onProgressInfo(IDzPrinter.ProgressInfo.DeviceBonded, a(bluetoothDevice.getName(), com.dothantech.b.b.a(bluetoothDevice)));
                    }
                    break;
            }
            return;
        }
        com.dothantech.data.e eVar = this.f;
        if (eVar instanceof com.dothantech.b.e) {
            ((com.dothantech.b.e) eVar).b(515, 0, null);
        }
        this.F = false;
        this.h.b(7340032, 0, bluetoothDevice);
    }

    protected final int a(int i, int i2, Object obj) {
        if (i != 2) {
            if ((i & 983040) != i) {
                return 0;
            }
            this.i.b(i, i2, obj);
            return 0;
        }
        a(i2, IDzPrinter.GeneralProgress.Cancelled);
        if ((i2 & 983040) == 0) {
            return 0;
        }
        this.i.b(i, i2, obj);
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:177:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:179:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:182:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:184:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:187:0x03df  */
    /* JADX WARN: Code duplicated, block: B:189:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:190:0x03e6  */
    protected final int a(int i, int i2, int i3, Object obj) {
        byte b2;
        long j;
        switch (i) {
            case 16777216:
                return b(i2, i3, obj);
            case 33554432:
                return c(i2, i3, obj);
            case 268435456:
                return d(i2, i3, obj);
            case 268500992:
                if (i2 == 5242880) {
                    if (i3 != 0) {
                        this.ag = new com.dothantech.b.b.a();
                        IDzPrinter.PrinterAddress printerAddress = this.l;
                        if (printerAddress != null) {
                            com.dothantech.b.b.a(printerAddress.shownName, this.ag);
                        }
                        if (this.ae == IDzPrinter.AddressType.BLE) {
                            this.h.a(268632064);
                        } else {
                            this.h.a(268566528);
                        }
                    } else if (obj == IDzPrinter.GeneralProgress.Timeout) {
                        this.h.a(33554432);
                    } else {
                        this.h.a(16777216);
                    }
                    return 1;
                }
                switch (i2) {
                    case 2130706673:
                        this.i.a(16777216, 0, IDzPrinter.GeneralProgress.Cancelled);
                        this.i.a(33554432, 33554432);
                        this.h.a(65000L);
                        return 0;
                    case 2130706674:
                        this.h.f();
                        if (k()) {
                            this.i.a(16777216);
                        }
                        return 0;
                    case 2130706675:
                        a(IDzPrinter.GeneralProgress.Timeout, this.l);
                        this.h.a(33554432);
                        return 1;
                    default:
                        return 0;
                }
            case 268566528:
                return a(i2, obj);
            case 268632064:
                return b(i2, obj);
            case 268763136:
                switch (i2) {
                    case 2130706673:
                        this.h.b(10L);
                        return 0;
                    case 2130706674:
                        this.h.g();
                        return 0;
                    case 2130706675:
                    default:
                        return 0;
                    case 2130706676:
                        if (e()) {
                            this.f.a((com.dothantech.data.j.a) null);
                            this.h.a(270532608);
                        } else {
                            a(IDzPrinter.GeneralProgress.Failed, this.l);
                            this.h.a(16777216);
                        }
                        return 1;
                }
            case 270532608:
                if (i2 != 536870912) {
                    switch (i2) {
                        case 2130706673:
                            this.h.a(6000L);
                            this.h.b(1L);
                            this.z = -1;
                            this.x = 0;
                            break;
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                            break;
                        case 2130706675:
                            this.h.a(16777216);
                            return 1;
                        case 2130706676:
                            if (n) {
                                com.dothantech.data.f.b();
                                com.dothantech.data.f.c = false;
                                com.dothantech.data.i iVar = new com.dothantech.data.i();
                                if (!(iVar.a(ByteCompanionObject.MIN_VALUE) ? a(iVar, false) : false)) {
                                    this.h.a(16777216);
                                }
                            } else {
                                com.dothantech.data.f.a();
                                com.dothantech.data.f.c = false;
                                this.h.a(272629760);
                            }
                            return 1;
                    }
                } else if (this.V.d == -128) {
                    this.h.a(272629760);
                    return 1;
                }
                return 0;
            case 271581184:
                return c(i2);
            case 272629760:
                return d(i2);
            case 273678336:
                if (i2 != 268435456) {
                    switch (i2) {
                        case 2130706673:
                            this.h.a(6000L);
                            this.h.b(1L);
                            return 0;
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                            return 0;
                        case 2130706675:
                            c();
                            this.h.a(536936448, Boolean.TRUE);
                            return 1;
                        case 2130706676:
                            if (!f(110)) {
                                this.h.a(536936448, Boolean.TRUE);
                            }
                            return 1;
                        default:
                            return 0;
                    }
                }
                c();
                a(IDzPrinter.GeneralProgress.Success, this.l);
                if (com.dothantech.common.ab.f(this.ai.softwareVersion, "20220215") >= 0) {
                    f(16);
                }
                b(536936448);
                return 1;
            case 536870912:
                if (i2 != 4) {
                    if (i2 != 8) {
                        if (i2 == 16) {
                            this.h.a(16777216);
                            return 2;
                        }
                        if (i2 != 3145728) {
                            if (i2 != 9437184) {
                                switch (i2) {
                                    case 2130706673:
                                        a(IDzPrinter.PrinterState.Connected);
                                        this.E = 0;
                                        this.C = (byte) 0;
                                        this.D = true;
                                        if (q > 0) {
                                            com.dothantech.common.a.a(this.w);
                                        }
                                        break;
                                    case 2130706674:
                                        this.D = false;
                                        f();
                                        break;
                                    default:
                                        if ((65280 & i2) == i2) {
                                            return 2;
                                        }
                                        break;
                                }
                            } else if (a(obj)) {
                                this.h.a(33554432);
                                return 1;
                            }
                            return 0;
                        }
                    }
                    this.h.a(16777216);
                }
                return 1;
            case 536936448:
                switch (i2) {
                    case 4:
                        if (!(obj instanceof a)) {
                            return 4;
                        }
                        a aVar = (a) obj;
                        IDzPrinter.PrinterAddress printerAddressH = h();
                        if (printerAddressH == null) {
                            return 4;
                        }
                        if (printerAddressH.equals((IDzPrinter.PrinterAddress) aVar.b)) {
                            this.h.a(537919744, i2);
                            return 3;
                        }
                        this.h.a(16777216);
                        return 2;
                    case 8388608:
                        if (obj instanceof UsbDevice) {
                            if (!IDzPrinter.PrinterAddress.isUSB(h())) {
                                this.af = h().m204clone();
                                connect(new IDzPrinter.PrinterAddress((UsbDevice) obj), ak);
                            }
                            return 1;
                        }
                        return 0;
                    case 268435456:
                        c();
                        return 1;
                    case 805306368:
                        if (q > 0 && com.dothantech.common.a.e() != com.dothantech.common.a.b.Visible) {
                            postRunnableDelayed(new com.dothantech.printer.d(this), q);
                        }
                        return 1;
                    case 2130706673:
                        a(IDzPrinter.PrinterState.Connected);
                        this.h.b(2000L);
                        this.h.c(500L);
                        return 0;
                    case 2130706674:
                        this.h.g();
                        this.h.h();
                        return 0;
                    case 2130706676:
                        this.h.b(2000L);
                        if (a(65535, true) > 0) {
                            return 1;
                        }
                        if (q > 0) {
                            postRunnableDelayed(new com.dothantech.printer.d(this), q);
                        }
                        return 1;
                    case 2130706677:
                        if (this.D) {
                            f(132);
                            this.h.c(5000L);
                        }
                        return 1;
                    default:
                        if ((65280 & i2) == i2) {
                            this.h.a(537919744, i2);
                            return 2;
                        }
                        return 0;
                }
            case 537001984:
                if (i2 == 4 || i2 == 16) {
                    this.h.a(16777216);
                    return 2;
                }
                if (i2 != 8388608) {
                    if (i2 == 9437184) {
                        if ((obj instanceof UsbDevice) && a(obj)) {
                            this.h.a(16777216);
                        }
                        return 1;
                    }
                    if (i2 == 805306368) {
                        if (com.dothantech.common.a.e() == com.dothantech.common.a.b.Visible) {
                            this.h.a(16777216);
                            reconnect();
                        }
                        return 1;
                    }
                    if (i2 == 2130706673) {
                        f();
                        a(IDzPrinter.PrinterState.Disconnected);
                    } else if ((65280 & i2) == i2) {
                        this.h.a(16777216);
                        reconnect();
                        return 2;
                    }
                } else if (obj instanceof UsbDevice) {
                    if (!IDzPrinter.PrinterAddress.isUSB(h())) {
                        this.af = h().m204clone();
                        connect(new IDzPrinter.PrinterAddress((UsbDevice) obj), ak);
                    }
                    return 1;
                }
                return 0;
            case 537919744:
                if (i2 != 268435456) {
                    switch (i2) {
                        case 2130706673:
                            this.h.m = i3;
                            this.h.a(6000L);
                            this.h.b(1L);
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                        case 2130706675:
                            this.h.a(33554432);
                            return 1;
                        case 2130706676:
                            if (c(false)) {
                                this.h.b(300L);
                            } else {
                                this.h.a(33554432);
                            }
                            return 1;
                        default:
                            return (i2 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) == i2 ? 2 : 0;
                    }
                }
                c();
                if (this.h.m == 4) {
                    a(IDzPrinter.PrinterState.Connected2);
                } else {
                    if (a(65535, false) > 0) {
                        this.h.a(537920000);
                    }
                    return 1;
                }
                this.h.a(536936448);
                return 1;
            case 537920000:
                if (i2 == 256) {
                    this.h.a(537985536, i3, obj);
                    return 1;
                }
                if (i2 == 512) {
                    this.h.a(539033600, i3, obj);
                    return 1;
                }
                if (i2 == 1024) {
                    this.h.a(539099136, i3, obj);
                    return 1;
                }
                if (i2 != 2048) {
                    switch (i2) {
                        case 2130706673:
                            this.h.a(100L);
                            return 0;
                        case 2130706674:
                            this.h.f();
                            return 0;
                        case 2130706675:
                            this.h.a(536936448);
                            return 1;
                        default:
                            return 0;
                    }
                }
                this.h.a(538120448, i3, obj);
                return 1;
            case 537985024:
                if (i2 != 2) {
                    if (i2 == 8 || i2 == 3145728) {
                        a(IDzPrinter.PrintFailReason.Cancelled, i2);
                        return 1;
                    }
                    if (i2 != 9437184) {
                        switch (i2) {
                            case 2130706673:
                                a(IDzPrinter.PrinterState.Printing);
                                m();
                                byte b3 = this.C;
                                if (b3 >= 2 && b3 < 99) {
                                    this.C = (byte) (b3 + 1);
                                }
                                byte[] bArr = this.B;
                                if (bArr != null && ((bArr[0] != 0 || bArr[1] != 0 || bArr[2] != 0 || bArr[3] != 0) && (this.ai.deviceVersion.equals("2.4") || this.ai.deviceVersion.equals("2.5") || com.dothantech.common.ab.c(this.ai.deviceName).startsWith("MP58L-") || ((this.ai.deviceName.indexOf("-2018") > 0 && (SystemClock.uptimeMillis() & 16) <= 7) || ((this.ai.deviceAddress.startsWith("66:1") && (SystemClock.uptimeMillis() & 7) <= 2) || this.C > 20))))) {
                                    a(IDzPrinter.PrintFailReason.Cancelled, 8);
                                }
                                break;
                            case 2130706674:
                                a(IDzPrinter.GeneralProgress.Failed, this.H);
                                b(false);
                                this.J = null;
                                this.I = null;
                                this.H = null;
                                this.L = null;
                                this.M = 0;
                                break;
                        }
                    } else {
                        if (a(obj)) {
                            a(IDzPrinter.PrintFailReason.Other, i2);
                        }
                        return 1;
                    }
                } else if ((i3 & 256) != 0) {
                    a(IDzPrinter.PrintFailReason.Cancelled, i2);
                    return 1;
                }
                return 0;
            case 537985536:
                if (i2 != 268435456) {
                    switch (i2) {
                        case 2130706673:
                            if (obj instanceof c) {
                                c cVar = (c) obj;
                                this.Z = cVar.c;
                                this.J = cVar.a;
                                this.I = cVar.b;
                                Bundle bundle = this.J;
                                if (bundle == null || !bundle.containsKey(IDzPrinter.PrintParamName.GAP_TYPE)) {
                                    this.h.a(537986304);
                                } else {
                                    com.dothantech.data.i iVar2 = new com.dothantech.data.i();
                                    if ((iVar2.a((byte) 66) && iVar2.a((byte) 119, (byte) 0, (byte) 0)) ? a(iVar2, false) : false) {
                                        this.h.a(5000L);
                                    } else {
                                        a(IDzPrinter.PrintFailReason.Other, 0);
                                    }
                                }
                            } else {
                                a(IDzPrinter.PrintFailReason.Other, 0);
                            }
                            return 0;
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                            return 0;
                        case 2130706675:
                            a(IDzPrinter.PrintFailReason.Timeout, 0);
                            return 1;
                        case 2130706676:
                            this.h.a(537986304);
                            return 1;
                        default:
                            return 0;
                    }
                }
                int i4 = this.J.getInt(IDzPrinter.PrintParamName.GAP_TYPE);
                if (this.ai.gapType == i4) {
                    this.h.a(537986304);
                } else {
                    com.dothantech.data.i iVar3 = new com.dothantech.data.i();
                    if (!iVar3.a((byte) 66, (byte) i4) ? false : a(iVar3, false)) {
                        this.h.b(250L);
                        this.h.f();
                    } else {
                        a(IDzPrinter.PrintFailReason.Other, 0);
                    }
                }
                return 1;
            case 537986304:
                if (i2 != 268435456) {
                    switch (i2) {
                        case 2130706673:
                            this.h.b(0L);
                            return 0;
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                            return 0;
                        case 2130706675:
                            a(IDzPrinter.PrintFailReason.Timeout, 0);
                            return 1;
                        case 2130706676:
                            if (!d(false)) {
                                a(IDzPrinter.PrintFailReason.Other, 0);
                            } else {
                                this.h.a(5000L);
                            }
                            return 1;
                        default:
                            return 0;
                    }
                }
                byte b4 = this.y;
                if (b4 == 30 || b4 == 33 || b4 == 39) {
                    this.h.b(100L);
                } else if (!a(b4)) {
                    if (this.z >= 0) {
                        Bundle bundle2 = this.J;
                        if (bundle2 != null && bundle2.containsKey(IDzPrinter.PrintParamName.PAGE_KEY)) {
                            this.A = this.J.getInt(IDzPrinter.PrintParamName.PAGE_KEY);
                        } else {
                            this.A = generatePageKey();
                            if (this.J == null) {
                                this.J = new Bundle();
                            }
                        }
                        this.J.putInt(IDzPrinter.PrintParamName.PAGE_KEY, this.A);
                    }
                    this.H = new IDzPrinter.PrintData(this.I, this.J, 0, this.A);
                    a(IDzPrinter.GeneralProgress.Start, this.H);
                    onPrintProgress(this.l, this.H, IDzPrinter.PrintProgress.Connected, this.l);
                    if (this.H.printObj instanceof Bitmap) {
                        com.dothantech.data.a aVar2 = new com.dothantech.data.a(this.ag, this.ai);
                        aVar2.a((Bitmap) this.H.printObj, this.J);
                        this.L = aVar2.b();
                    } else {
                        if (this.H.printObj instanceof aa) {
                            new com.dothantech.data.h((aa) this.H.printObj, this.J);
                        }
                        this.L = null;
                    }
                    com.dothantech.common.aa aaVar = this.L;
                    if (aaVar != null && !aaVar.a()) {
                        Bundle bundle3 = this.J;
                        int i5 = bundle3 == null ? 1 : bundle3.getInt(IDzPrinter.PrintParamName.PRINT_COPIES, 1);
                        this.M = i5;
                        if (i5 <= 0) {
                            this.M = 1;
                        }
                        this.N = -1;
                    } else {
                        a(IDzPrinter.PrintFailReason.Other, 0);
                    }
                    this.h.a(537989632);
                }
                return 1;
            case 537989376:
                switch (i2) {
                    case 10485760:
                        if (i3 != 0) {
                            this.h.b(0L);
                        } else {
                            a(IDzPrinter.PrintFailReason.Other, 0);
                        }
                        return 1;
                    case 2130706673:
                    case 2130706676:
                        com.dothantech.common.aa aaVar2 = this.L;
                        if (aaVar2 == null || aaVar2.a()) {
                            this.h.a(537993472);
                        } else {
                            com.dothantech.data.e eVar = this.f;
                            if ((eVar instanceof com.dothantech.data.e.a) && ((com.dothantech.data.e.a) eVar).e() == com.dothantech.data.e.a.EnumC0010a.a) {
                                this.h.b(5L);
                            } else if (this.x >= this.L.d()) {
                                int i6 = this.N;
                                if (i6 < 0) {
                                    int i7 = -i6;
                                    this.N = i7;
                                    IDzPrinter.PrintData printDataCloneWith = this.H.cloneWith(i7, this.A);
                                    this.H = printDataCloneWith;
                                    onPrintProgress(this.l, printDataCloneWith, IDzPrinter.PrintProgress.StartCopy, Integer.valueOf(this.N));
                                }
                                if (a(this.L)) {
                                    this.h.b(0L);
                                } else {
                                    a(IDzPrinter.PrintFailReason.Other, 0);
                                }
                            } else {
                                this.h.a(537989632);
                            }
                        }
                        return 1;
                    case 2130706674:
                        this.h.g();
                    default:
                        return 0;
                }
                break;
            case 537989632:
                if (i2 == 268435456 || i2 == 1073741824) {
                    if (l()) {
                        this.x = 50000;
                    }
                    b2 = this.y;
                    if (b2 >= 12) {
                        a(b2);
                        return 1;
                    }
                    if (this.x >= this.L.d()) {
                        this.h.a(537989376);
                    } else {
                        as asVar = this.h;
                        if (i2 == 2130706673) {
                            j = 2;
                        } else {
                            j = 50;
                        }
                        asVar.b(j);
                        this.h.a(5000L);
                    }
                } else {
                    switch (i2) {
                        case 2130706673:
                            if (l()) {
                                this.x = 50000;
                            }
                            b2 = this.y;
                            if (b2 >= 12) {
                                a(b2);
                                return 1;
                            }
                            if (this.x >= this.L.d()) {
                                this.h.a(537989376);
                            } else {
                                as asVar2 = this.h;
                                if (i2 == 2130706673) {
                                    j = 2;
                                } else {
                                    j = 50;
                                }
                                asVar2.b(j);
                                this.h.a(5000L);
                            }
                            break;
                            break;
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                            break;
                        case 2130706675:
                            a(IDzPrinter.PrintFailReason.Timeout, 0);
                            return 1;
                        case 2130706676:
                            com.dothantech.data.e eVar2 = this.f;
                            if ((eVar2 instanceof com.dothantech.data.e.a) && ((com.dothantech.data.e.a) eVar2).e() != com.dothantech.data.e.a.EnumC0010a.c) {
                                this.h.b(5L);
                            } else if (c(false)) {
                                this.h.b(200L);
                            } else {
                                a(IDzPrinter.PrintFailReason.Other, 0);
                            }
                            return 1;
                    }
                }
                return 0;
            case 537993472:
                if (i2 != 268435456) {
                    switch (i2) {
                        case 2130706673:
                            a(IDzPrinter.GeneralProgress.Info, this.H);
                            onPrintProgress(this.l, this.H, IDzPrinter.PrintProgress.DataEnded, Integer.valueOf(this.N));
                            this.h.b(5L);
                            this.h.a(5000L);
                            return 0;
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                            this.h.h();
                            return 0;
                        case 2130706675:
                            a(IDzPrinter.PrintFailReason.Timeout, 0);
                            return 1;
                        case 2130706676:
                            com.dothantech.data.e eVar3 = this.f;
                            if ((eVar3 instanceof com.dothantech.data.e.a) && ((com.dothantech.data.e.a) eVar3).e() != com.dothantech.data.e.a.EnumC0010a.c) {
                                this.h.b(5L);
                            } else if (c(false)) {
                                this.h.b(300L);
                            } else {
                                a(IDzPrinter.PrintFailReason.Other, 0);
                            }
                            return 1;
                        case 2130706677:
                            if (this.N >= this.M) {
                                a(IDzPrinter.GeneralProgress.Success, this.H);
                                onPrintProgress(this.l, this.H, IDzPrinter.PrintProgress.Success, Integer.valueOf(this.N));
                                this.h.a(536936448);
                            } else if (!a(this.y)) {
                                a(IDzPrinter.PrintFailReason.Other, 0);
                            }
                            return 1;
                        default:
                            return 0;
                    }
                }
                byte b5 = this.y;
                if (b5 == 1 || b5 == 2) {
                    this.h.a(5000L);
                    this.h.b(300L);
                    this.h.h();
                } else if (b5 == 30 || b5 == 33 || b5 == 39) {
                    this.h.a(5000L);
                    this.h.b(300L);
                    if (!this.h.j()) {
                        this.h.c(PreConnectManager.CONNECT_INTERNAL);
                    }
                } else if (!a(b5)) {
                    int i8 = this.A;
                    int i9 = ((-65536) & i8) | ((i8 & 255) << 8) | ((i8 >> 8) & 255);
                    int i10 = this.z;
                    if (i10 >= 0 && i10 != i8 && i10 != i9) {
                        this.h.b(300L);
                        this.h.h();
                    } else {
                        a(IDzPrinter.GeneralProgress.Success, this.H);
                        onPrintProgress(this.l, this.H, IDzPrinter.PrintProgress.Success, Integer.valueOf(this.N));
                        if (this.N >= this.M) {
                            if (a(256, false) > 0) {
                                this.h.a(537920000);
                            } else {
                                this.h.a(536936448);
                            }
                        } else {
                            this.L.c();
                            this.N = -(this.N + 1);
                            this.h.a(537989632);
                        }
                    }
                }
                return 1;
            case 538116096:
                if (i2 != 2) {
                    if (i2 == 8 || i2 == 3145728) {
                        a(IDzPrinter.GeneralProgress.Cancelled, this.L);
                        onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Cancelled);
                        this.h.a(16777216);
                        return 1;
                    }
                    if (i2 != 9437184) {
                        switch (i2) {
                            case 2130706673:
                                a(IDzPrinter.PrinterState.Working);
                                m();
                                if (obj instanceof d) {
                                    d dVar = (d) obj;
                                    this.Z = dVar.c;
                                    this.L = new com.dothantech.data.i.c((com.dothantech.data.i.a) dVar.b);
                                } else {
                                    this.L = null;
                                }
                                break;
                            case 2130706674:
                                a(IDzPrinter.GeneralProgress.Failed, this.L);
                                b(false);
                                this.L = null;
                                break;
                        }
                    } else {
                        if (a(obj)) {
                            a(IDzPrinter.GeneralProgress.Failed, this.L);
                            onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Failed);
                        }
                        this.h.a(33554432);
                        return 1;
                    }
                } else if ((i3 & 2048) != 0) {
                    a(IDzPrinter.GeneralProgress.Cancelled, this.L);
                    onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Cancelled);
                    this.h.a(536936448);
                    return 1;
                }
                return 0;
            case 538120448:
                switch (i2) {
                    case 10485760:
                        if (i3 != 0) {
                            this.h.b(0L);
                        } else {
                            a(IDzPrinter.GeneralProgress.Failed, this.L);
                            onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Failed);
                            this.h.a(536936448);
                        }
                        return 1;
                    case 2130706673:
                        com.dothantech.common.aa aaVar3 = this.L;
                        if (aaVar3 == null || aaVar3.a()) {
                            this.h.a(536936448);
                        } else {
                            this.h.b(0L);
                        }
                        return 0;
                    case 2130706674:
                        this.h.g();
                        return 0;
                    case 2130706676:
                        com.dothantech.common.aa aaVar4 = this.L;
                        if (aaVar4 == null || aaVar4.a()) {
                            a(IDzPrinter.GeneralProgress.Info, this.L);
                            if (this.Z instanceof IDzPrinter.IActionWithResponseCallback) {
                                this.h.a(538120960);
                            } else {
                                a(IDzPrinter.GeneralProgress.Success, this.L);
                                onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Success);
                                this.h.a(536936448);
                            }
                        } else {
                            com.dothantech.data.e eVar4 = this.f;
                            if ((eVar4 instanceof com.dothantech.data.e.a) && ((com.dothantech.data.e.a) eVar4).e() == com.dothantech.data.e.a.EnumC0010a.a) {
                                this.h.b(5L);
                            } else if (this.x >= this.L.d()) {
                                if (this.L.b()) {
                                    a(IDzPrinter.GeneralProgress.Start, this.L);
                                    onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Start);
                                }
                                if (a(this.L)) {
                                    this.h.b(0L);
                                } else {
                                    a(IDzPrinter.GeneralProgress.Failed, this.L);
                                    onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Failed);
                                    this.h.a(536936448);
                                }
                            } else {
                                this.h.a(538120704);
                            }
                        }
                        return 1;
                    default:
                        return 0;
                }
            case 538120704:
                if (i2 != 268435456 && i2 != 1073741824) {
                    switch (i2) {
                        case 2130706673:
                            break;
                        case 2130706674:
                            this.h.f();
                            this.h.g();
                            return 0;
                        case 2130706675:
                            a(IDzPrinter.GeneralProgress.Timeout, this.L);
                            onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Timeout);
                            this.h.a(536936448);
                            return 1;
                        case 2130706676:
                            com.dothantech.data.e eVar5 = this.f;
                            if ((eVar5 instanceof com.dothantech.data.e.a) && ((com.dothantech.data.e.a) eVar5).e() != com.dothantech.data.e.a.EnumC0010a.c) {
                                this.h.b(5L);
                            } else if (c(false)) {
                                this.h.b(100L);
                            } else {
                                a(IDzPrinter.GeneralProgress.Failed, this.L);
                                onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Failed);
                                this.h.a(536936448);
                            }
                            return 1;
                        default:
                            return 0;
                    }
                }
                if (l()) {
                    this.x = 50000;
                }
                if (this.x >= this.L.d()) {
                    this.h.a(538120448);
                } else {
                    this.h.b(i2 == 2130706673 ? 2L : 50L);
                    this.h.a(60000L);
                }
                return 1;
            case 538120960:
                return e(i2);
            case 539033600:
                return a(i2, i3);
            case 539099136:
                return e(i2, i3, obj);
            default:
                return 0;
        }
    }

    private void a(a aVar, int i) {
        IDzPrinter.AddressType addressType;
        BluetoothDevice bluetoothDeviceC;
        BluetoothDevice bluetoothDeviceC2;
        synchronized (this.LOCK$50ec9bf9) {
            this.Z = aVar.c;
            addressType = aVar.a;
            this.ae = addressType;
            IDzPrinter.PrinterAddress printerAddressA = a((IDzPrinter.PrinterAddress) aVar.b, false);
            this.l = printerAddressA;
            this.ai = com.dothantech.data.d.a(printerAddressA);
        }
        int i2 = n.d[addressType.ordinal()];
        if (i2 == 1) {
            IDzPrinter.PrinterAddress printerAddress = this.l;
            if (printerAddress != null && (bluetoothDeviceC = com.dothantech.b.b.c(printerAddress.macAddress)) != null && bluetoothDeviceC.getType() == 2) {
                com.dothantech.b.b.e(bluetoothDeviceC);
            }
            this.h.a(268500992, i);
            return;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                return;
            }
            this.h.a(268763136, i);
        } else {
            IDzPrinter.PrinterAddress printerAddress2 = this.l;
            if (printerAddress2 != null && (bluetoothDeviceC2 = com.dothantech.b.b.c(printerAddress2.macAddress)) != null && bluetoothDeviceC2.getType() == 1) {
                com.dothantech.b.b.e(bluetoothDeviceC2);
            }
            this.h.a(268500992, i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int b(int i, int i2, Object obj) {
        IDzPrinter.PrinterAddress printerAddress;
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.c != null) {
                try {
                    bVar.c.onProgress(IDzPrinter.GeneralProgress.Failed, bVar.b);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        int i3 = 0;
        if (i == 4 || i == 16) {
            if (!(obj instanceof a)) {
                return 4;
            }
            a aVar = (a) obj;
            if (i == 16 && i2 != 0) {
                i3 = 1;
            }
            a(aVar, i3);
            return 3;
        }
        if (i == 256) {
            IDzPrinter.PrinterAddress printerAddress2 = this.l;
            if (printerAddress2 != null && (obj instanceof c)) {
                c cVar = (c) obj;
                onPrintProgress(printerAddress2, new IDzPrinter.PrintData(cVar.b, cVar.a), IDzPrinter.PrintProgress.Failed, IDzPrinter.PrintFailReason.Other);
            }
            return 4;
        }
        if (i == 1024) {
            IDzPrinter.PrinterAddress printerAddress3 = this.l;
            if (printerAddress3 != null) {
                onSetParamProgress(printerAddress3, IDzPrinter.GeneralProgress.Failed);
            }
            return 4;
        }
        if (i == 2048) {
            if (obj instanceof d) {
                onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Failed);
            }
            return 4;
        }
        if (i != 8388608) {
            if (i != 2130706676) {
                switch (i) {
                    case 2130706673:
                        com.dothantech.common.a.b.b(this.w);
                        a(IDzPrinter.PrinterState.Disconnected);
                        this.Z = null;
                        this.T = null;
                        this.l = null;
                        this.E = 0;
                        this.ah = null;
                        this.h.b(10L);
                        break;
                    case 2130706674:
                        this.h.g();
                        break;
                }
            } else {
                if (a(65535, true) <= 0 && (printerAddress = this.af) != null) {
                    connect(printerAddress);
                    this.af = null;
                }
                return 1;
            }
        } else if (obj instanceof UsbDevice) {
            connect(new IDzPrinter.PrinterAddress((UsbDevice) obj));
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00f1  */
    private int c(int i, int i2, Object obj) {
        int i3;
        int i4 = 0;
        if (i != 2) {
            if (i != 4) {
                if (i != 8) {
                    if (i != 16) {
                        if (i != 3145728) {
                            if (i != 8388608) {
                                if (i != 2130706676) {
                                    switch (i) {
                                        case 2130706673:
                                            com.dothantech.common.a.i();
                                            if (!this.F) {
                                                a(IDzPrinter.PrinterState.Disconnected);
                                            } else {
                                                if (this.E == 0) {
                                                    a(IDzPrinter.PrinterState.Disconnected);
                                                }
                                                ArrayList<Message> arrayList = this.aj;
                                                if (arrayList == null) {
                                                    i3 = this.E;
                                                    if (i3 < G.length) {
                                                        a.a("Pending reconnect %d", Integer.valueOf(i3));
                                                        this.h.b(G[this.E] * 1000);
                                                        this.E++;
                                                    }
                                                } else {
                                                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                                                        if ((this.aj.get(size).what & MotionEventCompat.ACTION_POINTER_INDEX_MASK) != 0) {
                                                            if (this.E <= 0) {
                                                                this.h.b(500L);
                                                                this.E++;
                                                            } else {
                                                                a(MotionEventCompat.ACTION_POINTER_INDEX_MASK, IDzPrinter.GeneralProgress.Timeout);
                                                                this.h.b(500L);
                                                                this.E = 0;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    i3 = this.E;
                                                    if (i3 < G.length) {
                                                        a.a("Pending reconnect %d", Integer.valueOf(i3));
                                                        this.h.b(G[this.E] * 1000);
                                                        this.E++;
                                                    }
                                                }
                                            }
                                            break;
                                        case 2130706674:
                                            this.h.g();
                                            break;
                                        default:
                                            if ((65280 & i) == i) {
                                                synchronized (this.LOCK$50ec9bf9) {
                                                    if (this.ac != null && reconnect()) {
                                                        return 2;
                                                    }
                                                    IDzPrinter.PrinterAddress printerAddressH = h();
                                                    if (printerAddressH != null) {
                                                        if (obj instanceof b) {
                                                            b bVar = (b) obj;
                                                            if (bVar.c != null) {
                                                                try {
                                                                    bVar.c.onProgress(IDzPrinter.GeneralProgress.Failed, bVar.b);
                                                                } catch (Throwable th) {
                                                                    th.printStackTrace();
                                                                }
                                                            }
                                                        }
                                                        if (i != 256) {
                                                            if (i == 1024) {
                                                                onSetParamProgress(printerAddressH, IDzPrinter.GeneralProgress.Failed);
                                                            } else if (i == 2048 && (obj instanceof d)) {
                                                                onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Failed);
                                                            }
                                                        } else if (obj instanceof c) {
                                                            c cVar = (c) obj;
                                                            onPrintProgress(printerAddressH, new IDzPrinter.PrintData(cVar.b, cVar.a), IDzPrinter.PrintProgress.Failed, IDzPrinter.PrintFailReason.Other);
                                                        }
                                                        break;
                                                    }
                                                    return 4;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    if (IDzPrinter.PrinterAddress.isUSB(g())) {
                                        this.h.a(16777216);
                                    } else if (this.i.b(134217728) || !com.dothantech.b.b.a() || BluetoothAdapter.getDefaultAdapter().isDiscovering() || com.dothantech.common.a.e() != com.dothantech.common.a.b.Visible) {
                                        this.h.b(500L);
                                    } else {
                                        reconnect(ak);
                                    }
                                    return 1;
                                }
                            } else if (obj instanceof UsbDevice) {
                                IDzPrinter.PrinterAddress printerAddressG = g();
                                if (printerAddressG != null) {
                                    this.af = printerAddressG.m204clone();
                                }
                                connect(new IDzPrinter.PrinterAddress((UsbDevice) obj), ak);
                                return 1;
                            }
                        }
                    }
                }
                this.h.a(16777216);
                return 3;
            }
            if (!(obj instanceof a)) {
                return 4;
            }
            a aVar = (a) obj;
            if (i == 16 && i2 != 0) {
                i4 = 1;
            }
            a(aVar, i4);
            return 3;
        }
        if ((i2 & 20) != 0) {
            this.h.a(16777216);
            return 3;
        }
        return 0;
    }

    private int d(int i, int i2, Object obj) {
        if (i == 2) {
            if ((i2 & 20) != 0) {
                this.h.a(16777216);
                a(IDzPrinter.GeneralProgress.Cancelled, this.l);
            }
            return 1;
        }
        if (i == 4) {
            if (!(obj instanceof a)) {
                return 4;
            }
            a aVar = (a) obj;
            synchronized (this.LOCK$50ec9bf9) {
                if (this.l.equals((IDzPrinter.PrinterAddress) aVar.b)) {
                    a(IDzPrinter.GeneralProgress.Success2, this.l);
                    this.Z = aVar.c;
                    a(IDzPrinter.PrinterState.Connecting);
                    a(IDzPrinter.GeneralProgress.Start, this.l);
                    return 3;
                }
                this.h.a(33554432);
                return 2;
            }
        }
        if (i == 8 || i == 3145728) {
            this.h.a(16777216);
            return 1;
        }
        if (i == 8388608) {
            if (!(obj instanceof UsbDevice)) {
                return 0;
            }
            if (!IDzPrinter.PrinterAddress.isUSB(h())) {
                this.af = h().m204clone();
                connect(new IDzPrinter.PrinterAddress((UsbDevice) obj), ak);
            }
            return 1;
        }
        if (i != 9437184) {
            switch (i) {
                case 2130706673:
                    synchronized (this.LOCK$50ec9bf9) {
                        if (!this.l.equals(this.ai.deviceAddress)) {
                            this.ai = com.dothantech.data.d.a(this.l);
                        }
                        break;
                    }
                    if (i2 != 1) {
                        a(IDzPrinter.PrinterState.Connecting);
                        a(IDzPrinter.GeneralProgress.Start, this.l);
                    }
                    this.F = true;
                    return 0;
                case 2130706674:
                    f();
                    a(IDzPrinter.GeneralProgress.Failed, this.l);
                    return 0;
                default:
                    if ((65280 & i) == i) {
                        return 2;
                    }
                    if ((i & 983040) == 0) {
                        return 0;
                    }
                    this.h.a(33554432);
                    this.i.b(2, 983040, null);
                    return 2;
            }
        }
        if (!a(obj)) {
            return 0;
        }
        this.h.a(33554432);
        return 1;
    }

    private int a(int i, Object obj) {
        if (i == 7340032) {
            this.h.a(30000L);
            return 1;
        }
        if (i != 8388608) {
            switch (i) {
                case 2130706673:
                    this.h.b(10L);
                    return 0;
                case 2130706674:
                    this.h.f();
                    this.h.g();
                    synchronized (this.LOCK$50ec9bf9) {
                        this.e = null;
                        break;
                    }
                    return 0;
                case 2130706675:
                    a(IDzPrinter.GeneralProgress.Timeout, this.l);
                    this.h.a(33554432);
                    return 1;
                case 2130706676:
                    Thread thread = new Thread(new s(this));
                    synchronized (this.LOCK$50ec9bf9) {
                        this.e = thread;
                        break;
                    }
                    thread.start();
                    this.h.a(30000L);
                    return 1;
                default:
                    return 0;
            }
        }
        if (!(obj instanceof BluetoothSocket)) {
            return 0;
        }
        try {
            t tVar = new t(this, (BluetoothSocket) obj);
            this.f = tVar;
            tVar.a((com.dothantech.data.j.a) null);
            this.h.a(270532608);
        } catch (IOException e2) {
            e2.printStackTrace();
            this.f = null;
            this.h.a(33554432);
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int b(int i, Object obj) {
        String str;
        if (i == 7340032) {
            this.h.a(30000L);
            return 1;
        }
        if (i != 8388608) {
            switch (i) {
                case 2130706673:
                    this.h.b(10L);
                    break;
                case 2130706674:
                    this.h.f();
                    this.h.g();
                    break;
                case 2130706675:
                    a(IDzPrinter.GeneralProgress.Timeout, this.l);
                    this.h.a(33554432);
                    return 1;
                case 2130706676:
                    synchronized (this.LOCK$50ec9bf9) {
                        IDzPrinter.PrinterAddress printerAddress = this.l;
                        str = printerAddress != null ? printerAddress.macAddress : null;
                        break;
                    }
                    u uVar = new u(this, this.P);
                    if (com.dothantech.common.ab.a((CharSequence) str) ? false : uVar.a(BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str))) {
                        this.f = uVar;
                        this.h.a(PreConnectManager.CONNECT_INTERNAL);
                    } else {
                        a(IDzPrinter.GeneralProgress.Failed, this.l);
                        this.h.a(33554432);
                    }
                    return 1;
            }
        } else if (obj instanceof IDzPrinter.PrinterAddress) {
            if (a(obj)) {
                this.f.a((com.dothantech.data.j.a) null);
                this.h.a(270532608);
            }
            return 1;
        }
        return 0;
    }

    private boolean e() {
        com.dothantech.g.c cVarB;
        UsbDeviceConnection usbDeviceConnectionA = null;
        try {
            IDzPrinter.PrinterAddress printerAddressH = h();
            if (!IDzPrinter.PrinterAddress.isUSB(printerAddressH) || (cVarB = b()) == null) {
                return false;
            }
            UsbDevice usbDeviceA = cVarB.a(printerAddressH.macAddress, true);
            if (usbDeviceA == null) {
                usbDeviceA = cVarB.b();
            }
            if (usbDeviceA == null || (usbDeviceConnectionA = com.dothantech.g.c.a(cVarB.a, usbDeviceA)) == null) {
                return false;
            }
            com.dothantech.g.a.C0011a c0011aA = com.dothantech.g.a.a(usbDeviceA);
            if (c0011aA != null && (c0011aA.c != null || c0011aA.e != null)) {
                IDzPrinter.PrinterAddress printerAddress = new IDzPrinter.PrinterAddress(usbDeviceA);
                synchronized (this.LOCK$50ec9bf9) {
                    this.l = printerAddress;
                    this.ai = com.dothantech.data.d.a(printerAddress);
                }
                this.f = new x(this, usbDeviceA, usbDeviceConnectionA, c0011aA);
                return true;
            }
            com.dothantech.g.c.a(usbDeviceConnectionA);
            return false;
        } catch (Throwable th) {
            com.dothantech.g.c.a(usbDeviceConnectionA);
            com.dothantech.g.a.a.f(th.getMessage());
            return false;
        }
    }

    private void b(int i) {
        com.dothantech.data.e eVar = this.f;
        this.f = null;
        this.h.a(536936448, Boolean.TRUE);
        this.f = eVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int c(int i) {
        if (i != 268435456) {
            switch (i) {
                case 2130706673:
                    synchronized (this.LOCK$50ec9bf9) {
                        this.m = this.ai.m206clone();
                        break;
                    }
                    this.h.a(6000L);
                    this.h.b(1L);
                    return 0;
                case 2130706674:
                    this.h.f();
                    this.h.g();
                    return 0;
                case 2130706675:
                    this.h.a(16777216);
                    return 1;
                case 2130706676:
                    if (f(0)) {
                        this.h.b(1300L);
                    } else {
                        this.h.a(16777216);
                    }
                    return 1;
                default:
                    return 0;
            }
        }
        if (this.ag.a == 0) {
            this.h.a(16777216);
        } else {
            this.h.a(272629760);
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int d(int i) {
        if (i != 268435456) {
            switch (i) {
                case 2130706673:
                    com.dothantech.data.f.c = false;
                    synchronized (this.LOCK$50ec9bf9) {
                        this.m = this.ai.m206clone();
                        break;
                    }
                    this.h.a(6000L);
                    this.h.b(1L);
                    return 0;
                case 2130706674:
                    this.h.f();
                    this.h.g();
                    return 0;
                case 2130706675:
                    this.h.a(16777216);
                    return 1;
                case 2130706676:
                    if (f(1)) {
                        this.h.b(1300L);
                    } else {
                        this.h.a(16777216);
                    }
                    return 1;
                default:
                    return 0;
            }
        }
        if (o && this.m.printerLocateArea != 0) {
            if (Pattern.compile(p).matcher(String.valueOf((char) this.m.printerLocateArea)).matches()) {
                if (com.dothantech.data.f.c()) {
                    this.h.a(273678336);
                } else {
                    c();
                    a(IDzPrinter.GeneralProgress.Success, this.l);
                    b(536936448);
                }
            } else {
                onProgressInfo(IDzPrinter.ProgressInfo.DeviceLocateWrong, h());
                this.h.a(16777216);
            }
        } else if (com.dothantech.data.f.c()) {
            this.h.a(273678336);
        } else {
            c();
            a(IDzPrinter.GeneralProgress.Success, this.l);
            b(536936448);
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int a(int i, int i2) {
        if (i != 2) {
            if (i != 512) {
                if (i != 268435456) {
                    switch (i) {
                        case 2130706673:
                            synchronized (this.LOCK$50ec9bf9) {
                                this.m = this.ai.m206clone();
                                break;
                            }
                            if (!f(com.dothantech.data.f.c() ? 127 : 1)) {
                                this.h.a(536936448);
                                return 1;
                            }
                            a(IDzPrinter.PrinterState.Working);
                            m();
                            this.h.a(5000L);
                            break;
                            break;
                        case 2130706674:
                            b(false);
                            this.h.f();
                            break;
                        case 2130706675:
                            this.h.a(536936448);
                            return 1;
                    }
                } else {
                    c();
                    this.h.a(536936448);
                }
            }
            return 1;
        }
        if ((i2 & 512) != 0) {
            this.h.a(536936448);
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00eb  */
    private int e(int i, int i2, Object obj) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean zA;
        if (i == 2) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (bVar.c != null) {
                    try {
                        bVar.c.onProgress(IDzPrinter.GeneralProgress.Cancelled, bVar.b);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            if ((i2 & 1024) != 0) {
                a(IDzPrinter.GeneralProgress.Cancelled, this.K);
                onSetParamProgress(this.l, IDzPrinter.GeneralProgress.Cancelled);
                return 1;
            }
            if ((i2 & 2048) != 0 && (obj instanceof d)) {
                onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Cancelled);
                return 1;
            }
        } else {
            if (i == 8 || i == 3145728) {
                a(IDzPrinter.GeneralProgress.Cancelled, this.K);
                onSetParamProgress(this.l, IDzPrinter.GeneralProgress.Cancelled);
                this.h.a(16777216);
                return 1;
            }
            if (i == 9437184) {
                if (a(obj)) {
                    a(IDzPrinter.GeneralProgress.Failed, this.K);
                    onSetParamProgress(this.l, IDzPrinter.GeneralProgress.Failed);
                }
                this.h.a(33554432);
                return 1;
            }
            if (i != 268435456) {
                switch (i) {
                    case 2130706673:
                        if (obj instanceof e) {
                            e eVar = (e) obj;
                            this.Z = eVar.c;
                            Bundle bundle = (Bundle) eVar.b;
                            this.K = bundle;
                            com.dothantech.data.i iVar = new com.dothantech.data.i();
                            int i8 = bundle.getInt("PRINT_DENSITY", -1);
                            if ((i8 < 0 || iVar.a((byte) 67, (byte) i8)) && (((i3 = bundle.getInt(IDzPrinter.PrintParamName.PRINT_SPEED, -1)) < 0 || iVar.a((byte) 68, (byte) i3)) && ((i4 = bundle.getInt(IDzPrinter.PrintParamName.GAP_TYPE, -1)) < 0 || iVar.a((byte) 66, (byte) i4)))) {
                                int i9 = bundle.getInt("GAP_LENGTH_01MM", -1);
                                if (i9 < 0 && (i9 = bundle.getInt(IDzPrinter.PrintParamName.GAP_LENGTH_PX, -1)) >= 0) {
                                    i9 = (i9 * 2540) / this.ai.printerDPI;
                                }
                                if (i9 < 0) {
                                    i5 = bundle.getInt(IDzPrinter2.PrinterParamName.MOTOR_MODE, -1);
                                    if ((i5 < 0 && !iVar.a((byte) 71, (byte) i5)) || (((i6 = bundle.getInt(IDzPrinter2.PrinterParamName.AUTO_POWEROFF, -1)) >= 0 && !iVar.a((byte) 72, (short) i6, true)) || (((i7 = bundle.getInt(IDzPrinter2.PrinterParamName.LANGUAGE, -1)) >= 0 && !iVar.a((byte) 73, (byte) i7)) || !iVar.a((byte) 79) || !iVar.a((byte) 119, (byte) 0, (byte) 0)))) {
                                        zA = false;
                                    }
                                } else {
                                    if (i9 > 16383) {
                                        int iMin = Math.min(i9, 4194303);
                                        if (iVar.a((byte) 69, new byte[]{(byte) ((iMin >>> 16) | 192), (byte) (iMin >>> 8), (byte) iMin})) {
                                            i5 = bundle.getInt(IDzPrinter2.PrinterParamName.MOTOR_MODE, -1);
                                            zA = i5 < 0 ? a(iVar, true) : a(iVar, true);
                                        }
                                    } else if (iVar.a((byte) 69, (short) i9, true)) {
                                        i5 = bundle.getInt(IDzPrinter2.PrinterParamName.MOTOR_MODE, -1);
                                        if (i5 < 0) {
                                        }
                                    }
                                    zA = false;
                                }
                            } else {
                                zA = false;
                            }
                            if (!zA) {
                                a(IDzPrinter.GeneralProgress.Failed, this.K);
                                onSetParamProgress(this.l, IDzPrinter.GeneralProgress.Failed);
                                this.h.a(536936448);
                            } else {
                                a(IDzPrinter.PrinterState.Working);
                                m();
                                a(IDzPrinter.GeneralProgress.Start, this.K);
                                onSetParamProgress(this.l, IDzPrinter.GeneralProgress.Start);
                                this.h.a(5000L);
                            }
                        } else {
                            this.h.a(536936448);
                        }
                        break;
                    case 2130706674:
                        a(IDzPrinter.GeneralProgress.Failed, this.K);
                        b(false);
                        this.h.f();
                        this.K = null;
                        break;
                    case 2130706675:
                        a(IDzPrinter.GeneralProgress.Timeout, this.K);
                        onSetParamProgress(this.l, IDzPrinter.GeneralProgress.Timeout);
                        this.h.a(536936448);
                        return 1;
                }
            } else {
                a(IDzPrinter.GeneralProgress.Success, this.K);
                onSetParamProgress(this.l, IDzPrinter.GeneralProgress.Success);
                this.h.a(539033600);
                return 1;
            }
        }
        return 0;
    }

    private int e(int i) {
        if (i != 536870912) {
            switch (i) {
                case 2130706673:
                    this.h.a(5000L);
                    return 0;
                case 2130706674:
                    this.h.f();
                    return 0;
                case 2130706675:
                    a(IDzPrinter.GeneralProgress.Timeout, this.L);
                    onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Timeout);
                    this.h.a(536936448);
                    return 1;
                default:
                    return 0;
            }
        }
        if (this.V.d != -128) {
            IDzPrinter.IActionCallback iActionCallback = this.Z;
            if (iActionCallback instanceof IDzPrinter.IActionWithResponseCallback) {
                try {
                    ((IDzPrinter.IActionWithResponseCallback) iActionCallback).onResponse(this.V.e());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            a(IDzPrinter.GeneralProgress.Success, this.L);
            onSendDataProgress$6a46bbdb(this.L, IDzPrinter.GeneralProgress.Success);
            this.h.a(536936448);
        }
        return 1;
    }

    private void a(IDzPrinter.PrintFailReason printFailReason, int i) {
        a(IDzPrinter.GeneralProgress.Failed, this.H);
        onPrintProgress(this.l, this.H, IDzPrinter.PrintProgress.Failed, printFailReason);
        if (i == 8 || i == 3145728) {
            this.h.a(16777216);
        } else if (i == 9437184) {
            this.h.a(33554432);
        } else {
            this.h.a(536936448);
        }
    }

    private boolean a(byte b2) {
        IDzPrinter.PrintFailReason printFailReason;
        if (b2 <= 11) {
            return false;
        }
        if (b2 == 12) {
            printFailReason = IDzPrinter.PrintFailReason.Cancelled;
        } else if (b2 == 20) {
            printFailReason = IDzPrinter.PrintFailReason.EnvNotReady;
        } else if (b2 != 50) {
            switch (b2) {
                case 30:
                    printFailReason = IDzPrinter.PrintFailReason.VolTooLow;
                    break;
                case 31:
                    printFailReason = IDzPrinter.PrintFailReason.VolTooHigh;
                    break;
                case 32:
                    printFailReason = IDzPrinter.PrintFailReason.TphNotFound;
                    break;
                case 33:
                    printFailReason = IDzPrinter.PrintFailReason.TphTooHot;
                    break;
                case 34:
                    printFailReason = IDzPrinter.PrintFailReason.CoverOpened;
                    break;
                case 35:
                    printFailReason = IDzPrinter.PrintFailReason.No_Paper;
                    break;
                case 36:
                    printFailReason = IDzPrinter.PrintFailReason.TphOpened;
                    break;
                case 37:
                    printFailReason = IDzPrinter.PrintFailReason.No_Ribbon;
                    break;
                case 38:
                    printFailReason = IDzPrinter.PrintFailReason.Unmatched_Ribbon;
                    break;
                case 39:
                    printFailReason = IDzPrinter.PrintFailReason.TphTooCold;
                    break;
                case 40:
                    printFailReason = IDzPrinter.PrintFailReason.Usedup_Ribbon;
                    break;
                case 41:
                    printFailReason = IDzPrinter.PrintFailReason.Usedup_Ribbon2;
                    break;
                case 42:
                    printFailReason = IDzPrinter.PrintFailReason.No_Label;
                    break;
                case 43:
                    printFailReason = IDzPrinter.PrintFailReason.Unmatched_Label;
                    break;
                case 44:
                    printFailReason = IDzPrinter.PrintFailReason.Usedup_Label;
                    break;
                case 45:
                    printFailReason = IDzPrinter.PrintFailReason.No_Ribbon2;
                    break;
                case 46:
                    printFailReason = IDzPrinter.PrintFailReason.Unmatched_Ribbon2;
                    break;
                default:
                    printFailReason = IDzPrinter.PrintFailReason.Other;
                    break;
            }
        } else {
            printFailReason = IDzPrinter.PrintFailReason.LabelCanOpend;
        }
        a(printFailReason, 0);
        return true;
    }

    private void f() {
        synchronized (this.LOCK$50ec9bf9) {
            com.dothantech.data.e eVar = this.f;
            if (eVar != null) {
                IDzPrinter.PrinterAddress printerAddressA = a((String) null, eVar.d());
                this.f.a();
                this.f = null;
                sendMessage(9437184, printerAddressA);
            }
        }
    }

    private IDzPrinter.PrinterAddress g() {
        IDzPrinter.PrinterAddress printerAddress;
        synchronized (this.LOCK$50ec9bf9) {
            printerAddress = this.ac;
        }
        return printerAddress;
    }

    private boolean a(Object obj) {
        if (obj instanceof IDzPrinter.PrinterAddress) {
            return ((IDzPrinter.PrinterAddress) obj).equals(h());
        }
        if (obj instanceof UsbDevice) {
            return new IDzPrinter.PrinterAddress((UsbDevice) obj).equals(h());
        }
        return false;
    }

    private IDzPrinter.PrinterAddress h() {
        IDzPrinter.PrinterAddress printerAddress;
        synchronized (this.LOCK$50ec9bf9) {
            printerAddress = this.l;
        }
        return printerAddress;
    }

    protected static IDzPrinter2.DiscoveriedPrinter a(BluetoothDevice bluetoothDevice, Integer num) {
        IDzPrinter.AddressType addressTypeB;
        if (!com.dothantech.b.b.f(bluetoothDevice) || (addressTypeB = com.dothantech.b.b.b(bluetoothDevice)) == null) {
            return null;
        }
        if (addressTypeB == IDzPrinter.AddressType.BLE && !com.dothantech.common.a.f()) {
            return null;
        }
        IDzPrinter.PrinterAddress printerAddressA = a(new IDzPrinter.PrinterAddress(bluetoothDevice.getName(), com.dothantech.b.b.a(bluetoothDevice), addressTypeB), false);
        if (printerAddressA == null) {
            return null;
        }
        return new IDzPrinter2.DiscoveriedPrinter(printerAddressA, addressTypeB, num);
    }

    private IDzPrinter.PrinterAddress a(String str, String str2) {
        return a(str, str2, IDzPrinter.AddressType.SPP);
    }

    private IDzPrinter.PrinterAddress a(String str, String str2, IDzPrinter.AddressType addressType) {
        synchronized (this.LOCK$50ec9bf9) {
            IDzPrinter.PrinterAddress printerAddress = this.l;
            if (printerAddress != null && printerAddress.equals(str2)) {
                return this.l;
            }
            IDzPrinter.PrinterAddress printerAddress2 = this.ac;
            if (printerAddress2 != null && printerAddress2.equals(str2)) {
                return this.ac;
            }
            return a(new IDzPrinter.PrinterAddress(str, str2, addressType), false);
        }
    }

    protected static IDzPrinter.PrinterAddress a(IDzPrinter.PrinterAddress printerAddress, boolean z) {
        if (printerAddress == null) {
            return null;
        }
        if (z || TextUtils.isEmpty(printerAddress.shownName)) {
            String strB = com.dothantech.b.b.b(printerAddress.macAddress);
            if (!TextUtils.isEmpty(strB)) {
                return new IDzPrinter.PrinterAddress(strB, printerAddress.macAddress, printerAddress.addressType);
            }
        }
        return printerAddress;
    }

    protected final boolean c() {
        synchronized (this.LOCK$50ec9bf9) {
            if (this.l == null) {
                return false;
            }
            IDzPrinter2.PrinterParam printerParam = this.m;
            if (printerParam == null) {
                return false;
            }
            if (this.ai.equals(printerParam)) {
                return false;
            }
            IDzPrinter2.PrinterParam printerParam2 = this.ai;
            IDzPrinter2.PrinterParam printerParam3 = this.m;
            this.ai = printerParam3;
            this.m = printerParam3.m206clone();
            onPrinterParamChanged(this.l, printerParam2, printerParam3);
            return true;
        }
    }

    private void b(com.dothantech.data.f fVar) {
        if (fVar == null || fVar.e.length <= 1) {
            return;
        }
        this.m.deviceAddrType = 0;
        int length = fVar.e.length / 7;
        for (int i = 0; i < length; i++) {
            int i2 = i * 7;
            int iValue = fVar.e[i2] & UByte.MAX_VALUE;
            String strA = com.dothantech.common.ab.a(fVar.e, i2 + 1);
            if (iValue != 0 && com.dothantech.common.ab.f(strA)) {
                int iE = com.dothantech.b.b.e(this.m.deviceName);
                if (iE != com.dothantech.b.b.EnumC0007b.a) {
                    IDzPrinter.AddressType addressTypeValueOf = IDzPrinter.AddressType.valueOf(iValue);
                    int i3 = n.a[iE - 1];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if ((i3 == 3 || i3 == 4) && addressTypeValueOf != IDzPrinter.AddressType.SPP) {
                                iValue = IDzPrinter.AddressType.SPP.value();
                            }
                        } else if (addressTypeValueOf != IDzPrinter.AddressType.DUAL) {
                            iValue = IDzPrinter.AddressType.DUAL.value();
                        }
                    } else if (addressTypeValueOf != IDzPrinter.AddressType.BLE) {
                        iValue = IDzPrinter.AddressType.BLE.value();
                    }
                }
                this.m.deviceAddrType = iValue;
                this.m.deviceAddress = strA;
                return;
            }
        }
    }

    protected final void a(com.dothantech.data.e eVar, com.dothantech.data.f fVar) {
        if (eVar == this.f) {
            postRunnable(new com.dothantech.printer.e(this, fVar));
        }
    }

    protected final void a(com.dothantech.data.e eVar, String str, IDzPrinter.PrinterState printerState) {
        if (eVar == this.f) {
            postRunnable(new com.dothantech.printer.f(this, str, printerState));
        }
    }

    protected final void a(String str, IDzPrinter.PrinterState printerState) {
        int i = n.c[printerState.ordinal()];
        if (i == 1) {
            this.h.b(9437184, 0, a((String) null, str));
        } else {
            if (i != 3) {
                return;
            }
            this.h.b(8388608, 0, a((String) null, str));
        }
    }

    private boolean a(com.dothantech.common.aa aaVar) {
        com.dothantech.data.i iVarA;
        if (aaVar == null || (iVarA = aaVar.a(Math.min(this.x, Error.ErrorCodeUnknown))) == null) {
            return false;
        }
        this.x -= iVarA.a();
        com.dothantech.common.w wVar = a;
        if (wVar.a()) {
            wVar.b("DzPrinter.writePackage start writeSize: " + iVarA.a());
        }
        boolean zA = this.f.a(iVarA.a, 0, iVarA.a(), false);
        if (wVar.a()) {
            wVar.b("DzPrinter.writePackage end ".concat(zA ? "success" : "failed"));
        }
        return zA;
    }

    private boolean a(com.dothantech.data.i iVar, boolean z) {
        IDzPrinter2.PrinterParam printerParam;
        if (z && (printerParam = this.ai) != null) {
            z = this.f.b(printerParam);
        }
        com.dothantech.common.w wVar = a;
        if (wVar.a()) {
            wVar.b("DzPrinter.writePackage start writeSize: " + iVar.a());
        }
        boolean zA = this.f.a(iVar.a, 0, iVar.a(), z);
        if (wVar.a()) {
            wVar.b("DzPrinter.writePackage end ".concat(zA ? "success" : "failed"));
        }
        return zA;
    }

    private boolean a(com.dothantech.data.i iVar, short s2) {
        short s3 = s2;
        if (s3 < 12 && (this.f instanceof com.dothantech.b.e)) {
            s3 = 6;
        } else if (this.f instanceof com.dothantech.g.a) {
            s3 = 16;
        }
        byte b2 = (byte) s3;
        byte b3 = (byte) (s3 >>> 8);
        Calendar calendar = Calendar.getInstance();
        calendar.add(14, 100);
        byte b4 = com.dothantech.common.u.b(calendar.get(1));
        byte b5 = (byte) calendar.get(1);
        byte b6 = (byte) (calendar.get(2) + 1);
        byte b7 = (byte) calendar.get(5);
        int i = calendar.get(7);
        return iVar.a((byte) 120, new byte[]{b2, b3, b4, b5, b6, b7, (byte) (i >= 2 ? i - 1 : 7), (byte) calendar.get(11), (byte) calendar.get(12), (byte) calendar.get(13)});
    }

    private boolean f(int i) {
        IDzPrinter2.PrinterParam printerParam;
        com.dothantech.data.i iVar = new com.dothantech.data.i();
        if (i == 0) {
            if (iVar.a((byte) 120)) {
                return a(iVar, false);
            }
            return false;
        }
        int i2 = i & 1;
        if (i2 != 0 && (!a(iVar, this.R) || !iVar.a((byte) 124) || !iVar.a((byte) 121) || !iVar.a((byte) 122) || !iVar.a((byte) 117) || !iVar.a((byte) 125) || !iVar.a((byte) 113) || !iVar.a((byte) 114) || !iVar.a((byte) 82) || !iVar.a((byte) 87) || !iVar.a((byte) 89))) {
            return false;
        }
        if (i >= 2) {
            if ((i & 128) != 0 && (printerParam = this.ai) != null && com.dothantech.common.ab.f(printerParam.softwareVersion, "20230605") >= 0) {
                if (!iVar.a(ByteCompanionObject.MIN_VALUE, (byte) 73)) {
                    return false;
                }
            } else if (!iVar.a(ByteCompanionObject.MIN_VALUE, ByteCompanionObject.MAX_VALUE)) {
                return false;
            }
        }
        int i3 = i & 2;
        if (i3 != 0 && (!iVar.a((byte) 121, (byte) 83) || !iVar.a((byte) 121, (byte) 68) || !iVar.a((byte) -97, (byte) 17) || !iVar.a((byte) -125, (byte) 1, (byte) 0) || !iVar.a((byte) -97, (byte) 10) || !iVar.a((byte) -97, (byte) 41, (byte) 68))) {
            return false;
        }
        if ((i & 16) != 0 && com.dothantech.common.ab.f(this.ai.softwareVersion, "20220215") >= 0) {
            if (!iVar.a(new com.dothantech.data.f((byte) 64, new byte[]{65, 1, 2, com.dothantech.common.ab.f(this.ai.softwareVersion, "20250825") >= 0 ? (byte) -1 : (byte) -5}))) {
                return false;
            }
        }
        if ((i & 4) != 0 && (!iVar.a((byte) 112) || !iVar.a((byte) -124, (byte) 1) || !iVar.a((byte) 67) || !iVar.a((byte) 68) || !iVar.a((byte) 66) || !iVar.a((byte) -120, (byte) 1))) {
            return false;
        }
        if ((i & 8) != 0 && (!iVar.a((byte) 69) || !iVar.a((byte) 71) || !iVar.a((byte) 72) || !iVar.a((byte) 73) || !iVar.a((byte) 77) || !iVar.a((byte) -120, (byte) 2) || !iVar.a((byte) -97, (byte) 97, (byte) -127) || !iVar.a((byte) 115) || !iVar.a(ByteCompanionObject.MAX_VALUE))) {
            return false;
        }
        if ((i >= 2 && !iVar.a(ByteCompanionObject.MIN_VALUE, (byte) 0)) || !iVar.a((byte) 119, (byte) 0, (byte) 0)) {
            return false;
        }
        if (i2 != 0) {
            this.O = (byte) 1;
        } else if (i3 != 0) {
            this.O = (byte) 2;
        } else {
            this.O = (byte) 0;
        }
        return a(iVar, true);
    }

    private boolean c(boolean z) {
        com.dothantech.data.i iVar = new com.dothantech.data.i();
        if (iVar.a((byte) 112) && iVar.a((byte) 119, (byte) 0, (byte) 0)) {
            return a(iVar, false);
        }
        return false;
    }

    private boolean d(boolean z) {
        byte b2 = this.C;
        if (b2 == 1 || b2 == 99) {
            this.C = (byte) 0;
        }
        com.dothantech.data.i iVar = new com.dothantech.data.i();
        if (!iVar.a((byte) 112)) {
            return false;
        }
        IDzPrinter2.PrinterParam printerParam = this.ai;
        if (printerParam != null && com.dothantech.common.ab.f(printerParam.softwareVersion, "20230605") >= 0) {
            if (!iVar.a(ByteCompanionObject.MIN_VALUE, (byte) 73)) {
                return false;
            }
        } else if (!iVar.a(ByteCompanionObject.MIN_VALUE, ByteCompanionObject.MAX_VALUE)) {
            return false;
        }
        if (u != null && (SystemClock.uptimeMillis() & 15) <= 6 && com.dothantech.common.ab.f(this.ai.softwareVersion, "20180803") > 0) {
            synchronized (DzPrinter.class) {
                if (!iVar.a((byte) -98, u)) {
                    return false;
                }
                this.B = v;
                if (this.C == 0) {
                    this.C = (byte) 2;
                }
            }
        }
        if (iVar.a((byte) -124, (byte) 1) && iVar.a(ByteCompanionObject.MIN_VALUE, (byte) 0) && iVar.a((byte) 119, (byte) 0, (byte) 0)) {
            return a(iVar, true);
        }
        return false;
    }

    public static Integer a(Intent intent) {
        try {
            short s2 = intent.getExtras().getShort("android.bluetooth.device.extra.RSSI");
            if (s2 >= 0) {
                return null;
            }
            return Integer.valueOf(s2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public class g {
        public final Map<String, IDzPrinter.PrinterAddress> a = new HashMap();
        private Map<String, Date> c = new HashMap();
        private Map<String, Date> d = new HashMap();
        private Runnable e = null;
        private Date f = null;

        protected g() {
        }

        public final void a() {
            this.f = new Date();
            this.a.clear();
            this.c.clear();
            this.d.clear();
            if (this.e == null) {
                this.e = new y(this);
            }
            DzPrinter.this.postRunnableDelayed(this.e, 300L);
        }

        public final void b() {
            Runnable runnable = this.e;
            if (runnable != null) {
                DzPrinter.this.removeCallbacks(runnable);
                this.e = null;
            }
            this.c.clear();
            this.d.clear();
            this.f = null;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r6
  0x0048: PHI (r6v2 long) = (r6v1 long), (r6v4 long) binds: [B:16:0x0046, B:10:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x004f A[PHI: r4
  0x004f: PHI (r4v4 long) = (r4v1 long), (r4v6 long) binds: [B:19:0x004c, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
        public final void a(IDzPrinter.PrinterAddress printerAddress, boolean z) {
            long time;
            long j;
            Date date = new Date();
            String strKey = printerAddress.key();
            if (z || this.f == null) {
                this.d.remove(strKey);
            } else {
                long j2 = 12000;
                if (this.c.containsKey(strKey)) {
                    time = date.getTime() - this.c.get(strKey).getTime();
                    j = 5000;
                    if (time < 5000) {
                        j2 = j;
                    } else if (time <= 12000) {
                        j2 = time;
                    }
                } else {
                    time = date.getTime() - this.f.getTime();
                    j = 7000;
                    if (time < 7000) {
                        j2 = j;
                    } else if (time <= 12000) {
                        j2 = time;
                    }
                }
                this.d.put(strKey, new Date(date.getTime() + j2));
            }
            this.a.put(strKey, printerAddress);
            this.c.put(strKey, date);
        }

        public final void c() {
            if (this.f == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Date date = new Date();
            for (Map.Entry<String, Date> entry : this.d.entrySet()) {
                if (entry.getValue().before(date)) {
                    String key = entry.getKey();
                    if (this.a.containsKey(key)) {
                        DzPrinter.this.onPrinterDiscovery(this.a.get(key), IDzPrinter.GeneralProgress.Timeout);
                    }
                    this.a.remove(key);
                    arrayList.add(key);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.d.remove((String) it.next());
            }
        }
    }

    private boolean i() {
        boolean z = false;
        if ((this.S & 2) != 0) {
            try {
                this.k = new com.dothantech.printer.h(this);
                if (BluetoothAdapter.getDefaultAdapter().startLeScan(this.k)) {
                    com.dothantech.data.e eVar = this.f;
                    if (eVar instanceof com.dothantech.data.e.c) {
                        ((com.dothantech.data.e.c) eVar).a(true);
                    }
                    z = true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if ((this.S & 1) != 0) {
            try {
                this.j = new j(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.bluetooth.device.action.FOUND");
                intentFilter.addAction("android.bluetooth.device.action.NAME_CHANGED");
                com.dothantech.b.s.a(this.P, this.j, intentFilter);
                z = BluetoothAdapter.getDefaultAdapter().startDiscovery() ? true : z;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (z) {
            this.g.a();
        }
        return z;
    }

    private void j() {
        if (this.k != null) {
            com.dothantech.data.e eVar = this.f;
            if (eVar instanceof com.dothantech.data.e.c) {
                ((com.dothantech.data.e.c) eVar).a(false);
            }
            try {
                if (this.k != null) {
                    BluetoothAdapter.getDefaultAdapter().stopLeScan(this.k);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.k = null;
        }
        BroadcastReceiver broadcastReceiver = this.j;
        if (broadcastReceiver != null) {
            com.dothantech.b.s.a(this.P, broadcastReceiver);
            this.j = null;
        }
        com.dothantech.b.b.b();
    }

    private boolean k() {
        synchronized (this.LOCK$50ec9bf9) {
            IDzPrinter.PrinterAddress printerAddress = this.l;
            if (printerAddress == null) {
                return false;
            }
            f fVar = this.ad;
            if (fVar == null) {
                return false;
            }
            return printerAddress.equals(fVar.a);
        }
    }

    private boolean l() {
        IDzPrinter2.PrinterParam printerParam;
        com.dothantech.data.e eVar = this.f;
        if (eVar == null || (printerParam = this.ai) == null) {
            return false;
        }
        return eVar.a(printerParam);
    }

    @Override // com.dothantech.common.WorkThread
    public boolean isValid() {
        boolean z;
        synchronized (this.LOCK$50ec9bf9) {
            z = (this.P == null || this.mThisHandler == null) ? false : true;
        }
        return z;
    }

    private void m() {
        synchronized (this.LOCK$50ec9bf9) {
            if (this.W == null) {
                try {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.P.getSystemService("power")).newWakeLock(536870922, a.h);
                    this.W = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.acquire();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else {
                Runnable runnable = this.X;
                if (runnable != null) {
                    removeCallbacks(runnable);
                    this.X = null;
                }
            }
        }
    }

    protected final void b(boolean z) {
        synchronized (this.LOCK$50ec9bf9) {
            if (this.W != null) {
                Runnable runnable = this.X;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                if (z) {
                    this.W.release();
                    this.W = null;
                    this.X = null;
                } else {
                    if (this.X == null) {
                        this.X = new l(this);
                    }
                    postRunnableDelayed(this.X, 15000L);
                }
            }
        }
    }

    public static class b {
        public final Object b;
        public final IDzPrinter.IActionCallback c;

        protected b(Object obj, IDzPrinter.IActionCallback iActionCallback) {
            this.b = obj;
            this.c = iActionCallback;
        }
    }

    protected final void a(IDzPrinter.GeneralProgress generalProgress, Object obj) {
        IDzPrinter.IActionCallback iActionCallback = this.Z;
        if (iActionCallback != null) {
            try {
                iActionCallback.onProgress(generalProgress, obj);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            int i = n.b[generalProgress.ordinal()];
            if (i == 1 || i == 2) {
                return;
            }
            this.Z = null;
        }
    }

    private void a(IDzPrinter.PrinterState printerState) {
        IDzPrinter.PrinterAddress printerAddress;
        synchronized (this.LOCK$50ec9bf9) {
            IDzPrinter.PrinterState printerState2 = this.aa;
            if (printerState == IDzPrinter.PrinterState.Connected2) {
                this.aa = IDzPrinter.PrinterState.Connected;
                printerAddress = this.l;
            } else if (this.aa != printerState) {
                this.aa = printerState;
                printerAddress = this.l;
            } else {
                printerAddress = null;
            }
            if ((this.Q instanceof IDzPrinter2.IDzPrinterCallback2) || printerState2.group() != printerState.group()) {
                if (printerAddress != null) {
                    onStateChange(printerAddress, printerState);
                }
            }
        }
    }

    private int a(int i, boolean z) {
        ArrayList<Message> arrayList = this.aj;
        int i2 = 0;
        if (arrayList == null) {
            return 0;
        }
        if (z) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Message message = this.aj.get(size);
                if ((message.what & i) != 0) {
                    this.aj.remove(size);
                    sendMessageAtFrontOfQueue(message);
                    i2++;
                }
            }
        } else {
            for (Message message2 : arrayList) {
                if ((message2.what & i) != 0) {
                    this.aj.remove(message2);
                    sendMessageAtFrontOfQueue(message2);
                    i2 = 1;
                    break;
                }
            }
        }
        if (this.aj.size() <= 0) {
            this.aj = null;
        }
        return i2;
    }

    private void a(int i, IDzPrinter.GeneralProgress generalProgress) {
        ArrayList<Message> arrayList = this.aj;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Message message = this.aj.get(size);
            if ((message.what & i) != 0) {
                this.aj.remove(size);
                a(message, generalProgress);
            }
        }
        if (this.aj.size() <= 0) {
            this.aj = null;
        }
    }

    protected final IDzPrinter2.DiscoveriedPrinter a(String str, Integer num) {
        IDzPrinter.PrinterAddress printerAddressA = a((String) null, str);
        if (printerAddressA == null || !com.dothantech.b.b.f(printerAddressA.shownName)) {
            return null;
        }
        if (printerAddressA.addressType != IDzPrinter.AddressType.BLE || com.dothantech.common.a.f()) {
            return new IDzPrinter2.DiscoveriedPrinter(printerAddressA, printerAddressA.addressType, num);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void a(com.dothantech.data.f fVar) {
        byte b2;
        com.dothantech.data.f.a aVar = fVar.new a();
        byte b3 = fVar.d;
        if (b3 != -128) {
            if (b3 == -120) {
                byte[] bArrG = aVar.g();
                if (bArrG.length > 0) {
                    byte b4 = bArrG[0];
                    if (b4 == 2) {
                        if (bArrG.length > 2) {
                            this.m.printerHeadTem = ((double) ((short) ((bArrG[2] & UByte.MAX_VALUE) | ((short) (((short) (bArrG[1] & UByte.MAX_VALUE)) << 8))))) * 0.1d;
                        }
                    } else if (b4 == 1) {
                        if (bArrG.length > 12 && (b2 = bArrG[12]) != 0) {
                            IDzPrinter2.PrinterParam printerParam = this.m;
                            StringBuilder sb = new StringBuilder();
                            sb.append((b2 >> 4) - 1);
                            printerParam.batteryVoltageCount = sb.toString();
                        }
                        if (bArrG.length > 10) {
                            this.m.chargeStatus = bArrG[10] & UByte.MAX_VALUE;
                        }
                        if (bArrG.length > 9) {
                            this.m.isConnectedAdapter = (bArrG[9] & UByte.MAX_VALUE) != 0;
                        }
                        if (bArrG.length > 8) {
                            this.m.batteryVoltage = ((double) (((bArrG[7] & UByte.MAX_VALUE) << 8) + (bArrG[8] & UByte.MAX_VALUE))) * 0.01d;
                        }
                    }
                }
            } else if (b3 == 64) {
                byte[] bArrG2 = aVar.g();
                if (bArrG2 != null && bArrG2.length > 0) {
                    byte b5 = bArrG2[0];
                    if (b5 == 1) {
                        if (bArrG2.length > 1) {
                            this.m.batteryCount = bArrG2[1] & UByte.MAX_VALUE;
                        }
                        if (bArrG2.length > 3) {
                            this.m.batteryVoltage = ((double) (((bArrG2[2] & UByte.MAX_VALUE) << 8) + (bArrG2[3] & UByte.MAX_VALUE))) * 0.01d;
                        }
                        if (bArrG2.length > 4) {
                            IDzPrinter2.PrinterParam printerParam2 = this.m;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((bArrG2[4] & UByte.MAX_VALUE) - 1);
                            printerParam2.batteryVoltageCount = sb2.toString();
                        }
                        if (bArrG2.length > 5) {
                            this.m.isConnectedAdapter = (bArrG2[5] & UByte.MAX_VALUE) != 0;
                        }
                        if (bArrG2.length > 6) {
                            this.m.printerStatus = bArrG2[6] & UByte.MAX_VALUE;
                        }
                        if (com.dothantech.common.ab.f(this.ai.softwareVersion, "20250825") >= 0) {
                            if (bArrG2.length > 8 && bArrG2[8] >= 48) {
                                disconnect();
                            }
                            if (bArrG2.length > 9) {
                                this.m.chargeStatus = bArrG2[9] & UByte.MAX_VALUE;
                            } else {
                                IDzPrinter2.PrinterParam printerParam3 = this.m;
                                printerParam3.chargeStatus = printerParam3.isConnectedAdapter ? 1 : 0;
                            }
                        }
                    } else if (b5 != 2 && b5 == 4 && com.dothantech.common.ab.f(this.ai.softwareVersion, "20250825") >= 0) {
                        com.dothantech.data.k kVar = new com.dothantech.data.k();
                        kVar.a(bArrG2);
                        synchronized (this.LOCK$50ec9bf9) {
                            IDzPrinter.PrinterAddress printerAddress = this.l;
                            if (printerAddress != null) {
                                this.ah = kVar;
                                onPrinterManuInfoChanged(printerAddress, kVar);
                            }
                        }
                    }
                }
                if (this.D) {
                    this.D = false;
                }
            } else if (b3 == 77) {
                byte[] bArrG3 = aVar.g();
                this.m.canSetGenFlags = true;
                this.m.autoOutPage = false;
                this.m.openHintVoice = true;
                if (bArrG3.length > 2) {
                    byte b6 = bArrG3[2];
                    if ((b6 & 2) == 2) {
                        this.m.canSetGenFlags = false;
                    } else {
                        if ((b6 & 4) == 4) {
                            this.m.autoOutPage = true;
                        }
                        if ((b6 & 8) == 8) {
                            this.m.openHintVoice = false;
                        }
                    }
                }
            } else if (b3 == 82) {
                this.m.setSupportedGapTypes(aVar.h());
            } else if (b3 == 87) {
                this.m.setSupportedMotorModes(aVar.h());
            } else if (b3 == 89) {
                this.m.setSupportedLanguages(aVar.h());
            } else if (b3 == 117) {
                this.m.manufacturer = aVar.a("GBK");
            } else if (b3 != -125) {
                if (b3 == -124) {
                    byte[] bArrE = fVar.e();
                    if (bArrE.length >= 25) {
                        this.m.batteryCount = bArrE[23] & UByte.MAX_VALUE;
                    } else {
                        this.m.batteryCount = 2;
                    }
                    this.m.hardwareFlags = aVar.e();
                    if (aVar.a() >= 4) {
                        this.m.softwareFlags = aVar.e();
                    } else {
                        IDzPrinter2.PrinterParam printerParam4 = this.m;
                        printerParam4.softwareFlags = (printerParam4.hardwareFlags & 16) | 1;
                    }
                } else if (b3 != -98) {
                    if (b3 != -97) {
                        switch (b3) {
                            case 66:
                                this.m.gapType = aVar.b() & UByte.MAX_VALUE;
                                break;
                            case 67:
                                byte[] bArrG4 = aVar.g();
                                if (bArrG4 != null) {
                                    if (bArrG4.length > 0) {
                                        this.m.printDarkness = bArrG4[0] & UByte.MAX_VALUE;
                                    }
                                    if (bArrG4.length >= 2) {
                                        this.m.printDarknessLevel = bArrG4[1] & UByte.MAX_VALUE;
                                    } else {
                                        this.m.printDarknessLevel = 15;
                                    }
                                }
                                break;
                            case 68:
                                byte[] bArrG5 = aVar.g();
                                if (bArrG5 != null) {
                                    if (bArrG5.length > 0) {
                                        this.m.printSpeed = bArrG5[0] & UByte.MAX_VALUE;
                                    }
                                    if (bArrG5.length >= 2) {
                                        this.m.printSpeedLevel = bArrG5[1] & UByte.MAX_VALUE;
                                    } else {
                                        this.m.printSpeedLevel = 5;
                                    }
                                }
                                break;
                            case 69:
                                this.m.gapLength = aVar.d();
                                break;
                            default:
                                switch (b3) {
                                    case 71:
                                        this.m.motorMode = aVar.b() & UByte.MAX_VALUE;
                                        break;
                                    case 72:
                                        this.m.autoPowerOffMins = aVar.d();
                                        break;
                                    case 73:
                                        this.m.language = aVar.b() & UByte.MAX_VALUE;
                                        break;
                                    default:
                                        switch (b3) {
                                            case 112:
                                                this.y = aVar.b();
                                                if (aVar.a() >= 5) {
                                                    if (aVar.b() == aVar.b()) {
                                                        this.z = aVar.c() & UShort.MAX_VALUE;
                                                        aVar.b();
                                                    } else if (this.z < 0) {
                                                        this.z = 0;
                                                    }
                                                }
                                                this.m.printerStatus = this.y;
                                                break;
                                            case 113:
                                                this.m.printerDPI = aVar.c();
                                                this.ag.d = this.m.printerDPI;
                                                break;
                                            case 114:
                                                if (aVar.a() >= 5) {
                                                    byte[] bArrG6 = aVar.g();
                                                    this.m.printerWidth = ((bArrG6[0] & UByte.MAX_VALUE) << 8) + (bArrG6[1] & UByte.MAX_VALUE);
                                                    this.m.paperWidth = (int) Math.round(((double) (((bArrG6[2] & UByte.MAX_VALUE) << 8) + (bArrG6[3] & UByte.MAX_VALUE))) * 0.1d);
                                                    this.m.printerLocateArea = bArrG6[4] & UByte.MAX_VALUE;
                                                } else {
                                                    this.m.printerWidth = aVar.c();
                                                }
                                                break;
                                            case 115:
                                                byte[] bArrG7 = aVar.g();
                                                for (int i = 0; i < 4; i++) {
                                                    int i2 = i << 2;
                                                    int i3 = ((bArrG7[i2] & UByte.MAX_VALUE) << 24) + ((bArrG7[i2 + 1] & UByte.MAX_VALUE) << 16) + ((bArrG7[i2 + 2] & UByte.MAX_VALUE) << 8) + (bArrG7[i2 + 3] & UByte.MAX_VALUE);
                                                    if (i == 0) {
                                                        this.m.workLines = i3;
                                                    } else if (i == 1) {
                                                        this.m.printLines = i3;
                                                    } else if (i == 2) {
                                                        this.m.nullLines = i3;
                                                    } else {
                                                        this.m.printPages = i3;
                                                    }
                                                }
                                                break;
                                            default:
                                                switch (b3) {
                                                    case 119:
                                                        int iD = aVar.d() & UShort.MAX_VALUE;
                                                        if (iD == 1) {
                                                            this.x = 1000;
                                                        } else {
                                                            this.x = iD * 500;
                                                        }
                                                        com.dothantech.common.w wVar = a;
                                                        if (wVar.e() && aVar.a() >= 4) {
                                                            int iE = aVar.e();
                                                            int iC = aVar.c() & UShort.MAX_VALUE;
                                                            if (((-67108865) & iE) != 0) {
                                                                wVar.d("CMD_BUFFER_SIZE with ERROR: %s, %s", com.dothantech.common.u.a(iE, true), com.dothantech.common.u.a(iC, true));
                                                            } else if (iE != 0) {
                                                                wVar.b("CMD_BUFFER_SIZE with 等待数据: %s", com.dothantech.common.u.a(iC, true));
                                                            } else if (iC != 0) {
                                                                wVar.b("CMD_BUFFER_SIZE with syncToken: %s", com.dothantech.common.u.a(iC, true));
                                                            }
                                                        }
                                                        sendMessage(268435456);
                                                        return;
                                                    case 120:
                                                        this.m.deviceType = aVar.b() & UByte.MAX_VALUE;
                                                        break;
                                                    case 121:
                                                        byte b7 = this.O;
                                                        if (b7 == 1) {
                                                            this.m.deviceName = aVar.f();
                                                            if (!com.dothantech.b.b.a(this.m.deviceName, "")) {
                                                                disconnect();
                                                            }
                                                            synchronized (this.LOCK$50ec9bf9) {
                                                                this.l = new IDzPrinter.PrinterAddress(this.m.deviceName, this.l.macAddress, this.l.addressType);
                                                                break;
                                                            }
                                                            this.O = (byte) (this.O + 1);
                                                        } else if (b7 == 2) {
                                                            this.m.seriesName = aVar.f();
                                                            IDzPrinter2.PrinterParam printerParam5 = this.m;
                                                            printerParam5.seriesName = com.dothantech.common.ab.b(printerParam5.seriesName);
                                                            this.O = (byte) (this.O + 1);
                                                        } else if (b7 == 3) {
                                                            this.m.devIntName = aVar.f();
                                                            IDzPrinter2.PrinterParam printerParam6 = this.m;
                                                            printerParam6.devIntName = com.dothantech.common.ab.b(printerParam6.devIntName);
                                                            this.O = (byte) (this.O + 1);
                                                        }
                                                        break;
                                                    case 122:
                                                        String strA = com.dothantech.common.u.a(aVar.b(), true, com.dothantech.common.f.a.a);
                                                        this.m.deviceVersion = strA.substring(0, 1) + "." + strA.substring(1);
                                                        break;
                                                    case 123:
                                                        int iD2 = aVar.d() & UShort.MAX_VALUE;
                                                        if (iD2 == 1) {
                                                            this.x = 1000;
                                                        } else {
                                                            this.x = iD2 * 500;
                                                        }
                                                        a.b("CMD_BUFFER_SIZE2: %d", Integer.valueOf(this.x));
                                                        sendMessage(1073741824);
                                                        return;
                                                    case 124:
                                                        this.m.softwareVersion = aVar.f();
                                                        break;
                                                    case 125:
                                                        b(fVar);
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        byte b8 = aVar.b();
                        if (b8 == 10) {
                            this.m.mcuId = com.dothantech.common.k.a(aVar.g());
                        } else if (b8 == 17) {
                            this.m.manuShipTime = com.dothantech.common.ab.a(aVar.g());
                        } else if (b8 == 41) {
                            this.m.upgradeCRC = aVar.e();
                        } else if (b8 == 97) {
                            byte[] bArrG8 = aVar.g();
                            int i4 = 0;
                            for (int i5 = 7; i4 < i5; i5 = 7) {
                                if (i4 < 4) {
                                    byte[] bArr = new byte[4];
                                    int i6 = i4 << 2;
                                    if (bArrG8.length > i6) {
                                        bArr[0] = bArrG8[i6];
                                    }
                                    int i7 = i6 + 1;
                                    if (bArrG8.length > i7) {
                                        bArr[1] = bArrG8[i7];
                                    }
                                    int i8 = i6 + 2;
                                    if (bArrG8.length > i8) {
                                        bArr[2] = bArrG8[i8];
                                    }
                                    int i9 = i6 + 3;
                                    if (bArrG8.length > i9) {
                                        bArr[3] = bArrG8[i9];
                                    }
                                    String str = "0x" + com.dothantech.common.k.a(bArr);
                                    if (i4 == 0) {
                                        this.m.stackHead = str;
                                    } else if (i4 == 1) {
                                        this.m.stackTail = str;
                                    } else if (i4 == 2) {
                                        this.m.heapHead = str;
                                    } else if (i4 == 3) {
                                        this.m.heapTail = str;
                                    }
                                } else {
                                    int i10 = i4 << 2;
                                    byte b9 = bArrG8.length > i10 ? bArrG8[i10] : (byte) 0;
                                    int i11 = i10 + 1;
                                    int i12 = i10 + 2;
                                    int i13 = i10 + 3;
                                    int i14 = ((b9 & UByte.MAX_VALUE) << 24) + (((bArrG8.length > i11 ? bArrG8[i11] : (byte) 0) & UByte.MAX_VALUE) << 16) + (((bArrG8.length > i12 ? bArrG8[i12] : (byte) 0) & UByte.MAX_VALUE) << 8) + ((bArrG8.length > i13 ? bArrG8[i13] : (byte) 0) & UByte.MAX_VALUE);
                                    if (i4 == 4) {
                                        this.m.maxStack = i14;
                                    } else if (i4 == 5) {
                                        this.m.heapUnused = i14;
                                    } else if (i4 == 6) {
                                        this.m.heapMinUnused = i14;
                                    }
                                }
                                i4++;
                            }
                        }
                    }
                } else if (this.B == null) {
                    this.C = (byte) 0;
                } else if (aVar.b() == this.B[0] && aVar.b() == this.B[1] && aVar.b() == this.B[2] && aVar.b() == this.B[3]) {
                    this.C = (byte) 1;
                } else {
                    this.C = (byte) 99;
                }
            } else if (aVar.a() == 1) {
                this.m.peripheralFlags = aVar.b() & UByte.MAX_VALUE;
            } else if (aVar.b() == 1) {
                this.m.peripheralFlags = aVar.c() & UShort.MAX_VALUE;
            }
        } else if (aVar.b() == -127) {
            com.dothantech.data.f.a();
            com.dothantech.common.w wVar2 = a;
            if (wVar2.a()) {
                wVar2.b("This printer supported command package start char is " + com.dothantech.common.u.a(com.dothantech.data.f.a, true, com.dothantech.common.f.a.c));
            }
        }
        onPrinterParamChanged(this.l, this.ai, this.m);
        byte b10 = fVar.d;
        if (b10 == 64 || b10 == 119 || b10 == 123) {
            return;
        }
        sendMessage(536870912, fVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ca, code lost:
    
        if ((65536 & r19) != 0) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
    
        if ((393216 & r19) != 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final int b(int r17, int r18, int r19, java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dothantech.printer.DzPrinter.b(int, int, int, java.lang.Object):int");
    }
}
