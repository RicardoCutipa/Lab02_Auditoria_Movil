package com.snaptube.premium.settings.clean;

import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.premium.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.f46;
import o.hz4;
import o.jv2;
import o.nc0;
import o.tu2;
import o.w57;
import o.xp0;
import o.zp7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V", "com/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1", f = "HomeSettingsCleanViewModel.kt", i = {}, l = {589, 602}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHomeSettingsCleanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1\n+ 2 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n*L\n1#1,587:1\n286#2,7:588\n313#2:595\n296#2,14:596\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeSettingsCleanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1(Continuation continuation, HomeSettingsCleanViewModel homeSettingsCleanViewModel) {
        super(2, continuation);
        this.this$0 = homeSettingsCleanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1 homeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1 = new HomeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1(continuation, this.this$0);
        homeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1.L$0 = obj;
        return homeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String t0;
        hz4 hz4Var;
        int w0;
        hz4 hz4Var2;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c.b(obj);
        } else {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            if (!xp0.L()) {
                hz4Var2 = this.this$0.h;
                w57 w57Var = new w57(2, "clean_boost", "", 1, null, null, 48, null);
                this.label = 1;
                if (hz4Var2.emit(w57Var, this) == f) {
                    return f;
                }
            } else {
                final float c = f46.b().c();
                tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateBoostInfo$1$isDisplay$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    @NotNull
                    public final Boolean invoke() {
                        float f2 = 100;
                        return Boolean.valueOf(c * f2 > ((float) xp0.a.h()) && (c - f46.b().d()) * f2 > ((float) xp0.a.d()));
                    }
                };
                HomeSettingsCleanViewModel homeSettingsCleanViewModel = this.this$0;
                String L = AppUtil.L(R.string.clean_free_up);
                cr3.e(L, "getString(com.wandoujia.…e.R.string.clean_free_up)");
                t0 = homeSettingsCleanViewModel.t0(L);
                zp7 zp7Var = zp7.a;
                float f2 = c * 100.0f;
                String format = String.format("%.0f %%", Arrays.copyOf(new Object[]{nc0.b(f2)}, 1));
                cr3.e(format, "format(...)");
                String str = t0 + " " + format;
                hz4Var = this.this$0.h;
                w0 = this.this$0.w0(tu2Var);
                String format2 = String.format("%.0f %%", Arrays.copyOf(new Object[]{nc0.b(f2)}, 1));
                cr3.e(format2, "format(...)");
                w57 w57Var2 = new w57(2, "clean_boost", str, w0, format2, str);
                this.label = 2;
                if (hz4Var.emit(w57Var2, this) == f) {
                    return f;
                }
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HomeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
