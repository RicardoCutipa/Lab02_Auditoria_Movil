package com.snaptube.premium.controller;

import androidx.fragment.app.Fragment;
import com.snaptube.ktx.fragment.FragmentKt;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.controller.BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1", f = "BaseSpaceTipDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $positionSource;
    int label;
    final /* synthetic */ BaseSpaceTipDialogHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1(BaseSpaceTipDialogHelper baseSpaceTipDialogHelper, String str, Continuation<? super BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = baseSpaceTipDialogHelper;
        this.$positionSource = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1(this.this$0, this.$positionSource, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Fragment fragment;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            fragment = this.this$0.a;
            if (FragmentKt.d(fragment)) {
                final BaseSpaceTipDialogHelper baseSpaceTipDialogHelper = this.this$0;
                final String str = this.$positionSource;
                baseSpaceTipDialogHelper.o(new vu2() { // from class: com.snaptube.premium.controller.BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke(((Number) obj2).longValue());
                        return dd8.a;
                    }

                    public final void invoke(long j) {
                        BaseSpaceTipDialogHelper.this.i(j, str);
                    }
                });
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
