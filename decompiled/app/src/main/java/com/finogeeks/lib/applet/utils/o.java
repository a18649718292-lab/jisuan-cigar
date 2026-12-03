package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.finogeeks.lib.applet.sdk.api.AppletBackPressedHandler;
import com.finogeeks.lib.applet.sdk.api.AppletBackPressedInfo;
import com.finogeeks.lib.applet.sdk.api.AppletConfigHandler;
import com.finogeeks.lib.applet.sdk.api.AppletGrayVersionHandler;
import com.finogeeks.lib.applet.sdk.api.AppletHTMLWebViewHandler;
import com.finogeeks.lib.applet.sdk.api.AppletHomeBackPressedHandler;
import com.finogeeks.lib.applet.sdk.api.AppletInteractionHandler;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletHandler;
import com.finogeeks.lib.applet.sdk.model.FinMediaInfo;
import com.finogeeks.lib.applet.webview.WebView;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: DelegateUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class o {
    public static final o a = new o();

    private o() {
    }

    public final boolean a(CapsuleHandler capsuleHandler, String methodName) {
        Method method;
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        if (capsuleHandler == null) {
            return false;
        }
        try {
            int iHashCode = methodName.hashCode();
            if (iHashCode == -334106531) {
                if (methodName.equals("onCloseButtonClick")) {
                    method = capsuleHandler.getClass().getMethod("onCloseButtonClick", Context.class, String.class, CapsuleHandler.CloseButtonClickHandler.class);
                    Intrinsics.checkExpressionValueIsNotNull(method, "method");
                    return !Intrinsics.areEqual(method.getDeclaringClass(), CapsuleHandler.class);
                }
                throw new NoSuchMethodException("Unknown Capsule Delegate method: " + methodName);
            }
            if (iHashCode == 350888706) {
                if (methodName.equals("onMoreButtonClick")) {
                    method = capsuleHandler.getClass().getMethod("onMoreButtonClick", Context.class, String.class, CapsuleHandler.MoreButtonClickHandler.class);
                    Intrinsics.checkExpressionValueIsNotNull(method, "method");
                    return !Intrinsics.areEqual(method.getDeclaringClass(), CapsuleHandler.class);
                }
                throw new NoSuchMethodException("Unknown Capsule Delegate method: " + methodName);
            }
            if (iHashCode == 982975263) {
                if (methodName.equals("onRegisteredMoreMenuItemClicked")) {
                    method = capsuleHandler.getClass().getMethod("onRegisteredMoreMenuItemClicked", Context.class, String.class, String.class, String.class, String.class, Bitmap.class, IAppletHandler.IAppletCallback.class);
                    Intrinsics.checkExpressionValueIsNotNull(method, "method");
                    return !Intrinsics.areEqual(method.getDeclaringClass(), CapsuleHandler.class);
                }
                throw new NoSuchMethodException("Unknown Capsule Delegate method: " + methodName);
            }
            if (iHashCode == 1192416820 && methodName.equals("getRegisteredMoreMenuItems")) {
                method = capsuleHandler.getClass().getMethod("getRegisteredMoreMenuItems", Context.class, String.class);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                return !Intrinsics.areEqual(method.getDeclaringClass(), CapsuleHandler.class);
            }
            throw new NoSuchMethodException("Unknown Capsule Delegate method: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(AppletConfigHandler appletConfigHandler, String methodName) {
        Method method;
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        if (appletConfigHandler == null) {
            return false;
        }
        try {
            int iHashCode = methodName.hashCode();
            if (iHashCode != -1859572697) {
                if (iHashCode == 1450159037 && methodName.equals("getJSSDKConfig")) {
                    method = appletConfigHandler.getClass().getMethod("getJSSDKConfig", JSONObject.class, IAppletHandler.IAppletCallback.class);
                    Intrinsics.checkExpressionValueIsNotNull(method, "method");
                    return !Intrinsics.areEqual(method.getDeclaringClass(), AppletConfigHandler.class);
                }
                throw new NoSuchMethodException("Unknown Config Delegate method: " + methodName);
            }
            if (methodName.equals("getWebViewCookie")) {
                method = appletConfigHandler.getClass().getMethod("getWebViewCookie", String.class);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                return !Intrinsics.areEqual(method.getDeclaringClass(), AppletConfigHandler.class);
            }
            throw new NoSuchMethodException("Unknown Config Delegate method: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(AppletGrayVersionHandler appletGrayVersionHandler, String methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        if (appletGrayVersionHandler == null) {
            return false;
        }
        try {
            if (methodName.hashCode() == 408161516 && methodName.equals("getGrayAppletVersionConfigs")) {
                Method method = appletGrayVersionHandler.getClass().getMethod("getGrayAppletVersionConfigs", String.class);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                return !Intrinsics.areEqual(method.getDeclaringClass(), AppletGrayVersionHandler.class);
            }
            throw new NoSuchMethodException("Unknown Delegate method: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(AppletInteractionHandler appletInteractionHandler, String methodName) {
        Method method;
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        if (appletInteractionHandler == null) {
            return false;
        }
        try {
            int iHashCode = methodName.hashCode();
            if (iHashCode != 248827545) {
                if (iHashCode == 1750768514 && methodName.equals("mediaLongPressed")) {
                    method = appletInteractionHandler.getClass().getMethod("mediaLongPressed", Context.class, String.class, FinMediaInfo.class);
                    Intrinsics.checkExpressionValueIsNotNull(method, "method");
                    return !Intrinsics.areEqual(method.getDeclaringClass(), AppletInteractionHandler.class);
                }
                throw new NoSuchMethodException("Unknown Delegate method: " + methodName);
            }
            if (methodName.equals("textLongPressed")) {
                method = appletInteractionHandler.getClass().getMethod("textLongPressed", Context.class, String.class, String.class);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                return !Intrinsics.areEqual(method.getDeclaringClass(), AppletInteractionHandler.class);
            }
            throw new NoSuchMethodException("Unknown Delegate method: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(AppletHomeBackPressedHandler appletHomeBackPressedHandler, String methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        if (appletHomeBackPressedHandler == null) {
            return false;
        }
        try {
            if (methodName.hashCode() == 1143882371 && methodName.equals("onAppletHomeBackPressed")) {
                Method method = appletHomeBackPressedHandler.getClass().getMethod("onAppletHomeBackPressed", Context.class, String.class);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                return !Intrinsics.areEqual(method.getDeclaringClass(), AppletHomeBackPressedHandler.class);
            }
            throw new NoSuchMethodException("Unknown Delegate method: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(AppletBackPressedHandler appletBackPressedHandler, String methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        if (appletBackPressedHandler == null) {
            return false;
        }
        try {
            if (methodName.hashCode() == 48295010 && methodName.equals("onAppletBackPressed")) {
                Method method = appletBackPressedHandler.getClass().getMethod("onAppletBackPressed", Context.class, String.class, AppletBackPressedInfo.class);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                return !Intrinsics.areEqual(method.getDeclaringClass(), AppletBackPressedHandler.class);
            }
            throw new NoSuchMethodException("Unknown Delegate method: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(AppletHTMLWebViewHandler appletHTMLWebViewHandler, String methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        if (appletHTMLWebViewHandler == null) {
            return false;
        }
        try {
            if (methodName.hashCode() == -499016943 && methodName.equals("webViewWillLoad")) {
                Method method = appletHTMLWebViewHandler.getClass().getMethod("webViewWillLoad", Context.class, String.class, WebView.class);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                return !Intrinsics.areEqual(method.getDeclaringClass(), AppletHTMLWebViewHandler.class);
            }
            throw new NoSuchMethodException("Unknown Delegate method: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
