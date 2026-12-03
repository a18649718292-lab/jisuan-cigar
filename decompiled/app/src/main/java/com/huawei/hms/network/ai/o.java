package com.huawei.hms.network.ai;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class o implements g {
    public static final String d = "o";
    public static final String f = "domain";
    public static final String h = "score";
    public Map<String, Map<String, Integer>> a;
    public Map<String, List<Map.Entry<String, Integer>>> b;
    public final Object c = new Object();
    public static final String e = "table_domainrelation";
    public static final String g = "relationdomain";
    public static final String i = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(128), %s varchar(128), %s integer)", e, "domain", g, "score");

    public class a implements Comparator<Map.Entry<String, Integer>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
            return entry2.getValue().intValue() - entry.getValue().intValue();
        }
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(i);
        } catch (SQLException unused) {
            Logger.e(d, "execSQL fail on create table");
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public Object a() {
        Map<String, List<Map.Entry<String, Integer>>> map;
        Map<String, List<Map.Entry<String, Integer>>> map2 = this.b;
        if (map2 != null) {
            return map2;
        }
        if (this.a == null) {
            return null;
        }
        synchronized (this.c) {
            if (this.b == null) {
                this.b = new HashMap();
                for (String str : this.a.keySet()) {
                    this.b.put(str, a(this.a.get(str)));
                }
            }
            map = this.b;
        }
        return map;
    }

    public List<Map.Entry<String, Integer>> a(Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase) {
        b(sQLiteDatabase);
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    @Override // com.huawei.hms.network.ai.g
    public void a(Object obj) {
        Map map = (Map) obj;
        SQLiteDatabase sQLiteDatabaseD = c.f().d();
        if (map == null || map.size() == 0 || sQLiteDatabaseD == null) {
            return;
        }
        sQLiteDatabaseD.beginTransaction();
        try {
            try {
                Logger.i(d, "domainRelationModel update count:" + map.size());
                for (m mVar : map.values()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("score", Integer.valueOf(mVar.c()));
                    if (mVar.d() == 0) {
                        contentValues.put("domain", mVar.a());
                        contentValues.put(g, mVar.b());
                        c.f().a(e, contentValues);
                    } else {
                        c.f().a(e, contentValues, "domain=? AND relationdomain=?", new String[]{mVar.a(), mVar.b()});
                    }
                }
                sQLiteDatabaseD.setTransactionSuccessful();
            } catch (Throwable unused) {
                Logger.w(d, "Transaction will roll back in update relationModel trainData ");
            }
        } finally {
            sQLiteDatabaseD.endTransaction();
        }
    }

    @Override // com.huawei.hms.network.ai.g
    public Object b() {
        Map<String, Map<String, Integer>> map;
        Cursor cursorA;
        Map<String, Map<String, Integer>> map2 = this.a;
        if (map2 != null) {
            return map2;
        }
        synchronized (this.c) {
            if (this.a == null) {
                this.a = new LinkedHashMap();
                try {
                    cursorA = c.f().a(e, null, null, null, null, null, null);
                    try {
                        int columnIndex = cursorA.getColumnIndex("domain");
                        int columnIndex2 = cursorA.getColumnIndex(g);
                        int columnIndex3 = cursorA.getColumnIndex("score");
                        Logger.v(d, "size " + cursorA.getCount());
                        while (cursorA.moveToNext()) {
                            String string = cursorA.getString(columnIndex);
                            String string2 = cursorA.getString(columnIndex2);
                            int i2 = cursorA.getInt(columnIndex3);
                            if (!this.a.containsKey(string)) {
                                this.a.put(string, new LinkedHashMap());
                            }
                            this.a.get(string).put(string2, Integer.valueOf(i2));
                        }
                    } catch (Throwable unused) {
                        try {
                            Logger.e(d, "meet exception when getting init model train data");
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
            map = this.a;
        }
        return map;
    }

    @Override // com.huawei.hms.network.ai.g
    public void c() {
        e();
    }

    @Override // com.huawei.hms.network.ai.g
    public void d() {
        synchronized (this.c) {
            this.a = new HashMap();
            this.b = new HashMap();
        }
    }

    public void e() {
        Cursor cursor = null;
        try {
            Cursor cursorA = c.f().a(e);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex("domain");
                    int columnIndex2 = cursorA.getColumnIndex(g);
                    int columnIndex3 = cursorA.getColumnIndex("score");
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("domain", cursorA.getString(columnIndex));
                        contentValues.put(g, cursorA.getString(columnIndex2));
                        contentValues.put("score", Integer.valueOf(cursorA.getInt(columnIndex3)));
                        c.f().a(e, contentValues);
                    }
                    if (c.f().a(c.f().c(), e, (String) null, (String[]) null) == 1) {
                        Logger.v(d, "DomainRelationModel checkTableDomainrelationData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(d, "meet exception when checkTableDomainrelationData");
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
}
