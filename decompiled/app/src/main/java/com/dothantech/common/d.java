package com.dothantech.common;

import android.app.Activity;
import com.dothantech.view.DzWindow;

/* JADX INFO: compiled from: DzApplication.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements Runnable {
    d() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.b bVar;
        synchronized (a.c) {
            if (a.e > 0) {
                a.e--;
                com.dothantech.view.a.a().postDelayed(this, 100L);
            }
        }
        try {
            if (!a.d()) {
                bVar = a.b.Hidden;
            } else if (a.j() == a.b.Visible) {
                bVar = a.b.Visible;
            } else {
                bVar = a.b.Locked;
            }
            if (bVar != a.d) {
                if (a.e <= 0) {
                    a.d = bVar;
                    if (a.a.b()) {
                        a.a.c("Application's visibility is changed to " + bVar);
                    }
                    a.b.a(2, bVar);
                }
            } else if (a.e > 1) {
                a.e = 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Activity activeActivity = DzWindow.getActiveActivity();
            if (activeActivity != a.f) {
                a.f = activeActivity;
                if (a.a.b()) {
                    a.a.c("Active activity is changed to " + activeActivity);
                }
                a.b.a(3, activeActivity);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
