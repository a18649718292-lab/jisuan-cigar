package com.huawei.hms.network.ai;

import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.Logger;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static final String b = "AIDataManager";
    public Map<String, g> a;

    public static class b {
        public static final d a = new d();
    }

    public d() {
        this.a = new ConcurrentHashMap();
    }

    public static d c() {
        return b.a;
    }

    public Object a(String str) {
        return b(str).b();
    }

    public void a() {
        Iterator<g> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase) {
        Iterator<g> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a(sQLiteDatabase);
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Iterator<g> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a(sQLiteDatabase, i, i2);
        }
    }

    public void a(String str, g gVar) {
        this.a.put(str, gVar);
    }

    public g b(String str) {
        return this.a.get(str);
    }

    public void b() {
        Logger.i(b, "clear pre connect data");
        SQLiteDatabase sQLiteDatabaseD = c.f().d();
        if (sQLiteDatabaseD != null) {
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    c.f().a(e0.f, null, null);
                    c.f().a(o.e, null, null);
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable th) {
                    sQLiteDatabaseD.endTransaction();
                    throw th;
                }
            } catch (Throwable unused) {
                Logger.w(b, "Transaction will roll back in clear data");
            }
            sQLiteDatabaseD.endTransaction();
            Iterator<g> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            c.f().b();
        }
    }
}
