package com.finogeeks.lib.applet.page.n.keyboardaccessory;

import android.content.Context;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.model.KeyboardAccessoryParams;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.e.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: KeyboardAccessoryManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001@B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0019\u0010\u001dJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J+\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b+\u0010\u0012J#\u0010,\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b,\u0010\u0012R#\u00103\u001a\n .*\u0004\u0018\u00010-0-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R'\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0018098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?¨\u0006A"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessoryManager;", "Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/IKeyboardAccessoryManager;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessoryLayout;", "keyboardAccessoryLayout", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessoryLayout;)V", "", "onDestroy", "()V", "", "callbackId", WiseOpenHianalyticsData.UNION_API_NAME, "failMsg", "callbackFailure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "callbackSuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getKeyboardAccessoriesHeight", "()I", "Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;", "params", "Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessory;", "getKeyboardAccessory", "(Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;)Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessory;", "", "inputId", "(J)Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessory;", "keyboardAccessoryParams", "keyboardAccessory", "hideKeyboardAccessory", "(Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessory;)V", "keyboardHeight", "insertKeyboardAccessory", "(ILjava/lang/String;Ljava/lang/String;)V", "onKeyboardHide", "(J)V", "height", "", "onKeyboardShow", "(JI)Z", "removeKeyboardAccessory", "updateKeyboardAccessory", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", f.X, "Lcom/google/gson/Gson;", "gSon$delegate", "getGSon", "()Lcom/google/gson/Gson;", "gSon", "", "keyboardAccessories$delegate", "getKeyboardAccessories", "()Ljava/util/Map;", "keyboardAccessories", "Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessoryLayout;", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class KeyboardAccessoryManager implements com.finogeeks.lib.applet.page.n.keyboardaccessory.a {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KeyboardAccessoryManager.class), "keyboardAccessories", "getKeyboardAccessories()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KeyboardAccessoryManager.class), f.X, "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KeyboardAccessoryManager.class), "gSon", "getGSon()Lcom/google/gson/Gson;"))};
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final PageCore d;
    private final com.finogeeks.lib.applet.page.n.keyboardaccessory.c e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.e.d$a */
    /* JADX INFO: compiled from: KeyboardAccessoryManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.e.d$b */
    /* JADX INFO: compiled from: KeyboardAccessoryManager.kt */
    static final class b extends Lambda implements Function0<Context> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return KeyboardAccessoryManager.this.d.getContext();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.e.d$c */
    /* JADX INFO: compiled from: KeyboardAccessoryManager.kt */
    static final class c extends Lambda implements Function0<Gson> {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.e.d$d */
    /* JADX INFO: compiled from: KeyboardAccessoryManager.kt */
    static final class d extends Lambda implements Function0<Map<Long, KeyboardAccessory>> {
        public static final d b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Long, KeyboardAccessory> invoke() {
            return new LinkedHashMap();
        }
    }

    static {
        new a(null);
    }

    public KeyboardAccessoryManager(PageCore pageCore, com.finogeeks.lib.applet.page.n.keyboardaccessory.c keyboardAccessoryLayout) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(keyboardAccessoryLayout, "keyboardAccessoryLayout");
        this.d = pageCore;
        this.e = keyboardAccessoryLayout;
        this.a = LazyKt.lazy(d.b);
        this.b = LazyKt.lazy(new b());
        this.c = LazyKt.lazy(c.b);
    }

    private final Context b() {
        Lazy lazy = this.b;
        KProperty kProperty = f[1];
        return (Context) lazy.getValue();
    }

    private final Gson c() {
        Lazy lazy = this.c;
        KProperty kProperty = f[2];
        return (Gson) lazy.getValue();
    }

    private final Map<Long, KeyboardAccessory> d() {
        Lazy lazy = this.a;
        KProperty kProperty = f[0];
        return (Map) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public void b(String str, String str2) {
        KeyboardAccessoryParams keyboardAccessoryParams = null;
        FLog.d$default("KeyboardAccessory", "updateKeyboardAccessory " + str + ", " + str2, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            a(str2, "updateKeyboardAccessory", "Params is " + str);
            return;
        }
        try {
            keyboardAccessoryParams = (KeyboardAccessoryParams) c().fromJson(str, KeyboardAccessoryParams.class);
        } catch (Exception e) {
            e.printStackTrace();
            a(str2, "updateKeyboardAccessory", e.getLocalizedMessage());
        }
        if (keyboardAccessoryParams != null) {
            KeyboardAccessory keyboardAccessoryA = a(keyboardAccessoryParams);
            if (keyboardAccessoryA == null) {
                a(str2, "updateKeyboardAccessory", "The keyboard-accessory was not found");
                return;
            }
            a(keyboardAccessoryParams, keyboardAccessoryA);
            keyboardAccessoryA.a(keyboardAccessoryParams);
            c(str2, "updateKeyboardAccessory");
        }
    }

    public void c(String str, String apiName) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        this.d.b(str, CallbackHandlerKt.apiOkString(apiName));
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public void onDestroy() {
        this.e.setVisibility(8);
        this.e.removeAllViews();
        d().clear();
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public void a(int i, String str, String str2) {
        KeyboardAccessoryParams keyboardAccessoryParams = null;
        FLog.d$default("KeyboardAccessory", "insertKeyboardAccessory " + i + ", " + str + ", " + str2, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            a(str2, "insertKeyboardAccessory", "Params is " + str);
            return;
        }
        try {
            keyboardAccessoryParams = (KeyboardAccessoryParams) c().fromJson(str, KeyboardAccessoryParams.class);
        } catch (Exception e) {
            e.printStackTrace();
            a(str2, "insertKeyboardAccessory", e.getLocalizedMessage());
        }
        if (keyboardAccessoryParams != null) {
            KeyboardAccessory keyboardAccessoryA = a(keyboardAccessoryParams);
            if (keyboardAccessoryA != null) {
                this.e.removeView(keyboardAccessoryA);
                d().remove(Long.valueOf(keyboardAccessoryParams.getInputId()));
            }
            Context context = b();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            KeyboardAccessory keyboardAccessory = new KeyboardAccessory(context, keyboardAccessoryParams);
            a(keyboardAccessoryParams, keyboardAccessory);
            com.finogeeks.lib.applet.page.n.keyboardaccessory.c cVar = this.e;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            cVar.addView(keyboardAccessory, layoutParams);
            long inputId = keyboardAccessoryParams.getInputId();
            d().put(Long.valueOf(inputId), keyboardAccessory);
            c(str2, "insertKeyboardAccessory");
            if (i > 0) {
                a(inputId, i);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public KeyboardAccessory b(long j) {
        return d().get(Long.valueOf(j));
    }

    private final void a(KeyboardAccessoryParams keyboardAccessoryParams, KeyboardAccessory keyboardAccessory) {
        if (!keyboardAccessoryParams.getHide() && this.d.getCurrentInputId() == keyboardAccessoryParams.getInputId()) {
            keyboardAccessory.setVisibility(0);
        } else {
            keyboardAccessory.setVisibility(8);
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public void a(String str, String str2) {
        KeyboardAccessoryParams keyboardAccessoryParams = null;
        FLog.d$default("KeyboardAccessory", "removeKeyboardAccessory " + str + ", " + str2, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            a(str2, "removeKeyboardAccessory", "Params is " + str);
            return;
        }
        try {
            keyboardAccessoryParams = (KeyboardAccessoryParams) c().fromJson(str, KeyboardAccessoryParams.class);
        } catch (Exception e) {
            e.printStackTrace();
            a(str2, "removeKeyboardAccessory", e.getLocalizedMessage());
        }
        if (keyboardAccessoryParams != null) {
            KeyboardAccessory keyboardAccessoryA = a(keyboardAccessoryParams);
            if (keyboardAccessoryA == null) {
                a(str2, "removeKeyboardAccessory", "The keyboard-accessory was not found");
                return;
            }
            this.e.removeView(keyboardAccessoryA);
            d().remove(Long.valueOf(keyboardAccessoryParams.getInputId()));
            if (d().isEmpty()) {
                this.e.setVisibility(8);
            }
            c(str2, "removeKeyboardAccessory");
        }
    }

    public void a(String str, String apiName, String str2) {
        Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        PageCore pageCore = this.d;
        if (str2 == null) {
            str2 = "";
        }
        pageCore.b(str, CallbackHandlerKt.apiFailString(apiName, str2));
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public boolean a(long j, int i) {
        Map<Long, KeyboardAccessory> mapD = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Long, KeyboardAccessory> entry : mapD.entrySet()) {
            if (entry.getKey().longValue() != j) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((KeyboardAccessory) ((Map.Entry) it.next()).getValue()).a();
        }
        KeyboardAccessory keyboardAccessory = d().get(Long.valueOf(j));
        if (keyboardAccessory == null) {
            return false;
        }
        Context context = b();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (ContextKt.screenOrientation(context) != 1) {
            return false;
        }
        this.e.setVisibility(0);
        keyboardAccessory.a(i);
        return true;
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public void a(long j) {
        this.e.setVisibility(8);
        KeyboardAccessory keyboardAccessory = d().get(Long.valueOf(j));
        if (keyboardAccessory != null) {
            keyboardAccessory.a();
        }
    }

    public KeyboardAccessory a(KeyboardAccessoryParams params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        KeyboardAccessory keyboardAccessoryB = b(params.getInputId());
        if (keyboardAccessoryB == null || (!Intrinsics.areEqual(keyboardAccessoryB.getParams().getId(), params.getId()))) {
            return null;
        }
        return keyboardAccessoryB;
    }

    @Override // com.finogeeks.lib.applet.page.n.keyboardaccessory.a
    public int a() {
        Object next;
        KeyboardAccessory keyboardAccessory;
        if (this.e.getVisibility() != 0 || d().isEmpty()) {
            return 0;
        }
        Iterator<T> it = d().entrySet().iterator();
        Integer numValueOf = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) next;
                int height = ((KeyboardAccessory) entry.getValue()).getVisibility() == 0 ? ((KeyboardAccessory) entry.getValue()).getHeight() : 0;
                do {
                    Object next2 = it.next();
                    Map.Entry entry2 = (Map.Entry) next2;
                    int height2 = ((KeyboardAccessory) entry2.getValue()).getVisibility() == 0 ? ((KeyboardAccessory) entry2.getValue()).getHeight() : 0;
                    if (height < height2) {
                        next = next2;
                        height = height2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry3 = (Map.Entry) next;
        if (entry3 != null && (keyboardAccessory = (KeyboardAccessory) entry3.getValue()) != null) {
            numValueOf = Integer.valueOf(keyboardAccessory.getHeight());
        }
        return s.a(numValueOf).intValue();
    }
}
