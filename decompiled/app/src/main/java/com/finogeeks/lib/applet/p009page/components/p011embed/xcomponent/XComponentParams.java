package com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent;

import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.model.Performance;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppletXComponentHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013¨\u0006("}, d2 = {"Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XComponentParams;", "", "style", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XStyle;", "xComponentId", "", "tag", "id", "data", "Lorg/json/JSONObject;", Performance.EntryName.APP_INFO, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "pagePath", "(Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/client/FinAppInfo;Ljava/lang/String;)V", "getAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getData", "()Lorg/json/JSONObject;", "getId", "()Ljava/lang/String;", "getPagePath", "getStyle", "()Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XStyle;", "getTag", "getXComponentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class XComponentParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FinAppInfo appInfo;
    private final JSONObject data;
    private final String id;
    private final String pagePath;
    private final XStyle style;
    private final String tag;
    private final String xComponentId;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.embed.xcomponent.XComponentParams$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AppletXComponentHandler.kt */
    public static final class Companion {
        private Companion() {
        }

        public final XComponentParams a(String json, FinAppInfo appInfo, String pagePath) {
            Intrinsics.checkParameterIsNotNull(json, "json");
            Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
            Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
            try {
                JSONObject jSONObject = new JSONObject(json);
                String xComponentId = jSONObject.optString("xComponentId");
                String tag = jSONObject.optString("tag");
                String id = jSONObject.optString("id");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObject2 = jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style");
                XStyle xStyle = new XStyle(jSONObjectOptJSONObject2 != null ? (float) jSONObjectOptJSONObject2.optDouble("width") : 0.0f, jSONObjectOptJSONObject2 != null ? (float) jSONObjectOptJSONObject2.optDouble("height") : 0.0f);
                Intrinsics.checkExpressionValueIsNotNull(xComponentId, "xComponentId");
                Intrinsics.checkExpressionValueIsNotNull(tag, "tag");
                Intrinsics.checkExpressionValueIsNotNull(id, "id");
                return new XComponentParams(xStyle, xComponentId, tag, id, jSONObject2, appInfo, pagePath);
            } catch (Exception e) {
                FLog.e("fromJson", "json exception", e);
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public XComponentParams(XStyle style, String xComponentId, String tag, String id, JSONObject data, FinAppInfo appInfo, String pagePath) {
        Intrinsics.checkParameterIsNotNull(style, "style");
        Intrinsics.checkParameterIsNotNull(xComponentId, "xComponentId");
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        this.style = style;
        this.xComponentId = xComponentId;
        this.tag = tag;
        this.id = id;
        this.data = data;
        this.appInfo = appInfo;
        this.pagePath = pagePath;
    }

    public static /* synthetic */ XComponentParams copy$default(XComponentParams xComponentParams, XStyle xStyle, String str, String str2, String str3, JSONObject jSONObject, FinAppInfo finAppInfo, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            xStyle = xComponentParams.style;
        }
        if ((i & 2) != 0) {
            str = xComponentParams.xComponentId;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = xComponentParams.tag;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = xComponentParams.id;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            jSONObject = xComponentParams.data;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i & 32) != 0) {
            finAppInfo = xComponentParams.appInfo;
        }
        FinAppInfo finAppInfo2 = finAppInfo;
        if ((i & 64) != 0) {
            str4 = xComponentParams.pagePath;
        }
        return xComponentParams.copy(xStyle, str5, str6, str7, jSONObject2, finAppInfo2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final XStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getXComponentId() {
        return this.xComponentId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JSONObject getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FinAppInfo getAppInfo() {
        return this.appInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPagePath() {
        return this.pagePath;
    }

    public final XComponentParams copy(XStyle style, String xComponentId, String tag, String id, JSONObject data, FinAppInfo appInfo, String pagePath) {
        Intrinsics.checkParameterIsNotNull(style, "style");
        Intrinsics.checkParameterIsNotNull(xComponentId, "xComponentId");
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        return new XComponentParams(style, xComponentId, tag, id, data, appInfo, pagePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XComponentParams)) {
            return false;
        }
        XComponentParams xComponentParams = (XComponentParams) other;
        return Intrinsics.areEqual(this.style, xComponentParams.style) && Intrinsics.areEqual(this.xComponentId, xComponentParams.xComponentId) && Intrinsics.areEqual(this.tag, xComponentParams.tag) && Intrinsics.areEqual(this.id, xComponentParams.id) && Intrinsics.areEqual(this.data, xComponentParams.data) && Intrinsics.areEqual(this.appInfo, xComponentParams.appInfo) && Intrinsics.areEqual(this.pagePath, xComponentParams.pagePath);
    }

    public final FinAppInfo getAppInfo() {
        return this.appInfo;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPagePath() {
        return this.pagePath;
    }

    public final XStyle getStyle() {
        return this.style;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getXComponentId() {
        return this.xComponentId;
    }

    public int hashCode() {
        XStyle xStyle = this.style;
        int iHashCode = (xStyle != null ? xStyle.hashCode() : 0) * 31;
        String str = this.xComponentId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.tag;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.id;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        JSONObject jSONObject = this.data;
        int iHashCode5 = (iHashCode4 + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        FinAppInfo finAppInfo = this.appInfo;
        int iHashCode6 = (iHashCode5 + (finAppInfo != null ? finAppInfo.hashCode() : 0)) * 31;
        String str4 = this.pagePath;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "XComponentParams(style=" + this.style + ", xComponentId=" + this.xComponentId + ", tag=" + this.tag + ", id=" + this.id + ", data=" + this.data + ", appInfo=" + this.appInfo + ", pagePath=" + this.pagePath + ")";
    }
}
