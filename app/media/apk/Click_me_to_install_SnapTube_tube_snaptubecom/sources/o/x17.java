package o;

import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.snaptube.mixed_list.view.LifecycleImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public class x17 implements LifecycleImageView.a {
    public View a;
    public View b;
    public boolean c;
    public LifecycleImageView d;
    public ImageView e;
    public Card f;
    public final BatchVideoSelectManager g;
    public qr7 h;
    public wu4 i;
    public ScaleAnimation j;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (dVar.a == 1058) {
                x17 x17Var = x17.this;
                x17Var.c(x17Var.f);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    public x17(BatchVideoSelectManager batchVideoSelectManager, wu4 wu4Var) {
        this.g = batchVideoSelectManager;
        this.i = wu4Var;
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.98f, 1.0f, 0.98f, 1, 0.5f, 1, 0.5f);
        this.j = scaleAnimation;
        scaleAnimation.setDuration(1L);
        this.j.setFillAfter(true);
    }

    private void d() {
        e();
        this.h = RxBus.d().c(1058).b0().g(RxBus.f).s0(new a(), new b());
    }

    private void e() {
        qr7 qr7Var = this.h;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.h = null;
        }
    }

    private void g(boolean z) {
        int i;
        float f;
        View view = this.a;
        if (view != null && this.d != null) {
            if (view.getResources().getBoolean(R.bool.is_right_to_left)) {
                LifecycleImageView lifecycleImageView = this.d;
                if (z) {
                    f = 1.0f;
                } else {
                    f = -1.0f;
                }
                lifecycleImageView.setScaleX(f);
                i = R.drawable.ic_batch_selected_left;
            } else {
                i = R.drawable.ic_batch_selected;
            }
            LifecycleImageView lifecycleImageView2 = this.d;
            if (!z) {
                i = R.drawable.ic_batch_add;
            }
            lifecycleImageView2.setImageResource(i);
            f(this.b, z);
        }
    }

    public final void b(boolean z) {
        if (z) {
            this.a.startAnimation(this.j);
        } else {
            this.a.clearAnimation();
        }
    }

    public void c(Card card) {
        this.f = card;
        boolean T = this.g.T(card);
        if (this.c != T) {
            this.c = T;
            b(T);
        }
        g(T);
    }

    public void f(View view, boolean z) {
        int i;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public void h(View view) {
        this.a = view;
        this.e = (ImageView) view.findViewById(R.id.cover);
        this.b = view.findViewById(R.id.select_bg);
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onAttachedToWindow() {
        d();
        c(this.f);
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onDetachedFromWindow() {
        e();
    }
}
