package o;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
/* loaded from: classes3.dex */
public class yk1 {

    /* loaded from: classes3.dex */
    public static class a implements AppBarLayout.d {
        public final /* synthetic */ v51 a;

        public a(v51 v51Var) {
            this.a = v51Var;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            boolean z;
            v51 v51Var = this.a;
            boolean z2 = false;
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (appBarLayout.getTotalScrollRange() + i <= 0) {
                z2 = true;
            }
            v51Var.j(z, z2);
        }
    }

    public static void a(View view, hf6 hf6Var, v51 v51Var) {
        try {
            if (view instanceof CoordinatorLayout) {
                hf6Var.i().b(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).b(new a(v51Var));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
