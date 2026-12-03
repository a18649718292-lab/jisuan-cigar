package com.finogeeks.lib.applet.p009page.view.webview;

import android.view.KeyEvent;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.i.domain.b;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: FinHTMLWebView.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends FinWebView {
    private final Host b;
    private String c;
    private long d;
    com.finogeeks.lib.applet.i.domain.a e;

    /* JADX INFO: compiled from: FinHTMLWebView.java */
    class a implements Runnable {
        final /* synthetic */ String b;
        final /* synthetic */ Map c;
        final /* synthetic */ Map d;

        a(String str, Map map, Map map2) {
            this.b = str;
            this.c = map;
            this.d = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.b(this.b, this.c, this.d);
        }
    }

    public g(Host host) {
        super(host.getL(), host.getFinAppConfig(), host.isComponent(), host.getC(), true);
        this.b = host;
        mo229getWebView().setOverScrollMode(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, Map<String, Object> map, Map<String, String> map2) {
        DomainChecker domainChecker = this.b.v().getDomainChecker();
        if (domainChecker == null) {
            FLog.e(tag(), "domainChecker not set");
            return;
        }
        b bVarA = domainChecker.a(str);
        if (bVarA.b()) {
            if (domainChecker.a(getContext(), str, false)) {
                return;
            }
            c(str, map, map2);
        } else {
            b.b.a(this.b, str, true);
            com.finogeeks.lib.applet.i.domain.a aVar = this.e;
            if (aVar != null) {
                aVar.a(str, bVarA);
            }
        }
    }

    private void c(String str, Map<String, Object> map, Map<String, String> map2) {
        HashMap map3;
        this.c = str;
        this.d = System.currentTimeMillis();
        if (map == null || map.isEmpty()) {
            map3 = null;
        } else {
            map3 = new HashMap();
            for (String str2 : map.keySet()) {
                map3.put(str2, a(map.get(str2).toString()));
            }
        }
        if (map2 != null && !map2.isEmpty()) {
            if (map3 == null) {
                map3 = new HashMap();
            }
            for (String str3 : map2.keySet()) {
                map3.put(str3, a(map2.get(str3)));
            }
        }
        if (map3 == null || map3.isEmpty()) {
            loadUrl(str);
        } else {
            loadUrl(str, map3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 66) {
                switch (keyCode) {
                }
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView
    public String tag() {
        return "FinHTMLWebView";
    }

    public void a(String str, Map<String, Object> map, Map<String, String> map2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.d;
        if (!str.equals(this.c) || jCurrentTimeMillis >= 300) {
            b(str, map, map2);
        } else {
            stopLoading();
            postDelayed(new a(str, map, map2), 300 - jCurrentTimeMillis);
        }
    }

    private String a(String str) {
        if (str != null) {
            return Pattern.compile("[\u0000\r\n]").matcher(str).replaceAll("");
        }
        return null;
    }
}
