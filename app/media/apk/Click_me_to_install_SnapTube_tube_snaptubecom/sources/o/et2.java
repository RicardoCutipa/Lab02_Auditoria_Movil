package o;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public final class et2 extends RecyclerView.a0 {
    public et2(FrameLayout frameLayout) {
        super(frameLayout);
    }

    public static et2 O(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(ViewCompat.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new et2(frameLayout);
    }

    public FrameLayout P() {
        return (FrameLayout) this.itemView;
    }
}
