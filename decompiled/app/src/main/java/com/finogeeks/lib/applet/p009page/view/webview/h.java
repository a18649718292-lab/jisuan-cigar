package com.finogeeks.lib.applet.p009page.view.webview;

import android.os.AsyncTask;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.k;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.utils.z;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: FinPageWebView.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends FinWebView {
    public Host b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private final k g;
    private final List<c> h;
    private c i;
    private e j;
    private Boolean k;
    private long l;
    private boolean m;
    private float n;
    private boolean o;
    private final float p;
    private d q;

    /* JADX INFO: compiled from: FinPageWebView.java */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            h.this.onTouchEvent(motionEvent);
            return false;
        }
    }

    /* JADX INFO: compiled from: FinPageWebView.java */
    class b extends AsyncTask<Void, Void, String> {
        final /* synthetic */ File a;
        final /* synthetic */ String b;

        b(File file, String str) {
            this.a = file;
            this.b = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Void... voidArr) {
            return s.e(this.a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            h.this.loadDataWithBaseURL(this.b, h.this.a(str, (JSONObject) null, (JSONObject) null, (JSONObject) null), "text/html", "UTF-8", null);
        }
    }

    /* JADX INFO: compiled from: FinPageWebView.java */
    public interface c {
        boolean a(MotionEvent motionEvent);

        boolean onTouchEvent(MotionEvent motionEvent);
    }

    /* JADX INFO: compiled from: FinPageWebView.java */
    public interface d {
        void a();
    }

    /* JADX INFO: compiled from: FinPageWebView.java */
    public interface e {
        void a(MotionEvent motionEvent);

        void b(MotionEvent motionEvent);

        void onTouchEvent(MotionEvent motionEvent);
    }

    public h(Host host) {
        super(host.getL(), host.getFinAppConfig(), host.isComponent(), host.getC());
        this.h = new ArrayList();
        this.i = null;
        this.m = false;
        this.o = false;
        this.p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.b = host;
        mo229getWebView().setBackgroundColor(0);
        mo229getWebView().setOverScrollMode(2);
        k kVar = new k(this);
        this.g = kVar;
        setJSBridge(host, kVar);
        getInnerView().setOnTouchListener(new a());
    }

    private void e() {
        this.k = false;
        View innerView = getInnerView();
        innerView.setFocusable(true);
        innerView.setFocusableInTouchMode(true);
        innerView.requestFocus();
        z.a(getContext(), null);
        this.b.y().a();
    }

    public boolean a() {
        return this.c;
    }

    public boolean b() {
        return this.d;
    }

    public boolean c() {
        return this.f;
    }

    public boolean d() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.j;
        if (eVar != null) {
            eVar.b(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.n = motionEvent.getY();
            this.m = false;
            this.o = false;
            if (this.k != null) {
                this.o = true;
                return true;
            }
        } else if (action == 1) {
            Boolean bool = this.k;
            if (bool != null) {
                if (bool == Boolean.FALSE) {
                    e();
                }
                if (!this.m) {
                    b(motionEvent);
                }
                this.m = false;
                this.o = false;
            }
        } else if (action == 2 && Math.abs(motionEvent.getY() - this.n) >= this.p) {
            this.m = true;
            if (this.o) {
                e();
                a(motionEvent, 0);
                this.o = false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public k getPageJSBridge() {
        return this.g;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e eVar = this.j;
        if (eVar != null) {
            eVar.a(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x002d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0031  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c cVar;
        e eVar = this.j;
        if (eVar != null) {
            eVar.onTouchEvent(motionEvent);
        }
        if (a(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            for (c cVar2 : this.h) {
                if (cVar2.a(motionEvent)) {
                    this.i = cVar2;
                    cVar2.onTouchEvent(motionEvent);
                    break;
                }
            }
        } else if (action == 1) {
            cVar = this.i;
            if (cVar != null) {
                cVar.onTouchEvent(motionEvent);
                this.i = null;
            }
        } else if (action == 2) {
            c cVar3 = this.i;
            if (cVar3 != null && cVar3.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (action == 3) {
            cVar = this.i;
            if (cVar != null) {
                cVar.onTouchEvent(motionEvent);
                this.i = null;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setDomContentLoaded(boolean z) {
        this.c = z;
        d dVar = this.q;
        if (dVar != null) {
            dVar.a();
        }
    }

    public void setDomReady(boolean z) {
        this.d = z;
    }

    public void setHoldKeyboard(Boolean bool) {
        this.k = bool;
        View innerView = getInnerView();
        if (bool == Boolean.TRUE || bool == Boolean.FALSE) {
            innerView.setFocusable(false);
            innerView.setFocusableInTouchMode(false);
        } else {
            innerView.setFocusable(true);
            innerView.setFocusableInTouchMode(true);
        }
    }

    public void setOnDomListener(d dVar) {
        this.q = dVar;
    }

    public void setOnPassivityTouchListener(e eVar) {
        this.j = eVar;
    }

    public void setViewReady(boolean z) {
        this.e = z;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView
    public String tag() {
        return "FinPageWebView";
    }

    private void b(File file, String str, String str2) {
        com.finogeeks.lib.applet.m.a.a.a();
        byte[] bArrA = d1.a(this.b, str, file.getAbsolutePath());
        if (bArrA == null) {
            return;
        }
        loadDataWithBaseURL(str2, a(new String(bArrA), (JSONObject) null, (JSONObject) null, (JSONObject) null), "text/html", "UTF-8", null);
        this.f = true;
    }

    public void a(File file) {
        FLog.d("FinPageWebView", "preLoadViewHtmlWhenSubPackagesLoad sourceDir: " + file);
        if (this.f) {
            FLog.d("FinPageWebView", "preLoadViewHtmlWhenSubPackagesLoad isViewHtmlPreLoadedWhenSubPackagesLoad is already true");
            return;
        }
        if (file == null) {
            return;
        }
        FinAppInfo c2 = this.b.getC();
        boolean zA = com.finogeeks.lib.applet.m.a.a.a(this.b.getAppId());
        if ((zA || d1.a(c2, this.b.getL())) && !(getH() instanceof i)) {
            FLog.d("FinPageWebView", "webViewClient is not set");
            setWebViewClient(new i(this.b, null));
        }
        String str = s.f(file) + File.separator;
        String str2 = c2.isLazyLoading() ? "view-lazy.html" : "view.html";
        if (zA) {
            b(file, str2, str);
        } else {
            a(file, str2, str);
        }
    }

    private void b(MotionEvent motionEvent) {
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        this.l = jCurrentThreadTimeMillis;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        a(jCurrentThreadTimeMillis, 0, x, y);
        a(jCurrentThreadTimeMillis, 1, x, y);
        a(jCurrentThreadTimeMillis, 3, x, y);
        this.l = 0L;
    }

    public String a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            FinAppConfig finAppConfig = this.b.getFinAppConfig();
            return com.finogeeks.lib.applet.service.d.a(this.b.getL(), str, finAppConfig.getUiConfig().isUseNativeLiveComponent(), EmbeddedManager.i.a(this), finAppConfig.getPageCountLimit(), com.finogeeks.lib.applet.i.a.c.a(getContext(), finAppConfig, this.b.getC()), this.b.v().getStartParams(), this.b.getAppConfig(), jSONObject, jSONObject2, jSONObject3, true);
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.e("FinPageWebView", "injectJSToHTML error", e2);
            return str;
        }
    }

    private void a(File file, String str, String str2) {
        File file2 = new File(file, str);
        if (!file2.exists()) {
            FLog.d("FinPageWebView", "preLoadViewHtmlWhenSubPackagesLoad contentFile doesn't exist");
            return;
        }
        this.f = true;
        FLog.d("FinPageWebView", "preLoadViewHtmlWhenSubPackagesLoad isViewHtmlPreLoadedWhenSubPackagesLoad is true");
        new b(file2, str2).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    private void a(MotionEvent motionEvent, int i) {
        a(motionEvent, i, SystemClock.currentThreadTimeMillis(), false);
    }

    public void a(MotionEvent motionEvent, int i, long j, boolean z) {
        float x;
        float y;
        if (motionEvent == null) {
            return;
        }
        if (z) {
            x = motionEvent.getRawX();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            y = motionEvent.getRawY() - iArr[1];
        } else {
            x = motionEvent.getX();
            y = motionEvent.getY();
        }
        a(i, j, x, y);
    }

    private void a(int i, long j, float f, float f2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j, SystemClock.currentThreadTimeMillis(), i, f, f2, 0);
        dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void a(long j, int i, float f, float f2) {
        View innerView = getInnerView();
        MotionEvent motionEventObtain = MotionEvent.obtain(j, SystemClock.currentThreadTimeMillis(), i, f, f2 - innerView.getTranslationY(), 0);
        innerView.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private boolean a(MotionEvent motionEvent) {
        return motionEvent.getDownTime() == this.l;
    }

    public void a(boolean z, MotionEvent motionEvent) {
        if (z) {
            setWebViewShouldBeTouched(true);
            if (motionEvent == null) {
                return;
            }
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.currentThreadTimeMillis(), SystemClock.currentThreadTimeMillis(), 0, motionEvent.getRawX(), motionEvent.getRawY() - iArr[1], 0);
            mo229getWebView().dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        setWebViewShouldBeTouched(false);
    }
}
