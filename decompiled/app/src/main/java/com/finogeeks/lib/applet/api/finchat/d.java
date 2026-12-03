package com.finogeeks.lib.applet.api.finchat;

import android.os.RemoteException;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.f;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.umeng.analytics.pro.bt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OperateWXData.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends BaseApi {
    private final Host a;

    /* JADX INFO: compiled from: OperateWXData.java */
    class a implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OperateWXData.java */
        class C0028a implements Function1<h, Object> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OperateWXData.java */
            class BinderC0029a extends f.a {

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.d$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: OperateWXData.java */
                class C0030a extends TypeToken<Map<String, Object>> {
                    C0030a(BinderC0029a binderC0029a) {
                    }
                }

                BinderC0029a() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void a(int i, String str) {
                    a.this.c.onFail();
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onCancel() {
                    a.this.c.onCancel();
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onSuccess(String str) {
                    Map map = (str == null || str.isEmpty()) ? null : (Map) new Gson().fromJson(str, new C0030a(this).getType());
                    if (map == null) {
                        map = new HashMap();
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("nickName", map.get("nickName"));
                        jSONObject2.put("avatarUrl", map.get("avatarUrl"));
                        jSONObject2.put("gender", "0");
                        jSONObject2.put("city", "");
                        jSONObject2.put("province", "");
                        jSONObject2.put(bt.O, "");
                        jSONObject2.put(bt.N, "zh-CN");
                        for (Object obj : map.keySet()) {
                            jSONObject2.put((String) obj, map.get(obj));
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("userInfo", jSONObject2);
                        jSONObject3.put(com.umeng.ccg.a.A, "");
                        jSONObject3.put("encryptedData", "");
                        jSONObject3.put("rawData", "");
                        jSONObject3.put("iv", "");
                        jSONObject.put("data", jSONObject3);
                        a.this.c.onSuccess(jSONObject);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        a.this.c.onFail();
                    }
                }
            }

            C0028a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object invoke(h hVar) {
                try {
                    hVar.b(new BinderC0029a());
                    return null;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    a.this.c.onFail();
                    return null;
                }
            }
        }

        a(AppletScopeManager appletScopeManager, ICallback iCallback, String str) {
            this.b = appletScopeManager;
            this.c = iCallback;
            this.d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool) {
            this.b.authResultCallback(AppletScopeBean.SCOPE_USERINFO, bool.booleanValue());
            if (bool.booleanValue()) {
                d.this.a.a("getUserInfo", new C0028a());
                return null;
            }
            CallbackHandlerKt.authDeny(this.c, this.d);
            return null;
        }
    }

    public d(Host host) {
        super(host.getL());
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"operateWXData"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) {
        try {
            if ("webapi_getuserinfo".equals(jSONObject.getJSONObject("data").getString("api_name"))) {
                AppletScopeManager appletScopeManager = new AppletScopeManager(getContext(), this.a.getAppId());
                ScopeRequest scopeRequest = new ScopeRequest();
                scopeRequest.addScope(AppletScopeBean.SCOPE_USERINFO);
                scopeRequest.setAlwaysRequest(true);
                appletScopeManager.requestScope(this.a, scopeRequest, new a(appletScopeManager, iCallback, str));
            }
        } catch (JSONException e) {
            FLog.e("OperateWXData", null, e);
            iCallback.onFail();
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        super.onCreate();
    }
}
