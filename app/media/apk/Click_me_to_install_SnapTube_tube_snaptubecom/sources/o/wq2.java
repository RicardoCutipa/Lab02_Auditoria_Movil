package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class wq2 implements es8 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;
    public final FrameLayout d;
    public final ProgressBar e;
    public final RecyclerView f;
    public final Toolbar g;

    public wq2(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, FrameLayout frameLayout, ProgressBar progressBar, RecyclerView recyclerView, Toolbar toolbar) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
        this.d = frameLayout;
        this.e = progressBar;
        this.f = recyclerView;
        this.g = toolbar;
    }

    public static wq2 a(View view) {
        int i = R.id.action_btn;
        ImageView imageView = (ImageView) fs8.a(view, R.id.action_btn);
        if (imageView != null) {
            i = R.id.action_text;
            TextView textView = (TextView) fs8.a(view, R.id.action_text);
            if (textView != null) {
                i = R.id.op_panel;
                FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.op_panel);
                if (frameLayout != null) {
                    i = R.id.pb_loading;
                    ProgressBar progressBar = (ProgressBar) fs8.a(view, R.id.pb_loading);
                    if (progressBar != null) {
                        i = R.id.rv_downloading;
                        RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.rv_downloading);
                        if (recyclerView != null) {
                            i = R.id.toolbar;
                            Toolbar toolbar = (Toolbar) fs8.a(view, R.id.toolbar);
                            if (toolbar != null) {
                                return new wq2((ConstraintLayout) view, imageView, textView, frameLayout, progressBar, recyclerView, toolbar);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static wq2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static wq2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_downloading_task, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
