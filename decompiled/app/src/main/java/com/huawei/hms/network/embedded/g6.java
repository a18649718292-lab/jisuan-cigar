package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.restclient.hwhttp.ClientConfiguration;
import com.huawei.hms.network.httpclient.RequestBody;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.huawei.hms.network.restclient.Converter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g6<T> {
    public static final String a = "ParameterBuilder";

    public class a extends g6<Object> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, Object obj) throws IOException {
            if (obj == null) {
                Logger.w(g6.a, "ParameterBuilder.array.build failed, values == null");
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                g6.this.a(j6Var, Array.get(obj, i));
            }
        }
    }

    public class b extends g6<Iterable<T>> {
        public b() {
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                Logger.w(g6.a, "ParameterBuilder.iterable.build failed, values == null");
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                g6.this.a(j6Var, it.next());
            }
        }
    }

    public static final class c<T> extends g6<T> {
        public final Converter<T, RequestBody> b;

        public c(Converter<T, RequestBody> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, T t) throws IOException {
            if (t == null) {
                g6.b("Body parameter value must not be null.");
            }
            j6Var.a(this.b.convert(t));
        }
    }

    public static final class d extends g6<ClientConfiguration> {
        private String a(ClientConfiguration clientConfiguration) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(PolicyNetworkService.RequestConstants.CALL_TIMEOUT, clientConfiguration.getCallTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT, clientConfiguration.getConnectTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.CONCURRENT_CONNECT_DELAY, clientConfiguration.getConnectionAttemptDelay());
                jSONObject.put(PolicyNetworkService.RequestConstants.PING_INTERVAL, clientConfiguration.getPingInterval());
                jSONObject.put(PolicyNetworkService.RequestConstants.READ_TIMEOUT, clientConfiguration.getReadTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.WRITE_TIMEOUT, clientConfiguration.getWriteTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.RETRY_TIME, clientConfiguration.getRetryTimeOnConnectionFailure());
                return jSONObject.toString();
            } catch (JSONException unused) {
                Logger.w(g6.a, "JSONException error");
                return "";
            }
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, ClientConfiguration clientConfiguration) {
            j6Var.setNetworkParameters(a(clientConfiguration));
        }
    }

    public static final class e<T> extends g6<Map<String, T>> {
        public final Converter<T, String> b;

        public e(Converter<T, String> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, Map<String, T> map) throws IOException {
            if (map == null) {
                g6.b("Field map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    g6.b("Field map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    g6.b("Field map contained null value for key '" + key + "'.");
                }
                String strConvert = this.b.convert(value);
                if (strConvert == null) {
                    g6.b("Field map value '" + value + "' converted to null by " + this.b.getClass().getName() + " for key '" + key + "'.");
                }
                j6Var.a(key, strConvert);
            }
        }
    }

    public static final class f<T> extends g6<T> {
        public final String b;
        public final Converter<T, String> c;

        public f(String str, Converter<T, String> converter) {
            if (str == null) {
                g6.b("Field parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, @Nullable T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.c.convert(t)) == null) {
                return;
            }
            j6Var.a(this.b, strConvert);
        }
    }

    public static final class g<T> extends g6<T> {
        public final String b;
        public final Converter<T, String> c;

        public g(String str, Converter<T, String> converter) {
            if (str == null) {
                g6.b("Header parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.c.convert(t)) == null) {
                return;
            }
            j6Var.b(this.b, strConvert);
        }
    }

    public static final class h<T> extends g6<Map<String, T>> {
        public final Converter<T, String> b;

        public h(Converter<T, String> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, Map<String, T> map) throws IOException {
            if (map == null) {
                g6.b("Header map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    g6.b("Header map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    g6.b("Header map contained null value for key '" + key + "'.");
                }
                j6Var.b(key, this.b.convert(value));
            }
        }
    }

    public static final class i extends g6<String> {
        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, String str) {
            j6Var.setNetworkParameters(str);
        }
    }

    public static final class j<T> extends g6<T> {
        public final String b;
        public final Converter<T, String> c;

        public j(String str, Converter<T, String> converter) {
            if (str == null) {
                g6.b("Path parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, T t) throws IOException {
            if (t == null) {
                g6.b("Path parameter \"" + this.b + "\" value must not be null.");
            }
            j6Var.c(this.b, this.c.convert(t));
        }
    }

    public static final class k<T> extends g6<Map<String, T>> {
        public final Converter<T, String> b;
        public final boolean c;

        public k(Converter<T, String> converter) {
            this(converter, false);
        }

        public k(Converter<T, String> converter, boolean z) {
            this.b = converter;
            this.c = z;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, Map<String, T> map) throws IOException {
            if (map == null) {
                g6.b("Query map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    g6.b("Query map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    g6.b("Query map contained null value for key '" + key + "'.");
                }
                String strConvert = this.b.convert(value);
                if (strConvert == null) {
                    g6.b("Query map value '" + value + "' converted to null by " + this.b.getClass().getName() + " for key '" + key + "'.");
                }
                j6Var.a(key, strConvert, this.c);
            }
        }
    }

    public static final class l<T> extends g6<T> {
        public final String b;
        public final Converter<T, String> c;
        public final boolean d;

        public l(String str, Converter<T, String> converter) {
            this(str, converter, false);
        }

        public l(String str, Converter<T, String> converter, boolean z) {
            if (str == null) {
                g6.b("Query parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
            this.d = z;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.c.convert(t)) == null) {
                return;
            }
            j6Var.a(this.b, strConvert, this.d);
        }
    }

    public static final class m<T> extends g6<Map<String, T>> {
        public final Converter<T, String> b;

        public m(Converter<T, String> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, Map<String, T> map) throws IOException {
            if (map == null) {
                g6.b("Record map was null.");
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        g6.b("Record map contained null key.");
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        g6.b("Record map contained null value for key '" + key + "'.");
                    }
                    String strConvert = this.b.convert(value);
                    if (strConvert == null) {
                        g6.b("Record map value '" + value + "' converted to null by " + this.b.getClass().getName() + " for key '" + key + "'.");
                    }
                    jSONObject.put(key, strConvert);
                }
                jSONObject2.put(PolicyNetworkService.RequestConstants.METRICS_DATA, jSONObject);
                j6Var.setMetricsData(jSONObject2.toString());
            } catch (JSONException unused) {
                Logger.e(g6.a, "parse MetricsData has occurred a JSONException");
            }
        }
    }

    public static final class n extends g6<Object> {
        @Override // com.huawei.hms.network.embedded.g6
        public void a(j6 j6Var, Object obj) {
            if (obj == null) {
                g6.b("@Url parameter is null.");
            }
            if (obj instanceof String) {
                j6Var.a((String) obj);
            } else {
                g6.b("@Url parameter must be String.");
            }
        }
    }

    public static void b(String str) {
        throw new IllegalArgumentException(str);
    }

    public final g6<Object> a() {
        return new a();
    }

    public abstract void a(j6 j6Var, T t) throws IOException;

    public final g6<Iterable<T>> b() {
        return new b();
    }
}
