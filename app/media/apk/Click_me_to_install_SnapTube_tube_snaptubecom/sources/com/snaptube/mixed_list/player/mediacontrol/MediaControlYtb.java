package com.snaptube.mixed_list.player.mediacontrol;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.player.mediacontrol.MediaControlYtb;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import o.e08;
import o.ie3;
import o.jc3;
import o.pe3;
import o.ud3;
import o.vd3;
/* loaded from: classes3.dex */
public class MediaControlYtb extends MediaControlView implements vd3, ud3 {
    public ImageView H;
    public ImageView I;
    public ViewGroup J;
    public ImageView K;
    public TextView L;
    public boolean M;

    public MediaControlYtb(Context context) {
        super(context);
        this.M = false;
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView
    public boolean J() {
        return true;
    }

    @Override // o.vd3
    public void c(PlaySpeed playSpeed) {
        this.K.setImageResource(playSpeed.getIcon());
    }

    @Override // o.kc3
    public void d() {
        this.H = (ImageView) findViewById(R$id.iv_play_pause);
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.controller_top_container);
        this.J = viewGroup;
        viewGroup.setVisibility(0);
        this.J.setBackgroundDrawable(null);
        this.I = (ImageView) findViewById(R$id.back_btn);
        m0(M());
        findViewById(R$id.iv_more).setOnClickListener(new View.OnClickListener() { // from class: o.il4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaControlYtb.this.j0(view);
            }
        });
        ImageView imageView = (ImageView) findViewById(R$id.iv_play_speed);
        this.K = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: o.jl4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaControlYtb.this.k0(view);
            }
        });
        TextView textView = (TextView) findViewById(R$id.tv_play_quality);
        this.L = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.kl4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaControlYtb.this.l0(view);
            }
        });
    }

    @Override // o.ud3
    public void f(ie3 ie3Var) {
        if (ie3Var == null) {
            this.L.setTextColor(ContextCompat.getColor(getContext(), R$color.text_primary_overlay_color_disable));
            String lastVideoQualityAlias = GlobalConfig.getLastVideoQualityAlias();
            if (!e08.w(lastVideoQualityAlias)) {
                this.L.setText(lastVideoQualityAlias.toUpperCase());
                return;
            } else {
                this.L.setText(R$string.unavailable);
                return;
            }
        }
        this.L.setTextColor(ContextCompat.getColor(getContext(), R$color.text_primary_overlay_color));
        String alias = ie3Var.getAlias();
        GlobalConfig.setLastVideoQualityAlias(alias);
        this.L.setText(alias.toUpperCase());
    }

    public final /* synthetic */ void j0(View view) {
        jc3 jc3Var = this.a;
        if (jc3Var != null) {
            jc3Var.b();
        }
    }

    public final /* synthetic */ void k0(View view) {
        jc3 jc3Var = this.a;
        if (jc3Var != null) {
            jc3Var.d("expo");
        }
    }

    public final /* synthetic */ void l0(View view) {
        jc3 jc3Var = this.a;
        if (jc3Var != null) {
            jc3Var.k("expo");
        }
    }

    public void m0(boolean z) {
        int i;
        ImageView imageView = this.H;
        if (z) {
            i = R$drawable.ic_pause_filled;
        } else {
            i = R$drawable.ic_play_filled;
        }
        imageView.setImageResource(i);
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView, com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView
    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
        this.I.setVisibility(0);
        this.I.setOnClickListener(onClickListener);
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView, com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView, o.yd3
    public void setPlayer(pe3 pe3Var) {
        super.setPlayer(pe3Var);
        if (pe3Var != null) {
            if (pe3Var.I()) {
                c(PlaySpeed.from(pe3Var.c()));
            } else {
                this.K.setVisibility(8);
            }
            if (pe3Var.C()) {
                f(pe3Var.f());
            } else {
                this.L.setVisibility(8);
            }
        }
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.MediaControlView, com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView
    public void setVisibilityListener(PlayerControlView.d dVar) {
        super.setVisibilityListener(dVar);
    }

    public MediaControlYtb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = false;
    }

    public MediaControlYtb(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.M = false;
    }
}
