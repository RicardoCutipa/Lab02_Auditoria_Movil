package com.snaptube.premium.home;

import com.snaptube.premium.whatsapp.WhatsAppStatusHelper;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "", "Ljava/io/File;", "<anonymous>", "(Lo/c61;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1", f = "MoreFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1 extends SuspendLambda implements jv2 {
    int label;

    public MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1(Continuation<? super MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            return WhatsAppStatusHelper.o();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super List<? extends File>> continuation) {
        return ((MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
