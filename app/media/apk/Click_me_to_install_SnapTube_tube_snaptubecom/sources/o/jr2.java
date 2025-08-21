package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.views.MarqueeView;
import com.snaptube.premium.views.NestedBottomSheetHost;
import com.snaptube.premium.views.PopupNestedContentLayout;
import com.snaptube.videoPlayer.VideoPlayerView;
/* loaded from: classes4.dex */
public final class jr2 implements es8 {
    public final MarqueeView A;
    public final Toolbar B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final PopupNestedContentLayout a;
    public final View b;
    public final ConstraintLayout c;
    public final CardView d;
    public final FixedAspectRatioFrameLayout e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final FixedAspectRatioFrameLayout j;
    public final cq8 k;
    public final ImageView l;
    public final ImageView m;
    public final ImageView n;

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f587o;
    public final ImageView p;
    public final ImageView q;
    public final ImageView r;
    public final LinearLayout s;
    public final ViewStub t;
    public final NestedBottomSheetHost u;
    public final ProgressBar v;
    public final BasePlayerView w;
    public final VideoPlayerView x;
    public final SeekBar y;
    public final CardView z;

    public jr2(PopupNestedContentLayout popupNestedContentLayout, View view, ConstraintLayout constraintLayout, CardView cardView, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout2, cq8 cq8Var, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, LinearLayout linearLayout, ViewStub viewStub, NestedBottomSheetHost nestedBottomSheetHost, ProgressBar progressBar, BasePlayerView basePlayerView, VideoPlayerView videoPlayerView, SeekBar seekBar, CardView cardView2, MarqueeView marqueeView, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3) {
        this.a = popupNestedContentLayout;
        this.b = view;
        this.c = constraintLayout;
        this.d = cardView;
        this.e = fixedAspectRatioFrameLayout;
        this.f = frameLayout;
        this.g = frameLayout2;
        this.h = frameLayout3;
        this.i = frameLayout4;
        this.j = fixedAspectRatioFrameLayout2;
        this.k = cq8Var;
        this.l = imageView;
        this.m = imageView2;
        this.n = imageView3;
        this.f587o = imageView4;
        this.p = imageView5;
        this.q = imageView6;
        this.r = imageView7;
        this.s = linearLayout;
        this.t = viewStub;
        this.u = nestedBottomSheetHost;
        this.v = progressBar;
        this.w = basePlayerView;
        this.x = videoPlayerView;
        this.y = seekBar;
        this.z = cardView2;
        this.A = marqueeView;
        this.B = toolbar;
        this.C = textView;
        this.D = textView2;
        this.E = textView3;
    }

