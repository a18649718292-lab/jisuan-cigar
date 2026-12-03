package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.core.view.InputDeviceCompat;
import com.huawei.hms.network.ai.a0;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.dn;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.UByte;

/* JADX INFO: compiled from: BeaconParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements Serializable {
    protected String a;
    private Long b;
    protected Integer j;
    protected Integer k;
    protected Integer l;
    protected Integer m;
    protected Long n;
    protected Boolean o;
    protected Integer p;
    protected Integer q;
    protected Integer r;
    protected Integer s;
    protected String u;
    private static final Pattern x = Pattern.compile("i\\:(\\d+)\\-(\\d+)([blv]*)?");
    private static final Pattern y = Pattern.compile("m\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f]+)");
    private static final Pattern z = Pattern.compile("s\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f]+)");
    private static final Pattern A = Pattern.compile("d\\:(\\d+)\\-(\\d+)([bl]*)?");
    private static final Pattern B = Pattern.compile("p\\:(\\d+)\\-(\\d+)\\:?([\\-\\d]+)?");
    private static final Pattern C = Pattern.compile("x");
    private static final char[] D = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    protected final List<Integer> c = new ArrayList();
    protected final List<Integer> d = new ArrayList();
    protected final List<Boolean> e = new ArrayList();
    protected final List<Integer> f = new ArrayList();
    protected final List<Integer> g = new ArrayList();
    protected final List<Boolean> h = new ArrayList();
    protected final List<Boolean> i = new ArrayList();
    protected Boolean t = true;
    protected int[] v = {76};
    protected List<g> w = new ArrayList();

    /* JADX INFO: compiled from: BeaconParser.java */
    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    private int h() {
        List<Integer> list = this.d;
        int iIntValue = 0;
        if (list != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (iIntValue2 > iIntValue) {
                    iIntValue = iIntValue2;
                }
            }
        }
        List<Integer> list2 = this.g;
        if (list2 != null) {
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                int iIntValue3 = it2.next().intValue();
                if (iIntValue3 > iIntValue) {
                    iIntValue = iIntValue3;
                }
            }
        }
        Integer num = this.q;
        if (num != null && num.intValue() > iIntValue) {
            iIntValue = this.q.intValue();
        }
        Integer num2 = this.m;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.m.intValue();
        }
        return iIntValue + 1;
    }

    public g a(String str) {
        this.a = str;
        Log.d("BeaconParser", "Parsing beacon layout: " + str);
        String[] strArrSplit = str.split(",");
        this.o = false;
        for (String str2 : strArrSplit) {
            Matcher matcher = x.matcher(str2);
            boolean z2 = false;
            while (matcher.find()) {
                try {
                    int i = Integer.parseInt(matcher.group(1));
                    int i2 = Integer.parseInt(matcher.group(2));
                    this.e.add(Boolean.valueOf(matcher.group(3).contains("l")));
                    this.i.add(Boolean.valueOf(matcher.group(3).contains(bt.aC)));
                    this.c.add(Integer.valueOf(i));
                    this.d.add(Integer.valueOf(i2));
                    z2 = true;
                } catch (NumberFormatException unused) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher2 = A.matcher(str2);
            while (matcher2.find()) {
                try {
                    int i3 = Integer.parseInt(matcher2.group(1));
                    int i4 = Integer.parseInt(matcher2.group(2));
                    this.h.add(Boolean.valueOf(matcher2.group(3).contains("l")));
                    this.f.add(Integer.valueOf(i3));
                    this.g.add(Integer.valueOf(i4));
                    z2 = true;
                } catch (NumberFormatException unused2) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher3 = B.matcher(str2);
            while (matcher3.find()) {
                try {
                    int i5 = Integer.parseInt(matcher3.group(1));
                    int i6 = Integer.parseInt(matcher3.group(2));
                    this.r = Integer.valueOf(matcher3.group(3) != null ? Integer.parseInt(matcher3.group(3)) : 0);
                    this.p = Integer.valueOf(i5);
                    this.q = Integer.valueOf(i6);
                    z2 = true;
                } catch (NumberFormatException unused3) {
                    throw new a("Cannot parse integer power byte offset in term: " + str2);
                }
            }
            Matcher matcher4 = y.matcher(str2);
            while (matcher4.find()) {
                try {
                    int i7 = Integer.parseInt(matcher4.group(1));
                    int i8 = Integer.parseInt(matcher4.group(2));
                    this.j = Integer.valueOf(i7);
                    this.k = Integer.valueOf(i8);
                    String strGroup = matcher4.group(3);
                    try {
                        this.b = Long.decode("0x" + strGroup);
                        z2 = true;
                    } catch (NumberFormatException unused4) {
                        throw new a("Cannot parse beacon type code: " + strGroup + " in term: " + str2);
                    }
                } catch (NumberFormatException unused5) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher5 = z.matcher(str2);
            while (matcher5.find()) {
                try {
                    int i9 = Integer.parseInt(matcher5.group(1));
                    int i10 = Integer.parseInt(matcher5.group(2));
                    this.l = Integer.valueOf(i9);
                    this.m = Integer.valueOf(i10);
                    String strGroup2 = matcher5.group(3);
                    try {
                        this.n = Long.decode("0x" + strGroup2);
                        z2 = true;
                    } catch (NumberFormatException unused6) {
                        throw new a("Cannot parse serviceUuid: " + strGroup2 + " in term: " + str2);
                    }
                } catch (NumberFormatException unused7) {
                    throw new a("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher6 = C.matcher(str2);
            while (matcher6.find()) {
                this.o = true;
                z2 = true;
            }
            if (!z2) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "cannot parse term %s", str2);
                throw new a("Cannot parse beacon layout term: " + str2);
            }
        }
        if (!this.o.booleanValue()) {
            if (this.c.size() == 0 || this.d.size() == 0) {
                throw new a("You must supply at least one identifier offset with a prefix of 'i'");
            }
            if (this.p == null || this.q == null) {
                throw new a("You must supply a power byte offset with a prefix of 'p'");
            }
        }
        if (this.j == null || this.k == null) {
            throw new a("You must supply a matching beacon type expression with a prefix of 'm'");
        }
        this.s = Integer.valueOf(h());
        return this;
    }

    public int[] b() {
        return this.v;
    }

    public String c() {
        return this.a;
    }

    public Long d() {
        return this.b;
    }

    public int e() {
        return this.k.intValue();
    }

    public boolean equals(Object obj) {
        String str;
        try {
            g gVar = (g) obj;
            String str2 = gVar.a;
            return str2 != null && str2.equals(this.a) && (str = gVar.u) != null && str.equals(this.u);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int f() {
        return this.j.intValue();
    }

    public Long g() {
        return this.n;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w});
    }

    protected static String b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = b & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = D;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[b & dn.m];
        }
        return new String(cArr);
    }

    public List<g> a() {
        return new ArrayList(this.w);
    }

    public c a(byte[] bArr, int i, BluetoothDevice bluetoothDevice) {
        return a(bArr, i, bluetoothDevice, new c());
    }

    protected c a(byte[] bArr, int i, BluetoothDevice bluetoothDevice, c cVar) {
        int i2;
        com.finogeeks.mop.externallib.altbeacon.bluetooth.d next;
        int iC;
        c cVar2;
        boolean z2;
        int i3;
        String str;
        String name;
        byte[] bArrA = bArr;
        com.finogeeks.mop.externallib.altbeacon.bluetooth.a aVar = new com.finogeeks.mop.externallib.altbeacon.bluetooth.a(bArrA);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.finogeeks.mop.externallib.altbeacon.bluetooth.d> it = aVar.a().iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.d() != 22 && next.d() != -1) {
                if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Ignoring pdu type %02X", Byte.valueOf(next.d()));
                }
            } else {
                if (!com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                    break;
                }
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Processing pdu type %02X: %s with startIndex: %d, endIndex: %d", Byte.valueOf(next.d()), b(bArr), Integer.valueOf(next.c()), Integer.valueOf(next.b()));
                break;
            }
        }
        if (next == null) {
            if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "No PDUs to process in this packet.", new Object[0]);
            }
            cVar2 = cVar;
            z2 = true;
            iC = 0;
        } else {
            byte[] bArrA2 = a(d().longValue(), (this.k.intValue() - this.j.intValue()) + 1);
            byte[] bArrA3 = g() != null ? a(g().longValue(), (this.m.intValue() - this.l.intValue()) + 1, false) : null;
            iC = next.c();
            boolean z3 = g() != null ? a(bArrA, this.l.intValue() + iC, bArrA3) && a(bArrA, this.j.intValue() + iC, bArrA2) : a(bArrA, this.j.intValue() + iC, bArrA2);
            if (!z3) {
                if (g() == null) {
                    if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "This is not a matching Beacon advertisement. (Was expecting %s.  The bytes I see are: %s", a(bArrA2), b(bArr));
                    }
                } else if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "This is not a matching Beacon advertisement. Was expecting %s at offset %d and %s at offset %d.  The bytes I see are: %s", a(bArrA3), Integer.valueOf(this.l.intValue() + iC), a(bArrA2), Integer.valueOf(this.j.intValue() + iC), b(bArr));
                }
                cVar2 = null;
                z2 = true;
            } else {
                if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "This is a recognized beacon advertisement -- %s seen", a(bArrA2));
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Bytes are: %s", b(bArr));
                }
                cVar2 = cVar;
                z2 = false;
            }
            if (z3) {
                if (bArrA.length <= this.s.intValue() + iC && this.t.booleanValue()) {
                    if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Expanding buffer because it is too short to parse: " + bArrA.length + ", needed: " + (this.s.intValue() + iC), new Object[0]);
                    }
                    bArrA = a(bArrA, this.s.intValue() + iC);
                }
                for (int i4 = 0; i4 < this.d.size(); i4++) {
                    int iIntValue = this.d.get(i4).intValue() + iC;
                    if (iIntValue > next.b() && this.i.get(i4).booleanValue()) {
                        if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Need to truncate identifier by " + (iIntValue - next.b()), new Object[0]);
                        }
                        arrayList.add(h.a(bArrA, this.c.get(i4).intValue() + iC, next.b() + 1, this.e.get(i4).booleanValue()));
                    } else if (iIntValue > next.b() && !this.t.booleanValue()) {
                        if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Cannot parse identifier " + i4 + " because PDU is too short.  endIndex: " + iIntValue + " PDU endIndex: " + next.b(), new Object[0]);
                        }
                        z2 = true;
                    } else {
                        arrayList.add(h.a(bArrA, this.c.get(i4).intValue() + iC, iIntValue + 1, this.e.get(i4).booleanValue()));
                    }
                }
                int i5 = 0;
                while (i5 < this.g.size()) {
                    int iIntValue2 = this.g.get(i5).intValue() + iC;
                    if (iIntValue2 > next.b() && !this.t.booleanValue()) {
                        if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Cannot parse data field " + i5 + " because PDU is too short.  endIndex: " + iIntValue2 + " PDU endIndex: " + next.b() + ".  Setting value to 0", new Object[i2]);
                        }
                        i3 = iC;
                        arrayList2.add(new Long(0L));
                    } else {
                        i3 = iC;
                        arrayList2.add(Long.decode(a(bArrA, this.f.get(i5).intValue() + i3, iIntValue2, this.h.get(i5).booleanValue())));
                    }
                    i5++;
                    iC = i3;
                    i2 = 0;
                }
                int i6 = iC;
                if (this.p != null) {
                    int iIntValue3 = this.q.intValue() + i6;
                    try {
                        if (iIntValue3 > next.b() && !this.t.booleanValue()) {
                            try {
                                if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("BeaconParser", "Cannot parse power field because PDU is too short.  endIndex: " + iIntValue3 + " PDU endIndex: " + next.b(), new Object[0]);
                                }
                                iC = i6;
                                z2 = true;
                            } catch (NullPointerException unused) {
                                z2 = true;
                                iC = i6;
                            } catch (NumberFormatException unused2) {
                                z2 = true;
                                iC = i6;
                            }
                        } else {
                            int i7 = Integer.parseInt(a(bArrA, this.p.intValue() + i6, this.q.intValue() + i6, false)) + this.r.intValue();
                            if (i7 > 127) {
                                i7 += InputDeviceCompat.SOURCE_ANY;
                            }
                            cVar2.f = i7;
                        }
                    } catch (NullPointerException | NumberFormatException unused3) {
                    }
                    iC = i6;
                } else {
                    iC = i6;
                }
            }
        }
        if (z2) {
            return null;
        }
        int i8 = Integer.parseInt(a(bArrA, this.j.intValue() + iC, this.k.intValue() + iC, false));
        int i9 = Integer.parseInt(a(bArrA, iC, iC + 1, true));
        if (bluetoothDevice != null) {
            String address = bluetoothDevice.getAddress();
            name = bluetoothDevice.getName();
            str = address;
        } else {
            str = null;
            name = null;
        }
        cVar2.a = arrayList;
        cVar2.b = arrayList2;
        cVar2.e = i;
        cVar2.k = i8;
        Long l = this.n;
        if (l != null) {
            cVar2.m = (int) l.longValue();
        } else {
            cVar2.m = -1;
        }
        cVar2.g = str;
        cVar2.n = name;
        cVar2.l = i9;
        cVar2.o = this.u;
        cVar2.p = this.w.size() > 0 || this.o.booleanValue();
        return cVar2;
    }

    public static byte[] a(long j, int i) {
        return a(j, i, true);
    }

    public static byte[] a(long j, int i, boolean z2) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = ((i - (z2 ? i2 : (i - i2) - 1)) - 1) * 8;
            bArr[i2] = (byte) ((j & (255 << i3)) >> i3);
        }
        return bArr;
    }

    private boolean a(byte[] bArr, int i, byte[] bArr2) {
        int length = bArr2.length;
        if (bArr.length - i < length) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private String a(byte[] bArr, int i, int i2, boolean z2) {
        int i3 = i2 - i;
        int i4 = i3 + 1;
        byte[] bArr2 = new byte[i4];
        if (z2) {
            for (int i5 = 0; i5 <= i3; i5++) {
                bArr2[i5] = bArr[((i + i4) - 1) - i5];
            }
        } else {
            for (int i6 = 0; i6 <= i3; i6++) {
                bArr2[i6] = bArr[i + i6];
            }
        }
        if (i4 < 5) {
            long jPow = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                jPow += ((long) (bArr2[(i4 - i7) - 1] & UByte.MAX_VALUE)) * ((long) Math.pow(256.0d, ((double) i7) * 1.0d));
            }
            return Long.toString(jPow);
        }
        String strB = b(bArr2);
        if (i4 == 16) {
            return strB.substring(0, 8) + a0.n + strB.substring(8, 12) + a0.n + strB.substring(12, 16) + a0.n + strB.substring(16, 20) + a0.n + strB.substring(20, 32);
        }
        return "0x" + strB;
    }

    private byte[] a(byte[] bArr, int i) {
        return bArr.length >= i ? bArr : Arrays.copyOf(bArr, i);
    }
}
