package o;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$animator;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.view.AnimShareLayout;
import com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder;
import com.snaptube.premium.base.ui.R$drawable;
import com.snaptube.ui.library.R$color;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class ef2 extends VideoDetailCardViewHolder {
    public final TextView F;
    public final TextView G;
    public final ImageView H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final View L;
    public final ImageView M;
    public AnimShareLayout N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef2(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        View findViewById = view.findViewById(R$id.tv_comment);
        TextView textView = (TextView) findViewById;
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.ze2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ef2.Q0(ef2.this, view2);
            }
        });
        cr3.e(findViewById, "view.findViewById<TextVi… { onClickComment() }\n  }");
        this.F = textView;
        View findViewById2 = view.findViewById(R$id.favorite_count);
        cr3.e(findViewById2, "view.findViewById(R.id.favorite_count)");
        this.G = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.iv_download);
        ImageView imageView = (ImageView) findViewById3;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: o.af2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ef2.R0(ef2.this, view2);
            }
        });
        cr3.e(findViewById3, "view.findViewById<ImageV…ClickDownload()\n    }\n  }");
        this.H = imageView;
        View findViewById4 = view.findViewById(R$id.iv_share);
        ImageView imageView2 = (ImageView) findViewById4;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.bf2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ef2.T0(ef2.this, view2);
            }
        });
        cr3.e(findViewById4, "view.findViewById<ImageV… onClickShare()\n    }\n  }");
        this.I = imageView2;
        View findViewById5 = view.findViewById(R$id.iv_favorite);
        cr3.e(findViewById5, "view.findViewById(R.id.iv_favorite)");
        this.J = (ImageView) findViewById5;
        View findViewById6 = view.findViewById(R$id.iv_favorite_circle);
        cr3.e(findViewById6, "view.findViewById(R.id.iv_favorite_circle)");
        this.K = (ImageView) findViewById6;
        View findViewById7 = view.findViewById(R$id.favorite_wrapper);
        findViewById7.setOnClickListener(new View.OnClickListener() { // from class: o.cf2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ef2.F0(ef2.this, view2);
            }
        });
        cr3.e(findViewById7, "view.findViewById<View?>…ner { onClickLike() }\n  }");
        this.L = findViewById7;
        View findViewById8 = view.findViewById(R$id.more_details);
        cr3.e(findViewById8, "view.findViewById(R.id.more_details)");
        this.M = (ImageView) findViewById8;
        View findViewById9 = view.findViewById(R$id.layout_share);
        AnimShareLayout animShareLayout = (AnimShareLayout) findViewById9;
        animShareLayout.setOnClickListener(new View.OnClickListener() { // from class: o.df2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ef2.M0(ef2.this, view2);
            }
        });
        cr3.e(findViewById9, "view.findViewById<AnimSh… { onClickShare() }\n    }");
        this.N = animShareLayout;
    }

    public static final void F0(ef2 ef2Var, View view) {
        cr3.f(ef2Var, "this$0");
        ef2Var.K0();
    }

    public static final void M0(ef2 ef2Var, View view) {
        cr3.f(ef2Var, "this$0");
        ef2Var.L0();
    }

    public static final void Q0(ef2 ef2Var, View view) {
        cr3.f(ef2Var, "this$0");
        ef2Var.I0();
    }

    public static final void R0(ef2 ef2Var, View view) {
        cr3.f(ef2Var, "this$0");
        ef2Var.J0();
    }

    public static final void T0(ef2 ef2Var, View view) {
        cr3.f(ef2Var, "this$0");
        ef2Var.L0();
    }

    public final void D0(View view, int i) {
        Context context;
        RxFragment rxFragment = (RxFragment) this.d.get();
        if (rxFragment != null) {
            context = rxFragment.getContext();
        } else {
            context = null;
        }
        Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
        cr3.d(loadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
        AnimatorSet animatorSet = (AnimatorSet) loadAnimator;
        animatorSet.setTarget(view);
        animatorSet.start();
    }

    public final void E0(boolean z) {
        if (z) {
            D0(this.J, R$animator.unfavor_icon_anim);
            return;
        }
        D0(this.K, R$animator.favor_circle_anim);
        D0(this.J, R$animator.favor_icon_anim);
    }

    public void G0() {
        this.F.setVisibility(8);
    }

    public final boolean H0() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("is_comment_enabled", false);
    }

    public final void J0() {
        RxBus.d().f(1024);
    }

    public final void K0() {
        E0(this.L.isActivated());
        RxBus.d().f(1022);
    }

    public final void L0() {
        this.N.m();
        RxBus.d().f(1023);
    }

    public void O0() {
        this.F.setVisibility(0);
    }

    @Override // com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder, o.wu4, o.xc3
    public void m(Card card) {
        int i;
        super.m(card);
        TextView textView = this.F;
        if (H0()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (H0()) {
            O0();
        } else {
            G0();
        }
        AnimShareLayout animShareLayout = this.N;
        if (animShareLayout != null) {
            animShareLayout.q();
        }
    }

    @Override // com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder, o.xc3
    public void s(int i, View view) {
        int i2;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.s(i, view);
        ImageView imageView = this.M;
        if (GlobalConfig.showMenuAsCloseButton()) {
            i2 = R$drawable.ic_feed_video_close;
        } else {
            i2 = com.snaptube.ui.library.R$drawable.ic_more_vertical;
        }
        ik3.b(imageView, i2, R$color.content_main);
        RxFragment rxFragment = (RxFragment) this.d.get();
        if (rxFragment != null) {
            rxFragment.getActivity();
        }
    }

    public final void I0() {
    }
}
