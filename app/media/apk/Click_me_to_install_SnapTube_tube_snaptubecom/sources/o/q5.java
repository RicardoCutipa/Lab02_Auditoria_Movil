package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class q5 implements es8 {
    public final ConstraintLayout a;
    public final Guideline b;
    public final ConstraintLayout c;
    public final TextView d;
    public final TextView e;
    public final Guideline f;
    public final ConstraintLayout g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final Guideline k;
    public final ConstraintLayout l;
    public final TextView m;
    public final TextView n;

    /* renamed from: o  reason: collision with root package name */
    public final TextView f636o;
    public final TextView p;
    public final TextView q;
    public final LinearLayout r;
    public final View s;
    public final View t;
    public final TextView u;
    public final TextView v;
    public final TextView w;

    public q5(ConstraintLayout constraintLayout, Guideline guideline, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, Guideline guideline2, ConstraintLayout constraintLayout3, TextView textView3, TextView textView4, TextView textView5, Guideline guideline3, ConstraintLayout constraintLayout4, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, LinearLayout linearLayout, View view, View view2, TextView textView11, TextView textView12, TextView textView13) {
        this.a = constraintLayout;
        this.b = guideline;
        this.c = constraintLayout2;
        this.d = textView;
        this.e = textView2;
        this.f = guideline2;
        this.g = constraintLayout3;
        this.h = textView3;
        this.i = textView4;
        this.j = textView5;
        this.k = guideline3;
        this.l = constraintLayout4;
        this.m = textView6;
        this.n = textView7;
        this.f636o = textView8;
        this.p = textView9;
        this.q = textView10;
        this.r = linearLayout;
        this.s = view;
        this.t = view2;
        this.u = textView11;
        this.v = textView12;
        this.w = textView13;
    }

    public static q5 a(View view) {
        int i = R.id.clean_app_cache_guideline;
        Guideline guideline = (Guideline) fs8.a(view, R.id.clean_app_cache_guideline);
        if (guideline != null) {
            i = R.id.clean_app_cache_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.clean_app_cache_layout);
            if (constraintLayout != null) {
                i = R.id.clean_app_cache_summary;
                TextView textView = (TextView) fs8.a(view, R.id.clean_app_cache_summary);
                if (textView != null) {
                    i = R.id.clean_app_cache_title;
                    TextView textView2 = (TextView) fs8.a(view, R.id.clean_app_cache_title);
                    if (textView2 != null) {
                        i = R.id.clean_app_data_guideline;
                        Guideline guideline2 = (Guideline) fs8.a(view, R.id.clean_app_data_guideline);
                        if (guideline2 != null) {
                            i = R.id.clean_app_data_layout;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) fs8.a(view, R.id.clean_app_data_layout);
                            if (constraintLayout2 != null) {
                                i = R.id.clean_app_data_summary;
                                TextView textView3 = (TextView) fs8.a(view, R.id.clean_app_data_summary);
                                if (textView3 != null) {
                                    i = R.id.clean_app_data_tip;
                                    TextView textView4 = (TextView) fs8.a(view, R.id.clean_app_data_tip);
                                    if (textView4 != null) {
                                        i = R.id.clean_app_data_title;
                                        TextView textView5 = (TextView) fs8.a(view, R.id.clean_app_data_title);
                                        if (textView5 != null) {
                                            i = R.id.clean_app_down_guideline;
                                            Guideline guideline3 = (Guideline) fs8.a(view, R.id.clean_app_down_guideline);
                                            if (guideline3 != null) {
                                                i = R.id.clean_app_down_layout;
                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) fs8.a(view, R.id.clean_app_down_layout);
                                                if (constraintLayout3 != null) {
                                                    i = R.id.clean_app_down_summary;
                                                    TextView textView6 = (TextView) fs8.a(view, R.id.clean_app_down_summary);
                                                    if (textView6 != null) {
                                                        i = R.id.clean_app_down_title;
                                                        TextView textView7 = (TextView) fs8.a(view, R.id.clean_app_down_title);
                                                        if (textView7 != null) {
                                                            i = R.id.clean_cache_tv;
                                                            TextView textView8 = (TextView) fs8.a(view, R.id.clean_cache_tv);
                                                            if (textView8 != null) {
                                                                i = R.id.clean_data_tv;
                                                                TextView textView9 = (TextView) fs8.a(view, R.id.clean_data_tv);
                                                                if (textView9 != null) {
                                                                    i = R.id.clean_down_tv;
                                                                    TextView textView10 = (TextView) fs8.a(view, R.id.clean_down_tv);
                                                                    if (textView10 != null) {
                                                                        i = R.id.clean_info_layout;
                                                                        LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.clean_info_layout);
                                                                        if (linearLayout != null) {
                                                                            i = R.id.clean_line_0;
                                                                            View a = fs8.a(view, R.id.clean_line_0);
                                                                            if (a != null) {
                                                                                i = R.id.clean_line_1;
                                                                                View a2 = fs8.a(view, R.id.clean_line_1);
                                                                                if (a2 != null) {
                                                                                    i = R.id.total_files_tv;
                                                                                    TextView textView11 = (TextView) fs8.a(view, R.id.total_files_tv);
                                                                                    if (textView11 != null) {
                                                                                        i = R.id.total_size_tv;
                                                                                        TextView textView12 = (TextView) fs8.a(view, R.id.total_size_tv);
                                                                                        if (textView12 != null) {
                                                                                            i = R.id.total_unit_tv;
                                                                                            TextView textView13 = (TextView) fs8.a(view, R.id.total_unit_tv);
                                                                                            if (textView13 != null) {
                                                                                                return new q5((ConstraintLayout) view, guideline, constraintLayout, textView, textView2, guideline2, constraintLayout2, textView3, textView4, textView5, guideline3, constraintLayout3, textView6, textView7, textView8, textView9, textView10, linearLayout, a, a2, textView11, textView12, textView13);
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

    public static q5 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static q5 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_clean_setting, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
