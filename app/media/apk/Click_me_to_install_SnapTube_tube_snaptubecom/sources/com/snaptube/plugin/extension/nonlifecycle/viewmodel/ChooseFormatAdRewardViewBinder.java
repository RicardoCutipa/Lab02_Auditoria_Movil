package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.DownloadEventLocalRecorder;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.wandoujia.base.utils.RxBus;
import kotlin.b;
import o.cn0;
import o.cr3;
import o.dd8;
import o.i14;
import o.j24;
import o.jv2;
import o.k24;
import o.rp1;
import o.tu2;
import o.vu2;
import o.wn0;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public final class ChooseFormatAdRewardViewBinder {
    public final Bundle a;
    public final i14 b = b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$adRewardViewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ChooseFormatAdRewardViewModel invoke() {
            Bundle bundle;
            bundle = ChooseFormatAdRewardViewBinder.this.a;
            return new ChooseFormatAdRewardViewModel(bundle);
        }
    });
    public tu2 c;
    public tu2 d;
    public tu2 e;
    public tu2 f;
    public tu2 g;

    public ChooseFormatAdRewardViewBinder(Bundle bundle) {
        this.a = bundle;
    }

    public final ChooseFormatAdRewardViewModel h() {
        return (ChooseFormatAdRewardViewModel) this.b.getValue();
    }

    public final ChooseFormatAdRewardViewBinder i(tu2 tu2Var) {
        cr3.f(tu2Var, "getFormat");
        this.e = tu2Var;
        return this;
    }

    public final ChooseFormatAdRewardViewBinder j(tu2 tu2Var) {
        cr3.f(tu2Var, "getVideoInfo");
        this.d = tu2Var;
        return this;
    }

    public final void k(j24 j24Var, DownloadButton downloadButton, final RecyclerView.Adapter adapter) {
        cr3.f(j24Var, "owner");
        cr3.f(downloadButton, "downloadButton");
        l(j24Var, downloadButton, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$observeAdRewardLoading$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                RecyclerView.Adapter adapter2 = RecyclerView.Adapter.this;
                if (adapter2 != null) {
                    adapter2.notifyDataSetChanged();
                }
            }
        });
    }

    public final void l(j24 j24Var, DownloadButton downloadButton, vu2 vu2Var) {
        cr3.f(j24Var, "owner");
        cr3.f(downloadButton, "downloadButton");
        cr3.f(vu2Var, "onLoadingChange");
        zd0.d(k24.a(j24Var), null, null, new ChooseFormatAdRewardViewBinder$observeAdRewardLoading$2$1(j24Var, this, downloadButton, vu2Var, null), 3, null);
    }

    public final void m(j24 j24Var, DownloadButton downloadButton) {
        cr3.f(j24Var, "owner");
        cr3.f(downloadButton, "downloadButton");
        zd0.d(k24.a(j24Var), null, null, new ChooseFormatAdRewardViewBinder$observeNeedRewardStatus$1$1(j24Var, this, downloadButton, null), 3, null);
    }

    public final ChooseFormatAdRewardViewBinder n(tu2 tu2Var) {
        cr3.f(tu2Var, "onDownloadClick");
        this.c = tu2Var;
        return this;
    }

    public final void o() {
        rp1.a.d(this.a);
    }

    public final ChooseFormatAdRewardViewBinder p(tu2 tu2Var) {
        cr3.f(tu2Var, "onInterceptAction");
        this.g = tu2Var;
        return this;
    }

    public final ChooseFormatAdRewardViewBinder q(final Context context, final j24 j24Var, DownloadButton downloadButton) {
        cr3.f(context, "context");
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(downloadButton, "tvDownload");
        downloadButton.setOnClick(new jv2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$setDownloadButtonClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((View) obj, (DownloadButton.Status) obj2);
                return dd8.a;
            }

            public final void invoke(@NotNull View view, @NotNull DownloadButton.Status status) {
                Bundle bundle;
                Bundle bundle2;
                Bundle bundle3;
                tu2 tu2Var;
                tu2 tu2Var2;
                tu2 tu2Var3;
                tu2 tu2Var4;
                tu2 tu2Var5;
                Boolean p;
                cr3.f(view, "<anonymous parameter 0>");
                cr3.f(status, "status");
                ChooseFormatAdRewardViewBinder.this.s();
                EventCounterManager.a("choose_format").b();
                DownloadEventLocalRecorder downloadEventLocalRecorder = DownloadEventLocalRecorder.a;
                bundle = ChooseFormatAdRewardViewBinder.this.a;
                downloadEventLocalRecorder.h(bundle);
                bundle2 = ChooseFormatAdRewardViewBinder.this.a;
                bundle3 = ChooseFormatAdRewardViewBinder.this.a;
                Boolean valueOf = Boolean.valueOf((bundle3 == null || (p = cn0.p(bundle3)) == null) ? false : p.booleanValue());
                tu2Var = ChooseFormatAdRewardViewBinder.this.d;
                VideoInfo videoInfo = tu2Var != null ? (VideoInfo) tu2Var.invoke() : null;
                tu2Var2 = ChooseFormatAdRewardViewBinder.this.e;
                wn0.j(bundle2, 0, valueOf, videoInfo, tu2Var2 != null ? (Format) tu2Var2.invoke() : null);
                tu2Var3 = ChooseFormatAdRewardViewBinder.this.f;
                if (tu2Var3 != null ? cr3.a(tu2Var3.invoke(), Boolean.TRUE) : false) {
                    tu2Var4 = ChooseFormatAdRewardViewBinder.this.g;
                    if (tu2Var4 != null) {
                        ChooseFormatAdRewardViewBinder.this.h().b0();
                        tu2Var5 = ChooseFormatAdRewardViewBinder.this.g;
                        if (tu2Var5 != null) {
                            tu2Var5.invoke();
                            return;
                        }
                        return;
                    }
                }
                ChooseFormatAdRewardViewModel h = ChooseFormatAdRewardViewBinder.this.h();
                Context context2 = context;
                j24 j24Var2 = j24Var;
                final ChooseFormatAdRewardViewBinder chooseFormatAdRewardViewBinder = ChooseFormatAdRewardViewBinder.this;
                h.t(context2, j24Var2, status, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder$setDownloadButtonClick$1.1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((RewardLoader.RewardedResult) obj);
                        return dd8.a;
                    }

                    public final void invoke(@Nullable RewardLoader.RewardedResult rewardedResult) {
                        Bundle bundle4;
                        tu2 tu2Var6;
                        bundle4 = ChooseFormatAdRewardViewBinder.this.a;
                        if (bundle4 != null) {
                            cn0.r(bundle4, "reason", (rewardedResult == null || (r3 = rewardedResult.getReason()) == null) ? "user_earned_reward_not_exist" : "user_earned_reward_not_exist");
                        }
                        tu2Var6 = ChooseFormatAdRewardViewBinder.this.c;
                        if (tu2Var6 != null) {
                            tu2Var6.invoke();
                        }
                    }
                });
            }
        });
        return this;
    }

    public final ChooseFormatAdRewardViewBinder r(tu2 tu2Var) {
        cr3.f(tu2Var, "shouldInterceptClick");
        this.f = tu2Var;
        return this;
    }

    public final void s() {
        String str;
        Bundle bundle = this.a;
        if (bundle != null) {
            str = cn0.j(bundle);
        } else {
            str = null;
        }
        if (cr3.a(str, "action_send")) {
            RxBus.d().f(1274);
        }
    }
}
