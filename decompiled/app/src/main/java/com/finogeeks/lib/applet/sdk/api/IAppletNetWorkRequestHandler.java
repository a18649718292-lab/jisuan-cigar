package com.finogeeks.lib.applet.sdk.api;

import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.sdk.model.Performance;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: IAppletNetWorkRequestHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0004\u0017\u0018\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J(\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H&J(\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler;", "", "()V", "delegateAPIs", "", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$DelegateNetWorkAPI;", "getDownloadFileResult", "", Performance.EntryName.APP_INFO, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "param", "Lorg/json/JSONObject;", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ResultDispatchCallback;", "progress", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ProgressDispatchCallback;", "getRequestResult", "chunked", "Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ChunkedDispatchCallback;", "getUploadFileResult", "isAPIDelegated", "", "type", "ChunkedDispatchCallback", "DelegateNetWorkAPI", "ProgressDispatchCallback", "ResultDispatchCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class IAppletNetWorkRequestHandler {

    /* JADX INFO: compiled from: IAppletNetWorkRequestHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ChunkedDispatchCallback;", "", "dispatchChunked", "", "chunked", "", "isComplete", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface ChunkedDispatchCallback {
        void dispatchChunked(byte[] chunked, boolean isComplete);
    }

    /* JADX INFO: compiled from: IAppletNetWorkRequestHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$DelegateNetWorkAPI;", "", "(Ljava/lang/String;I)V", "Request", "UploadFile", "DownloadFile", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum DelegateNetWorkAPI {
        Request,
        UploadFile,
        DownloadFile
    }

    /* JADX INFO: compiled from: IAppletNetWorkRequestHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ProgressDispatchCallback;", "", "dispatchProgress", "", "progressInfo", "", "", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface ProgressDispatchCallback {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final String progressKey = "progress";
        public static final String taskIdKey = "taskId";
        public static final String totalBytesExpectedToSendKey = "totalBytesExpectedToSend";
        public static final String totalBytesExpectedToWriteKey = "totalBytesExpectedToWrite";
        public static final String totalBytesSentKey = "totalBytesSent";
        public static final String totalBytesWrittenKey = "totalBytesWritten";

        /* JADX INFO: compiled from: IAppletNetWorkRequestHandler.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ProgressDispatchCallback$Companion;", "", "()V", "progressKey", "", "taskIdKey", "totalBytesExpectedToSendKey", "totalBytesExpectedToWriteKey", "totalBytesSentKey", "totalBytesWrittenKey", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String progressKey = "progress";
            public static final String taskIdKey = "taskId";
            public static final String totalBytesExpectedToSendKey = "totalBytesExpectedToSend";
            public static final String totalBytesExpectedToWriteKey = "totalBytesExpectedToWrite";
            public static final String totalBytesSentKey = "totalBytesSent";
            public static final String totalBytesWrittenKey = "totalBytesWritten";

            private Companion() {
            }
        }

        void dispatchProgress(Map<String, ? extends Object> progressInfo);
    }

    /* JADX INFO: compiled from: IAppletNetWorkRequestHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\tH&¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletNetWorkRequestHandler$ResultDispatchCallback;", "", "dispatchResult", "", "delegateResult", "Lcom/finogeeks/lib/applet/sdk/api/DelegateResult;", "statusCode", "", "data", "", "responseHeaders", "", "", "errMsg", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface ResultDispatchCallback {
        void dispatchResult(DelegateResult delegateResult, int statusCode, String data, Map<String, ? extends List<String>> responseHeaders, String errMsg);
    }

    public List<DelegateNetWorkAPI> delegateAPIs() {
        return CollectionsKt.listOf((Object[]) new DelegateNetWorkAPI[]{DelegateNetWorkAPI.Request, DelegateNetWorkAPI.UploadFile, DelegateNetWorkAPI.DownloadFile});
    }

    public abstract void getDownloadFileResult(FinAppInfo appInfo, JSONObject param, ResultDispatchCallback callback, ProgressDispatchCallback progress);

    public abstract void getRequestResult(FinAppInfo appInfo, JSONObject param, ResultDispatchCallback callback, ChunkedDispatchCallback chunked);

    public abstract void getUploadFileResult(FinAppInfo appInfo, JSONObject param, ResultDispatchCallback callback, ProgressDispatchCallback progress);

    public final boolean isAPIDelegated(DelegateNetWorkAPI type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return delegateAPIs().contains(type);
    }
}
