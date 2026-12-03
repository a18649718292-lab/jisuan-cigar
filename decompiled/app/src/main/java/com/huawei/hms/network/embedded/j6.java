package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.common.FormBody;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.base.common.RequestBodyProviders;
import com.huawei.hms.network.base.util.HttpUtils;
import com.huawei.hms.network.httpclient.HttpClient;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestBody;
import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.httpclient.config.NetworkConfig;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.umeng.analytics.pro.dn;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public final class j6 {
    public static final String l = "RequestBuilder";
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public static final char[] n = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] o = {'\t', '\n', '\f', '\r'};
    public static final String p = " \"'<>#&=";
    public static final String q = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    public static Method r;
    public final Request.Builder a;
    public String b;
    public String c;
    public d3 d;
    public String e;
    public Map<String, List<String>> f;
    public boolean g;

    @Nullable
    public FormBody.Builder h;

    @Nullable
    public RequestBody i;
    public boolean j;
    public NetworkConfig k = new NetworkConfig(null);

    public static class a extends RequestBody {
        public final RequestBody a;
        public final String b;

        public a(RequestBody requestBody, String str) {
            this.a = requestBody;
            this.b = str;
        }

        @Override // com.huawei.hms.network.httpclient.RequestBody
        public long contentLength() throws IOException {
            return this.a.contentLength();
        }

        @Override // com.huawei.hms.network.httpclient.RequestBody
        public String contentType() {
            return this.b;
        }

        @Override // com.huawei.hms.network.httpclient.RequestBody
        public void writeTo(OutputStream outputStream) throws IOException {
            this.a.writeTo(outputStream);
        }
    }

    public j6(Submit.Factory factory, String str, d3 d3Var, @Nullable String str2, @Nullable Headers headers, @Nullable String str3, boolean z, boolean z2, boolean z3) {
        this.c = str;
        this.d = d3Var;
        this.e = str2;
        this.b = str3;
        this.g = z;
        this.j = z3;
        this.a = factory instanceof HttpClient ? ((HttpClient) factory).newRequest() : new c1.b();
        if (headers != null) {
            for (int i = 0; i < headers.size(); i++) {
                this.a.addHeader(headers.name(i), headers.value(i));
            }
        }
        if (z2) {
            this.h = new FormBody.Builder();
        }
    }

    private String a(String str, int i, int i2, String str2, boolean z) throws EOFException {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (a(iCodePointAt, str2, z) || iCodePointAt == 43) {
                bb bbVar = new bb();
                bbVar.a(str, i, iCharCount);
                a(bbVar, str, iCharCount, i2, str2, z);
                return bbVar.o();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }

    private void a(bb bbVar, String str, int i, int i2, String str2, boolean z) throws EOFException {
        bb bbVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || !a(iCodePointAt)) {
                if (iCodePointAt == 43) {
                    bbVar.a(z ? "+" : "%2B");
                } else if (a(iCodePointAt, str2, z)) {
                    if (bbVar2 == null) {
                        bbVar2 = new bb();
                    }
                    bbVar2.c(iCodePointAt);
                    while (!bbVar2.i()) {
                        byte b = bbVar2.readByte();
                        int i3 = b & UByte.MAX_VALUE;
                        bbVar.writeByte(37);
                        char[] cArr = n;
                        bbVar.writeByte((int) cArr[(i3 >> 4) & 15]);
                        bbVar.writeByte((int) cArr[b & dn.m]);
                    }
                } else {
                    bbVar.c(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    private boolean a(int i) {
        for (char c : o) {
            if (i == c) {
                return true;
            }
        }
        return false;
    }

    private boolean a(int i, String str, boolean z) {
        if (i < 32 || i == 127 || i >= 128 || str.indexOf(i) != -1) {
            return true;
        }
        return i == 37 && !z;
    }

    private String b() {
        StringBuilder sb = new StringBuilder();
        Map<String, List<String>> map = this.f;
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, List<String>>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, List<String>> next = it.next();
                List<String> value = next.getValue();
                for (int i = 0; i < value.size(); i++) {
                    sb.append(next.getKey());
                    sb.append("=");
                    sb.append(value.get(i));
                    if (i != value.size() - 1) {
                        sb.append(ContainerUtils.FIELD_DELIMITER);
                    }
                }
                if (it.hasNext()) {
                    sb.append(ContainerUtils.FIELD_DELIMITER);
                }
            }
        }
        return sb.toString();
    }

    private String b(String str, String str2, boolean z) {
        try {
            return a(str, 0, str.length(), str2, z);
        } catch (EOFException e) {
            Logger.w(l, "EOFException queryParamEncode err", e);
            return str;
        }
    }

    public Request a() throws IOException {
        RequestBody aVar = this.i;
        if (aVar == null) {
            FormBody.Builder builder = this.h;
            if (builder != null) {
                aVar = builder.build();
            } else if (hasBody()) {
                aVar = RequestBodyProviders.create((String) null, new byte[0]);
            }
        }
        String str = this.b;
        if (str != null) {
            if (aVar != null) {
                aVar = new a(aVar, str);
            } else {
                this.a.addHeader(x0.KEY_CONTENT_TYPE, str);
            }
        }
        this.a.url(getRequestUrl().getUrl()).method(this.c).requestBody(aVar);
        if (this.j) {
            this.k.setValue(PolicyNetworkService.RequestConstants.CONNECT_EMPTY_BODY, true);
        }
        this.a.options(this.k.toString());
        return this.a.build();
    }

    public void a(RequestBody requestBody) {
        this.i = requestBody;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(String str, String str2) {
        FormBody.Builder builder = this.h;
        if (builder != null) {
            builder.add(str, str2);
        }
    }

    public void a(String str, String str2, boolean z) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        String str3 = z ? " \"'<>#&=" : " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
        String strB = b(str, str3, z);
        String strB2 = str2 != null ? b(str2, str3, z) : null;
        if (this.f.containsKey(strB)) {
            this.f.get(strB).add(strB2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strB2);
        this.f.put(strB, arrayList);
    }

    public void b(String str, String str2) {
        if (x0.KEY_CONTENT_TYPE.equalsIgnoreCase(str)) {
            this.b = str2;
        } else {
            this.a.addHeader(str, str2);
        }
    }

    public void c(String str, String str2) {
        String str3 = this.e;
        if (str3 == null) {
            throw new AssertionError();
        }
        String strReplace = str3.replace("{" + str + "}", str2);
        if (!m.matcher(strReplace).matches()) {
            this.e = strReplace;
        } else {
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
    }

    public String getMethod() {
        return this.c;
    }

    public String getRelativeUrl() {
        return this.e;
    }

    public d3 getRequestUrl() throws IOException {
        StringBuilder sb = new StringBuilder();
        if (!HttpUtils.isHttpOrGrsUrl(this.e)) {
            d3 d3Var = this.d;
            if (d3Var == null) {
                throw new IOException("baseUrl == null", new NullPointerException("baseUrl == null"));
            }
            sb.append(d3Var.getUrl());
        }
        sb.append(this.e);
        String strB = b();
        if (!strB.isEmpty()) {
            String str = "?";
            int iLastIndexOf = sb.lastIndexOf("?");
            int length = sb.length();
            if (iLastIndexOf < 0) {
                sb.append(str);
            } else if (iLastIndexOf != length - 1) {
                str = ContainerUtils.FIELD_DELIMITER;
                sb.append(str);
            }
            sb.append(strB);
        }
        return new d3(sb.toString());
    }

    public boolean hasBody() {
        return this.g;
    }

    public void setMetricsData(String str) {
        this.k.setOption(str);
    }

    public void setNetworkParameters(String str) {
        this.k.setOption(str);
    }
}
