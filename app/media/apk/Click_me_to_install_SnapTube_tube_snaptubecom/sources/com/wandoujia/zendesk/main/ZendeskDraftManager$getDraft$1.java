package com.wandoujia.zendesk.main;

import android.content.SharedPreferences;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.zendesk.main.ZendeskDraftManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.d03;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nn1;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.wandoujia.zendesk.main.ZendeskDraftManager$getDraft$1", f = "ZendeskDraftManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ZendeskDraftManager$getDraft$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ vu2 $onComplete;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.wandoujia.zendesk.main.ZendeskDraftManager$getDraft$1$1", f = "ZendeskDraftManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.wandoujia.zendesk.main.ZendeskDraftManager$getDraft$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ vu2 $onComplete;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(vu2 vu2Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onComplete = vu2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$onComplete, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ZendeskDraftManager.Draft draft;
            dr3.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                vu2 vu2Var = this.$onComplete;
                draft = ZendeskDraftManager.b;
                vu2Var.invoke(draft);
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
    public ZendeskDraftManager$getDraft$1(vu2 vu2Var, Continuation<? super ZendeskDraftManager$getDraft$1> continuation) {
        super(2, continuation);
        this.$onComplete = vu2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ZendeskDraftManager$getDraft$1 zendeskDraftManager$getDraft$1 = new ZendeskDraftManager$getDraft$1(this.$onComplete, continuation);
        zendeskDraftManager$getDraft$1.L$0 = obj;
        return zendeskDraftManager$getDraft$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SharedPreferences sharedPreferences;
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            c61 c61Var = (c61) this.L$0;
            sharedPreferences = ZendeskDraftManager.c;
            String string = sharedPreferences.getString("key.draft", null);
            if (string != null) {
                try {
                    ZendeskDraftManager.b = (ZendeskDraftManager.Draft) d03.g().k(string, ZendeskDraftManager.Draft.class);
                } catch (Exception e) {
                    ProductionEnv.errorLog("ZendeskDraftManager", e);
                }
            }
            zd0.d(c61Var, nn1.c(), null, new AnonymousClass1(this.$onComplete, null), 2, null);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ZendeskDraftManager$getDraft$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
