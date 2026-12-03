package com.finogeeks.lib.applet.sdk.impl;

import com.finogeeks.lib.applet.interfaces.ICamera;
import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import com.finogeeks.lib.applet.interfaces.ILivePusher;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.sdk.api.INativeViewManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NativeViewManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0016R \u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0019\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR \u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0017\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR(\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/impl/NativeViewManagerImpl;", "Lcom/finogeeks/lib/applet/sdk/api/INativeViewManager;", "<init>", "()V", "", "type", "Ljava/lang/Class;", "Lcom/finogeeks/lib/applet/interfaces/INativeView;", "cls", "", "registerNativeView", "(Ljava/lang/String;Ljava/lang/Class;)V", "unregisterNativeView", "(Ljava/lang/String;)V", "", "getRegisterViews", "()Ljava/util/Map;", "getRegisterView", "(Ljava/lang/String;)Ljava/lang/Class;", "getInnerRegisterViews", "Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;", "setLivePlayer", "(Ljava/lang/Class;)V", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher;", "setLivePusher", "Lcom/finogeeks/lib/applet/interfaces/ICamera;", "setCamera", UserMessageType.CAMERA, "Ljava/lang/Class;", "livePlayer", "livePusher", "", "nativeViews", "Ljava/util/Map;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class NativeViewManagerImpl implements INativeViewManager {
    private final Map<String, Class<? extends INativeView>> a = new LinkedHashMap();
    private Class<? extends ILivePlayer> b;
    private Class<? extends ILivePusher> c;
    private Class<? extends ICamera> d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.impl.g$a */
    /* JADX INFO: compiled from: NativeViewManagerImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public Map<String, String> getInnerRegisterViews() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Class<? extends ILivePlayer> cls = this.b;
        if (cls != null) {
            String name = cls.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
        }
        Class<? extends ILivePusher> cls2 = this.c;
        if (cls2 != null) {
            String name2 = cls2.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "it.name");
        }
        Class<? extends ICamera> cls3 = this.d;
        if (cls3 != null) {
            String name3 = cls3.getName();
            Intrinsics.checkExpressionValueIsNotNull(name3, "it.name");
        }
        return linkedHashMap;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public Class<? extends INativeView> getRegisterView(String type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return this.a.get(type);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public Map<String, Class<? extends INativeView>> getRegisterViews() {
        return new HashMap(this.a);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public void registerNativeView(String type, Class<? extends INativeView> cls) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(cls, "cls");
        this.a.put(type, cls);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public void setCamera(Class<? extends ICamera> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "cls");
        this.d = cls;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public void setLivePlayer(Class<? extends ILivePlayer> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "cls");
        this.b = cls;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public void setLivePusher(Class<? extends ILivePusher> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "cls");
        this.c = cls;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.INativeViewManager
    public void unregisterNativeView(String type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.a.remove(type);
    }
}
