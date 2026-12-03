package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.network.inner.api.DnsNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface o2 {
    public static final o2 DEFAULT = new a();

    public class a implements o2 {
        public DnsNetworkService a;

        @Override // com.huawei.hms.network.embedded.o2
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            if (TextUtils.isEmpty(str)) {
                throw new UnknownHostException("hostname == null");
            }
            if (this.a == null) {
                NetworkService service = NetworkKitInnerImpl.getInstance().getService("dns");
                if (!(service instanceof DnsNetworkService)) {
                    throw new IllegalStateException("DNS service not available");
                }
                this.a = (DnsNetworkService) service;
            }
            return this.a.lookup(str);
        }

        @Override // com.huawei.hms.network.embedded.o2
        public void setDnstime(int i) {
        }
    }

    List<InetAddress> lookup(String str) throws UnknownHostException;

    void setDnstime(int i);
}
