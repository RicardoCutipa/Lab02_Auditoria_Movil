package com.snaptube.premium.views.playback;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.ui.PlayerView;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.premium.R;
import o.fo8;
/* loaded from: classes4.dex */
public class SimpleVideoView extends FixedAspectRatioFrameLayout implements fo8 {
    public PlayerView c;
    public j d;
    public FixedAspectRatioFrameLayout e;
    public boolean f;

    public SimpleVideoView(@NonNull Context context) {
        super(context);
        this.f = false;
        e(context);
    }

    public void d() {
        j jVar = this.d;
        if (jVar != null) {
            jVar.setPlayWhenReady(false);
            this.d.stop();
            this.d.release();
            this.c.setUseController(false);
            this.d = null;
        }
    }

    public void e(Context context) {
        View.inflate(context, R.layout.view_simple_video, this);
        this.c = (PlayerView) findViewById(R.id.player_view);
        this.e = (FixedAspectRatioFrameLayout) findViewById(R.id.fl_mask);
    }

    @Override // o.fo8
    public void n(int i, int i2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        d();
        super.onDetachedFromWindow();
    }

    @Override // o.fo8
    public void onRenderedFirstFrame() {
        this.e.setVisibility(8);
    }

    @Override // o.fo8
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        c(i, i2);
    }

    public SimpleVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = false;
        e(context);
    }

    public SimpleVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = false;
        e(context);
    }
}
