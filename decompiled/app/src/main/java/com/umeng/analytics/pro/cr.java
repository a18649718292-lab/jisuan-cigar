package com.umeng.analytics.pro;

import com.umeng.analytics.pro.co;
import com.umeng.analytics.pro.cr;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TUnion.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cr<T extends cr<?, ?>, F extends co> implements ch<T, F> {
    private static final Map<Class<? extends Cdo>, dp> c;
    protected Object a;
    protected F b;

    protected abstract F a(short s);

    protected abstract Object a(dg dgVar, db dbVar) throws cn;

    protected abstract Object a(dg dgVar, short s) throws cn;

    protected abstract void a(dg dgVar) throws cn;

    protected abstract void b(F f, Object obj) throws ClassCastException;

    protected abstract void b(dg dgVar) throws cn;

    protected abstract db c(F f);

    protected abstract dl d();

    protected cr() {
        this.b = null;
        this.a = null;
    }

    static {
        HashMap map = new HashMap();
        c = map;
        map.put(dq.class, new b());
        map.put(dr.class, new d());
    }

    protected cr(F f, Object obj) {
        a(f, obj);
    }

    protected cr(cr<T, F> crVar) {
        if (!crVar.getClass().equals(getClass())) {
            throw new ClassCastException();
        }
        this.b = crVar.b;
        this.a = a(crVar.a);
    }

    private static Object a(Object obj) {
        if (obj instanceof ch) {
            return ((ch) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return ci.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    private static Map a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(a(entry.getKey()), a(entry.getValue()));
        }
        return map2;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.b;
    }

    public Object b() {
        return this.a;
    }

    public Object a(F f) {
        if (f != this.b) {
            throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.b);
        }
        return b();
    }

    public Object a(int i) {
        return a(a((short) i));
    }

    public boolean c() {
        return this.b != null;
    }

    public boolean b(F f) {
        return this.b == f;
    }

    public boolean b(int i) {
        return b(a((short) i));
    }

    @Override // com.umeng.analytics.pro.ch
    public void read(dg dgVar) throws cn {
        c.get(dgVar.D()).b().b(dgVar, this);
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.b = f;
        this.a = obj;
    }

    public void a(int i, Object obj) {
        a(a((short) i), obj);
    }

    @Override // com.umeng.analytics.pro.ch
    public void write(dg dgVar) throws cn {
        c.get(dgVar.D()).b().a(dgVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (a() != null) {
            Object objB = b();
            sb.append(c(a()).a);
            sb.append(":");
            if (objB instanceof ByteBuffer) {
                ci.a((ByteBuffer) objB, sb);
            } else {
                sb.append(objB.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.ch
    public final void clear() {
        this.b = null;
        this.a = null;
    }

    /* JADX INFO: compiled from: TUnion.java */
    private static class b implements dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: TUnion.java */
    private static class a extends dq<cr> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.Cdo
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(dg dgVar, cr crVar) throws cn {
            crVar.b = null;
            crVar.a = null;
            dgVar.j();
            db dbVarL = dgVar.l();
            crVar.a = crVar.a(dgVar, dbVarL);
            if (crVar.a != null) {
                crVar.b = (F) crVar.a(dbVarL.c);
            }
            dgVar.m();
            dgVar.l();
            dgVar.k();
        }

        @Override // com.umeng.analytics.pro.Cdo
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(dg dgVar, cr crVar) throws cn {
            if (crVar.a() == null || crVar.b() == null) {
                throw new dh("Cannot write a TUnion with no set value!");
            }
            dgVar.a(crVar.d());
            dgVar.a(crVar.c(crVar.b));
            crVar.a(dgVar);
            dgVar.c();
            dgVar.d();
            dgVar.b();
        }
    }

    /* JADX INFO: compiled from: TUnion.java */
    private static class d implements dp {
        private d() {
        }

        @Override // com.umeng.analytics.pro.dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    /* JADX INFO: compiled from: TUnion.java */
    private static class c extends dr<cr> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.Cdo
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(dg dgVar, cr crVar) throws cn {
            crVar.b = null;
            crVar.a = null;
            short sV = dgVar.v();
            crVar.a = crVar.a(dgVar, sV);
            if (crVar.a != null) {
                crVar.b = (F) crVar.a(sV);
            }
        }

        @Override // com.umeng.analytics.pro.Cdo
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(dg dgVar, cr crVar) throws cn {
            if (crVar.a() == null || crVar.b() == null) {
                throw new dh("Cannot write a TUnion with no set value!");
            }
            dgVar.a(crVar.b.a());
            crVar.b(dgVar);
        }
    }
}
