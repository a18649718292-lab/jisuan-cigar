package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Preferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u0002:\u0001#B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00028\u0000\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u000f\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00032\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0013\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u00032\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R#\u0010\"\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/utils/PrefDelegate;", "T", "Lkotlin/properties/ReadWriteProperty;", "", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "", "name", "defaultValue", "preferenceName", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/Object;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "preferences$delegate", "Lkotlin/Lazy;", "getPreferences", "()Landroid/content/SharedPreferences;", "preferences", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class PrefDelegate<T> implements ReadWriteProperty<Object, T> {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrefDelegate.class), "preferences", "getPreferences()Landroid/content/SharedPreferences;"))};
    public static final a g = new a(null);
    private final Lazy a;
    private final Context b;
    private final String c;
    private final T d;
    private final String e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o0$a */
    /* JADX INFO: compiled from: Preferences.kt */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ void a(a aVar, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            aVar.a(context, str, str2, z);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized void a(Context context, String oldPrefsName, String newPrefsName, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(oldPrefsName, "oldPrefsName");
            Intrinsics.checkParameterIsNotNull(newPrefsName, "newPrefsName");
            try {
                SharedPreferences oldPrefs = context.getSharedPreferences(oldPrefsName, 4);
                SharedPreferences sharedPreferences = context.getSharedPreferences(newPrefsName, 4);
                Intrinsics.checkExpressionValueIsNotNull(oldPrefs, "oldPrefs");
                Map<String, ?> all = oldPrefs.getAll();
                if (all != null && !all.isEmpty()) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (!sharedPreferences.contains(key)) {
                            if (value instanceof Boolean) {
                                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                            } else if (value instanceof Float) {
                                editorEdit.putFloat(key, ((Number) value).floatValue());
                            } else if (value instanceof Integer) {
                                editorEdit.putInt(key, ((Number) value).intValue());
                            } else if (value instanceof Long) {
                                editorEdit.putLong(key, ((Number) value).longValue());
                            } else if (value instanceof String) {
                                editorEdit.putString(key, (String) value);
                            } else if (value instanceof Set) {
                                if (!(value instanceof Set)) {
                                    value = null;
                                }
                                editorEdit.putStringSet(key, (Set) value);
                            }
                        }
                    }
                    editorEdit.apply();
                    if (z) {
                        a(context, oldPrefsName);
                    }
                }
            } catch (Exception e) {
                FLog.e("migratePrefsData", "migratePrefsData", e);
            }
        }

        public final void a(Context context, String prefsName) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(prefsName, "prefsName");
            context.getSharedPreferences(prefsName, 4).edit().clear().apply();
            if (Build.VERSION.SDK_INT >= 24) {
                context.deleteSharedPreferences(prefsName);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o0$b */
    /* JADX INFO: compiled from: Preferences.kt */
    static final class b extends Lambda implements Function0<SharedPreferences> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences;
            String str = PrefDelegate.this.e;
            return (str == null || (sharedPreferences = PrefDelegate.this.getB().getSharedPreferences(str, 0)) == null) ? PreferenceManager.getDefaultSharedPreferences(PrefDelegate.this.getB()) : sharedPreferences;
        }
    }

    public PrefDelegate(Context context, String name, T t, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(name, "name");
        this.b = context;
        this.c = name;
        this.d = t;
        this.e = str;
        this.a = LazyKt.lazy(new b());
    }

    private final SharedPreferences b() {
        Lazy lazy = this.a;
        KProperty kProperty = f[0];
        return (SharedPreferences) lazy.getValue();
    }

    /* JADX WARN: Type inference failed for: r9v9, types: [T, java.util.ArrayList, java.util.Collection] */
    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkParameterIsNotNull(property, "property");
        T t = this.d;
        if (t instanceof Boolean) {
            return (T) Boolean.valueOf(b().getBoolean(this.c, ((Boolean) this.d).booleanValue()));
        }
        if (t instanceof String) {
            return (T) b().getString(this.c, (String) this.d);
        }
        if (t instanceof Integer) {
            return (T) Integer.valueOf(b().getInt(this.c, ((Number) this.d).intValue()));
        }
        if (t instanceof Float) {
            return (T) Float.valueOf(b().getFloat(this.c, ((Number) this.d).floatValue()));
        }
        if (t instanceof Long) {
            return (T) Long.valueOf(b().getLong(this.c, ((Number) this.d).longValue()));
        }
        if (t instanceof Set) {
            SharedPreferences sharedPreferencesB = b();
            String str = this.c;
            T t2 = this.d;
            if (t2 != null) {
                return (T) sharedPreferencesB.getStringSet(str, TypeIntrinsics.asMutableSet(t2));
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        }
        if (!(t instanceof List)) {
            throw new IllegalArgumentException("illegal type");
        }
        String string = b().getString(this.c, "");
        if (string == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string, "preferences.getString(name, \"\")!!");
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null);
        ?? r9 = (T) new ArrayList();
        for (T t3 : listSplit$default) {
            if (((String) t3).length() > 0) {
                r9.add(t3);
            }
        }
        return r9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadWriteProperty
    public void setValue(Object thisRef, KProperty<?> property, T value) {
        Intrinsics.checkParameterIsNotNull(property, "property");
        SharedPreferences.Editor editorEdit = b().edit();
        T t = this.d;
        if (t instanceof Boolean) {
            String str = this.c;
            if (value == 0) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            editorEdit.putBoolean(str, ((Boolean) value).booleanValue());
        } else if (t instanceof String) {
            String str2 = this.c;
            if (value == 0) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            editorEdit.putString(str2, (String) value);
        } else if (t instanceof Integer) {
            String str3 = this.c;
            if (value == 0) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            editorEdit.putInt(str3, ((Integer) value).intValue());
        } else if (t instanceof Float) {
            String str4 = this.c;
            if (value == 0) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
            }
            editorEdit.putFloat(str4, ((Float) value).floatValue());
        } else if (t instanceof Long) {
            String str5 = this.c;
            if (value == 0) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            editorEdit.putLong(str5, ((Long) value).longValue());
        } else if (t instanceof Set) {
            String str6 = this.c;
            if (value == 0) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
            }
            editorEdit.putStringSet(str6, TypeIntrinsics.asMutableSet(value));
        } else {
            if (!(t instanceof List)) {
                throw new IllegalArgumentException("illegal type");
            }
            String str7 = this.c;
            if (value == 0) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            }
            editorEdit.putString(str7, CollectionsKt.joinToString$default((List) value, ",", null, null, 0, null, null, 62, null));
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    public /* synthetic */ PrefDelegate(Context context, String str, Object obj, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, obj, (i & 8) != 0 ? null : str2);
    }
}
