package com.finogeeks.lib.applet.api.device;

import android.content.Intent;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.FinAppletInfoDecryptor;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.StartAppletDecryptInfo;
import com.finogeeks.lib.applet.model.StartParams;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.barcode.zxing.integration.android.IntentIntegrator;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.utils.QRScanResult;
import com.finogeeks.lib.applet.utils.v0;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScanCodeModule.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends BaseApi {
    private final Host a;
    private FinAppletInfoDecryptor b;

    /* JADX INFO: compiled from: ScanCodeModule.java */
    class a implements Function1<Boolean, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ List d;
        final /* synthetic */ AppletScopeManager e;
        final /* synthetic */ ICallback f;

        a(String str, boolean z, List list, AppletScopeManager appletScopeManager, ICallback iCallback) {
            this.b = str;
            this.c = z;
            this.d = list;
            this.e = appletScopeManager;
            this.f = iCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool) {
            if (bool.booleanValue()) {
                j.this.a(this.b, this.c, this.d, this.e, this.f);
                return null;
            }
            this.e.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
            CallbackHandlerKt.authDeny(this.f, this.b);
            return null;
        }
    }

    /* JADX INFO: compiled from: ScanCodeModule.java */
    class b implements Function0<Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        b(j jVar, AppletScopeManager appletScopeManager, ICallback iCallback, String str) {
            this.b = appletScopeManager;
            this.c = iCallback;
            this.d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.b.authResultCallback("android.permission.CAMERA", false);
            CallbackHandlerKt.disableAuthorized(this.c, this.d);
            return null;
        }
    }

    /* JADX INFO: compiled from: ScanCodeModule.java */
    class c implements Function1<String[], Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        c(j jVar, AppletScopeManager appletScopeManager, ICallback iCallback, String str) {
            this.b = appletScopeManager;
            this.c = iCallback;
            this.d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(String[] strArr) {
            this.b.authResultCallback("android.permission.CAMERA", false);
            CallbackHandlerKt.unauthorized(this.c, this.d, strArr);
            return null;
        }
    }

    /* JADX INFO: compiled from: ScanCodeModule.java */
    class d implements Function0<Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ boolean c;
        final /* synthetic */ List d;
        final /* synthetic */ ICallback e;

        d(AppletScopeManager appletScopeManager, boolean z, List list, ICallback iCallback) {
            this.b = appletScopeManager;
            this.c = z;
            this.d = list;
            this.e = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.b.authResultCallback("android.permission.CAMERA", true);
            IntentIntegrator onlyFromCamera = new IntentIntegrator(j.this.a.getL()).setOnlyFromCamera(this.c);
            ArrayList arrayList = new ArrayList();
            onlyFromCamera.setBeepEnabled(false);
            List list = this.d;
            if (list != null) {
                if (list.contains("qrCode")) {
                    arrayList.add(IntentIntegrator.QR_CODE);
                }
                if (this.d.contains("barCode")) {
                    arrayList.addAll(IntentIntegrator.BAR_CODE_TYPES);
                }
                if (this.d.contains("datamatrix")) {
                    arrayList.add(IntentIntegrator.DATA_MATRIX);
                }
                if (this.d.contains("pdf417")) {
                    arrayList.add(IntentIntegrator.PDF_417);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(IntentIntegrator.QR_CODE);
                arrayList.addAll(IntentIntegrator.BAR_CODE_TYPES);
            }
            this.e.startActivityForResult(onlyFromCamera.setDesiredBarcodeFormats(arrayList).createScanIntent(j.this.a.getAppId()), 32);
            return null;
        }
    }

    /* JADX INFO: compiled from: ScanCodeModule.java */
    class e extends FinSimpleCallback<StartAppletDecryptInfo> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ ICallback c;

        e(String str, String str2, ICallback iCallback) {
            this.a = str;
            this.b = str2;
            this.c = iCallback;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(StartAppletDecryptInfo startAppletDecryptInfo) {
            JSONObject jSONObjectA;
            String path;
            String appId = startAppletDecryptInfo.getAppId();
            String appId2 = j.this.a.getAppId();
            if (appId == null || !appId.equals(appId2)) {
                jSONObjectA = j.a(this.a, this.b, null, null);
            } else {
                StartParams startParams = startAppletDecryptInfo.startParams;
                if (startParams != null) {
                    path = startParams.getPath();
                    String query = startParams.getQuery();
                    if (path != null && !path.isEmpty()) {
                        path = path + "?";
                        if (query != null) {
                            path = path + query;
                        }
                    }
                } else {
                    path = null;
                }
                jSONObjectA = path != null ? j.a(this.a, this.b, path, null) : j.a(this.a, this.b, "", null);
            }
            this.c.onSuccess(jSONObjectA);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FLog.w("ScanCodeModule", "decrypt applet info fail:" + str);
            this.c.onSuccess(j.a(this.a, this.b, null, null));
        }
    }

    public j(Host host) {
        super(host.getL());
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"scanCode"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String appId = this.a.getAppId();
        if (TextUtils.isEmpty(appId)) {
            iCallback.onFail();
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("onlyFromCamera", false);
        List listA = q.a(jSONObject.optJSONArray("scanType"));
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_CAMERA);
        AppletScopeManager appletScopeManager = new AppletScopeManager(getContext(), appId);
        appletScopeManager.requestScope(this.a, scopeRequest, new a(str, zOptBoolean, listA, appletScopeManager, iCallback));
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int i, int i2, Intent intent, ICallback iCallback) {
        if (i != 32) {
            return;
        }
        if (i2 != -1) {
            CallbackHandlerKt.cancelAsFail(iCallback);
            return;
        }
        if (intent == null) {
            iCallback.onFail();
            return;
        }
        String stringExtra = intent.getStringExtra(WiseOpenHianalyticsData.UNION_RESULT);
        String stringExtra2 = intent.getStringExtra("scanType");
        if (stringExtra == null || !URLUtil.isNetworkUrl(stringExtra)) {
            iCallback.onSuccess(a(stringExtra, stringExtra2, null, null));
            return;
        }
        FinAppConfig finAppConfig = this.a.getFinAppConfig();
        if (this.b == null) {
            this.b = new FinAppletInfoDecryptor(finAppConfig);
        }
        this.b.a(getContext(), finAppConfig, stringExtra, new e(stringExtra, stringExtra2, iCallback));
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        FinAppletInfoDecryptor finAppletInfoDecryptor = this.b;
        if (finAppletInfoDecryptor != null) {
            finAppletInfoDecryptor.a();
        }
    }

    public static JSONObject a(String str, String str2, String str3, RectF rectF) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("charSet", "utf-8");
            QRScanResult qRScanResultA = v0.c.a(str);
            Charset charset = qRScanResultA.getCharset();
            String result = qRScanResultA.getResult();
            jSONObject.put("rawData", result != null ? Base64.encodeToString(result.getBytes(charset), 2) : null);
            jSONObject.put(WiseOpenHianalyticsData.UNION_RESULT, result);
            jSONObject.put("scanType", str2);
            jSONObject.put("path", str3);
            if (rectF != null) {
                jSONObject.put("scanArea", new JSONArray().put(rectF.left).put(rectF.top).put(rectF.width()).put(rectF.height()));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z, List<String> list, AppletScopeManager appletScopeManager, ICallback iCallback) {
        PermissionKt.askForPermissions(this.a.getL(), AppletScopeBean.getBean(AppletScopeBean.SCOPE_CAMERA).getDetailDesc(this.a), "android.permission.CAMERA").onGranted(new d(appletScopeManager, z, list, iCallback)).onDenied(new c(this, appletScopeManager, iCallback, str)).onDisallowByApplet((Function0<Unit>) new b(this, appletScopeManager, iCallback, str)).go();
    }
}
