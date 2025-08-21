package com.dayuwuxian.clean.util;

import com.dayuwuxian.clean.bean.BatteryAppBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nn1;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "", "Lcom/dayuwuxian/clean/bean/BatteryAppBean;", "<anonymous>", "(Lo/c61;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.util.BatteryUtil$getBatteryAppList$2", f = "BatteryUtil.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BatteryUtil$getBatteryAppList$2 extends SuspendLambda implements jv2 {
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.dayuwuxian.clean.util.BatteryUtil$getBatteryAppList$2$1", f = "BatteryUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.dayuwuxian.clean.util.BatteryUtil$getBatteryAppList$2$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            List list;
            List m;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                list = BatteryUtil.b;
                if (list.isEmpty()) {
                    m = BatteryUtil.a.m();
                    BatteryUtil.b = m;
                }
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

    public BatteryUtil$getBatteryAppList$2(Continuation<? super BatteryUtil$getBatteryAppList$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BatteryUtil$getBatteryAppList$2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List list;
        List list2;
        List list3;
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
            list = BatteryUtil.b;
            if (!list.isEmpty()) {
                list2 = BatteryUtil.b;
                return list2;
            }
            CoroutineDispatcher b = nn1.b();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 1;
            if (xd0.g(b, anonymousClass1, this) == f) {
                return f;
            }
        }
        list3 = BatteryUtil.b;
        return list3;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super List<? extends BatteryAppBean>> continuation) {
        return ((BatteryUtil$getBatteryAppList$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
