package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
/* loaded from: classes4.dex */
public final class zr2 implements es8 {
    public final ConstraintLayout a;
    public final PlayGuideButton b;
    public final RecyclerView c;
    public final TextView d;
    public final TextView e;
    public final View f;

    public zr2(ConstraintLayout constraintLayout, PlayGuideButton playGuideButton, RecyclerView recyclerView, TextView textView, TextView textView2, View view) {
        this.a = constraintLayout;
        this.b = playGuideButton;
        this.c = recyclerView;
        this.d = textView;
        this.e = textView2;
        this.f = view;
    }

    public static zr2 a(View view) {
        int i = R.id.play_guide_button;
        PlayGuideButton playGuideButton = (PlayGuideButton) fs8.a(view, R.id.play_guide_button);
        if (playGuideButton != null) {
            i = R.id.rv_playlist;
            RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.rv_playlist);
            if (recyclerView != null) {
                i = R.id.subtitle;
                TextView textView = (TextView) fs8.a(view, R.id.subtitle);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) fs8.a(view, R.id.title);
                    if (textView2 != null) {
                        i = R.id.v_indicator;
                        View a = fs8.a(view, R.id.v_indicator);
                        if (a != null) {
                            return new zr2((ConstraintLayout) view, playGuideButton, recyclerView, textView, textView2, a);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static zr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static zr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_playlist_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
