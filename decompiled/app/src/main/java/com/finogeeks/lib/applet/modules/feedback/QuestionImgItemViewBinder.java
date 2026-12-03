package com.finogeeks.lib.applet.modules.feedback;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: QuestionImgItemViewBinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016BS\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/modules/feedback/QuestionImgItemViewBinder;", "Lcom/finogeeks/lib/applet/externallib/multitype/ItemViewBinder;", "Lcom/finogeeks/lib/applet/modules/feedback/FeedbackQuestionImg;", "Lcom/finogeeks/lib/applet/modules/feedback/QuestionImgItemViewBinder$ViewHolder;", f.X, "Landroid/content/Context;", "itemClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bean", "", "deleteClick", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "ViewHolder", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class QuestionImgItemViewBinder extends com.finogeeks.lib.applet.f.b.c<com.finogeeks.lib.applet.modules.feedback.b, a> {
    private final Context a;
    private final Function1<com.finogeeks.lib.applet.modules.feedback.b, Unit> b;
    private final Function1<com.finogeeks.lib.applet.modules.feedback.b, Unit> c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.d$a */
    /* JADX INFO: compiled from: QuestionImgItemViewBinder.kt */
    public static final class a extends RecyclerView.ViewHolder {
        private final ImageView a;
        private final View b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View itemView) {
            super(itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.a = (ImageView) itemView.findViewById(R.id.tv_img);
            this.b = itemView.findViewById(R.id.ll_delete);
        }

        public final View a() {
            return this.b;
        }

        public final ImageView b() {
            return this.a;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.d$b */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/finogeeks/lib/applet/modules/ext/ViewKt$clickWithTrigger$1"}, k = 3, mv = {1, 1, 16})
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ long c;
        final /* synthetic */ QuestionImgItemViewBinder d;
        final /* synthetic */ com.finogeeks.lib.applet.modules.feedback.b e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.d$b$a */
        /* JADX INFO: compiled from: View.kt */
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.b.setClickable(true);
            }
        }

        public b(View view, long j, QuestionImgItemViewBinder questionImgItemViewBinder, com.finogeeks.lib.applet.modules.feedback.b bVar) {
            this.b = view;
            this.c = j;
            this.d = questionImgItemViewBinder;
            this.e = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            this.b.setClickable(false);
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            this.d.c.invoke(this.e);
            this.b.postDelayed(new a(), this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.d$c */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/finogeeks/lib/applet/modules/ext/ViewKt$clickWithTrigger$1"}, k = 3, mv = {1, 1, 16})
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ long c;
        final /* synthetic */ QuestionImgItemViewBinder d;
        final /* synthetic */ com.finogeeks.lib.applet.modules.feedback.b e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.d$c$a */
        /* JADX INFO: compiled from: View.kt */
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                c.this.b.setClickable(true);
            }
        }

        public c(View view, long j, QuestionImgItemViewBinder questionImgItemViewBinder, com.finogeeks.lib.applet.modules.feedback.b bVar) {
            this.b = view;
            this.c = j;
            this.d = questionImgItemViewBinder;
            this.e = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            this.b.setClickable(false);
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            this.d.b.invoke(this.e);
            this.b.postDelayed(new a(), this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuestionImgItemViewBinder(Context context, Function1<? super com.finogeeks.lib.applet.modules.feedback.b, Unit> itemClick, Function1<? super com.finogeeks.lib.applet.modules.feedback.b, Unit> deleteClick) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(itemClick, "itemClick");
        Intrinsics.checkParameterIsNotNull(deleteClick, "deleteClick");
        this.a = context;
        this.b = itemClick;
        this.c = deleteClick;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.b.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, com.finogeeks.lib.applet.modules.feedback.b item) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(item, "item");
        if (item.c()) {
            Context context = this.a;
            ImageView imageViewB = holder.b();
            Intrinsics.checkExpressionValueIsNotNull(imageViewB, "holder.tv_img");
            ImageLoaderKt.loadImage(context, imageViewB, item.b());
            View viewA = holder.a();
            Intrinsics.checkExpressionValueIsNotNull(viewA, "holder.delete");
            viewA.setVisibility(0);
            View viewA2 = holder.a();
            Intrinsics.checkExpressionValueIsNotNull(viewA2, "holder.delete");
            viewA2.setOnClickListener(new b(viewA2, 500L, this, item));
        } else {
            holder.b().setImageResource(R.drawable.fin_applet_fdbk_sdk_group_detail_addmember);
            View viewA3 = holder.a();
            Intrinsics.checkExpressionValueIsNotNull(viewA3, "holder.delete");
            viewA3.setVisibility(8);
        }
        ImageView imageViewB2 = holder.b();
        Intrinsics.checkExpressionValueIsNotNull(imageViewB2, "holder.tv_img");
        imageViewB2.setOnClickListener(new c(imageViewB2, 500L, this, item));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.b.c
    public a onCreateViewHolder(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        View viewInflate = inflater.inflate(R.layout.fin_applet_activity_feedback_img_item, parent, false);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "inflater.inflate(\n      …      false\n            )");
        return new a(viewInflate);
    }
}
