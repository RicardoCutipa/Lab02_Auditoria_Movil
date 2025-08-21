package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* loaded from: classes4.dex */
public class z38 {
    public final View a;
    public final boolean b;
    public final FrameLayout.LayoutParams c;

    public z38(Context context, int i) {
        this(context, i, true);
    }

    public z38(View view) {
        this(view, true);
    }

    public z38(Context context, int i, boolean z) {
        this(bv8.c(new FrameLayout(context), i), z);
    }

    public z38(View view, boolean z) {
        this.b = z;
        this.a = view;
        view.setTag(this);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            this.c = (FrameLayout.LayoutParams) layoutParams;
        } else {
            this.c = new FrameLayout.LayoutParams(-1, -1);
        }
    }
}
