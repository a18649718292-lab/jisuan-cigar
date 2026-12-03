package com.finogeeks.lib.applet.api.finchat;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.f;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.p012rest.model.WechatLoginInfo;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.d1;
import com.google.android.gms.actions.SearchIntents;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShareAppMessageModule.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends BaseApi {
    private final Host a;

    /* JADX INFO: compiled from: ShareAppMessageModule.java */
    class a extends FinSimpleCallback<Bitmap> {
        final /* synthetic */ FinAppInfo a;
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ShareAppMessageModule.java */
        class C0031a implements Function1<Bitmap, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ShareAppMessageModule.java */
            class RunnableC0032a implements Runnable {
                final /* synthetic */ Bitmap b;

                RunnableC0032a(Bitmap bitmap) {
                    this.b = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Bitmap bitmap = this.b;
                    if (bitmap == null) {
                        a.this.c.onFail();
                    } else {
                        a aVar = a.this;
                        e.this.a(aVar.a, aVar.b, bitmap, aVar.c);
                    }
                }
            }

            C0031a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit invoke(Bitmap bitmap) {
                e.this.a.getL().runOnUiThread(new RunnableC0032a(bitmap));
                return null;
            }
        }

        /* JADX INFO: compiled from: ShareAppMessageModule.java */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c.onFail();
            }
        }

        a(FinAppInfo finAppInfo, JSONObject jSONObject, ICallback iCallback) {
            this.a = finAppInfo;
            this.b = jSONObject;
            this.c = iCallback;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap) {
            e.this.a(this.a, this.b, bitmap, this.c);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            if (!this.a.isGame()) {
                e.this.a.getL().runOnUiThread(new b());
                return;
            }
            GameManager gameManagerB = GameManager.r.b((FinAppHomeActivity) e.this.a.getL());
            if (gameManagerB != null) {
                gameManagerB.i().a(false, new C0031a());
            }
        }
    }

    /* JADX INFO: compiled from: ShareAppMessageModule.java */
    class b implements Function1<h, Object> {
        final /* synthetic */ FinAppInfo b;
        final /* synthetic */ JSONObject c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ Bitmap e;

        /* JADX INFO: compiled from: ShareAppMessageModule.java */
        class a extends f.a {
            a() {
            }

            private void b() {
                e.this.a.moveTaskToFront();
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                b();
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                b();
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                b bVar = b.this;
                e.this.a(bVar.b);
                b();
            }
        }

        b(FinAppInfo finAppInfo, JSONObject jSONObject, ICallback iCallback, Bitmap bitmap) {
            this.b = finAppInfo;
            this.c = jSONObject;
            this.d = iCallback;
            this.e = bitmap;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object invoke(h hVar) {
            String strL;
            String strN;
            try {
                JSONObject jSONObject = new JSONObject();
                try {
                    try {
                        jSONObject.put("appTitle", this.b.getAppTitle());
                        jSONObject.put("appAvatar", this.b.getAppAvatar());
                        jSONObject.put("appId", this.b.getAppId());
                        jSONObject.put("appDescription", this.b.getAppDescription());
                        jSONObject.put("appType", this.b.getAppType());
                        jSONObject.put("userId", this.b.getUserId());
                        jSONObject.put("cryptInfo", this.b.getCryptInfo());
                        jSONObject.put("params", this.c);
                        if (this.b.isGame()) {
                            strN = this.c.optString(SearchIntents.EXTRA_QUERY);
                            strL = this.c.optString("path");
                        } else {
                            String strOptString = this.c.optString("path");
                            strL = u.l(u.m(strOptString));
                            strN = u.n(strOptString);
                        }
                        String strEncode = URLEncoder.encode(strN, Charsets.UTF_8.name());
                        String string = e.this.a.getL().getString(R.string.fin_applet_router_url_scheme);
                        int i = this.b.getStartParams() != null ? this.b.getStartParams().shareDepth : 0;
                        jSONObject.put("appLink", string + "://applet/appid/" + u.g(this.b.getAppId()) + "?path=" + strL + "&query=" + strEncode + "&scene=1007&shareDepth=" + (i + 1));
                        JSONObject jSONObject2 = new JSONObject();
                        WechatLoginInfo wechatLoginInfo = this.b.getWechatLoginInfo();
                        if (wechatLoginInfo != null) {
                            jSONObject2.put("phoneUrl", wechatLoginInfo.getPhoneUrl());
                            jSONObject2.put("profileUrl", wechatLoginInfo.getProfileUrl());
                            jSONObject2.put("wechatOriginId", wechatLoginInfo.getWechatOriginId());
                        }
                        jSONObject.put("wechatLoginInfo", jSONObject2);
                        hVar.a(jSONObject.toString(), this.e, new a());
                        this.d.onSuccess(null);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        this.d.onFail();
                        return null;
                    }
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (RemoteException e3) {
                e3.printStackTrace();
                this.d.onFail();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ShareAppMessageModule.java */
    class c implements BitmapCallback {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ FinCallback b;

        c(e eVar, Bitmap bitmap, FinCallback finCallback) {
            this.a = bitmap;
            this.b = finCallback;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap bitmap) {
            this.b.onSuccess(bitmap);
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            Bitmap bitmap = this.a;
            if (bitmap == null) {
                this.b.onError(-1, "");
            } else {
                this.b.onSuccess(bitmap);
            }
        }
    }

    public e(Host host) {
        super(host.getL());
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"shareAppMessage"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) {
        if ("shareAppMessage".equals(str)) {
            a(str, jSONObject, iCallback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        super.onCreate();
    }

    private void a(String str, JSONObject jSONObject, ICallback iCallback) {
        FLog.d("ShareAppMessageModule", String.format("invoke event:%s", str));
        if (jSONObject != null && jSONObject.length() != 0) {
            if (jSONObject.optBoolean("isCheck")) {
                CallbackHandlerKt.cancelAsFail(iCallback);
                return;
            }
            FinAppInfo c2 = this.a.getC();
            String strOptString = jSONObject.optString("imageUrl");
            if (URLUtil.isNetworkUrl(strOptString)) {
                a(c2, jSONObject, null, iCallback);
                return;
            } else {
                a(strOptString, new a(c2, jSONObject, iCallback));
                return;
            }
        }
        iCallback.onFail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FinAppInfo finAppInfo, JSONObject jSONObject, Bitmap bitmap, ICallback iCallback) {
        this.a.a("shareAppMessage", new b(finAppInfo, jSONObject, iCallback, bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FinAppInfo finAppInfo) {
        CommonKt.getEventRecorder().b(u.g(finAppInfo.getAppId()), finAppInfo.getAppVersion(), finAppInfo.getSequence(), finAppInfo.isGrayVersion(), finAppInfo.getFrameworkVersion(), finAppInfo.getGroupId(), this.a.x().getApiServer(), System.currentTimeMillis(), finAppInfo.getFrom(), IEventRecorder.c.DEFAULT);
    }

    private void a(String str, FinCallback<Bitmap> finCallback) {
        Bitmap bitmapA = a(this.a.r());
        if (TextUtils.isEmpty(str)) {
            if (bitmapA == null) {
                finCallback.onError(-1, "");
                return;
            } else {
                finCallback.onSuccess(bitmapA);
                return;
            }
        }
        Context context = getContext();
        if (URLUtil.isNetworkUrl(str)) {
            ImageLoader.INSTANCE.get(context).load(str, new c(this, bitmapA, finCallback));
            return;
        }
        if (str.startsWith(FinFileResourceUtil.SCHEME)) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(AbsAppletDirProvider.convertFinFilePath(context, this.a.getAppConfig(), str));
            if (bitmapDecodeFile != null) {
                bitmapA = bitmapDecodeFile;
            }
            if (bitmapA == null) {
                finCallback.onError(-1, "");
                return;
            } else {
                finCallback.onSuccess(bitmapA);
                return;
            }
        }
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        if (com.finogeeks.lib.applet.m.a.a.a(this.a.getAppId())) {
            d1.c(this.a, str);
        }
        Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(this.a.getAppConfig().getMiniAppSourcePath(context) + str);
        if (bitmapDecodeFile2 != null) {
            bitmapA = bitmapDecodeFile2;
        }
        if (bitmapA == null) {
            finCallback.onError(-1, "");
        } else {
            finCallback.onSuccess(bitmapA);
        }
    }

    private Bitmap a(Page page) {
        if (page == null) {
            return null;
        }
        return page.a(false);
    }
}
