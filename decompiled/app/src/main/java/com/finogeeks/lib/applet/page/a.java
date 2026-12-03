package com.finogeeks.lib.applet.page;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.utils.i;

/* JADX INFO: compiled from: AndroidBug5497Workaround.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static a d;
    public static Application e;
    private static int f;
    private View a;
    private ViewTreeObserver.OnGlobalLayoutListener b;
    private boolean c = false;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidBug5497Workaround.java */
    class ViewTreeObserverOnGlobalLayoutListenerC0100a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Window b;
        final /* synthetic */ int[] c;
        final /* synthetic */ Host d;
        final /* synthetic */ int e;
        final /* synthetic */ View f;

        ViewTreeObserverOnGlobalLayoutListenerC0100a(Window window, int[] iArr, Host host, int i, View view) {
            this.b = window;
            this.c = iArr;
            this.d = host;
            this.e = i;
            this.f = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PageCore pageCore;
            int iA = a.this.a(this.b);
            if (this.c[0] != iA) {
                int iB = a.this.b(this.b);
                f b = this.d.getB();
                if (b != null) {
                    FrameLayout frameLayoutE = b.e();
                    int childCount = frameLayoutE.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        Page page = (Page) frameLayoutE.getChildAt(i);
                        if (page != null && (pageCore = page.getPageCore()) != null) {
                            int[] iArr = new int[2];
                            page.getLocationInWindow(iArr);
                            int measuredHeight = iArr[1] + page.getMeasuredHeight();
                            pageCore.getLocationInWindow(iArr);
                            int iMax = Math.max(iB - (measuredHeight - (iArr[1] + pageCore.getMeasuredHeight())), 0);
                            FinHTMLWebLayout j = pageCore.getJ();
                            j.setPadding(j.getPaddingLeft(), j.getPaddingTop(), j.getPaddingRight(), iMax);
                        }
                    }
                } else {
                    int i2 = iB + this.e;
                    View view = this.f;
                    view.setPadding(view.getPaddingLeft(), this.f.getPaddingTop(), this.f.getPaddingRight(), i2);
                }
                this.c[0] = iA;
            }
        }
    }

    private a() {
    }

    public static void c(Activity activity, Host host) {
        PageCore pageCore;
        a aVar = d;
        if (aVar != null) {
            aVar.a();
            f b = host.getB();
            if (b != null) {
                FrameLayout frameLayoutE = b.e();
                int childCount = frameLayoutE.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    Page page = (Page) frameLayoutE.getChildAt(i);
                    if (page != null && (pageCore = page.getPageCore()) != null) {
                        FinHTMLWebLayout j = pageCore.getJ();
                        j.setPadding(j.getPaddingLeft(), j.getPaddingTop(), j.getPaddingRight(), 0);
                    }
                }
            }
        }
    }

    private void d(Activity activity, Host host) {
        e = activity.getApplication();
        b(activity, host);
    }

    public static void e(Activity activity, Host host) {
        a aVar = d;
        if (aVar == null || aVar.c) {
            return;
        }
        aVar.d(activity, host);
    }

    public static void a(Activity activity, Host host) {
        if (d == null) {
            d = new a();
        }
        a aVar = d;
        if (aVar.c) {
            return;
        }
        aVar.d(activity, host);
    }

    private void b(Activity activity, Host host) {
        if (this.b != null) {
            return;
        }
        Window window = activity.getWindow();
        window.setSoftInputMode(window.getAttributes().softInputMode & (-17));
        FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.content);
        View childAt = frameLayout.getChildAt(0);
        this.b = new ViewTreeObserverOnGlobalLayoutListenerC0100a(window, new int[]{a(window)}, host, childAt.getPaddingBottom(), childAt);
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(this.b);
        this.a = frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(Window window) {
        View viewFindViewById = window.findViewById(R.id.content);
        if (viewFindViewById == null) {
            return 0;
        }
        Rect rect = new Rect();
        viewFindViewById.getWindowVisibleDisplayFrame(rect);
        int iAbs = Math.abs(viewFindViewById.getBottom() - rect.bottom);
        if (iAbs <= ContextKt.getStatusBarHeightInPixel(e) + i.a()) {
            return 0;
        }
        return iAbs;
    }

    public void a() {
        FLog.d("AndroidBug5497Workaround", "unregister");
        View view = this.a;
        if (view != null && this.b != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.b);
            this.a = null;
            this.b = null;
        }
        this.c = false;
    }

    public static void a(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(2, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(Window window) {
        int iA = i.a();
        if (f == 0 && i.a(window)) {
            f = iA;
        }
        View decorView = window.getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iAbs = Math.abs(decorView.getBottom() - rect.bottom);
        if (iAbs <= iA + ContextKt.getStatusBarHeightInPixel(e)) {
            f = iAbs;
            return 0;
        }
        return iAbs - f;
    }
}
