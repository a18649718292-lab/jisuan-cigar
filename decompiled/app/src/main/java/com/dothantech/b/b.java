package com.dothantech.b;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.text.TextUtils;
import com.dothantech.common.w;
import com.dothantech.printer.DzPrinter;
import com.dothantech.printer.IDzPrinter;
import com.dothantech.printer.ab;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: BluetoothUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static w b = w.a("DzPrinter.BluetoothUtils");
    public static final UUID a = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    private static c c = new c(s.a(ab.a.m, (String) null), 2);
    private static HashMap<String, Boolean> d = null;
    private static HashMap<String, Boolean> e = null;
    private static boolean f = false;
    private static HashMap<String, Boolean> g = null;
    private static boolean h = false;

    public static boolean a(BluetoothDevice bluetoothDevice, String str) {
        if (g(bluetoothDevice) == EnumC0007b.a) {
            return false;
        }
        return new c(str).a(bluetoothDevice.getName());
    }

    public static List<IDzPrinter.PrinterAddress> a(String str, int i) {
        com.dothantech.common.e eVar = new com.dothantech.common.e();
        Set<BluetoothDevice> setC = c();
        HashSet<BluetoothDevice> hashSet = new HashSet();
        if (setC != null) {
            for (BluetoothDevice bluetoothDevice : setC) {
                if (f(bluetoothDevice)) {
                    hashSet.add(bluetoothDevice);
                }
            }
        }
        if (hashSet.isEmpty()) {
            return eVar;
        }
        c cVar = new c(str, i);
        for (BluetoothDevice bluetoothDevice2 : hashSet) {
            String name = bluetoothDevice2.getName();
            if (cVar.a(name)) {
                eVar.add(new IDzPrinter.PrinterAddress(name, a(bluetoothDevice2), h(name)));
            }
        }
        eVar.sort(new com.dothantech.b.c());
        return eVar;
    }

    /* JADX INFO: compiled from: BluetoothUtils.java */
    static class c {
        private static Pattern f = Pattern.compile(".*-D[0-9]{4,5}[0-9A-Z]{2,5}[0-9]{2}$");
        private static Pattern g = Pattern.compile(".*-O[0-9]{4,5}[0-9A-Z]{2,5}[0-9]{2}$");
        private int a;
        private List<String> b;
        private List<String> c;
        private List<Pattern> d;
        private List<Pattern> e;

        c(String str) {
            this(str, 2);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x007a A[PHI: r2 r5
  0x007a: PHI (r2v5 java.lang.String) = (r2v4 java.lang.String), (r2v2 java.lang.String), (r2v9 java.lang.String) binds: [B:23:0x0077, B:17:0x0058, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x007a: PHI (r5v1 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v2 boolean) binds: [B:23:0x0077, B:17:0x0058, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:27:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:29:0x0087 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:28:0x0084, B:30:0x0089, B:29:0x0087), top: B:40:0x0084 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0096 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x0098  */
        /* JADX WARN: Code duplicated, block: B:36:0x009b  */
        /* JADX WARN: Code duplicated, block: B:40:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        c(String str, int i) {
            List<String> list;
            List<Pattern> list2;
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.d = new ArrayList();
            this.e = new ArrayList();
            this.a = i;
            String[] strArrA = com.dothantech.common.ab.a(com.dothantech.common.ab.a((CharSequence) DzPrinter.b) ? str : DzPrinter.b, ';');
            if (strArrA == null || strArrA.length <= 0) {
                return;
            }
            for (String str2 : strArrA) {
                String strTrim = com.dothantech.common.ab.b(str2).trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    char cCharAt = strTrim.charAt(0);
                    boolean z = true;
                    if (cCharAt == '+') {
                        strTrim = strTrim.substring(1).trim();
                        if (!strTrim.isEmpty()) {
                            if (com.dothantech.common.ab.e(strTrim, "()[]{},^$\\/*?") >= 0) {
                                if (z) {
                                    list2 = this.d;
                                } else {
                                    list2 = this.e;
                                }
                                list2.add(Pattern.compile(strTrim));
                            } else {
                                if (z) {
                                    list = this.b;
                                } else {
                                    list = this.c;
                                }
                                list.add(strTrim);
                            }
                        }
                    } else if (cCharAt == '-') {
                        strTrim = strTrim.substring(1).trim();
                        if (!strTrim.isEmpty()) {
                            z = false;
                            if (com.dothantech.common.ab.e(strTrim, "()[]{},^$\\/*?") >= 0) {
                                if (z) {
                                    list2 = this.d;
                                } else {
                                    list2 = this.e;
                                }
                                list2.add(Pattern.compile(strTrim));
                            } else {
                                if (z) {
                                    list = this.b;
                                } else {
                                    list = this.c;
                                }
                                list.add(strTrim);
                            }
                        }
                    } else if (com.dothantech.common.ab.e(strTrim, "()[]{},^$\\/*?") >= 0) {
                        if (z) {
                            try {
                                list2 = this.d;
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        } else {
                            list2 = this.e;
                        }
                        list2.add(Pattern.compile(strTrim));
                    } else {
                        if (z) {
                            list = this.b;
                        } else {
                            list = this.c;
                        }
                        list.add(strTrim);
                    }
                }
            }
        }

        final boolean a(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (this.a > 0 && str.indexOf("-D") > 0 && f.matcher(str).matches()) {
                return true;
            }
            if (this.a >= 2 && str.indexOf("-O") > 0 && g.matcher(str).matches()) {
                return true;
            }
            String strD = b.d(str);
            for (String str2 : this.c) {
                if (com.dothantech.common.ab.a(str2, strD) || com.dothantech.common.ab.a(str2, str)) {
                    return false;
                }
            }
            for (Pattern pattern : this.e) {
                if (pattern.matcher(strD).matches() || pattern.matcher(str).matches()) {
                    return false;
                }
            }
            for (String str3 : this.b) {
                if (com.dothantech.common.ab.a(str3, strD) || com.dothantech.common.ab.a(str3, str)) {
                    return true;
                }
            }
            for (Pattern pattern2 : this.d) {
                if (pattern2.matcher(strD).matches() || pattern2.matcher(str).matches()) {
                    return true;
                }
            }
            return this.b.isEmpty() && this.d.isEmpty();
        }
    }

    public static boolean a() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null) {
                return false;
            }
            return defaultAdapter.isEnabled();
        } catch (Throwable th) {
            b.d("BluetoothUtils.isAdapterEnabled() failed for %s", th.toString());
            return false;
        }
    }

    private static Set<BluetoothDevice> c() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null) {
                return defaultAdapter.getBondedDevices();
            }
        } catch (Throwable th) {
            b.d("BluetoothUtils.getBondedDevices() failed for %s", th.toString());
        }
        return new HashSet();
    }

    public static BluetoothDevice a(String str) {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null && !TextUtils.isEmpty(str)) {
                return a(defaultAdapter, str);
            }
            return null;
        } catch (Throwable th) {
            b.d("BluetoothUtils.getRemoteDevice(%s) failed for %s", str, th.toString());
            return null;
        }
    }

    public static BluetoothDevice a(BluetoothAdapter bluetoothAdapter, String str) {
        if (bluetoothAdapter != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (bluetoothAdapter.isEnabled()) {
                        return bluetoothAdapter.getRemoteDevice(str);
                    }
                    if (bluetoothAdapter.enable()) {
                        return bluetoothAdapter.getRemoteDevice(str);
                    }
                    return null;
                }
            } catch (Throwable th) {
                b.d("BluetoothUtils.getRemoteDevice(.., %s) failed for %s", str, th.toString());
            }
        }
        return null;
    }

    public static String b(String str) {
        return b(BluetoothAdapter.getDefaultAdapter(), str);
    }

    private static String b(BluetoothAdapter bluetoothAdapter, String str) {
        try {
            BluetoothDevice bluetoothDeviceA = a(bluetoothAdapter, str);
            if (bluetoothDeviceA == null) {
                return "";
            }
            return bluetoothDeviceA.getName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        try {
            return com.dothantech.common.ab.c(bluetoothDevice.getAddress());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static IDzPrinter.AddressType b(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        int type = bluetoothDevice.getType();
        if (type == 2) {
            return IDzPrinter.AddressType.BLE;
        }
        if (type == 3) {
            return IDzPrinter.AddressType.DUAL;
        }
        return IDzPrinter.AddressType.SPP;
    }

    private static IDzPrinter.AddressType h(String str) {
        int i = com.dothantech.b.d.a[a(str, true, null) - 1];
        if (i == 1 || i == 2) {
            return IDzPrinter.AddressType.SPP;
        }
        if (i == 3) {
            return IDzPrinter.AddressType.BLE;
        }
        if (i != 4) {
            return null;
        }
        return IDzPrinter.AddressType.DUAL;
    }

    public static IDzPrinter.PrinterAddress c(BluetoothDevice bluetoothDevice) {
        if (g(bluetoothDevice) == EnumC0007b.a) {
            return null;
        }
        return new IDzPrinter.PrinterAddress(bluetoothDevice.getName(), bluetoothDevice.getAddress(), h(bluetoothDevice.getName()));
    }

    public static BluetoothDevice c(String str) {
        return c(BluetoothAdapter.getDefaultAdapter(), str);
    }

    private static BluetoothDevice c(BluetoothAdapter bluetoothAdapter, String str) {
        try {
            Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
            if (bondedDevices == null || bondedDevices.size() <= 0) {
                return null;
            }
            for (BluetoothDevice bluetoothDevice : bondedDevices) {
                if (bluetoothDevice != null && str.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                    return bluetoothDevice;
                }
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static boolean d(BluetoothDevice bluetoothDevice) {
        try {
            return ((Boolean) bluetoothDevice.getClass().getMethod("createBond", null).invoke(bluetoothDevice, null)).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean e(BluetoothDevice bluetoothDevice) {
        try {
            return ((Boolean) bluetoothDevice.getClass().getMethod("removeBond", null).invoke(bluetoothDevice, null)).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static void a(BluetoothSocket bluetoothSocket) {
        if (bluetoothSocket != null) {
            try {
                bluetoothSocket.getInputStream().close();
            } catch (Throwable unused) {
            }
            try {
                bluetoothSocket.getOutputStream().close();
            } catch (Throwable unused2) {
            }
            try {
                bluetoothSocket.close();
            } catch (Throwable unused3) {
            }
        }
    }

    public static void b() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null || !defaultAdapter.isDiscovering()) {
                return;
            }
            defaultAdapter.cancelDiscovery();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String d(String str) {
        int iLastIndexOf;
        return (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(45)) > 0) ? str.substring(0, iLastIndexOf) : str;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.dothantech.b.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BluetoothUtils.java */
    public static final class EnumC0007b {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final int e = 5;
        private static final /* synthetic */ int[] f = {1, 2, 3, 4, 5};

        public static int[] a() {
            return (int[]) f.clone();
        }
    }

    /* JADX INFO: compiled from: BluetoothUtils.java */
    public static class a implements Cloneable {
        public short a = 9999;
        public short b = 0;
        public int c;
        public int d;
        public int e;

        public a() {
            int i = EnumC0007b.a;
            this.c = 0;
            this.d = s.a(ab.a.a, com.umeng.ccg.c.n);
            this.e = s.a(ab.a.b, 384);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    private static int g(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return EnumC0007b.a;
        }
        return a(bluetoothDevice, (a) null);
    }

    private static int a(BluetoothDevice bluetoothDevice, a aVar) {
        if (bluetoothDevice == null) {
            return EnumC0007b.a;
        }
        return a(bluetoothDevice.getName(), true, null);
    }

    public static int e(String str) {
        return a(str, true, null);
    }

    public static int a(String str, a aVar) {
        return a(str, true, aVar);
    }

    private static int a(String str, boolean z, a aVar) {
        String strSubstring;
        int iCharAt;
        int iCharAt2;
        int i;
        String strA = com.dothantech.common.ab.a(str);
        if (TextUtils.isEmpty(strA)) {
            return EnumC0007b.a;
        }
        int iLastIndexOf = strA.lastIndexOf(45);
        if (iLastIndexOf <= 0 || iLastIndexOf + 8 >= strA.length()) {
            return u.a(strA, aVar);
        }
        String strSubstring2 = strA.substring(iLastIndexOf + 1);
        int iLastIndexOf2 = strSubstring2.lastIndexOf(64);
        if (iLastIndexOf2 <= 0 || iLastIndexOf2 + 7 < strSubstring2.length()) {
            strSubstring = strA;
        } else {
            s.a(strSubstring2.substring(iLastIndexOf2 + 1));
            strSubstring = strA.substring(0, (strA.length() - strSubstring2.length()) + iLastIndexOf2);
            strSubstring2 = strSubstring2.substring(0, iLastIndexOf2);
            if (strSubstring2.length() < 8) {
                return u.a(strA, aVar);
            }
        }
        if (!c.a(strSubstring)) {
            return EnumC0007b.a;
        }
        String strSubstring3 = "";
        if (DzPrinter.a() && i(strA) && l("")) {
            return EnumC0007b.b;
        }
        if (!Pattern.matches("^[A-Z]{0,2}[0-9]{4,5}[0-9A-Z]{2,5}[0-9]{2}$", strSubstring2)) {
            return u.a(strA, aVar);
        }
        boolean zIsDigitsOnly = TextUtils.isDigitsOnly(strSubstring2);
        if (!Character.isDigit(strSubstring2.charAt(1))) {
            strSubstring3 = strSubstring2.substring(0, 2);
            strSubstring2 = strSubstring2.substring(2);
            iCharAt = (strSubstring3.charAt(0) * 11) + (strSubstring3.charAt(1) * '\r');
        } else if (Character.isDigit(strSubstring2.charAt(0))) {
            iCharAt = 0;
        } else {
            strSubstring3 = strSubstring2.substring(0, 1);
            strSubstring2 = strSubstring2.substring(1);
            iCharAt = strSubstring3.charAt(0) * 17;
        }
        if (strSubstring2.length() < 8 || !l(strSubstring3)) {
            return u.a(strA, aVar);
        }
        if (!zIsDigitsOnly || strSubstring2.length() >= 9 || strSubstring2.charAt(3) != '0') {
            if (zIsDigitsOnly) {
                iCharAt2 = iCharAt + ((strSubstring2.charAt(0) - '0') << 1) + ((strSubstring2.charAt(1) - '0') * 3) + ((strSubstring2.charAt(2) - '0') * 5);
                for (int i2 = 4; i2 < strSubstring2.length(); i2++) {
                    iCharAt2 += (strSubstring2.charAt(i2) - '0') * ((i2 & 1) == 0 ? 7 : 9);
                }
            } else {
                iCharAt2 = iCharAt + (strSubstring2.charAt(0) << 1) + (strSubstring2.charAt(1) * 3) + (strSubstring2.charAt(2) * 5);
                for (int i3 = 4; i3 < strSubstring2.length(); i3++) {
                    iCharAt2 += strSubstring2.charAt(i3) * ((i3 & 1) == 0 ? (char) 7 : '\t');
                }
            }
            if ("5682904137".charAt(iCharAt2 % 10) != strSubstring2.charAt(3)) {
                return u.a(strA, aVar);
            }
        }
        int i4 = Integer.parseInt(strSubstring2.substring(1, 3)) / 20;
        if (i4 == 0) {
            i = EnumC0007b.e;
        } else if (i4 == 1) {
            i = EnumC0007b.c;
        } else if (i4 == 2) {
            i = EnumC0007b.d;
        } else {
            return u.a(strA, aVar);
        }
        if (aVar != null) {
            if (strSubstring2.length() >= 9 && Character.isDigit(strSubstring2.charAt(4))) {
                int iCharAt3 = strSubstring2.charAt(4) - '0';
                aVar.c = com.dothantech.a.a.a.C0005a.a(aVar.c, 4096, iCharAt3 >= 5);
                aVar.d = com.dothantech.e.a.a[iCharAt3 % 5];
            } else {
                aVar.c &= -4097;
                if (TextUtils.isEmpty(strSubstring3)) {
                    aVar.d = com.umeng.ccg.c.n;
                } else {
                    aVar.d = 300;
                }
            }
        }
        return i;
    }

    private static boolean i(String str) {
        if (d == null) {
            synchronized (b.class) {
                HashMap<String, Boolean> map = new HashMap<>();
                String[] strArrG = com.dothantech.common.ab.g(com.dothantech.view.b.a(ab.a.f));
                if (strArrG != null) {
                    for (String str2 : strArrG) {
                        String strTrim = com.dothantech.common.ab.b(str2).trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            map.put(com.dothantech.common.ab.c(strTrim), Boolean.TRUE);
                        }
                    }
                }
                d = map;
            }
        }
        return d.containsKey(com.dothantech.common.ab.c(str));
    }

    private static boolean j(String str) {
        return "D".equals(str) || "O".equals(str);
    }

    private static boolean k(String str) {
        if (g == null) {
            d dVarM = m(com.dothantech.view.b.a(ab.a.q));
            g = dVarM.a;
            h = dVarM.b;
        }
        if (g.isEmpty() || TextUtils.isEmpty(str)) {
            return false;
        }
        if (g.containsKey(str)) {
            return g.get(str).booleanValue();
        }
        return !h;
    }

    private static boolean l(String str) {
        if (!com.dothantech.common.ab.a((CharSequence) DzPrinter.b)) {
            return true;
        }
        if (e == null) {
            d dVarM = m(com.dothantech.view.b.a(ab.a.o));
            e = dVarM.a;
            f = dVarM.b;
        }
        if (e.isEmpty()) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (j(str) || k(str)) {
            return true;
        }
        if (e.containsKey(str)) {
            return e.get(str).booleanValue();
        }
        return !f;
    }

    /* JADX INFO: compiled from: BluetoothUtils.java */
    static class d {
        HashMap<String, Boolean> a;
        boolean b;

        d(HashMap<String, Boolean> map, boolean z) {
            this.a = map;
            this.b = z;
        }
    }

    private static d m(String str) {
        HashMap map = new HashMap();
        String[] strArrG = com.dothantech.common.ab.g(str);
        boolean z = false;
        if (strArrG != null) {
            boolean z2 = false;
            for (String str2 : strArrG) {
                String strC = com.dothantech.common.ab.c(com.dothantech.common.ab.b(str2).trim());
                if (!TextUtils.isEmpty(strC)) {
                    char cCharAt = strC.charAt(0);
                    if (cCharAt == '+') {
                        String strTrim = strC.substring(1).trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            map.put(strTrim, Boolean.TRUE);
                            z2 = true;
                        }
                    } else if (cCharAt == '-') {
                        String strTrim2 = strC.substring(1).trim();
                        if (!TextUtils.isEmpty(strTrim2)) {
                            map.put(strTrim2, Boolean.FALSE);
                        }
                    } else {
                        map.put(strC, Boolean.TRUE);
                        z2 = true;
                    }
                }
            }
            z = z2;
        }
        return new d(map, z);
    }

    public static boolean f(BluetoothDevice bluetoothDevice) {
        return g(bluetoothDevice) != EnumC0007b.a;
    }

    public static IDzPrinter.PrinterAddress g(String str) {
        List<IDzPrinter.PrinterAddress> allPrinters = IDzPrinter.Factory.getAllPrinters();
        IDzPrinter.PrinterAddress printerAddress = null;
        if (allPrinters == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.indexOf(58) > 0) {
            for (IDzPrinter.PrinterAddress printerAddress2 : allPrinters) {
                if (str.equalsIgnoreCase(printerAddress2.macAddress)) {
                    return printerAddress2;
                }
            }
            return null;
        }
        for (String str2 : com.dothantech.common.ab.g(str)) {
            if (!TextUtils.isEmpty(str2)) {
                for (IDzPrinter.PrinterAddress printerAddress3 : allPrinters) {
                    if (str2.equalsIgnoreCase(printerAddress3.shownName) || str2.equalsIgnoreCase(d(printerAddress3.shownName))) {
                        printerAddress = printerAddress3;
                        break;
                    }
                }
            }
        }
        return printerAddress;
    }

    public static boolean a(String str, String str2) {
        if (a(str, true, null) == EnumC0007b.a) {
            return false;
        }
        return new c(str2).a(str);
    }

    public static boolean f(String str) {
        return a(str, true, null) != EnumC0007b.a;
    }
}
