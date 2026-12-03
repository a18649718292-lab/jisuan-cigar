package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ScanState.java */
/* JADX INFO: loaded from: classes2.dex */
public class n implements Serializable {
    private static final String k = "n";
    public static int l = 300000;
    private transient e b;
    private long e;
    private long f;
    private long g;
    private long h;
    private boolean i;
    private transient Context j;
    private Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, f> a = new HashMap();
    private Set<com.finogeeks.mop.externallib.altbeacon.beacon.g> c = new HashSet();
    private c d = new c();

    public n(Context context) {
        this.j = context;
    }

    public Long a() {
        return Long.valueOf(this.f);
    }

    public void a(long j) {
    }

    public Boolean b() {
        return Boolean.valueOf(this.i);
    }

    public Long c() {
        return Long.valueOf(this.h);
    }

    public Set<com.finogeeks.mop.externallib.altbeacon.beacon.g> d() {
        return this.c;
    }

    public c e() {
        return this.d;
    }

    public Long f() {
        return Long.valueOf(this.e);
    }

    public Long g() {
        return Long.valueOf(this.g);
    }

    public e h() {
        return this.b;
    }

    public Map<com.finogeeks.mop.externallib.altbeacon.beacon.l, f> i() {
        return this.a;
    }

    public int j() {
        long jLongValue;
        long jLongValue2;
        if (b().booleanValue()) {
            jLongValue = c().longValue();
            jLongValue2 = a().longValue();
        } else {
            jLongValue = g().longValue();
            jLongValue2 = f().longValue();
        }
        long j = jLongValue + jLongValue2;
        int i = l;
        return j > ((long) i) ? (int) j : i;
    }

