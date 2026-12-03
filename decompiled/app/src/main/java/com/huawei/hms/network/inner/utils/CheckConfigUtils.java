package com.huawei.hms.network.inner.utils;

import android.text.TextUtils;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.umeng.analytics.pro.dn;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CheckConfigUtils {

    public static final class Constants {
        public static final String HTTP_1_1 = "http/1.1";
        public static final String HTTP_2 = "h2";
        public static final int MAX_CONNECTION_ATTEMPT_DELAY = 2000;
        public static final int MAX_DNS_RESULT_TTL = 86400;
        public static final int MAX_REQUEST_DISCRETE_TIME = 3000;
        public static final int MAX_RETRY_AFTER_TIME = 8000;
        public static final int MAX_RETRY_WAITING_TIME = 8000;
        public static final int MIN_CALL_TIMEOUT = 20;
        public static final int MIN_CONNECTION_ATTEMPT_DELAY = 100;
        public static final int MIN_CONNECT_TIMEOUT = 1000;
        public static final int MIN_DNS_RESULT_TTL = 60;
        public static final int ZERO = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:162:0x01e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean checkIsCorrect(String str, Object obj) {
        byte b;
        String strValueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
        str.hashCode();
        switch (str.hashCode()) {
            case -2109981599:
                if (!str.equals(PolicyNetworkService.RequestConstants.WRITE_TIMEOUT)) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -2031506344:
                if (!str.equals(PolicyNetworkService.RequestConstants.READ_TIMEOUT)) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1811966503:
                if (!str.equals(PolicyNetworkService.ClientConstants.ENABLE_PLAINTEXT_URL_PATH)) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1572121518:
                if (!str.equals(PolicyNetworkService.RequestConstants.PING_INTERVAL)) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -1262348183:
                if (!str.equals(PolicyNetworkService.RequestConstants.CONNECT_EMPTY_BODY)) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case -1257502875:
                if (!str.equals(PolicyNetworkService.GlobalConstants.ENABLE_PRIVACY_POLICY)) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case -1185147479:
                if (!str.equals(PolicyNetworkService.ClientConstants.FOLLOW_REDIRECTS)) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -1045087210:
                if (!str.equals(PolicyNetworkService.ClientConstants.TRAFFIC_CLASS)) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -689784472:
                if (!str.equals(PolicyNetworkService.RequestConstants.MAX_REQUEST_DISCRETE_TIME)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -516324064:
                if (!str.equals(PolicyNetworkService.RequestConstants.CALL_TIMEOUT)) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -343912796:
                if (!str.equals(PolicyNetworkService.RequestConstants.RETRY_TIME)) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -301427323:
                if (!str.equals(PolicyNetworkService.GlobalConstants.ENABLE_HTTPDNS)) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case -283391380:
                if (!str.equals(PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT)) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case -101891586:
                if (!str.equals(PolicyNetworkService.RequestConstants.ENABLE_CONCURRENT_CONNECT)) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case 24897867:
                if (!str.equals(PolicyNetworkService.GlobalConstants.CONNECT_KEEP_ALIVE_DURATION)) {
                    b = -1;
                } else {
                    b = dn.l;
                }
                break;
            case 36667665:
                if (!str.equals(PolicyNetworkService.RequestConstants.MAX_RETRY_WAITING_TIME)) {
                    b = -1;
                } else {
                    b = dn.m;
                }
                break;
            case 334958086:
                if (!str.equals(PolicyNetworkService.RequestConstants.CONCURRENT_CONNECT_DELAY)) {
                    b = -1;
                } else {
                    b = dn.n;
                }
                break;
            case 711202959:
                if (!str.equals(PolicyNetworkService.GlobalConstants.CONNECT_POOL_SIZE)) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 829138776:
                if (!str.equals(PolicyNetworkService.GlobalConstants.ENABLE_ALLLINK_DELAY_ANALYSIS)) {
                    b = -1;
                } else {
                    b = 18;
                }
                break;
            case 963591750:
                if (!str.equals(PolicyNetworkService.RequestConstants.METRICS_DATA)) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 1221718978:
                if (!str.equals(PolicyNetworkService.RequestConstants.ENABLE_TRAFFIC_CONTROL_WITH_429)) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case 1364016192:
                if (!str.equals(PolicyNetworkService.GlobalConstants.DNS_RESULT_TTL)) {
                    b = -1;
                } else {
                    b = 21;
                }
                break;
            case 1706988163:
                if (!str.equals(PolicyNetworkService.GlobalConstants.ENABLE_IPV6)) {
                    b = -1;
                } else {
                    b = 22;
                }
                break;
            case 1896258216:
                if (!str.equals(PolicyNetworkService.ClientConstants.DISABLE_WEAKNETWORK_RETRY)) {
                    b = -1;
                } else {
                    b = 23;
                }
                break;
            case 1920152635:
                if (!str.equals(PolicyNetworkService.ClientConstants.SUPPORT_PROTOCOLS)) {
                    b = -1;
                } else {
                    b = 24;
                }
                break;
            case 1968870966:
                if (!str.equals(PolicyNetworkService.ClientConstants.FOLLOW_SSL_REDIRECTS)) {
                    b = -1;
                } else {
                    b = 25;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 14:
            case 17:
                if (StringUtils.stringToInteger(strValueOf, -1) > 0) {
                    return true;
                }
                return false;
            case 2:
            case 4:
            case 5:
            case 6:
            case 11:
            case 13:
            case 18:
            case 20:
            case 22:
            case 23:
            case 25:
                if (isBoolean(strValueOf)) {
                    return true;
                }
                return false;
            case 3:
            case 10:
                if (StringUtils.stringToInteger(strValueOf, -1) >= 0) {
                    return true;
                }
                return false;
            case 7:
                int iStringToInteger = StringUtils.stringToInteger(strValueOf, -1);
                if (iStringToInteger < 0 || iStringToInteger > 255) {
                    return false;
                }
                return true;
            case 8:
                int iStringToInteger2 = StringUtils.stringToInteger(strValueOf, -1);
                if (iStringToInteger2 < 0 || iStringToInteger2 > 3000) {
                    return false;
                }
                return true;
            case 9:
                int iStringToInteger3 = StringUtils.stringToInteger(strValueOf, -1);
                if (iStringToInteger3 == 0 || iStringToInteger3 >= 20) {
                    return true;
                }
                return false;
            case 12:
                if (StringUtils.stringToInteger(strValueOf, -1) >= 1000) {
                    return true;
                }
                return false;
            case 15:
                int iStringToInteger4 = StringUtils.stringToInteger(strValueOf, -1);
                if (iStringToInteger4 < 0 || iStringToInteger4 > 8000) {
                    return false;
                }
                return true;
            case 16:
                int iStringToInteger5 = StringUtils.stringToInteger(strValueOf, -1);
                if (iStringToInteger5 < 100 || iStringToInteger5 > 2000) {
                    return false;
                }
                return true;
            case 19:
                if (isMap(strValueOf)) {
                    return true;
                }
                return false;
            case 21:
                int iStringToInteger6 = StringUtils.stringToInteger(strValueOf, -1);
                if (iStringToInteger6 < 60 || iStringToInteger6 > 86400) {
                    return false;
                }
                return true;
            case 24:
                if (isValidProtocols(strValueOf)) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public static boolean isBoolean(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.trim().equalsIgnoreCase("false") || str.trim().equalsIgnoreCase("true");
    }

    public static boolean isMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new JSONObject(str).keys().hasNext();
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean isValidProtocols(String str) {
        String[] strArrSplit = str.replace("[", "").replace("]", "").split(",");
        if (strArrSplit.length > 2) {
            return false;
        }
        for (String str2 : strArrSplit) {
            String strTrim = str2.trim();
            if (!"http/1.1".equalsIgnoreCase(strTrim) && !"h2".equalsIgnoreCase(strTrim)) {
                return false;
            }
        }
        return true;
    }
}
