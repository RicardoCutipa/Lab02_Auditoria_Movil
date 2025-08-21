package com.snaptube.premium.search;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.search.HotQueryFragment;
import com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel;
import com.snaptube.util.ViewExtKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.gk3;
import o.jv2;
import o.sq8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.search.HotQueryFragment$showClipboardPrompt$1", f = "HotQueryFragment.kt", i = {0, 0}, l = {652}, m = "invokeSuspend", n = {"clipboardPrompt", "cover"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
public final class HotQueryFragment$showClipboardPrompt$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $url;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HotQueryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotQueryFragment$showClipboardPrompt$1(HotQueryFragment hotQueryFragment, String str, Continuation<? super HotQueryFragment$showClipboardPrompt$1> continuation) {
        super(2, continuation);
        this.this$0 = hotQueryFragment;
        this.$url = str;
    }

    public static final void h(HotQueryFragment hotQueryFragment, String str, View view) {
        ClipboardLinkViewModel Z5;
        ClipboardLinkViewModel Z52;
        hotQueryFragment.b6();
        Z5 = hotQueryFragment.Z5();
        Z5.V(str);
        Z52 = hotQueryFragment.Z5();
        Context requireContext = hotQueryFragment.requireContext();
        cr3.e(requireContext, "requireContext()");
        Z52.d0(requireContext, str, "homesearch_clipboard");
        sq8.b("click_search_copy_url", str, "copy_url");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HotQueryFragment$showClipboardPrompt$1(this.this$0, this.$url, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        final View X5;
        ClipboardLinkViewModel Z5;
        ClipboardLinkViewModel Z52;
        ImageView imageView;
        ClipboardLinkViewModel Z53;
        ClipboardLinkViewModel Z54;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                imageView = (ImageView) this.L$1;
                X5 = (View) this.L$0;
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            X5 = this.this$0.X5();
            if (X5 == null) {
                return dd8.a;
            }
            ImageView imageView2 = (ImageView) X5.findViewById(R.id.iv_cover);
            imageView2.setImageDrawable(gk3.h(this.this$0.requireContext(), R.drawable.bg_default_cover_place_holder, R.drawable.ic_copylink));
            ((TextView) X5.findViewById(R.id.tv_sub_title)).setText(this.$url);
            final HotQueryFragment hotQueryFragment = this.this$0;
            final String str = this.$url;
            X5.setOnClickListener(new View.OnClickListener() { // from class: com.snaptube.premium.search.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HotQueryFragment$showClipboardPrompt$1.h(HotQueryFragment.this, str, view);
                }
            });
            Z5 = this.this$0.Z5();
            Z5.W(this.$url);
            sq8.b("searches_exposure", this.$url, "copy_url");
            Z52 = this.this$0.Z5();
            Context requireContext = this.this$0.requireContext();
            cr3.e(requireContext, "requireContext()");
            String str2 = this.$url;
            this.L$0 = X5;
            this.L$1 = imageView2;
            this.label = 1;
            Object N = Z52.N(requireContext, str2, "homesearch_clipboard", this);
            if (N == f) {
                return f;
            }
            imageView = imageView2;
            obj = N;
        }
        String str3 = (String) obj;
        if (str3 != null) {
            HotQueryFragment hotQueryFragment2 = this.this$0;
            cr3.e(imageView, "cover");
            hotQueryFragment2.y6(str3, imageView);
        }
        Z53 = this.this$0.Z5();
        Z53.X(this.this$0);
        Z54 = this.this$0.Z5();
        Z54.S().i(this.this$0, new HotQueryFragment.e(new vu2() { // from class: com.snaptube.premium.search.HotQueryFragment$showClipboardPrompt$1.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Boolean) obj2);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                View view = X5;
                cr3.e(bool, "it");
                ViewExtKt.g(view, bool.booleanValue());
            }
        }));
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HotQueryFragment$showClipboardPrompt$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
