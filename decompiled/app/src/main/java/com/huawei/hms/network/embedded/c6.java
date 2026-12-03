package com.huawei.hms.network.embedded;

import android.content.Context;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.ssl.SSFCompatiableSystemCA;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import java.io.IOException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public class c6 {
    public static final String a = "c6";
    public static SSLSocketFactory b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static d5 a(Context context, String str, String str2) throws Throwable {
        HttpsURLConnection httpsURLConnection;
        Object obj;
        try {
            b = SSFCompatiableSystemCA.getInstance(context, EncryptUtil.genSecureRandom());
        } catch (IOException | KeyManagementException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            Logger.w(a, "catch exception when create sslSocketFactory", e);
        }
        d5 d5Var = new d5();
        ?? r1 = 0;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            try {
                HttpsURLConnection httpsURLConnection3 = (HttpsURLConnection) new URL(str).openConnection();
                String str3 = b6.a.a;
                try {
                    httpsURLConnection3.addRequestProperty(b6.a.a, context.getPackageName());
                    httpsURLConnection3.addRequestProperty(b6.a.b, str2);
                    httpsURLConnection3.setRequestMethod("POST");
                    httpsURLConnection3.setSSLSocketFactory(b);
                    httpsURLConnection3.setHostnameVerifier(new StrictHostnameVerifier());
                    d5Var.a(httpsURLConnection3.getResponseCode());
                    obj = str3;
                    httpsURLConnection = httpsURLConnection3;
                    r1 = str3;
                    if (httpsURLConnection3 != null) {
                        httpsURLConnection.disconnect();
                        r1 = obj;
                    }
                } catch (IOException e2) {
                    e = e2;
                    httpsURLConnection2 = httpsURLConnection3;
                    Logger.v(a, "connection query fail");
                    d5Var.a(ExceptionCode.getErrorCodeFromException(e));
                    r1 = httpsURLConnection2;
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection = httpsURLConnection2;
                        obj = httpsURLConnection2;
                    }
                    return d5Var;
                } catch (Throwable th) {
                    th = th;
                    r1 = httpsURLConnection3;
                    if (r1 != 0) {
                        r1.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
        }
        return d5Var;
    }

    public static String a(Context context) {
        String str = a;
        Logger.v(str, "entry to getDomainName function");
        Map<String, String> mapSynGetGrsUrls = new GrsClient(context, new GrsBaseInfo()).synGetGrsUrls(b6.n.j);
        if (mapSynGetGrsUrls == null || mapSynGetGrsUrls.isEmpty()) {
            return "";
        }
        String str2 = mapSynGetGrsUrls.get(new ArrayList(mapSynGetGrsUrls.keySet()).get(new SecureRandom().nextInt(mapSynGetGrsUrls.size())));
        Logger.v(str, "domain in random: " + str2);
        return str2;
    }
}
