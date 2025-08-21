package com.snaptube.premium.settings.clean;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.y57;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V", "com/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$mainThreadLaunch$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1", f = "HomeSettingsCleanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHomeSettingsCleanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$mainThreadLaunch$1\n+ 2 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n*L\n1#1,587:1\n512#2,10:588\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $key$inlined;
    final /* synthetic */ int $state$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeSettingsCleanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1(Continuation continuation, HomeSettingsCleanViewModel homeSettingsCleanViewModel, int i, String str) {
        super(2, continuation);
        this.this$0 = homeSettingsCleanViewModel;
        this.$state$inlined = i;
        this.$key$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1 homeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1 = new HomeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1(continuation, this.this$0, this.$state$inlined, this.$key$inlined);
        homeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1.L$0 = obj;
        return homeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Pair s0;
        boolean y0;
        String x0;
        Map map;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            s0 = this.this$0.s0(this.$state$inlined);
            y0 = this.this$0.y0(this.$key$inlined, this.$state$inlined);
            if (y0) {
                y57 y57Var = y57.a;
                x0 = this.this$0.x0(this.$key$inlined);
                y57Var.e(x0, (String) s0.getSecond(), ((Boolean) s0.getFirst()).booleanValue());
                Integer c = nc0.c(this.$state$inlined);
                map = this.this$0.n;
                map.put(this.$key$inlined, c);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HomeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
