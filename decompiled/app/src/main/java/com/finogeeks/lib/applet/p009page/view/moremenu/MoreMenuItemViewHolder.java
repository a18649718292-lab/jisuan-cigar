package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MoreMenuItemViewHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B0\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0017J\u0010\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020\nH\u0016J\b\u0010$\u001a\u00020\nH\u0016J\b\u0010%\u001a\u00020\nH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "onMenuItemClicked", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", "Lkotlin/ParameterName;", "name", "menuItem", "", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "flRoot", "Landroid/widget/FrameLayout;", "ivIcon", "Landroid/widget/ImageView;", "getIvIcon", "()Landroid/widget/ImageView;", "getOnMenuItemClicked", "()Lkotlin/jvm/functions/Function1;", "rlIcon", "Landroid/widget/RelativeLayout;", "getRlIcon", "()Landroid/widget/RelativeLayout;", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "getIconLayoutBackgroundResource", "", "isEnable", "", "loadIcon", "loadImage", "onBind", "onLoadIconFailure", "onLoadIconSuccess", "onLoadImageSuccess", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class MoreMenuItemViewHolder extends RecyclerView.ViewHolder {
    private final FrameLayout a;
    private final RelativeLayout b;
    private final ImageView c;
    private final TextView d;
    private final Function1<MoreMenuItem, Unit> e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.g$a */
    /* JADX INFO: compiled from: MoreMenuItemViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"loadImage", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ Ref.ObjectRef d;
        final /* synthetic */ Ref.IntRef e;
        final /* synthetic */ MoreMenuItem f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreMenuItemViewHolder.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/page/view/moremenu/MoreMenuItemViewHolder$loadImage$1$1", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class C0198a implements BitmapCallback {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.g$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MoreMenuItemViewHolder.kt */
            static final class RunnableC0199a implements Runnable {
                RunnableC0199a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = a.this;
                    Ref.IntRef intRef = aVar.e;
                    int i = intRef.element;
                    if (i >= 3) {
                        MoreMenuItemViewHolder.this.b(aVar.f);
                    } else {
                        intRef.element = i + 1;
                        aVar.invoke2();
                    }
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.g$a$a$b */
            /* JADX INFO: compiled from: MoreMenuItemViewHolder.kt */
            static final class b implements Runnable {
                final /* synthetic */ Bitmap c;

                b(Bitmap bitmap) {
                    this.c = bitmap;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    MoreMenuItemViewHolder.this.getC().setVisibility(0);
                    MoreMenuItemViewHolder.this.getC().setImageBitmap(this.c);
                    MoreMenuItemViewHolder.this.f();
                }
            }

            C0198a() {
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onLoadSuccess(Bitmap r) {
                Intrinsics.checkParameterIsNotNull(r, "r");
                MoreMenuItemViewHolder.this.itemView.post(new b(r));
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadFailure() {
                FLog.d$default("MoreMenu", "onLoadFailure : " + a.this.e.element, null, 4, null);
                MoreMenuItemViewHolder.this.itemView.post(new RunnableC0199a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.IntRef intRef, MoreMenuItem moreMenuItem) {
            super(0);
            this.c = objectRef;
            this.d = objectRef2;
            this.e = intRef;
            this.f = moreMenuItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImageLoader.Companion companion = ImageLoader.INSTANCE;
            View itemView = MoreMenuItemViewHolder.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            Context context = itemView.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "itemView.context");
            companion.get(context).load((String) this.c.element, (FinAppInfo) this.d.element, new C0198a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.g$b */
    /* JADX INFO: compiled from: MoreMenuItemViewHolder.kt */
    static final class b implements View.OnClickListener {
        final /* synthetic */ MoreMenuItem c;

        b(MoreMenuItem moreMenuItem) {
            this.c = moreMenuItem;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreMenuItemViewHolder.this.b().invoke(this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MoreMenuItemViewHolder(View itemView, Function1<? super MoreMenuItem, Unit> onMenuItemClicked) {
        super(itemView);
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        Intrinsics.checkParameterIsNotNull(onMenuItemClicked, "onMenuItemClicked");
        this.e = onMenuItemClicked;
        FrameLayout frameLayout = (FrameLayout) itemView.findViewById(R.id.flRoot);
        Intrinsics.checkExpressionValueIsNotNull(frameLayout, "itemView.flRoot");
        this.a = frameLayout;
        RelativeLayout relativeLayout = (RelativeLayout) itemView.findViewById(R.id.rlIcon);
        Intrinsics.checkExpressionValueIsNotNull(relativeLayout, "itemView.rlIcon");
        this.b = relativeLayout;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.ivIcon);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivIcon");
        this.c = imageView;
        TextView textView = (TextView) itemView.findViewById(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTitle");
        this.d = textView;
    }

    public final Function1<MoreMenuItem, Unit> b() {
        return this.e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RelativeLayout getB() {
        return this.b;
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MoreMenuItem moreMenuItem) {
        int icon = moreMenuItem.getIcon();
        Drawable drawable = null;
        if (icon != -1) {
            try {
                View itemView = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
                drawable = ContextCompat.getDrawable(itemView.getContext(), icon);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (drawable == null) {
            this.c.setVisibility(8);
            d();
        } else {
            this.c.setVisibility(0);
            this.c.setImageDrawable(drawable);
            e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.finogeeks.lib.applet.client.FinAppInfo] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.String] */
    private final void c(MoreMenuItem moreMenuItem) {
        String darkImage;
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "itemView.context");
        boolean zAreEqual = Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(context), "dark");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (!zAreEqual || (darkImage = moreMenuItem.getDarkImage()) == null || StringsKt.isBlank(darkImage)) ? moreMenuItem.getImage() : moreMenuItem.getDarkImage();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        Context context2 = itemView2.getContext();
        if (context2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
        }
        objectRef2.element = ((FinAppHomeActivity) context2).a().getC();
        if (!URLUtil.isNetworkUrl((String) objectRef.element)) {
            objectRef.element = ((FinAppInfo) objectRef2.element).getFinStoreConfig().getApiServer() + ((String) objectRef.element);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        new a(objectRef, objectRef2, intRef, moreMenuItem).invoke2();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ImageView getC() {
        return this.c;
    }

    public void a(MoreMenuItem menuItem) {
        String darkImage;
        Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
        this.a.setOnClickListener(new b(menuItem));
        if (menuItem.isEnable()) {
            this.a.setEnabled(true);
            this.b.setBackgroundResource(a(true));
            this.c.setAlpha(1.0f);
            this.d.setAlpha(1.0f);
        } else {
            this.a.setEnabled(false);
            this.b.setBackgroundResource(a(false));
            this.c.setAlpha(0.2f);
            this.d.setAlpha(0.4f);
        }
        this.d.setText(menuItem.getTitle());
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "itemView.context");
        String image = (!Intrinsics.areEqual(ThemeModeUtil.getCurrentThemeMode(context), "dark") || (darkImage = menuItem.getDarkImage()) == null || StringsKt.isBlank(darkImage)) ? menuItem.getImage() : menuItem.getDarkImage();
        if (image == null || StringsKt.isBlank(image)) {
            b(menuItem);
        } else {
            c(menuItem);
        }
    }

    public int a(boolean z) {
        if (z) {
            return R.drawable.fin_applet_selector_more_menu_item_icon_bg;
        }
        return R.drawable.fin_applet_selector_more_menu_item_icon_bg_disable;
    }
}
