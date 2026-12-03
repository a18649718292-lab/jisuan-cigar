package com.finogeeks.lib.applet.l.event;

import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.l.a.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinEventSigner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001J\"\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nJ\"\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nJ\"\u0010\u0014\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0015J \u0010\u0016\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u0018R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/event/FinEventSigner;", "", "()V", "service", "Lcom/finogeeks/finclip/sdkcore/manager/FinClipSDKCoreManager;", "getService", "()Lcom/finogeeks/finclip/sdkcore/manager/FinClipSDKCoreManager;", "service$delegate", "Lkotlin/Lazy;", "messageDigest", "", "content", "signCustomEvent", "event", "any", "signInvokeEvent", "params", "callbackId", "signPublishEvent", "viewIds", "signSendToPageJSBridgeEvent", "", "signSendToServiceJSBridgeEvent", "viewId", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinEventSigner {
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinEventSigner.class), "service", "getService()Lcom/finogeeks/finclip/sdkcore/manager/FinClipSDKCoreManager;"))};
    public static final FinEventSigner c = new FinEventSigner();
    private static final Lazy b = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.l.a.a$a */
    /* JADX INFO: compiled from: FinEventSigner.kt */
    static final class a extends Lambda implements Function0<FinClipSDKCoreManager> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinClipSDKCoreManager invoke() {
            return FinClipSDKCoreUtil.b.a();
        }
    }

    private FinEventSigner() {
    }

    private final FinClipSDKCoreManager a() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (FinClipSDKCoreManager) lazy.getValue();
    }

    private final String a(String str) {
        String strMessageDigestBySM = a().messageDigestBySM(str);
        Intrinsics.checkExpressionValueIsNotNull(strMessageDigestBySM, "service.messageDigestBySM(content)");
        return strMessageDigestBySM;
    }

    public final /* synthetic */ String a(String event, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        StringBuilder sb = new StringBuilder();
        sb.append(event);
        if (str != null) {
            Iterator<String> itKeys = new JSONObject(str).keys();
            while (itKeys.hasNext()) {
                sb.append(",");
                sb.append(itKeys.next());
            }
        }
        if (str2 != null) {
            sb.append(",");
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return a(string);
    }

    public final /* synthetic */ String a(String event, Object obj) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        StringBuilder sb = new StringBuilder();
        sb.append(event);
        if (obj != null) {
            sb.append(",");
            sb.append(obj.hashCode());
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return a(string);
    }

    public final /* synthetic */ String a(String event, String str, int i) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        return a(event, str, new int[]{i});
    }

    public final /* synthetic */ String a(String event, String str, int[] iArr) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        StringBuilder sb = new StringBuilder();
        sb.append(event);
        if (str != null) {
            Iterator<String> itKeys = new JSONObject(str).keys();
            while (itKeys.hasNext()) {
                sb.append(",");
                sb.append(itKeys.next());
            }
        }
        if (iArr != null) {
            for (int i : iArr) {
                sb.append(",");
                sb.append(Short.valueOf((short) i));
            }
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return a(string);
    }
}
