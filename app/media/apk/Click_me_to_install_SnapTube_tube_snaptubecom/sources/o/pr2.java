package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
/* loaded from: classes4.dex */
public final class pr2 implements es8 {
    public final DrawableCompatTextView A;
    public final AppCompatTextView B;
    public final TextView C;
    public final View D;
    public final ConstraintLayout a;
    public final AppCompatImageView b;
    public final AppCompatImageView c;
    public final AppCompatImageView d;
    public final AppCompatImageView e;
    public final AppCompatImageView f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final LinearLayout i;
    public final LinearLayout j;
    public final LinearLayout k;
    public final ImageView l;
    public final AppCompatImageView m;
    public final AppCompatImageView n;

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f633o;
    public final ImageView p;
    public final ImageView q;
    public final AppCompatImageView r;
    public final LinearLayout s;
    public final SwitchCompat t;
    public final Toolbar u;
    public final AppCompatTextView v;
    public final TextView w;
    public final AppCompatTextView x;
    public final TextView y;
    public final AppCompatTextView z;

    public pr2(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, ImageView imageView, AppCompatImageView appCompatImageView6, AppCompatImageView appCompatImageView7, ImageView imageView2, ImageView imageView3, ImageView imageView4, AppCompatImageView appCompatImageView8, LinearLayout linearLayout6, SwitchCompat switchCompat, Toolbar toolbar, AppCompatTextView appCompatTextView, TextView textView, AppCompatTextView appCompatTextView2, TextView textView2, AppCompatTextView appCompatTextView3, DrawableCompatTextView drawableCompatTextView, AppCompatTextView appCompatTextView4, TextView textView3, View view) {
        this.a = constraintLayout;
        this.b = appCompatImageView;
        this.c = appCompatImageView2;
        this.d = appCompatImageView3;
        this.e = appCompatImageView4;
        this.f = appCompatImageView5;
        this.g = linearLayout;
        this.h = linearLayout2;
        this.i = linearLayout3;
        this.j = linearLayout4;
        this.k = linearLayout5;
        this.l = imageView;
        this.m = appCompatImageView6;
        this.n = appCompatImageView7;
        this.f633o = imageView2;
        this.p = imageView3;
        this.q = imageView4;
        this.r = appCompatImageView8;
        this.s = linearLayout6;
        this.t = switchCompat;
        this.u = toolbar;
        this.v = appCompatTextView;
        this.w = textView;
        this.x = appCompatTextView2;
        this.y = textView2;
        this.z = appCompatTextView3;
        this.A = drawableCompatTextView;
        this.B = appCompatTextView4;
        this.C = textView3;
        this.D = view;
    }

