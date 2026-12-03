package com.wsjsq_rn_app.customapi;

import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.dothantech.lpapi.LPAPI;
import com.finogeeks.lib.applet.api.AbsApi;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.sunmi.printerx.PrinterSdk;
import com.sunmi.printerx.SdkException;
import com.sunmi.printerx.api.LineApi;
import com.sunmi.printerx.api.PrintResult;
import com.sunmi.printerx.enums.Align;
import com.sunmi.printerx.enums.ImageAlgorithm;
import com.sunmi.printerx.style.BaseStyle;
import com.sunmi.printerx.style.BitmapStyle;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelbiz.WXOpenCustomerServiceChat;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.wsjsq_rn_app.BlutoothPariUtils;
import com.wsjsq_rn_app.MopApplication;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CustomApi extends AbsApi {
    public static final String API_NAME_GMAIL_LOGIN = "finclipGmailLogin";
    public static final String API_NAME_IS_CLOSE_YLF_PRINTER = "finclipCloseYlfPrinter";
    public static final String API_NAME_IS_CONNECT_YLF_PRINTER = "finclipConnectYlfPrinter";
    public static final String API_NAME_IS_INIT_YLF_PRINT_IMG_TASK = "finclipInitYlfPrintImgTask";
    public static final String API_NAME_IS_INSTALL_WX = "finclipIsWXAppInstalled";
    public static final String API_NAME_IS_REQUEST_WX_PAY = "finclipIsRequestWechatPay";
    public static final String API_NAME_IS_REQUEST_YLF_PRINTER = "finclipIsRequestYlfPrinter";
    public static final String API_NAME_IS_REQUEST_YLF_START_PRINTE = "finclipIsRequestYlfStartPrinte";
    public static final String API_NAME_IS_SHOW_GMAIL_LOGIN = "finclipIsShowGmailLogin";
    public static final String API_NAME_IS_SUNMI_PDA = "finclipIsSunmiPda";
    public static final String API_NAME_LOGIN = "login";
    private static final String API_NAME_ON_NATIVE = "onNative";
    public static final String API_NAME_OPEN_CUSTOMER_SERVICE = "openCustomerWxService";
    public static final String API_NAME_REQUEST_PAYMENT = "requestPayment";
    public static final String API_NAME_SCAN_CODE = "finclipScanCode";
    public static final String API_NAME_SHARE_IMG = "finclipShareFromWechatOfImg";
    public static final String API_NAME_SHARE_MINI_PROGRAM = "finclipShareFromWechat";
    public static final String API_NAME_SUNMI_PRINT_ESC = "finclipSunmiPrint";
    public static final String API_NAME_SUNMI_PRINT_IMG = "finclipSunmiPrintImg";
    public static final String API_NAME_TO_MINI_PROGRAM = "navigateToWxMiniProgram";
    private static final int REQ_CODE_GMAIL_LOGIN = 4098;
    private static final int REQ_CODE_INPUT_CONTENT = 1;
    private static final int REQ_CODE_SCAN_CODE = 4099;
    private LPAPI api;
    private GoogleSignInClient googleSignInClient;
    private Context mContext;
    private ICallback scanCodeCallback;
    private WXMediaMessage wxAppletMsg;
    private Handler ylfHandler;

    /* JADX INFO: Access modifiers changed from: private */
    interface BitmapTask {
        void run(Bitmap bitmap) throws Exception;
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface PrinterTask {
        void run(PrinterSdk.Printer printer) throws Exception;
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface SafeTask {
        void run() throws Exception;
    }

    public CustomApi(Context context) {
        this.mContext = context;
        try {
            this.api = LPAPI.Factory.createInstance();
        } catch (SecurityException e) {
            Log.e("LPAPI", "SecurityException in onCreate", e);
        }
    }

    private synchronized LPAPI getApi() {
        if (this.api == null) {
            this.api = LPAPI.Factory.createInstance();
        }
        return this.api;
    }

    private synchronized Handler getYlfHandler() {
        if (this.ylfHandler == null) {
            HandlerThread handlerThread = new HandlerThread("ylf-printer");
            handlerThread.start();
            this.ylfHandler = new Handler(handlerThread.getLooper());
        }
        return this.ylfHandler;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{API_NAME_ON_NATIVE, "login", API_NAME_SCAN_CODE, API_NAME_GMAIL_LOGIN, API_NAME_IS_SHOW_GMAIL_LOGIN, API_NAME_REQUEST_PAYMENT, API_NAME_SHARE_MINI_PROGRAM, API_NAME_SHARE_IMG, API_NAME_TO_MINI_PROGRAM, API_NAME_OPEN_CUSTOMER_SERVICE, API_NAME_IS_INSTALL_WX, API_NAME_IS_REQUEST_WX_PAY, API_NAME_IS_REQUEST_YLF_PRINTER, API_NAME_IS_CONNECT_YLF_PRINTER, API_NAME_IS_INIT_YLF_PRINT_IMG_TASK, API_NAME_IS_REQUEST_YLF_START_PRINTE, API_NAME_IS_CLOSE_YLF_PRINTER, API_NAME_IS_SUNMI_PDA, API_NAME_SUNMI_PRINT_IMG, API_NAME_SUNMI_PRINT_ESC};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(final String str, final JSONObject jSONObject, final ICallback iCallback) {
        m277lambda$postSafely$8$comwsjsq_rn_appcustomapiCustomApi(iCallback, new SafeTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda6
            @Override // com.wsjsq_rn_app.customapi.CustomApi.SafeTask
            public final void run() throws Exception {
                this.f$0.m276lambda$invoke$0$comwsjsq_rn_appcustomapiCustomApi(str, jSONObject, iCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dispatch, reason: merged with bridge method [inline-methods] */
    public void m276lambda$invoke$0$comwsjsq_rn_appcustomapiCustomApi(String str, JSONObject jSONObject, ICallback iCallback) throws Exception {
        if (str.equals("login")) {
            wechatLogin(iCallback);
        }
        if (str.equals(API_NAME_SCAN_CODE)) {
            scanCode(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_GMAIL_LOGIN)) {
            gmailLogin(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_IS_SHOW_GMAIL_LOGIN)) {
            isShowGmailLogin(iCallback);
        }
        if (str.equals(API_NAME_REQUEST_PAYMENT)) {
            wechatPay(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_SHARE_MINI_PROGRAM)) {
            wechatShareMiniProgram(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_SHARE_IMG)) {
            wechatShareImg(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_TO_MINI_PROGRAM)) {
            wechatToWxMiniProgram(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_OPEN_CUSTOMER_SERVICE)) {
            wechatOpenCustomerWxService(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_IS_INSTALL_WX)) {
            isInstallWechat(iCallback);
        }
        if (str.equals(API_NAME_IS_REQUEST_WX_PAY)) {
            isRequestWxPay(iCallback);
        }
        if (str.equals(API_NAME_IS_REQUEST_YLF_PRINTER)) {
            isRequestYlfPrinter(iCallback);
        }
        if (str.equals(API_NAME_IS_CONNECT_YLF_PRINTER)) {
            connectYlfPrinter(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_IS_INIT_YLF_PRINT_IMG_TASK)) {
            initYlfPrintImgTask(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_IS_REQUEST_YLF_START_PRINTE)) {
            ylfStartPrinte(iCallback);
        }
        if (str.equals(API_NAME_IS_CLOSE_YLF_PRINTER)) {
            closeYlfPrinter(iCallback);
        }
        if (str.equals(API_NAME_IS_SUNMI_PDA)) {
            isSunmiPda(iCallback);
        }
        if (str.equals(API_NAME_SUNMI_PRINT_IMG)) {
            sunmiPrintImg(jSONObject, iCallback);
        }
        if (str.equals(API_NAME_SUNMI_PRINT_ESC)) {
            sunmiPrintEsc(jSONObject, iCallback);
        }
    }

    private void isShowGmailLogin(ICallback iCallback) {
        iCallback.onSuccess(new JSONObject());
    }

    private void gmailLogin(JSONObject jSONObject, ICallback iCallback) {
        Activity appletProcessActivity = FinAppProcessClient.INSTANCE.getAppletProcessActivity();
        if (appletProcessActivity == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errMsg", "current activity is null");
            } catch (JSONException unused) {
            }
            iCallback.onFail(jSONObject2);
            return;
        }
        String strOptString = "";
        String strOptString2 = jSONObject == null ? "" : jSONObject.optString("client_id");
        if (strOptString2 == null || strOptString2.length() == 0) {
            iCallback.onFail();
            return;
        }
        if (jSONObject != null) {
            strOptString = jSONObject.optString("server_client_id");
        }
        if (strOptString != null && strOptString.length() != 0) {
            strOptString2 = strOptString;
        }
        this.googleSignInClient = GoogleSignIn.getClient(appletProcessActivity, new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().requestProfile().requestIdToken(strOptString2).requestServerAuthCode(strOptString2).build());
        ((MopApplication) this.mContext).ftCallback = iCallback;
        appletProcessActivity.startActivityForResult(this.googleSignInClient.getSignInIntent(), 4098);
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int i, int i2, Intent intent, ICallback iCallback) {
        String stringExtra;
        super.onActivityResult(i, i2, intent, iCallback);
        if (i != 4099) {
            if (i != 4098) {
                return;
            }
            MopApplication mopApplication = (MopApplication) this.mContext;
            if (mopApplication.ftCallback != null) {
                iCallback = mopApplication.ftCallback;
            }
            if (iCallback == null) {
                return;
            }
            try {
                try {
                    GoogleSignInAccount result = GoogleSignIn.getSignedInAccountFromIntent(intent).getResult(ApiException.class);
                    JSONObject jSONObject = new JSONObject();
                    if (result != null && result.getServerAuthCode() != null) {
                        jSONObject.put("code", result.getServerAuthCode());
                    }
                    iCallback.onSuccess(jSONObject);
                } finally {
                    mopApplication.ftCallback = null;
                }
            } catch (ApiException | JSONException e) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errMsg", e.getMessage() == null ? "gmail login failed" : e.getMessage());
                } catch (JSONException unused) {
                }
                iCallback.onFail(jSONObject2);
            }
            return;
        }
        ICallback iCallback2 = this.scanCodeCallback;
        if (iCallback2 != null) {
            iCallback = iCallback2;
        }
        this.scanCodeCallback = null;
        if (iCallback == null) {
            return;
        }
        if (i2 == -1 && intent != null) {
            String stringExtra2 = intent.getStringExtra(ScanCodeActivity.EXTRA_RESULT_JSON);
            if (!TextUtils.isEmpty(stringExtra2)) {
                try {
                    iCallback.onSuccess(new JSONObject(stringExtra2));
                    return;
                } catch (JSONException unused2) {
                    fail(iCallback, "scanCode:fail invalid result");
                    return;
                }
            }
            fail(iCallback, "scanCode:fail no result");
            return;
        }
        if (intent == null) {
            stringExtra = "scanCode:fail cancel";
        } else {
            stringExtra = intent.getStringExtra(ScanCodeActivity.EXTRA_ERROR_MESSAGE);
        }
        fail(iCallback, TextUtils.isEmpty(stringExtra) ? "scanCode:fail cancel" : stringExtra);
    }

    private void scanCode(JSONObject jSONObject, ICallback iCallback) {
        Activity appletProcessActivity = FinAppProcessClient.INSTANCE.getAppletProcessActivity();
        if (appletProcessActivity == null) {
            fail(iCallback, "scanCode:fail current activity is null");
            return;
        }
        if (this.scanCodeCallback != null) {
            fail(iCallback, "scanCode:fail already scanning");
            return;
        }
        Intent intent = new Intent(appletProcessActivity, (Class<?>) ScanCodeActivity.class);
        boolean z = false;
        if (jSONObject != null && jSONObject.optBoolean("onlyFromCamera", false)) {
            z = true;
        }
        intent.putExtra(ScanCodeActivity.EXTRA_ONLY_FROM_CAMERA, z);
        intent.putExtra(ScanCodeActivity.EXTRA_SCAN_TYPES, getStringArray(jSONObject == null ? null : jSONObject.optJSONArray("scanType")));
        this.scanCodeCallback = iCallback;
        try {
            appletProcessActivity.startActivityForResult(intent, 4099);
        } catch (RuntimeException e) {
            this.scanCodeCallback = null;
            throw e;
        }
    }

    private String[] getStringArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            strArr[i] = jSONArray.optString(i, "");
        }
        return strArr;
    }

    private void wechatLogin(ICallback iCallback) {
        MopApplication mopApplication = (MopApplication) this.mContext;
        if (!mopApplication.getWxApi().isWXAppInstalled()) {
            showInstallWechatDialog(iCallback);
            return;
        }
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        mopApplication.ftCallback = iCallback;
        mopApplication.getWxApi().sendReq(req);
    }

    private void wechatPay(JSONObject jSONObject, ICallback iCallback) {
        MopApplication mopApplication = (MopApplication) this.mContext;
        PayReq payReq = new PayReq();
        try {
            payReq.appId = "wxee72fb1ce9cfcca0";
            payReq.partnerId = jSONObject.getString("partnerid");
            payReq.prepayId = jSONObject.getString("prepayid");
            payReq.packageValue = jSONObject.getString(WiseOpenHianalyticsData.UNION_PACKAGE);
            payReq.nonceStr = jSONObject.getString("noncestr");
            payReq.timeStamp = jSONObject.getString("timestamp");
            payReq.sign = jSONObject.getString("sign");
            mopApplication.ftCallback = iCallback;
        } catch (JSONException e) {
            e.printStackTrace();
        }
        mopApplication.getWxApi().sendReq(payReq);
    }

    private void wechatShareMiniProgram(JSONObject jSONObject, ICallback iCallback) {
        MopApplication mopApplication = (MopApplication) this.mContext;
        if (!mopApplication.getWxApi().isWXAppInstalled()) {
            showInstallWechatDialog(iCallback);
            return;
        }
        iCallback.onSuccess(new JSONObject());
        WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
        wXMiniProgramObject.webpageUrl = "http://api.wsjsq.net";
        wXMiniProgramObject.miniprogramType = 0;
        wXMiniProgramObject.userName = "gh_71565a5eaa90";
        wXMiniProgramObject.path = "pages/home/index";
        wXMiniProgramObject.withShareTicket = true;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXMiniProgramObject);
        wXMediaMessage.title = "";
        wXMediaMessage.description = "";
        try {
            wXMiniProgramObject.path = jSONObject.getString("path");
            String string = jSONObject.getString(ProtocolActivity.EXTRA_TITLE);
            if (string.length() > 0) {
                wXMediaMessage.title = string;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.wxAppletMsg = wXMediaMessage;
        try {
            String string2 = jSONObject.getString("imageUrl");
            if (string2 != null && string2.length() > 0) {
                final Handler handler = new Handler(mopApplication.getMainLooper());
                new OkHttpClient().newCall(new Request.Builder().url(string2).build()).enqueue(new Callback() { // from class: com.wsjsq_rn_app.customapi.CustomApi.1
                    @Override // okhttp3.Callback
                    public void onFailure(Call call, IOException iOException) {
                    }

                    @Override // okhttp3.Callback
                    public void onResponse(final Call call, Response response) throws IOException {
                        final byte[] bArrBytes = response.body().bytes();
                        handler.post(new Runnable() { // from class: com.wsjsq_rn_app.customapi.CustomApi.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CustomApi.this.downloadWxAppletImgCallBack(call, bArrBytes);
                            }
                        });
                    }
                });
                return;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        FinAppClient.INSTANCE.getAppletApiManager().captureAppletPicture("fc2418974955192773", new FinCallback<Bitmap>() { // from class: com.wsjsq_rn_app.customapi.CustomApi.2
            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onSuccess(Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, Integer.valueOf("10").intValue(), byteArrayOutputStream);
                CustomApi.this.wxAppletMsg.thumbData = byteArrayOutputStream.toByteArray();
                CustomApi.this.startWechatAppletShare();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadWxAppletImgCallBack(Call call, byte[] bArr) {
        this.wxAppletMsg.thumbData = bArr;
        startWechatAppletShare();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startWechatAppletShare() {
        MopApplication mopApplication = (MopApplication) this.mContext;
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = buildTransaction("miniProgram");
        req.scene = 0;
        req.message = this.wxAppletMsg;
        mopApplication.getWxApi().sendReq(req);
    }

    private void wechatShareImg(JSONObject jSONObject, ICallback iCallback) {
        MopApplication mopApplication = (MopApplication) this.mContext;
        if (!mopApplication.getWxApi().isWXAppInstalled()) {
            showInstallWechatDialog(iCallback);
            return;
        }
        try {
            byte[] bArrDecode = Base64.decode(jSONObject.getString("base64Data"), 0);
            WXImageObject wXImageObject = new WXImageObject(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            WXMediaMessage wXMediaMessage = new WXMediaMessage();
            wXMediaMessage.mediaObject = wXImageObject;
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.transaction = buildTransaction("img");
            req.message = wXMediaMessage;
            mopApplication.getWxApi().sendReq(req);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void wechatToWxMiniProgram(JSONObject jSONObject, ICallback iCallback) {
        MopApplication mopApplication = (MopApplication) this.mContext;
        if (!mopApplication.getWxApi().isWXAppInstalled()) {
            showInstallWechatDialog(iCallback);
            return;
        }
        try {
            WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
            req.userName = jSONObject.getString("originalId");
            req.path = jSONObject.getString("path");
            req.miniprogramType = 0;
            mopApplication.getWxApi().sendReq(req);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void wechatOpenCustomerWxService(JSONObject jSONObject, ICallback iCallback) {
        MopApplication mopApplication = (MopApplication) this.mContext;
        if (!mopApplication.getWxApi().isWXAppInstalled()) {
            showInstallWechatDialog(iCallback);
            return;
        }
        WXOpenCustomerServiceChat.Req req = new WXOpenCustomerServiceChat.Req();
        try {
            req.corpId = jSONObject.getString("corpid");
            req.url = jSONObject.getString(ImagesContract.URL);
            mopApplication.getWxApi().sendReq(req);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void isInstallWechat(ICallback iCallback) {
        boolean zIsWXAppInstalled = ((MopApplication) this.mContext).getWxApi().isWXAppInstalled();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(WiseOpenHianalyticsData.UNION_RESULT, zIsWXAppInstalled ? 1 : 0);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        iCallback.onSuccess(jSONObject);
    }

    private void isRequestWxPay(ICallback iCallback) {
        iCallback.onSuccess(new JSONObject());
    }

    private void isRequestYlfPrinter(ICallback iCallback) {
        iCallback.onSuccess(new JSONObject());
    }

    private void isSunmiPda(ICallback iCallback) {
        boolean zIsSunmiPdaDevice = ((MopApplication) this.mContext).isSunmiPdaDevice();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(WiseOpenHianalyticsData.UNION_RESULT, zIsSunmiPdaDevice ? 1 : 0);
            iCallback.onSuccess(jSONObject);
        } catch (JSONException unused) {
            iCallback.onFail();
        }
    }

    private void sunmiPrintImg(JSONObject jSONObject, final ICallback iCallback) {
        if (isSunmiReady(jSONObject, iCallback)) {
            String strOptString = jSONObject.optString("imgUrl", "");
            if (strOptString.isEmpty()) {
                fail(iCallback, "imgUrl is required");
                return;
            }
            final int intParam = getIntParam(jSONObject, "imgWidth", "width");
            final int intParam2 = getIntParam(jSONObject, "imgHeight", "height");
            if (intParam <= 0 || intParam2 <= 0) {
                fail(iCallback, "imgWidth/imgHeight or width/height must be greater than 0");
            } else {
                downloadBitmap(strOptString, iCallback, new BitmapTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda1
                    @Override // com.wsjsq_rn_app.customapi.CustomApi.BitmapTask
                    public final void run(Bitmap bitmap) throws Exception {
                        this.f$0.m279lambda$sunmiPrintImg$2$comwsjsq_rn_appcustomapiCustomApi(iCallback, intParam, intParam2, bitmap);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: lambda$sunmiPrintImg$2$com-wsjsq_rn_app-customapi-CustomApi, reason: not valid java name */
    /* synthetic */ void m279lambda$sunmiPrintImg$2$comwsjsq_rn_appcustomapiCustomApi(final ICallback iCallback, final int i, final int i2, final Bitmap bitmap) throws Exception {
        withSunmiPrinter(iCallback, new PrinterTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda4
            @Override // com.wsjsq_rn_app.customapi.CustomApi.PrinterTask
            public final void run(PrinterSdk.Printer printer) throws Exception {
                this.f$0.m278lambda$sunmiPrintImg$1$comwsjsq_rn_appcustomapiCustomApi(bitmap, i, i2, iCallback, printer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: startSunmiPrint, reason: merged with bridge method [inline-methods] */
    public void m278lambda$sunmiPrintImg$1$comwsjsq_rn_appcustomapiCustomApi(PrinterSdk.Printer printer, Bitmap bitmap, int i, int i2, final ICallback iCallback) throws SdkException {
        LineApi lineApi = printer.lineApi();
        lineApi.initLine(BaseStyle.getStyle());
        lineApi.enableTransMode(true);
        lineApi.printBitmap(bitmap, BitmapStyle.getStyle().setAlign(Align.CENTER).setWidth(i).setHeight(i2).setAlgorithm(ImageAlgorithm.DITHERING));
        lineApi.printTrans(new PrintResult() { // from class: com.wsjsq_rn_app.customapi.CustomApi.3
            @Override // com.sunmi.common.ResultListener
            public void onResult(int i3, String str) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", i3);
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
                } catch (JSONException unused) {
                }
                if (i3 == 0) {
                    iCallback.onSuccess(jSONObject);
                } else {
                    iCallback.onFail(jSONObject);
                }
            }
        });
    }

    private int getIntParam(JSONObject jSONObject, String str, String str2) {
        if (jSONObject.has(str)) {
            return jSONObject.optInt(str, 0);
        }
        return jSONObject.optInt(str2, 0);
    }

    private void sunmiPrintEsc(JSONObject jSONObject, final ICallback iCallback) throws SdkException {
        if (isSunmiReady(jSONObject, iCallback)) {
            String strOptString = jSONObject.optString("base64Str", "");
            if (strOptString.isEmpty()) {
                fail(iCallback, "base64Str is required");
                return;
            }
            try {
                final byte[] bArrDecode = Base64.decode(strOptString, 0);
                withSunmiPrinter(iCallback, new PrinterTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda2
                    @Override // com.wsjsq_rn_app.customapi.CustomApi.PrinterTask
                    public final void run(PrinterSdk.Printer printer) throws Exception {
                        CustomApi.lambda$sunmiPrintEsc$3(bArrDecode, iCallback, printer);
                    }
                });
            } catch (IllegalArgumentException unused) {
                fail(iCallback, "base64 decode failed");
            }
        }
    }

    static /* synthetic */ void lambda$sunmiPrintEsc$3(byte[] bArr, ICallback iCallback, PrinterSdk.Printer printer) throws Exception {
        printer.commandApi().sendEscCommand(bArr);
        iCallback.onSuccess(new JSONObject());
    }

    private boolean isSunmiReady(JSONObject jSONObject, ICallback iCallback) {
        if (!((MopApplication) this.mContext).isSunmiPdaDevice()) {
            fail(iCallback, "current device is not sunmi pda");
            return false;
        }
        if (jSONObject != null) {
            return true;
        }
        iCallback.onFail();
        return false;
    }

    /* JADX INFO: renamed from: com.wsjsq_rn_app.customapi.CustomApi$4, reason: invalid class name */
    class AnonymousClass4 implements PrinterSdk.PrinterListen {
        final /* synthetic */ ICallback val$callback;
        final /* synthetic */ AtomicBoolean val$started;
        final /* synthetic */ PrinterTask val$task;

        AnonymousClass4(AtomicBoolean atomicBoolean, ICallback iCallback, PrinterTask printerTask) {
            this.val$started = atomicBoolean;
            this.val$callback = iCallback;
            this.val$task = printerTask;
        }

        @Override // com.sunmi.printerx.PrinterSdk.PrinterListen
        public void onDefPrinter(final PrinterSdk.Printer printer) {
            if (printer == null || !this.val$started.compareAndSet(false, true)) {
                return;
            }
            CustomApi customApi = CustomApi.this;
            ICallback iCallback = this.val$callback;
            final PrinterTask printerTask = this.val$task;
            customApi.m277lambda$postSafely$8$comwsjsq_rn_appcustomapiCustomApi(iCallback, new SafeTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$4$$ExternalSyntheticLambda0
                @Override // com.wsjsq_rn_app.customapi.CustomApi.SafeTask
                public final void run() throws Exception {
                    printerTask.run(printer);
                }
            });
        }

        @Override // com.sunmi.printerx.PrinterSdk.PrinterListen
        public void onPrinters(final List<PrinterSdk.Printer> list) {
            if (this.val$started.compareAndSet(false, true)) {
                if (list == null || list.isEmpty()) {
                    CustomApi.this.fail(this.val$callback, "sunmi printer not found");
                    return;
                }
                CustomApi customApi = CustomApi.this;
                ICallback iCallback = this.val$callback;
                final PrinterTask printerTask = this.val$task;
                customApi.m277lambda$postSafely$8$comwsjsq_rn_appcustomapiCustomApi(iCallback, new SafeTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$4$$ExternalSyntheticLambda1
                    @Override // com.wsjsq_rn_app.customapi.CustomApi.SafeTask
                    public final void run() throws Exception {
                        printerTask.run((PrinterSdk.Printer) list.get(0));
                    }
                });
            }
        }
    }

    private void withSunmiPrinter(ICallback iCallback, PrinterTask printerTask) throws SdkException {
        PrinterSdk.getInstance().getPrinter(this.mContext, new AnonymousClass4(new AtomicBoolean(false), iCallback, printerTask));
    }

    private void connectYlfPrinter(JSONObject jSONObject, final ICallback iCallback) throws JSONException {
        final String string = jSONObject.getString("deviceId");
        if (!BluetoothAdapter.checkBluetoothAddress(string)) {
            iCallback.onFail();
            return;
        }
        final String string2 = jSONObject.getString("printerName");
        final Handler ylfHandler = getYlfHandler();
        postSafely(ylfHandler, iCallback, new SafeTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda8
            @Override // com.wsjsq_rn_app.customapi.CustomApi.SafeTask
            public final void run() throws Exception {
                this.f$0.m274lambda$connectYlfPrinter$6$comwsjsq_rn_appcustomapiCustomApi(string2, iCallback, string, ylfHandler);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$connectYlfPrinter$6$com-wsjsq_rn_app-customapi-CustomApi, reason: not valid java name */
    /* synthetic */ void m274lambda$connectYlfPrinter$6$comwsjsq_rn_appcustomapiCustomApi(final String str, final ICallback iCallback, String str2, Handler handler) throws Exception {
        final LPAPI api = getApi();
        if (!TextUtils.isEmpty(api.getFirstPrinter(str))) {
            openYlfPrinter(api, str, iCallback);
            return;
        }
        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str2);
        if (remoteDevice.getBondState() != 12) {
            BlutoothPariUtils.setPin(remoteDevice.getClass(), remoteDevice, "");
            BlutoothPariUtils.createBond(remoteDevice.getClass(), remoteDevice);
        }
        handler.postDelayed(new Runnable() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m273lambda$connectYlfPrinter$5$comwsjsq_rn_appcustomapiCustomApi(iCallback, api, str);
            }
        }, 8000L);
    }

    /* JADX INFO: renamed from: lambda$connectYlfPrinter$5$com-wsjsq_rn_app-customapi-CustomApi, reason: not valid java name */
    /* synthetic */ void m273lambda$connectYlfPrinter$5$comwsjsq_rn_appcustomapiCustomApi(final ICallback iCallback, final LPAPI lpapi, final String str) {
        m277lambda$postSafely$8$comwsjsq_rn_appcustomapiCustomApi(iCallback, new SafeTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda5
            @Override // com.wsjsq_rn_app.customapi.CustomApi.SafeTask
            public final void run() throws Exception {
                this.f$0.m272lambda$connectYlfPrinter$4$comwsjsq_rn_appcustomapiCustomApi(lpapi, str, iCallback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$connectYlfPrinter$4$com-wsjsq_rn_app-customapi-CustomApi, reason: not valid java name */
    /* synthetic */ void m272lambda$connectYlfPrinter$4$comwsjsq_rn_appcustomapiCustomApi(LPAPI lpapi, String str, ICallback iCallback) throws Exception {
        if (TextUtils.isEmpty(lpapi.getFirstPrinter(str))) {
            fail(iCallback, "重点提示: 请点击\"配对\"连接打印机");
        } else {
            openYlfPrinter(lpapi, str, iCallback);
        }
    }

    private void openYlfPrinter(LPAPI lpapi, String str, ICallback iCallback) {
        if (lpapi.openPrinterSync(str)) {
            iCallback.onSuccess(new JSONObject());
        } else {
            iCallback.onFail();
        }
    }

    private void initYlfPrintImgTask(final JSONObject jSONObject, final ICallback iCallback) {
        String strOptString = jSONObject.optString("imgUrl", "");
        if (strOptString.isEmpty()) {
            fail(iCallback, "imgUrl is required");
        } else {
            downloadBitmap(strOptString, iCallback, new BitmapTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda7
                @Override // com.wsjsq_rn_app.customapi.CustomApi.BitmapTask
                public final void run(Bitmap bitmap) throws Exception {
                    this.f$0.m275lambda$initYlfPrintImgTask$7$comwsjsq_rn_appcustomapiCustomApi(jSONObject, iCallback, bitmap);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawYlfPrintImg, reason: merged with bridge method [inline-methods] */
    public void m275lambda$initYlfPrintImgTask$7$comwsjsq_rn_appcustomapiCustomApi(Bitmap bitmap, JSONObject jSONObject, ICallback iCallback) throws JSONException {
        LPAPI api = getApi();
        double d = jSONObject.getDouble("imgWidth");
        double d2 = jSONObject.getDouble("imgHeight");
        int i = jSONObject.getInt("printGrayThreshold");
        boolean zDrawBitmapWithThreshold = true;
        double d3 = jSONObject.optInt("needPrintBlank", 0) == 1 ? 6.0d : 0.0d;
        api.startJob(jSONObject.getDouble("drawLabelWidth"), jSONObject.getDouble("drawLabelHeight"), 0);
        int i2 = 0;
        for (int iMax = Math.max(1, jSONObject.optInt("bluePrintCount", 1)); i2 < iMax && zDrawBitmapWithThreshold; iMax = iMax) {
            zDrawBitmapWithThreshold = api.drawBitmapWithThreshold(bitmap, 0.0d, ((double) i2) * (d2 + d3), d, d2, i);
            i2++;
        }
        if (zDrawBitmapWithThreshold) {
            iCallback.onSuccess(new JSONObject());
        } else {
            iCallback.onFail();
        }
    }

    private void ylfStartPrinte(ICallback iCallback) {
        LPAPI api = getApi();
        if (api.isPrinterOpened() && api.commitJob()) {
            iCallback.onSuccess(new JSONObject());
        } else {
            iCallback.onFail();
        }
    }

    private void closeYlfPrinter(ICallback iCallback) {
        LPAPI lpapi = this.api;
        if (lpapi != null) {
            lpapi.closePrinter();
        }
        iCallback.onSuccess(new JSONObject());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: runSafely, reason: merged with bridge method [inline-methods] */
    public void m277lambda$postSafely$8$comwsjsq_rn_appcustomapiCustomApi(ICallback iCallback, SafeTask safeTask) {
        try {
            safeTask.run();
        } catch (Throwable th) {
            Log.e("CustomApi", "custom api failed", th);
            fail(iCallback, th.getMessage() == null ? th.toString() : th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postSafely(Handler handler, final ICallback iCallback, final SafeTask safeTask) {
        handler.post(new Runnable() { // from class: com.wsjsq_rn_app.customapi.CustomApi$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m277lambda$postSafely$8$comwsjsq_rn_appcustomapiCustomApi(iCallback, safeTask);
            }
        });
    }

    private void downloadBitmap(String str, ICallback iCallback, BitmapTask bitmapTask) {
        Handler handler = new Handler(Looper.getMainLooper());
        new OkHttpClient().newCall(new Request.Builder().url(str).build()).enqueue(new AnonymousClass5(handler, iCallback, bitmapTask));
    }

    /* JADX INFO: renamed from: com.wsjsq_rn_app.customapi.CustomApi$5, reason: invalid class name */
    class AnonymousClass5 implements Callback {
        final /* synthetic */ ICallback val$callback;
        final /* synthetic */ Handler val$mainHandler;
        final /* synthetic */ BitmapTask val$task;

        AnonymousClass5(Handler handler, ICallback iCallback, BitmapTask bitmapTask) {
            this.val$mainHandler = handler;
            this.val$callback = iCallback;
            this.val$task = bitmapTask;
        }

        /* JADX INFO: renamed from: lambda$onFailure$0$com-wsjsq_rn_app-customapi-CustomApi$5, reason: not valid java name */
        /* synthetic */ void m280lambda$onFailure$0$comwsjsq_rn_appcustomapiCustomApi$5(ICallback iCallback) throws Exception {
            CustomApi.this.fail(iCallback, "download image failed");
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            CustomApi customApi = CustomApi.this;
            Handler handler = this.val$mainHandler;
            final ICallback iCallback = this.val$callback;
            customApi.postSafely(handler, iCallback, new SafeTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$5$$ExternalSyntheticLambda0
                @Override // com.wsjsq_rn_app.customapi.CustomApi.SafeTask
                public final void run() throws Exception {
                    this.f$0.m280lambda$onFailure$0$comwsjsq_rn_appcustomapiCustomApi$5(iCallback);
                }
            });
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            final Bitmap bitmapBytes2Bimap = null;
            try {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        bitmapBytes2Bimap = CustomApi.this.Bytes2Bimap(response.body().bytes());
                    }
                } catch (Throwable th) {
                    response.close();
                    throw th;
                }
            } catch (Exception | OutOfMemoryError e) {
                e.printStackTrace();
            }
            response.close();
            CustomApi customApi = CustomApi.this;
            Handler handler = this.val$mainHandler;
            final ICallback iCallback = this.val$callback;
            final BitmapTask bitmapTask = this.val$task;
            customApi.postSafely(handler, iCallback, new SafeTask() { // from class: com.wsjsq_rn_app.customapi.CustomApi$5$$ExternalSyntheticLambda1
                @Override // com.wsjsq_rn_app.customapi.CustomApi.SafeTask
                public final void run() throws Exception {
                    this.f$0.m281lambda$onResponse$1$comwsjsq_rn_appcustomapiCustomApi$5(bitmapBytes2Bimap, iCallback, bitmapTask);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onResponse$1$com-wsjsq_rn_app-customapi-CustomApi$5, reason: not valid java name */
        /* synthetic */ void m281lambda$onResponse$1$comwsjsq_rn_appcustomapiCustomApi$5(Bitmap bitmap, ICallback iCallback, BitmapTask bitmapTask) throws Exception {
            if (bitmap == null) {
                CustomApi.this.fail(iCallback, "decode image failed");
            } else {
                bitmapTask.run(bitmap);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fail(ICallback iCallback, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", str);
        } catch (JSONException unused) {
        }
        iCallback.onFail(jSONObject);
    }

    private String buildTransaction(String str) {
        if (str == null) {
            return String.valueOf(System.currentTimeMillis());
        }
        return str + System.currentTimeMillis();
    }

    private void showInstallWechatDialog(final ICallback iCallback) {
        final Activity appletProcessActivity = FinAppProcessClient.INSTANCE.getAppletProcessActivity();
        new AlertDialog.Builder(appletProcessActivity).setTitle("您没有安装微信？").setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.wsjsq_rn_app.customapi.CustomApi.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                iCallback.onFail();
            }
        }).setPositiveButton("去安装", new DialogInterface.OnClickListener() { // from class: com.wsjsq_rn_app.customapi.CustomApi.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                iCallback.onFail();
                appletProcessActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://weixin.qq.com/")));
            }
        }).show();
    }

    public Bitmap Bytes2Bimap(byte[] bArr) {
        if (bArr.length != 0) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }
}
