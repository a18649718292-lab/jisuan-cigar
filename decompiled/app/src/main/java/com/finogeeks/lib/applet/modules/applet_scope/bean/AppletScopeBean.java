package com.finogeeks.lib.applet.modules.applet_scope.bean;

import android.app.Application;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.huawei.hms.network.embedded.k;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppletScopeBean.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 52\u00020\u0001:\u000256B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ,\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003H\u0002J\u0010\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010)\u001a\u00020\tJ\u0006\u0010*\u001a\u00020\u0013J\u0006\u0010+\u001a\u00020\u0013J\u0006\u0010,\u001a\u00020\u0013J\u0006\u0010-\u001a\u00020\u0013J\u0006\u0010.\u001a\u00020\u0013J\u000e\u0010/\u001a\u0002002\u0006\u0010\b\u001a\u00020\tJ\u0019\u00101\u001a\u0002002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0017HÖ\u0001R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "Landroid/os/Parcelable;", "scope", "", "scopeName", ProtocolActivity.EXTRA_TITLE, "desc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "status", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;)V", "customDesc", "customDetail", "getCustomDetail$finapplet_release", "()Ljava/lang/String;", "setCustomDetail$finapplet_release", "(Ljava/lang/String;)V", "customName", k.g, "", "Ljava/lang/Boolean;", "getScope", "describeContents", "", "getDesc", f.X, "Landroid/content/Context;", "getDetailDesc", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "privacySetting", "Lcom/finogeeks/lib/applet/rest/model/PrivacySetting;", "useLocalDesc", "appJson", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "getLocalDetailDesc", "getPermissionConfigDesc", "getScopeName", "getStatus", "isAllow", "isAllowWhenUsing", "isDisallow", "isLocationBackgroundScope", "isLocationScope", "setStatus", "", "writeToParcel", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "Status", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeBean implements Parcelable {
    private String customDesc;
    private /* synthetic */ String customDetail;
    private String customName;
    private Boolean enable;
    private final String scope;
    private Status status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SCOPE_USERINFO = "scope.userInfo";
    public static final String SCOPE_USER_LOCATION = "scope.userLocation";
    public static final String SCOPE_USER_LOCATION_BACKGROUND = "scope.userLocationBackground";
    public static final String SCOPE_RECORD = "scope.record";
    public static final String SCOPE_WRITE_PHOTOS_ALBUM = "scope.writePhotosAlbum";
    public static final String SCOPE_CAMERA = "scope.camera";
    public static final String SCOPE_BLUETOOTH = "scope.bluetooth";
    public static final String SCOPE_CONTACT = "scope.addPhoneContact";
    public static final String SCOPE_PHONE_NUMBER = "scope.getPhoneNumber";
    public static final String SCOPE_ADD_CALENDAR = "scope.addPhoneCalendar";
    private static final List<String> INTERNAL_SCOPE_LIST = CollectionsKt.listOf((Object[]) new String[]{SCOPE_USERINFO, SCOPE_USER_LOCATION, SCOPE_USER_LOCATION_BACKGROUND, SCOPE_RECORD, SCOPE_WRITE_PHOTOS_ALBUM, SCOPE_CAMERA, SCOPE_BLUETOOTH, SCOPE_CONTACT, SCOPE_PHONE_NUMBER, SCOPE_ADD_CALENDAR});
    public static final Parcelable.Creator CREATOR = new Creator();

    /* JADX INFO: compiled from: AppletScopeBean.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0005H\u0007J\u0014\u0010\u001a\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0007R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Companion;", "", "()V", "INTERNAL_SCOPE_LIST", "", "", "INTERNAL_SCOPE_LIST$annotations", "getINTERNAL_SCOPE_LIST", "()Ljava/util/List;", "SCOPE_ADD_CALENDAR", "SCOPE_BLUETOOTH", "SCOPE_CAMERA", "SCOPE_CONTACT", "SCOPE_PHONE_NUMBER", "SCOPE_RECORD", "SCOPE_USERINFO", "SCOPE_USER_LOCATION", "SCOPE_USER_LOCATION_BACKGROUND", "SCOPE_WRITE_PHOTOS_ALBUM", "combineLocationScopeStatus", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "locationScopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "locationBackgroundScopeBean", "getBean", "scope", "getCombineLocationScopeStatus", "scopeList", "scopeToPermissionId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void INTERNAL_SCOPE_LIST$annotations() {
        }

        public final Status combineLocationScopeStatus(AppletScopeBean locationScopeBean, AppletScopeBean locationBackgroundScopeBean) {
            if (locationScopeBean == null && locationBackgroundScopeBean == null) {
                return Status.DISALLOW;
            }
            if (locationScopeBean != null && locationBackgroundScopeBean == null) {
                return locationScopeBean.isAllow() ? Status.ALLOW_WHEN_USING : locationScopeBean.getStatus();
            }
            if (locationScopeBean == null && locationBackgroundScopeBean != null) {
                return locationBackgroundScopeBean.getStatus();
            }
            if (locationScopeBean == null) {
                Intrinsics.throwNpe();
            }
            if (locationBackgroundScopeBean == null) {
                Intrinsics.throwNpe();
            }
            if (locationBackgroundScopeBean.isAllow() || locationBackgroundScopeBean.isAllowWhenUsing()) {
                return locationBackgroundScopeBean.getStatus();
            }
            return locationScopeBean.isAllow() ? Status.ALLOW_WHEN_USING : Status.DISALLOW;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public final AppletScopeBean getBean(String scope) {
            Intrinsics.checkParameterIsNotNull(scope, "scope");
            Status status = null;
            Object[] objArr = 0;
            switch (scope.hashCode()) {
                case -1750762604:
                    if (!scope.equals(AppletScopeBean.SCOPE_BLUETOOTH)) {
                        return null;
                    }
                    break;
                case -757209093:
                    if (!scope.equals(AppletScopeBean.SCOPE_PHONE_NUMBER)) {
                        return null;
                    }
                    break;
                case -653473286:
                    if (!scope.equals(AppletScopeBean.SCOPE_USER_LOCATION)) {
                        return null;
                    }
                    break;
                case -21617665:
                    if (!scope.equals(AppletScopeBean.SCOPE_CAMERA)) {
                        return null;
                    }
                    break;
                case 411225387:
                    if (!scope.equals(AppletScopeBean.SCOPE_RECORD)) {
                        return null;
                    }
                    break;
                case 421939912:
                    if (!scope.equals(AppletScopeBean.SCOPE_USER_LOCATION_BACKGROUND)) {
                        return null;
                    }
                    break;
                case 583039347:
                    if (!scope.equals(AppletScopeBean.SCOPE_USERINFO)) {
                        return null;
                    }
                    break;
                case 934308869:
                    if (!scope.equals(AppletScopeBean.SCOPE_ADD_CALENDAR)) {
                        return null;
                    }
                    break;
                case 986629481:
                    if (!scope.equals(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM)) {
                        return null;
                    }
                    break;
                case 1403059833:
                    if (!scope.equals(AppletScopeBean.SCOPE_CONTACT)) {
                        return null;
                    }
                    break;
                default:
                    return null;
            }
            return new AppletScopeBean(scope, status, 2, (DefaultConstructorMarker) (objArr == true ? 1 : 0));
        }

        public final Status getCombineLocationScopeStatus(List<AppletScopeBean> scopeList) {
            Intrinsics.checkParameterIsNotNull(scopeList, "scopeList");
            AppletScopeBean appletScopeBean = null;
            AppletScopeBean appletScopeBean2 = null;
            for (AppletScopeBean appletScopeBean3 : scopeList) {
                if (appletScopeBean3.isLocationScope()) {
                    appletScopeBean = appletScopeBean3;
                } else if (appletScopeBean3.isLocationBackgroundScope()) {
                    appletScopeBean2 = appletScopeBean3;
                }
            }
            return combineLocationScopeStatus(appletScopeBean, appletScopeBean2);
        }

        public final List<String> getINTERNAL_SCOPE_LIST() {
            return AppletScopeBean.INTERNAL_SCOPE_LIST;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:28:0x005f A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:31:0x006a A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x0078 A[ORIG_RETURN, RETURN] */
        @JvmStatic
        public final String scopeToPermissionId(String scope) {
            Intrinsics.checkParameterIsNotNull(scope, "scope");
            switch (scope) {
                case "scope.bluetooth":
                    return UserMessageType.BLUETOOTH;
                case "scope.getPhoneNumber":
                    return UserMessageType.USER_MES;
                case "scope.userLocation":
                    return UserMessageType.LOCATION_MES;
                case "scope.camera":
                    return UserMessageType.CAMERA;
                case "scope.record":
                    return UserMessageType.MICROPHONE;
                case "scope.userLocationBackground":
                    return UserMessageType.LOCATION_MES;
                case "scope.userInfo":
                    return UserMessageType.USER_MES;
                case "scope.addPhoneCalendar":
                    return UserMessageType.CALENDAR;
                case "scope.writePhotosAlbum":
                    return UserMessageType.PHOTO_ALBUM;
                case "scope.addPhoneContact":
                    return UserMessageType.ADDRESS_BOOK;
                default:
                    return "UNKNOWN";
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel in) {
            Intrinsics.checkParameterIsNotNull(in, "in");
            return new AppletScopeBean(in.readString(), (Status) Enum.valueOf(Status.class, in.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new AppletScopeBean[i];
        }
    }

    /* JADX INFO: compiled from: AppletScopeBean.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "", "(Ljava/lang/String;I)V", "isAllow", "", "isAllowWhenUsing", "isAtLeastAllowWhenUsing", "isDisallow", "UNSET", "DISALLOW", "ALLOW_WHEN_USING", "ALLOW", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum Status {
        UNSET,
        DISALLOW,
        ALLOW_WHEN_USING,
        ALLOW;

        public final boolean isAllow() {
            return this == ALLOW;
        }

        public final boolean isAllowWhenUsing() {
            return this == ALLOW_WHEN_USING;
        }

        public final boolean isAtLeastAllowWhenUsing() {
            return compareTo(ALLOW_WHEN_USING) >= 0;
        }

        public final boolean isDisallow() {
            return this == DISALLOW;
        }
    }

    public AppletScopeBean(String scope, Status status) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(status, "status");
        this.scope = scope;
        this.status = status;
    }

    @JvmStatic
    public static final AppletScopeBean getBean(String str) {
        return INSTANCE.getBean(str);
    }

    public static final List<String> getINTERNAL_SCOPE_LIST() {
        return INTERNAL_SCOPE_LIST;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final String getLocalDetailDesc(Context context) {
        String str = this.scope;
        switch (str) {
            case "scope.bluetooth":
                String string = context.getString(R.string.fat_bluetooth_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…etooth_usage_description)");
                return string;
            case "scope.getPhoneNumber":
                String string2 = context.getString(R.string.fat_phonenumber_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.stri…number_usage_description)");
                return string2;
            case "scope.userLocation":
                String string3 = context.getString(R.string.fat_location_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string3, "context.getString(R.stri…cation_usage_description)");
                return string3;
            case "scope.camera":
                String string4 = context.getString(R.string.fat_camera_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string4, "context.getString(R.stri…camera_usage_description)");
                return string4;
            case "scope.record":
                String string5 = context.getString(R.string.fat_microphone_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string5, "context.getString(R.stri…ophone_usage_description)");
                return string5;
            case "scope.userLocationBackground":
                String string6 = context.getString(R.string.fat_backgroundlocation_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string6, "context.getString(R.stri…cation_usage_description)");
                return string6;
            case "scope.userInfo":
                String string7 = context.getString(R.string.fat_userprofile_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string7, "context.getString(R.stri…rofile_usage_description)");
                return string7;
            case "scope.addPhoneCalendar":
                String string8 = context.getString(R.string.fat_calendar_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string8, "context.getString(R.stri…lendar_usage_description)");
                return string8;
            case "scope.writePhotosAlbum":
                String string9 = context.getString(R.string.fat_photolibrary_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string9, "context.getString(R.stri…ibrary_usage_description)");
                return string9;
            case "scope.addPhoneContact":
                String string10 = context.getString(R.string.fat_addressbook_usage_description);
                Intrinsics.checkExpressionValueIsNotNull(string10, "context.getString(R.stri…ssbook_usage_description)");
                return string10;
            default:
                if (str.equals(SCOPE_BLUETOOTH)) {
                    String string11 = context.getString(R.string.fat_bluetooth_usage_description);
                    Intrinsics.checkExpressionValueIsNotNull(string11, "context.getString(R.stri…etooth_usage_description)");
                    return string11;
                }
                return "";
        }
    }

    private final String getPermissionConfigDesc(String appJson) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = new JSONObject(appJson).optJSONObject("permission");
        if (q.b(jSONObjectOptJSONObject)) {
            return "";
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(this.scope) : null;
        return (q.b(jSONObjectOptJSONObject2) || jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("desc")) == null) ? "" : strOptString;
    }

    @JvmStatic
    public static final String scopeToPermissionId(String str) {
        return INSTANCE.scopeToPermissionId(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: getCustomDetail$finapplet_release, reason: from getter */
    public final String getCustomDetail() {
        return this.customDetail;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String getDesc(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        String str = this.scope;
        switch (str.hashCode()) {
            case -1750762604:
                if (str.equals(SCOPE_BLUETOOTH)) {
                    return context.getString(R.string.fin_applet_permission_tip_bluetooth);
                }
                break;
            case -757209093:
                if (str.equals(SCOPE_PHONE_NUMBER)) {
                    return context.getString(R.string.fin_applet_permission_tip_phone_number);
                }
                break;
            case -653473286:
                if (str.equals(SCOPE_USER_LOCATION)) {
                    return context.getString(R.string.fin_applet_permission_tip_location);
                }
                break;
            case -21617665:
                if (str.equals(SCOPE_CAMERA)) {
                    return context.getString(R.string.fin_applet_permission_tip_camera);
                }
                break;
            case 411225387:
                if (str.equals(SCOPE_RECORD)) {
                    return context.getString(R.string.fin_applet_permission_tip_record);
                }
                break;
            case 421939912:
                if (str.equals(SCOPE_USER_LOCATION_BACKGROUND)) {
                    return context.getString(R.string.fin_applet_permission_tip_location);
                }
                break;
            case 583039347:
                if (str.equals(SCOPE_USERINFO)) {
                    return context.getString(R.string.fin_applet_permission_tip_user_info);
                }
                break;
            case 934308869:
                if (str.equals(SCOPE_ADD_CALENDAR)) {
                    return context.getString(R.string.fin_applet_permission_tip_add_calendar);
                }
                break;
            case 986629481:
                if (str.equals(SCOPE_WRITE_PHOTOS_ALBUM)) {
                    return context.getString(R.string.fin_applet_permission_tip_storage_write);
                }
                break;
            case 1403059833:
                if (str.equals(SCOPE_CONTACT)) {
                    return context.getString(R.string.fin_applet_permission_tip_contact);
                }
                break;
        }
        return this.customDesc;
    }

    public final String getDetailDesc(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return getDetailDesc(host.getL(), host.getFinAppConfig(), host.getC());
    }

    public final String getScope() {
        return this.scope;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String getScopeName(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        String str = this.scope;
        switch (str.hashCode()) {
            case -1750762604:
                if (str.equals(SCOPE_BLUETOOTH)) {
                    return context.getString(R.string.fin_applet_scope_bluetooth);
                }
                break;
            case -757209093:
                if (str.equals(SCOPE_PHONE_NUMBER)) {
                    return context.getString(R.string.fin_applet_scope_phone);
                }
                break;
            case -653473286:
                if (str.equals(SCOPE_USER_LOCATION)) {
                    return context.getString(R.string.fin_applet_scope_location);
                }
                break;
            case -21617665:
                if (str.equals(SCOPE_CAMERA)) {
                    return context.getString(R.string.fin_applet_scope_camera);
                }
                break;
            case 411225387:
                if (str.equals(SCOPE_RECORD)) {
                    return context.getString(R.string.fin_applet_scope_microphone);
                }
                break;
            case 421939912:
                if (str.equals(SCOPE_USER_LOCATION_BACKGROUND)) {
                    return context.getString(R.string.fin_applet_scope_location);
                }
                break;
            case 583039347:
                if (str.equals(SCOPE_USERINFO)) {
                    return context.getString(R.string.fin_applet_scope_userinfo);
                }
                break;
            case 934308869:
                if (str.equals(SCOPE_ADD_CALENDAR)) {
                    return context.getString(R.string.fin_applet_scope_add_calendar);
                }
                break;
            case 986629481:
                if (str.equals(SCOPE_WRITE_PHOTOS_ALBUM)) {
                    return context.getString(R.string.fin_applet_scope_album);
                }
                break;
            case 1403059833:
                if (str.equals(SCOPE_CONTACT)) {
                    return context.getString(R.string.fin_applet_scope_contact);
                }
                break;
        }
        return this.customName;
    }

    public final Status getStatus() {
        if (!isLocationBackgroundScope()) {
            if (Intrinsics.areEqual((Object) this.enable, (Object) true)) {
                return Status.ALLOW;
            }
            if (h.a(this.enable)) {
                return Status.DISALLOW;
            }
        }
        return this.status;
    }

    public final boolean isAllow() {
        return getStatus() == Status.ALLOW;
    }

    public final boolean isAllowWhenUsing() {
        return getStatus() == Status.ALLOW_WHEN_USING;
    }

    public final boolean isDisallow() {
        return getStatus() == Status.DISALLOW;
    }

    public final boolean isLocationBackgroundScope() {
        return Intrinsics.areEqual(this.scope, SCOPE_USER_LOCATION_BACKGROUND);
    }

    public final boolean isLocationScope() {
        return Intrinsics.areEqual(this.scope, SCOPE_USER_LOCATION);
    }

    public final void setCustomDetail$finapplet_release(String str) {
        this.customDetail = str;
    }

    public final void setStatus(Status status) {
        Intrinsics.checkParameterIsNotNull(status, "status");
        if (status == Status.UNSET) {
            throw new IllegalArgumentException("status should not be Status.UNSET");
        }
        if (status == Status.ALLOW_WHEN_USING && !isLocationBackgroundScope()) {
            throw new IllegalArgumentException("Status.ALLOW_WHEN_USING only can set to scope.userLocationBackground");
        }
        this.enable = null;
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeString(this.scope);
        parcel.writeString(this.status.name());
    }

    public /* synthetic */ AppletScopeBean(String str, Status status, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? Status.UNSET : status);
    }

    public final String getDetailDesc(Context context, FinAppConfig finAppConfig, FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        if (!finAppConfig.isShowPrivacyInfoWhenRequestSystemPermission()) {
            return null;
        }
        StoreManager.a aVar = StoreManager.n;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
        }
        com.finogeeks.lib.applet.d.filestore.h hVarC = StoreManager.a.a(aVar, (Application) applicationContext, false, 2, null).c();
        String appId = finAppInfo.getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        return getDetailDesc(context, hVarC.e(appId), finAppConfig.getAuthDescStrategy() == 1, finAppInfo.getAppJson());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppletScopeBean(String scope, String scopeName, String title, String desc) {
        this(scope, Status.UNSET);
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(scopeName, "scopeName");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        this.customName = scopeName;
        this.customDesc = title;
        this.customDetail = desc;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bd  */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1067)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    public final java.lang.String getDetailDesc(android.content.Context r3, com.finogeeks.lib.applet.p012rest.model.PrivacySetting r4, boolean r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean.getDetailDesc(android.content.Context, com.finogeeks.lib.applet.rest.model.PrivacySetting, boolean, java.lang.String):java.lang.String");
    }
}