    public int k() {
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(k, "ScanState says background mode for ScanJob is " + b(), new Object[0]);
        long jLongValue = b().booleanValue() ? c().longValue() : g().longValue();
        if (!b().booleanValue()) {
            int i = l;
            if (jLongValue < i) {
                return i;
            }
        }
        return (int) jLongValue;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[Catch: IOException -> 0x00af, all -> 0x00be, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00af, blocks: (B:17:0x007e, B:41:0x00ac), top: B:62:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[Catch: all -> 0x00be, SYNTHETIC, TRY_ENTER, TryCatch #12 {all -> 0x00be, blocks: (B:16:0x007b, B:17:0x007e, B:42:0x00af, B:43:0x00b4, B:48:0x00ba, B:54:0x00c3, B:55:0x00c6, B:37:0x00a5, B:41:0x00ac), top: B:74:0x0009 }] */
    public void l() {
        ObjectOutputStream objectOutputStream;
        FileOutputStream fileOutputStreamOpenFileOutput;
        synchronized (n.class) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        fileOutputStreamOpenFileOutput = this.j.openFileOutput("android-beacon-library-scan-state-temp", 0);
                        try {
                            objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                            try {
                                objectOutputStream.writeObject(this);
                                File file = new File(this.j.getFilesDir(), "android-beacon-library-scan-state");
                                File file2 = new File(this.j.getFilesDir(), "android-beacon-library-scan-state-temp");
                                String str = k;
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Temp file is " + file2.getAbsolutePath(), new Object[0]);
                                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "Perm file is " + file.getAbsolutePath(), new Object[0]);
                                if (!file.delete()) {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(str, "Error while saving scan status to file: Cannot delete existing file.", new Object[0]);
                                }
                                if (!file2.renameTo(file)) {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(str, "Error while saving scan status to file: Cannot rename temp file.", new Object[0]);
                                }
                                if (fileOutputStreamOpenFileOutput != null) {
                                    try {
                                        fileOutputStreamOpenFileOutput.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                objectOutputStream.close();
                            } catch (IOException e) {
                                e = e;
                                fileOutputStream = fileOutputStreamOpenFileOutput;
                                try {
                                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(k, "Error while saving scan status to file: ", e.getMessage());
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    if (objectOutputStream != null) {
                                        objectOutputStream.close();
                                    }
                                    this.b.f();
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStreamOpenFileOutput = fileOutputStream;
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
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileOutputStreamOpenFileOutput != null) {
                                    fileOutputStreamOpenFileOutput.close();
                                }
                                if (objectOutputStream == null) {
                                    throw th;
                                }
                                objectOutputStream.close();
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            objectOutputStream = null;
                            fileOutputStream = fileOutputStreamOpenFileOutput;
                            com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b(k, "Error while saving scan status to file: ", e.getMessage());
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (objectOutputStream != null) {
                                objectOutputStream.close();
                            }
                            this.b.f();
                        } catch (Throwable th3) {
                            th = th3;
                            objectOutputStream = null;
                            fileOutputStream = fileOutputStreamOpenFileOutput;
                            fileOutputStreamOpenFileOutput = fileOutputStream;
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
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStreamOpenFileOutput = null;
                } catch (Throwable th4) {
                    th = th4;
                    objectOutputStream = null;
                }
                this.b.f();
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[Catch: all -> 0x00f3, SYNTHETIC, TRY_ENTER, TryCatch #8 {all -> 0x00f3, blocks: (B:10:0x001c, B:11:0x001f, B:77:0x00a0, B:78:0x00a5, B:80:0x00a9, B:81:0x00b0, B:82:0x00e9, B:55:0x0078, B:73:0x0099, B:68:0x0090, B:87:0x00ef, B:93:0x00f8, B:94:0x00fb), top: B:105:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x005e A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #12 {all -> 0x0080, blocks: (B:7:0x0012, B:8:0x0018, B:46:0x005a, B:48:0x005e, B:50:0x0062, B:51:0x0068, B:53:0x006c), top: B:110:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0068 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #12 {all -> 0x0080, blocks: (B:7:0x0012, B:8:0x0018, B:46:0x005a, B:48:0x005e, B:50:0x0062, B:51:0x0068, B:53:0x006c), top: B:110:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0097  */
    /* JADX WARN: Code duplicated, block: B:75:0x009d  */
    /* JADX WARN: Code duplicated, block: B:77:0x00a0 A[Catch: all -> 0x00f3, TRY_ENTER, TryCatch #8 {all -> 0x00f3, blocks: (B:10:0x001c, B:11:0x001f, B:77:0x00a0, B:78:0x00a5, B:80:0x00a9, B:81:0x00b0, B:82:0x00e9, B:55:0x0078, B:73:0x0099, B:68:0x0090, B:87:0x00ef, B:93:0x00f8, B:94:0x00fb), top: B:105:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00a9 A[Catch: all -> 0x00f3, TryCatch #8 {all -> 0x00f3, blocks: (B:10:0x001c, B:11:0x001f, B:77:0x00a0, B:78:0x00a5, B:80:0x00a9, B:81:0x00b0, B:82:0x00e9, B:55:0x0078, B:73:0x0099, B:68:0x0090, B:87:0x00ef, B:93:0x00f8, B:94:0x00fb), top: B:105:0x0007 }] */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x007d, code lost:
    
        if (r5 != null) goto L73;
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x002f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:21:0x002f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.finogeeks.mop.externallib.altbeacon.beacon.service.n a(android.content.Context r11) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.mop.externallib.altbeacon.beacon.service.n.a(android.content.Context):com.finogeeks.mop.externallib.altbeacon.beacon.service.n");
    }

    public void a(com.finogeeks.mop.externallib.altbeacon.beacon.f fVar) {
        this.c = new HashSet(fVar.f());
        this.g = fVar.i();
        this.e = fVar.h();
        this.h = fVar.e();
        this.f = fVar.c();
        this.i = fVar.d();
        ArrayList arrayList = new ArrayList(this.b.c());
        ArrayList<com.finogeeks.mop.externallib.altbeacon.beacon.l> arrayList2 = new ArrayList(this.a.keySet());
        ArrayList arrayList3 = new ArrayList(fVar.j());
        ArrayList<com.finogeeks.mop.externallib.altbeacon.beacon.l> arrayList4 = new ArrayList(fVar.m());
        String str = k;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "ranged regions: old=" + arrayList2.size() + " new=" + arrayList4.size(), new Object[0]);
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(str, "monitored regions: old=" + arrayList.size() + " new=" + arrayList3.size(), new Object[0]);
        for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar : arrayList4) {
            if (!arrayList2.contains(lVar)) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(k, "Starting ranging region: " + lVar, new Object[0]);
                this.a.put(lVar, new f(new a(this.j.getPackageName())));
            }
        }
        for (com.finogeeks.mop.externallib.altbeacon.beacon.l lVar2 : arrayList2) {
            if (!arrayList4.contains(lVar2)) {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(k, "Stopping ranging region: " + lVar2, new Object[0]);
                this.a.remove(lVar2);
            }
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a(k, "Updated state with " + arrayList4.size() + " ranging regions and " + arrayList3.size() + " monitoring regions.", new Object[0]);
        l();
    }
}
