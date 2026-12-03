package com.finogeeks.lib.applet.api.userprofile;

import android.content.Context;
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
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e0.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: UserProfileModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/api/userprofile/UserProfileModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getUserProfile", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class UserProfileModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e0.a$a */
    /* JADX INFO: compiled from: UserProfileModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e0.a$b */
    /* JADX INFO: compiled from: UserProfileModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e0.a$b$a */
        /* JADX INFO: compiled from: UserProfileModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<h, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e0.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserProfileModule.kt */
            public static final class BinderC0017a extends f.a {
                BinderC0017a() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void a(int i, String str) {
                    if (str == null || str.length() == 0) {
                        b bVar = b.this;
                        bVar.c.onFail(CallbackHandlerKt.apiFail(bVar.d));
                    } else {
                        b bVar2 = b.this;
                        bVar2.c.onFail(CallbackHandlerKt.apiFail(bVar2.d, str));
                    }
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onCancel() {
                }

                @Override // com.finogeeks.lib.applet.ipc.f
                public void onSuccess(String str) {
                    if (str != null) {
                        b.this.c.onSuccess(new JSONObject(str));
                    } else {
                        b bVar = b.this;
                        bVar.c.onFail(CallbackHandlerKt.apiFail(bVar.d));
                    }
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e0.a$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserProfileModule.kt */
            public static final class C0018b implements ExclusionStrategy {
                C0018b() {
                }

                @Override // com.google.gson.ExclusionStrategy
                public boolean shouldSkipClass(Class<?> clazz) {
                    Intrinsics.checkParameterIsNotNull(clazz, "clazz");
                    return false;
                }

                @Override // com.google.gson.ExclusionStrategy
                public boolean shouldSkipField(FieldAttributes f) {
                    Intrinsics.checkParameterIsNotNull(f, "f");
                    return Intrinsics.areEqual(f.getName(), "appJson") || Intrinsics.areEqual(f.getName(), "packages") || Intrinsics.areEqual(f.getName(), "info");
                }
            }

            a() {
                super(1);
            }

            public final void a(h receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                String json = new GsonBuilder().setExclusionStrategies(new C0018b()).create().toJson(UserProfileModule.this.a.getC());
                FLog.i$default("InnerApi", "AIDL-getUserProfile-appId:" + UserProfileModule.this.a.getAppId() + ", finAppInfoJson.length:" + json.length(), null, 4, null);
                receiver.b(UserProfileModule.this.a.getAppId(), json, new BinderC0017a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
                a(hVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ICallback iCallback, String str) {
            super(1);
            this.c = iCallback;
            this.d = str;
        }

        public final void a(boolean z) {
            if (!z) {
                CallbackHandlerKt.authDeny(this.c, this.d);
                return;
            }
            String getUserProfileHandlerClass = UserProfileModule.this.a.getFinAppConfig().getGetUserProfileHandlerClass();
            if (getUserProfileHandlerClass == null || getUserProfileHandlerClass.length() == 0) {
                CallbackHandlerKt.apiUnimplemented(this.c, this.d);
            } else {
                UserProfileModule.this.a.a("getUserProfile", new a());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"getUserProfile"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (event.hashCode() == -1251560920 && event.equals("getUserProfile")) {
            a(event, callback);
        }
    }

    private final void a(String str, ICallback iCallback) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, this.a.getAppId());
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_USERINFO);
        scopeRequest.setAlwaysRequest(true);
        appletScopeManager.requestScope(this.a, scopeRequest, new b(iCallback, str));
    }
}
