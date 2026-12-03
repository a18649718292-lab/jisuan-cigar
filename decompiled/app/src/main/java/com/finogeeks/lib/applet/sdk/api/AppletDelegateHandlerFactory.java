package com.finogeeks.lib.applet.sdk.api;

import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppletDelegateHandlerFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u0001H\u0004\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0086\b¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/AppletDelegateHandlerFactory;", "", "()V", "newHandlerInstance", "T", "className", "", "(Ljava/lang/String;)Ljava/lang/Object;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletDelegateHandlerFactory {
    public static final AppletDelegateHandlerFactory INSTANCE = new AppletDelegateHandlerFactory();

    private AppletDelegateHandlerFactory() {
    }

    public final /* synthetic */ <T> T newHandlerInstance(String className) {
        if (className != null) {
            try {
                if (!StringsKt.isBlank(className)) {
                    Class<?> cls = Class.forName(className);
                    Intrinsics.reifiedOperationMarker(4, "T");
                    if (Object.class.isAssignableFrom(cls)) {
                        T t = (T) cls.getDeclaredConstructor(null).newInstance(null);
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return t;
                    }
                    StringBuilder sb = new StringBuilder("Class ");
                    sb.append(className);
                    sb.append(" is not assignable to ");
                    Intrinsics.reifiedOperationMarker(4, "T");
                    sb.append(Reflection.getOrCreateKotlinClass(Object.class).getQualifiedName());
                    FLog.d$default("createInstance", sb.toString(), null, 4, null);
                    return null;
                }
            } catch (Throwable th) {
                FLog.d("newInstance", "Failed to create instance for class: " + className, th);
            }
        }
        return null;
    }
}
