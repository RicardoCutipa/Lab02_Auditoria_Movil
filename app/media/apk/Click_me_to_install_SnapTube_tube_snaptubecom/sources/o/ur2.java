package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ur2 implements es8 {
    public final ConstraintLayout a;
    public final f14 b;
    public final RecyclerView c;
    public final TextView d;

    public ur2(ConstraintLayout constraintLayout, f14 f14Var, RecyclerView recyclerView, TextView textView) {
        this.a = constraintLayout;
        this.b = f14Var;
        this.c = recyclerView;
        this.d = textView;
    }

    public static ur2 a(View view) {
        int i = R.id.playlist_head;
        View a = fs8.a(view, R.id.playlist_head);
        if (a != null) {
            f14 a2 = f14.a(a);
            RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.recyclerView);
            if (recyclerView != null) {
                TextView textView = (TextView) fs8.a(view, R.id.tv_title);
                if (textView != null) {
                    return new ur2((ConstraintLayout) view, a2, recyclerView, textView);
                }
                i = R.id.tv_title;
            } else {
                i = R.id.recyclerView;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ur2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ur2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_online_playlist, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
