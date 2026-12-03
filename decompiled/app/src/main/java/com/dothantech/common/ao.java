package com.dothantech.common;

import android.content.Context;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;

/* JADX INFO: compiled from: DzToast.java */
/* JADX INFO: loaded from: classes.dex */
public class ao {
    public static final w a = w.a("DzCommon");
    protected static Toast b = null;
    protected static Object c = null;

    public static void a(Toast toast, Object obj) {
        if (toast == null) {
            return;
        }
        synchronized (ao.class) {
            a((Object) null);
            b = toast;
            c = obj;
            TextView textView = (TextView) com.dothantech.view.c.a(toast.getView(), TextView.class);
            if (textView != null) {
                textView.setGravity(17);
            }
            com.dothantech.view.a.a().post(new ap(toast));
            com.dothantech.view.a.a().postDelayed(new a(toast), 1000L);
        }
    }

    public static Toast a(Context context, CharSequence charSequence, int i) {
        Toast toastMakeText = Toast.makeText(context, "", i);
        toastMakeText.setText(charSequence);
        return toastMakeText;
    }

    private static boolean a(Object obj) {
        synchronized (ao.class) {
            Toast toast = b;
            if (toast == null) {
                return false;
            }
            b = null;
            c = null;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                toast.cancel();
                return true;
            }
            com.dothantech.view.a.a().post(new ar(toast));
            return true;
        }
    }

    /* JADX INFO: compiled from: DzToast.java */
    static class a implements Runnable {
        private Toast a;
        private boolean b = false;
        private int c = 0;

        public a(Toast toast) {
            this.a = toast;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (ao.class) {
                if (this.a == ao.b && this.a.getView() != null) {
                    boolean zIsShown = this.a.getView().isShown();
                    int i = this.c + 1;
                    this.c = i;
                    if (i > 50) {
                        this.a.cancel();
                        ao.b = null;
                        ao.c = null;
                        ao.a.e("Toast checking timeout.");
                    } else if (this.b && !zIsShown) {
                        ao.b = null;
                        ao.c = null;
                        ao.a.b("Toast is hided.");
                    } else {
                        this.b = zIsShown;
                        com.dothantech.view.a.a().postDelayed(this, 200L);
                    }
                } else {
                    this.a.cancel();
                }
            }
        }
    }

    public static void a(CharSequence charSequence) {
        Context contextB = com.dothantech.common.a.b();
        if (contextB != null) {
            com.dothantech.view.a.a().post(new aq(contextB, charSequence, 1, null));
        }
    }
}
