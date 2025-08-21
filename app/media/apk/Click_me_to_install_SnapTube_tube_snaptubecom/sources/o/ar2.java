package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ar2 implements es8 {
    public final LinearLayout a;
    public final RecyclerView b;
    public final TextView c;

    public ar2(LinearLayout linearLayout, RecyclerView recyclerView, TextView textView) {
        this.a = linearLayout;
        this.b = recyclerView;
        this.c = textView;
    }

    public static ar2 a(View view) {
        int i = R.id.rv_list;
        RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.rv_list);
        if (recyclerView != null) {
            i = R.id.tv_title;
            TextView textView = (TextView) fs8.a(view, R.id.tv_title);
            if (textView != null) {
                return new ar2((LinearLayout) view, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ar2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ar2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_guide_inner1, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
