package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader;
import com.snaptube.premium.ads.splash.RewardSplashAdActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.j24;
import o.jv2;
import o.lv2;
import o.nc0;
import o.o7;
import o.q48;
import o.t6;
import o.tb;
import o.vb;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader$launchAdReward$1", f = "AdRewardLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AdRewardLoader$launchAdReward$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ j24 $lifecycleOwner;
    final /* synthetic */ lv2 $pendingRewardRunnable;
    int label;
    final /* synthetic */ AdRewardLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRewardLoader$launchAdReward$1(AdRewardLoader adRewardLoader, j24 j24Var, Context context, lv2 lv2Var, Continuation<? super AdRewardLoader$launchAdReward$1> continuation) {
        super(2, continuation);
        this.this$0 = adRewardLoader;
        this.$lifecycleOwner = j24Var;
        this.$context = context;
        this.$pendingRewardRunnable = lv2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdRewardLoader$launchAdReward$1(this.this$0, this.$lifecycleOwner, this.$context, this.$pendingRewardRunnable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            tb s = this.this$0.s();
            vb.a aVar = vb.e;
            str = this.this$0.c;
            LiveData b = s.b(aVar.a(str), TimeUnit.SECONDS.toMillis(Config.J()));
            j24 j24Var = this.$lifecycleOwner;
            final AdRewardLoader adRewardLoader = this.this$0;
            final Context context = this.$context;
            final lv2 lv2Var = this.$pendingRewardRunnable;
            b.i(j24Var, new AdRewardLoader.c(new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader$launchAdReward$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((PubnativeAdModel) obj2);
                    return dd8.a;
                }

                public final void invoke(@Nullable PubnativeAdModel pubnativeAdModel) {
                    String str2;
                    t6 t6Var;
                    String str3;
                    Bundle bundle;
                    String str4;
                    AdRewardLoader.this.a().d(Boolean.TRUE, Boolean.FALSE);
                    String name = Thread.currentThread().getName();
                    ProductionEnv.d("AdRewardLoader", "loadRewardAd Result " + pubnativeAdModel + " " + name);
                    t6 t6Var2 = null;
                    if (pubnativeAdModel != null) {
                        o7 r = AdRewardLoader.this.r();
                        str2 = AdRewardLoader.this.c;
                        r.b(str2, pubnativeAdModel);
                        Context context2 = context;
                        AdForm adForm = pubnativeAdModel.getAdForm();
                        q48.k(context2, "外部下载广告已填充，填充类型：" + adForm);
                        AdRewardLoader.this.i = lv2Var;
                        t6Var = AdRewardLoader.this.j;
                        if (t6Var == null) {
                            cr3.w("rewardActivityLauncher");
                        } else {
                            t6Var2 = t6Var;
                        }
                        RewardSplashAdActivity.a aVar2 = RewardSplashAdActivity.r;
                        Context context3 = context;
                        str3 = AdRewardLoader.this.c;
                        bundle = AdRewardLoader.this.d;
                        str4 = AdRewardLoader.this.c;
                        t6Var2.launch(aVar2.b(context3, true, "start_out_side", str3, bundle, null, !cr3.a(str4, AdsPos.DOWNLOAD_OUTSIDE_REWARD.pos())));
                        return;
                    }
                    lv2 lv2Var2 = lv2Var;
                    if (lv2Var2 != null) {
                        lv2Var2.invoke(RewardLoader.RewardedResult.NO_FILL, -1, null);
                    }
                }
            }));
            this.this$0.a().d(nc0.a(false), nc0.a(true));
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdRewardLoader$launchAdReward$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
