package com.huawei.hms.network.ai;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.CreateFileUtil;
import com.huawei.hms.framework.common.EmuiUtil;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.network.base.common.MediaType;
import com.huawei.hms.network.base.common.RequestBodyProviders;
import com.huawei.hms.network.httpclient.HttpClient;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k0 {
    public static final String d = "AIModelDownloader";
    public static final String e = "com.huawei.wisemlops.modelaccess";
    public static final String f = "wisemep";
    public static final String g = "/openapi/v1/modelaccess";
    public static final String h = "1.0";
    public static final String i = Build.MODEL;
    public static final String j = "NetworkKit";
    public static final String k = "NetworkKit_app";
    public static final String l = "businessId";
    public static final String m = "networkkit";
    public static final int n = 38207;
    public PLSharedPreferences a = new PLSharedPreferences(ContextHolder.getResourceContext(), z.D);
    public GrsClient c = new GrsClient(ContextHolder.getResourceContext(), new GrsBaseInfo());
    public HttpClient b = new HttpClient.Builder().retryTimeOnConnectionFailure(0).build();

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            j0 j0VarA = k0.this.a();
            if (j0VarA != null) {
                String strA = j0VarA.b().b().a();
                String strD = j0VarA.b().b().b().d();
                String strD2 = j0VarA.b().b().d();
                int iA = j0VarA.b().a();
                if (iA == 0) {
                    boolean z = TextUtils.isEmpty(this.a) || !TextUtils.equals(this.a, strD2);
                    if (!TextUtils.isEmpty(strA) && z) {
                        if (k0.this.a(strA, strD, this.b, this.c)) {
                            k0.this.a.putLong(z.E, System.currentTimeMillis());
                            k0.this.a.putString("modelVersion", strD2);
                            Logger.i(k0.d, "model download success modelVersion:" + strD2);
                        } else {
                            str = "model download request failed";
                        }
                        k0.this.a.putLong("modelDisable", 0L);
                    }
                    k0.this.a.putLong(z.E, System.currentTimeMillis());
                    k0.this.a.putString("modelVersion", strD2);
                    str = "model download failed,downloadUrl:" + StringUtils.anonymizeMessage(strA) + ",version:" + this.a + ",response version:" + strD2;
                } else {
                    if (iA == 38207) {
                        CreateFileUtil.deleteSecure(this.b + this.c);
                        k0.this.a.putLong("modelDisable", 38207L);
                        k0.this.a.putLong(z.E, System.currentTimeMillis());
                        Logger.w(k0.d, "model download failed,model disable");
                        return;
                    }
                    str = "model download failed,response code:" + iA;
                }
            } else {
                str = "model download failed,response is null";
            }
            Logger.w(k0.d, str);
            k0.this.a.putLong("modelDisable", 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j0 a() {
        String strSynGetGrsUrl = this.c.synGetGrsUrl(e, f);
        j0 j0VarA = null;
        if (TextUtils.isEmpty(strSynGetGrsUrl)) {
            Logger.w(d, "model download synGetGrsUrl failed: " + strSynGetGrsUrl);
            return null;
        }
        String str = strSynGetGrsUrl + g;
        Logger.i(d, "model download before requset url is: " + StringUtils.anonymizeMessage(str));
        i0 i0Var = new i0();
        i0Var.a("1.0");
        i0Var.b().c(UUID.randomUUID().toString());
        i0Var.b().a(j);
        i0Var.b().b(k);
        i0Var.a().c().a("");
        i0Var.a().c().c(EmuiUtil.getEMUIVersionCode() + "");
        i0Var.a().c().d("");
        i0Var.a().c().b(i);
        i0Var.a().a("");
        i0Var.a().b("");
        Request requestBuild = this.b.newRequest().url(str).addHeader(l, "networkkit").requestBody(RequestBodyProviders.create(MediaType.parse("application/json;charset=utf-8"), i0Var.d())).build();
        Logger.v(d, "model download before requset body:" + i0Var.d());
        try {
            Response<ResponseBody> responseExecute = this.b.newSubmit(requestBuild).execute();
            if (responseExecute.getCode() == 200) {
                String str2 = new String(responseExecute.getBody().bytes(), "UTF-8");
                Logger.v(d, "model download before response body:".concat(str2));
                j0VarA = a(str2);
            }
            Logger.w(d, "model download before response code:" + responseExecute.getCode());
            responseExecute.close();
        } catch (Exception e2) {
            Logger.w(d, "model download before requset failed:" + e2.getMessage());
        }
        return j0VarA;
    }

    private j0 a(String str) {
        Logger.i(d, "model download before response parse json start");
        j0 j0Var = new j0();
        try {
            JSONObject jSONObject = new JSONObject(str);
            j0Var.a(jSONObject.optString("version"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("meta");
            if (jSONObjectOptJSONObject != null) {
                j0Var.a().a(jSONObjectOptJSONObject.optString("uuid"));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(WiseOpenHianalyticsData.UNION_RESULT);
            if (jSONObjectOptJSONObject2 != null) {
                j0Var.b().a(jSONObjectOptJSONObject2.optInt("code"));
                j0Var.b().a(jSONObjectOptJSONObject2.optString("des"));
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("data");
                if (jSONObjectOptJSONObject3 != null) {
                    j0Var.b().b().b(jSONObjectOptJSONObject3.optString("modelName"));
                    j0Var.b().b().c(jSONObjectOptJSONObject3.optString("modelVersion"));
                    j0Var.b().b().a(jSONObjectOptJSONObject3.optString("accessUrl"));
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("metas");
                    if (jSONObjectOptJSONObject4 != null) {
                        j0Var.b().b().b().d(jSONObjectOptJSONObject4.optString("sha256"));
                    }
                } else {
                    Logger.w(d, "model download before response parse json no data");
                }
            }
        } catch (JSONException e2) {
            Logger.w(d, "model download before response parse json failed:" + e2.getMessage());
        }
        return j0Var;
    }

    private boolean a(Response<ResponseBody> response, String str, String str2, String str3) {
        Logger.i(d, "model download request success,write file start");
        boolean zA = false;
        if (TextUtils.isEmpty(str2)) {
            Logger.w(d, "model download save path is empty");
            return false;
        }
        InputStream inputStream = response.getBody().getInputStream();
        long contentLength = response.getBody().getContentLength();
        byte[] bArr = new byte[8192];
        FileOutputStream fileOutputStreamNewSafeFileOutputStream = null;
        try {
            try {
                Logger.v(d, "download write file path: " + str2 + str3);
                String str4 = str3 + ".zip";
                Logger.i(d, "download write file temp name: " + str4);
                File fileNewSafeFile = CreateFileUtil.newSafeFile(str2 + str4);
                if (!fileNewSafeFile.exists()) {
                    fileNewSafeFile.createNewFile();
                }
                fileOutputStreamNewSafeFileOutputStream = CreateFileUtil.newSafeFileOutputStream(fileNewSafeFile);
                long j2 = 0;
                int i2 = 0;
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 == -1) {
                        break;
                    }
                    fileOutputStreamNewSafeFileOutputStream.write(bArr, 0, i3);
                    j2 += (long) i3;
                    int i4 = (int) (((j2 * 1.0f) / contentLength) * 100.0f);
                    if (i4 != i2 && contentLength != -1) {
                        Logger.i(d, "download write file progress : " + i4);
                        i2 = i4;
                    }
                }
                fileOutputStreamNewSafeFileOutputStream.flush();
                Logger.i(d, "download write temp file success");
                String fileHashData = CreateFileUtil.getFileHashData(str2 + str4, "SHA256");
                Logger.v(d, "download write file check SHA256 Hash:" + fileHashData + "  response Sha256:" + str);
                if (str.equalsIgnoreCase(fileHashData)) {
                    Logger.i(d, "download write file check success");
                    zA = l0.a(str2 + str4, str2, str3);
                } else {
                    Logger.i(d, "download write file check failed");
                }
            } catch (Exception e2) {
                Logger.w(d, "download write file failed : ", e2);
            }
            IoUtils.closeSecure(inputStream);
            IoUtils.closeSecure((OutputStream) fileOutputStreamNewSafeFileOutputStream);
            return zA;
        } catch (Throwable th) {
            IoUtils.closeSecure(inputStream);
            IoUtils.closeSecure((OutputStream) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, String str2, String str3, String str4) {
        boolean zA;
        Logger.v(d, "model download request start,url:" + str);
        try {
            Response<ResponseBody> responseExecute = this.b.newSubmit(this.b.newRequest().url(str).addHeader(l, "networkkit").build()).execute();
            Logger.i(d, "model download request response code:" + responseExecute.getCode());
            if (responseExecute.getCode() == 200) {
                zA = a(responseExecute, str2, str3, str4);
            } else {
                Logger.w(d, "model download requset failed");
                zA = false;
            }
            responseExecute.close();
            return zA;
        } catch (IOException e2) {
            Logger.w(d, "model download requset failed:" + e2.getMessage());
            return false;
        }
    }

    public void a(String str, String str2, String str3) {
        Logger.i(d, "model download start");
        e.a().b(new a(str3, str, str2));
    }
}
