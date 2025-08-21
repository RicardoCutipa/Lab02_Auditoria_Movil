package com.snaptube.premium.preview.bar;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.google.android.material.imageview.ShapeableImageView;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jo2;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.bar.MusicBarFragment$onViewCreated$2", f = "MusicBarFragment.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MusicBarFragment$onViewCreated$2 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ MusicBarFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.preview.bar.MusicBarFragment$onViewCreated$2$1", f = "MusicBarFragment.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.preview.bar.MusicBarFragment$onViewCreated$2$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        int label;
        final /* synthetic */ MusicBarFragment this$0;

        /* renamed from: com.snaptube.premium.preview.bar.MusicBarFragment$onViewCreated$2$1$a */
        /* loaded from: classes4.dex */
        public static final class a implements jo2 {
            public final /* synthetic */ MusicBarFragment a;

            public a(MusicBarFragment musicBarFragment) {
                this.a = musicBarFragment;
            }

            @Override // o.jo2
            /* renamed from: a */
            public final Object emit(MusicBarData musicBarData, Continuation continuation) {
                if (this.a.m3().b0().r0()) {
                    musicBarData = null;
                }
                this.a.B3(musicBarData);
                if (musicBarData == null) {
                    MusicBarViewModel.f.c();
                    return dd8.a;
                }
                MusicBarViewModel.f.f();
                this.a.C3(musicBarData.getTitle());
                MusicBarFragment musicBarFragment = this.a;
                String filePath = musicBarData.getFilePath();
                int mediaType = musicBarData.getMediaType();
                String iconUrl = musicBarData.getIconUrl();
                ShapeableImageView shapeableImageView = this.a.j3().e;
                cr3.e(shapeableImageView, "binding.ivCover");
                musicBarFragment.z3(filePath, mediaType, iconUrl, shapeableImageView, true);
                this.a.y3(musicBarData);
                this.a.x3(musicBarData);
                return dd8.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MusicBarFragment musicBarFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = musicBarFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                hz4 Z = this.this$0.m3().Z();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (Z.collect(aVar, this) == f) {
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
    public MusicBarFragment$onViewCreated$2(MusicBarFragment musicBarFragment, Continuation<? super MusicBarFragment$onViewCreated$2> continuation) {
        super(2, continuation);
        this.this$0 = musicBarFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MusicBarFragment$onViewCreated$2(this.this$0, continuation);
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
            MusicBarFragment musicBarFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(musicBarFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.b(musicBarFragment, state, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MusicBarFragment$onViewCreated$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
