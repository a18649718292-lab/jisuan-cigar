package com.finogeeks.lib.applet.externallib.wheel.adapter;

import com.finogeeks.lib.applet.externallib.wheel.c.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.wheel.b.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Adapters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001>B\u0019\b\u0007\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010,\u001a\n\u0012\u0004\u0012\u0002H-\u0018\u00010\u0004\"\u0004\b\u0001\u0010-J\u001b\u0010.\u001a\u0004\u0018\u0001H-\"\u0004\b\u0001\u0010-2\u0006\u0010/\u001a\u00020\u001c¢\u0006\u0002\u00100J\u0017\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0002\b3J\u0015\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001cH\u0010¢\u0006\u0002\b6J\u0013\u00107\u001a\u0004\u0018\u0001H-\"\u0004\b\u0001\u0010-¢\u0006\u0002\u00108J\u0006\u00109\u001a\u00020\u001cJ\u001c\u0010:\u001a\u00020\u001c2\b\u00102\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010;\u001a\u00020<H\u0007J\u001a\u0010=\u001a\u00020\u001c2\b\u00102\u001a\u0004\u0018\u00010\u000e2\u0006\u0010;\u001a\u00020<H\u0002R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R4\u0010\u001a\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/finogeeks/lib/applet/externallib/wheel/adapter/ArrayWheelAdapter;", "T", "Lcom/finogeeks/lib/applet/externallib/wheel/adapter/BaseWheelAdapter;", "data", "", "(Ljava/util/List;)V", "finishScrollCallback", "Lcom/finogeeks/lib/applet/externallib/wheel/adapter/ArrayWheelAdapter$OnFinishScrollCallback;", "getFinishScrollCallback$finapplet_release", "()Lcom/finogeeks/lib/applet/externallib/wheel/adapter/ArrayWheelAdapter$OnFinishScrollCallback;", "setFinishScrollCallback$finapplet_release", "(Lcom/finogeeks/lib/applet/externallib/wheel/adapter/ArrayWheelAdapter$OnFinishScrollCallback;)V", "formatterBlock", "Lkotlin/Function1;", "", "", "getFormatterBlock$finapplet_release", "()Lkotlin/jvm/functions/Function1;", "setFormatterBlock$finapplet_release", "(Lkotlin/jvm/functions/Function1;)V", "itemIndexer", "Lcom/finogeeks/lib/applet/externallib/wheel/adapter/ItemIndexer;", "getItemIndexer$finapplet_release", "()Lcom/finogeeks/lib/applet/externallib/wheel/adapter/ItemIndexer;", "setItemIndexer$finapplet_release", "(Lcom/finogeeks/lib/applet/externallib/wheel/adapter/ItemIndexer;)V", "itemIndexerBlock", "Lkotlin/Function2;", "", "getItemIndexerBlock$finapplet_release", "()Lkotlin/jvm/functions/Function2;", "setItemIndexerBlock$finapplet_release", "(Lkotlin/jvm/functions/Function2;)V", "selectedItemPosition", "getSelectedItemPosition$finapplet_release", "()I", "setSelectedItemPosition$finapplet_release", "(I)V", "textFormatter", "Lcom/finogeeks/lib/applet/externallib/wheel/formatter/TextFormatter;", "getTextFormatter$finapplet_release", "()Lcom/finogeeks/lib/applet/externallib/wheel/formatter/TextFormatter;", "setTextFormatter$finapplet_release", "(Lcom/finogeeks/lib/applet/externallib/wheel/formatter/TextFormatter;)V", "getDataList", "V", "getItem", "position", "(I)Ljava/lang/Object;", "getItemText", "item", "getItemText$finapplet_release", "getItemTextByIndex", "index", "getItemTextByIndex$finapplet_release", "getSelectedItem", "()Ljava/lang/Object;", "getSelectedPosition", "indexOf", "isCompareFormatText", "", "internalIndexOf", "OnFinishScrollCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class ArrayWheelAdapter<T> extends BaseWheelAdapter<T> {
    private b f;
    private Function1<Object, String> g;
    private int h;
    private c i;
    private Function2<? super ArrayWheelAdapter<?>, Object, Integer> j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.wheel.b.a$a */
    /* JADX INFO: compiled from: Adapters.kt */
    public interface a {
    }

    public ArrayWheelAdapter(List<? extends T> list) {
        super(list);
    }

    private final int b(Object obj, boolean z) {
        int size = a().size();
        for (int i = 0; i < size; i++) {
            if (z) {
                if (Intrinsics.areEqual(c(i), obj)) {
                    return i;
                }
            } else if (Intrinsics.areEqual(a().get(i), obj)) {
                return i;
            }
        }
        return -1;
    }

    public final void a(a aVar) {
    }

    public final void a(b bVar) {
        this.f = bVar;
    }

    public String c(int i) {
        int iB = b();
        if (iB == 0) {
            return "";
        }
        if (!getC()) {
            return (i >= 0 && iB > i) ? a(a(i)) : "";
        }
        int i2 = i % iB;
        if (i2 < 0) {
            i2 += iB;
        }
        return a(a(i2));
    }

    public final void d(int i) {
        this.h = i;
    }

    public final <V> V e() {
        return (V) b(this.h);
    }

    public final void a(Function1<Object, String> function1) {
        this.g = function1;
    }

    public final void a(c cVar) {
        this.i = cVar;
    }

    public final void a(Function2<? super ArrayWheelAdapter<?>, Object, Integer> function2) {
        this.j = function2;
    }

    public String a(Object obj) {
        String string;
        String strInvoke;
        String strA;
        b bVar = this.f;
        if (bVar != null && (strA = bVar.a(obj)) != null) {
            return strA;
        }
        Function1<Object, String> function1 = this.g;
        if (function1 == null || (strInvoke = function1.invoke(obj)) == null) {
            return (obj == null || (string = obj.toString()) == null) ? "" : string;
        }
        return strInvoke;
    }

    public final int a(Object obj, boolean z) {
        Integer numInvoke;
        c cVar = this.i;
        if (cVar != null) {
            return cVar.a(this, obj);
        }
        Function2<? super ArrayWheelAdapter<?>, Object, Integer> function2 = this.j;
        return (function2 == null || (numInvoke = function2.invoke(this, obj)) == null) ? b(obj, z) : numInvoke.intValue();
    }

    public final <V> V b(int i) {
        T tA = a(i);
        if (tA instanceof Object) {
            return tA;
        }
        return null;
    }
}
