package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MonitoringStatus.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static volatile e d = null;
    private static final String e = "e";
    private static final Object f = new Object();
    private Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, i> a;
    private Context b;
    private boolean c = true;

    public e(Context context) {
        this.b = context;
    }

    public static e a(Context context) {
        e eVar = d;
        if (eVar == null) {
            synchronized (f) {
                eVar = d;
                if (eVar == null) {
                    eVar = new e(context.getApplicationContext());
                    d = eVar;
                }
            }
        }
        return eVar;
    }

    private List<com.finogeeks.mop.externallib.altbeacon.beacon.l> b(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        ArrayList arrayList = new ArrayList();
        for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : c()) {
            if (lVar.a(cVar)) {
                arrayList.add(lVar);
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "This region (%s) does not match beacon: %s", lVar, cVar);
            }
        }
        return arrayList;
    }

    private Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, i> j() throws Throwable {
        if (this.a == null) {
            k();
        }
        return this.a;
    }

    private void k() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis() - a();
        this.a = new ConcurrentHashMap();
        if (!this.c) {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Not restoring monitoring state because persistence is disabled", new Object[0]);
            return;
        }
        if (jCurrentTimeMillis <= 900000) {
            e();
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Done restoring monitoring status", new Object[0]);
        } else {
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Not restoring monitoring state because it was recorded too many milliseconds ago: " + jCurrentTimeMillis, new Object[0]);
        }
    }

    public synchronized void c(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        b(lVar);
        f();
    }

    public synchronized int d() {
        return c().size();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c1 A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #7 {all -> 0x00ab, blocks: (B:4:0x000c, B:43:0x00bd, B:45:0x00c1, B:47:0x00c5, B:48:0x00cb, B:50:0x00cf), top: B:73:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #7 {all -> 0x00ab, blocks: (B:4:0x000c, B:43:0x00bd, B:45:0x00c1, B:47:0x00c5, B:48:0x00cb, B:50:0x00cf), top: B:73:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    protected void e() throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                try {
                    fileInputStreamOpenFileInput = this.b.openFileInput("com.finogeeks.mop.externallib.altbeacon.beacon.service.monitoring_status_state");
                    try {
                        objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                        try {
                            Map<? extends com.finogeeks.mop.externallib.altbeacon.beacon.l, ? extends i> map = (Map) objectInputStream.readObject();
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Restored region monitoring state for " + map.size() + " regions.", new Object[0]);
                            for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : map.keySet()) {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Region  " + lVar + " uniqueId: " + lVar.a() + " state: " + map.get(lVar), new Object[0]);
                            }
                            for (i iVar : map.values()) {
                                if (iVar.b()) {
                                    iVar.c();
                                }
                            }
                            this.a.putAll(map);
                            if (fileInputStreamOpenFileInput != null) {
                                try {
                                    fileInputStreamOpenFileInput.close();
                                } catch (IOException unused) {
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            objectInputStream2 = objectInputStream;
                            if (e instanceof InvalidClassException) {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                            } else {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Deserialization exception, message: %s", e.getMessage());
                            }
                            if (fileInputStreamOpenFileInput != null) {
                                try {
                                    fileInputStreamOpenFileInput.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (objectInputStream2 == null) {
                                return;
                            } else {
                                objectInputStream = objectInputStream2;
                            }
                        } catch (ClassCastException e3) {
                            e = e3;
                            objectInputStream2 = objectInputStream;
                            if (e instanceof InvalidClassException) {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                            } else {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Deserialization exception, message: %s", e.getMessage());
                            }
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                            }
                            if (objectInputStream2 == null) {
                                return;
                            } else {
                                objectInputStream = objectInputStream2;
                            }
                        } catch (ClassNotFoundException e4) {
                            e = e4;
                            objectInputStream2 = objectInputStream;
                            if (e instanceof InvalidClassException) {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                            } else {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Deserialization exception, message: %s", e.getMessage());
                            }
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                            }
                            if (objectInputStream2 == null) {
                                return;
                            } else {
                                objectInputStream = objectInputStream2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            objectInputStream2 = objectInputStream;
                            if (fileInputStreamOpenFileInput != null) {
                                try {
                                    fileInputStreamOpenFileInput.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (objectInputStream2 == null) {
                                throw th;
                            }
                            try {
                                objectInputStream2.close();
                                throw th;
                            } catch (IOException unused4) {
                                throw th;
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                    } catch (ClassCastException e6) {
                        e = e6;
                    } catch (ClassNotFoundException e7) {
                        e = e7;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e8) {
                e = e8;
                fileInputStreamOpenFileInput = null;
                if (e instanceof InvalidClassException) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Deserialization exception, message: %s", e.getMessage());
                }
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                if (objectInputStream2 == null) {
                    objectInputStream = objectInputStream2;
                    objectInputStream.close();
                }
                return;
            } catch (ClassCastException e9) {
                e = e9;
                fileInputStreamOpenFileInput = null;
                if (e instanceof InvalidClassException) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Deserialization exception, message: %s", e.getMessage());
                }
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                if (objectInputStream2 == null) {
                    objectInputStream = objectInputStream2;
                    objectInputStream.close();
                }
                return;
            } catch (ClassNotFoundException e10) {
                e = e10;
                fileInputStreamOpenFileInput = null;
                if (e instanceof InvalidClassException) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                } else {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Deserialization exception, message: %s", e.getMessage());
                }
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                if (objectInputStream2 == null) {
                    objectInputStream = objectInputStream2;
                    objectInputStream.close();
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                fileInputStreamOpenFileInput = null;
            }
            objectInputStream.close();
        } catch (IOException unused5) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009a A[Catch: IOException -> 0x009d, TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x009d, blocks: (B:18:0x0064, B:43:0x009a), top: B:66:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[SYNTHETIC] */
    protected void f() throws Throwable {
        FileOutputStream fileOutputStreamOpenFileOutput;
        ObjectOutputStream objectOutputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Throwable th;
        FileOutputStream fileOutputStream3;
        if (this.c) {
            String str = e;
            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "saveMonitoringStatusIfOn()", new Object[0]);
            if (j().size() > 50) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.d(str, "Too many regions being monitored.  Will not persist region state", new Object[0]);
                this.b.deleteFile("com.finogeeks.mop.externallib.altbeacon.beacon.service.monitoring_status_state");
                return;
            }
            try {
                try {
                    fileOutputStreamOpenFileOutput = this.b.openFileOutput("com.finogeeks.mop.externallib.altbeacon.beacon.service.monitoring_status_state", 0);
                    try {
                        objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                        try {
                            Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, i> mapJ = j();
                            HashMap map = new HashMap();
                            for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : mapJ.keySet()) {
                                map.put(lVar, mapJ.get(lVar));
                            }
                            objectOutputStream.writeObject(map);
                            if (fileOutputStreamOpenFileOutput != null) {
                                try {
                                    fileOutputStreamOpenFileOutput.close();
                                } catch (IOException unused) {
                                }
                            }
                            objectOutputStream.close();
                        } catch (IOException e2) {
                            fileOutputStream2 = fileOutputStreamOpenFileOutput;
                            e = e2;
                            fileOutputStream3 = fileOutputStream2;
                            try {
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Error while saving monitored region states to file ", e);
                                e.printStackTrace(System.err);
                                if (fileOutputStream3 != null) {
                                    try {
                                        fileOutputStream3.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                if (objectOutputStream != null) {
                                    objectOutputStream.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStreamOpenFileOutput = fileOutputStream3;
                                th = th;
                                if (fileOutputStreamOpenFileOutput != null) {
                                    try {
                                        fileOutputStreamOpenFileOutput.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (objectOutputStream == null) {
                                    throw th;
                                }
                                try {
                                    objectOutputStream.close();
                                    throw th;
                                } catch (IOException unused4) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (fileOutputStreamOpenFileOutput != null) {
                                fileOutputStreamOpenFileOutput.close();
                            }
                            if (objectOutputStream == null) {
                                throw th;
                            }
                            objectOutputStream.close();
                            throw th;
                        }
                    } catch (IOException e3) {
                        fileOutputStream = fileOutputStreamOpenFileOutput;
                        e = e3;
                        fileOutputStream2 = fileOutputStream;
                        objectOutputStream = null;
                        fileOutputStream3 = fileOutputStream2;
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(e, "Error while saving monitored region states to file ", e);
                        e.printStackTrace(System.err);
                        if (fileOutputStream3 != null) {
                            fileOutputStream3.close();
                        }
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        objectOutputStream = null;
                        th = th;
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                        if (objectOutputStream == null) {
                            throw th;
                        }
                        objectOutputStream.close();
                        throw th;
                    }
                } catch (IOException unused5) {
                }
            } catch (IOException e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStreamOpenFileOutput = null;
                objectOutputStream = null;
            }
        }
    }

    public synchronized void g() {
        if (!this.c) {
            this.c = true;
            f();
        }
    }

    public synchronized void h() {
        this.b.deleteFile("com.finogeeks.mop.externallib.altbeacon.beacon.service.monitoring_status_state");
        this.c = false;
    }

    public synchronized void i() {
        boolean z = false;
        for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : c()) {
            i iVarD = d(lVar);
            if (iVarD.e()) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(e, "found a monitor that expired: %s", lVar);
                iVarD.a().a(this.b, "monitoringData", new d(iVarD.b(), lVar).c());
                z = true;
            }
        }
        if (z) {
            f();
        } else {
            a(System.currentTimeMillis());
        }
    }

    public synchronized i d(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        return j().get(lVar);
    }

    public synchronized Set<com.finogeeks.mop.externallib.altbeacon.beacon.l> c() {
        return j().keySet();
    }

    public boolean b() {
        return this.c;
    }

    public void b(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        j().remove(lVar);
    }

    private i b(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar, a aVar) {
        if (j().containsKey(lVar)) {
            for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar2 : j().keySet()) {
                if (lVar2.equals(lVar)) {
                    if (lVar2.a(lVar)) {
                        return j().get(lVar2);
                    }
                    String str = e;
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Replacing region with unique identifier " + lVar.a(), new Object[0]);
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Old definition: " + lVar2, new Object[0]);
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "New definition: " + lVar, new Object[0]);
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "clearing state", new Object[0]);
                    j().remove(lVar);
                    break;
                }
            }
        }
        i iVar = new i(aVar);
        j().put(lVar, iVar);
        return iVar;
    }

    public synchronized void a(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar, a aVar) {
        b(lVar, aVar);
        f();
    }

    public synchronized void a(com.finogeeks.mop.externallib.altbeacon.beacon.c cVar) {
        boolean z = false;
        for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : b(cVar)) {
            i iVar = j().get(lVar);
            if (iVar != null && iVar.c()) {
                iVar.a().a(this.b, "monitoringData", new d(iVar.b(), lVar).c());
                z = true;
            }
        }
        if (z) {
            f();
        } else {
            a(System.currentTimeMillis());
        }
    }

    protected void a(long j) {
        this.b.getFileStreamPath("com.finogeeks.mop.externallib.altbeacon.beacon.service.monitoring_status_state").setLastModified(j);
    }

    protected long a() {
        return this.b.getFileStreamPath("com.finogeeks.mop.externallib.altbeacon.beacon.service.monitoring_status_state").lastModified();
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar, Integer num) {
        i iVarA = j().get(lVar);
        if (iVarA == null) {
            iVarA = a(lVar);
        }
        if (num != null) {
            if (num.intValue() == 0) {
                iVarA.d();
            }
            if (num.intValue() == 1) {
                iVarA.c();
            }
        }
    }

    public i a(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar) {
        return b(lVar, new a(null));
    }
}
