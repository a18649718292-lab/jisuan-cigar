package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.webkit.WebResourceResponse;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.network.base.common.trans.FileBinary;
import com.huawei.hms.network.embedded.w9;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinFileResourceUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002JA\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001e2*\u0010\u001f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040!0 \"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040!H\u0007¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u0004J\u001c\u0010&\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0007J \u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004H\u0007J\u001a\u0010.\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010/\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u00100\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u00101\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R-\u0010\f\u001a\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/utils/FinFileResourceUtil;", "", "()V", "FAKE_SCHEME", "", "KEY_EVENT", "KEY_IDENTIFY_TYPE", "SCHEME", "TAG", "TEMP_FILE_AUDIO_FIX", "TEMP_FILE_CAMERA_FIX", "VALUE_IDENTIFY_TYPE", "brotliInputStreamConstructor", "Ljava/lang/reflect/Constructor;", "kotlin.jvm.PlatformType", "getBrotliInputStreamConstructor", "()Ljava/lang/reflect/Constructor;", "brotliInputStreamConstructor$delegate", "Lkotlin/Lazy;", "addOriginAccess", "", "webResourceResponse", "Landroid/webkit/WebResourceResponse;", "cameraFrameListenerStart", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "uri", "Landroid/net/Uri;", "createTempUrl", "file", "Ljava/io/File;", "params", "", "Lkotlin/Pair;", "(Ljava/io/File;[Lkotlin/Pair;)Ljava/lang/String;", "getCharset", "Ljava/nio/charset/Charset;", w9.n, "getFinFileResource", ImagesContract.URL, "getTempFinFile", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "fix", "onFrameRecorded", "readCompressedFile", "readFile", "readZipEntry", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinFileResourceUtil {
    public static final String FAKE_SCHEME = "https://";
    public static final String KEY_EVENT = "event";
    public static final String KEY_IDENTIFY_TYPE = "_type";
    public static final String SCHEME = "finfile://";
    private static final String TAG = "FinFileResourceUtil";
    public static final String TEMP_FILE_AUDIO_FIX = "audioframe.tmp";
    public static final String TEMP_FILE_CAMERA_FIX = "cameraframe.tmp";
    public static final String VALUE_IDENTIFY_TYPE = "finfile";
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinFileResourceUtil.class), "brotliInputStreamConstructor", "getBrotliInputStreamConstructor()Ljava/lang/reflect/Constructor;"))};
    public static final FinFileResourceUtil INSTANCE = new FinFileResourceUtil();

    /* JADX INFO: renamed from: brotliInputStreamConstructor$delegate, reason: from kotlin metadata */
    private static final Lazy brotliInputStreamConstructor = LazyKt.lazy(a.b);

    /* JADX INFO: compiled from: FinFileResourceUtil.kt */
    static final class a extends Lambda implements Function0<Constructor<? extends Object>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Constructor<? extends Object> invoke() {
            try {
                return Class.forName("com.finogeeks.mop.plugins.externallibs.brotli.dec.BrotliInputStream").getDeclaredConstructor(InputStream.class);
            } catch (ClassNotFoundException unused) {
                FLog.w$default(FinFileResourceUtil.TAG, "读取br文件需要集成扩展SDK", null, 4, null);
                return null;
            }
        }
    }

    private FinFileResourceUtil() {
    }

    private final WebResourceResponse cameraFrameListenerStart(Host host, Uri uri) throws IOException {
        String queryParameter;
        Long longOrNull;
        Integer intOrNull;
        File file = new File(host.getAppConfig().getLocalFileAbsolutePath(host.getL(), "finfile://temp/" + uri.getHost()));
        if (file.exists() && (queryParameter = uri.getQueryParameter("skip")) != null && (longOrNull = StringsKt.toLongOrNull(queryParameter)) != null) {
            long jLongValue = longOrNull.longValue();
            String queryParameter2 = uri.getQueryParameter("length");
            if (queryParameter2 != null && (intOrNull = StringsKt.toIntOrNull(queryParameter2)) != null) {
                int iIntValue = intOrNull.intValue();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[iIntValue];
                fileInputStream.skip(jLongValue);
                fileInputStream.read(bArr);
                fileInputStream.close();
                WebResourceResponse webResourceResponse = new WebResourceResponse(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM, "binary", new ByteArrayInputStream(bArr));
                addOriginAccess(webResourceResponse);
                return webResourceResponse;
            }
        }
        return null;
    }

    @JvmStatic
    public static final String createTempUrl(File file, Pair<String, String>... params) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        Intrinsics.checkParameterIsNotNull(params, "params");
        StringBuilder sb = new StringBuilder("https://");
        sb.append(file.getName());
        sb.append("?_type=finfile");
        for (Pair<String, String> pair : params) {
            sb.append(ContainerUtils.FIELD_DELIMITER + pair.getFirst() + '=' + pair.getSecond());
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultUrl.toString()");
        return string;
    }

    private final Constructor<? extends Object> getBrotliInputStreamConstructor() {
        Lazy lazy = brotliInputStreamConstructor;
        KProperty kProperty = $$delegatedProperties[0];
        return (Constructor) lazy.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final WebResourceResponse getFinFileResource(Host host, String url) {
        String queryParameter;
        WebResourceResponse zipEntry;
        Intrinsics.checkParameterIsNotNull(host, "host");
        if (url != null) {
            try {
                if (url.length() != 0) {
                    Uri uri = Uri.parse(url);
                    Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                    if (!uri.isOpaque() && !(!Intrinsics.areEqual(uri.getQueryParameter(KEY_IDENTIFY_TYPE), VALUE_IDENTIFY_TYPE)) && (queryParameter = uri.getQueryParameter("event")) != null) {
                        switch (queryParameter.hashCode()) {
                            case -1600367225:
                                if (!queryParameter.equals("readZipEntry")) {
                                    return null;
                                }
                                zipEntry = INSTANCE.readZipEntry(host, url);
                                break;
                                break;
                            case -1179205722:
                                if (!queryParameter.equals("cameraFrameListenerStart")) {
                                    return null;
                                }
                                zipEntry = INSTANCE.cameraFrameListenerStart(host, uri);
                                break;
                                break;
                            case -867956686:
                                if (!queryParameter.equals("readFile")) {
                                    return null;
                                }
                                zipEntry = INSTANCE.readFile(uri);
                                break;
                                break;
                            case 1204228051:
                                if (!queryParameter.equals("readCompressedFile") || !Intrinsics.areEqual(uri.getQueryParameter("compressionAlgorithm"), "br")) {
                                    return null;
                                }
                                FinFileResourceUtil finFileResourceUtil = INSTANCE;
                                if (finFileResourceUtil.getBrotliInputStreamConstructor() == null) {
                                    return null;
                                }
                                zipEntry = finFileResourceUtil.readCompressedFile(host, uri);
                                break;
                                break;
                            case 1770184094:
                                if (!queryParameter.equals("onFrameRecorded")) {
                                    return null;
                                }
                                zipEntry = INSTANCE.onFrameRecorded(host, uri);
                                break;
                                break;
                            default:
                                return null;
                        }
                        return zipEntry;
                    }
                    return null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @JvmStatic
    public static final File getTempFinFile(Context context, AppConfig appConfig, String fix) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        Intrinsics.checkParameterIsNotNull(fix, "fix");
        return new File(AppletTempDirProvider.INSTANCE.createByAppConfig(context, appConfig).getDirForWrite(), fix);
    }

    private final WebResourceResponse onFrameRecorded(Host host, Uri uri) throws IOException {
        String queryParameter;
        Long longOrNull;
        Integer intOrNull;
        File file = new File(host.getAppConfig().getLocalFileAbsolutePath(host.getL(), "finfile://temp/" + uri.getHost()));
        if (file.exists() && (queryParameter = uri.getQueryParameter(TypedValues.CycleType.S_WAVE_OFFSET)) != null && (longOrNull = StringsKt.toLongOrNull(queryParameter)) != null) {
            long jLongValue = longOrNull.longValue();
            String queryParameter2 = uri.getQueryParameter("frameSize");
            if (queryParameter2 != null && (intOrNull = StringsKt.toIntOrNull(queryParameter2)) != null) {
                int iIntValue = intOrNull.intValue();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[iIntValue];
                fileInputStream.skip(jLongValue);
                fileInputStream.read(bArr);
                fileInputStream.close();
                WebResourceResponse webResourceResponse = new WebResourceResponse(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM, "binary", new ByteArrayInputStream(bArr));
                addOriginAccess(webResourceResponse);
                return webResourceResponse;
            }
        }
        return null;
    }

    private final WebResourceResponse readCompressedFile(Host host, Uri uri) {
        String queryParameter = uri.getQueryParameter(ImageEditeActivity.EXTRA_FILE_PATH);
        if (queryParameter == null || queryParameter.length() == 0) {
            queryParameter = uri.getHost() + uri.getPath();
        }
        String strReplaceFirst$default = queryParameter;
        if (StringsKt.startsWith$default(strReplaceFirst$default, "finfile//", false, 2, (Object) null)) {
            strReplaceFirst$default = StringsKt.replaceFirst$default(strReplaceFirst$default, "finfile//", SCHEME, false, 4, (Object) null);
        }
        File file = new File(host.getAppConfig().getLocalFileAbsolutePath(host.getL(), strReplaceFirst$default));
        if (file.exists()) {
            Constructor<? extends Object> brotliInputStreamConstructor2 = getBrotliInputStreamConstructor();
            WebResourceResponse webResourceResponse = new WebResourceResponse(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM, "binary", (InputStream) (brotliInputStreamConstructor2 != null ? brotliInputStreamConstructor2.newInstance(new FileInputStream(file)) : null));
            addOriginAccess(webResourceResponse);
            return webResourceResponse;
        }
        FLog.e$default(TAG, "readCompressedFile file not exists! path:" + strReplaceFirst$default, null, 4, null);
        return null;
    }

    private final WebResourceResponse readFile(Uri uri) throws IOException {
        FileInputStream fileInputStream;
        byte[] bArr;
        Double doubleOrNull;
        Double doubleOrNull2;
        String strG = com.finogeeks.lib.applet.modules.ext.u.g(uri.getQueryParameter("path"));
        String queryParameter = uri.getQueryParameter("position");
        int iIntValue = com.finogeeks.lib.applet.modules.ext.s.a((queryParameter == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(queryParameter)) == null) ? null : Integer.valueOf((int) doubleOrNull2.doubleValue())).intValue();
        String queryParameter2 = uri.getQueryParameter("length");
        int iIntValue2 = com.finogeeks.lib.applet.modules.ext.s.a((queryParameter2 == null || (doubleOrNull = StringsKt.toDoubleOrNull(queryParameter2)) == null) ? null : Integer.valueOf((int) doubleOrNull.doubleValue())).intValue();
        try {
            File file = new File(strG);
            boolean zExists = file.exists();
            if (zExists) {
                fileInputStream = new FileInputStream(file);
                try {
                    bArr = new byte[iIntValue2];
                    if (iIntValue > 0) {
                        fileInputStream.skip(iIntValue);
                    }
                    fileInputStream.read(bArr);
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        FLog.w$default(TAG, "readFile error: " + th.getMessage(), null, 4, null);
                        WebResourceResponse webResourceResponse = new WebResourceResponse(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM, "binary", null);
                        INSTANCE.addOriginAccess(webResourceResponse);
                        return webResourceResponse;
                    } finally {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                    }
                }
            } else {
                bArr = null;
                fileInputStream = null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM, "binary", zExists ? new ByteArrayInputStream(bArr) : null);
            addOriginAccess(webResourceResponse2);
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return webResourceResponse2;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    private final WebResourceResponse readZipEntry(Host host, String url) throws IOException {
        String dataStr;
        Charset charset;
        WebResourceResponse webResourceResponse;
        Integer intOrNull;
        Integer intOrNull2;
        Uri uri = Uri.parse(url);
        StringBuilder sb = new StringBuilder(SCHEME);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) url, "?", 0, false, 6, (Object) null);
        if (url == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = url.substring(8, iIndexOf$default);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        ZipFile zipFile = new ZipFile(new File(host.getAppConfig().getLocalFileAbsolutePath(host.getL(), sb.toString())));
        String queryParameter = uri.getQueryParameter("path");
        String queryParameter2 = uri.getQueryParameter(w9.n);
        if (queryParameter2 == null) {
            queryParameter2 = "binary";
        }
        Intrinsics.checkExpressionValueIsNotNull(queryParameter2, "uri.getQueryParameter(\"encoding\") ?: \"binary\"");
        String queryParameter3 = uri.getQueryParameter("position");
        int iIntValue = (queryParameter3 == null || (intOrNull2 = StringsKt.toIntOrNull(queryParameter3)) == null) ? 0 : intOrNull2.intValue();
        String queryParameter4 = uri.getQueryParameter("length");
        int iIntValue2 = (queryParameter4 == null || (intOrNull = StringsKt.toIntOrNull(queryParameter4)) == null) ? -1 : intOrNull.intValue();
        ZipEntry entry = zipFile.getEntry(queryParameter);
        if (iIntValue2 == -1) {
            Intrinsics.checkExpressionValueIsNotNull(entry, "entry");
            iIntValue2 = (int) entry.getSize();
        }
        InputStream inputStream = zipFile.getInputStream(entry);
        if (iIntValue2 == -1) {
            Intrinsics.checkExpressionValueIsNotNull(entry, "entry");
            iIntValue2 = (int) entry.getSize();
        }
        byte[] bArr = new byte[iIntValue2];
        inputStream.skip(iIntValue);
        byte[] bArr2 = new byte[1024];
        int i = 0;
        int i2 = 0;
        while (i != -1 && i2 < iIntValue2 - 1) {
            int i3 = iIntValue2 - i2;
            i = i3 > 1024 ? inputStream.read(bArr2, 0, 1024) : inputStream.read(bArr2, 0, i3);
            if (i != -1) {
                System.arraycopy(bArr2, 0, bArr, i2, i);
                i2 += i;
            }
        }
        inputStream.close();
        if (Intrinsics.areEqual(queryParameter2, "binary")) {
            webResourceResponse = new WebResourceResponse(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM, "binary", new ByteArrayInputStream(bArr));
        } else {
            int iHashCode = queryParameter2.hashCode();
            if (iHashCode != -1396204209) {
                if (iHashCode == 103195 && queryParameter2.equals("hex")) {
                    dataStr = com.finogeeks.lib.applet.rest.c.a(bArr);
                } else {
                    charset = getCharset(queryParameter2);
                    if (charset == null) {
                        return null;
                    }
                    dataStr = new String(bArr, charset);
                }
            } else if (queryParameter2.equals("base64")) {
                dataStr = Base64.encodeToString(bArr, 2);
            } else {
                charset = getCharset(queryParameter2);
                if (charset == null) {
                    return null;
                }
                dataStr = new String(bArr, charset);
            }
            Intrinsics.checkExpressionValueIsNotNull(dataStr, "dataStr");
            Charset charset2 = Charsets.UTF_8;
            if (dataStr == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = dataStr.getBytes(charset2);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            webResourceResponse = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(bytes));
        }
        addOriginAccess(webResourceResponse);
        return webResourceResponse;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r2.equals("ucs-2") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r2.equals("ascii") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r2.equals("utf8") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r2.equals("ucs2") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r2.equals("utf16le") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        if (r2.equals("latin1") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return kotlin.text.Charsets.UTF_16LE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return java.nio.charset.Charset.forName(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r2.equals("utf-16le") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r2.equals("utf-8") != false) goto L28;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.nio.charset.Charset getCharset(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "encoding"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1109877331: goto L4e;
                case -119555963: goto L43;
                case 3584301: goto L3a;
                case 3600241: goto L31;
                case 93106001: goto L28;
                case 111113226: goto L1f;
                case 111607186: goto L16;
                case 584837828: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L5b
        Ld:
            java.lang.String r0 = "utf-16le"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L5b
            goto L4b
        L16:
            java.lang.String r0 = "utf-8"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L5b
            goto L56
        L1f:
            java.lang.String r0 = "ucs-2"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L5b
            goto L4b
        L28:
            java.lang.String r0 = "ascii"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L5b
            goto L56
        L31:
            java.lang.String r0 = "utf8"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L5b
            goto L56
        L3a:
            java.lang.String r0 = "ucs2"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L5b
            goto L4b
        L43:
            java.lang.String r0 = "utf16le"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L5b
        L4b:
            java.nio.charset.Charset r2 = kotlin.text.Charsets.UTF_16LE
            goto L5c
        L4e:
            java.lang.String r0 = "latin1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L5b
        L56:
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            goto L5c
        L5b:
            r2 = 0
        L5c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.utils.FinFileResourceUtil.getCharset(java.lang.String):java.nio.charset.Charset");
    }

    private final void addOriginAccess(WebResourceResponse webResourceResponse) {
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", "*");
        map.put("Access-Control-Allow-Headers", com.huawei.hms.network.embedded.x0.KEY_CONTENT_TYPE);
        webResourceResponse.setResponseHeaders(map);
    }
}
