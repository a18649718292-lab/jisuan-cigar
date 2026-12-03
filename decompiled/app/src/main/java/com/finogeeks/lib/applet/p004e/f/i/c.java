package com.finogeeks.lib.applet.p004e.f.i;

import android.database.Observable;
import com.finogeeks.lib.applet.p004e.e.d;
import com.finogeeks.lib.applet.p004e.k.g;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonRpcPeer.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private final g a;
    private final com.finogeeks.lib.applet.p004e.h.a b;
    private long c;
    private final Map<Long, e> d = new HashMap();
    private final b e = new b();

    /* JADX INFO: compiled from: JsonRpcPeer.java */
    private static class b extends Observable<com.finogeeks.lib.applet.p004e.f.i.a> {
        private b() {
        }

        public void a() {
            int size = ((Observable) this).mObservers.size();
            for (int i = 0; i < size; i++) {
                ((com.finogeeks.lib.applet.p004e.f.i.a) ((Observable) this).mObservers.get(i)).a();
            }
        }
    }

    public c(com.finogeeks.lib.applet.p004e.h.a aVar, g gVar) {
        this.b = aVar;
        this.a = (g) d.a(gVar);
    }

    public g a() {
        return this.a;
    }

    public void b() {
        this.e.a();
    }

    public void a(String str, Object obj, @Nullable f fVar) {
        d.a(str);
        this.a.a(((JSONObject) this.b.a(new com.finogeeks.lib.applet.p004e.f.i.g.b(fVar != null ? Long.valueOf(a(fVar)) : null, str, (JSONObject) this.b.a(obj, JSONObject.class)), JSONObject.class)).toString());
    }

    public void a(com.finogeeks.lib.applet.p004e.f.i.a aVar) {
        this.e.registerObserver(aVar);
    }

    private synchronized long a(f fVar) {
        long j;
        j = this.c;
        this.c = 1 + j;
        this.d.put(Long.valueOf(j), new e(j, fVar));
        return j;
    }

    public synchronized e a(long j) {
        return this.d.remove(Long.valueOf(j));
    }
}
