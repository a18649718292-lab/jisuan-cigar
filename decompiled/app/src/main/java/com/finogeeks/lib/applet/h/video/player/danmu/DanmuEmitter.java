package com.finogeeks.lib.applet.h.video.player.danmu;

import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DanmuEmitter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112'\u0010\u0013\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000e0\u0014J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0005J\u0006\u0010\u001b\u001a\u00020\u000eJ\u0014\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015J\u0006\u0010\u001e\u001a\u00020\u000eR\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/danmu/DanmuEmitter;", "", "()V", "danmuList", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$DanmakuItem;", "Lkotlin/collections/ArrayList;", "isActive", "", "()Z", "setActive", "(Z)V", "paused", "clean", "", "emit", "timeInMillsFrom", "", "timeInMillsTo", "callback", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "dms", "insertDanmakuItem", "DanmakuItem", "pause", "reload", "list", "resume", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class DanmuEmitter {
    private final ArrayList<PlayerOptions.DanmakuItem> a = new ArrayList<>();
    private boolean b;
    private boolean c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.c$a */
    /* JADX INFO: compiled from: DanmuEmitter.kt */
    static final class a extends Lambda implements Function3<PlayerOptions.DanmakuItem, Integer, Integer, Integer> {
        final /* synthetic */ PlayerOptions.DanmakuItem c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(PlayerOptions.DanmakuItem danmakuItem) {
            super(3);
            this.c = danmakuItem;
        }

        public final int a(PlayerOptions.DanmakuItem dmItem, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(dmItem, "dmItem");
            if (DanmuEmitter.this.a.isEmpty()) {
                return -1;
            }
            if (DanmuEmitter.this.a.size() == 1) {
                return dmItem.getTimeInMills() >= ((PlayerOptions.DanmakuItem) DanmuEmitter.this.a.get(0)).getTimeInMills() ? 1 : 0;
            }
            if (i2 - i == 1) {
                return i2;
            }
            int i3 = (i + i2) / 2;
            Object obj = DanmuEmitter.this.a.get(i3);
            Intrinsics.checkExpressionValueIsNotNull(obj, "danmuList[binaryIndex]");
            PlayerOptions.DanmakuItem danmakuItem = (PlayerOptions.DanmakuItem) obj;
            int i4 = i3 + 1;
            Object obj2 = DanmuEmitter.this.a.get(i4);
            Intrinsics.checkExpressionValueIsNotNull(obj2, "danmuList[binaryIndex1]");
            long timeInMills = danmakuItem.getTimeInMills();
            long timeInMills2 = ((PlayerOptions.DanmakuItem) obj2).getTimeInMills();
            long timeInMills3 = dmItem.getTimeInMills();
            if (timeInMills <= timeInMills3 && timeInMills2 > timeInMills3) {
                return i4;
            }
            return this.c.getTimeInMills() >= danmakuItem.getTimeInMills() ? a(dmItem, i3, i2) : a(dmItem, i, i3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(PlayerOptions.DanmakuItem danmakuItem, Integer num, Integer num2) {
            return Integer.valueOf(a(danmakuItem, num.intValue(), num2.intValue()));
        }
    }

    public final void b() {
        this.c = true;
    }

    public final void c() {
        this.c = false;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    public final void a(boolean z) {
        this.b = z;
    }

    public final void a(List<PlayerOptions.DanmakuItem> list) {
        Intrinsics.checkParameterIsNotNull(list, "list");
        this.a.clear();
        this.a.addAll(list);
    }

    public final void a(PlayerOptions.DanmakuItem DanmakuItem) {
        Intrinsics.checkParameterIsNotNull(DanmakuItem, "DanmakuItem");
        int iA = new a(DanmakuItem).a(DanmakuItem, 0, this.a.size() - 1);
        if (iA < 0) {
            this.a.add(DanmakuItem);
        } else {
            this.a.add(iA, DanmakuItem);
        }
    }

    public final void a(int i, int i2, Function1<? super List<PlayerOptions.DanmakuItem>, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.b && !this.c) {
            ArrayList<PlayerOptions.DanmakuItem> arrayList = this.a;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                long j = i2;
                long j2 = i;
                long timeInMills = ((PlayerOptions.DanmakuItem) obj).getTimeInMills();
                if (j2 <= timeInMills && j > timeInMills) {
                    arrayList2.add(obj);
                }
            }
            callback.invoke(arrayList2);
        }
    }
}
