package o;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.ui.anim.ViewAnimator;
/* loaded from: classes4.dex */
public class cc0 implements z93 {
    public boolean a;
    public int c;
    public boolean d;
    public boolean b = true;
    public long e = 200;

    /* loaded from: classes4.dex */
    public class a implements ij {
        public final /* synthetic */ SnaptubeDialog a;

        public a(SnaptubeDialog snaptubeDialog) {
            this.a = snaptubeDialog;
        }

        @Override // o.ij
        public void onStop() {
            cc0.this.a = false;
            cc0.this.d = false;
            this.a.i();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements hj {
        public b() {
        }

        @Override // o.hj
        public void onStart() {
            cc0.this.a = true;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements ij {
        public final /* synthetic */ SnaptubeDialog a;

        public c(SnaptubeDialog snaptubeDialog) {
            this.a = snaptubeDialog;
        }

        @Override // o.ij
        public void onStop() {
            cc0.this.d = true;
            cc0.this.a = false;
            this.a.n();
        }
    }

    @Override // o.z93
    public boolean a(View view, View view2, View view3, SnaptubeDialog snaptubeDialog) {
        if (this.d) {
            return false;
        }
        if (this.a) {
            return true;
        }
        this.a = true;
        if (this.b) {
            this.b = false;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getHeight();
            view2.getLocationOnScreen(iArr);
            this.c = view2.getHeight();
        }
        view2.setTranslationY(this.c);
        ViewAnimator.i(view3).x().c(view2).j(new DecelerateInterpolator(2.0f)).w(0.0f).m(new c(snaptubeDialog)).f(this.e).r();
        return true;
    }

    @Override // o.z93
    public boolean b(View view, View view2, View view3, SnaptubeDialog snaptubeDialog) {
        if (!this.d) {
            return false;
        }
        if (this.a) {
            return true;
        }
        this.c = view2.getMeasuredHeight() + 20;
        ViewAnimator.i(view3).c(view2).w(this.c).j(new DecelerateInterpolator(2.0f)).l(new b()).m(new a(snaptubeDialog)).f(this.e).r();
        return true;
    }
}
