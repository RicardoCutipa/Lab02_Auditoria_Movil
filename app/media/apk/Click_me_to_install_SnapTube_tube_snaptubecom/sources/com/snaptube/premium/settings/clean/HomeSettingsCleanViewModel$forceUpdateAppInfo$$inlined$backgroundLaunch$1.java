package com.snaptube.premium.settings.clean;

import com.dayuwuxian.clean.util.AppUtil;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.it8;
import o.jv2;
import o.nn1;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V", "com/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1", f = "HomeSettingsCleanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHomeSettingsCleanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1\n+ 2 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n*L\n1#1,587:1\n490#2,6:588\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeSettingsCleanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1(Continuation continuation, HomeSettingsCleanViewModel homeSettingsCleanViewModel) {
        super(2, continuation);
        this.this$0 = homeSettingsCleanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1 homeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1 = new HomeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1(continuation, this.this$0);
        homeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1.L$0 = obj;
        return homeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            List B = AppUtil.B(GlobalConfig.getAppContext(), false);
            final HomeSettingsCleanViewModel homeSettingsCleanViewModel = this.this$0;
            AppUtil.r(B, new AppUtil.a() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$forceUpdateAppInfo$1$1
                @Override // com.dayuwuxian.clean.util.AppUtil.a
                public final void a(List list) {
                    HomeSettingsCleanViewModel homeSettingsCleanViewModel2 = HomeSettingsCleanViewModel.this;
                    zd0.d(it8.a(homeSettingsCleanViewModel2), nn1.a(), null, new HomeSettingsCleanViewModel$forceUpdateAppInfo$1$1$onCallback$$inlined$backgroundLaunch$1(null, homeSettingsCleanViewModel2, list), 2, null);
                }
            });
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HomeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
