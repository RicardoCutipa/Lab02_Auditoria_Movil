package o;

import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.exoplayer.impl.ThirdPartyVideo;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$menu;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class w69 extends km8 {
    public final View H;
    public final ImageView I;
    public final View J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w69(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        View findViewById = view.findViewById(R$id.iv_bg_brand);
        cr3.e(findViewById, "view.findViewById(R.id.iv_bg_brand)");
        this.H = findViewById;
        View findViewById2 = view.findViewById(R$id.iv_brand_logo);
        cr3.e(findViewById2, "view.findViewById(R.id.iv_brand_logo)");
        this.I = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(R$id.iv_download);
        findViewById3.setOnClickListener(new View.OnClickListener() { // from class: o.v69
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                w69.r1(w69.this, view2);
            }
        });
        cr3.e(findViewById3, "view.findViewById<View?>…{ onClickDownload() }\n  }");
        this.J = findViewById3;
    }

    public static final void r1(w69 w69Var, View view) {
        cr3.f(w69Var, "this$0");
        w69Var.s1();
    }

    @Override // o.km8, o.kq4
    public int b1() {
        return R$menu.more_share_menu;
    }

    @Override // o.km8, o.kq4
    public boolean h1(View view, MenuItem menuItem) {
        if (menuItem != null) {
            if (menuItem.getItemId() == R$id.action_share) {
                tl8 tl8Var = this.D;
                cr3.e(tl8Var, "mAppGuidePresenter");
                Card card = this.r;
                cr3.e(card, "card");
                if (tl8.g(tl8Var, li0.g(card), PlayerGuideAdPos.YOUTUBE_TAB_FEED_SHARE, null, null, null, null, null, 124, null)) {
                    return true;
                }
            }
            return super.h1(view, menuItem);
        }
        return super.h1(view, menuItem);
    }

    @Override // o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        if (GlobalConfig.shouldShowLogo()) {
            t1();
        }
    }

    @Override // o.km8, o.bw0, android.view.View.OnClickListener
    public void onClick(View view) {
        tl8 tl8Var = this.D;
        cr3.e(tl8Var, "mAppGuidePresenter");
        if (tl8.i(tl8Var, this.C, null, 2, null)) {
            return;
        }
        super.onClick(view);
    }

    public final void s1() {
        tl8 tl8Var = this.D;
        cr3.e(tl8Var, "mAppGuidePresenter");
        Card card = this.r;
        cr3.e(card, "card");
        if (tl8.g(tl8Var, li0.g(card), PlayerGuideAdPos.YOUTUBE_TAB_FEED_DOWNLOAD, null, PlayerGuideAdPos.PARENT_YOUTUBE, null, null, null, 112, null)) {
            return;
        }
        x();
    }

    public final void t1() {
        dd8 dd8Var;
        ThirdPartyVideo thirdPartyVideo;
        VideoDetailInfo videoDetailInfo = this.C;
        if (videoDetailInfo != null && (thirdPartyVideo = videoDetailInfo.X) != null) {
            this.H.setVisibility(0);
            this.I.setVisibility(0);
            lj3.c((Fragment) this.d.get()).u(thirdPartyVideo.getAppIconUrl()).q(this.I);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            this.H.setVisibility(8);
            this.I.setVisibility(8);
        }
    }
}
