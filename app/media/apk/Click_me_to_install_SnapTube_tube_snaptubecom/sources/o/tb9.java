package o;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.view.SpectrumView;
/* loaded from: classes4.dex */
public final class tb9 implements es8 {
    public final FixedAspectRatioFrameLayout a;
    public final View b;
    public final ImageView c;
    public final FrameLayout d;
    public final fm8 e;
    public final ImageView f;
    public final ViewStub g;
    public final ViewStub h;
    public final ViewStub i;
    public final FixedAspectRatioFrameLayout j;
    public final BasePlayerView k;
    public final SpectrumView l;
    public final ViewStub m;
    public final ProgressBar n;

    public tb9(FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, View view, ImageView imageView, FrameLayout frameLayout, fm8 fm8Var, ImageView imageView2, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout2, BasePlayerView basePlayerView, SpectrumView spectrumView, ViewStub viewStub4, ProgressBar progressBar) {
        this.a = fixedAspectRatioFrameLayout;
        this.b = view;
        this.c = imageView;
        this.d = frameLayout;
        this.e = fm8Var;
        this.f = imageView2;
        this.g = viewStub;
        this.h = viewStub2;
        this.i = viewStub3;
        this.j = fixedAspectRatioFrameLayout2;
        this.k = basePlayerView;
        this.l = spectrumView;
        this.m = viewStub4;
        this.n = progressBar;
    }

    public static tb9 a(View view) {
        int i = R.id.controller_top_container;
        View a = fs8.a(view, R.id.controller_top_container);
        if (a != null) {
            i = R.id.cover;
            ImageView imageView = (ImageView) fs8.a(view, R.id.cover);
            if (imageView != null) {
                i = R.id.fl_music_play;
                FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.fl_music_play);
                if (frameLayout != null) {
                    i = R.id.inner_button_bar;
                    View a2 = fs8.a(view, R.id.inner_button_bar);
                    if (a2 != null) {
                        fm8 a3 = fm8.a(a2);
                        i = R.id.play_btn;
                        ImageView imageView2 = (ImageView) fs8.a(view, R.id.play_btn);
                        if (imageView2 != null) {
                            i = R.id.play_end_stub;
                            ViewStub viewStub = (ViewStub) fs8.a(view, R.id.play_end_stub);
                            if (viewStub != null) {
                                i = R.id.play_error_stub;
                                ViewStub viewStub2 = (ViewStub) fs8.a(view, R.id.play_error_stub);
                                if (viewStub2 != null) {
                                    i = R.id.play_network_stub;
                                    ViewStub viewStub3 = (ViewStub) fs8.a(view, R.id.play_network_stub);
                                    if (viewStub3 != null) {
                                        FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout = (FixedAspectRatioFrameLayout) view;
                                        i = R.id.player_view;
                                        BasePlayerView basePlayerView = (BasePlayerView) fs8.a(view, R.id.player_view);
                                        if (basePlayerView != null) {
                                            i = R.id.spectrum_view;
                                            SpectrumView spectrumView = (SpectrumView) fs8.a(view, R.id.spectrum_view);
                                            if (spectrumView != null) {
                                                i = R.id.stub_network_poor;
                                                ViewStub viewStub4 = (ViewStub) fs8.a(view, R.id.stub_network_poor);
                                                if (viewStub4 != null) {
                                                    i = R.id.youtube_loading_progress_bar;
                                                    ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.youtube_loading_progress_bar);
                                                    if (progressBar != null) {
                                                        return new tb9(fixedAspectRatioFrameLayout, a, imageView, frameLayout, a3, imageView2, viewStub, viewStub2, viewStub3, fixedAspectRatioFrameLayout, basePlayerView, spectrumView, viewStub4, progressBar);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public FixedAspectRatioFrameLayout b() {
        return this.a;
    }
}
