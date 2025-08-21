package com.snaptube.premium.home.social;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.ux0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.social.SocialGuideFragment$loadImageWithTimeout$2", f = "SocialGuideFragment.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class SocialGuideFragment$loadImageWithTimeout$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ int $fallbackResId;
    final /* synthetic */ ImageView $imageView;
    final /* synthetic */ Ref$BooleanRef $isLoaded;
    final /* synthetic */ ux0 $job;
    final /* synthetic */ long $timeoutMillis;
    int label;
    final /* synthetic */ SocialGuideFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.home.social.SocialGuideFragment$loadImageWithTimeout$2$1", f = "SocialGuideFragment.kt", i = {}, l = {Token.TO_DOUBLE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.home.social.SocialGuideFragment$loadImageWithTimeout$2$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ ux0 $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ux0 ux0Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$job = ux0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$job, continuation);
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
                ux0 ux0Var = this.$job;
                this.label = 1;
                if (ux0Var.U(this) == f) {
                    return f;
                }
            }
            return dd8.a;
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialGuideFragment$loadImageWithTimeout$2(long j, Ref$BooleanRef ref$BooleanRef, SocialGuideFragment socialGuideFragment, ImageView imageView, int i, ux0 ux0Var, Continuation<? super SocialGuideFragment$loadImageWithTimeout$2> continuation) {
        super(2, continuation);
        this.$timeoutMillis = j;
        this.$isLoaded = ref$BooleanRef;
        this.this$0 = socialGuideFragment;
        this.$imageView = imageView;
        this.$fallbackResId = i;
        this.$job = ux0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SocialGuideFragment$loadImageWithTimeout$2(this.$timeoutMillis, this.$isLoaded, this.this$0, this.$imageView, this.$fallbackResId, this.$job, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
                long j = this.$timeoutMillis;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$job, null);
                this.label = 1;
                if (TimeoutKt.c(j, anonymousClass1, this) == f) {
                    return f;
                }
            }
        } catch (TimeoutCancellationException unused) {
            if (!this.$isLoaded.element) {
                com.bumptech.glide.a.x(this.this$0).h(this.$imageView);
                this.$imageView.setImageResource(this.$fallbackResId);
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SocialGuideFragment$loadImageWithTimeout$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
