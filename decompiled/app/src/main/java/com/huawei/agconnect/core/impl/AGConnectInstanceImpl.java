package com.huawei.agconnect.core.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.impl.AGConnectOptionsImpl;
import com.huawei.agconnect.config.impl.Utils;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import com.huawei.agconnect.core.service.auth.OnTokenListener;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AGConnectInstanceImpl extends AGConnectInstance {
    private static List<Service> d;
    private static final Map<String, AGConnectInstance> e = new HashMap();
    private static String f;
    private final AGConnectOptions a;
    private final ServiceRepository b;
    private final ServiceRepository c;

    public AGConnectInstanceImpl(AGConnectOptions aGConnectOptions) {
        Log.d("AGC_Instance", "AGConnectInstanceImpl init");
        this.a = aGConnectOptions;
        if (d == null) {
            Log.e("AGC_Instance", "please call `initialize()` first");
        }
        this.b = new ServiceRepository(d, aGConnectOptions.getContext());
        ServiceRepository serviceRepository = new ServiceRepository(null, aGConnectOptions.getContext());
        this.c = serviceRepository;
        if (aGConnectOptions instanceof AGConnectOptionsImpl) {
            serviceRepository.a(((AGConnectOptionsImpl) aGConnectOptions).b(), aGConnectOptions.getContext());
        }
        Log.d("AGC_Instance", "AGConnectInstanceImpl init end");
    }

    private static synchronized AGConnectInstance a(AGConnectOptions aGConnectOptions, boolean z) {
        AGConnectInstance aGConnectInstanceImpl;
        Map<String, AGConnectInstance> map = e;
        aGConnectInstanceImpl = map.get(aGConnectOptions.getIdentifier());
        if (aGConnectInstanceImpl == null || z) {
            aGConnectInstanceImpl = new AGConnectInstanceImpl(aGConnectOptions);
            map.put(aGConnectOptions.getIdentifier(), aGConnectInstanceImpl);
        }
        return aGConnectInstanceImpl;
    }

    private static void a() {
        JsonProcessingFactory.registerProcessor("/agcgw/url", new JsonProcessingFactory.JsonProcessor() { // from class: com.huawei.agconnect.core.impl.AGConnectInstanceImpl.1
            @Override // com.huawei.agconnect.JsonProcessingFactory.JsonProcessor
            public String processOption(AGConnectOptions aGConnectOptions) {
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.CHINA)) {
                    return aGConnectOptions.getString("/agcgw_all/CN");
                }
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.RUSSIA)) {
                    return aGConnectOptions.getString("/agcgw_all/RU");
                }
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.GERMANY)) {
                    return aGConnectOptions.getString("/agcgw_all/DE");
                }
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.SINGAPORE)) {
                    return aGConnectOptions.getString("/agcgw_all/SG");
                }
                Log.e("AGC_Instance", "region is error, please check region");
                return null;
            }
        });
        JsonProcessingFactory.registerProcessor("/agcgw/backurl", new JsonProcessingFactory.JsonProcessor() { // from class: com.huawei.agconnect.core.impl.AGConnectInstanceImpl.2
            @Override // com.huawei.agconnect.JsonProcessingFactory.JsonProcessor
            public String processOption(AGConnectOptions aGConnectOptions) {
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.CHINA)) {
                    return aGConnectOptions.getString("/agcgw_all/CN_back");
                }
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.RUSSIA)) {
                    return aGConnectOptions.getString("/agcgw_all/RU_back");
                }
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.GERMANY)) {
                    return aGConnectOptions.getString("/agcgw_all/DE_back");
                }
                if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.SINGAPORE)) {
                    return aGConnectOptions.getString("/agcgw_all/SG_back");
                }
                Log.e("AGC_Instance", "region is error, please check region");
                return null;
            }
        });
    }

    private static synchronized void a(Context context, AGConnectOptions aGConnectOptions) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            Log.w("AGC_Instance", "context.getApplicationContext null");
        } else {
            context = applicationContext;
        }
        a();
        if (d == null) {
            d = new ServiceRegistrarParser(context).c();
        }
        a(aGConnectOptions, true);
        f = aGConnectOptions.getIdentifier();
        Log.i("AGC_Instance", "initFinish callback start");
        AGCInitFinishManagerImpl.a();
        Log.i("AGC_Instance", "AGC SDK initialize end");
    }

    private static void a(Context context, AGConnectOptionsBuilder aGConnectOptionsBuilder) {
        AGConnectServicesConfig aGConnectServicesConfigFromContext = AGConnectServicesConfig.fromContext(context);
        if (aGConnectOptionsBuilder.getInputStream() != null) {
            try {
                String string = Utils.toString(aGConnectOptionsBuilder.getInputStream(), "UTF-8");
                aGConnectOptionsBuilder.getInputStream().reset();
                aGConnectServicesConfigFromContext.overlayWith(new ByteArrayInputStream(string.getBytes(Charset.forName("UTF-8"))));
            } catch (IOException unused) {
                Log.e("AGC_Instance", "input stream set to AGConnectServicesConfig fail");
            }
        }
        for (Map.Entry<String, String> entry : aGConnectOptionsBuilder.getCustomConfigMap().entrySet()) {
            aGConnectServicesConfigFromContext.setParam(entry.getKey(), entry.getValue());
        }
        if (aGConnectOptionsBuilder.getRoutePolicy() != AGCRoutePolicy.UNKNOWN) {
            aGConnectServicesConfigFromContext.setRoutePolicy(aGConnectOptionsBuilder.getRoutePolicy());
        }
    }

    public static AGConnectInstance buildInstance(AGConnectOptions aGConnectOptions) {
        return a(aGConnectOptions, false);
    }

    public static AGConnectInstance getInstance() {
        String str = f;
        if (str == null) {
            str = Utils.DEFAULT_NAME;
        }
        return getInstance(str);
    }

    public static synchronized AGConnectInstance getInstance(String str) {
        AGConnectInstance aGConnectInstance;
        aGConnectInstance = e.get(str);
        if (aGConnectInstance == null) {
            if (Utils.DEFAULT_NAME.equals(str)) {
                Log.w("AGC_Instance", "please call `initialize()` first");
            } else {
                Log.w("AGC_Instance", "not find instance for : " + str);
            }
        }
        return aGConnectInstance;
    }

    public static synchronized void initialize(Context context) {
        Log.w("AGC_Instance", "agc sdk initialize");
        if (e.size() > 0) {
            Log.w("AGC_Instance", "Repeated invoking initialize");
        } else {
            a(context, AGConnectServicesConfig.fromContext(context));
        }
    }

    public static synchronized void initialize(Context context, AGConnectOptionsBuilder aGConnectOptionsBuilder) {
        a(context, aGConnectOptionsBuilder);
        a(context, aGConnectOptionsBuilder.build(context));
    }

    public void a(final CustomAuthProvider customAuthProvider) {
        this.c.a(Collections.singletonList(Service.builder((Class<?>) AuthProvider.class, new AuthProvider() { // from class: com.huawei.agconnect.core.impl.AGConnectInstanceImpl.4
            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public void addTokenListener(OnTokenListener onTokenListener) {
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public Task<Token> getTokens() {
                return customAuthProvider.getTokens(false);
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public Task<Token> getTokens(boolean z) {
                return customAuthProvider.getTokens(z);
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public String getUid() {
                return "";
            }

            @Override // com.huawei.agconnect.core.service.auth.AuthProvider
            public void removeTokenListener(OnTokenListener onTokenListener) {
            }
        }).build()), this.a.getContext());
    }

    public void a(final CustomCredentialsProvider customCredentialsProvider) {
        this.c.a(Collections.singletonList(Service.builder((Class<?>) CredentialsProvider.class, new CredentialsProvider() { // from class: com.huawei.agconnect.core.impl.AGConnectInstanceImpl.3
            @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
            public Task<Token> getTokens() {
                return customCredentialsProvider.getTokens(false);
            }

            @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
            public Task<Token> getTokens(boolean z) {
                return customCredentialsProvider.getTokens(z);
            }
        }).build()), this.a.getContext());
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public String getIdentifier() {
        return this.a.getIdentifier();
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public AGConnectOptions getOptions() {
        return this.a;
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public <T> T getService(Class<? super T> cls) {
        T t = (T) this.c.a(this, cls);
        return t != null ? t : (T) this.b.a(this, cls);
    }
}
