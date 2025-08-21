package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class cr2 implements es8 {
    public final LinearLayout a;
    public final ConstraintLayout b;
    public final RecyclerView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;

    public cr2(LinearLayout linearLayout, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = linearLayout;
        this.b = constraintLayout;
        this.c = recyclerView;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
    }

    public static cr2 a(View view) {
        int i = R.id.cl_title;
        ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, R.id.cl_title);
        if (constraintLayout != null) {
            i = R.id.rv_list;
            RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.rv_list);
            if (recyclerView != null) {
                i = R.id.tv_more;
                TextView textView = (TextView) fs8.a(view, R.id.tv_more);
                if (textView != null) {
                    i = R.id.tv_music;
                    TextView textView2 = (TextView) fs8.a(view, R.id.tv_music);
                    if (textView2 != null) {
                        i = R.id.tv_search;
                        TextView textView3 = (TextView) fs8.a(view, R.id.tv_search);
                        if (textView3 != null) {
                            i = R.id.tv_video;
                            TextView textView4 = (TextView) fs8.a(view, R.id.tv_video);
                            if (textView4 != null) {
                                return new cr2((LinearLayout) view, constraintLayout, recyclerView, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static cr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static cr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_guide_inner3, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
