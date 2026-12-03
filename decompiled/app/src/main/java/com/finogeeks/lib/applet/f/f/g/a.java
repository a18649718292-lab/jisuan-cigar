package com.finogeeks.lib.applet.f.f.g;

/* JADX INFO: compiled from: ProgressMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private b a;
    private long b;
    private long c;
    private int d;
    private boolean e;
    private boolean f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.f.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ProgressMonitor.java */
    public enum EnumC0086a {
        SUCCESS,
        WORK_IN_PROGRESS,
        ERROR,
        CANCELLED
    }

    /* JADX INFO: compiled from: ProgressMonitor.java */
    public enum b {
        READY,
        BUSY
    }

    /* JADX INFO: compiled from: ProgressMonitor.java */
    public enum c {
        NONE,
        ADD_ENTRY,
        REMOVE_ENTRY,
        CALCULATE_CRC,
        EXTRACT_ENTRY,
        MERGE_ZIP_FILES,
        SET_COMMENT,
        RENAME_FILE
    }

    public a() {
        e();
    }

    private void e() {
        c cVar = c.NONE;
        this.a = b.READY;
    }

    public void a() {
        EnumC0086a enumC0086a = EnumC0086a.SUCCESS;
        this.d = 100;
        e();
    }

    public void a(EnumC0086a enumC0086a) {
    }

    public void a(c cVar) {
    }

    public void a(String str) {
    }

    public void b(long j) {
        long j2 = this.c + j;
        this.c = j2;
        long j3 = this.b;
        if (j3 > 0) {
            int i = (int) ((j2 * 100) / j3);
            this.d = i;
            if (i > 100) {
                this.d = 100;
            }
        }
        while (this.f) {
            try {
                Thread.sleep(150L);
            } catch (InterruptedException unused) {
            }
        }
    }

    public b c() {
        return this.a;
    }

    public boolean d() {
        return this.e;
    }

    public void a(Exception exc) {
        EnumC0086a enumC0086a = EnumC0086a.ERROR;
        e();
    }

    public void a(b bVar) {
        this.a = bVar;
    }

    public void a(long j) {
        this.b = j;
    }

    public void b() {
        e();
        this.b = 0L;
        this.c = 0L;
        this.d = 0;
    }
}