    public static pr2 a(View view) {
        int i = R.id.arrow_history;
        AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, R.id.arrow_history);
        if (appCompatImageView != null) {
            i = R.id.arrow_playlist;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) fs8.a(view, R.id.arrow_playlist);
            if (appCompatImageView2 != null) {
                i = R.id.arrow_switch_count;
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) fs8.a(view, R.id.arrow_switch_count);
                if (appCompatImageView3 != null) {
                    i = R.id.arrow_unlink;
                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) fs8.a(view, R.id.arrow_unlink);
                    if (appCompatImageView4 != null) {
                        i = R.id.arrow_watch_later;
                        AppCompatImageView appCompatImageView5 = (AppCompatImageView) fs8.a(view, R.id.arrow_watch_later);
                        if (appCompatImageView5 != null) {
                            i = R.id.cl_history;
                            LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.cl_history);
                            if (linearLayout != null) {
                                i = R.id.cl_playlist;
                                LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, R.id.cl_playlist);
                                if (linearLayout2 != null) {
                                    i = R.id.cl_switch_account;
                                    LinearLayout linearLayout3 = (LinearLayout) fs8.a(view, R.id.cl_switch_account);
                                    if (linearLayout3 != null) {
                                        i = R.id.cl_unlink;
                                        LinearLayout linearLayout4 = (LinearLayout) fs8.a(view, R.id.cl_unlink);
                                        if (linearLayout4 != null) {
                                            i = R.id.cl_watch_later;
                                            LinearLayout linearLayout5 = (LinearLayout) fs8.a(view, R.id.cl_watch_later);
                                            if (linearLayout5 != null) {
                                                i = R.id.ic_avatar;
                                                ImageView imageView = (ImageView) fs8.a(view, R.id.ic_avatar);
                                                if (imageView != null) {
                                                    i = R.id.iv_history;
                                                    AppCompatImageView appCompatImageView6 = (AppCompatImageView) fs8.a(view, R.id.iv_history);
                                                    if (appCompatImageView6 != null) {
                                                        i = R.id.iv_playlist;
                                                        AppCompatImageView appCompatImageView7 = (AppCompatImageView) fs8.a(view, R.id.iv_playlist);
                                                        if (appCompatImageView7 != null) {
                                                            i = R.id.iv_restricted_mode;
                                                            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_restricted_mode);
                                                            if (imageView2 != null) {
                                                                i = R.id.iv_switch_account;
                                                                ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_switch_account);
                                                                if (imageView3 != null) {
                                                                    i = R.id.iv_unlink;
                                                                    ImageView imageView4 = (ImageView) fs8.a(view, R.id.iv_unlink);
                                                                    if (imageView4 != null) {
                                                                        i = R.id.iv_watch_later;
                                                                        AppCompatImageView appCompatImageView8 = (AppCompatImageView) fs8.a(view, R.id.iv_watch_later);
                                                                        if (appCompatImageView8 != null) {
                                                                            i = R.id.ll_restricted_mode;
                                                                            LinearLayout linearLayout6 = (LinearLayout) fs8.a(view, R.id.ll_restricted_mode);
                                                                            if (linearLayout6 != null) {
                                                                                i = R.id.switch_restricted_mode;
                                                                                SwitchCompat switchCompat = (SwitchCompat) fs8.a(view, R.id.switch_restricted_mode);
                                                                                if (switchCompat != null) {
                                                                                    i = R.id.toolbar;
                                                                                    Toolbar toolbar = (Toolbar) fs8.a(view, R.id.toolbar);
                                                                                    if (toolbar != null) {
                                                                                        i = R.id.tv_history;
                                                                                        AppCompatTextView appCompatTextView = (AppCompatTextView) fs8.a(view, R.id.tv_history);
                                                                                        if (appCompatTextView != null) {
                                                                                            i = R.id.tv_name;
                                                                                            TextView textView = (TextView) fs8.a(view, R.id.tv_name);
                                                                                            if (textView != null) {
                                                                                                i = R.id.tv_playlist;
                                                                                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) fs8.a(view, R.id.tv_playlist);
                                                                                                if (appCompatTextView2 != null) {
                                                                                                    i = R.id.tv_restricted_mode;
                                                                                                    TextView textView2 = (TextView) fs8.a(view, R.id.tv_restricted_mode);
                                                                                                    if (textView2 != null) {
                                                                                                        i = R.id.tv_switch_account;
                                                                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) fs8.a(view, R.id.tv_switch_account);
                                                                                                        if (appCompatTextView3 != null) {
                                                                                                            i = R.id.tv_unlink;
                                                                                                            DrawableCompatTextView drawableCompatTextView = (DrawableCompatTextView) fs8.a(view, R.id.tv_unlink);
                                                                                                            if (drawableCompatTextView != null) {
                                                                                                                i = R.id.tv_watch_later;
                                                                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) fs8.a(view, R.id.tv_watch_later);
                                                                                                                if (appCompatTextView4 != null) {
                                                                                                                    i = R.id.tv_yt_library;
                                                                                                                    TextView textView3 = (TextView) fs8.a(view, R.id.tv_yt_library);
                                                                                                                    if (textView3 != null) {
                                                                                                                        i = R.id.view_line;
                                                                                                                        View a = fs8.a(view, R.id.view_line);
                                                                                                                        if (a != null) {
                                                                                                                            return new pr2((ConstraintLayout) view, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, imageView, appCompatImageView6, appCompatImageView7, imageView2, imageView3, imageView4, appCompatImageView8, linearLayout6, switchCompat, toolbar, appCompatTextView, textView, appCompatTextView2, textView2, appCompatTextView3, drawableCompatTextView, appCompatTextView4, textView3, a);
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

    public static pr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static pr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_me_youtube_library, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
