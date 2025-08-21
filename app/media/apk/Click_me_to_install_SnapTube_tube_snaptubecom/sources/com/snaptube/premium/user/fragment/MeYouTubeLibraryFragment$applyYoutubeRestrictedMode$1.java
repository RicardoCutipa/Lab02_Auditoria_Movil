package com.snaptube.premium.user.fragment;

import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.fh4;
import o.jv2;
import o.nn1;
import o.q48;
import o.u56;
import o.vv7;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1", f = "MeYouTubeLibraryFragment.kt", i = {}, l = {Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ boolean $activeRestrictedMode;
    int label;
    final /* synthetic */ MeYouTubeLibraryFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1$1", f = "MeYouTubeLibraryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        int label;
        final /* synthetic */ MeYouTubeLibraryFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MeYouTubeLibraryFragment meYouTubeLibraryFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = meYouTubeLibraryFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Dialog dialog;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                FragmentActivity activity = this.this$0.getActivity();
                dialog = this.this$0.g;
                u56.c(activity, dialog);
                this.this$0.b3();
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1$2", f = "MeYouTubeLibraryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements jv2 {
        final /* synthetic */ Exception $e;
        int label;
        final /* synthetic */ MeYouTubeLibraryFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MeYouTubeLibraryFragment meYouTubeLibraryFragment, Exception exc, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = meYouTubeLibraryFragment;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Dialog dialog;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                this.this$0.y3();
                FragmentActivity activity = this.this$0.getActivity();
                if (vv7.U(activity)) {
                    q48.l(activity, R.string.toast_operation_failed);
                    dialog = this.this$0.g;
                    u56.c(activity, dialog);
                }
                ProductionEnv.throwExceptForDebugging(this.$e);
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass2) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1(boolean z, MeYouTubeLibraryFragment meYouTubeLibraryFragment, Continuation<? super MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1> continuation) {
        super(2, continuation);
        this.$activeRestrictedMode = z;
        this.this$0 = meYouTubeLibraryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1(this.$activeRestrictedMode, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        try {
        } catch (Exception e) {
            fh4 c = nn1.c();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, e, null);
            this.label = 2;
            if (xd0.g(c, anonymousClass2, this) == f) {
                return f;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c.b(obj);
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c.b(obj);
        } else {
            c.b(obj);
            PhoenixApplication.B().b().s().updateSafeMode(this.$activeRestrictedMode);
            fh4 c2 = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (xd0.g(c2, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
