package com.finogeeks.lib.applet.api.finchat;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.interfaces.IRawParamApi;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.s;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import kotlin.UByte;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Base64ToTempFilePath.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends BaseApi implements IRawParamApi {
    private final Host a;

    public a(Host host) {
        super(host.getL());
        this.a = host;
    }

    private void a(String str, JSONObject jSONObject, ICallback iCallback) throws Throwable {
        int i;
        int i2;
        ICallback iCallback2;
        int i3;
        Bitmap bitmap;
        int i4;
        String strOptString = jSONObject.optString("fileType", "png");
        if (!"jpg".equalsIgnoreCase(strOptString) && !"png".equalsIgnoreCase(strOptString)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errMsg", "base64ToTempFilePath:fail - fileType must be jpg or png");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            iCallback.onFail(jSONObject2);
            return;
        }
        String strB = b(str);
        AppletTempDirProvider appletTempDirProviderCreateByAppConfig = AppletTempDirProvider.createByAppConfig(getContext(), this.a.getAppConfig());
        String str2 = "tmp_" + c(UUID.randomUUID().toString()) + "." + strOptString;
        File file = new File(appletTempDirProviderCreateByAppConfig.getDirForWrite(), str2);
        byte[] bArrDecode = Base64.decode(strB, 0);
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArrDecode);
            fileOutputStream.close();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
            int i5 = options.outWidth;
            int i6 = options.outHeight;
            try {
                if (i5 > 0 && i6 > 0) {
                    int iMax = Math.max(0, jSONObject.optInt("x", 0));
                    int iMax2 = Math.max(0, jSONObject.optInt("y", 0));
                    int i7 = i5 - iMax;
                    int iMin = Math.min(i7, Math.max(0, jSONObject.optInt("width", i7)));
                    int i8 = i6 - iMax2;
                    int iMin2 = Math.min(i8, Math.max(0, jSONObject.optInt("height", i8)));
                    int iMax3 = Math.max(0, jSONObject.optInt("destWidth"));
                    int iMax4 = Math.max(0, jSONObject.optInt("destHeight"));
                    boolean z = iMin > 0 && iMin2 > 0 && !(iMax == 0 && iMax2 == 0 && iMin == i5 && iMin2 == i6);
                    boolean z2 = iMax3 > 0 && iMax4 > 0 && !(iMax3 == ((iMin <= 0 || iMin2 <= 0) ? i5 : iMin) && iMax4 == ((iMin <= 0 || iMin2 <= 0) ? i6 : iMin2));
                    if (!z && !z2) {
                        iCallback.onSuccess(a(str2));
                        return;
                    }
                    if (z2) {
                        int i9 = 1;
                        while (true) {
                            int i10 = i9 * 2;
                            i4 = i9;
                            if (i5 / i10 < iMax3 || i6 / i10 < iMax4) {
                                break;
                            } else {
                                i9 = i10;
                            }
                        }
                        i = i4;
                    } else {
                        i = 1;
                    }
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i;
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options2);
                    if (bitmapDecodeByteArray == null) {
                        iCallback.onFail();
                        return;
                    }
                    if (z) {
                        int width = bitmapDecodeByteArray.getWidth();
                        int height = bitmapDecodeByteArray.getHeight();
                        if (width == i5 && height == i6) {
                            i2 = iMax4;
                            bitmap = bitmapDecodeByteArray;
                            i3 = iMax3;
                        } else {
                            double d = width;
                            i2 = iMax4;
                            double d2 = i5;
                            try {
                                int iFloor = (int) Math.floor((((double) iMax) * d) / d2);
                                double d3 = height;
                                i3 = iMax3;
                                double d4 = i6;
                                int iFloor2 = (int) Math.floor((((double) iMax2) * d3) / d4);
                                int iCeil = (int) Math.ceil((((double) iMin) * d) / d2);
                                int iCeil2 = (int) Math.ceil((((double) iMin2) * d3) / d4);
                                iMax = Math.max(0, Math.min(iFloor, width - 1));
                                iMax2 = Math.max(0, Math.min(iFloor2, height - 1));
                                iMin = Math.max(1, Math.min(iCeil, width - iMax));
                                iMin2 = Math.max(1, Math.min(iCeil2, height - iMax2));
                                bitmap = bitmapDecodeByteArray;
                            } catch (IOException e2) {
                                e = e2;
                                e.printStackTrace();
                                iCallback.onFail();
                            } catch (JSONException e3) {
                                e = e3;
                                e.printStackTrace();
                                iCallback.onFail();
                            }
                        }
                        try {
                            bitmapDecodeByteArray = Bitmap.createBitmap(bitmap, iMax, iMax2, iMin, iMin2);
                            if (bitmapDecodeByteArray == null) {
                                iCallback.onFail();
                                return;
                            }
                            iCallback2 = iCallback;
                        } catch (Throwable th) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("errMsg", "base64ToTempFilePath:fail - " + th.getMessage());
                            iCallback.onFail(jSONObject3);
                            return;
                        }
                    } else {
                        i2 = iMax4;
                        iCallback2 = iCallback;
                        z2 = z2;
                        i3 = iMax3;
                    }
                    if (z2) {
                        bitmapDecodeByteArray = Bitmap.createScaledBitmap(bitmapDecodeByteArray, i3, i2, true);
                    }
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                    if ("jpg".equalsIgnoreCase(strOptString)) {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    s.a(file, bitmapDecodeByteArray, compressFormat, a(jSONObject));
                    iCallback2.onSuccess(a(str2));
                    return;
                }
                iCallback.onFail();
            } catch (IOException e4) {
                e = e4;
                e.printStackTrace();
                iCallback.onFail();
            } catch (JSONException e5) {
                e = e5;
                e.printStackTrace();
                iCallback.onFail();
            }
        } catch (IOException | JSONException e6) {
            e = e6;
        }
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        try {
            int iIndexOf = str.indexOf("base64,");
            return iIndexOf < 0 ? str : str.substring(iIndexOf + 7);
        } catch (Exception unused) {
            return "";
        }
    }

    private String c(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(FinAppConfig.ENCRYPTION_TYPE_MD5).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & UByte.MAX_VALUE;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"base64ToTempFilePath"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String str, JSONObject jSONObject, ICallback iCallback) throws Throwable {
        a(jSONObject.optString("base64Data"), jSONObject, iCallback);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    @Override // com.finogeeks.lib.applet.interfaces.IRawParamApi
    public void invokeWithRawParam(String str, String str2, ICallback iCallback) throws Throwable {
        String strOptString;
        int iIndexOf;
        int i;
        int iIndexOf2;
        JSONObject jSONObject = null;
        if (str2 == null || (iIndexOf = str2.indexOf("\"base64Data\":\"")) < 0 || (iIndexOf2 = str2.indexOf(34, (i = iIndexOf + 14))) <= i) {
            strOptString = null;
        } else {
            strOptString = str2.substring(i, iIndexOf2);
            if (strOptString.indexOf(92) < 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str2.substring(0, i) + str2.substring(iIndexOf2));
                    if (jSONObject2.optString("base64Data").isEmpty()) {
                        jSONObject = jSONObject2;
                    } else {
                        strOptString = null;
                    }
                } catch (JSONException unused) {
                }
            } else {
                strOptString = null;
            }
        }
        if (jSONObject == null || strOptString == null) {
            try {
                if (str2 == null) {
                    str2 = "{}";
                }
                jSONObject = new JSONObject(str2);
                strOptString = jSONObject.optString("base64Data");
            } catch (JSONException unused2) {
                iCallback.onFail();
                return;
            }
        }
        a(strOptString, jSONObject, iCallback);
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        super.onCreate();
    }

    private static JSONObject a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errMsg", "base64ToTempFilePath:ok");
        jSONObject.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, String.format("%s%s", FinFileResourceUtil.SCHEME, str));
        return jSONObject;
    }

    private static int a(JSONObject jSONObject) {
        double dOptDouble = jSONObject.optDouble("quality", 1.0d);
        if (Double.isNaN(dOptDouble)) {
            dOptDouble = 1.0d;
        }
        return (int) (Math.max(0.0d, Math.min(1.0d, dOptDouble)) * 100.0d);
    }
}
