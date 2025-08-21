package com.dayuwuxian.clean.ui.photo;

import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.base.BaseFragment;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/databinding/ViewDataBinding;", "T", "Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.PhotoDetailActionKt$navigateUpIfDataEmpty$1", f = "PhotoDetailAction.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoDetailActionKt$navigateUpIfDataEmpty$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ boolean $canNavigateUp;
    final /* synthetic */ vu2 $dataEmpty;
    final /* synthetic */ BaseFragment<ViewDataBinding> $fragment;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoDetailActionKt$navigateUpIfDataEmpty$1(boolean z, vu2 vu2Var, BaseFragment<ViewDataBinding> baseFragment, Continuation<? super PhotoDetailActionKt$navigateUpIfDataEmpty$1> continuation) {
        super(2, continuation);
        this.$canNavigateUp = z;
        this.$dataEmpty = vu2Var;
        this.$fragment = baseFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoDetailActionKt$navigateUpIfDataEmpty$1(this.$canNavigateUp, this.$dataEmpty, this.$fragment, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            if (this.$canNavigateUp) {
                vu2 vu2Var = this.$dataEmpty;
                this.label = 1;
                obj = vu2Var.invoke(this);
                if (obj == f) {
                    return f;
                }
            }
            return dd8.a;
        }
        if (((Boolean) obj).booleanValue()) {
            this.$fragment.onBackPressed();
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoDetailActionKt$navigateUpIfDataEmpty$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
