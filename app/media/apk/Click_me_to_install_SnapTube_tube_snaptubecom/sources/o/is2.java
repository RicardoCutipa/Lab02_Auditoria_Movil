package o;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
/* loaded from: classes2.dex */
public abstract class is2 extends ViewDataBinding {
    public final ConstraintLayout A;
    public final CoordinatorLayout B;
    public final AppCompatImageView C;
    public final LinearLayout D;
    public final RecyclerView E;
    public final Toolbar F;
    public final CollapsingToolbarLayout G;
    public final TextView H;
    public final AppBarLayout y;
    public final TextView z;

    public is2(Object obj, View view, int i, AppBarLayout appBarLayout, TextView textView, ConstraintLayout constraintLayout, CoordinatorLayout coordinatorLayout, AppCompatImageView appCompatImageView, LinearLayout linearLayout, RecyclerView recyclerView, Toolbar toolbar, CollapsingToolbarLayout collapsingToolbarLayout, TextView textView2) {
        super(obj, view, i);
        this.y = appBarLayout;
        this.z = textView;
        this.A = constraintLayout;
        this.B = coordinatorLayout;
        this.C = appCompatImageView;
        this.D = linearLayout;
        this.E = recyclerView;
        this.F = toolbar;
        this.G = collapsingToolbarLayout;
        this.H = textView2;
    }
}
