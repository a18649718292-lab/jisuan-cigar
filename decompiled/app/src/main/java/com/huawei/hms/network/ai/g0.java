package com.huawei.hms.network.ai;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class g0 implements g {
    public static final String d = "g0";
    public static final String h = "score";
    public static final String i = "count";
    public static final String j = "domain";
    public static final String k = "ip";
    public static final String l = "count";
    public static final int o = 0;
    public static final int p = 1;
    public ConcurrentHashMap<String, int[]> a = new ConcurrentHashMap<>();
    public Map<String, AbstractMap.SimpleEntry<String, Integer>> b = new ConcurrentHashMap();
    public ConcurrentHashMap<String, Integer> c = new ConcurrentHashMap<>();
    public static final String e = "table_ipsort";
    public static final String g = "address";
    public static final String m = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(128), %s integer, %s integer, primary key (%s))", e, g, "score", "count", g);
    public static final String f = "table_record";
    public static final String n = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(128), %s integer, %s integer, primary key (%s))", f, "domain", "ip", "count", "domain");

    private void h() {
        Cursor cursor = null;
        try {
            Cursor cursorA = c.f().a(e);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex(g);
                    int columnIndex2 = cursorA.getColumnIndex("score");
                    int columnIndex3 = cursorA.getColumnIndex("count");
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(g, cursorA.getString(columnIndex));
                        contentValues.put("score", Integer.valueOf(cursorA.getInt(columnIndex2)));
                        contentValues.put("count", Integer.valueOf(cursorA.getInt(columnIndex3)));
                        c.f().a(e, contentValues);
                    }
                    if (c.f().a(c.f().c(), e, (String) null, (String[]) null) == 1) {
                        Logger.i(d, "InitModel checkTableIpsortData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(d, "meet exception when checkTableIpsortData");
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

    @Override // com.huawei.hms.network.ai.g
    public Object a() {
        return null;
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase) {
        b(sQLiteDatabase);
        c(sQLiteDatabase);
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(Object obj) {
        SQLiteDatabase sQLiteDatabaseD;
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null || (sQLiteDatabaseD = c.f().d()) == null) {
            return;
        }
        try {
            try {
                sQLiteDatabaseD.beginTransaction();
                Logger.i(d, "ipModel ipsort update count:" + map.size());
                c.f().a(e, null, null);
                for (Map.Entry entry : map.entrySet()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(g, (String) entry.getKey());
                    contentValues.put("score", Integer.valueOf(((int[]) entry.getValue())[0]));
                    contentValues.put("count", Integer.valueOf(((int[]) entry.getValue())[1]));
                    c.f().a(e, contentValues);
                }
                sQLiteDatabaseD.setTransactionSuccessful();
            } finally {
                sQLiteDatabaseD.endTransaction();
            }
        } catch (Throwable unused) {
            Logger.w(d, "Transaction will roll back in update ipModel trainData ");
        }
    }

    public void a(Map<String, AbstractMap.SimpleEntry<String, Integer>> map) {
        SQLiteDatabase sQLiteDatabaseD;
        if (map == null || (sQLiteDatabaseD = c.f().d()) == null) {
            return;
        }
        try {
            try {
                sQLiteDatabaseD.beginTransaction();
                Logger.i(d, "ipModel record update count:" + map.size());
                c.f().a(f, null, null);
                for (Map.Entry<String, AbstractMap.SimpleEntry<String, Integer>> entry : map.entrySet()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("domain", entry.getKey());
                    contentValues.put("ip", entry.getValue().getKey());
                    contentValues.put("count", entry.getValue().getValue());
                    c.f().a(f, contentValues);
                }
                sQLiteDatabaseD.setTransactionSuccessful();
            } catch (Throwable unused) {
                Logger.w(d, "Transaction will roll back in update iprecord trainData ");
            }
        } finally {
            sQLiteDatabaseD.endTransaction();
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public Object b() {
        Cursor cursorA;
        try {
            cursorA = c.f().a(e, null, null, null, null, null, null);
            try {
                int columnIndex = cursorA.getColumnIndex(g);
                int columnIndex2 = cursorA.getColumnIndex("score");
                int columnIndex3 = cursorA.getColumnIndex("count");
                Logger.i(d, "size " + cursorA.getCount());
                while (cursorA.moveToNext()) {
                    this.a.put(cursorA.getString(columnIndex), new int[]{cursorA.getInt(columnIndex2), cursorA.getInt(columnIndex3)});
                }
            } catch (Throwable unused) {
                try {
                    Logger.e(d, "meet exception when getting ip sort model train data");
                } finally {
                    IoUtils.close(cursorA);
                }
            }
        } catch (Throwable unused2) {
            cursorA = null;
        }
        return this.a;
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
        try {
            Logger.i(d, "Ipsort Model create table");
            sQLiteDatabase.execSQL(m);
        } catch (SQLException unused) {
            Logger.e(d, "execSQL fail on create ipsort model table");
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public void c() {
        h();
        e();
    }

    public void c(SQLiteDatabase sQLiteDatabase) {
        try {
            Logger.i(d, "Ipsort Record create table");
            sQLiteDatabase.execSQL(n);
        } catch (SQLException unused) {
            Logger.e(d, "execSQL fail on create ipsort record table");
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public void d() {
    }

    public void e() {
        Cursor cursor = null;
        try {
            Cursor cursorA = c.f().a(f);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex("domain");
                    int columnIndex2 = cursorA.getColumnIndex("ip");
                    int columnIndex3 = cursorA.getColumnIndex("count");
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("domain", cursorA.getString(columnIndex));
                        contentValues.put("ip", cursorA.getString(columnIndex2));
                        contentValues.put("count", Integer.valueOf(cursorA.getInt(columnIndex3)));
                        c.f().a(f, contentValues);
                    }
                    if (c.f().a(c.f().c(), f, (String) null, (String[]) null) == 1) {
                        Logger.i(d, "InitModel checkTableRecordData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(d, "meet exception when checkTableRecordData");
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

    public Map<String, AbstractMap.SimpleEntry<String, Integer>> f() {
        Cursor cursorA;
        Map<String, AbstractMap.SimpleEntry<String, Integer>> map = this.b;
        if (map != null && !map.isEmpty()) {
            return this.b;
        }
        try {
            cursorA = c.f().a(f, null, null, null, null, null, null);
            try {
                int columnIndex = cursorA.getColumnIndex("domain");
                int columnIndex2 = cursorA.getColumnIndex("ip");
                int columnIndex3 = cursorA.getColumnIndex("count");
                Logger.i(d, "size " + cursorA.getCount());
                while (cursorA.moveToNext()) {
                    this.b.put(cursorA.getString(columnIndex), new AbstractMap.SimpleEntry<>(cursorA.getString(columnIndex2), Integer.valueOf(cursorA.getInt(columnIndex3))));
                }
            } catch (Throwable unused) {
                try {
                    Logger.e(d, "meet exception when getting init model train data");
                } finally {
                    IoUtils.close(cursorA);
                }
            }
        } catch (Throwable unused2) {
            cursorA = null;
        }
        return this.b;
    }

    public ConcurrentHashMap<String, Integer> g() {
        if (!this.c.isEmpty()) {
            return this.c;
        }
        Iterator<Map.Entry<String, AbstractMap.SimpleEntry<String, Integer>>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            AbstractMap.SimpleEntry<String, Integer> value = it.next().getValue();
            this.c.put(value.getKey(), value.getValue());
        }
        return this.c;
    }
}
