package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class u06 implements es8 {
    public final ConstraintLayout a;
    public final AppCompatTextView b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final AppCompatImageView e;
    public final AppCompatImageView f;
    public final AppCompatImageView g;
    public final AppCompatImageView h;
    public final AppCompatImageView i;
    public final AppCompatImageView j;
    public final LinearLayout k;
    public final LinearLayout l;
    public final LinearLayout m;
    public final AppCompatTextView n;

    /* renamed from: o  reason: collision with root package name */
    public final AppCompatTextView f661o;
    public final View p;
    public final AppCompatTextView q;
    public final AppCompatTextView r;
    public final AppCompatTextView s;

    public u06(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, AppCompatImageView appCompatImageView6, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, View view, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6) {
        this.a = constraintLayout;
        this.b = appCompatTextView;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = appCompatImageView;
        this.f = appCompatImageView2;
        this.g = appCompatImageView3;
        this.h = appCompatImageView4;
        this.i = appCompatImageView5;
        this.j = appCompatImageView6;
        this.k = linearLayout;
        this.l = linearLayout2;
        this.m = linearLayout3;
        this.n = appCompatTextView2;
        this.f661o = appCompatTextView3;
        this.p = view;
        this.q = appCompatTextView4;
        this.r = appCompatTextView5;
        this.s = appCompatTextView6;
    }

    public static u06 a(View view) {
        int i = R.id.banner_sign_in_with_description;
        AppCompatTextView appCompatTextView = (AppCompatTextView) fs8.a(view, R.id.banner_sign_in_with_description);
        if (appCompatTextView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.desc_content;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) fs8.a(view, R.id.desc_content);
            if (constraintLayout2 != null) {
                i = R.id.header_banner_snaptube;
                AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, R.id.header_banner_snaptube);
                if (appCompatImageView != null) {
                    i = R.id.header_banner_sort;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) fs8.a(view, R.id.header_banner_sort);
                    if (appCompatImageView2 != null) {
                        i = R.id.header_banner_youtube;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) fs8.a(view, R.id.header_banner_youtube);
                        if (appCompatImageView3 != null) {
                            i = R.id.iv_desc1;
                            AppCompatImageView appCompatImageView4 = (AppCompatImageView) fs8.a(view, R.id.iv_desc1);
                            if (appCompatImageView4 != null) {
                                i = R.id.iv_desc2;
                                AppCompatImageView appCompatImageView5 = (AppCompatImageView) fs8.a(view, R.id.iv_desc2);
                                if (appCompatImageView5 != null) {
                                    i = R.id.iv_desc3;
                                    AppCompatImageView appCompatImageView6 = (AppCompatImageView) fs8.a(view, R.id.iv_desc3);
                                    if (appCompatImageView6 != null) {
                                        i = R.id.ll_desc1;
                                        LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_desc1);
                                        if (linearLayout != null) {
                                            i = R.id.ll_desc2;
                                            LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, R.id.ll_desc2);
                                            if (linearLayout2 != null) {
                                                i = R.id.ll_desc3;
                                                LinearLayout linearLayout3 = (LinearLayout) fs8.a(view, R.id.ll_desc3);
                                                if (linearLayout3 != null) {
                                                    i = R.id.sign_button;
                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) fs8.a(view, R.id.sign_button);
                                                    if (appCompatTextView2 != null) {
                                                        i = R.id.title;
                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) fs8.a(view, R.id.title);
                                                        if (appCompatTextView3 != null) {
                                                            i = R.id.top_drag_bar;
                                                            View a = fs8.a(view, R.id.top_drag_bar);
                                                            if (a != null) {
                                                                i = R.id.tv_desc1;
                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) fs8.a(view, R.id.tv_desc1);
                                                                if (appCompatTextView4 != null) {
                                                                    i = R.id.tv_desc2;
                                                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) fs8.a(view, R.id.tv_desc2);
                                                                    if (appCompatTextView5 != null) {
                                                                        i = R.id.tv_desc3;
                                                                        AppCompatTextView appCompatTextView6 = (AppCompatTextView) fs8.a(view, R.id.tv_desc3);
                                                                        if (appCompatTextView6 != null) {
                                                                            return new u06(constraintLayout, appCompatTextView, constraintLayout, constraintLayout2, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5, appCompatImageView6, linearLayout, linearLayout2, linearLayout3, appCompatTextView2, appCompatTextView3, a, appCompatTextView4, appCompatTextView5, appCompatTextView6);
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

    public static u06 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static u06 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.popup_youtube_login, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
