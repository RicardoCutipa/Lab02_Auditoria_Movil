package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.SquareCardView;
import com.snaptube.premium.preview.audio.view.CountDownView;
import com.snaptube.premium.preview.audio.view.ForbiddenTouchConstraintLayout;
import com.snaptube.premium.views.MarqueeView;
import com.snaptube.premium.views.NestedBottomSheetHost;
import com.snaptube.premium.views.PopupNestedContentLayout;
import com.snaptube.premium.views.ScrollStateFrameLayout;
/* loaded from: classes4.dex */
public final class rq2 implements es8 {
    public final ScrollStateFrameLayout A;
    public final FrameLayout B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final MarqueeView G;
    public final PopupNestedContentLayout a;
    public final ForbiddenTouchConstraintLayout b;
    public final ImageView c;
    public final AdView d;
    public final View e;
    public final ImageView f;
    public final View g;
    public final View h;
    public final ConstraintLayout i;
    public final CountDownView j;
    public final Group k;
    public final SquareCardView l;
    public final SquareCardView m;
    public final ImageView n;

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f650o;
    public final ImageView p;
    public final ImageView q;
    public final ImageView r;
    public final LinearLayout s;
    public final LinearLayout t;
    public final ConstraintLayout u;
    public final TextView v;
    public final NestedBottomSheetHost w;
    public final FrameLayout x;
    public final FrameLayout y;
    public final SeekBar z;

    public rq2(PopupNestedContentLayout popupNestedContentLayout, ForbiddenTouchConstraintLayout forbiddenTouchConstraintLayout, ImageView imageView, AdView adView, View view, ImageView imageView2, View view2, View view3, ConstraintLayout constraintLayout, CountDownView countDownView, Group group, SquareCardView squareCardView, SquareCardView squareCardView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, LinearLayout linearLayout, LinearLayout linearLayout2, ConstraintLayout constraintLayout2, TextView textView, NestedBottomSheetHost nestedBottomSheetHost, FrameLayout frameLayout, FrameLayout frameLayout2, SeekBar seekBar, ScrollStateFrameLayout scrollStateFrameLayout, FrameLayout frameLayout3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, MarqueeView marqueeView) {
        this.a = popupNestedContentLayout;
        this.b = forbiddenTouchConstraintLayout;
        this.c = imageView;
        this.d = adView;
        this.e = view;
        this.f = imageView2;
        this.g = view2;
        this.h = view3;
        this.i = constraintLayout;
        this.j = countDownView;
        this.k = group;
        this.l = squareCardView;
        this.m = squareCardView2;
        this.n = imageView3;
        this.f650o = imageView4;
        this.p = imageView5;
        this.q = imageView6;
        this.r = imageView7;
        this.s = linearLayout;
        this.t = linearLayout2;
        this.u = constraintLayout2;
        this.v = textView;
        this.w = nestedBottomSheetHost;
        this.x = frameLayout;
        this.y = frameLayout2;
        this.z = seekBar;
        this.A = scrollStateFrameLayout;
        this.B = frameLayout3;
        this.C = textView2;
        this.D = textView3;
        this.E = textView4;
        this.F = textView5;
        this.G = marqueeView;
    }

