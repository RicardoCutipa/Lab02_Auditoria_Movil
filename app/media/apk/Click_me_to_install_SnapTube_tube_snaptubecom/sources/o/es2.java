package o;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.ui.widget.StickyLayout;
/* loaded from: classes2.dex */
public abstract class es2 extends ViewDataBinding {
    public final Group A;
    public final TextView B;
    public final ImageView C;
    public final FrameLayout D;
    public final Toolbar E;
    public final View F;
    public final TextView y;
    public final StickyLayout z;

    public es2(Object obj, View view, int i, TextView textView, StickyLayout stickyLayout, Group group, TextView textView2, ImageView imageView, FrameLayout frameLayout, Toolbar toolbar, View view2) {
        super(obj, view, i);
        this.y = textView;
        this.z = stickyLayout;
        this.A = group;
        this.B = textView2;
        this.C = imageView;
        this.D = frameLayout;
        this.E = toolbar;
        this.F = view2;
    }
}
