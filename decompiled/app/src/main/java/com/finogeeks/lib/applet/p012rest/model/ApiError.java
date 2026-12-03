package com.finogeeks.lib.applet.p012rest.model;

import android.content.Context;
import android.util.ArrayMap;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.huawei.hms.feature.dynamic.b;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ApiError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÂ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010 \u001a\u00020\u0006HÖ\u0001J\b\u0010!\u001a\u00020\u001aH\u0002J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0006H\u0002J\u000e\u0010$\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u0006J\t\u0010&\u001a\u00020\u0003HÖ\u0001J(\u0010'\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\u0006R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/ApiError;", "", b.h, "", f.U, "localCode", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "bodyError", "getBodyError", "()Ljava/lang/String;", "setBodyError", "(Ljava/lang/String;)V", "getErrcode", "getError", "errorCode", "getErrorCode", "()I", "errorMsg", "getErrorMsg", "statusCode", "component1", "component2", "component3", "copy", "equals", "", "other", "getErrorLocalCode", f.X, "Landroid/content/Context;", "getErrorTitle", "hashCode", "isLocalError", "isTranslateCode", "translateCode", "setHttpStatusCode", "", "toString", "translateSpecificError", "needTranslateCode", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ApiError {
    private String bodyError;
    private final String errcode;
    private final String error;
    private int localCode;
    private int statusCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "ApiError";
    private static final ArrayMap<Integer, Error> ERROR_TITLE_MAP = new ArrayMap<>();
    private static final Integer[] NEED_ALERT_CODES = {Integer.valueOf(Error.ErrorCodeAppIdNotFound), Integer.valueOf(Error.ErrorCodeServiceUnavailable), Integer.valueOf(Error.ErrorCodeAppPayExpire), Integer.valueOf(Error.ErrorCodeAppIsForbidden), Integer.valueOf(Error.ErrorCodeAppBindNotFound), Integer.valueOf(Error.ErrorCodeAppCooperationTerminated), Integer.valueOf(Error.ErrorCodeAppNotAssBind), Integer.valueOf(Error.ErrorCodeAppBindIsForbidden), Integer.valueOf(Error.ErrorCodeAppBindPayExpire), Integer.valueOf(Error.ErrorCodeAppOrganStatusInvalid), Integer.valueOf(Error.ErrorCodeBasicNotExist), Integer.valueOf(Error.ErrorCodeMopSdkFingerprintCheckFail), Integer.valueOf(Error.ErrorCodeAppLicenseInvalidErr)};

    /* JADX INFO: compiled from: ApiError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0012\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0011J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005J\u0018\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/ApiError$Companion;", "", "()V", "ERROR_TITLE_MAP", "Landroid/util/ArrayMap;", "", "Lcom/finogeeks/lib/applet/model/Error;", "NEED_ALERT_CODES", "", "[Ljava/lang/Integer;", "TAG", "", "kotlin.jvm.PlatformType", "convert", "Lcom/finogeeks/lib/applet/rest/model/ApiError;", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "bodyError", "responseCode", "getError", f.X, "Landroid/content/Context;", b.h, "getTitleError", "localCode", "isNeedAlert", "", "errorLocalCode", "withError", f.U, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ ApiError withError$default(Companion companion, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = Error.ErrorCodeUnknown;
            }
            return companion.withError(str, i);
        }

        public final ApiError convert(l<?> response) {
            Intrinsics.checkParameterIsNotNull(response, "response");
            d0 d0VarC = response.c();
            return convert(u.g(d0VarC != null ? d0VarC.r() : null), response.b());
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:130:0x0468  */
        /* JADX WARN: Code duplicated, block: B:143:0x04e8  */
        public final Error getError(Context context, String errcode) {
            FinAppConfig finAppConfig;
            String localResString;
            String localResString2;
            int i;
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(errcode, "errcode");
            if (FinAppEnv.INSTANCE.isAppletProcess()) {
                finAppConfig = FinAppEnv.INSTANCE.getFinAppConfig();
            } else {
                finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                if (finAppConfig == null) {
                    Intrinsics.throwNpe();
                }
            }
            switch (errcode) {
                case "FC_BASIC_PACK_BIND_PARAM_ERROR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_request_failed_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_basic_pack_bind_param_error_msg, new Object[0]);
                    i = Error.ErrorCodeBasicPackBindParamError;
                    break;
                case "FS_BIND_NOT_FOUND":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_bind_not_found_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_bind_not_found_message, new Object[0]);
                    i = Error.ErrorCodeAppBindNotFound;
                    break;
                case "FC_TRIAL_USERID_NO_MATCH":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_trial_user_id_no_match_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_trial_user_id_no_match_message, new Object[0]);
                    i = Error.ErrorCodeTrialUseridNoMatch;
                    break;
                case "FS_ORGAN_STATUS_INVALID":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_organ_status_invalid_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_organ_status_invalid_message, new Object[0]);
                    i = Error.ErrorCodeAppOrganStatusInvalid;
                    break;
                case "FC_BASIC_PACK_BASIC_NOT_EXIST":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_basic_not_exist_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_basic_not_exist_message, new Object[0]);
                    i = Error.ErrorCodeBasicNotExist;
                    break;
                case "FS_APP_NO_AUTH_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_message, new Object[0]);
                    i = Error.ErrorCodeAppNoAuthErr;
                    break;
                case "SERVER_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_server_err_msg, new Object[0]);
                    i = Error.ErrorCodeServerErr;
                    break;
                case "FC_BASIC_PACK_DB_ERROR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_db_error_msg, new Object[0]);
                    i = Error.ErrorCodeBasicPackDbError;
                    break;
                case "PARAM_MISS_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_message, new Object[0]);
                    i = Error.ErrorCodeParamMissErr;
                    break;
                case "FC_NETDISK_PARAM_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_param_err_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_param_err_msg, new Object[0]);
                    i = Error.ErrorCodeNetDiskParamErr;
                    break;
                case "FS_LICENSE_INVALID_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_license_invalid_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_license_invalid_message, new Object[0]);
                    i = Error.ErrorCodeAppLicenseInvalidErr;
                    break;
                case "FC_NETDISK_DB_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_db_err_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_db_err_msg, new Object[0]);
                    i = Error.ErrorCodeNetDiskDBErr;
                    break;
                case "BASIC_NOT_EXIST":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_basic_not_exist_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_basic_not_exist_message, new Object[0]);
                    i = Error.ErrorCodeBasicNotExist;
                    break;
                case "FS_SIGNATURE_SDKKEY_INVAILD":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_sdkkey_invalid_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_sdkkey_invalid_message, new Object[0]);
                    i = Error.ErrorCodeSignatureSdkKeyInvalid;
                    break;
                case "FS_NOT_REVIEW_BINDING_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fat_not_access_rights, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fat_not_access_open_review_version_applet, new Object[0]);
                    i = Error.ErrorCodeNotReviewApplication;
                    break;
                case "FS_APP_NOT_ASS_BIND":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_app_not_ass_bind_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_app_not_ass_bind_message, new Object[0]);
                    i = Error.ErrorCodeAppNotAssBind;
                    break;
                case "FS_NOT_TRIAL_INFO":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_not_trial_info_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_not_trial_info_message, new Object[0]);
                    i = Error.ErrorCodeNotTrialInfo;
                    break;
                case "FS_ADMIN_AUTH_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_admin_auth_err_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_admin_auth_err_message, new Object[0]);
                    i = Error.ErrorCodeAdminAuthErr;
                    break;
                case "FS_APP_ID_NOT_FOUND":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_app_id_not_found_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_app_id_not_found_message, new Object[0]);
                    i = Error.ErrorCodeAppIdNotFound;
                    break;
                case "FC_NETDISK_ACCESS_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_access_err_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_access_err_msg, new Object[0]);
                    i = Error.ErrorCodeNetDiskAccessErr;
                    break;
                case "INVALID_SIGN_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_invalid_sign_err_msg, new Object[0]);
                    i = Error.ErrorCodeInvalidSignErr;
                    break;
                case "FS_BIND_IS_FORBIDDEN":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_bind_forbidden_message, new Object[0]);
                    i = Error.ErrorCodeAppBindIsForbidden;
                    break;
                case "FS_SYSTEM_CALL":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_system_call_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_system_call_message, new Object[0]);
                    i = Error.ErrorCodeSystemCall;
                    break;
                case "FS_QR_CODE_EXPIRED":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_qr_code_expired_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_qr_code_expired_message, new Object[0]);
                    i = Error.ErrorCodeQRCodeExpired;
                    break;
                case "FS_PRIVACY_NOT_FOUND":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_message, new Object[0]);
                    i = Error.ErrorCodePrivacyNotFound;
                    break;
                case "FC_RULE_TRIAL_USERID_NO_MATCH":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_trial_user_id_no_match_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_trial_user_id_no_match_message, new Object[0]);
                    i = Error.ErrorCodeRuleTrialUseridNoMatch;
                    break;
                case "FC_NETDISK_UPLOAD_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_upload_err_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_upload_err_msg, new Object[0]);
                    i = Error.ErrorCodeNetDiskUploadErr;
                    break;
                case "FS_COOPERATION_TERMINATED":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_cooperation_terminated_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_cooperation_terminated_message, new Object[0]);
                    i = Error.ErrorCodeAppCooperationTerminated;
                    break;
                case "FC_DEV_USERID_NO_MATCH":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_dev_userid_no_match_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_dev_userid_no_match_message, new Object[0]);
                    i = Error.ErrorCodeUserIdNoMatch;
                    break;
                case "FS_NOT_FOUND":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_message, new Object[0]);
                    i = Error.ErrorCodeFSNotFound;
                    break;
                case "FS_APP_PAY_EXPIRE":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_applet_pay_expire_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_applet_pay_expire_message, new Object[0]);
                    i = Error.ErrorCodeAppPayExpire;
                    break;
                case "APP_SEARCH_LIMIT":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_message, new Object[0]);
                    i = Error.ErrorCodeAppSearchLimit;
                    break;
                case "FS_GET_GROUP_FAILED":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_get_group_failed_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_get_group_failed_message, new Object[0]);
                    i = Error.ErrorCodeGetGroupFailed;
                    break;
                case "FS_DB_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_db_error_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_db_error_message, new Object[0]);
                    i = Error.ErrorCodeDbErr;
                    break;
                case "FS_SERVICE_UNAVAILABLE":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_unavailable_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_service_unavailable_message, new Object[0]);
                    i = Error.ErrorCodeServiceUnavailable;
                    break;
                case "FS_BIND_PAY_EXPIRE":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_bind_pay_expire_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_bind_pay_expire_message, new Object[0]);
                    i = Error.ErrorCodeAppBindPayExpire;
                    break;
                case "BIND_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_request_failed_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_bind_err_msg, new Object[0]);
                    i = Error.ErrorCodeBindErr;
                    break;
                case "FC_NETDISK_GET_RES_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_get_res_err_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_fc_netdisk_get_res_err_msg, new Object[0]);
                    i = Error.ErrorCodeNetDiskGetResErr;
                    break;
                case "FS_APP_SEQUENCE_NOT_FOUND":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_sequence_not_found_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_sequence_not_found_message, new Object[0]);
                    i = Error.ErrorCodeAppSequenceNotFound;
                    break;
                case "OVER_FRQ_LIMIT":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_frq_limit_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_frq_limit_message, new Object[0]);
                    i = Error.ErrorCodeOverFrqLimit;
                    break;
                case "FC_BASIC_PACK_SDK_VER_FORMAT_ERR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_request_failed_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_error_code_sdk_ver_format_err_msg, new Object[0]);
                    i = Error.ErrorCodeBasicPackSdkVerFormatErr;
                    break;
                case "FS_APP_IS_FORBIDDEN":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_blocked_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_blocked_message, new Object[0]);
                    i = Error.ErrorCodeAppIsForbidden;
                    break;
                case "FS_GET_DOMAIN_INFO_ERROR":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_domain_info_error_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_domain_info_error_message, new Object[0]);
                    i = Error.ErrorCodeGetDomainInfoError;
                    break;
                case "MOP_SDK_FINGERPRINT_CHECK_FAIL":
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_mop_sdk_fingerprint_check_fail_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_mop_sdk_fingerprint_check_fail_message, new Object[0]);
                    i = Error.ErrorCodeMopSdkFingerprintCheckFail;
                    break;
                default:
                    localResString = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_title, new Object[0]);
                    localResString2 = ContextKt.getLocalResString(context, R.string.fin_applet_service_exception_message, new Object[0]);
                    i = Error.ErrorCodeServiceException;
                    break;
            }
            Error error = new Error(i, u.b(localResString, finAppConfig.getAppletText()), u.b(localResString2, finAppConfig.getAppletText()));
            ApiError.ERROR_TITLE_MAP.put(Integer.valueOf(i), error);
            return error;
        }

        public final Error getTitleError(int localCode) {
            return (Error) ApiError.ERROR_TITLE_MAP.get(Integer.valueOf(localCode));
        }

        public final boolean isNeedAlert(int errorLocalCode) {
            return ArraysKt.contains(ApiError.NEED_ALERT_CODES, Integer.valueOf(errorLocalCode));
        }

        public final ApiError withError(String error, int localCode) {
            Intrinsics.checkParameterIsNotNull(error, "error");
            return new ApiError("", error, localCode);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ApiError convert(c0 response) {
            Intrinsics.checkParameterIsNotNull(response, "response");
            d0 d0VarA = response.a();
            return convert(u.g(d0VarA != null ? d0VarA.r() : null), response.d());
        }

        public final ApiError convert(String bodyError, int responseCode) {
            ApiError apiError;
            Intrinsics.checkParameterIsNotNull(bodyError, "bodyError");
            ApiError apiError2 = new ApiError("UnKnow", bodyError, 0, 4, null);
            if (StringsKt.contains$default((CharSequence) bodyError, (CharSequence) b.h, false, 2, (Object) null) && (apiError = (ApiError) u.a(bodyError, ApiError.class)) != null) {
                apiError2 = apiError;
            }
            apiError2.setHttpStatusCode(responseCode);
            apiError2.setBodyError(u.g(bodyError));
            return apiError2;
        }
    }

    public ApiError(String errcode, String error, int i) {
        Intrinsics.checkParameterIsNotNull(errcode, "errcode");
        Intrinsics.checkParameterIsNotNull(error, "error");
        this.errcode = errcode;
        this.error = error;
        this.localCode = i;
        this.bodyError = "";
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final int getLocalCode() {
        return this.localCode;
    }

    public static /* synthetic */ ApiError copy$default(ApiError apiError, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = apiError.errcode;
        }
        if ((i2 & 2) != 0) {
            str2 = apiError.error;
        }
        if ((i2 & 4) != 0) {
            i = apiError.localCode;
        }
        return apiError.copy(str, str2, i);
    }

    private final boolean isLocalError() {
        return this.errcode.length() == 0;
    }

    private final boolean isTranslateCode(Context context, int translateCode) {
        return getErrorLocalCode(context) == translateCode;
    }

    public static /* synthetic */ ApiError translateSpecificError$default(ApiError apiError, int i, String str, Context context, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = Error.ErrorCodeServiceException;
        }
        return apiError.translateSpecificError(i, str, context, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrcode() {
        return this.errcode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final ApiError copy(String errcode, String error, int localCode) {
        Intrinsics.checkParameterIsNotNull(errcode, "errcode");
        Intrinsics.checkParameterIsNotNull(error, "error");
        return new ApiError(errcode, error, localCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiError)) {
            return false;
        }
        ApiError apiError = (ApiError) other;
        return Intrinsics.areEqual(this.errcode, apiError.errcode) && Intrinsics.areEqual(this.error, apiError.error) && this.localCode == apiError.localCode;
    }

    public final String getBodyError() {
        return this.bodyError;
    }

    public final String getErrcode() {
        return this.errcode;
    }

    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: getErrorCode, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    public final int getErrorLocalCode(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return isLocalError() ? this.localCode : INSTANCE.getError(context, this.errcode).getErrCode();
    }

    public final String getErrorMsg() {
        return u.a(this.error, null, 1, null);
    }

    public final String getErrorTitle(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return u.a(isLocalError() ? "" : INSTANCE.getError(context, this.errcode).getTitle(), null, 1, null);
    }

    public int hashCode() {
        String str = this.errcode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.error;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.localCode;
    }

    public final void setBodyError(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.bodyError = str;
    }

    public final void setHttpStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String toString() {
        return "ApiError(errcode=" + this.errcode + ", error=" + this.error + ", localCode=" + this.localCode + ")";
    }

    public final ApiError translateSpecificError(int localCode, String errorMsg, Context context, int needTranslateCode) {
        Intrinsics.checkParameterIsNotNull(errorMsg, "errorMsg");
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!isTranslateCode(context, needTranslateCode)) {
            return this;
        }
        ApiError apiErrorWithError = INSTANCE.withError(errorMsg, localCode);
        apiErrorWithError.bodyError = this.bodyError;
        apiErrorWithError.setHttpStatusCode(this.statusCode);
        return apiErrorWithError;
    }

    public final String getErrorMsg(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return u.a(isLocalError() ? getErrorMsg() : INSTANCE.getError(context, this.errcode).getMessage(), null, 1, null);
    }

    public /* synthetic */ ApiError(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? Error.ErrorCodeUnknown : i);
    }
}
