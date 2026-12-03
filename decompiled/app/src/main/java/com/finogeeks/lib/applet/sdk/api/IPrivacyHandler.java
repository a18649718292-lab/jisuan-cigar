package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IPrivacyHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000 \u000f2\u00020\u0001:\u0003\u000f\u0010\u0011J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler;", "", "getPrivacyInfo", "", f.X, "Landroid/content/Context;", Performance.EntryName.APP_INFO, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler$GetPrivacyInfoCallback;", "onDocLinkClicked", "", "docName", "", "docUrl", "Companion", "GetPrivacyInfoCallback", "PrivacyInfo", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IPrivacyHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: IPrivacyHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler$Companion;", "", "()V", "getInstance", "Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler;", "className", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final IPrivacyHandler getInstance(String className) {
            if (className == null || StringsKt.isBlank(className)) {
                return null;
            }
            try {
                Object objNewInstance = Class.forName(className).newInstance();
                if (objNewInstance != null) {
                    return (IPrivacyHandler) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IPrivacyHandler");
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: IPrivacyHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler$GetPrivacyInfoCallback;", "", "onSuccess", "", "privacyInfo", "Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler$PrivacyInfo;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface GetPrivacyInfoCallback {
        void onSuccess(PrivacyInfo privacyInfo);
    }

    /* JADX INFO: compiled from: IPrivacyHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IPrivacyHandler$PrivacyInfo;", "", "docName", "", "docUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getDocName", "()Ljava/lang/String;", "setDocName", "(Ljava/lang/String;)V", "getDocUrl", "setDocUrl", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class PrivacyInfo {
        private String docName;
        private String docUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public PrivacyInfo() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PrivacyInfo(String str) {
            this(str, null, 2, 0 == true ? 1 : 0);
        }

        public PrivacyInfo(String str, String str2) {
            this.docName = str;
            this.docUrl = str2;
        }

        public final String getDocName() {
            return this.docName;
        }

        public final String getDocUrl() {
            return this.docUrl;
        }

        public final void setDocName(String str) {
            this.docName = str;
        }

        public final void setDocUrl(String str) {
            this.docUrl = str;
        }

        public /* synthetic */ PrivacyInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    void getPrivacyInfo(Context context, FinAppInfo appInfo, GetPrivacyInfoCallback callback);

    boolean onDocLinkClicked(Context context, FinAppInfo appInfo, String docName, String docUrl);
}
