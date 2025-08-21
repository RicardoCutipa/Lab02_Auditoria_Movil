package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import o.c61;
import o.dd8;
import o.dr3;
import o.io2;
import o.j24;
import o.jo2;
import o.jv2;
import o.mo2;
import o.nc0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1", f = "ChooseFormatAdRewardViewBinder.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ DownloadButton $downloadButton;
    final /* synthetic */ j24 $this_run;
    int label;
    final /* synthetic */ ChooseFormatAdRewardViewBinder this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1$1", f = "ChooseFormatAdRewardViewBinder.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ DownloadButton $downloadButton;
        final /* synthetic */ Ref$BooleanRef $hasShownAdPrompt;
        int label;
        final /* synthetic */ ChooseFormatAdRewardViewBinder this$0;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1$1$1", f = "ChooseFormatAdRewardViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C03961 extends SuspendLambda implements jv2 {
            final /* synthetic */ Ref$BooleanRef $hasShownAdPrompt;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03961(Ref$BooleanRef ref$BooleanRef, Continuation<? super C03961> continuation) {
                super(2, continuation);
                this.$hasShownAdPrompt = ref$BooleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C03961(this.$hasShownAdPrompt, continuation);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                dr3.f();
                if (this.label == 0) {
                    c.b(obj);
                    return nc0.a(!this.$hasShownAdPrompt.element);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Nullable
            public final Object invoke(boolean z, @Nullable Continuation<? super Boolean> continuation) {
                return ((C03961) create(Boolean.valueOf(z), continuation)).invokeSuspend(dd8.a);
            }
        }

        /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1$1$a */
        /* loaded from: classes3.dex */
        public static final class a implements jo2 {
            public final /* synthetic */ DownloadButton a;
            public final /* synthetic */ Ref$BooleanRef b;

            public a(DownloadButton downloadButton, Ref$BooleanRef ref$BooleanRef) {
                this.a = downloadButton;
                this.b = ref$BooleanRef;
            }

            public final Object a(boolean z, Continuation continuation) {
                ProductionEnv.d("ChooseFormatAdRewardViewModel", "updateDownloadBtn " + z);
                if (z) {
                    this.a.setText(R.string.watch_ad_to_download);
                    this.b.element = true;
                } else {
                    this.a.setText(R.string.download);
                }
                return dd8.a;
            }

            @Override // o.jo2
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChooseFormatAdRewardViewBinder chooseFormatAdRewardViewBinder, Ref$BooleanRef ref$BooleanRef, DownloadButton downloadButton, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chooseFormatAdRewardViewBinder;
            this.$hasShownAdPrompt = ref$BooleanRef;
            this.$downloadButton = downloadButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$hasShownAdPrompt, this.$downloadButton, continuation);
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
                io2 T = mo2.T(this.this$0.h().e0(), new C03961(this.$hasShownAdPrompt, null));
                a aVar = new a(this.$downloadButton, this.$hasShownAdPrompt);
                this.label = 1;
                if (T.collect(aVar, this) == f) {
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
    public ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1(j24 j24Var, ChooseFormatAdRewardViewBinder chooseFormatAdRewardViewBinder, DownloadButton downloadButton, Continuation<? super ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1> continuation) {
        super(2, continuation);
        this.$this_run = j24Var;
        this.this$0 = chooseFormatAdRewardViewBinder;
        this.$downloadButton = downloadButton;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1(this.$this_run, this.this$0, this.$downloadButton, continuation);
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
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            j24 j24Var = this.$this_run;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, ref$BooleanRef, this.$downloadButton, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.b(j24Var, state, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
