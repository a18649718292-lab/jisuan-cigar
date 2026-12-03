package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IAuthInfoHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000 \u00112\u00020\u0001:\u0003\u0010\u0011\u0012J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J,\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler;", "", "customizeAuthInfo", "", f.X, "Landroid/content/Context;", "scope", "", Performance.EntryName.APP_INFO, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler$IAuthInfoCallback;", "onDocLinkClicked", "", "docName", "docUrl", "AuthInfo", "Companion", "IAuthInfoCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAuthInfoHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: IAuthInfoHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B7\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler$AuthInfo;", "", ProtocolActivity.EXTRA_TITLE, "", "copyWriting", "docName", "docUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCopyWriting", "()Ljava/lang/String;", "setCopyWriting", "(Ljava/lang/String;)V", "getDocName", "setDocName", "getDocUrl", "setDocUrl", "getTitle", "setTitle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AuthInfo {
        private String copyWriting;
        private String docName;
        private String docUrl;
        private String title;

        public AuthInfo() {
            this(null, null, null, null, 15, null);
        }

        public AuthInfo(String str) {
            this(str, null, null, null, 14, null);
        }

        public AuthInfo(String str, String str2) {
            this(str, str2, null, null, 12, null);
        }

        public AuthInfo(String str, String str2, String str3) {
            this(str, str2, str3, null, 8, null);
        }

        public AuthInfo(String str, String str2, String str3, String str4) {
            this.title = str;
            this.copyWriting = str2;
            this.docName = str3;
            this.docUrl = str4;
        }

        public final String getCopyWriting() {
            return this.copyWriting;
        }

        public final String getDocName() {
            return this.docName;
        }

        public final String getDocUrl() {
            return this.docUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setCopyWriting(String str) {
            this.copyWriting = str;
        }

        public final void setDocName(String str) {
            this.docName = str;
        }

        public final void setDocUrl(String str) {
            this.docUrl = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public /* synthetic */ AuthInfo(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        }
    }

    /* JADX INFO: compiled from: IAuthInfoHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler$Companion;", "", "()V", "getInstance", "Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler;", "className", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final IAuthInfoHandler getInstance(String className) {
            if (className == null || StringsKt.isBlank(className)) {
                return null;
            }
            try {
                Object objNewInstance = Class.forName(className).newInstance();
                if (objNewInstance != null) {
                    return (IAuthInfoHandler) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IAuthInfoHandler");
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: IAuthInfoHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler$IAuthInfoCallback;", "", "authInfoCallback", "", "authInfo", "Lcom/finogeeks/lib/applet/sdk/api/IAuthInfoHandler$AuthInfo;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface IAuthInfoCallback {
        void authInfoCallback(AuthInfo authInfo);
    }

    void customizeAuthInfo(Context context, String scope, FinAppInfo appInfo, IAuthInfoCallback callback);

    boolean onDocLinkClicked(Context context, FinAppInfo appInfo, String docName, String docUrl);
}
