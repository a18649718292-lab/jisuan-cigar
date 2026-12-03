package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.CheckParamUtils;
import com.huawei.hms.network.base.util.HttpUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d3 {
    public String a;
    public URL b;
    public MalformedURLException c;
    public List<String> d = new ArrayList();

    public d3(String str) {
        a(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private d3 a(String str) {
        StringBuilder sb;
        int i;
        CheckParamUtils.checkNotNull(str, "url == null");
        if (!str.regionMatches(true, 0, "ws:", 0, 3)) {
            if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                sb = new StringBuilder("https:");
                i = 4;
            }
            if (HttpUtils.isHttpOrGrsUrl(str)) {
                throw new IllegalArgumentException("url not valid must be http://;https://;grs://");
            }
            this.a = str;
            if (HttpUtils.isHttpUrl(str)) {
                try {
                    this.b = new URL(str);
                } catch (MalformedURLException e) {
                    this.c = e;
                }
            }
            return this;
        }
        sb = new StringBuilder("http:");
        i = 3;
        sb.append(str.substring(i));
        str = sb.toString();
        if (HttpUtils.isHttpOrGrsUrl(str)) {
            throw new IllegalArgumentException("url not valid must be http://;https://;grs://");
        }
        this.a = str;
        if (HttpUtils.isHttpUrl(str)) {
            this.b = new URL(str);
        }
        return this;
    }

    public d3 addIp(String str) {
        this.d.add(str);
        return this;
    }

    public String getHost() {
        URL url = this.b;
        return url == null ? "" : url.getHost();
    }

    public List<String> getIps() {
        return this.d;
    }

    public int getPort() {
        URL url = this.b;
        if (url == null) {
            return -1;
        }
        return url.getPort();
    }

    public URL getURL() throws MalformedURLException {
        URL url = this.b;
        if (url != null) {
            return url;
        }
        throw this.c;
    }

    public String getUrl() {
        return this.a;
    }

    public d3 setIps(List<String> list) {
        this.d = list;
        return this;
    }

    public String toString() {
        return super.toString();
    }
}
