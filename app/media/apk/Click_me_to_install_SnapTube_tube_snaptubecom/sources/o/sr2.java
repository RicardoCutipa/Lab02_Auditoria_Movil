package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class sr2 implements es8 {
    public final ConstraintLayout a;
    public final dd6 b;
    public final FrameLayout c;
    public final TextView d;
    public final ConstraintLayout e;
    public final AppCompatImageView f;
    public final RecyclerView g;
    public final TextView h;

    public sr2(ConstraintLayout constraintLayout, dd6 dd6Var, FrameLayout frameLayout, TextView textView, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, RecyclerView recyclerView, TextView textView2) {
        this.a = constraintLayout;
        this.b = dd6Var;
        this.c = frameLayout;
        this.d = textView;
        this.e = constraintLayout2;
        this.f = appCompatImageView;
        this.g = recyclerView;
        this.h = textView2;
    }

    public static sr2 a(View view) {
        int i = R.id.bt_reback_top;
        View a = fs8.a(view, R.id.bt_reback_top);
        if (a != null) {
            dd6 a2 = dd6.a(a);
            i = R.id.download_container;
            FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.download_container);
            if (frameLayout != null) {
                i = R.id.download_view;
                TextView textView = (TextView) fs8.a(view, R.id.download_view);
                if (textView != null) {
                    i = R.id.downloaded_title_view;
                    ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.downloaded_title_view);
                    if (constraintLayout != null) {
                        i = R.id.exit;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, R.id.exit);
                        if (appCompatImageView != null) {
                            i = R.id.recycler_view;
                            RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.recycler_view);
                            if (recyclerView != null) {
                                i = R.id.tv_title;
                                TextView textView2 = (TextView) fs8.a(view, R.id.tv_title);
                                if (textView2 != null) {
                                    return new sr2((ConstraintLayout) view, a2, frameLayout, textView, constraintLayout, appCompatImageView, recyclerView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static sr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static sr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_multi_select_download, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
