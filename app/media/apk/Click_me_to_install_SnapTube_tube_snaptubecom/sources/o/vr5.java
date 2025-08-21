package o;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.widget.CircleTimerView;
/* loaded from: classes3.dex */
public class vr5 {
    public ViewStub a;
    public ViewGroup b;
    public CircleTimerView c;
    public TextView d;
    public TextView e;
    public View f;
    public ImageView g;
    public ImageView h;
    public Space i;
    public f j;
    public int m;
    public boolean k = false;
    public boolean l = false;
    public float n = 0.0f;

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            vr5.this.i();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            vr5.this.l();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            vr5.this.k();
            vr5.this.k = true;
        }
    }

    /* loaded from: classes3.dex */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (vr5.this.j != null) {
                vr5.this.j.c();
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface f {
        void a();

        void b();

        void c();

        void onCanceled();

        void onCompleted();
    }

    public vr5(ViewStub viewStub) {
        this.a = viewStub;
    }

    public float d() {
        CircleTimerView circleTimerView = this.c;
        if (circleTimerView == null) {
            return 0.0f;
        }
        return circleTimerView.getCurrentSweepAngle();
    }

    public long e() {
        CircleTimerView circleTimerView = this.c;
        if (circleTimerView == null) {
            return 0L;
        }
        return AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS - circleTimerView.getTime();
    }

    public void f() {
        if (this.b == null) {
            return;
        }
        i();
        this.b.setVisibility(8);
    }

    public final void g() {
        ViewGroup viewGroup = (ViewGroup) this.a.inflate();
        this.b = viewGroup;
        this.c = (CircleTimerView) viewGroup.findViewById(R$id.countview);
        this.d = (TextView) this.b.findViewById(R$id.video_title);
        this.e = (TextView) this.b.findViewById(R$id.title);
        View findViewById = this.b.findViewById(R$id.cancel);
        this.f = findViewById;
        findViewById.setOnClickListener(new b());
        ImageView imageView = (ImageView) this.b.findViewById(R$id.replay);
        this.h = imageView;
        imageView.setOnClickListener(new c());
        this.i = (Space) this.b.findViewById(R$id.spacer);
        ImageView imageView2 = (ImageView) this.b.findViewById(R$id.play_controller);
        this.g = imageView2;
        imageView2.setOnClickListener(new d());
        m(this.l);
        this.b.setOnClickListener(new e());
    }

    public boolean h() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public void i() {
        CircleTimerView circleTimerView = this.c;
        if (circleTimerView == null) {
            return;
        }
        circleTimerView.b();
        f fVar = this.j;
        if (fVar != null) {
            fVar.onCanceled();
        }
        this.f.setVisibility(8);
    }

    public void j() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.onCompleted();
        }
        n();
    }

    public void k() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.a();
        }
        n();
    }

    public void l() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.b();
        }
        n();
    }

    public void m(boolean z) {
        this.l = z;
    }

    public final void n() {
        this.c.b();
        this.j = null;
        this.b.setVisibility(8);
    }

    public void o(int i) {
        this.m = i;
    }

    public void p(float f2) {
        this.n = f2;
    }

    public void q(String str, long j, float f2, f fVar) {
        if (str == null) {
            return;
        }
        if (this.b == null) {
            g();
        }
        this.b.setVisibility(0);
        this.f.setVisibility(0);
        this.j = fVar;
        this.k = false;
        CircleTimerView circleTimerView = this.c;
        if (j <= 0) {
            j = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        }
        circleTimerView.d(j, f2, new a());
        this.d.setText(str);
        float f3 = this.n;
        if (f3 > 0.0f) {
            this.c.setScaleX(f3);
            this.c.setScaleY(this.n);
            this.g.setScaleX(this.n);
            this.g.setScaleY(this.n);
        }
        if (this.m == 1) {
            this.d.setVisibility(8);
            this.f.setVisibility(8);
            this.e.setVisibility(8);
            this.h.setVisibility(8);
            this.i.setVisibility(8);
        }
    }

    /* loaded from: classes3.dex */
    public static class g implements f {
        @Override // o.vr5.f
        public void a() {
        }

        @Override // o.vr5.f
        public void b() {
        }

        @Override // o.vr5.f
        public void c() {
        }

        @Override // o.vr5.f
        public void onCanceled() {
        }

        @Override // o.vr5.f
        public void onCompleted() {
        }
    }

    /* loaded from: classes3.dex */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            vr5.this.k = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!vr5.this.k) {
                vr5.this.j();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
