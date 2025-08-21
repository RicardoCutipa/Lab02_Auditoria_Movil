package com.pierfrancescosoffritti.youtubeplayer;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer;
import com.snaptube.premium.Caption;
import com.snaptube.util.ProductionEnv;
import o.gj8;
import o.m52;
import o.n42;
/* loaded from: classes3.dex */
public class YouTubePlayerView extends FrameLayout {
    public YouTubePlayer a;
    public final m52 b;
    public boolean c;

    public YouTubePlayerView(Context context) {
        this(context, null);
    }

    public void a() {
        this.b.b();
    }

    public void b(YouTubePlayer.g gVar) {
        if (!gj8.b(getContext())) {
            Log.e("YouTubePlayerView", "Can't initialize because device is not connected to the internet.");
            return;
        }
        YouTubePlayer youTubePlayer = this.a;
        if (youTubePlayer == null) {
            gVar.onError(4);
            return;
        }
        youTubePlayer.j(gVar, this.b);
        this.c = true;
    }

    public void c(Caption caption) {
        if (!this.c) {
            Log.e("YouTubePlayerView", "the player has not been initialized");
        } else {
            this.a.k(caption);
        }
    }

    public void d(String str, float f) {
        if (!this.c) {
            Log.e("YouTubePlayerView", "the player has not been initialized");
        } else {
            this.a.l(str, f);
        }
    }

    public void e() {
        if (!this.c) {
            Log.e("YouTubePlayerView", "the player has not been initialized");
        } else {
            this.a.m();
        }
    }

    public void f() {
        if (!this.c) {
            Log.e("YouTubePlayerView", "the player has not been initialized");
        } else {
            this.a.n();
        }
    }

    public void g(n42 n42Var) {
        this.b.i(n42Var);
    }

    public String getRecords() {
        return this.b.f();
    }

    public void h() {
        if (!this.c) {
            Log.e("YouTubePlayerView", "the player has not been initialized");
            return;
        }
        removeView(this.a);
        this.a.destroy();
    }

    public void i(YouTubePlayer.g gVar) {
        YouTubePlayer youTubePlayer = this.a;
        if (youTubePlayer != null) {
            youTubePlayer.p(gVar);
        }
    }

    public void j(int i) {
        if (!this.c) {
            Log.e("YouTubePlayerView", "the player has not been initialized");
        } else {
            this.a.r(i);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (getLayoutParams().height == -2) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) * 9) / 16, 1073741824));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setOnPlayBackClickListener(View.OnClickListener onClickListener) {
        if (!this.c) {
            Log.e("YouTubePlayerView", "the player has not been initialized");
        } else {
            this.a.setOnPlayBackClickListener(onClickListener);
        }
    }

    public YouTubePlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YouTubePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = false;
        this.b = new m52();
        try {
            this.a = (YouTubePlayer) com.snaptube.premium.web.a.a(context, this, YouTubePlayer.class);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Create youtube player failed", e));
        }
    }
}
