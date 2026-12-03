package com.finogeeks.lib.applet.main.game;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.service.IService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IGameContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000b0\u000eH&J\b\u0010\u000f\u001a\u00020\tH&J\b\u0010\u0010\u001a\u00020\u000bH&J\b\u0010\u0011\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/main/game/IGameContainer;", "Lcom/finogeeks/lib/applet/service/IService;", "playground", "Landroid/view/ViewGroup;", "getPlayground", "()Landroid/view/ViewGroup;", "captureContentAsBitmap", "Landroid/graphics/Bitmap;", "snapshotWholePage", "", "getBitmap", "", "full", "onGet", "Lkotlin/Function1;", "isStartedUp", "onGameServiceReady", "startup", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IGameContainer extends IService {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.i.b$a */
    /* JADX INFO: compiled from: IGameContainer.kt */
    public static final class a {
        public static void a(IGameContainer iGameContainer, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IService.a.a(iGameContainer, str, str2, num, valueCallback);
        }

        public static void b(IGameContainer iGameContainer, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IService.a.b(iGameContainer, str, str2, num, valueCallback);
        }
    }

    void a(boolean z, Function1<? super Bitmap, Unit> function1);

    boolean d();

    ViewGroup e();

    void f();

    void g();
}
