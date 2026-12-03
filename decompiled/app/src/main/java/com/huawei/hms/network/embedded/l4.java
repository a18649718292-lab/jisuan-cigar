package com.huawei.hms.network.embedded;

import com.huawei.hms.network.inner.api.NetworkReceiver;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class l4 {
    public static final l4 b = new l4();
    public List<NetworkReceiver> a = new CopyOnWriteArrayList();

    public static l4 b() {
        return b;
    }

    public List<NetworkReceiver> a() {
        return this.a;
    }

    public void a(NetworkReceiver networkReceiver) {
        if (networkReceiver != null) {
            this.a.add(networkReceiver);
        }
    }

    public void b(NetworkReceiver networkReceiver) {
        if (networkReceiver != null) {
            this.a.remove(networkReceiver);
        }
    }
}
