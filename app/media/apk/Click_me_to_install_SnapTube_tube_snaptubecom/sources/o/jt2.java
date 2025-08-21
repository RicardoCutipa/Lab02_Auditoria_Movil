package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.wandoujia.feedback.R$id;
import com.wandoujia.feedback.R$layout;
/* loaded from: classes4.dex */
public final class jt2 implements es8 {
    public final LinearLayout a;
    public final AppCompatEditText b;
    public final AppCompatEditText c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ConstraintLayout f;
    public final AppCompatImageView g;
    public final AppCompatImageView h;
    public final RecyclerView i;
    public final NestedScrollView j;
    public final HorizontalScrollView k;
    public final NestedScrollView l;
    public final AppCompatTextView m;
    public final TextView n;

    /* renamed from: o  reason: collision with root package name */
    public final AppCompatTextView f588o;
    public final AppCompatTextView p;
    public final AppCompatTextView q;
    public final AppCompatTextView r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final View u;

    public jt2(LinearLayout linearLayout, AppCompatEditText appCompatEditText, AppCompatEditText appCompatEditText2, FrameLayout frameLayout, FrameLayout frameLayout2, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, RecyclerView recyclerView, NestedScrollView nestedScrollView, HorizontalScrollView horizontalScrollView, NestedScrollView nestedScrollView2, AppCompatTextView appCompatTextView, TextView textView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7, View view) {
        this.a = linearLayout;
        this.b = appCompatEditText;
        this.c = appCompatEditText2;
        this.d = frameLayout;
        this.e = frameLayout2;
        this.f = constraintLayout;
        this.g = appCompatImageView;
        this.h = appCompatImageView2;
        this.i = recyclerView;
        this.j = nestedScrollView;
        this.k = horizontalScrollView;
        this.l = nestedScrollView2;
        this.m = appCompatTextView;
        this.n = textView;
        this.f588o = appCompatTextView2;
        this.p = appCompatTextView3;
        this.q = appCompatTextView4;
        this.r = appCompatTextView5;
        this.s = appCompatTextView6;
        this.t = appCompatTextView7;
        this.u = view;
    }

    public static jt2 a(View view) {
        View a;
        int i = R$id.edit_text_contact;
        AppCompatEditText appCompatEditText = (AppCompatEditText) fs8.a(view, i);
        if (appCompatEditText != null) {
            i = R$id.edit_text_details;
            AppCompatEditText appCompatEditText2 = (AppCompatEditText) fs8.a(view, i);
            if (appCompatEditText2 != null) {
                i = R$id.fl_add_photos;
                FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
                if (frameLayout != null) {
                    i = R$id.fl_send;
                    FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, i);
                    if (frameLayout2 != null) {
                        i = R$id.header_tool_bar;
                        ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, i);
                        if (constraintLayout != null) {
                            i = R$id.iv_back;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, i);
                            if (appCompatImageView != null) {
                                i = R$id.iv_message;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) fs8.a(view, i);
                                if (appCompatImageView2 != null) {
                                    i = R$id.recycler_view_photos;
                                    RecyclerView recyclerView = (RecyclerView) fs8.a(view, i);
                                    if (recyclerView != null) {
                                        i = R$id.scrollView;
                                        NestedScrollView nestedScrollView = (NestedScrollView) fs8.a(view, i);
                                        if (nestedScrollView != null) {
                                            i = R$id.scrollView_contact;
                                            HorizontalScrollView horizontalScrollView = (HorizontalScrollView) fs8.a(view, i);
                                            if (horizontalScrollView != null) {
                                                i = R$id.scroll_view_details;
                                                NestedScrollView nestedScrollView2 = (NestedScrollView) fs8.a(view, i);
                                                if (nestedScrollView2 != null) {
                                                    i = R$id.tv_details_count_limit;
                                                    AppCompatTextView appCompatTextView = (AppCompatTextView) fs8.a(view, i);
                                                    if (appCompatTextView != null) {
                                                        i = R$id.tv_message_count;
                                                        TextView textView = (TextView) fs8.a(view, i);
                                                        if (textView != null) {
                                                            i = R$id.tv_send;
                                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) fs8.a(view, i);
                                                            if (appCompatTextView2 != null) {
                                                                i = R$id.tv_title;
                                                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) fs8.a(view, i);
                                                                if (appCompatTextView3 != null) {
                                                                    i = R$id.tv_title_contact;
                                                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) fs8.a(view, i);
                                                                    if (appCompatTextView4 != null) {
                                                                        i = R$id.tv_title_details;
                                                                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) fs8.a(view, i);
                                                                        if (appCompatTextView5 != null) {
                                                                            i = R$id.tv_title_photos;
                                                                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) fs8.a(view, i);
                                                                            if (appCompatTextView6 != null) {
                                                                                i = R$id.tv_title_photos_count;
                                                                                AppCompatTextView appCompatTextView7 = (AppCompatTextView) fs8.a(view, i);
                                                                                if (appCompatTextView7 != null && (a = fs8.a(view, (i = R$id.view_bottom_space))) != null) {
                                                                                    return new jt2((LinearLayout) view, appCompatEditText, appCompatEditText2, frameLayout, frameLayout2, constraintLayout, appCompatImageView, appCompatImageView2, recyclerView, nestedScrollView, horizontalScrollView, nestedScrollView2, appCompatTextView, textView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7, a);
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

    public static jt2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static jt2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.fragment_zendesk_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
