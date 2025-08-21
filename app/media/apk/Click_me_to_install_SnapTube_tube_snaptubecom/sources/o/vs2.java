package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class vs2 implements es8 {
    public final LinearLayout a;
    public final ProgressBar b;
    public final RecyclerView c;
    public final LinearLayout d;
    public final Toolbar e;

    public vs2(LinearLayout linearLayout, ProgressBar progressBar, RecyclerView recyclerView, LinearLayout linearLayout2, Toolbar toolbar) {
        this.a = linearLayout;
        this.b = progressBar;
        this.c = recyclerView;
        this.d = linearLayout2;
        this.e = toolbar;
    }

    public static vs2 a(View view) {
        int i = R.id.pb_loading;
        ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.pb_loading);
        if (progressBar != null) {
            i = R.id.recycler_view;
            RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.recycler_view);
            if (recyclerView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.toolbar;
                Toolbar toolbar = (Toolbar) fs8.a(view, R.id.toolbar);
                if (toolbar != null) {
                    return new vs2(linearLayout, progressBar, recyclerView, linearLayout, toolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static vs2 b(LayoutInflater layoutInflater) {
        return c(layoutInflater, null, false);
    }

    public static vs2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_subtitle_choice, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
