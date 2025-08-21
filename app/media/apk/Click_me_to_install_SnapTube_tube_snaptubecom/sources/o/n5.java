package o;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
/* loaded from: classes2.dex */
public abstract class n5 extends ViewDataBinding {
    public final FragmentContainerView y;

    public n5(Object obj, View view, int i, FragmentContainerView fragmentContainerView) {
        super(obj, view, i);
        this.y = fragmentContainerView;
    }
}
