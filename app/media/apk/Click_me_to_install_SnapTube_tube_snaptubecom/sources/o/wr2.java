package o;

import android.gesture.GestureOverlayView;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
/* loaded from: classes2.dex */
public abstract class wr2 extends ViewDataBinding {
    public final CheckBox A;
    public final ConstraintLayout B;
    public final ImageFilterView C;
    public final MaterialToolbar D;
    public final TextView E;
    public final TextView F;
    public final View G;
    public final GestureOverlayView H;
    public final ViewPager2 I;
    public final ViewPager2 J;
    public final View y;
    public final CheckBox z;

    public wr2(Object obj, View view, int i, View view2, CheckBox checkBox, CheckBox checkBox2, ConstraintLayout constraintLayout, ImageFilterView imageFilterView, MaterialToolbar materialToolbar, TextView textView, TextView textView2, View view3, GestureOverlayView gestureOverlayView, ViewPager2 viewPager2, ViewPager2 viewPager22) {
        super(obj, view, i);
        this.y = view2;
        this.z = checkBox;
        this.A = checkBox2;
        this.B = constraintLayout;
        this.C = imageFilterView;
        this.D = materialToolbar;
        this.E = textView;
        this.F = textView2;
        this.G = view3;
        this.H = gestureOverlayView;
        this.I = viewPager2;
        this.J = viewPager22;
    }
}
