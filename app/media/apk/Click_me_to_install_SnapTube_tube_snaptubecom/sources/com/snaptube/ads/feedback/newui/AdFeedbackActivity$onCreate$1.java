package com.snaptube.ads.feedback.newui;

import android.os.Bundle;
import com.snaptube.ads.feedback.newui.AdFeedbackFragment;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ads.feedback.newui.AdFeedbackActivity$onCreate$1", f = "AdFeedbackActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AdFeedbackActivity$onCreate$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ AdFeedbackActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedbackActivity$onCreate$1(AdFeedbackActivity adFeedbackActivity, Continuation<? super AdFeedbackActivity$onCreate$1> continuation) {
        super(2, continuation);
        this.this$0 = adFeedbackActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdFeedbackActivity$onCreate$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            AdFeedbackFragment.a aVar = AdFeedbackFragment.x;
            AdFeedbackActivity adFeedbackActivity = this.this$0;
            Bundle extras = adFeedbackActivity.getIntent().getExtras();
            final AdFeedbackActivity adFeedbackActivity2 = this.this$0;
            aVar.c(adFeedbackActivity, extras, new tu2() { // from class: com.snaptube.ads.feedback.newui.AdFeedbackActivity$onCreate$1.1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m53invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m53invoke() {
                    AdFeedbackActivity.this.finish();
                }
            });
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdFeedbackActivity$onCreate$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
