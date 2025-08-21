package com.snaptube.premium.preview.audio;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$doCreateFragment$1", f = "LocalMediaPreviewActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class LocalMediaPreviewActivity$doCreateFragment$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ LocalMediaPreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalMediaPreviewActivity$doCreateFragment$1(LocalMediaPreviewActivity localMediaPreviewActivity, Continuation<? super LocalMediaPreviewActivity$doCreateFragment$1> continuation) {
        super(2, continuation);
        this.this$0 = localMediaPreviewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new LocalMediaPreviewActivity$doCreateFragment$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            LocalMediaPreviewActivity localMediaPreviewActivity = this.this$0;
            Intent intent = localMediaPreviewActivity.getIntent();
            cr3.e(intent, "intent");
            localMediaPreviewActivity.b1(intent);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((LocalMediaPreviewActivity$doCreateFragment$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
