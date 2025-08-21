package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.R$layout;
/* loaded from: classes2.dex */
public final class xs2 implements es8 {
    public final ConstraintLayout a;
    public final dd6 b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final AppCompatImageView e;
    public final ImageView f;
    public final RecyclerView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    public xs2(ConstraintLayout constraintLayout, dd6 dd6Var, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatImageView appCompatImageView, ImageView imageView, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = dd6Var;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = appCompatImageView;
        this.f = imageView;
        this.g = recyclerView;
        this.h = textView;
        this.i = textView2;
        this.j = textView3;
    }

    public static xs2 a(View view) {
        int i = R$id.bt_reback_top;
        View a = fs8.a(view, i);
        if (a != null) {
            dd6 a2 = dd6.a(a);
            i = R$id.cl_delete;
            ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, i);
            if (constraintLayout != null) {
                i = R$id.cl_title;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) fs8.a(view, i);
                if (constraintLayout2 != null) {
                    i = R$id.iv_exit;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, i);
                    if (appCompatImageView != null) {
                        i = R$id.iv_multi_select;
                        ImageView imageView = (ImageView) fs8.a(view, i);
                        if (imageView != null) {
                            i = R$id.rv_list;
                            RecyclerView recyclerView = (RecyclerView) fs8.a(view, i);
                            if (recyclerView != null) {
                                i = R$id.tv_delete;
                                TextView textView = (TextView) fs8.a(view, i);
                                if (textView != null) {
                                    i = R$id.tv_title;
                                    TextView textView2 = (TextView) fs8.a(view, i);
                                    if (textView2 != null) {
                                        i = R$id.tv_unlock;
                                        TextView textView3 = (TextView) fs8.a(view, i);
                                        if (textView3 != null) {
                                            return new xs2((ConstraintLayout) view, a2, constraintLayout, constraintLayout2, appCompatImageView, imageView, recyclerView, textView, textView2, textView3);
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

    public static xs2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static xs2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.fragment_vault_select, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
