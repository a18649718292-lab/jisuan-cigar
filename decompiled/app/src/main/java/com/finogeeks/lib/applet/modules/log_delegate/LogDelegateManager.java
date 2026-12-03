package com.finogeeks.lib.applet.modules.log_delegate;

import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.log_delegate.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LogDelegateManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/modules/log_delegate/LogDelegateManager;", "", "()V", "instance", "Lcom/finogeeks/lib/applet/modules/log_delegate/IAppletLogDelegate;", "sdf", "Ljava/text/SimpleDateFormat;", "getSdf", "()Ljava/text/SimpleDateFormat;", "sdf$delegate", "Lkotlin/Lazy;", "init", "", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "logUsingDelegate", "", "level", "", "tag", NotificationCompat.CATEGORY_MESSAGE, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LogDelegateManager {
    private static IAppletLogDelegate b;
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LogDelegateManager.class), "sdf", "getSdf()Ljava/text/SimpleDateFormat;"))};
    public static final LogDelegateManager d = new LogDelegateManager();
    private static final Lazy c = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.log_delegate.b$a */
    /* JADX INFO: compiled from: LogDelegateManager.kt */
    static final class a extends Lambda implements Function0<SimpleDateFormat> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd hh:mm:ss:SSS", Locale.CHINA);
        }
    }

    private LogDelegateManager() {
    }

    private final SimpleDateFormat a() {
        Lazy lazy = c;
        KProperty kProperty = a[0];
        return (SimpleDateFormat) lazy.getValue();
    }

    public final void a(FinAppConfig finAppConfig) {
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        try {
            String logDelegate = finAppConfig.getLogDelegate();
            if (logDelegate != null && logDelegate.length() != 0) {
                Object objNewInstance = Class.forName(logDelegate).newInstance();
                if (!(objNewInstance instanceof IAppletLogDelegate)) {
                    objNewInstance = null;
                }
                b = (IAppletLogDelegate) objNewInstance;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean a(String level, String tag, String msg) {
        Intrinsics.checkParameterIsNotNull(level, "level");
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        IAppletLogDelegate iAppletLogDelegate = b;
        if (iAppletLogDelegate == null) {
            return false;
        }
        iAppletLogDelegate.logMessage("[" + d.a().format(Long.valueOf(System.currentTimeMillis())) + "] [" + level + "] [miniprogram:" + tag + "] " + msg);
        return true;
    }
}
