package com.huawei.hms.network.ai;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a0 implements g {
    public static final String d = "WebSocketPingModel";
    public static final long e = 604800000;
    public static final long f = 1800000;
    public static final String h = "mnc";
    public static final String i = "networkType";
    public static final String j = "domain";
    public static final String k = "ping";
    public static final String l = "pingStatus";
    public static final String n = "-";
    public Map<String, w> a = new ConcurrentHashMap();
    public Map<String, List<y>> b = new ConcurrentHashMap();
    public final Object c = new Object();
    public static final String g = "table_ping";
    public static final String m = "updateTime";
    public static final String o = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(128), %s integer, %s varchar(128), %s integer, %s integer, %s long)", g, "mnc", "networkType", "domain", "ping", "pingStatus", m);

    private String a(String str, int i2) {
        return str + n + i2;
    }

    private boolean a(y yVar) {
        return System.currentTimeMillis() - yVar.b() < f;
    }

    private String b(String str, int i2, String str2) {
        return str + n + i2 + n + str2;
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        Logger.i("WebSocketPingModel", "ping modle create status table");
        try {
            sQLiteDatabase.execSQL(o);
        } catch (SQLException unused) {
            Logger.e("WebSocketPingModel", "execSQL fail on create ping table");
        }
    }

    private List<w> f() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorA = c.f().a(g);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex("mnc");
                    int columnIndex2 = cursorA.getColumnIndex("domain");
                    int columnIndex3 = cursorA.getColumnIndex("networkType");
                    int columnIndex4 = cursorA.getColumnIndex("ping");
                    int columnIndex5 = cursorA.getColumnIndex(m);
                    int columnIndex6 = cursorA.getColumnIndex("pingStatus");
                    while (cursorA.moveToNext()) {
                        w wVar = new w();
                        wVar.b(cursorA.getString(columnIndex));
                        wVar.a(cursorA.getInt(columnIndex3));
                        wVar.a(cursorA.getString(columnIndex2));
                        wVar.b(cursorA.getInt(columnIndex4));
                        wVar.c(cursorA.getInt(columnIndex6));
                        wVar.a(cursorA.getLong(columnIndex5));
                        arrayList.add(wVar);
                    }
                    if (c.f().a(c.f().c(), g, (String) null, (String[]) null) == 1) {
                        Logger.i("WebSocketPingModel", "InitModel getModuleTrainDataFormDB success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e("WebSocketPingModel", "meet exception when getModuleTrainDataFormDB");
                    } finally {
                        IoUtils.close(cursor);
                    }
                }
            }
            IoUtils.close(cursorA);
        } catch (Throwable unused2) {
        }
        return arrayList;
    }

    public int a(String str, int i2, String str2) {
        String strB = b(str, i2, str2);
        if (this.a.containsKey(strB)) {
            return this.a.get(strB).d();
        }
        return 0;
    }

    @Override // com.huawei.hms.network.ai.g
    public Object a() {
        return null;
    }

    public Map<String, Integer> a(int i2, String str, int i3, String str2) {
        int iE;
        HashMap map = new HashMap();
        w wVar = this.a.get(b(str, i3, str2));
        if (wVar == null || System.currentTimeMillis() - wVar.f() >= 604800000) {
            map.put("ping", Integer.valueOf(i2));
            iE = 1;
        } else {
            map.put("ping", Integer.valueOf(wVar.d()));
            iE = wVar.e();
        }
        map.put("pingStatus", Integer.valueOf(iE));
        return map;
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase) {
        b(sQLiteDatabase);
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    public void a(x xVar) {
        if (xVar.k() == 0 || xVar.k() == -1) {
            return;
        }
        synchronized (this.c) {
            List<y> arrayList = this.b.get(a(xVar.h(), xVar.k()));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(new y(xVar.k() == 1 ? xVar.o() : xVar.i(), System.currentTimeMillis()));
            this.b.put(a(xVar.h(), xVar.k()), arrayList);
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(Object obj) {
    }

    public void a(String str, int i2, String str2, int i3, int i4) {
        Logger.v("WebSocketPingModel", "updateDbData, mnc:" + str + ", networkType:" + i2 + ", domain:" + str2 + ", ping:" + i3 + ", pingStatus:" + i4);
        SQLiteDatabase sQLiteDatabaseD = c.f().d();
        if (sQLiteDatabaseD != null) {
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    if (this.a.containsKey(b(str, i2, str2))) {
                        contentValues.put("ping", Integer.valueOf(i3));
                        contentValues.put("pingStatus", Integer.valueOf(i4));
                        contentValues.put(m, Long.valueOf(System.currentTimeMillis()));
                        c.f().a(g, contentValues, "mnc=? AND networkType=? AND domain=?", new String[]{str, i2 + "", str2});
                    } else {
                        contentValues.put("mnc", str);
                        contentValues.put("networkType", Integer.valueOf(i2));
                        contentValues.put("domain", str2);
                        contentValues.put("ping", Integer.valueOf(i3));
                        contentValues.put("pingStatus", Integer.valueOf(i4));
                        contentValues.put(m, Long.valueOf(System.currentTimeMillis()));
                        c.f().a(g, contentValues);
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable unused) {
                    Logger.w("WebSocketPingModel", "Transaction will roll back in update ping mode data");
                }
                sQLiteDatabaseD.endTransaction();
                this.a.put(b(str, i2, str2), new w(str, i2, str2, i3, i4, System.currentTimeMillis()));
            } catch (Throwable th) {
                sQLiteDatabaseD.endTransaction();
                throw th;
            }
        }
    }

    public float b(x xVar) {
        synchronized (this.c) {
            List<y> list = this.b.get(a(xVar.h(), xVar.k()));
            if (list == null) {
                return 0.0f;
            }
            Iterator<y> it = list.iterator();
            while (it.hasNext()) {
                if (!a(it.next())) {
                    it.remove();
                }
            }
            if (list.size() < 2) {
                return 0.0f;
            }
            double dPow = 0.0d;
            double dA = 0.0d;
            for (int i2 = 0; i2 < list.size(); i2++) {
                dA += list.get(i2).a();
            }
            double size = dA / ((double) list.size());
            for (int i3 = 0; i3 < list.size(); i3++) {
                dPow += Math.pow(list.get(i3).a() - size, 2.0d);
            }
            float size2 = (float) (dPow / ((double) (list.size() - 1)));
            Logger.v("WebSocketPingModel", "movingSpeed is " + size2);
            return size2;
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public Object b() {
        Cursor cursorA;
        try {
            cursorA = c.f().a(g, null, null, null, null, null, null);
            try {
                int columnIndex = cursorA.getColumnIndex("mnc");
                int columnIndex2 = cursorA.getColumnIndex("networkType");
                int columnIndex3 = cursorA.getColumnIndex("domain");
                int columnIndex4 = cursorA.getColumnIndex("ping");
                int columnIndex5 = cursorA.getColumnIndex("pingStatus");
                int columnIndex6 = cursorA.getColumnIndex(m);
                Logger.i("WebSocketPingModel", "size " + cursorA.getCount());
                while (cursorA.moveToNext()) {
                    w wVar = new w();
                    wVar.b(cursorA.getString(columnIndex));
                    wVar.a(cursorA.getInt(columnIndex2));
                    wVar.a(cursorA.getString(columnIndex3));
                    wVar.b(cursorA.getInt(columnIndex4));
                    wVar.c(cursorA.getInt(columnIndex5));
                    wVar.a(cursorA.getLong(columnIndex6));
                    this.a.put(b(wVar.b(), wVar.c(), wVar.a()), wVar);
                }
            } catch (Throwable unused) {
                try {
                    Logger.e("WebSocketPingModel", "meet exception when getting ping model train data");
                } finally {
                    IoUtils.close(cursorA);
                }
            }
        } catch (Throwable unused2) {
            cursorA = null;
        }
        return this.a;
    }

    @Override // com.huawei.hms.network.ai.g
    public void c() {
        e();
    }

    @Override // com.huawei.hms.network.ai.g
    public void d() {
    }

    public void e() {
        List<w> listF = f();
        if (listF.isEmpty()) {
            return;
        }
        for (w wVar : listF) {
            a(wVar.b(), wVar.c(), wVar.a(), wVar.d(), wVar.e());
        }
    }
}
