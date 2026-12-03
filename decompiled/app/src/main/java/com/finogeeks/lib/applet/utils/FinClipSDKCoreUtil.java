package com.finogeeks.lib.applet.utils;

import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.u, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinClipSDKCoreUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/utils/FinClipSDKCoreUtil;", "", "<init>", "()V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinClipSDKCoreUtil {
    public static final b b = new b(null);
    private static final Lazy a = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.u$a */
    /* JADX INFO: compiled from: FinClipSDKCoreUtil.kt */
    static final class a extends Lambda implements Function0<FinClipSDKCoreManager> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinClipSDKCoreManager invoke() {
            return new FinClipSDKCoreManager.Builder().build();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.u$b */
    /* JADX INFO: compiled from: FinClipSDKCoreUtil.kt */
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "finClipSDKCoreManager", "getFinClipSDKCoreManager()Lcom/finogeeks/finclip/sdkcore/manager/FinClipSDKCoreManager;"))};

        private b() {
        }

        private final FinClipSDKCoreManager b() {
            Lazy lazy = FinClipSDKCoreUtil.a;
            b bVar = FinClipSDKCoreUtil.b;
            KProperty kProperty = a[0];
            return (FinClipSDKCoreManager) lazy.getValue();
        }

        public final FinClipSDKCoreManager a() {
            return b();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
