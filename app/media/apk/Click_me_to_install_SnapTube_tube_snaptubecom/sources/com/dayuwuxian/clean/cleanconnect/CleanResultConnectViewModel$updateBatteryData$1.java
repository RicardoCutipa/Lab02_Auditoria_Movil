package com.dayuwuxian.clean.cleanconnect;

import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.util.BatteryUtil;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.e08;
import o.jv2;
import o.nc0;
import o.qs0;
import o.ss0;
import o.xp0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$updateBatteryData$1", f = "CleanResultConnectViewModel.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CleanResultConnectViewModel$updateBatteryData$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ CleanResultConnectViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanResultConnectViewModel$updateBatteryData$1(CleanResultConnectViewModel cleanResultConnectViewModel, Continuation<? super CleanResultConnectViewModel$updateBatteryData$1> continuation) {
        super(2, continuation);
        this.this$0 = cleanResultConnectViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CleanResultConnectViewModel$updateBatteryData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int S;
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
            this.label = 1;
            obj = BatteryUtil.o(this);
            if (obj == f) {
                return f;
            }
        }
        int intValue = ((Number) obj).intValue();
        viewGroup = this.this$0.h;
        if (viewGroup != null) {
            viewGroup2 = this.this$0.h;
            cr3.c(viewGroup2);
            if (ViewCompat.isAttachedToWindow(viewGroup2)) {
                if (BatteryUtil.a.l() < xp0.r() && intValue > 5) {
                    String M = AppUtil.M(R$string.battery_freeze_hint, nc0.c(intValue));
                    e08.v(M, String.valueOf(intValue), "#FF4949", 0);
                    ss0 ss0Var = new ss0(AppUtil.L(R$string.freeze), R$drawable.ic_battery_saver, e08.v(M, String.valueOf(intValue), "#FF4949", 0), AppUtil.L(R$string.battery_freeze_hint2_), 4);
                    qs0 b0 = this.this$0.b0();
                    if (b0 != null) {
                        S = this.this$0.S(ss0Var);
                        b0.addData(S, (int) ss0Var);
                    }
                }
                return dd8.a;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((CleanResultConnectViewModel$updateBatteryData$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
