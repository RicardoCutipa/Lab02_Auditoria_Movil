package com.snaptube.premium.files;

import com.snaptube.util.ProductionEnv;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.FilesDialogHelper$tryShowShareDialog$1", f = "FilesDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class FilesDialogHelper$tryShowShareDialog$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ FilesDialogHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilesDialogHelper$tryShowShareDialog$1(FilesDialogHelper filesDialogHelper, Continuation<? super FilesDialogHelper$tryShowShareDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = filesDialogHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FilesDialogHelper$tryShowShareDialog$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FilesFragment filesFragment;
        boolean l0;
        boolean k0;
        boolean n0;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            FilesDialogHelper filesDialogHelper = this.this$0;
            filesFragment = filesDialogHelper.f;
            l0 = filesDialogHelper.l0(filesFragment);
            if (l0) {
                k0 = this.this$0.k0();
                if (k0) {
                    n0 = this.this$0.n0();
                    if (!n0) {
                        this.this$0.s0();
                        return dd8.a;
                    }
                    ProductionEnv.d("FilesDialogHelper", "tryShowShareDialog isIn24Hour = true");
                    return dd8.a;
                }
                ProductionEnv.d("FilesDialogHelper", "tryShowShareDialog checkFinishCountFlag = false");
                return dd8.a;
            }
            ProductionEnv.d("FilesDialogHelper", "tryShowShareDialog fragmentIsVisible = false");
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((FilesDialogHelper$tryShowShareDialog$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