    public static rq2 a(View view) {
        int i = R.id.ad_container;
        ForbiddenTouchConstraintLayout forbiddenTouchConstraintLayout = (ForbiddenTouchConstraintLayout) fs8.a(view, R.id.ad_container);
        if (forbiddenTouchConstraintLayout != null) {
            i = R.id.ad_label;
            ImageView imageView = (ImageView) fs8.a(view, R.id.ad_label);
            if (imageView != null) {
                i = R.id.adview;
                AdView adView = (AdView) fs8.a(view, R.id.adview);
                if (adView != null) {
                    i = R.id.anchor_view;
                    View a = fs8.a(view, R.id.anchor_view);
                    if (a != null) {
                        i = R.id.back_cover;
                        ImageView imageView2 = (ImageView) fs8.a(view, R.id.back_cover);
                        if (imageView2 != null) {
                            i = R.id.bg_blur;
                            View a2 = fs8.a(view, R.id.bg_blur);
                            if (a2 != null) {
                                i = R.id.blur_mask;
                                View a3 = fs8.a(view, R.id.blur_mask);
                                if (a3 != null) {
                                    i = R.id.cl_top_content;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.cl_top_content);
                                    if (constraintLayout != null) {
                                        i = R.id.count_down;
                                        CountDownView countDownView = (CountDownView) fs8.a(view, R.id.count_down);
                                        if (countDownView != null) {
                                            i = R.id.cover_group;
                                            Group group = (Group) fs8.a(view, R.id.cover_group);
                                            if (group != null) {
                                                i = R.id.cv_cover_back;
                                                SquareCardView squareCardView = (SquareCardView) fs8.a(view, R.id.cv_cover_back);
                                                if (squareCardView != null) {
                                                    i = R.id.cv_cover_front;
                                                    SquareCardView squareCardView2 = (SquareCardView) fs8.a(view, R.id.cv_cover_front);
                                                    if (squareCardView2 != null) {
                                                        i = R.id.front_cover;
                                                        ImageView imageView3 = (ImageView) fs8.a(view, R.id.front_cover);
                                                        if (imageView3 != null) {
                                                            i = R.id.iv_back;
                                                            ImageView imageView4 = (ImageView) fs8.a(view, R.id.iv_back);
                                                            if (imageView4 != null) {
                                                                i = R.id.iv_next;
                                                                ImageView imageView5 = (ImageView) fs8.a(view, R.id.iv_next);
                                                                if (imageView5 != null) {
                                                                    i = R.id.iv_play_pause;
                                                                    ImageView imageView6 = (ImageView) fs8.a(view, R.id.iv_play_pause);
                                                                    if (imageView6 != null) {
                                                                        i = R.id.iv_previous;
                                                                        ImageView imageView7 = (ImageView) fs8.a(view, R.id.iv_previous);
                                                                        if (imageView7 != null) {
                                                                            i = R.id.ll_controller;
                                                                            LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_controller);
                                                                            if (linearLayout != null) {
                                                                                i = R.id.ll_lyric_fullscreen;
                                                                                LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, R.id.ll_lyric_fullscreen);
                                                                                if (linearLayout2 != null) {
                                                                                    i = R.id.lyric_box;
                                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) fs8.a(view, R.id.lyric_box);
                                                                                    if (constraintLayout2 != null) {
                                                                                        i = R.id.lyric_fullscreen;
                                                                                        TextView textView = (TextView) fs8.a(view, R.id.lyric_fullscreen);
                                                                                        if (textView != null) {
                                                                                            i = R.id.nbs_host;
                                                                                            NestedBottomSheetHost nestedBottomSheetHost = (NestedBottomSheetHost) fs8.a(view, R.id.nbs_host);
                                                                                            if (nestedBottomSheetHost != null) {
                                                                                                i = R.id.play_pause_box;
                                                                                                FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.play_pause_box);
                                                                                                if (frameLayout != null) {
                                                                                                    i = R.id.playlist_container;
                                                                                                    FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, R.id.playlist_container);
                                                                                                    if (frameLayout2 != null) {
                                                                                                        i = R.id.seekbar;
                                                                                                        SeekBar seekBar = (SeekBar) fs8.a(view, R.id.seekbar);
                                                                                                        if (seekBar != null) {
                                                                                                            i = R.id.sv_lyric;
                                                                                                            ScrollStateFrameLayout scrollStateFrameLayout = (ScrollStateFrameLayout) fs8.a(view, R.id.sv_lyric);
                                                                                                            if (scrollStateFrameLayout != null) {
                                                                                                                i = R.id.toolbar;
                                                                                                                FrameLayout frameLayout3 = (FrameLayout) fs8.a(view, R.id.toolbar);
                                                                                                                if (frameLayout3 != null) {
                                                                                                                    i = R.id.tv_end;
                                                                                                                    TextView textView2 = (TextView) fs8.a(view, R.id.tv_end);
                                                                                                                    if (textView2 != null) {
                                                                                                                        i = R.id.tv_lyric;
                                                                                                                        TextView textView3 = (TextView) fs8.a(view, R.id.tv_lyric);
                                                                                                                        if (textView3 != null) {
                                                                                                                            i = R.id.tv_lyric_title;
                                                                                                                            TextView textView4 = (TextView) fs8.a(view, R.id.tv_lyric_title);
                                                                                                                            if (textView4 != null) {
                                                                                                                                i = R.id.tv_start;
                                                                                                                                TextView textView5 = (TextView) fs8.a(view, R.id.tv_start);
                                                                                                                                if (textView5 != null) {
                                                                                                                                    i = R.id.tv_title;
                                                                                                                                    MarqueeView marqueeView = (MarqueeView) fs8.a(view, R.id.tv_title);
                                                                                                                                    if (marqueeView != null) {
                                                                                                                                        return new rq2((PopupNestedContentLayout) view, forbiddenTouchConstraintLayout, imageView, adView, a, imageView2, a2, a3, constraintLayout, countDownView, group, squareCardView, squareCardView2, imageView3, imageView4, imageView5, imageView6, imageView7, linearLayout, linearLayout2, constraintLayout2, textView, nestedBottomSheetHost, frameLayout, frameLayout2, seekBar, scrollStateFrameLayout, frameLayout3, textView2, textView3, textView4, textView5, marqueeView);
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

    public static rq2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static rq2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_audio_preview, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public PopupNestedContentLayout b() {
        return this.a;
    }
}
