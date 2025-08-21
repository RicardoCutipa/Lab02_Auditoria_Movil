package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.i14;
import o.j24;
import o.lv2;
import o.m03;
import o.tu2;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR2\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/GuideRewardLoader;", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/RewardLoader;", "Lcom/snaptube/player_guide/PlayerGuideAdPos;", AdFbPostKey.AD_POS, "<init>", "(Lcom/snaptube/player_guide/PlayerGuideAdPos;)V", "Landroid/content/Context;", "context", "Lo/j24;", "lifecycleOwner", "Lkotlin/Function3;", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/RewardLoader$RewardedResult;", "", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "Lo/dd8;", "pendingRewardRunnable", "d", "(Landroid/content/Context;Lo/j24;Lo/lv2;)V", "owner", "M", "(Lo/j24;)V", "onDestroy", c.a, "Lcom/snaptube/player_guide/PlayerGuideAdPos;", "Lcom/snaptube/player_guide/IPlayerGuide;", "Lo/i14;", "e", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "Lo/lv2;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class GuideRewardLoader extends RewardLoader {
    public final PlayerGuideAdPos c;
    public final i14 d;
    public lv2 e;

    public GuideRewardLoader(PlayerGuideAdPos playerGuideAdPos) {
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        this.c = playerGuideAdPos;
        this.d = b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.GuideRewardLoader$playerGuide$2
            @Override // o.tu2
            public final IPlayerGuide invoke() {
                return m03.b0();
            }
        });
    }

    private final IPlayerGuide e() {
        Object value = this.d.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader, o.jg1
    public void M(j24 j24Var) {
        cr3.f(j24Var, "owner");
        super.M(j24Var);
        lv2 lv2Var = this.e;
        if (lv2Var != null) {
            lv2Var.invoke(RewardLoader.RewardedResult.REWARDED, 3, null);
        }
        this.e = null;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader
    public void d(Context context, j24 j24Var, lv2 lv2Var) {
        cr3.f(context, "context");
        cr3.f(j24Var, "lifecycleOwner");
        e().h(this.c, null, null);
        this.e = lv2Var;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader, o.jg1
    public void onDestroy(j24 j24Var) {
        cr3.f(j24Var, "owner");
        this.e = null;
        super.onDestroy(j24Var);
    }
}
