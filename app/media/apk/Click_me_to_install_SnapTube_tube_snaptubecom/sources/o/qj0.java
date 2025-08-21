package o;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.ui.anim.ViewAnimator;
/* loaded from: classes4.dex */
public class qj0 implements z93 {
    public boolean a;
    public boolean b = true;
    public boolean c;

    /* loaded from: classes4.dex */
    public class a implements ij {
        public final /* synthetic */ SnaptubeDialog a;

        public a(SnaptubeDialog snaptubeDialog) {
            this.a = snaptubeDialog;
        }

        @Override // o.ij
        public void onStop() {
            qj0.this.a = false;
            qj0.this.c = false;
            this.a.i();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements ij {
        public final /* synthetic */ SnaptubeDialog a;

        public b(SnaptubeDialog snaptubeDialog) {
            this.a = snaptubeDialog;
        }

        @Override // o.ij
        public void onStop() {
            qj0.this.c = true;
            qj0.this.a = false;
            this.a.n();
        }
    }

    @Override // o.z93
    public boolean a(View view, View view2, View view3, SnaptubeDialog snaptubeDialog) {
        if (this.c) {
            return false;
        }
        if (this.a) {
            return true;
        }
        this.a = true;
        if (this.b) {
            this.b = false;
        }
        ViewAnimator.i(view2).b(0.0f, 1.0f).o(0.8f, 1.0f).c(view3).b(0.1f, 1.0f).j(new DecelerateInterpolator(2.0f)).f(200L).m(new b(snaptubeDialog)).r();
        return true;
    }

    @Override // o.z93
    public boolean b(View view, View view2, View view3, SnaptubeDialog snaptubeDialog) {
        if (!this.c) {
            return false;
        }
        if (this.a) {
            return true;
        }
        this.a = true;
        ViewAnimator.i(view2).o(1.0f, 0.8f).b(1.0f, 0.0f).c(view3).b(1.0f, 0.0f).f(200L).j(new DecelerateInterpolator(2.0f)).m(new a(snaptubeDialog)).r();
        return true;
    }
}
