package com.finogeeks.lib.applet.netdisk;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.c.w;
import com.finogeeks.lib.applet.f.e.d;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.FeedbackReq;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.rest.api.b;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.base.common.trans.FileBinary;
import com.huawei.hms.network.embedded.b6;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetDiskManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002JG\u0010\u0016\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001a2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\t0\u001cJ,\u0010 \u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020!0\u0011J6\u0010\"\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020!0\u0011H\u0002JN\u0010$\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020!0\u0011H\u0002J\f\u0010(\u001a\u00020\u0004*\u00020\u0006H\u0002¨\u0006*"}, d2 = {"Lcom/finogeeks/lib/applet/netdisk/NetDiskManager;", "", "()V", "calculationSliceCount", "", "fileSize", "", "slice", "compatUploadFile", "", f.X, "Landroid/content/Context;", "finStoreConfig", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "file", "Ljava/io/File;", "callback", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Lcom/finogeeks/lib/applet/netdisk/UploadResponse;", "getPathId", "", "path", "submitFeedback", "feedbackReq", "Lcom/finogeeks/lib/applet/rest/model/FeedbackReq;", "onSuccess", "Lkotlin/Function0;", "onError", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_MESSAGE, "uploadFile", "Lcom/finogeeks/lib/applet/netdisk/NetDiskUploadResponse;", "uploadFileUsingOnePiece", "originId", "uploadFileUsingSlice", "sliceCount", "sliceSize", "index", "toIntSafety", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class NetDiskManager {
    private static final String ERROR_404 = "URL Not Found 404";
    public static final int UPLOAD_SLICE_SIZE_DEFAULT = 1048576;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy instance$delegate = LazyKt.lazy(new Function0<NetDiskManager>() { // from class: com.finogeeks.lib.applet.netdisk.NetDiskManager$Companion$instance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final NetDiskManager invoke() {
            return new NetDiskManager(null);
        }
    });

    /* JADX INFO: compiled from: NetDiskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\u00020\b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/netdisk/NetDiskManager$Companion;", "", "()V", "ERROR_404", "", "UPLOAD_SLICE_SIZE_DEFAULT", "", "instance", "Lcom/finogeeks/lib/applet/netdisk/NetDiskManager;", "instance$annotations", "getInstance", "()Lcom/finogeeks/lib/applet/netdisk/NetDiskManager;", "instance$delegate", "Lkotlin/Lazy;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "instance", "getInstance()Lcom/finogeeks/lib/applet/netdisk/NetDiskManager;"))};

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void instance$annotations() {
        }

        public final NetDiskManager getInstance() {
            Lazy lazy = NetDiskManager.instance$delegate;
            Companion companion = NetDiskManager.INSTANCE;
            KProperty kProperty = $$delegatedProperties[0];
            return (NetDiskManager) lazy.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.netdisk.NetDiskManager$compatUploadFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetDiskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/netdisk/NetDiskManager$compatUploadFile$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/netdisk/NetDiskUploadResponse;", "onError", "", "code", "", f.U, "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AnonymousClass1 extends FinSimpleCallback<NetDiskUploadResponse> {
        final /* synthetic */ FinCallback $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ File $file;
        final /* synthetic */ FinStoreConfig $finStoreConfig;

        AnonymousClass1(FinCallback finCallback, FinStoreConfig finStoreConfig, File file, Context context) {
            this.$callback = finCallback;
            this.$finStoreConfig = finStoreConfig;
            this.$file = file;
            this.$context = context;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            if (!Intrinsics.areEqual(error, NetDiskManager.ERROR_404)) {
                this.$callback.onError(code, error);
                return;
            }
            String finAppStoreConfigJson = CommonKt.getGSon().toJson(this.$finStoreConfig);
            w.b filePart = w.b.a("uploadFile", this.$file.getName(), b0.a(v.a(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), this.$file));
            AppletApi appletApiA = b.a();
            Intrinsics.checkExpressionValueIsNotNull(finAppStoreConfigJson, "finAppStoreConfigJson");
            Intrinsics.checkExpressionValueIsNotNull(filePart, "filePart");
            AppletApi.a.a(appletApiA, finAppStoreConfigJson, (String) null, 0L, (String) null, filePart, 14, (Object) null).a(new d<ApiResponse<NetDiskOldUploadResponse>>(this) { // from class: com.finogeeks.lib.applet.netdisk.NetDiskManager$compatUploadFile$1$onError$$inlined$enqueueSimple$1
                @Override // com.finogeeks.lib.applet.f.e.d
                public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<NetDiskOldUploadResponse>> call, Throwable t) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(t, "t");
                    FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                    NetDiskManager.AnonymousClass1 anonymousClass1 = this.this$0;
                    anonymousClass1.$callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(anonymousClass1.$context, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<NetDiskOldUploadResponse>> call, l<ApiResponse<NetDiskOldUploadResponse>> response) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(response, "response");
                    if (response.d()) {
                        ApiResponse<NetDiskOldUploadResponse> apiResponseA = response.a();
                        if (apiResponseA == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.netdisk.NetDiskOldUploadResponse>");
                        }
                        ApiResponse<NetDiskOldUploadResponse> apiResponse = apiResponseA;
                        if (apiResponse.isOk() && apiResponse.getData() != null) {
                            this.this$0.$callback.onSuccess(new UploadResponse(apiResponse.getData().getResourceID()));
                            return;
                        } else {
                            Error error2 = ApiError.INSTANCE.getError(this.this$0.$context, apiResponse.getErrcode());
                            this.this$0.$callback.onError(error2.getErrCode(), error2.getMessage());
                            return;
                        }
                    }
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    new Throwable(errorMsg);
                    if (apiErrorConvert != null) {
                        NetDiskManager.AnonymousClass1 anonymousClass1 = this.this$0;
                        anonymousClass1.$callback.onError(apiErrorConvert.getErrorLocalCode(anonymousClass1.$context), apiErrorConvert.getErrorMsg(this.this$0.$context));
                    } else {
                        NetDiskManager.AnonymousClass1 anonymousClass2 = this.this$0;
                        anonymousClass2.$callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(anonymousClass2.$context, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                    }
                }
            });
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(NetDiskUploadResponse result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.$callback.onSuccess(new UploadResponse(NetDiskManager.this.getPathId(result.getPath())));
        }
    }

    private NetDiskManager() {
    }

    private final int calculationSliceCount(long fileSize, int slice) {
        return new BigDecimal(fileSize).divide(new BigDecimal(slice), 0, 0).intValue();
    }

    public static final NetDiskManager getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPathId(String path) {
        List<String> groupValues;
        String str;
        if (path == null || path.length() == 0) {
            return "";
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex(".*\\/([^/?]{24}|[^/?]{16})(\\?.*|$)"), path, 0, 2, null);
        return (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? path : str;
    }

    private final int toIntSafety(long j) {
        if (j > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }

    private final void uploadFileUsingOnePiece(final Context context, FinStoreConfig finStoreConfig, String originId, File file, final FinCallback<NetDiskUploadResponse> callback) {
        String finAppStoreConfigJson = CommonKt.getGSon().toJson(finStoreConfig);
        w.b filePart = w.b.a("file", file.getName(), b0.a(v.a(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), file));
        AppletApi appletApiA = b.a();
        Intrinsics.checkExpressionValueIsNotNull(finAppStoreConfigJson, "finAppStoreConfigJson");
        Intrinsics.checkExpressionValueIsNotNull(filePart, "filePart");
        AppletApi.a.a(appletApiA, finAppStoreConfigJson, 1, 1, originId, 0L, (String) null, (String) null, filePart, 112, (Object) null).a(new d<ApiResponse<NetDiskUploadResponse>>() { // from class: com.finogeeks.lib.applet.netdisk.NetDiskManager$uploadFileUsingOnePiece$$inlined$enqueueSimple$1
            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<NetDiskUploadResponse>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_net_work_error, new Object[0]));
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<NetDiskUploadResponse>> call, l<ApiResponse<NetDiskUploadResponse>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    ApiResponse<NetDiskUploadResponse> apiResponseA = response.a();
                    if (apiResponseA == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.netdisk.NetDiskUploadResponse>");
                    }
                    ApiResponse<NetDiskUploadResponse> apiResponse = apiResponseA;
                    if (apiResponse.isOk() && apiResponse.getData() != null) {
                        callback.onSuccess(apiResponse.getData());
                        return;
                    } else {
                        Error error = ApiError.INSTANCE.getError(context, apiResponse.getErrcode());
                        callback.onError(error.getErrCode(), error.getMessage());
                        return;
                    }
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg);
                if (apiErrorConvert != null && apiErrorConvert.getStatusCode() == 404) {
                    callback.onError(b6.e.c, "URL Not Found 404");
                } else if (apiErrorConvert != null) {
                    callback.onError(apiErrorConvert.getErrorLocalCode(context), apiErrorConvert.getErrorMsg(context));
                } else {
                    callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadFileUsingSlice(final Context context, final FinStoreConfig finStoreConfig, final int sliceCount, final int sliceSize, final int index, final String originId, final File file, final FinCallback<NetDiskUploadResponse> callback) throws IOException {
        long j = (index - 1) * sliceSize;
        long length = file.length() - j;
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[Math.min(toIntSafety(length), sliceSize)];
        fileInputStream.skip(j);
        fileInputStream.read(bArr);
        String finAppStoreConfigJson = CommonKt.getGSon().toJson(finStoreConfig);
        w.b filePart = w.b.a("file", file.getName(), b0.a(v.a(FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), bArr));
        AppletApi appletApiA = b.a();
        Intrinsics.checkExpressionValueIsNotNull(finAppStoreConfigJson, "finAppStoreConfigJson");
        Intrinsics.checkExpressionValueIsNotNull(filePart, "filePart");
        AppletApi.a.a(appletApiA, finAppStoreConfigJson, sliceCount, index, originId, 0L, (String) null, (String) null, filePart, 112, (Object) null).a(new d<ApiResponse<NetDiskUploadResponse>>() { // from class: com.finogeeks.lib.applet.netdisk.NetDiskManager$uploadFileUsingSlice$$inlined$enqueueSimple$1
            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<NetDiskUploadResponse>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_net_work_error, new Object[0]));
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<NetDiskUploadResponse>> call, l<ApiResponse<NetDiskUploadResponse>> response) throws IOException {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    ApiResponse<NetDiskUploadResponse> apiResponseA = response.a();
                    if (apiResponseA == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.netdisk.NetDiskUploadResponse>");
                    }
                    ApiResponse<NetDiskUploadResponse> apiResponse = apiResponseA;
                    if (!apiResponse.isOk() || apiResponse.getData() == null) {
                        Error error = ApiError.INSTANCE.getError(context, apiResponse.getErrcode());
                        callback.onError(error.getErrCode(), error.getMessage());
                        return;
                    }
                    int i = index;
                    int i2 = sliceCount;
                    if (i < i2) {
                        this.this$0.uploadFileUsingSlice(context, finStoreConfig, i2, sliceSize, i + 1, originId, file, callback);
                        return;
                    } else {
                        callback.onSuccess(apiResponse.getData());
                        return;
                    }
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg);
                if (apiErrorConvert != null && apiErrorConvert.getStatusCode() == 404) {
                    callback.onError(b6.e.c, "URL Not Found 404");
                } else if (apiErrorConvert != null) {
                    callback.onError(apiErrorConvert.getErrorLocalCode(context), apiErrorConvert.getErrorMsg(context));
                } else {
                    callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                }
            }
        });
    }

    public final void compatUploadFile(Context context, FinStoreConfig finStoreConfig, File file, FinCallback<UploadResponse> callback) throws IOException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        Intrinsics.checkParameterIsNotNull(file, "file");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        uploadFile(context, finStoreConfig, file, new AnonymousClass1(callback, finStoreConfig, file, context));
    }

    public final void submitFeedback(FinStoreConfig finStoreConfig, FeedbackReq feedbackReq, final Function0<Unit> onSuccess, final Function1<? super String, Unit> onError) {
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        Intrinsics.checkParameterIsNotNull(feedbackReq, "feedbackReq");
        Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
        Intrinsics.checkParameterIsNotNull(onError, "onError");
        String finAppStoreConfigJson = CommonKt.getGSon().toJson(finStoreConfig);
        AppletApi appletApiA = b.a();
        Intrinsics.checkExpressionValueIsNotNull(finAppStoreConfigJson, "finAppStoreConfigJson");
        AppletApi.a.a(appletApiA, finAppStoreConfigJson, feedbackReq, 0L, (String) null, (String) null, 28, (Object) null).a(new d<ApiResponse<Object>>() { // from class: com.finogeeks.lib.applet.netdisk.NetDiskManager$submitFeedback$$inlined$enqueueSimple$1
            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<Object>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                Function1 function1 = onError;
                String localizedMessage = t.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Unexpected exception";
                }
                function1.invoke(localizedMessage);
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<Object>> call, l<ApiResponse<Object>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    ApiResponse<Object> apiResponseA = response.a();
                    if (apiResponseA == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<kotlin.Any>");
                    }
                    ApiResponse<Object> apiResponse = apiResponseA;
                    if (apiResponse.isOk()) {
                        onSuccess.invoke();
                        return;
                    } else {
                        onError.invoke(apiResponse.getErrMsg());
                        return;
                    }
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                Throwable th = new Throwable(errorMsg);
                Function1 function1 = onError;
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Unexpected exception";
                }
                function1.invoke(localizedMessage);
            }
        });
    }

    public final void uploadFile(Context context, FinStoreConfig finStoreConfig, File file, FinCallback<NetDiskUploadResponse> callback) throws IOException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        Intrinsics.checkParameterIsNotNull(file, "file");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        long length = file.length();
        int netDiskUploadSliceSize = finStoreConfig.getNetDiskUploadSliceSize();
        int iCalculationSliceCount = calculationSliceCount(length, netDiskUploadSliceSize);
        if (iCalculationSliceCount == 1) {
            uploadFileUsingOnePiece(context, finStoreConfig, string, file, callback);
        } else {
            uploadFileUsingSlice(context, finStoreConfig, iCalculationSliceCount, netDiskUploadSliceSize, 1, string, file, callback);
        }
    }

    public /* synthetic */ NetDiskManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
