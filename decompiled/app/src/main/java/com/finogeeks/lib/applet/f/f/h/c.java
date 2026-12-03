package com.finogeeks.lib.applet.f.f.h;

import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.File;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: AbstractModifyFileTask.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c<T> extends f<T> {

    /* JADX INFO: compiled from: AbstractModifyFileTask.java */
    class a implements Comparator<j> {
        a(c cVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(j jVar, j jVar2) {
            if (jVar.j().equals(jVar2.j())) {
                return 0;
            }
            return jVar.x() < jVar2.x() ? -1 : 1;
        }
    }

    c(f.b bVar) {
        super(bVar);
    }

    File a(String str) {
        Random random = new Random();
        File file = new File(str + random.nextInt(10000));
        while (file.exists()) {
            file = new File(str + random.nextInt(10000));
        }
        return file;
    }

    void a(List<j> list, p pVar, j jVar, long j) throws com.finogeeks.lib.applet.f.f.c.a {
        int iA = a(list, jVar);
        if (iA == -1) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Could not locate modified file header in zipModel");
        }
        while (true) {
            iA++;
            if (iA >= list.size()) {
                return;
            }
            j jVar2 = list.get(iA);
            jVar2.e(jVar2.x() + j);
            if (pVar.m() && jVar2.p() != null && jVar2.p().d() != -1) {
                jVar2.p().b(jVar2.p().d() + j);
            }
        }
    }

    void a(boolean z, File file, File file2) throws com.finogeeks.lib.applet.f.f.c.a {
        if (z) {
            a(file, file2);
        } else if (!file2.delete()) {
            throw new com.finogeeks.lib.applet.f.f.c.a("Could not delete temporary file");
        }
    }

    long a(RandomAccessFile randomAccessFile, OutputStream outputStream, long j, long j2, com.finogeeks.lib.applet.f.f.g.a aVar) throws com.finogeeks.lib.applet.f.f.c.a {
        com.finogeeks.lib.applet.f.f.i.c.a(randomAccessFile, outputStream, j, j + j2, aVar);
        return j2;
    }

    List<j> a(List<j> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new a(this));
        return arrayList;
    }

    long a(List<j> list, j jVar, p pVar) throws com.finogeeks.lib.applet.f.f.c.a {
        int iA = a(list, jVar);
        if (iA == list.size() - 1) {
            return com.finogeeks.lib.applet.f.f.d.d.a(pVar);
        }
        return list.get(iA + 1).x();
    }

    private void a(File file, File file2) throws com.finogeeks.lib.applet.f.f.c.a {
        if (file.delete()) {
            if (!file2.renameTo(file)) {
                throw new com.finogeeks.lib.applet.f.f.c.a("cannot rename modified zip file");
            }
            return;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("cannot delete old zip file");
    }

    private int a(List<j> list, j jVar) throws com.finogeeks.lib.applet.f.f.c.a {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(jVar)) {
                return i;
            }
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Could not find file header in list of central directory file headers");
    }
}
