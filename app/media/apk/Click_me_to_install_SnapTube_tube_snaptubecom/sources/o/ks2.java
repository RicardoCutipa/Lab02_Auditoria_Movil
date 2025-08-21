package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.mixed_list.view.list.FlowLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ks2 implements es8 {
    public final ConstraintLayout a;
    public final FlowLayout b;
    public final TextView c;

    public ks2(ConstraintLayout constraintLayout, FlowLayout flowLayout, TextView textView) {
        this.a = constraintLayout;
        this.b = flowLayout;
        this.c = textView;
    }

    public static ks2 a(View view) {
        int i = R.id.rcv_search_history;
        FlowLayout flowLayout = (FlowLayout) fs8.a(view, R.id.rcv_search_history);
        if (flowLayout != null) {
            i = R.id.tv_clear_history;
            TextView textView = (TextView) fs8.a(view, R.id.tv_clear_history);
            if (textView != null) {
                return new ks2((ConstraintLayout) view, flowLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ks2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ks2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_search_history, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
