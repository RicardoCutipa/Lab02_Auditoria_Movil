package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.util.ProductionEnv;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.hz4;
import o.j24;
import o.jo2;
import o.jv2;
import o.nc0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1", f = "ChooseFormatAdRewardViewBinder.kt", i = {}, l = {Token.ARRAYCOMP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ DownloadButton $downloadButton;
    final /* synthetic */ vu2 $onLoadingChange;
    final /* synthetic */ j24 $this_run;
    int label;
    final /* synthetic */ ChooseFormatAdRewardViewBinder this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1$1", f = "ChooseFormatAdRewardViewBinder.kt", i = {}, l = {Token.LETEXPR}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ DownloadButton $downloadButton;
        final /* synthetic */ vu2 $onLoadingChange;
        int label;
        final /* synthetic */ ChooseFormatAdRewardViewBinder this$0;

        /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1$1$a */
        /* loaded from: classes3.dex */
        public static final class a implements jo2 {
            public final /* synthetic */ DownloadButton a;
            public final /* synthetic */ vu2 b;

            public a(DownloadButton downloadButton, vu2 vu2Var) {
                this.a = downloadButton;
                this.b = vu2Var;
            }

            public final Object a(boolean z, Continuation continuation) {
                DownloadButton.Status status;
                ProductionEnv.d("ChooseFormatAdRewardViewModel", "loading change");
                DownloadButton downloadButton = this.a;
                if (z) {
                    status = DownloadButton.Status.LOADING;
                } else {
                    status = DownloadButton.Status.NORMAL;
                }
                downloadButton.d(status);
                this.b.invoke(nc0.a(z));
                return dd8.a;
            }

            @Override // o.jo2
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChooseFormatAdRewardViewBinder chooseFormatAdRewardViewBinder, DownloadButton downloadButton, vu2 vu2Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chooseFormatAdRewardViewBinder;
            this.$downloadButton = downloadButton;
            this.$onLoadingChange = vu2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$downloadButton, this.$onLoadingChange, continuation);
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
                hz4 d0 = this.this$0.h().d0();
                a aVar = new a(this.$downloadButton, this.$onLoadingChange);
                this.label = 1;
                if (d0.collect(aVar, this) == f) {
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
    public ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1(j24 j24Var, ChooseFormatAdRewardViewBinder chooseFormatAdRewardViewBinder, DownloadButton downloadButton, vu2 vu2Var, Continuation<? super ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1> continuation) {
        super(2, continuation);
        this.$this_run = j24Var;
        this.this$0 = chooseFormatAdRewardViewBinder;
        this.$downloadButton = downloadButton;
        this.$onLoadingChange = vu2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1(this.$this_run, this.this$0, this.$downloadButton, this.$onLoadingChange, continuation);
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
            j24 j24Var = this.$this_run;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$downloadButton, this.$onLoadingChange, null);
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
        return ((ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
