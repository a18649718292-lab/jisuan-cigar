package com.finogeeks.lib.applet.net;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.c.w;
import com.finogeeks.lib.applet.f.c.x;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.base.common.trans.FileBinary;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinHttpRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tJ\u001c\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tJ\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\b\u0010!\u001a\u0004\u0018\u00010\u0019J\b\u0010\"\u001a\u0004\u0018\u00010\u0019J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010%\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010%\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tJ\u0016\u0010%\u001a\u0004\u0018\u00010\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u0018\u0010&\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010&\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tJ\u0016\u0010&\u001a\u0004\u0018\u00010\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010(\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\tR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/net/FinHttpRequest;", "", "finHttpManager", "Lcom/finogeeks/lib/applet/net/FinHttpManager;", "(Lcom/finogeeks/lib/applet/net/FinHttpManager;)V", "failureCallback", "Lcom/finogeeks/lib/applet/net/FinHttpFailureCallback;", "headers", "Ljava/util/TreeMap;", "", "okHttpClient", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "responseCallback", "Lcom/finogeeks/lib/applet/net/FinHttpResponseCallback;", ImagesContract.URL, "addHeader", "key", "value", "buildOkHttpRequest", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Request;", "method", "Lcom/finogeeks/lib/applet/net/FinHttpMethod;", "body", "Lcom/finogeeks/lib/applet/externallib/okhttp3/RequestBody;", "delete", "Lcom/finogeeks/lib/applet/net/FinHttpCall;", "contentType", "file", "Ljava/io/File;", "content", "partList", "", "Lcom/finogeeks/lib/applet/net/FinHttpMultipartBody;", "get", "head", "onFailure", "onResponse", "post", "put", "setOkHttpClient", "setUrl", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinHttpRequest {
    private FinHttpFailureCallback failureCallback;
    private final FinHttpManager finHttpManager;
    private TreeMap<String, String> headers;
    private x okHttpClient;
    private FinHttpResponseCallback responseCallback;
    private String url;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FinHttpMethod.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[FinHttpMethod.GET.ordinal()] = 1;
            iArr[FinHttpMethod.POST.ordinal()] = 2;
            iArr[FinHttpMethod.HEAD.ordinal()] = 3;
            iArr[FinHttpMethod.PUT.ordinal()] = 4;
            iArr[FinHttpMethod.DELETE.ordinal()] = 5;
        }
    }

    public FinHttpRequest(FinHttpManager finHttpManager) {
        Intrinsics.checkParameterIsNotNull(finHttpManager, "finHttpManager");
        this.finHttpManager = finHttpManager;
        this.headers = new TreeMap<>();
    }

    private final a0 buildOkHttpRequest(FinHttpMethod finHttpMethod, b0 b0Var) {
        a0.a aVarB = new a0.a().b(this.url);
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            aVarB.b(entry.getKey(), entry.getValue());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[finHttpMethod.ordinal()];
        if (i == 1) {
            aVarB.b();
        } else if (i == 2) {
            aVarB.b(b0Var);
        } else if (i == 3) {
            aVarB.c();
        } else if (i == 4) {
            aVarB.c(b0Var);
        } else if (i == 5) {
            aVarB.a(b0Var);
        }
        a0 a0VarA = aVarB.a();
        Intrinsics.checkExpressionValueIsNotNull(a0VarA, "Request.Builder()\n      …   }\n            .build()");
        return a0VarA;
    }

    static /* synthetic */ a0 buildOkHttpRequest$default(FinHttpRequest finHttpRequest, FinHttpMethod finHttpMethod, b0 b0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            b0Var = null;
        }
        return finHttpRequest.buildOkHttpRequest(finHttpMethod, b0Var);
    }

    public final FinHttpRequest addHeader(String key, String value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.headers.put(key, value);
        return this;
    }

    public final FinHttpCall delete(String contentType, File file) {
        Intrinsics.checkParameterIsNotNull(contentType, "contentType");
        Intrinsics.checkParameterIsNotNull(file, "file");
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.DELETE, b0.a(v.a(contentType), file)), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpCall get() {
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest$default(this, FinHttpMethod.GET, null, 2, null), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback == null) {
                return null;
            }
            finHttpFailureCallback.onFailure(e);
            return null;
        }
    }

    public final FinHttpCall head() {
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest$default(this, FinHttpMethod.HEAD, null, 2, null), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback == null) {
                return null;
            }
            finHttpFailureCallback.onFailure(e);
            return null;
        }
    }

    public final FinHttpRequest onFailure(FinHttpFailureCallback failureCallback) {
        Intrinsics.checkParameterIsNotNull(failureCallback, "failureCallback");
        this.failureCallback = failureCallback;
        return this;
    }

    public final FinHttpRequest onResponse(FinHttpResponseCallback responseCallback) {
        Intrinsics.checkParameterIsNotNull(responseCallback, "responseCallback");
        this.responseCallback = responseCallback;
        return this;
    }

    public final FinHttpCall post(String contentType, File file) {
        Intrinsics.checkParameterIsNotNull(contentType, "contentType");
        Intrinsics.checkParameterIsNotNull(file, "file");
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.POST, b0.a(v.a(contentType), file)), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpCall put(String contentType, File file) {
        Intrinsics.checkParameterIsNotNull(contentType, "contentType");
        Intrinsics.checkParameterIsNotNull(file, "file");
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.PUT, b0.a(v.a(contentType), file)), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpRequest setOkHttpClient(x okHttpClient) {
        Intrinsics.checkParameterIsNotNull(okHttpClient, "okHttpClient");
        this.okHttpClient = okHttpClient;
        return this;
    }

    public final FinHttpRequest setUrl(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        this.url = url;
        return this;
    }

    public final FinHttpCall delete(String contentType, String content) {
        Intrinsics.checkParameterIsNotNull(contentType, "contentType");
        Intrinsics.checkParameterIsNotNull(content, "content");
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.DELETE, b0.a(v.a(contentType), content)), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpCall post(String contentType, String content) {
        Intrinsics.checkParameterIsNotNull(contentType, "contentType");
        Intrinsics.checkParameterIsNotNull(content, "content");
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.POST, b0.a(v.a(contentType), content)), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpCall put(String contentType, String content) {
        Intrinsics.checkParameterIsNotNull(contentType, "contentType");
        Intrinsics.checkParameterIsNotNull(content, "content");
        try {
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.PUT, b0.a(v.a(contentType), content)), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpCall delete(List<FinHttpMultipartBody> partList) {
        Intrinsics.checkParameterIsNotNull(partList, "partList");
        try {
            w.a aVarA = new w.a().a(w.f);
            for (FinHttpMultipartBody finHttpMultipartBody : partList) {
                aVarA.a(finHttpMultipartBody.getName(), finHttpMultipartBody.getFileName(), b0.a(v.b(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), finHttpMultipartBody.getFile()));
            }
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.DELETE, aVarA.a()), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpCall post(List<FinHttpMultipartBody> partList) {
        Intrinsics.checkParameterIsNotNull(partList, "partList");
        try {
            w.a aVarA = new w.a().a(w.f);
            for (FinHttpMultipartBody finHttpMultipartBody : partList) {
                aVarA.a(finHttpMultipartBody.getName(), finHttpMultipartBody.getFileName(), b0.a(v.b(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), finHttpMultipartBody.getFile()));
            }
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.POST, aVarA.a()), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }

    public final FinHttpCall put(List<FinHttpMultipartBody> partList) {
        Intrinsics.checkParameterIsNotNull(partList, "partList");
        try {
            w.a aVarA = new w.a().a(w.f);
            for (FinHttpMultipartBody finHttpMultipartBody : partList) {
                aVarA.a(finHttpMultipartBody.getName(), finHttpMultipartBody.getFileName(), b0.a(v.b(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), finHttpMultipartBody.getFile()));
            }
            return new FinHttpCall(this.finHttpManager.request(this.okHttpClient, buildOkHttpRequest(FinHttpMethod.PUT, aVarA.a()), this.failureCallback, this.responseCallback));
        } catch (Exception e) {
            e.printStackTrace();
            FinHttpFailureCallback finHttpFailureCallback = this.failureCallback;
            if (finHttpFailureCallback != null) {
                finHttpFailureCallback.onFailure(e);
            }
            return null;
        }
    }
}
