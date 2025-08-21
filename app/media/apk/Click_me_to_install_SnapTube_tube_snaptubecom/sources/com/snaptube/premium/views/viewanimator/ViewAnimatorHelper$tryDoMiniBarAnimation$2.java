package com.snaptube.premium.views.viewanimator;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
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
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.views.viewanimator.ViewAnimatorHelper$tryDoMiniBarAnimation$2", f = "ViewAnimatorHelper.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ViewAnimatorHelper$tryDoMiniBarAnimation$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $coverUrl;
    final /* synthetic */ View $endView;
    final /* synthetic */ View $startView;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.views.viewanimator.ViewAnimatorHelper$tryDoMiniBarAnimation$2$1", f = "ViewAnimatorHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.views.viewanimator.ViewAnimatorHelper$tryDoMiniBarAnimation$2$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $coverUrl;
        final /* synthetic */ View $endView;
        final /* synthetic */ View $startView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, View view, View view2, String str, Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$startView = view;
            this.$endView = view2;
            this.$coverUrl = str;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$activity, this.$startView, this.$endView, this.$coverUrl, this.$bitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                ViewAnimatorHelper.a.x(this.$activity, this.$startView, this.$endView, this.$coverUrl, this.$bitmap);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewAnimatorHelper$tryDoMiniBarAnimation$2(Activity activity, View view, View view2, String str, Bitmap bitmap, Continuation<? super ViewAnimatorHelper$tryDoMiniBarAnimation$2> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$startView = view;
        this.$endView = view2;
        this.$coverUrl = str;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ViewAnimatorHelper$tryDoMiniBarAnimation$2(this.$activity, this.$startView, this.$endView, this.$coverUrl, this.$bitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean D;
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
            D = ViewAnimatorHelper.a.D();
            if (D) {
                fh4 c = nn1.c();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activity, this.$startView, this.$endView, this.$coverUrl, this.$bitmap, null);
                this.label = 1;
                if (xd0.g(c, anonymousClass1, this) == f) {
                    return f;
                }
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ViewAnimatorHelper$tryDoMiniBarAnimation$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
