package com.snaptube.player_guide.resAction;

import android.app.Activity;
import android.content.Context;
import com.snaptube.permission.PermissionHelper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.lo5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.player_guide.resAction.ApkResAction$onExecute$1", f = "ApkResAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ApkResAction$onExecute$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ ApkResAction this$0;

    /* loaded from: classes3.dex */
    public static final class a extends lo5.a {
        public final /* synthetic */ ApkResAction a;
        public final /* synthetic */ Context b;

        public a(ApkResAction apkResAction, Context context) {
            this.a = apkResAction;
            this.b = context;
        }

        @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
        public void b() {
            super.b();
            this.a.e0(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApkResAction$onExecute$1(Context context, ApkResAction apkResAction, Continuation<? super ApkResAction$onExecute$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = apkResAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ApkResAction$onExecute$1(this.$context, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Activity activity;
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            Context context = this.$context;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null) {
                activity = this.this$0.Z();
            }
            PermissionHelper.a.h(activity, "apk_install", new a(this.this$0, this.$context));
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ApkResAction$onExecute$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
