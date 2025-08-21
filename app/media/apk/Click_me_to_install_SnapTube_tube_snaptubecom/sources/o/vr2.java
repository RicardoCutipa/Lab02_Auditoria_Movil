package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dayuwuxian.safebox.R$id;
import com.snaptube.premium.base.ui.DrawableCompatEditText;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
/* loaded from: classes2.dex */
public final class vr2 implements es8 {
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final LinearLayout a;
    public final LinearLayout b;
    public final ImageView c;
    public final LinearLayout d;
    public final LinearLayout e;
    public final ConstraintLayout f;
    public final LinearLayout g;
    public final Toolbar h;
    public final DrawableCompatTextView i;
    public final DrawableCompatEditText j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;

    /* renamed from: o  reason: collision with root package name */
    public final TextView f672o;
    public final TextView p;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final View x;
    public final View y;
    public final View z;

    public vr2(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, LinearLayout linearLayout3, LinearLayout linearLayout4, ConstraintLayout constraintLayout, LinearLayout linearLayout5, Toolbar toolbar, DrawableCompatTextView drawableCompatTextView, DrawableCompatEditText drawableCompatEditText, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = imageView;
        this.d = linearLayout3;
        this.e = linearLayout4;
        this.f = constraintLayout;
        this.g = linearLayout5;
        this.h = toolbar;
        this.i = drawableCompatTextView;
        this.j = drawableCompatEditText;
        this.k = textView;
        this.l = textView2;
        this.m = textView3;
        this.n = textView4;
        this.f672o = textView5;
        this.p = textView6;
        this.q = textView7;
        this.r = textView8;
        this.s = textView9;
        this.t = textView10;
        this.u = textView11;
        this.v = textView12;
        this.w = textView13;
        this.x = view;
        this.y = view2;
        this.z = view3;
        this.A = view4;
        this.B = view5;
        this.C = view6;
        this.D = view7;
        this.E = view8;
    }

    public static vr2 a(View view) {
        View a;
        View a2;
        View a3;
        View a4;
        View a5;
        View a6;
        View a7;
        View a8;
        int i = R$id.con_top_container;
        LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
        if (linearLayout != null) {
            i = R$id.iv_fragment_pw_delete;
            ImageView imageView = (ImageView) fs8.a(view, i);
            if (imageView != null) {
                i = R$id.ll_fragment_password_pw_length_container;
                LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, i);
                if (linearLayout2 != null) {
                    i = R$id.ll_step_container;
                    LinearLayout linearLayout3 = (LinearLayout) fs8.a(view, i);
                    if (linearLayout3 != null) {
                        i = R$id.pw_bottom_container;
                        ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, i);
                        if (constraintLayout != null) {
                            i = R$id.pw_container;
                            LinearLayout linearLayout4 = (LinearLayout) fs8.a(view, i);
                            if (linearLayout4 != null) {
                                i = R$id.safe_box_tool_bar;
                                Toolbar toolbar = (Toolbar) fs8.a(view, i);
                                if (toolbar != null) {
                                    i = R$id.save_button;
                                    DrawableCompatTextView drawableCompatTextView = (DrawableCompatTextView) fs8.a(view, i);
                                    if (drawableCompatTextView != null) {
                                        i = R$id.select_email;
                                        DrawableCompatEditText drawableCompatEditText = (DrawableCompatEditText) fs8.a(view, i);
                                        if (drawableCompatEditText != null) {
                                            i = R$id.tv_fragment_password_subtitle;
                                            TextView textView = (TextView) fs8.a(view, i);
                                            if (textView != null) {
                                                i = R$id.tv_fragment_password_title;
                                                TextView textView2 = (TextView) fs8.a(view, i);
                                                if (textView2 != null) {
                                                    i = R$id.tv_fragment_pw_eight;
                                                    TextView textView3 = (TextView) fs8.a(view, i);
                                                    if (textView3 != null) {
                                                        i = R$id.tv_fragment_pw_five;
                                                        TextView textView4 = (TextView) fs8.a(view, i);
                                                        if (textView4 != null) {
                                                            i = R$id.tv_fragment_pw_four;
                                                            TextView textView5 = (TextView) fs8.a(view, i);
                                                            if (textView5 != null) {
                                                                i = R$id.tv_fragment_pw_nine;
                                                                TextView textView6 = (TextView) fs8.a(view, i);
                                                                if (textView6 != null) {
                                                                    i = R$id.tv_fragment_pw_one;
                                                                    TextView textView7 = (TextView) fs8.a(view, i);
                                                                    if (textView7 != null) {
                                                                        i = R$id.tv_fragment_pw_seven;
                                                                        TextView textView8 = (TextView) fs8.a(view, i);
                                                                        if (textView8 != null) {
                                                                            i = R$id.tv_fragment_pw_six;
                                                                            TextView textView9 = (TextView) fs8.a(view, i);
                                                                            if (textView9 != null) {
                                                                                i = R$id.tv_fragment_pw_three;
                                                                                TextView textView10 = (TextView) fs8.a(view, i);
                                                                                if (textView10 != null) {
                                                                                    i = R$id.tv_fragment_pw_two;
                                                                                    TextView textView11 = (TextView) fs8.a(view, i);
                                                                                    if (textView11 != null) {
                                                                                        i = R$id.tv_fragment_pw_zero;
                                                                                        TextView textView12 = (TextView) fs8.a(view, i);
                                                                                        if (textView12 != null) {
                                                                                            i = R$id.tv_skip;
                                                                                            TextView textView13 = (TextView) fs8.a(view, i);
                                                                                            if (textView13 != null && (a = fs8.a(view, (i = R$id.view_divider))) != null && (a2 = fs8.a(view, (i = R$id.view_fragment_pw_length_four))) != null && (a3 = fs8.a(view, (i = R$id.view_fragment_pw_length_one))) != null && (a4 = fs8.a(view, (i = R$id.view_fragment_pw_length_three))) != null && (a5 = fs8.a(view, (i = R$id.view_fragment_pw_length_two))) != null && (a6 = fs8.a(view, (i = R$id.view_one))) != null && (a7 = fs8.a(view, (i = R$id.view_three))) != null && (a8 = fs8.a(view, (i = R$id.view_two))) != null) {
                                                                                                return new vr2((LinearLayout) view, linearLayout, imageView, linearLayout2, linearLayout3, constraintLayout, linearLayout4, toolbar, drawableCompatTextView, drawableCompatEditText, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, a, a2, a3, a4, a5, a6, a7, a8);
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
}
