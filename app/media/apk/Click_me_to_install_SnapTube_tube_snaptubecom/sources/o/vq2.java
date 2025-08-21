package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class vq2 implements es8 {
    public final FrameLayout a;
    public final dd6 b;
    public final ProgressBar c;
    public final ConstraintLayout d;
    public final RecyclerView e;
    public final TextView f;

    public vq2(FrameLayout frameLayout, dd6 dd6Var, ProgressBar progressBar, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView) {
        this.a = frameLayout;
        this.b = dd6Var;
        this.c = progressBar;
        this.d = constraintLayout;
        this.e = recyclerView;
        this.f = textView;
    }

    public static vq2 a(View view) {
        int i = R.id.bt_reback_top;
        View a = fs8.a(view, R.id.bt_reback_top);
        if (a != null) {
            dd6 a2 = dd6.a(a);
            i = R.id.downloaded_pb_loading;
            ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.downloaded_pb_loading);
            if (progressBar != null) {
                i = R.id.downloaded_title_view;
                ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.downloaded_title_view);
                if (constraintLayout != null) {
                    i = R.id.recycler_view;
                    RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.recycler_view);
                    if (recyclerView != null) {
                        i = R.id.tv_title;
                        TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                        if (textView != null) {
                            return new vq2((FrameLayout) view, a2, progressBar, constraintLayout, recyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static vq2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static vq2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_downloaded_task, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
