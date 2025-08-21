package com.snaptube.premium.home.social;

import android.widget.TextView;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.kd8;
import o.wq7;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.social.SocialPasteDownloadFragment$initEvent$5$1", f = "SocialPasteDownloadFragment.kt", i = {0}, l = {135}, m = "invokeSuspend", n = {"url"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSocialPasteDownloadFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialPasteDownloadFragment.kt\ncom/snaptube/premium/home/social/SocialPasteDownloadFragment$initEvent$5$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n262#2,2:248\n*S KotlinDebug\n*F\n+ 1 SocialPasteDownloadFragment.kt\ncom/snaptube/premium/home/social/SocialPasteDownloadFragment$initEvent$5$1\n*L\n142#1:248,2\n*E\n"})
/* loaded from: classes4.dex */
public final class SocialPasteDownloadFragment$initEvent$5$1 extends SuspendLambda implements jv2 {
    Object L$0;
    int label;
    final /* synthetic */ SocialPasteDownloadFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialPasteDownloadFragment$initEvent$5$1(SocialPasteDownloadFragment socialPasteDownloadFragment, Continuation<? super SocialPasteDownloadFragment$initEvent$5$1> continuation) {
        super(2, continuation);
        this.this$0 = socialPasteDownloadFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SocialPasteDownloadFragment$initEvent$5$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kd8 i3;
        String str;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) this.L$0;
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            this.this$0.t3("paste_to_download_button_click");
            String valueOf = String.valueOf(this.this$0.h3().c.getText());
            if (wq7.A(valueOf)) {
                i3 = this.this$0.i3();
                if (i3 != null) {
                    valueOf = i3.c();
                } else {
                    valueOf = null;
                }
                if (valueOf == null) {
                    valueOf = "";
                }
                if (CopyLinkDownloadUtils.a.a(valueOf)) {
                    this.this$0.h3().c.setText(valueOf);
                    this.L$0 = valueOf;
                    this.label = 1;
                    if (yi1.a(300L, this) == f) {
                        return f;
                    }
                    str = valueOf;
                }
            }
            if (CopyLinkDownloadUtils.a.a(valueOf)) {
                this.this$0.s3(valueOf);
                return dd8.a;
            }
            TextView textView = this.this$0.h3().h;
            cr3.e(textView, "binding.tvErrorTips");
            textView.setVisibility(0);
            return dd8.a;
        }
        this.this$0.s3(str);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SocialPasteDownloadFragment$initEvent$5$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
