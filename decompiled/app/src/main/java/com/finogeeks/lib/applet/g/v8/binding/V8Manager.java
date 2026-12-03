package com.finogeeks.lib.applet.g.v8.binding;

import android.util.Log;
import com.eclipsesource.v8.ReferenceHandler;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;
import com.eclipsesource.v8.utils.V8Runnable;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: V8Manager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00010\u0018\u00002\u00020\u0001:\u0003789B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010&J\u0013\u0010)\u001a\u00020\u0016*\u00020\bH\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010)\u001a\u00020\u0016*\u00020\u0001H\u0002¢\u0006\u0004\b)\u0010+R0\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060,j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/game/v8/binding/V8Manager;", "", "Lcom/eclipsesource/v8/V8;", "v8", "<init>", "(Lcom/eclipsesource/v8/V8;)V", "Lcom/finogeeks/lib/applet/game/v8/binding/V8Binding;", "obj", "Lcom/eclipsesource/v8/V8Object;", "createBinding$finapplet_release", "(Lcom/finogeeks/lib/applet/game/v8/binding/V8Binding;)Lcom/eclipsesource/v8/V8Object;", "createBinding", "v8obj", "createJSProxy", "(Lcom/eclipsesource/v8/V8Object;)Lcom/eclipsesource/v8/V8Object;", "target", "fieldInfo", "newValue", "oldValue", "", "dispatchBasicTypeChange", "(Lcom/eclipsesource/v8/V8Object;Lcom/eclipsesource/v8/V8Object;Ljava/lang/Object;Ljava/lang/Object;)V", "", "fieldName", "value", "dispatchOtherChange", "(Lcom/eclipsesource/v8/V8Object;Ljava/lang/String;Ljava/lang/Object;)V", "dispatchV8BindingChange", "(Lcom/eclipsesource/v8/V8Object;Lcom/eclipsesource/v8/V8Object;Lcom/eclipsesource/v8/V8Object;Lcom/eclipsesource/v8/V8Object;)V", "bindingId", "getBinding", "(Ljava/lang/String;)Lcom/eclipsesource/v8/V8Object;", "", "isBound", "(Ljava/lang/String;)Z", "release", "()V", "removeBinding", "(Ljava/lang/String;)V", f.U, "throwError", "toInfo", "(Lcom/eclipsesource/v8/V8Object;)Ljava/lang/String;", "(Ljava/lang/Object;)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "bindingMapNative", "Ljava/util/HashMap;", "com/finogeeks/lib/applet/game/v8/binding/V8Manager$referenceHandler$1", "referenceHandler", "Lcom/finogeeks/lib/applet/game/v8/binding/V8Manager$referenceHandler$1;", "Lcom/eclipsesource/v8/utils/V8Runnable;", "releaseHandler", "Lcom/eclipsesource/v8/utils/V8Runnable;", "Lcom/eclipsesource/v8/V8;", "Companion", "Console", "V8Exception", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class V8Manager {
    private final c a;
    private final V8Runnable b;
    private final HashMap<String, V8Binding> c;
    private final V8 d;
    public static final a f = new a(null);
    private static final WeakHashMap<V8, V8Manager> e = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.c$a */
    /* JADX INFO: compiled from: V8Manager.kt */
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(V8 v8) {
            Log.d("V8Manager", "release");
            V8Manager v8Manager = (V8Manager) V8Manager.e.remove(v8);
            if (v8Manager != null) {
                v8Manager.b();
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final V8Manager a(V8 v8) {
            Intrinsics.checkParameterIsNotNull(v8, "v8");
            if (v8.isReleased()) {
                throw new IllegalStateException("The v8 runtime is already released.");
            }
            if (!V8Manager.e.containsKey(v8)) {
                V8Manager v8Manager = new V8Manager(v8, null);
                V8Manager.e.put(v8, v8Manager);
                return v8Manager;
            }
            Object obj = V8Manager.e.get(v8);
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(obj, "v8ManMap[v8]!!");
            return (V8Manager) obj;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.c$b */
    /* JADX INFO: compiled from: V8Manager.kt */
    public static final class b extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String message) {
            super(message);
            Intrinsics.checkParameterIsNotNull(message, "message");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.c$c */
    /* JADX INFO: compiled from: V8Manager.kt */
    public static final class c implements ReferenceHandler {
        c() {
        }

        public void v8HandleCreated(V8Value v8Value) {
        }

        public void v8HandleDisposed(V8Value v8Value) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.c$d */
    /* JADX INFO: compiled from: V8Manager.kt */
    static final class d implements V8Runnable {
        public static final d a = new d();

        d() {
        }

        public final void run(V8 it) {
            a aVar = V8Manager.f;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.b(it);
        }
    }

    private V8Manager(V8 v8) {
        this.d = v8;
        c cVar = new c();
        this.a = cVar;
        d dVar = d.a;
        this.b = dVar;
        this.c = new HashMap<>();
        v8.addReferenceHandler(cVar);
        v8.addReleaseHandler(dVar);
        v8.executeScript("\n            const v8BindingMap = new Map();\n            function setBinding(bindingId, v8obj) {\n                if (hasBinding(bindingId)) {\n                    if (v8BindingMap.get(bindingId) == v8obj) {\n                        return\n                    }\n                    throwError('Already bound for bindingId ' + bindingId);\n                }\n                v8BindingMap.set(bindingId, v8obj);\n            }\n            function removeBinding(bindingId) {\n                if(!hasBinding(bindingId)) {\n                    return;\n                }\n                v8BindingMap.delete(bindingId);\n            }\n            function hasBinding(bindingId) {\n                return v8BindingMap.has(bindingId);\n            }\n            function getBinding(bindingId) {\n                return v8BindingMap.get(bindingId);\n            }\n        ");
        v8.executeScript("\n            function v8CreateProxy(obj) {\n                return new Proxy(obj, {\n                    set: function (target, key, value) {\n                        if (target.bindingFieldMap.has(key)) {\n                            let oldValue = target[key];\n                            if (oldValue == undefined) {\n                                oldValue = null;\n                            }\n                            target[key] = value;\n                            let newValue = value;\n                            if (value == undefined) {\n                                newValue = null;\n                            }\n                            let fieldInfo = target.bindingFieldMap.get(key);\n                            if (fieldInfo.isV8BindingType) {\n                                // if is V8Binding type\n                                dispatchV8BindingChange(target, fieldInfo, newValue, oldValue);\n                            } else {\n                                // other types\n                                dispatchBasicTypeChange(target, fieldInfo, newValue, oldValue);\n                            }\n                        } else {\n                            target[key] = value;\n                            if (target.careForFieldIds != undefined && target.careForFieldIds.includes(key)) {\n                                dispatchOtherChange(target, key, value);\n                            }\n                        }\n                        return true;\n                    }\n                })\n            }\n        ");
        v8.registerJavaMethod(this, "dispatchBasicTypeChange", "dispatchBasicTypeChange", new Class[]{V8Object.class, V8Object.class, Object.class, Object.class});
        v8.registerJavaMethod(this, "dispatchV8BindingChange", "dispatchV8BindingChange", new Class[]{V8Object.class, V8Object.class, V8Object.class, V8Object.class});
        v8.registerJavaMethod(this, "dispatchOtherChange", "dispatchOtherChange", new Class[]{V8Object.class, String.class, Object.class});
        v8.registerJavaMethod(this, "throwError", "throwError", new Class[]{String.class});
    }

    public final boolean b(String bindingId) {
        Intrinsics.checkParameterIsNotNull(bindingId, "bindingId");
        V8 v8 = this.d;
        V8Array v8Array = new V8Array(v8);
        v8Array.push(bindingId);
        return v8.executeBooleanFunction("hasBinding", v8Array);
    }

    public final void c(String error) throws b {
        Intrinsics.checkParameterIsNotNull(error, "error");
        throw new b(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.c.clear();
    }

    public final V8Object a(String bindingId) throws b {
        Intrinsics.checkParameterIsNotNull(bindingId, "bindingId");
        if (b(bindingId)) {
            V8 v8 = this.d;
            V8Array v8Array = new V8Array(v8);
            v8Array.push(bindingId);
            V8Object v8ObjectExecuteObjectFunction = v8.executeObjectFunction("getBinding", v8Array);
            Intrinsics.checkExpressionValueIsNotNull(v8ObjectExecuteObjectFunction, "v8.executeObjectFunction…pply { push(bindingId) })");
            return v8ObjectExecuteObjectFunction;
        }
        c("Not bound for " + bindingId);
        throw null;
    }

    public final V8Object a(V8Binding obj) throws IllegalAccessException {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        V8Object v8Object = new V8Object(this.d);
        v8Object.add("bindingId", obj.getBindingId());
        com.finogeeks.lib.applet.g.v8.binding.b.a.b(v8Object, obj);
        com.finogeeks.lib.applet.g.v8.binding.b.a.a(v8Object, obj);
        V8Object v8ObjectA = a(v8Object);
        v8Object.close();
        V8 v8 = this.d;
        V8Array v8Array = new V8Array(v8);
        v8Array.push(obj.getBindingId());
        v8Array.push(v8ObjectA);
        v8.executeFunction("setBinding", v8Array);
        this.c.put(obj.getBindingId(), obj);
        v8ObjectA.add("isJsProxyObj", true);
        return v8ObjectA;
    }

    private final V8Object a(V8Object v8Object) {
        V8 v8 = this.d;
        V8Array v8Array = new V8Array(v8);
        v8Array.push(v8Object);
        V8Object v8ObjectExecuteObjectFunction = v8.executeObjectFunction("v8CreateProxy", v8Array);
        Intrinsics.checkExpressionValueIsNotNull(v8ObjectExecuteObjectFunction, "v8.executeObjectFunction…8).apply { push(v8obj) })");
        return v8ObjectExecuteObjectFunction;
    }

    public /* synthetic */ V8Manager(V8 v8, DefaultConstructorMarker defaultConstructorMarker) {
        this(v8);
    }
}
