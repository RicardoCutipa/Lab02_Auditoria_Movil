package com.dayuwuxian.clean.ui.photo;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1", f = "SimilarPhotoFragment.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExtensionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt$launchAndRepeatWithViewLifecycle$1\n*L\n1#1,202:1\n*E\n"})
/* loaded from: classes2.dex */
public final class SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Lifecycle.State $minActiveState;
    final /* synthetic */ Fragment $this_launchAndRepeatWithViewLifecycle;
    int label;
    final /* synthetic */ SimilarPhotoFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1$1", f = "SimilarPhotoFragment.kt", i = {}, l = {Sdk.SDKError.Reason.AD_IS_LOADING_VALUE}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nExtensionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt$launchAndRepeatWithViewLifecycle$1$1\n+ 2 SimilarPhotoFragment.kt\ncom/dayuwuxian/clean/ui/photo/SimilarPhotoFragment\n*L\n1#1,202:1\n195#2:203\n*E\n"})
    /* renamed from: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SimilarPhotoFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, SimilarPhotoFragment similarPhotoFragment) {
            super(2, continuation);
            this.this$0 = similarPhotoFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.this$0);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object f = dr3.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c.b(obj);
            } else {
                c.b(obj);
                c61 c61Var = (c61) this.L$0;
                hz4 D0 = this.this$0.h3().D0();
                SimilarPhotoFragment$subscribeViewModel$1$1 similarPhotoFragment$subscribeViewModel$1$1 = new SimilarPhotoFragment$subscribeViewModel$1$1(this.this$0);
                this.label = 1;
                if (D0.collect(similarPhotoFragment$subscribeViewModel$1$1, this) == f) {
                    return f;
                }
            }
            throw new KotlinNothingValueException();
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(Fragment fragment, Lifecycle.State state, Continuation continuation, SimilarPhotoFragment similarPhotoFragment) {
        super(2, continuation);
        this.$this_launchAndRepeatWithViewLifecycle = fragment;
        this.$minActiveState = state;
        this.this$0 = similarPhotoFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(this.$this_launchAndRepeatWithViewLifecycle, this.$minActiveState, continuation, this.this$0);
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
            Lifecycle lifecycle = this.$this_launchAndRepeatWithViewLifecycle.getViewLifecycleOwner().getLifecycle();
            Lifecycle.State state = this.$minActiveState;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.this$0);
            this.label = 1;
            if (RepeatOnLifecycleKt.a(lifecycle, state, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
