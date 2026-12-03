package com.finogeeks.lib.applet.api.finchat;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.f;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuHelper;
import com.finogeeks.lib.applet.p009page.view.moremenu.e;
import com.finogeeks.lib.applet.p012rest.model.WechatLoginInfo;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletHandler;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MoreMenuModule.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends BaseApi {
    private final Activity a;
    private final Host b;

    /* JADX INFO: compiled from: MoreMenuModule.java */
    class a implements FinCallback<Bitmap> {
        final /* synthetic */ FinAppInfo a;
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ Function5 d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreMenuModule.java */
        class RunnableC0026a implements Runnable {
            final /* synthetic */ Bitmap b;

            RunnableC0026a(Bitmap bitmap) {
                this.b = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                c.this.a(aVar.a, aVar.b, this.b, aVar.c, aVar.d);
            }
        }

        /* JADX INFO: compiled from: MoreMenuModule.java */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c.onFail();
            }
        }

        a(FinAppInfo finAppInfo, JSONObject jSONObject, ICallback iCallback, Function5 function5) {
            this.a = finAppInfo;
            this.b = jSONObject;
            this.c = iCallback;
            this.d = function5;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap) {
            c.this.a.runOnUiThread(new RunnableC0026a(bitmap));
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            c.this.a.runOnUiThread(new b());
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
        }
    }

    /* JADX INFO: compiled from: MoreMenuModule.java */
    class b implements IAppletHandler.IAppletCallback {
        b(c cVar) {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onCancel() {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onFailure() {
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onSuccess(JSONObject jSONObject) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MoreMenuModule.java */
    class C0027c implements Function1<h, Object> {
        final /* synthetic */ Function5 b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ JSONObject g;
        final /* synthetic */ Bitmap h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.m.c$c$a */
        /* JADX INFO: compiled from: MoreMenuModule.java */
        class a extends f.a {
            a() {
            }

            private void b() {
                c.this.b.moveTaskToFront();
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
                b();
            }
        }

        C0027c(Function5 function5, ICallback iCallback, String str, String str2, String str3, JSONObject jSONObject, Bitmap bitmap) {
            this.b = function5;
            this.c = iCallback;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = jSONObject;
            this.h = bitmap;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object invoke(h hVar) {
            try {
                if (this.b == null) {
                    hVar.a(this.d, this.e, this.f, this.g.toString(), this.h, new a());
                    this.c.onSuccess(null);
                    return null;
                }
                this.c.onSuccess(null);
                this.b.invoke(this.d, this.e, this.f, this.g.toString(), this.h);
                c.this.b.moveTaskToFront();
                return null;
            } catch (RemoteException e) {
                e.printStackTrace();
                this.c.onFail();
            }
        }
    }

    /* JADX INFO: compiled from: MoreMenuModule.java */
    class d implements BitmapCallback {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ FinCallback b;

        d(c cVar, Bitmap bitmap, FinCallback finCallback) {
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

    public c(Host host) {
        super(host.getL());
        this.a = host.getL();
        this.b = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"menuButtonList"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) {
        if ("menuButtonList".equals(str)) {
            a(str, jSONObject, iCallback);
        }
    }

    private void a(String str, JSONObject jSONObject, ICallback iCallback) {
        Function5<String, String, String, String, Bitmap, Unit> function5;
        FLog.d("MoreMenuModule", String.format("invoke event:%s", str));
        if (jSONObject != null && jSONObject.length() != 0) {
            FinAppInfo c = this.b.getC();
            String strOptString = jSONObject.optString(MoreMenuHelper.KET_MINI_PROGRAM_TYPE_MENU_DATA_CALLBACK_ID);
            if (strOptString.isEmpty()) {
                function5 = null;
            } else {
                jSONObject.remove(MoreMenuHelper.KET_MINI_PROGRAM_TYPE_MENU_DATA_CALLBACK_ID);
                function5 = e.a().get(strOptString);
                e.a().remove(strOptString);
            }
            Function5<String, String, String, String, Bitmap, Unit> function6 = function5;
            String strOptString2 = jSONObject.optString("imageUrl");
            if (URLUtil.isNetworkUrl(strOptString2)) {
                a(c, jSONObject, null, iCallback, function6);
                return;
            } else {
                a(strOptString2, new a(c, jSONObject, iCallback, function6));
                return;
            }
        }
        iCallback.onFail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FinAppInfo finAppInfo, JSONObject jSONObject, Bitmap bitmap, ICallback iCallback, Function5<String, String, String, String, Bitmap, Unit> function5) {
        String appId = finAppInfo.getAppId();
        String strOptString = jSONObject.optString("menuId");
        String strOptString2 = jSONObject.optString("path");
        JSONObject jSONObjectA = a(finAppInfo, jSONObject);
        if (jSONObjectA == null) {
            iCallback.onFail();
            return;
        }
        CapsuleHandler capsuleHandler = FinAppProcessClient.INSTANCE.getCapsuleHandler();
        boolean zA = o.a.a(capsuleHandler, "getRegisteredMoreMenuItems");
        if (capsuleHandler != null && zA) {
            capsuleHandler.onRegisteredMoreMenuItemClicked(this.b.getL(), appId, strOptString2, strOptString, jSONObjectA.toString(), bitmap, new b(this));
        } else {
            this.b.a("onRegisteredMoreMenuItemClicked", new C0027c(function5, iCallback, appId, strOptString2, strOptString, jSONObjectA, bitmap));
        }
    }

    private JSONObject a(FinAppInfo finAppInfo, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("appTitle", finAppInfo.getAppTitle());
            jSONObject2.put("appAvatar", finAppInfo.getAppAvatar());
            jSONObject2.put("appId", finAppInfo.getAppId());
            jSONObject2.put("appType", finAppInfo.getAppType());
            jSONObject2.put("userId", finAppInfo.getUserId());
            jSONObject2.put("cryptInfo", finAppInfo.getCryptInfo());
            jSONObject2.put("params", jSONObject);
            JSONObject jSONObject3 = new JSONObject();
            if (finAppInfo.getWechatLoginInfo() != null) {
                WechatLoginInfo wechatLoginInfo = finAppInfo.getWechatLoginInfo();
                jSONObject3.put("phoneUrl", wechatLoginInfo.getPhoneUrl());
                jSONObject3.put("profileUrl", wechatLoginInfo.getProfileUrl());
                jSONObject3.put("wechatOriginId", wechatLoginInfo.getWechatOriginId());
            }
            jSONObject2.put("wechatLoginInfo", jSONObject3);
            return jSONObject2;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void a(String str, FinCallback<Bitmap> finCallback) {
        Bitmap bitmapA = a(this.b.r());
        if (TextUtils.isEmpty(str)) {
            if (bitmapA == null) {
                finCallback.onError(-1, "");
                return;
            } else {
                finCallback.onSuccess(bitmapA);
                return;
            }
        }
        if (URLUtil.isNetworkUrl(str)) {
            ImageLoader.INSTANCE.get(this.a).load(str, new d(this, bitmapA, finCallback));
            return;
        }
        if (str.startsWith(FinFileResourceUtil.SCHEME)) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(AbsAppletDirProvider.convertFinFilePath(this.a, this.b.getAppConfig(), str));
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
        if (com.finogeeks.lib.applet.m.a.a.a(this.b.getAppId())) {
            d1.c(this.b, str);
        }
        Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(this.b.getAppConfig().getMiniAppSourcePath(this.a) + str);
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
