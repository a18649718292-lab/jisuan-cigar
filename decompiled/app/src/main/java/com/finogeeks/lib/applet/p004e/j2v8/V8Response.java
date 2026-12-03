package com.finogeeks.lib.applet.p004e.j2v8;

import com.finogeeks.lib.applet.p004e.f.i.d;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.m, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Mappers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/debugger/j2v8/V8Response;", "Lcom/finogeeks/lib/applet/debugger/inspector/jsonrpc/JsonRpcResult;", "()V", "id", "", "Ljava/lang/Integer;", "isResponse", "", "()Z", "isResponse$delegate", "Lkotlin/Lazy;", "method", "", "params", "Lorg/json/JSONObject;", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class V8Response implements d {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(V8Response.class), "isResponse", "isResponse()Z"))};
    private final Lazy a = LazyKt.lazy(new a());

    @com.finogeeks.lib.applet.p004e.h.b.a
    public Integer id;

    @com.finogeeks.lib.applet.p004e.h.b.a
    public String method;

    @com.finogeeks.lib.applet.p004e.h.b.a
    public JSONObject params;

    @com.finogeeks.lib.applet.p004e.h.b.a
    public JSONObject result;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.m$a */
    /* JADX INFO: compiled from: Mappers.kt */
    static final class a extends Lambda implements Function0<Boolean> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return V8Response.this.id != null;
        }
    }

    public final boolean a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return ((Boolean) lazy.getValue()).booleanValue();
    }
}