    public static jr2 a(View view) {
        int i = R.id.anchor_view;
        View a = fs8.a(view, R.id.anchor_view);
        if (a != null) {
            i = R.id.cl_top_content;
            ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.cl_top_content);
            if (constraintLayout != null) {
                i = R.id.cv_error_mask_view;
                CardView cardView = (CardView) fs8.a(view, R.id.cv_error_mask_view);
                if (cardView != null) {
                    i = R.id.fixed_player_view;
                    FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout = (FixedAspectRatioFrameLayout) fs8.a(view, R.id.fixed_player_view);
                    if (fixedAspectRatioFrameLayout != null) {
                        i = R.id.fl_action_play;
                        FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.fl_action_play);
                        if (frameLayout != null) {
                            i = R.id.fl_mask;
                            FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, R.id.fl_mask);
                            if (frameLayout2 != null) {
                                i = R.id.fl_play_list_container;
                                FrameLayout frameLayout3 = (FrameLayout) fs8.a(view, R.id.fl_play_list_container);
                                if (frameLayout3 != null) {
                                    i = R.id.fl_player_view_container;
                                    FrameLayout frameLayout4 = (FrameLayout) fs8.a(view, R.id.fl_player_view_container);
                                    if (frameLayout4 != null) {
                                        i = R.id.fl_ratio_mask;
                                        FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout2 = (FixedAspectRatioFrameLayout) fs8.a(view, R.id.fl_ratio_mask);
                                        if (fixedAspectRatioFrameLayout2 != null) {
                                            i = R.id.include_control;
                                            View a2 = fs8.a(view, R.id.include_control);
                                            if (a2 != null) {
                                                cq8 a3 = cq8.a(a2);
                                                i = R.id.iv_action_full;
                                                ImageView imageView = (ImageView) fs8.a(view, R.id.iv_action_full);
                                                if (imageView != null) {
                                                    i = R.id.iv_action_next;
                                                    ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_action_next);
                                                    if (imageView2 != null) {
                                                        i = R.id.iv_action_play_icon;
                                                        ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_action_play_icon);
                                                        if (imageView3 != null) {
                                                            i = R.id.iv_action_preview;
                                                            ImageView imageView4 = (ImageView) fs8.a(view, R.id.iv_action_preview);
                                                            if (imageView4 != null) {
                                                                i = R.id.iv_action_speed;
                                                                ImageView imageView5 = (ImageView) fs8.a(view, R.id.iv_action_speed);
                                                                if (imageView5 != null) {
                                                                    i = R.id.iv_mask_icon;
                                                                    ImageView imageView6 = (ImageView) fs8.a(view, R.id.iv_mask_icon);
                                                                    if (imageView6 != null) {
                                                                        i = R.id.iv_static_frame;
                                                                        ImageView imageView7 = (ImageView) fs8.a(view, R.id.iv_static_frame);
                                                                        if (imageView7 != null) {
                                                                            i = R.id.ll_operation_container;
                                                                            LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_operation_container);
                                                                            if (linearLayout != null) {
                                                                                i = R.id.local_play_error_stub;
                                                                                ViewStub viewStub = (ViewStub) fs8.a(view, R.id.local_play_error_stub);
                                                                                if (viewStub != null) {
                                                                                    i = R.id.nbs_host;
                                                                                    NestedBottomSheetHost nestedBottomSheetHost = (NestedBottomSheetHost) fs8.a(view, R.id.nbs_host);
                                                                                    if (nestedBottomSheetHost != null) {
                                                                                        i = R.id.pb_loading;
                                                                                        ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.pb_loading);
                                                                                        if (progressBar != null) {
                                                                                            i = R.id.player_view;
                                                                                            BasePlayerView basePlayerView = (BasePlayerView) fs8.a(view, R.id.player_view);
                                                                                            if (basePlayerView != null) {
                                                                                                i = R.id.player_view_container;
                                                                                                VideoPlayerView videoPlayerView = (VideoPlayerView) fs8.a(view, R.id.player_view_container);
                                                                                                if (videoPlayerView != null) {
                                                                                                    i = R.id.progress;
                                                                                                    SeekBar seekBar = (SeekBar) fs8.a(view, R.id.progress);
                                                                                                    if (seekBar != null) {
                                                                                                        i = R.id.rc_video_frame_container;
                                                                                                        CardView cardView2 = (CardView) fs8.a(view, R.id.rc_video_frame_container);
                                                                                                        if (cardView2 != null) {
                                                                                                            i = R.id.title;
                                                                                                            MarqueeView marqueeView = (MarqueeView) fs8.a(view, R.id.title);
                                                                                                            if (marqueeView != null) {
                                                                                                                i = R.id.toolbar;
                                                                                                                Toolbar toolbar = (Toolbar) fs8.a(view, R.id.toolbar);
                                                                                                                if (toolbar != null) {
                                                                                                                    i = R.id.tv_end_time;
                                                                                                                    TextView textView = (TextView) fs8.a(view, R.id.tv_end_time);
                                                                                                                    if (textView != null) {
                                                                                                                        i = R.id.tv_mask_name;
                                                                                                                        TextView textView2 = (TextView) fs8.a(view, R.id.tv_mask_name);
                                                                                                                        if (textView2 != null) {
                                                                                                                            i = R.id.tv_start_time;
                                                                                                                            TextView textView3 = (TextView) fs8.a(view, R.id.tv_start_time);
                                                                                                                            if (textView3 != null) {
                                                                                                                                return new jr2((PopupNestedContentLayout) view, a, constraintLayout, cardView, fixedAspectRatioFrameLayout, frameLayout, frameLayout2, frameLayout3, frameLayout4, fixedAspectRatioFrameLayout2, a3, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, linearLayout, viewStub, nestedBottomSheetHost, progressBar, basePlayerView, videoPlayerView, seekBar, cardView2, marqueeView, toolbar, textView, textView2, textView3);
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

    public static jr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static jr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_local_video_play, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public PopupNestedContentLayout b() {
        return this.a;
    }
}
