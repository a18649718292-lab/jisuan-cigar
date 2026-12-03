package com.finogeeks.lib.applet.api.p003q;

import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.f.c.f;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.m0;
import com.finogeeks.lib.applet.utils.x;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ImageInfoModule.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends BaseApi {
    private final String a;
    private final Host b;

    /* JADX INFO: compiled from: ImageInfoModule.java */
    class a implements f {
        final /* synthetic */ ICallback a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageInfoModule.java */
        class RunnableC0036a implements Runnable {
            RunnableC0036a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                aVar.a.onFail(CallbackHandlerKt.apiFail(aVar.b, "image error!"));
            }
        }

        /* JADX INFO: compiled from: ImageInfoModule.java */
        class b implements Runnable {
            final /* synthetic */ File b;
            final /* synthetic */ String c;

            b(File file, String str) {
                this.b = file;
                this.c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.exists()) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(this.c, options);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("width", options.outWidth);
                        jSONObject.put("height", options.outHeight);
                        jSONObject.put("path", FinFileResourceUtil.SCHEME + this.b.getName());
                        jSONObject.put("orientation", c.this.a(this.c));
                        jSONObject.put("type", c.this.b(options.outMimeType));
                        a.this.a.onSuccess(jSONObject);
                        return;
                    } catch (JSONException unused) {
                        FLog.e("ImageInfoModule", "getImageInfo assemble result exception!");
                    }
                }
                a aVar = a.this;
                aVar.a.onFail(CallbackHandlerKt.apiFail(aVar.b, "image error!"));
            }
        }

        a(ICallback iCallback, String str, String str2) {
            this.a = iCallback;
            this.b = str;
            this.c = str2;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(e eVar, IOException iOException) {
            ((BaseApi) c.this).handler.post(new RunnableC0036a());
        }

        /* JADX WARN: Code duplicated, block: B:31:0x008e A[Catch: all -> 0x00ae, TRY_LEAVE, TryCatch #5 {all -> 0x00ae, blocks: (B:14:0x005e, B:15:0x0060, B:17:0x0066, B:18:0x006a, B:29:0x0088, B:31:0x008e), top: B:44:0x005e }] */
        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(e eVar, c0 c0Var) throws Throwable {
            InputStream inputStreamA;
            FileOutputStream fileOutputStream;
            InputStream inputStream;
            Throwable th;
            File file;
            if (!c0Var.s()) {
                this.a.onFail(CallbackHandlerKt.apiFail(this.b, "image error!"));
                return;
            }
            File file2 = null;
            Closeable closeable = null;
            try {
                try {
                    file = new File(c.this.a, "tmp_" + b0.a(this.c) + m0.b(c0Var));
                    try {
                        if (!file.getParentFile().exists()) {
                            file.getParentFile().mkdirs();
                        }
                        inputStreamA = c0Var.a().a();
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                try {
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int i = inputStreamA.read(bArr);
                                        if (i < 0) {
                                            break;
                                        } else {
                                            fileOutputStream.write(bArr, 0, i);
                                        }
                                    }
                                    fileOutputStream.flush();
                                    x.a(inputStreamA, fileOutputStream);
                                } catch (IOException unused) {
                                    file2 = file;
                                    if (file2.exists()) {
                                        file2.delete();
                                    }
                                    x.a(inputStreamA, fileOutputStream);
                                    file = file2;
                                }
                            } catch (Throwable th2) {
                                closeable = fileOutputStream;
                                th = th2;
                                x.a(inputStreamA, closeable);
                                throw th;
                            }
                        } catch (IOException unused2) {
                            fileOutputStream = null;
                            file2 = file;
                            if (file2.exists()) {
                                file2.delete();
                            }
                            x.a(inputStreamA, fileOutputStream);
                            file = file2;
                            ((BaseApi) c.this).handler.post(new b(file, file.getAbsolutePath()));
                        } catch (Throwable th3) {
                            inputStream = inputStreamA;
                            th = th3;
                            InputStream inputStream2 = inputStream;
                            th = th;
                            inputStreamA = inputStream2;
                            x.a(inputStreamA, closeable);
                            throw th;
                        }
                    } catch (IOException unused3) {
                        inputStreamA = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                }
            } catch (IOException unused4) {
                inputStreamA = null;
                fileOutputStream = null;
            }
            ((BaseApi) c.this).handler.post(new b(file, file.getAbsolutePath()));
        }
    }

    public c(Host host) {
        super(host.getL());
        this.b = host;
        this.a = AppletTempDirProvider.createByAppConfig(host.getL(), host.getAppConfig()).getDirForWrite().getAbsolutePath();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"getImageInfo"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("src");
        if (TextUtils.isEmpty(strOptString)) {
            iCallback.onFail();
            return;
        }
        if (URLUtil.isNetworkUrl(strOptString)) {
            a(strOptString, iCallback, str);
            return;
        }
        AppConfig appConfig = this.b.getAppConfig();
        if (strOptString.startsWith(FinFileResourceUtil.SCHEME)) {
            String strConvertFinFilePath = AbsAppletDirProvider.convertFinFilePath(getContext(), appConfig, strOptString);
            if (!new File(strConvertFinFilePath).exists()) {
                try {
                    iCallback.onFail(new JSONObject().put("errMsg", "getImageInfo:fail file not found"));
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(strConvertFinFilePath, options);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("width", options.outWidth);
                jSONObject2.put("height", options.outHeight);
                jSONObject2.put("path", strOptString);
                jSONObject2.put("orientation", a(strConvertFinFilePath));
                jSONObject2.put("type", b(options.outMimeType));
                iCallback.onSuccess(jSONObject2);
                return;
            } catch (JSONException unused) {
                FLog.e("ImageInfoModule", "getImageInfo assemble result exception!");
                iCallback.onFail();
                return;
            }
        }
        File miniAppResourcePath = appConfig.getMiniAppResourcePath(getContext(), strOptString);
        if (!miniAppResourcePath.exists()) {
            miniAppResourcePath = new File(strOptString);
        }
        if (!miniAppResourcePath.exists() && com.finogeeks.lib.applet.m.a.a.a(this.b.getAppId())) {
            miniAppResourcePath = d1.c(this.b, miniAppResourcePath.getAbsolutePath());
        }
        if (!miniAppResourcePath.exists()) {
            try {
                iCallback.onFail(new JSONObject().put("errMsg", "getImageInfo:fail file not found"));
                return;
            } catch (JSONException e2) {
                e2.printStackTrace();
                return;
            }
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(miniAppResourcePath.getAbsolutePath(), options2);
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("width", options2.outWidth);
            jSONObject3.put("height", options2.outHeight);
            jSONObject3.put("path", strOptString);
            jSONObject3.put("orientation", a(strOptString));
            jSONObject3.put("type", b(options2.outMimeType));
            iCallback.onSuccess(jSONObject3);
        } catch (JSONException unused2) {
            FLog.e("ImageInfoModule", "getImageInfo assemble result exception!");
            iCallback.onFail();
        }
    }

    private void a(String str, ICallback iCallback, String str2) {
        a0.a aVarB = new a0.a().b(str);
        try {
            String strA = RefererUtil.a(this.b.getC());
            if (!TextUtils.isEmpty(strA)) {
                aVarB.a("Referer", strA);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.b.v().getOkHttpUtil().a(aVarB.a(), new a(iCallback, str2, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        int iIndexOf;
        return (str == null || str.isEmpty() || (iIndexOf = str.indexOf("/")) == -1) ? "" : str.substring(iIndexOf + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        int attributeInt = 0;
        try {
            attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 0);
        } catch (IOException e) {
            e.printStackTrace();
        }
        switch (attributeInt) {
            case 2:
                return "up-mirrored";
            case 3:
                return "down";
            case 4:
                return "down-mirrored";
            case 5:
                return "left-mirrored";
            case 6:
                return "right";
            case 7:
                return "right-mirrored";
            case 8:
                return "left";
            default:
                return com.umeng.analytics.pro.f.R;
        }
    }
}
