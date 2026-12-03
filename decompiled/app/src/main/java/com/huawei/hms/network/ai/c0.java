package com.huawei.hms.network.ai;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextCompat;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.ComposedNetworkKit;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.RequestContext;
import com.huawei.secure.android.common.intent.SafeBroadcastReceiver;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c0 extends SafeBroadcastReceiver implements i {
    public static final String j = "EventModel";
    public long c;
    public long d;
    public int a = -1;
    public boolean b = true;
    public long e = 120000;
    public long f = 360000;
    public List<String> g = new ArrayList();
    public boolean h = false;
    public boolean i = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ContextCompat.checkSelfPermission(ContextHolder.getAppContext(), "android.permission.ACCESS_NETWORK_STATE")) {
                Logger.d(c0.j, "has no pomission to access network state");
                return;
            }
            c0.this.g();
            c0.this.c = System.currentTimeMillis();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c0.this.h()) {
                return;
            }
            c0.this.f();
            c0.this.h = true;
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Intent b;

        public c(Context context, Intent intent) {
            this.a = context;
            this.b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.a(this.a, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        ContextHolder.getAppContext().unregisterReceiver(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        ContextHolder.getAppContext().registerReceiver(this, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        return this.h;
    }

    @Override // com.huawei.hms.network.ai.i
    public void a() {
        e.a().a(new a());
    }

    public synchronized void a(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            int primaryNetworkType = NetworkUtil.getPrimaryNetworkType(context);
            boolean zIsNetworkAvailable = NetworkUtil.isNetworkAvailable(context);
            if (this.b) {
                this.a = primaryNetworkType;
                this.b = false;
                return;
            }
            int i = this.a;
            if (i == primaryNetworkType) {
                return;
            }
            if (i == -1 || i == 0) {
                Logger.i(j, "network recovery");
                if (System.currentTimeMillis() - this.c < this.e && zIsNetworkAvailable) {
                    e();
                }
            } else {
                d();
                ComposedNetworkKit.getInstance().evictAllConnections();
                if (zIsNetworkAvailable) {
                    Logger.i(j, "network type changed");
                    e();
                } else {
                    Logger.i(j, "network disconnected");
                    this.c = System.currentTimeMillis();
                }
            }
            this.a = primaryNetworkType;
        }
    }

    @Override // com.huawei.hms.network.ai.i
    public void a(l lVar) {
        if (lVar != null) {
            this.d = System.currentTimeMillis();
        }
    }

    @Override // com.huawei.hms.network.ai.i
    public void a(RequestContext requestContext) {
    }

    @Override // com.huawei.hms.network.ai.i
    public void b() {
        e.a().a(new b());
    }

    @Override // com.huawei.hms.network.ai.i
    public void c() {
        this.g.clear();
        this.i = true;
    }

    public void d() {
        this.g = NetworkKitInnerImpl.getInstance().getHostsInConnectionPool();
    }

    public void e() {
        if (this.i) {
            return;
        }
        if (System.currentTimeMillis() - this.d > this.f) {
            Logger.i(j, "long time no request, no need to prefetch when network change");
        } else {
            Logger.i(j, "prefetch size:" + this.g.size());
            for (String str : this.g) {
                if (!TextUtils.isEmpty(str)) {
                    Logger.d(j, "prefetch domain : " + str);
                    PreConnectManager.getInstance().connect(str, new PreConnectManager.ConnectCallBack());
                }
            }
        }
        this.g.clear();
    }

    @Override // com.huawei.secure.android.common.intent.SafeBroadcastReceiver
    public void onReceiveMsg(Context context, Intent intent) {
        e.a().b(new c(context, intent));
    }
}
