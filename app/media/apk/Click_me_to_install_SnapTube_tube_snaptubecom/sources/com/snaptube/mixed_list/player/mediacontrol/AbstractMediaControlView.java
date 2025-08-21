package com.snaptube.mixed_list.player.mediacontrol;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.snaptube.exoplayer.impl.BasePlayerView;
import o.kc3;
import o.pe3;
import o.xd3;
import o.yd3;
/* loaded from: classes3.dex */
public abstract class AbstractMediaControlView extends RelativeLayout implements yd3, kc3 {
    public AbstractMediaControlView(Context context) {
        super(context);
    }

    @Override // o.yd3
    public /* synthetic */ void g() {
        xd3.a(this);
    }

    @Override // o.yd3
    public abstract /* synthetic */ int getShowTimeoutMs();

    @Override // o.yd3
    public /* synthetic */ void h(long j) {
        xd3.b(this, j);
    }

    public abstract /* synthetic */ void setOnCloseClickListener(View.OnClickListener onClickListener);

    @Override // o.yd3
    @Deprecated
    public abstract /* synthetic */ void setOnSeekBarTrackingListener(BasePlayerView.h hVar);

    @Override // o.yd3
    public abstract /* synthetic */ void setPlayer(pe3 pe3Var);

    @Override // o.yd3
    public abstract /* synthetic */ void setShowTimeoutMs(int i);

    public abstract /* synthetic */ void setVisibilityListener(PlayerControlView.d dVar);

    public AbstractMediaControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractMediaControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
