package com.snaptube.premium.settings.clean;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$mainThreadLaunch$1", f = "HomeSettingsCleanViewModel.kt", i = {}, l = {PglCryptUtils.DECRYPT_FAILED}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHomeSettingsCleanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$mainThreadLaunch$1\n*L\n1#1,587:1\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$mainThreadLaunch$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ jv2 $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$mainThreadLaunch$1(jv2 jv2Var, Continuation<? super HomeSettingsCleanViewModel$mainThreadLaunch$1> continuation) {
        super(2, continuation);
        this.$block = jv2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeSettingsCleanViewModel$mainThreadLaunch$1 homeSettingsCleanViewModel$mainThreadLaunch$1 = new HomeSettingsCleanViewModel$mainThreadLaunch$1(this.$block, continuation);
        homeSettingsCleanViewModel$mainThreadLaunch$1.L$0 = obj;
        return homeSettingsCleanViewModel$mainThreadLaunch$1;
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
            jv2 jv2Var = this.$block;
            this.label = 1;
            if (jv2Var.invoke((c61) this.L$0, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        this.$block.invoke((c61) this.L$0, this);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HomeSettingsCleanViewModel$mainThreadLaunch$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
