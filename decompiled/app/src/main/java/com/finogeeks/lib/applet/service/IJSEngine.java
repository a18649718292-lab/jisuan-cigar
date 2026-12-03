package com.finogeeks.lib.applet.service;

import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.jsbridge.IJSBridge;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import com.finogeeks.lib.applet.p012rest.model.Package;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IJSEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\u0006\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\b\u0010\n\u001a\u00020\u0004H&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\tH&J&\u0010\r\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0011H&J\b\u0010\u0012\u001a\u00020\u0004H&J\b\u0010\u0013\u001a\u00020\u0004H&¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/service/IJSEngine;", "Lcom/finogeeks/lib/applet/jsbridge/IJSBridgeEventSender;", "Lcom/finogeeks/lib/applet/jsbridge/IJSBridge;", "destroy", "", "init", "loadExtJSList", "jsContentList", "", "", "loadGameService", "loadJSFile", "path", "loadPackageJS", "packages", "Lcom/finogeeks/lib/applet/rest/model/Package;", "valueCallback", "Landroid/webkit/ValueCallback;", "loadSubpackagesService", "loadWholePackageService", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IJSEngine extends IJSBridgeEventSender, IJSBridge {

    /* JADX INFO: compiled from: IJSEngine.kt */
    public static final class a {
        public static void a(IJSEngine iJSEngine, String str, String str2) {
            IJSBridge.a.a(iJSEngine, str, str2);
        }

        public static void a(IJSEngine iJSEngine, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IJSBridgeEventSender.a.a(iJSEngine, str, str2, num, valueCallback);
        }

        public static void a(IJSEngine iJSEngine, String str, String str2, String callbackId) {
            Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
            IJSBridge.a.b(iJSEngine, str, str2, callbackId);
        }

        public static void b(IJSEngine iJSEngine, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IJSBridgeEventSender.a.b(iJSEngine, str, str2, num, valueCallback);
        }
    }

    String a(String str);

    void a();

    void a(List<Package> list, ValueCallback<String> valueCallback);

    void b();

    void c();

    void destroy();
}
