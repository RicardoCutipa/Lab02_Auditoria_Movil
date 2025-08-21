package o;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.snaptube.ads.mraid.SnapAdConstants;
/* loaded from: classes2.dex */
public final class w82 {
    public final View a;
    public boolean b = false;
    public int c = 0;

    public w82(v82 v82Var) {
        this.a = (View) v82Var;
    }

    public final void a() {
        ViewParent parent = this.a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m(this.a);
        }
    }

    public int b() {
        return this.c;
    }

    public boolean c() {
        return this.b;
    }

    public void d(Bundle bundle) {
        this.b = bundle.getBoolean(SnapAdConstants.VALUE_CONTAINER_STATUS_EXPANDED, false);
        this.c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(SnapAdConstants.VALUE_CONTAINER_STATUS_EXPANDED, this.b);
        bundle.putInt("expandedComponentIdHint", this.c);
        return bundle;
    }

    public void f(int i) {
        this.c = i;
    }
}
