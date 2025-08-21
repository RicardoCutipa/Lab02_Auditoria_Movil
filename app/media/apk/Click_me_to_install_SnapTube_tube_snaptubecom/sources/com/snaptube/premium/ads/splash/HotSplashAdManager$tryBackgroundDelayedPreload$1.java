package com.snaptube.premium.ads.splash;

import android.os.Bundle;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.premium.ads.SplashAdManager;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.eu2;
import o.jv2;
import o.vl5;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.ads.splash.HotSplashAdManager$tryBackgroundDelayedPreload$1", f = "HotSplashAdManager.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class HotSplashAdManager$tryBackgroundDelayedPreload$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Runnable $preloadTask;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSplashAdManager$tryBackgroundDelayedPreload$1(Runnable runnable, Continuation<? super HotSplashAdManager$tryBackgroundDelayedPreload$1> continuation) {
        super(2, continuation);
        this.$preloadTask = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HotSplashAdManager$tryBackgroundDelayedPreload$1(this.$preloadTask, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        long j;
        String str2;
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
            Bundle Z = SplashAdManager.d0().Z();
            long d = vl5.d(Z);
            eu2 eu2Var = eu2.a;
            str = HotSplashAdManager.c;
            cr3.e(str, AdFbPostKey.AD_POS);
            Bundle a = eu2Var.a(str, Z);
            if (a != null) {
                j = vl5.e(a);
            } else {
                j = 0;
            }
            str2 = HotSplashAdManager.c;
            cr3.e(str2, AdFbPostKey.AD_POS);
            boolean e = eu2Var.e(str2, Z);
            long j2 = 1000;
            long currentTimeMillis = (((j * j2) + d) + j2) - System.currentTimeMillis();
            if (d > 0 && j > 0 && currentTimeMillis > 0 && !e) {
                this.label = 1;
                if (yi1.a(currentTimeMillis, this) == f) {
                    return f;
                }
            } else {
                return dd8.a;
            }
        }
        this.$preloadTask.run();
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HotSplashAdManager$tryBackgroundDelayedPreload$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
