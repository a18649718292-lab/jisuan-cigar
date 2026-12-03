package com.huawei.hms.network.ai;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.EmuiUtil;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.conf.api.ConfigAPI;
import com.huawei.hms.network.inner.api.NetworkService;
import com.huawei.hms.network.netdiag.cache.SignalInfoCache;
import com.huawei.hms.network.netdiag.info.SignalInfoMetrics;
import com.huawei.hms.network.netdiag.tools.NetDetectAndPolicy;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class t implements g {
    public static final String A = "protocol";
    public static final String B = "networkType";
    public static final int F = 24;
    public static final long G = 30000;
    public static final String H = ",";
    public static final String I = ":";
    public static final String M = "connect_time_2s.model";
    public static final String N = "connect_time_4s.model";
    public static final String O = "connect_time_fail.model";
    public static final String m = "ConnectTimeoutModelData";
    public static final String q = "ttfb";
    public static final String u = "networkChange";
    public float a = 0.94f;
    public float b = 0.95f;
    public float c = 0.8f;
    public LinkedHashMap<Long, C0348r> d = new LinkedHashMap<>();
    public v e = null;
    public int[] f = new int[24];
    public int[] g = new int[24];
    public n0 h = null;
    public n0 i = null;
    public n0 j = null;
    public int k = 0;
    public final Object l = new Object();
    public static final String n = "table_connecttimeout";
    public static final String o = "starttime";
    public static final String p = "connecttime";
    public static final String J = String.format(Locale.ENGLISH, "create table if not exists %s(%s long, %s long, %s long)", n, o, p, "ttfb");
    public static final String r = "table_laststatus";
    public static final String s = "wifiSignalStrength";
    public static final String t = "mobileSignalStrength";
    public static final String v = "callStartNetworkType";
    public static final String w = "rcReqStartTime";
    public static final String x = "csRsrq";
    public static final String y = "csRssnr";
    public static final String z = "csRssi";
    public static final String K = String.format(Locale.ENGLISH, "create table if not exists %s(%s integer, %s integer, %s integer, %s integer, %s long, %s long, %s long, %s integer, %s integer, %s integer, %s varchar(128), %s integer)", r, s, t, "networkChange", v, w, p, "ttfb", x, y, z, "protocol", "networkType");
    public static final String C = "table_timezone";
    public static final String D = "timezoneArray";
    public static final String E = "timezoneCountArray";
    public static final String L = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(168), %s varchar(264))", C, D, E);

    public class a implements Runnable {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.this.a((List<Long>) this.a);
        }
    }

    private String a(int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < iArr.length; i++) {
            if (i != iArr.length - 1) {
                stringBuffer.append(iArr[i] + ",");
            } else {
                stringBuffer.append(iArr[i]);
            }
        }
        return stringBuffer.toString();
    }

    private void a(long j) {
        if (j <= 30000) {
            int iL = l();
            int[] iArr = this.f;
            long j2 = iArr[iL];
            int[] iArr2 = this.g;
            int i = iArr2[iL];
            if (j2 == 0) {
                iArr[iL] = (int) j;
            } else {
                iArr[iL] = (int) (((j2 * ((long) i)) + j) / ((long) (i + 1)));
            }
            iArr2[iL] = i + 1;
        }
    }

    private void a(String str, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        HashMap map = new HashMap();
        map.put(j.h, b.e);
        map.put(j.o, str);
        map.put(j.p, String.valueOf(jElapsedRealtime));
        j.a(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Long> list) {
        Logger.e(m, " deleteDb");
        int size = list.size();
        String[] strArr = new String[size];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = String.valueOf(list.get(i));
        }
        SQLiteDatabase sQLiteDatabaseD = c.f().d();
        if (sQLiteDatabaseD != null) {
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    for (int i2 = 0; i2 < size; i2++) {
                        c.f().a(n, "starttime = ?", new String[]{strArr[i2]});
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                } finally {
                    sQLiteDatabaseD.endTransaction();
                }
            } catch (Throwable unused) {
                Logger.w(m, "Transaction will roll back in deleteDb");
            }
        }
    }

    private boolean a(int i) {
        return (i == -1 || i == 1 || i == 5) ? false : true;
    }

    private boolean a(n0 n0Var, m0 m0Var, float f) {
        float[] fArrA = n0Var.a(m0Var);
        return fArrA.length > 0 && fArrA[0] > f;
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        Logger.i(m, "connectTimeout modle create status table");
        try {
            sQLiteDatabase.execSQL(K);
        } catch (SQLException unused) {
            Logger.e(m, "execSQL fail on create status table");
        }
    }

    private void c(SQLiteDatabase sQLiteDatabase) {
        Logger.i(m, "connectTimeout modle create time table");
        try {
            sQLiteDatabase.execSQL(J);
        } catch (SQLException unused) {
            Logger.e(m, "execSQL fail on create time table");
        }
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        Logger.i(m, "connectTimeout timezone create time table");
        try {
            sQLiteDatabase.execSQL(L);
        } catch (SQLException unused) {
            Logger.e(m, "execSQL fail on create timezone table");
        }
    }

    private void i() {
        Cursor cursor = null;
        try {
            Cursor cursorA = c.f().a(n);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex(o);
                    int columnIndex2 = cursorA.getColumnIndex(p);
                    int columnIndex3 = cursorA.getColumnIndex("ttfb");
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(o, Long.valueOf(cursorA.getLong(columnIndex)));
                        contentValues.put(p, Long.valueOf(cursorA.getLong(columnIndex2)));
                        contentValues.put("ttfb", Long.valueOf(cursorA.getLong(columnIndex3)));
                        c.f().a(n, contentValues);
                    }
                    if (c.f().a(c.f().c(), n, (String) null, (String[]) null) == 1) {
                        Logger.i(m, "InitModel checkTableConnecttimeoutData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(m, "meet exception when checkTableConnecttimeoutData");
                        return;
                    } finally {
                        IoUtils.close(cursor);
                    }
                }
            }
            IoUtils.close(cursorA);
        } catch (Throwable unused2) {
        }
    }

    private void j() {
        String str;
        Cursor cursor;
        String str2 = "networkType";
        String str3 = t;
        try {
            Cursor cursorA = c.f().a(r);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex(s);
                    try {
                        int columnIndex2 = cursorA.getColumnIndex(t);
                        String str4 = r;
                        int columnIndex3 = cursorA.getColumnIndex("networkChange");
                        String str5 = "networkChange";
                        int columnIndex4 = cursorA.getColumnIndex(v);
                        String str6 = v;
                        int columnIndex5 = cursorA.getColumnIndex(w);
                        String str7 = w;
                        int columnIndex6 = cursorA.getColumnIndex(p);
                        String str8 = p;
                        int columnIndex7 = cursorA.getColumnIndex("ttfb");
                        String str9 = "ttfb";
                        int columnIndex8 = cursorA.getColumnIndex(x);
                        String str10 = x;
                        int columnIndex9 = cursorA.getColumnIndex(y);
                        String str11 = y;
                        int columnIndex10 = cursorA.getColumnIndex(z);
                        String str12 = z;
                        int columnIndex11 = cursorA.getColumnIndex("protocol");
                        String str13 = "protocol";
                        int columnIndex12 = cursorA.getColumnIndex("networkType");
                        while (cursorA.moveToNext()) {
                            String str14 = str2;
                            ContentValues contentValues = new ContentValues();
                            int i = columnIndex;
                            contentValues.put(s, Integer.valueOf(cursorA.getInt(columnIndex)));
                            contentValues.put(str3, Integer.valueOf(cursorA.getInt(columnIndex2)));
                            String str15 = str3;
                            String str16 = str5;
                            contentValues.put(str16, Integer.valueOf(cursorA.getInt(columnIndex3)));
                            Integer numValueOf = Integer.valueOf(cursorA.getInt(columnIndex4));
                            int i2 = columnIndex4;
                            String str17 = str6;
                            contentValues.put(str17, numValueOf);
                            Long lValueOf = Long.valueOf(cursorA.getLong(columnIndex5));
                            int i3 = columnIndex5;
                            String str18 = str7;
                            contentValues.put(str18, lValueOf);
                            Long lValueOf2 = Long.valueOf(cursorA.getLong(columnIndex6));
                            int i4 = columnIndex6;
                            String str19 = str8;
                            contentValues.put(str19, lValueOf2);
                            Long lValueOf3 = Long.valueOf(cursorA.getLong(columnIndex7));
                            int i5 = columnIndex7;
                            String str20 = str9;
                            contentValues.put(str20, lValueOf3);
                            Integer numValueOf2 = Integer.valueOf(cursorA.getInt(columnIndex8));
                            int i6 = columnIndex8;
                            String str21 = str10;
                            contentValues.put(str21, numValueOf2);
                            Integer numValueOf3 = Integer.valueOf(cursorA.getInt(columnIndex9));
                            int i7 = columnIndex9;
                            String str22 = str11;
                            contentValues.put(str22, numValueOf3);
                            Integer numValueOf4 = Integer.valueOf(cursorA.getInt(columnIndex10));
                            int i8 = columnIndex10;
                            String str23 = str12;
                            contentValues.put(str23, numValueOf4);
                            String string = cursorA.getString(columnIndex11);
                            int i9 = columnIndex11;
                            String str24 = str13;
                            contentValues.put(str24, string);
                            int i10 = columnIndex12;
                            contentValues.put(str14, Integer.valueOf(cursorA.getInt(columnIndex12)));
                            String str25 = str4;
                            c.f().a(str25, contentValues);
                            str4 = str25;
                            columnIndex12 = i10;
                            str2 = str14;
                            columnIndex = i;
                            str13 = str24;
                            columnIndex11 = i9;
                            str12 = str23;
                            columnIndex10 = i8;
                            str11 = str22;
                            columnIndex9 = i7;
                            str10 = str21;
                            columnIndex8 = i6;
                            str9 = str20;
                            columnIndex7 = i5;
                            str8 = str19;
                            columnIndex6 = i4;
                            str7 = str18;
                            columnIndex5 = i3;
                            str6 = str17;
                            columnIndex4 = i2;
                            str5 = str16;
                            str3 = str15;
                        }
                        if (c.f().a(c.f().c(), str4, (String) null, (String[]) null) == 1) {
                            str = m;
                            try {
                                Logger.i(str, "InitModel checkTableLaststatusData success");
                            } catch (Throwable unused) {
                                cursor = cursorA;
                                try {
                                    Logger.e(str, "meet exception when checkTableLaststatusData");
                                    return;
                                } finally {
                                    IoUtils.close(cursor);
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                        str = m;
                    }
                } catch (Throwable unused3) {
                    str = m;
                }
            }
            IoUtils.close(cursorA);
        } catch (Throwable unused4) {
            str = m;
            cursor = null;
        }
    }

    private void k() {
        Cursor cursor = null;
        try {
            Cursor cursorA = c.f().a(C);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex(D);
                    int columnIndex2 = cursorA.getColumnIndex(E);
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(D, cursorA.getString(columnIndex));
                        contentValues.put(E, cursorA.getString(columnIndex2));
                        c.f().a(C, contentValues);
                    }
                    if (c.f().a(c.f().c(), C, (String) null, (String[]) null) == 1) {
                        Logger.i(m, "InitModel checkTableTimezoneData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(m, "meet exception when checkTableTimezoneData");
                        return;
                    } finally {
                        IoUtils.close(cursor);
                    }
                }
            }
            IoUtils.close(cursorA);
        } catch (Throwable unused2) {
        }
    }

    private int l() {
        return Integer.parseInt(new SimpleDateFormat("HH", Locale.ENGLISH).format(new Date()));
    }

    private void m() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Long, C0348r>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Long, C0348r> next = it.next();
            if (System.currentTimeMillis() - next.getKey().longValue() <= 600000) {
                break;
            }
            arrayList.add(next.getKey());
            it.remove();
        }
        if (arrayList.size() != 0) {
            e.a().a(new a(arrayList));
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public Object a() {
        v vVar;
        Cursor cursorA;
        v vVar2;
        synchronized (this.l) {
            try {
                cursorA = c.f().a(r, null, null, null, null, null, null);
                try {
                    int columnIndex = cursorA.getColumnIndex(s);
                    int columnIndex2 = cursorA.getColumnIndex(t);
                    int columnIndex3 = cursorA.getColumnIndex("networkChange");
                    int columnIndex4 = cursorA.getColumnIndex(v);
                    int columnIndex5 = cursorA.getColumnIndex(w);
                    int columnIndex6 = cursorA.getColumnIndex(p);
                    int columnIndex7 = cursorA.getColumnIndex("ttfb");
                    int columnIndex8 = cursorA.getColumnIndex(x);
                    int columnIndex9 = cursorA.getColumnIndex(y);
                    int columnIndex10 = cursorA.getColumnIndex(z);
                    int columnIndex11 = cursorA.getColumnIndex("protocol");
                    int columnIndex12 = cursorA.getColumnIndex("networkType");
                    int i = columnIndex11;
                    Logger.i(m, "size " + cursorA.getCount());
                    while (cursorA.moveToNext()) {
                        v vVar3 = new v();
                        this.e = vVar3;
                        vVar3.h(cursorA.getInt(columnIndex));
                        this.e.e(cursorA.getInt(columnIndex2));
                        this.e.f(cursorA.getInt(columnIndex3));
                        this.e.a(cursorA.getInt(columnIndex4));
                        int i2 = columnIndex;
                        int i3 = columnIndex2;
                        this.e.b(cursorA.getLong(columnIndex5));
                        this.e.a(cursorA.getLong(columnIndex6));
                        this.e.c(cursorA.getLong(columnIndex7));
                        this.e.b(cursorA.getInt(columnIndex8));
                        this.e.d(cursorA.getInt(columnIndex9));
                        this.e.c(cursorA.getInt(columnIndex10));
                        int i4 = i;
                        this.e.a(cursorA.getString(i4));
                        int i5 = columnIndex12;
                        this.e.g(cursorA.getInt(i5));
                        i = i4;
                        columnIndex = i2;
                        columnIndex12 = i5;
                        columnIndex2 = i3;
                    }
                } catch (Throwable unused) {
                    vVar = null;
                    try {
                        this.e = vVar;
                        Logger.e(m, "meet exception when getting connecttimeout status data");
                    } catch (Throwable th) {
                        IoUtils.close(cursorA);
                        throw th;
                    }
                }
            } catch (Throwable unused2) {
                vVar = null;
                cursorA = null;
            }
            IoUtils.close(cursorA);
            vVar2 = this.e;
        }
        return vVar2;
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase) {
        c(sQLiteDatabase);
        b(sQLiteDatabase);
        d(sQLiteDatabase);
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public void a(v vVar) {
        Logger.i(m, "addNetworkStatusCache");
        synchronized (this.l) {
            SQLiteDatabase sQLiteDatabaseD = c.f().d();
            if (sQLiteDatabaseD == null) {
                return;
            }
            this.e = vVar;
            this.d.put(Long.valueOf(vVar.j()), new C0348r(vVar.j(), vVar.b(), vVar.k()));
            a(vVar.b());
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(o, Long.valueOf(vVar.j()));
                    contentValues.put(p, Long.valueOf(vVar.b()));
                    contentValues.put("ttfb", Long.valueOf(vVar.k()));
                    c.f().a(n, contentValues);
                    c.f().a(r, null, null);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(s, Integer.valueOf(vVar.l()));
                    contentValues2.put(t, Integer.valueOf(vVar.f()));
                    contentValues2.put("networkChange", Integer.valueOf(vVar.g()));
                    contentValues2.put(v, Integer.valueOf(vVar.a()));
                    contentValues2.put(w, Long.valueOf(vVar.j()));
                    contentValues2.put(p, Long.valueOf(vVar.b()));
                    contentValues2.put("ttfb", Long.valueOf(vVar.k()));
                    contentValues2.put(x, Integer.valueOf(vVar.c()));
                    contentValues2.put(y, Integer.valueOf(vVar.e()));
                    contentValues2.put(z, Integer.valueOf(vVar.d()));
                    contentValues2.put("protocol", vVar.i());
                    contentValues2.put("networkType", Integer.valueOf(vVar.h()));
                    c.f().a(r, contentValues2);
                    if (vVar.b() <= 30000) {
                        c.f().a(C, null, null);
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put(D, a(this.f));
                        contentValues3.put(E, a(this.g));
                        c.f().a(C, contentValues3);
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable unused) {
                    Logger.w(m, "Transaction will roll back in addNetworkStatusCache");
                }
                sQLiteDatabaseD.endTransaction();
            } catch (Throwable th) {
                sQLiteDatabaseD.endTransaction();
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(Object obj) {
    }

    @Override // com.huawei.hms.network.ai.g
    public Object b() {
        Cursor cursorA;
        LinkedHashMap<Long, C0348r> linkedHashMap;
        synchronized (this.l) {
            this.d.clear();
            try {
                cursorA = c.f().a(n, null, null, null, null, null, null);
                try {
                    int columnIndex = cursorA.getColumnIndex(o);
                    int columnIndex2 = cursorA.getColumnIndex(p);
                    int columnIndex3 = cursorA.getColumnIndex("ttfb");
                    Logger.i(m, "size " + cursorA.getCount());
                    while (cursorA.moveToNext()) {
                        long j = cursorA.getLong(columnIndex);
                        this.d.put(Long.valueOf(j), new C0348r(j, cursorA.getLong(columnIndex2), cursorA.getLong(columnIndex3)));
                    }
                } catch (Throwable unused) {
                    try {
                        Logger.e(m, "meet exception when getting connecttimeout model data");
                    } catch (Throwable th) {
                        IoUtils.close(cursorA);
                        throw th;
                    }
                }
            } catch (Throwable unused2) {
                cursorA = null;
            }
            IoUtils.close(cursorA);
            linkedHashMap = this.d;
        }
        return linkedHashMap;
    }

    @Override // com.huawei.hms.network.ai.g
    public void c() {
        j();
        i();
        k();
    }

    @Override // com.huawei.hms.network.ai.g
    public void d() {
    }

    /* JADX WARN: Code duplicated, block: B:101:0x034b  */
    /* JADX WARN: Code duplicated, block: B:103:0x034f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0352  */
    /* JADX WARN: Code duplicated, block: B:109:0x03bf A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:85:0x0317, B:87:0x0321, B:88:0x0328, B:91:0x032c, B:93:0x0338, B:94:0x033d, B:97:0x0341, B:105:0x0355, B:107:0x039b, B:109:0x03bf, B:110:0x03c4, B:113:0x03c8, B:114:0x03cd, B:140:0x0401, B:119:0x03d5, B:121:0x03e5, B:126:0x03f0, B:130:0x03f6, B:132:0x03f8, B:135:0x03fc), top: B:148:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x03c8 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:85:0x0317, B:87:0x0321, B:88:0x0328, B:91:0x032c, B:93:0x0338, B:94:0x033d, B:97:0x0341, B:105:0x0355, B:107:0x039b, B:109:0x03bf, B:110:0x03c4, B:113:0x03c8, B:114:0x03cd, B:140:0x0401, B:119:0x03d5, B:121:0x03e5, B:126:0x03f0, B:130:0x03f6, B:132:0x03f8, B:135:0x03fc), top: B:148:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01da  */
    /* JADX WARN: Code duplicated, block: B:64:0x01df A[Catch: all -> 0x03ff, TryCatch #2 {all -> 0x03ff, blocks: (B:11:0x001e, B:13:0x002d, B:16:0x0033, B:48:0x013c, B:60:0x01ca, B:68:0x01f4, B:64:0x01df, B:34:0x00e9, B:44:0x0118), top: B:148:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x0204  */
    /* JADX WARN: Code duplicated, block: B:75:0x0207  */
    /* JADX WARN: Code duplicated, block: B:76:0x0211  */
    /* JADX WARN: Code duplicated, block: B:78:0x0214  */
    /* JADX WARN: Code duplicated, block: B:79:0x021c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0321 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:85:0x0317, B:87:0x0321, B:88:0x0328, B:91:0x032c, B:93:0x0338, B:94:0x033d, B:97:0x0341, B:105:0x0355, B:107:0x039b, B:109:0x03bf, B:110:0x03c4, B:113:0x03c8, B:114:0x03cd, B:140:0x0401, B:119:0x03d5, B:121:0x03e5, B:126:0x03f0, B:130:0x03f6, B:132:0x03f8, B:135:0x03fc), top: B:148:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:91:0x032c A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:85:0x0317, B:87:0x0321, B:88:0x0328, B:91:0x032c, B:93:0x0338, B:94:0x033d, B:97:0x0341, B:105:0x0355, B:107:0x039b, B:109:0x03bf, B:110:0x03c4, B:113:0x03c8, B:114:0x03cd, B:140:0x0401, B:119:0x03d5, B:121:0x03e5, B:126:0x03f0, B:130:0x03f6, B:132:0x03f8, B:135:0x03fc), top: B:148:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0338 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:85:0x0317, B:87:0x0321, B:88:0x0328, B:91:0x032c, B:93:0x0338, B:94:0x033d, B:97:0x0341, B:105:0x0355, B:107:0x039b, B:109:0x03bf, B:110:0x03c4, B:113:0x03c8, B:114:0x03cd, B:140:0x0401, B:119:0x03d5, B:121:0x03e5, B:126:0x03f0, B:130:0x03f6, B:132:0x03f8, B:135:0x03fc), top: B:148:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0341 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:85:0x0317, B:87:0x0321, B:88:0x0328, B:91:0x032c, B:93:0x0338, B:94:0x033d, B:97:0x0341, B:105:0x0355, B:107:0x039b, B:109:0x03bf, B:110:0x03c4, B:113:0x03c8, B:114:0x03cd, B:140:0x0401, B:119:0x03d5, B:121:0x03e5, B:126:0x03f0, B:130:0x03f6, B:132:0x03f8, B:135:0x03fc), top: B:148:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0347  */
    public int e() throws Throwable {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        m0 m0VarA;
        int iL;
        int i20;
        int i21;
        int i22;
        float[] fArr;
        if (this.h == null || this.i == null || this.j == null) {
            Logger.i(m, "predictor is null");
            return -1;
        }
        Logger.i(m, "getAiConnectTimeout");
        synchronized (this.l) {
            try {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    m();
                    if (this.d.size() != 0 && this.e != null) {
                        SignalInfoMetrics signalInfoMetricsPeekLastInfo = SignalInfoCache.getInstance().peekLastInfo();
                        float fH = o0.h(signalInfoMetricsPeekLastInfo.getWifiSignalStrength());
                        float f6 = o0.f(signalInfoMetricsPeekLastInfo.getMobileSignalStrength());
                        int iG = o0.g(NetDetectAndPolicy.obtainNetworkChanged(SystemClock.elapsedRealtime() - 100, SystemClock.elapsedRealtime()));
                        float fC = o0.c(signalInfoMetricsPeekLastInfo.getLteRsrq());
                        float fE = o0.e(signalInfoMetricsPeekLastInfo.getLteRssnr());
                        float fD = o0.d(signalInfoMetricsPeekLastInfo.getLteRssi());
                        int i23 = iG;
                        long jA = o0.a((Map<Long, C0348r>) this.d);
                        float fA = o0.a(this.d);
                        long jB = this.e.b();
                        int iG2 = o0.g(this.e.g());
                        int networkType = NetworkUtil.getNetworkType(ContextHolder.getAppContext());
                        int iA = this.e.a();
                        try {
                            if (iA != -1 || networkType == -1) {
                                if (iA == -1 || networkType != -1) {
                                    if (iA == 5) {
                                        i2 = 1;
                                        i3 = networkType == 1 ? 1 : 0;
                                        i4 = 0;
                                    } else {
                                        i2 = 1;
                                    }
                                    if (a(iA) && networkType == i2) {
                                        fC = fC;
                                        fH = fH;
                                        f6 = f6;
                                        fE = fE;
                                        fD = fD;
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                        i6 = 1;
                                        i7 = 0;
                                        i8 = 0;
                                    } else {
                                        if (iA == i2) {
                                            if (networkType == 5) {
                                                fC = fC;
                                                fH = fH;
                                                f6 = f6;
                                                fE = fE;
                                                fD = fD;
                                                i3 = 0;
                                                i4 = 0;
                                                i5 = 0;
                                                i6 = 0;
                                                i7 = 1;
                                            } else {
                                                i2 = 1;
                                            }
                                            i8 = 0;
                                        }
                                        if (iA == i2 && a(networkType)) {
                                            fC = fC;
                                            fH = fH;
                                            f6 = f6;
                                            fE = fE;
                                            fD = fD;
                                            i3 = 0;
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                            i7 = 0;
                                            i8 = 1;
                                        } else {
                                            i4 = 0;
                                        }
                                    }
                                } else {
                                    fC = fC;
                                    fH = fH;
                                    f6 = f6;
                                    fE = fE;
                                    fD = fD;
                                    i3 = 0;
                                    i4 = 0;
                                    i5 = 1;
                                    i6 = 0;
                                    i7 = 0;
                                    i8 = 0;
                                }
                                float fH2 = o0.h(this.e.l());
                                float f7 = o0.f(this.e.f());
                                int i24 = i7;
                                int iB = o0.b(signalInfoMetricsPeekLastInfo.getMobileSignalStrength(), this.e.f());
                                int iC = o0.c(signalInfoMetricsPeekLastInfo.getWifiSignalStrength(), this.e.l());
                                int iA2 = o0.a(signalInfoMetricsPeekLastInfo.getLteRsrq(), this.e.c());
                                int iA3 = o0.a(signalInfoMetricsPeekLastInfo.getLteRssnr(), this.e.e());
                                int iA4 = o0.a(signalInfoMetricsPeekLastInfo.getLteRssi(), this.e.d());
                                if (a(networkType)) {
                                    if (networkType == 5) {
                                        i9 = 0;
                                        i10 = 0;
                                        i11 = 0;
                                        i12 = 1;
                                    } else {
                                        if (networkType == -1) {
                                            i9 = 0;
                                            i10 = 0;
                                            i11 = 1;
                                        } else {
                                            i9 = 0;
                                            i10 = 1;
                                        }
                                        i12 = 0;
                                    }
                                    int i25 = i9;
                                    if (this.e.i().equals("h2")) {
                                        if (this.e.i().equals("http/1.1")) {
                                            i13 = 0;
                                            i14 = 1;
                                        } else {
                                            i13 = 0;
                                            i14 = 0;
                                            i15 = 1;
                                        }
                                        if (a(iA)) {
                                            if (iA == 5) {
                                                i23 = i23;
                                                i16 = 0;
                                                i17 = 0;
                                                i18 = 0;
                                                i19 = 1;
                                            } else {
                                                if (iA == -1) {
                                                    i23 = i23;
                                                    i16 = 0;
                                                    i17 = 0;
                                                    i18 = 1;
                                                } else {
                                                    i16 = 0;
                                                    i17 = 1;
                                                }
                                                i19 = 0;
                                            }
                                            f = i23;
                                            float f8 = iA4;
                                            f2 = i25;
                                            f3 = i12;
                                            f4 = i11;
                                            f5 = i10;
                                            float[] fArr2 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f8, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                            Logger.d(m, "featureArray:" + Arrays.toString(fArr2));
                                            m0VarA = m0.a.a(fArr2, false);
                                            if (a(this.h, m0VarA, this.a)) {
                                                a("1", jElapsedRealtime);
                                                return 2000;
                                            }
                                            if (a(this.i, m0VarA, this.b)) {
                                                a("2", jElapsedRealtime);
                                                return 4000;
                                            }
                                            iL = l();
                                            if (iL < 8) {
                                                if (iL > 18) {
                                                    i20 = 1;
                                                    i21 = 0;
                                                } else {
                                                    i20 = 0;
                                                    i21 = 0;
                                                    i22 = 1;
                                                }
                                                fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                                Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                                if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                                    a(b.q, jElapsedRealtime);
                                                    return 4000;
                                                }
                                                a("0", jElapsedRealtime);
                                                return 10001;
                                            }
                                            i20 = 0;
                                            i21 = 1;
                                            i22 = 0;
                                            fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                            Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                            if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                                a(b.q, jElapsedRealtime);
                                                return 4000;
                                            }
                                            a("0", jElapsedRealtime);
                                            return 10001;
                                        }
                                        i16 = 1;
                                        i17 = 0;
                                        i18 = 0;
                                        i19 = 0;
                                        f = i23;
                                        float f9 = iA4;
                                        f2 = i25;
                                        f3 = i12;
                                        f4 = i11;
                                        f5 = i10;
                                        float[] fArr3 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f9, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                        Logger.d(m, "featureArray:" + Arrays.toString(fArr3));
                                        m0VarA = m0.a.a(fArr3, false);
                                        if (a(this.h, m0VarA, this.a)) {
                                            a("1", jElapsedRealtime);
                                            return 2000;
                                        }
                                        if (a(this.i, m0VarA, this.b)) {
                                            a("2", jElapsedRealtime);
                                            return 4000;
                                        }
                                        iL = l();
                                        if (iL < 8) {
                                            if (iL > 18) {
                                                i20 = 1;
                                                i21 = 0;
                                            } else {
                                                i20 = 0;
                                                i21 = 0;
                                                i22 = 1;
                                            }
                                            fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                            Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                            if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                                a(b.q, jElapsedRealtime);
                                                return 4000;
                                            }
                                            a("0", jElapsedRealtime);
                                            return 10001;
                                        }
                                        i20 = 0;
                                        i21 = 1;
                                        i22 = 0;
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i13 = 1;
                                    i14 = 0;
                                    i15 = 0;
                                    if (a(iA)) {
                                        if (iA == 5) {
                                            i23 = i23;
                                            i16 = 0;
                                            i17 = 0;
                                            i18 = 0;
                                            i19 = 1;
                                        } else {
                                            if (iA == -1) {
                                                i23 = i23;
                                                i16 = 0;
                                                i17 = 0;
                                                i18 = 1;
                                            } else {
                                                i16 = 0;
                                                i17 = 1;
                                            }
                                            i19 = 0;
                                        }
                                        f = i23;
                                        float f10 = iA4;
                                        f2 = i25;
                                        f3 = i12;
                                        f4 = i11;
                                        f5 = i10;
                                        float[] fArr4 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f10, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                        Logger.d(m, "featureArray:" + Arrays.toString(fArr4));
                                        m0VarA = m0.a.a(fArr4, false);
                                        if (a(this.h, m0VarA, this.a)) {
                                            a("1", jElapsedRealtime);
                                            return 2000;
                                        }
                                        if (a(this.i, m0VarA, this.b)) {
                                            a("2", jElapsedRealtime);
                                            return 4000;
                                        }
                                        iL = l();
                                        if (iL < 8) {
                                            if (iL > 18) {
                                                i20 = 1;
                                                i21 = 0;
                                            } else {
                                                i20 = 0;
                                                i21 = 0;
                                                i22 = 1;
                                            }
                                            fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                            Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                            if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                                a(b.q, jElapsedRealtime);
                                                return 4000;
                                            }
                                            a("0", jElapsedRealtime);
                                            return 10001;
                                        }
                                        i20 = 0;
                                        i21 = 1;
                                        i22 = 0;
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i16 = 1;
                                    i17 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                    f = i23;
                                    float f11 = iA4;
                                    f2 = i25;
                                    f3 = i12;
                                    f4 = i11;
                                    f5 = i10;
                                    float[] fArr5 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f11, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                    Logger.d(m, "featureArray:" + Arrays.toString(fArr5));
                                    m0VarA = m0.a.a(fArr5, false);
                                    if (a(this.h, m0VarA, this.a)) {
                                        a("1", jElapsedRealtime);
                                        return 2000;
                                    }
                                    if (a(this.i, m0VarA, this.b)) {
                                        a("2", jElapsedRealtime);
                                        return 4000;
                                    }
                                    iL = l();
                                    if (iL < 8) {
                                        if (iL > 18) {
                                            i20 = 1;
                                            i21 = 0;
                                        } else {
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 1;
                                        }
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i20 = 0;
                                    i21 = 1;
                                    i22 = 0;
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i9 = 1;
                                i10 = 0;
                                i11 = 0;
                                i12 = 0;
                                int i26 = i9;
                                if (this.e.i().equals("h2")) {
                                    if (this.e.i().equals("http/1.1")) {
                                        i13 = 0;
                                        i14 = 1;
                                    } else {
                                        i13 = 0;
                                        i14 = 0;
                                        i15 = 1;
                                    }
                                    if (a(iA)) {
                                        if (iA == 5) {
                                            i23 = i23;
                                            i16 = 0;
                                            i17 = 0;
                                            i18 = 0;
                                            i19 = 1;
                                        } else {
                                            if (iA == -1) {
                                                i23 = i23;
                                                i16 = 0;
                                                i17 = 0;
                                                i18 = 1;
                                            } else {
                                                i16 = 0;
                                                i17 = 1;
                                            }
                                            i19 = 0;
                                        }
                                        f = i23;
                                        float f12 = iA4;
                                        f2 = i26;
                                        f3 = i12;
                                        f4 = i11;
                                        f5 = i10;
                                        float[] fArr6 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f12, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                        Logger.d(m, "featureArray:" + Arrays.toString(fArr6));
                                        m0VarA = m0.a.a(fArr6, false);
                                        if (a(this.h, m0VarA, this.a)) {
                                            a("1", jElapsedRealtime);
                                            return 2000;
                                        }
                                        if (a(this.i, m0VarA, this.b)) {
                                            a("2", jElapsedRealtime);
                                            return 4000;
                                        }
                                        iL = l();
                                        if (iL < 8) {
                                            if (iL > 18) {
                                                i20 = 1;
                                                i21 = 0;
                                            } else {
                                                i20 = 0;
                                                i21 = 0;
                                                i22 = 1;
                                            }
                                            fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                            Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                            if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                                a(b.q, jElapsedRealtime);
                                                return 4000;
                                            }
                                            a("0", jElapsedRealtime);
                                            return 10001;
                                        }
                                        i20 = 0;
                                        i21 = 1;
                                        i22 = 0;
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i16 = 1;
                                    i17 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                    f = i23;
                                    float f13 = iA4;
                                    f2 = i26;
                                    f3 = i12;
                                    f4 = i11;
                                    f5 = i10;
                                    float[] fArr7 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f13, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                    Logger.d(m, "featureArray:" + Arrays.toString(fArr7));
                                    m0VarA = m0.a.a(fArr7, false);
                                    if (a(this.h, m0VarA, this.a)) {
                                        a("1", jElapsedRealtime);
                                        return 2000;
                                    }
                                    if (a(this.i, m0VarA, this.b)) {
                                        a("2", jElapsedRealtime);
                                        return 4000;
                                    }
                                    iL = l();
                                    if (iL < 8) {
                                        if (iL > 18) {
                                            i20 = 1;
                                            i21 = 0;
                                        } else {
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 1;
                                        }
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i20 = 0;
                                    i21 = 1;
                                    i22 = 0;
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i13 = 1;
                                i14 = 0;
                                i15 = 0;
                                if (a(iA)) {
                                    if (iA == 5) {
                                        i23 = i23;
                                        i16 = 0;
                                        i17 = 0;
                                        i18 = 0;
                                        i19 = 1;
                                    } else {
                                        if (iA == -1) {
                                            i23 = i23;
                                            i16 = 0;
                                            i17 = 0;
                                            i18 = 1;
                                        } else {
                                            i16 = 0;
                                            i17 = 1;
                                        }
                                        i19 = 0;
                                    }
                                    f = i23;
                                    float f14 = iA4;
                                    f2 = i26;
                                    f3 = i12;
                                    f4 = i11;
                                    f5 = i10;
                                    float[] fArr8 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f14, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                    Logger.d(m, "featureArray:" + Arrays.toString(fArr8));
                                    m0VarA = m0.a.a(fArr8, false);
                                    if (a(this.h, m0VarA, this.a)) {
                                        a("1", jElapsedRealtime);
                                        return 2000;
                                    }
                                    if (a(this.i, m0VarA, this.b)) {
                                        a("2", jElapsedRealtime);
                                        return 4000;
                                    }
                                    iL = l();
                                    if (iL < 8) {
                                        if (iL > 18) {
                                            i20 = 1;
                                            i21 = 0;
                                        } else {
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 1;
                                        }
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i20 = 0;
                                    i21 = 1;
                                    i22 = 0;
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i16 = 1;
                                i17 = 0;
                                i18 = 0;
                                i19 = 0;
                                f = i23;
                                float f15 = iA4;
                                f2 = i26;
                                f3 = i12;
                                f4 = i11;
                                f5 = i10;
                                float[] fArr9 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f15, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                Logger.d(m, "featureArray:" + Arrays.toString(fArr9));
                                m0VarA = m0.a.a(fArr9, false);
                                if (a(this.h, m0VarA, this.a)) {
                                    a("1", jElapsedRealtime);
                                    return 2000;
                                }
                                if (a(this.i, m0VarA, this.b)) {
                                    a("2", jElapsedRealtime);
                                    return 4000;
                                }
                                iL = l();
                                if (iL < 8) {
                                    if (iL > 18) {
                                        i20 = 1;
                                        i21 = 0;
                                    } else {
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 1;
                                    }
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i20 = 0;
                                i21 = 1;
                                i22 = 0;
                                fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                    a(b.q, jElapsedRealtime);
                                    return 4000;
                                }
                                a("0", jElapsedRealtime);
                                return 10001;
                            }
                            fC = fC;
                            fH = fH;
                            f6 = f6;
                            fE = fE;
                            fD = fD;
                            i3 = 0;
                            i4 = 1;
                            if (a(networkType)) {
                                if (networkType == 5) {
                                    i9 = 0;
                                    i10 = 0;
                                    i11 = 0;
                                    i12 = 1;
                                } else {
                                    if (networkType == -1) {
                                        i9 = 0;
                                        i10 = 0;
                                        i11 = 1;
                                    } else {
                                        i9 = 0;
                                        i10 = 1;
                                    }
                                    i12 = 0;
                                }
                                int i27 = i9;
                                if (this.e.i().equals("h2")) {
                                    if (this.e.i().equals("http/1.1")) {
                                        i13 = 0;
                                        i14 = 1;
                                    } else {
                                        i13 = 0;
                                        i14 = 0;
                                        i15 = 1;
                                    }
                                    if (a(iA)) {
                                        if (iA == 5) {
                                            i23 = i23;
                                            i16 = 0;
                                            i17 = 0;
                                            i18 = 0;
                                            i19 = 1;
                                        } else {
                                            if (iA == -1) {
                                                i23 = i23;
                                                i16 = 0;
                                                i17 = 0;
                                                i18 = 1;
                                            } else {
                                                i16 = 0;
                                                i17 = 1;
                                            }
                                            i19 = 0;
                                        }
                                        f = i23;
                                        float f16 = iA4;
                                        f2 = i27;
                                        f3 = i12;
                                        f4 = i11;
                                        f5 = i10;
                                        float[] fArr10 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f16, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                        Logger.d(m, "featureArray:" + Arrays.toString(fArr10));
                                        m0VarA = m0.a.a(fArr10, false);
                                        if (a(this.h, m0VarA, this.a)) {
                                            a("1", jElapsedRealtime);
                                            return 2000;
                                        }
                                        if (a(this.i, m0VarA, this.b)) {
                                            a("2", jElapsedRealtime);
                                            return 4000;
                                        }
                                        iL = l();
                                        if (iL < 8) {
                                            if (iL > 18) {
                                                i20 = 1;
                                                i21 = 0;
                                            } else {
                                                i20 = 0;
                                                i21 = 0;
                                                i22 = 1;
                                            }
                                            fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                            Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                            if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                                a(b.q, jElapsedRealtime);
                                                return 4000;
                                            }
                                            a("0", jElapsedRealtime);
                                            return 10001;
                                        }
                                        i20 = 0;
                                        i21 = 1;
                                        i22 = 0;
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i16 = 1;
                                    i17 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                    f = i23;
                                    float f17 = iA4;
                                    f2 = i27;
                                    f3 = i12;
                                    f4 = i11;
                                    f5 = i10;
                                    float[] fArr11 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f17, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                    Logger.d(m, "featureArray:" + Arrays.toString(fArr11));
                                    m0VarA = m0.a.a(fArr11, false);
                                    if (a(this.h, m0VarA, this.a)) {
                                        a("1", jElapsedRealtime);
                                        return 2000;
                                    }
                                    if (a(this.i, m0VarA, this.b)) {
                                        a("2", jElapsedRealtime);
                                        return 4000;
                                    }
                                    iL = l();
                                    if (iL < 8) {
                                        if (iL > 18) {
                                            i20 = 1;
                                            i21 = 0;
                                        } else {
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 1;
                                        }
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i20 = 0;
                                    i21 = 1;
                                    i22 = 0;
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i13 = 1;
                                i14 = 0;
                                i15 = 0;
                                if (a(iA)) {
                                    if (iA == 5) {
                                        i23 = i23;
                                        i16 = 0;
                                        i17 = 0;
                                        i18 = 0;
                                        i19 = 1;
                                    } else {
                                        if (iA == -1) {
                                            i23 = i23;
                                            i16 = 0;
                                            i17 = 0;
                                            i18 = 1;
                                        } else {
                                            i16 = 0;
                                            i17 = 1;
                                        }
                                        i19 = 0;
                                    }
                                    f = i23;
                                    float f18 = iA4;
                                    f2 = i27;
                                    f3 = i12;
                                    f4 = i11;
                                    f5 = i10;
                                    float[] fArr12 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f18, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                    Logger.d(m, "featureArray:" + Arrays.toString(fArr12));
                                    m0VarA = m0.a.a(fArr12, false);
                                    if (a(this.h, m0VarA, this.a)) {
                                        a("1", jElapsedRealtime);
                                        return 2000;
                                    }
                                    if (a(this.i, m0VarA, this.b)) {
                                        a("2", jElapsedRealtime);
                                        return 4000;
                                    }
                                    iL = l();
                                    if (iL < 8) {
                                        if (iL > 18) {
                                            i20 = 1;
                                            i21 = 0;
                                        } else {
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 1;
                                        }
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i20 = 0;
                                    i21 = 1;
                                    i22 = 0;
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i16 = 1;
                                i17 = 0;
                                i18 = 0;
                                i19 = 0;
                                f = i23;
                                float f19 = iA4;
                                f2 = i27;
                                f3 = i12;
                                f4 = i11;
                                f5 = i10;
                                float[] fArr13 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f19, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                Logger.d(m, "featureArray:" + Arrays.toString(fArr13));
                                m0VarA = m0.a.a(fArr13, false);
                                if (a(this.h, m0VarA, this.a)) {
                                    a("1", jElapsedRealtime);
                                    return 2000;
                                }
                                if (a(this.i, m0VarA, this.b)) {
                                    a("2", jElapsedRealtime);
                                    return 4000;
                                }
                                iL = l();
                                if (iL < 8) {
                                    if (iL > 18) {
                                        i20 = 1;
                                        i21 = 0;
                                    } else {
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 1;
                                    }
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i20 = 0;
                                i21 = 1;
                                i22 = 0;
                                fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                    a(b.q, jElapsedRealtime);
                                    return 4000;
                                }
                                a("0", jElapsedRealtime);
                                return 10001;
                            }
                            i9 = 1;
                            i10 = 0;
                            if (this.e.i().equals("h2")) {
                                if (this.e.i().equals("http/1.1")) {
                                    i13 = 0;
                                    i14 = 1;
                                } else {
                                    i13 = 0;
                                    i14 = 0;
                                    i15 = 1;
                                }
                                if (a(iA)) {
                                    if (iA == 5) {
                                        i23 = i23;
                                        i16 = 0;
                                        i17 = 0;
                                        i18 = 0;
                                        i19 = 1;
                                    } else {
                                        if (iA == -1) {
                                            i23 = i23;
                                            i16 = 0;
                                            i17 = 0;
                                            i18 = 1;
                                        } else {
                                            i16 = 0;
                                            i17 = 1;
                                        }
                                        i19 = 0;
                                    }
                                    f = i23;
                                    float f110 = iA4;
                                    f2 = i27;
                                    f3 = i12;
                                    f4 = i11;
                                    f5 = i10;
                                    float[] fArr14 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f110, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                    Logger.d(m, "featureArray:" + Arrays.toString(fArr14));
                                    m0VarA = m0.a.a(fArr14, false);
                                    if (a(this.h, m0VarA, this.a)) {
                                        a("1", jElapsedRealtime);
                                        return 2000;
                                    }
                                    if (a(this.i, m0VarA, this.b)) {
                                        a("2", jElapsedRealtime);
                                        return 4000;
                                    }
                                    iL = l();
                                    if (iL < 8) {
                                        if (iL > 18) {
                                            i20 = 1;
                                            i21 = 0;
                                        } else {
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 1;
                                        }
                                        fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                        Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                        if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                            a(b.q, jElapsedRealtime);
                                            return 4000;
                                        }
                                        a("0", jElapsedRealtime);
                                        return 10001;
                                    }
                                    i20 = 0;
                                    i21 = 1;
                                    i22 = 0;
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i16 = 1;
                                i17 = 0;
                                i18 = 0;
                                i19 = 0;
                                f = i23;
                                float f111 = iA4;
                                f2 = i27;
                                f3 = i12;
                                f4 = i11;
                                f5 = i10;
                                float[] fArr15 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f111, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                Logger.d(m, "featureArray:" + Arrays.toString(fArr15));
                                m0VarA = m0.a.a(fArr15, false);
                                if (a(this.h, m0VarA, this.a)) {
                                    a("1", jElapsedRealtime);
                                    return 2000;
                                }
                                if (a(this.i, m0VarA, this.b)) {
                                    a("2", jElapsedRealtime);
                                    return 4000;
                                }
                                iL = l();
                                if (iL < 8) {
                                    if (iL > 18) {
                                        i20 = 1;
                                        i21 = 0;
                                    } else {
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 1;
                                    }
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i20 = 0;
                                i21 = 1;
                                i22 = 0;
                                fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                    a(b.q, jElapsedRealtime);
                                    return 4000;
                                }
                                a("0", jElapsedRealtime);
                                return 10001;
                            }
                            i13 = 1;
                            i14 = 0;
                            if (a(iA)) {
                                if (iA == 5) {
                                    i23 = i23;
                                    i16 = 0;
                                    i17 = 0;
                                    i18 = 0;
                                    i19 = 1;
                                } else {
                                    if (iA == -1) {
                                        i23 = i23;
                                        i16 = 0;
                                        i17 = 0;
                                        i18 = 1;
                                    } else {
                                        i16 = 0;
                                        i17 = 1;
                                    }
                                    i19 = 0;
                                }
                                f = i23;
                                float f112 = iA4;
                                f2 = i27;
                                f3 = i12;
                                f4 = i11;
                                f5 = i10;
                                float[] fArr16 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f112, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                                Logger.d(m, "featureArray:" + Arrays.toString(fArr16));
                                m0VarA = m0.a.a(fArr16, false);
                                if (a(this.h, m0VarA, this.a)) {
                                    a("1", jElapsedRealtime);
                                    return 2000;
                                }
                                if (a(this.i, m0VarA, this.b)) {
                                    a("2", jElapsedRealtime);
                                    return 4000;
                                }
                                iL = l();
                                if (iL < 8) {
                                    if (iL > 18) {
                                        i20 = 1;
                                        i21 = 0;
                                    } else {
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 1;
                                    }
                                    fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                    Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                    if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                        a(b.q, jElapsedRealtime);
                                        return 4000;
                                    }
                                    a("0", jElapsedRealtime);
                                    return 10001;
                                }
                                i20 = 0;
                                i21 = 1;
                                i22 = 0;
                                fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                    a(b.q, jElapsedRealtime);
                                    return 4000;
                                }
                                a("0", jElapsedRealtime);
                                return 10001;
                            }
                            i16 = 1;
                            i17 = 0;
                            float[] fArr17 = {fH, f6, f, fC, fE, fD, jA, fA, jB, iG2, i4, i5, i3, i6, i24, i8, fH2, f7, iB, iC, iA2, iA3, f112, f2, f3, f4, f5, i13, i14, i15, i16, i19, i18, i17};
                            Logger.d(m, "featureArray:" + Arrays.toString(fArr17));
                            m0VarA = m0.a.a(fArr17, false);
                            if (a(this.h, m0VarA, this.a)) {
                                a("1", jElapsedRealtime);
                                return 2000;
                            }
                            if (a(this.i, m0VarA, this.b)) {
                                a("2", jElapsedRealtime);
                                return 4000;
                            }
                            iL = l();
                            if (iL < 8) {
                                if (iL > 18) {
                                    i20 = 1;
                                    i21 = 0;
                                } else {
                                    i20 = 0;
                                    i21 = 0;
                                    i22 = 1;
                                }
                                fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                                Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                                if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                    a(b.q, jElapsedRealtime);
                                    return 4000;
                                }
                                a("0", jElapsedRealtime);
                                return 10001;
                            }
                            i20 = 0;
                            i21 = 1;
                            i22 = 0;
                            fArr = new float[]{fH, f6, f, this.k, o0.a(signalInfoMetricsPeekLastInfo.getLteCqi()), fC, o0.b(signalInfoMetricsPeekLastInfo.getLteRsrp()), fE, fD, i22, i21, i20, f2, f3, f4, f5};
                            Logger.d(m, "featureArrayFail:" + Arrays.toString(fArr));
                            if (a(this.j, m0.a.a(fArr, false), this.c)) {
                                a(b.q, jElapsedRealtime);
                                return 4000;
                            }
                            a("0", jElapsedRealtime);
                            return 10001;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        float fH3 = o0.h(this.e.l());
                        float f20 = o0.f(this.e.f());
                        int i28 = i7;
                        int iB2 = o0.b(signalInfoMetricsPeekLastInfo.getMobileSignalStrength(), this.e.f());
                        int iC2 = o0.c(signalInfoMetricsPeekLastInfo.getWifiSignalStrength(), this.e.l());
                        int iA5 = o0.a(signalInfoMetricsPeekLastInfo.getLteRsrq(), this.e.c());
                        int iA6 = o0.a(signalInfoMetricsPeekLastInfo.getLteRssnr(), this.e.e());
                        int iA7 = o0.a(signalInfoMetricsPeekLastInfo.getLteRssi(), this.e.d());
                        i11 = 0;
                        i12 = 0;
                        int i29 = i9;
                        i15 = 0;
                        i18 = 0;
                        i19 = 0;
                        f = i23;
                        float f113 = iA7;
                        f2 = i29;
                        f3 = i12;
                        f4 = i11;
                        f5 = i10;
                    }
                    Logger.w(m, "network status cache is null");
                    int iL2 = l();
                    if (iL2 < 24 && (i = this.f[iL2]) != 0) {
                        if (i < 2000) {
                            return 2000;
                        }
                        return i < 4000 ? 4000 : 10001;
                    }
                    return -1;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public void f() {
        Cursor cursorA;
        synchronized (this.l) {
            try {
                cursorA = c.f().a(C, null, null, null, null, null, null);
                try {
                    int columnIndex = cursorA.getColumnIndex(D);
                    int columnIndex2 = cursorA.getColumnIndex(E);
                    Logger.i(m, "time zone size " + cursorA.getCount());
                    while (cursorA.moveToNext()) {
                        String[] strArrSplit = cursorA.getString(columnIndex).split(",");
                        if (strArrSplit.length == 24) {
                            for (int i = 0; i < strArrSplit.length; i++) {
                                this.f[i] = Integer.parseInt(strArrSplit[i]);
                            }
                        }
                        String[] strArrSplit2 = cursorA.getString(columnIndex2).split(",");
                        if (strArrSplit2.length == 24) {
                            for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                                this.g[i2] = Integer.parseInt(strArrSplit2[i2]);
                            }
                        }
                    }
                } catch (Throwable unused) {
                    try {
                        Logger.e(m, "meet exception when getting timezone data");
                    } catch (Throwable th) {
                        IoUtils.close(cursorA);
                        throw th;
                    }
                }
            } catch (Throwable unused2) {
                cursorA = null;
            }
            IoUtils.close(cursorA);
        }
    }

    public boolean g() {
        Logger.i(m, "initPredictor");
        String str = ContextHolder.getAppContext().getFilesDir().getPath() + File.separator + "networkkit" + File.separator;
        String str2 = str + M;
        String str3 = str + N;
        String str4 = str + O;
        File file = new File(str2);
        File file2 = new File(str3);
        File file3 = new File(str4);
        if (!file.exists() || !file2.exists() || !file3.exists()) {
            Logger.e(m, "initPredictor fail because model file not exists");
            return false;
        }
        synchronized (this.l) {
            try {
                try {
                    try {
                        this.h = new n0(new FileInputStream(file));
                        this.i = new n0(new FileInputStream(file2));
                        this.j = new n0(new FileInputStream(file3));
                    } catch (NoClassDefFoundError unused) {
                        Logger.e(m, "initPredictor meet no class error");
                        return false;
                    }
                } catch (FileNotFoundException unused2) {
                    Logger.e(m, "initPredictor meet model not find");
                    return false;
                } catch (IOException unused3) {
                    Logger.e(m, "initPredictor meet io exception");
                    return false;
                }
            } catch (RuntimeException unused4) {
                Logger.e(m, "initPredictor meet runtime exception");
            } catch (VerifyError unused5) {
                Logger.e(m, "initPredictor meet verify error");
                return false;
            }
        }
        this.k = EmuiUtil.getEMUIVersionCode();
        Logger.i(m, "initPredictor success");
        return true;
    }

    public void h() {
        String strReplaceAll = String.valueOf(ConfigAPI.getValue(NetworkService.Constants.AI_CONNECTTIMEOUT_THRESHOLD)).replaceAll(" ", "");
        if (TextUtils.isEmpty(strReplaceAll)) {
            Logger.i(m, "remote thresholds is null, use default value");
            return;
        }
        String[] strArrSplit = strReplaceAll.split(",");
        HashMap map = new HashMap();
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split(":");
            map.put(strArrSplit2[0], Float.valueOf(Float.parseFloat(strArrSplit2[1])));
        }
        if (map.containsKey(b.r)) {
            this.a = ((Float) map.get(b.r)).floatValue();
        }
        if (map.containsKey(b.s)) {
            this.b = ((Float) map.get(b.s)).floatValue();
        }
        if (map.containsKey(b.t)) {
            this.c = ((Float) map.get(b.t)).floatValue();
        }
    }
}
