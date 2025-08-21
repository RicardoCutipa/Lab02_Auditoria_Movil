package com.dayuwuxian.clean.notification;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.qi1;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.notification.BatteryLowNotification$checkAndShowNotify$1", f = "BatteryLowNotification.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BatteryLowNotification$checkAndShowNotify$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Ref$BooleanRef $shouldShow;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "", "<anonymous>", "(Lo/c61;)Z"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.dayuwuxian.clean.notification.BatteryLowNotification$checkAndShowNotify$1$1", f = "BatteryLowNotification.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.dayuwuxian.clean.notification.BatteryLowNotification$checkAndShowNotify$1$1  reason: invalid class name */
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
                BatteryLowNotification batteryLowNotification = BatteryLowNotification.a;
                this.label = 1;
                obj = batteryLowNotification.e(this);
                if (obj == f) {
                    return f;
                }
            }
            return obj;
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryLowNotification$checkAndShowNotify$1(Ref$BooleanRef ref$BooleanRef, Continuation<? super BatteryLowNotification$checkAndShowNotify$1> continuation) {
        super(2, continuation);
        this.$shouldShow = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        BatteryLowNotification$checkAndShowNotify$1 batteryLowNotification$checkAndShowNotify$1 = new BatteryLowNotification$checkAndShowNotify$1(this.$shouldShow, continuation);
        batteryLowNotification$checkAndShowNotify$1.L$0 = obj;
        return batteryLowNotification$checkAndShowNotify$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        qi1 b;
        Ref$BooleanRef ref$BooleanRef;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ref$BooleanRef = (Ref$BooleanRef) this.L$0;
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            Ref$BooleanRef ref$BooleanRef2 = this.$shouldShow;
            b = zd0.b(c61Var, null, null, new AnonymousClass1(null), 3, null);
            this.L$0 = ref$BooleanRef2;
            this.label = 1;
            Object l = b.l(this);
            if (l == f) {
                return f;
            }
            ref$BooleanRef = ref$BooleanRef2;
            obj = l;
        }
        ref$BooleanRef.element = ((Boolean) obj).booleanValue();
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((BatteryLowNotification$checkAndShowNotify$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
