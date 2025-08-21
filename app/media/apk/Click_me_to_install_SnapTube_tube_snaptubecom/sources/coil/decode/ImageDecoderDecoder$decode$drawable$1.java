package coil.decode;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.i;
import o.jv2;
import o.ri3;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "coil.decode.ImageDecoderDecoder$decode$drawable$1", f = "ImageDecoderDecoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes.dex */
public final class ImageDecoderDecoder$decode$drawable$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Drawable $baseDrawable;
    final /* synthetic */ tu2 $onEnd;
    final /* synthetic */ tu2 $onStart;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDecoderDecoder$decode$drawable$1(Drawable drawable, tu2 tu2Var, tu2 tu2Var2, Continuation<? super ImageDecoderDecoder$decode$drawable$1> continuation) {
        super(2, continuation);
        this.$baseDrawable = drawable;
        this.$onStart = tu2Var;
        this.$onEnd = tu2Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ImageDecoderDecoder$decode$drawable$1(this.$baseDrawable, this.$onStart, this.$onEnd, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            ri3.a(this.$baseDrawable).registerAnimationCallback(i.b(this.$onStart, this.$onEnd));
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ImageDecoderDecoder$decode$drawable$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
