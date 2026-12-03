package com.finogeeks.lib.applet.modules.report.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.common.c;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.l;
import com.finogeeks.lib.applet.utils.b0;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ExtDataEventInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 K2\u00020\u0001:\u0001KB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B¡\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0018J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010(J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003JÊ\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010?J\b\u0010@\u001a\u00020\u0012H\u0016J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020\u0012HÖ\u0001J\u0006\u0010F\u001a\u00020\u0006J\t\u0010G\u001a\u00020\u0006HÖ\u0001J\u0018\u0010H\u001a\u00020I2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u0012H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001a¨\u0006L"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/ExtDataEventInfo;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "distinct_id", "", "referrer", "referrer_title", ProtocolActivity.EXTRA_TITLE, ImagesContract.URL, "url_path", "network_type", "event_duration", "", "latest_scene", a.j, "share_depth", "", "share_method", "element_id", "element_name", "element_content", "element_type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDistinct_id", "()Ljava/lang/String;", "getElement_content", "getElement_id", "getElement_name", "getElement_type", "getEvent_duration", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLatest_scene", "getNetwork_type", "getReferrer", "getReferrer_title", "getScene", "getShare_depth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShare_method", "getTitle", "getUrl", "getUrl_path", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/modules/report/model/ExtDataEventInfo;", "describeContents", "equals", "", "other", "", "hashCode", "toJson", "toString", "writeToParcel", "", "flags", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ExtDataEventInfo implements Parcelable {
    private final String distinct_id;
    private final String element_content;
    private final String element_id;
    private final String element_name;
    private final String element_type;
    private final Float event_duration;
    private final String latest_scene;
    private final String network_type;
    private final String referrer;
    private final String referrer_title;
    private final String scene;
    private final Integer share_depth;
    private final String share_method;
    private final String title;
    private final String url;
    private final String url_path;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ExtDataEventInfo> CREATOR = new Parcelable.Creator<ExtDataEventInfo>() { // from class: com.finogeeks.lib.applet.modules.report.model.ExtDataEventInfo$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExtDataEventInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new ExtDataEventInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExtDataEventInfo[] newArray(int size) {
            return new ExtDataEventInfo[size];
        }
    };
    private static final Lazy extGSon$delegate = LazyKt.lazy(new Function0<Gson>() { // from class: com.finogeeks.lib.applet.modules.report.model.ExtDataEventInfo$Companion$extGSon$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new GsonBuilder().disableHtmlEscaping().create();
        }
    });

    /* JADX INFO: compiled from: ExtDataEventInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jg\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010\u001bJ>\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011JG\u0010\"\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ=\u0010'\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010(J\n\u0010)\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010*\u001a\u00020\u0011H\u0002J\u0012\u0010+\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R#\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/ExtDataEventInfo$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/finogeeks/lib/applet/modules/report/model/ExtDataEventInfo;", "extGSon", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getExtGSon$finapplet_release", "()Lcom/google/gson/Gson;", "extGSon$delegate", "Lkotlin/Lazy;", "create", f.X, "Landroid/content/Context;", "referrer", "", "referrerTitle", ProtocolActivity.EXTRA_TITLE, ImagesContract.URL, "urlPath", "eventDuration", "", a.j, "shareDepth", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Integer;)Lcom/finogeeks/lib/applet/modules/report/model/ExtDataEventInfo;", "createExtElementClickInfo", "latestScene", "elementId", "elementName", "elementContent", "elementType", "createExtInfo", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/page/PageCore;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Integer;)Lcom/finogeeks/lib/applet/modules/report/model/ExtDataEventInfo;", "createExtShareInfo", "empty", "(Landroid/content/Context;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Integer;)Lcom/finogeeks/lib/applet/modules/report/model/ExtDataEventInfo;", "getContext", "getDistinctId", "getNetTypeByContext", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "extGSon", "getExtGSon$finapplet_release()Lcom/google/gson/Gson;"))};

        private Companion() {
        }

        private final ExtDataEventInfo create(Context context, String referrer, String referrerTitle, String title, String url, String urlPath, Float eventDuration, String scene, Integer shareDepth) {
            return new ExtDataEventInfo(getDistinctId(), referrer, referrerTitle, title, url, urlPath, getNetTypeByContext(context), eventDuration, null, scene, shareDepth, null, null, null, null, null);
        }

        public static /* synthetic */ ExtDataEventInfo createExtInfo$default(Companion companion, Context context, PageCore pageCore, Float f, String str, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                context = null;
            }
            if ((i & 2) != 0) {
                pageCore = null;
            }
            if ((i & 4) != 0) {
                f = null;
            }
            if ((i & 8) != 0) {
                str = null;
            }
            if ((i & 16) != 0) {
                num = null;
            }
            return companion.createExtInfo(context, pageCore, f, str, num);
        }

        private final ExtDataEventInfo empty(Context context, Float eventDuration, String scene, Integer shareDepth) {
            return create(context, null, null, null, null, null, eventDuration, scene, shareDepth);
        }

        static /* synthetic */ ExtDataEventInfo empty$default(Companion companion, Context context, Float f, String str, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                context = null;
            }
            if ((i & 2) != 0) {
                f = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                num = null;
            }
            return companion.empty(context, f, str, num);
        }

        private final Context getContext() {
            return FinAppEnv.INSTANCE.isAppletProcess() ? FinAppEnv.INSTANCE.getAppletActivity() : FinAppClient.INSTANCE.getApplication$finapplet_release();
        }

        private final String getDistinctId() {
            String userId;
            if (FinAppEnv.INSTANCE.isAppletProcess()) {
                userId = FinAppEnv.INSTANCE.getFinAppConfig().getUserId();
            } else {
                FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                userId = finAppConfig != null ? finAppConfig.getUserId() : null;
            }
            if (userId == null || userId.length() == 0) {
                return "";
            }
            String strA = b0.a(userId);
            Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(distinctId)");
            return strA;
        }

        private final String getNetTypeByContext(Context context) {
            String strA;
            if (context == null) {
                context = getContext();
            }
            if (context == null || (strA = c.a(context)) == null) {
                return "";
            }
            int iHashCode = strA.hashCode();
            if (iHashCode == -284840886) {
                strA.equals("unknown");
                return "";
            }
            if (iHashCode == 1653) {
                return strA.equals("2g") ? "2G" : "";
            }
            if (iHashCode == 1684) {
                return strA.equals("3g") ? "3G" : "";
            }
            if (iHashCode == 1715) {
                return strA.equals("4g") ? "4G" : "";
            }
            if (iHashCode == 1746) {
                return strA.equals("5g") ? "5G" : "";
            }
            if (iHashCode != 3387192) {
                return (iHashCode == 3649301 && strA.equals(AppConfig.PRELOAD_RULE_NETWORK_WIFI)) ? "WiFi" : "";
            }
            strA.equals("none");
            return "";
        }

        public final ExtDataEventInfo createExtElementClickInfo(Context context, String latestScene, String scene, String elementId, String elementName, String elementContent, String elementType) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(latestScene, "latestScene");
            Intrinsics.checkParameterIsNotNull(scene, "scene");
            Intrinsics.checkParameterIsNotNull(elementId, "elementId");
            Intrinsics.checkParameterIsNotNull(elementName, "elementName");
            Intrinsics.checkParameterIsNotNull(elementContent, "elementContent");
            Intrinsics.checkParameterIsNotNull(elementType, "elementType");
            return new ExtDataEventInfo(getDistinctId(), null, null, null, null, null, getNetTypeByContext(context), null, latestScene, scene, null, null, elementId, elementName, elementContent, elementType);
        }

        public final ExtDataEventInfo createExtInfo(Context context, PageCore pageCore, Float f, String str, Integer num) {
            if (pageCore == null) {
                return empty(context, f, str, num);
            }
            Page g0 = pageCore.getG0();
            l f2 = g0.getF();
            return create(pageCore.getContext(), u.l(f2 != null ? f2.a() : null), f2 != null ? f2.b() : null, g0.b(pageCore.getH0()), u.l(pageCore.getH0()), u.m(u.l(pageCore.getH0())), f, str, num);
        }

        public final ExtDataEventInfo createExtShareInfo(Context context, String scene, int shareDepth) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(scene, "scene");
            return new ExtDataEventInfo(getDistinctId(), null, null, null, null, null, getNetTypeByContext(context), null, "", scene, Integer.valueOf(shareDepth), "转发消息卡片", null, null, null, null);
        }

        public final Gson getExtGSon$finapplet_release() {
            Lazy lazy = ExtDataEventInfo.extGSon$delegate;
            Companion companion = ExtDataEventInfo.INSTANCE;
            KProperty kProperty = $$delegatedProperties[0];
            return (Gson) lazy.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExtDataEventInfo(String distinct_id, String str, String str2, String str3, String str4, String str5, String network_type, Float f, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, String str12) {
        Intrinsics.checkParameterIsNotNull(distinct_id, "distinct_id");
        Intrinsics.checkParameterIsNotNull(network_type, "network_type");
        this.distinct_id = distinct_id;
        this.referrer = str;
        this.referrer_title = str2;
        this.title = str3;
        this.url = str4;
        this.url_path = str5;
        this.network_type = network_type;
        this.event_duration = f;
        this.latest_scene = str6;
        this.scene = str7;
        this.share_depth = num;
        this.share_method = str8;
        this.element_id = str9;
        this.element_name = str10;
        this.element_content = str11;
        this.element_type = str12;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDistinct_id() {
        return this.distinct_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getShare_depth() {
        return this.share_depth;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getShare_method() {
        return this.share_method;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getElement_id() {
        return this.element_id;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getElement_name() {
        return this.element_name;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getElement_content() {
        return this.element_content;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getElement_type() {
        return this.element_type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReferrer_title() {
        return this.referrer_title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl_path() {
        return this.url_path;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNetwork_type() {
        return this.network_type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Float getEvent_duration() {
        return this.event_duration;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLatest_scene() {
        return this.latest_scene;
    }

    public final ExtDataEventInfo copy(String distinct_id, String referrer, String referrer_title, String title, String url, String url_path, String network_type, Float event_duration, String latest_scene, String scene, Integer share_depth, String share_method, String element_id, String element_name, String element_content, String element_type) {
        Intrinsics.checkParameterIsNotNull(distinct_id, "distinct_id");
        Intrinsics.checkParameterIsNotNull(network_type, "network_type");
        return new ExtDataEventInfo(distinct_id, referrer, referrer_title, title, url, url_path, network_type, event_duration, latest_scene, scene, share_depth, share_method, element_id, element_name, element_content, element_type);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtDataEventInfo)) {
            return false;
        }
        ExtDataEventInfo extDataEventInfo = (ExtDataEventInfo) other;
        return Intrinsics.areEqual(this.distinct_id, extDataEventInfo.distinct_id) && Intrinsics.areEqual(this.referrer, extDataEventInfo.referrer) && Intrinsics.areEqual(this.referrer_title, extDataEventInfo.referrer_title) && Intrinsics.areEqual(this.title, extDataEventInfo.title) && Intrinsics.areEqual(this.url, extDataEventInfo.url) && Intrinsics.areEqual(this.url_path, extDataEventInfo.url_path) && Intrinsics.areEqual(this.network_type, extDataEventInfo.network_type) && Intrinsics.areEqual((Object) this.event_duration, (Object) extDataEventInfo.event_duration) && Intrinsics.areEqual(this.latest_scene, extDataEventInfo.latest_scene) && Intrinsics.areEqual(this.scene, extDataEventInfo.scene) && Intrinsics.areEqual(this.share_depth, extDataEventInfo.share_depth) && Intrinsics.areEqual(this.share_method, extDataEventInfo.share_method) && Intrinsics.areEqual(this.element_id, extDataEventInfo.element_id) && Intrinsics.areEqual(this.element_name, extDataEventInfo.element_name) && Intrinsics.areEqual(this.element_content, extDataEventInfo.element_content) && Intrinsics.areEqual(this.element_type, extDataEventInfo.element_type);
    }

    public final String getDistinct_id() {
        return this.distinct_id;
    }

    public final String getElement_content() {
        return this.element_content;
    }

    public final String getElement_id() {
        return this.element_id;
    }

    public final String getElement_name() {
        return this.element_name;
    }

    public final String getElement_type() {
        return this.element_type;
    }

    public final Float getEvent_duration() {
        return this.event_duration;
    }

    public final String getLatest_scene() {
        return this.latest_scene;
    }

    public final String getNetwork_type() {
        return this.network_type;
    }

    public final String getReferrer() {
        return this.referrer;
    }

    public final String getReferrer_title() {
        return this.referrer_title;
    }

    public final String getScene() {
        return this.scene;
    }

    public final Integer getShare_depth() {
        return this.share_depth;
    }

    public final String getShare_method() {
        return this.share_method;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrl_path() {
        return this.url_path;
    }

    public int hashCode() {
        String str = this.distinct_id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.referrer;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.referrer_title;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.url;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.url_path;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.network_type;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Float f = this.event_duration;
        int iHashCode8 = (iHashCode7 + (f != null ? f.hashCode() : 0)) * 31;
        String str8 = this.latest_scene;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.scene;
        int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        Integer num = this.share_depth;
        int iHashCode11 = (iHashCode10 + (num != null ? num.hashCode() : 0)) * 31;
        String str10 = this.share_method;
        int iHashCode12 = (iHashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.element_id;
        int iHashCode13 = (iHashCode12 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.element_name;
        int iHashCode14 = (iHashCode13 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.element_content;
        int iHashCode15 = (iHashCode14 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.element_type;
        return iHashCode15 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toJson() {
        String json = INSTANCE.getExtGSon$finapplet_release().toJson(this);
        Intrinsics.checkExpressionValueIsNotNull(json, "extGSon.toJson(this)");
        return json;
    }

    public String toString() {
        return "ExtDataEventInfo(distinct_id=" + this.distinct_id + ", referrer=" + this.referrer + ", referrer_title=" + this.referrer_title + ", title=" + this.title + ", url=" + this.url + ", url_path=" + this.url_path + ", network_type=" + this.network_type + ", event_duration=" + this.event_duration + ", latest_scene=" + this.latest_scene + ", scene=" + this.scene + ", share_depth=" + this.share_depth + ", share_method=" + this.share_method + ", element_id=" + this.element_id + ", element_name=" + this.element_name + ", element_content=" + this.element_content + ", element_type=" + this.element_type + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeString(this.distinct_id);
        parcel.writeString(this.referrer);
        parcel.writeString(this.referrer_title);
        parcel.writeString(this.title);
        parcel.writeString(this.url);
        parcel.writeString(this.url_path);
        parcel.writeString(this.network_type);
        parcel.writeValue(this.event_duration);
        parcel.writeString(this.latest_scene);
        parcel.writeString(this.scene);
        parcel.writeValue(this.share_depth);
        parcel.writeString(this.share_method);
        parcel.writeString(this.element_id);
        parcel.writeString(this.element_name);
        parcel.writeString(this.element_content);
        parcel.writeString(this.element_type);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtDataEventInfo(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string, "parcel.readString()!!");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        if (string7 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string7, "parcel.readString()!!");
        Object value = parcel.readValue(Float.TYPE.getClassLoader());
        Float f = (Float) (value instanceof Float ? value : null);
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        Object value2 = parcel.readValue(Integer.TYPE.getClassLoader());
        this(string, string2, string3, string4, string5, string6, string7, f, string8, string9, (Integer) (value2 instanceof Integer ? value2 : null), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
    }
}
