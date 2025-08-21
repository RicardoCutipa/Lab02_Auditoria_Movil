package o;

import android.view.View;
import android.widget.ImageView;
import com.snaptube.mixed_list.view.LifecycleImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public class k19 implements LifecycleImageView.a {
    public View a;
    public View b;
    public boolean c;
    public LifecycleImageView d;
    public ImageView e;
    public Card f;
    public qr7 g;
    public BatchVideoSelectManager h;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (dVar.a == 1058) {
                k19 k19Var = k19.this;
                k19Var.b(k19Var.f);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    public k19(BatchVideoSelectManager batchVideoSelectManager) {
        this.h = batchVideoSelectManager;
    }

    private void c() {
        d();
        this.g = RxBus.d().c(1058).g(RxBus.f).s0(new a(), new b());
    }

    private void d() {
        qr7 qr7Var = this.g;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.g = null;
        }
    }

    private void e(boolean z) {
        float f;
        int i;
        int i2;
        View view = this.a;
        if (view != null && this.d != null) {
            float f2 = 1.0f;
            if (z) {
                f = 0.98f;
            } else {
                f = 1.0f;
            }
            view.setScaleX(f);
            this.a.setScaleY(f);
            if (this.a.getResources().getBoolean(R.bool.is_right_to_left)) {
                LifecycleImageView lifecycleImageView = this.d;
                if (!z) {
                    f2 = -1.0f;
                }
                lifecycleImageView.setScaleX(f2);
                i = R.drawable.ic_batch_selected_left;
            } else {
                i = R.drawable.ic_batch_selected;
            }
            LifecycleImageView lifecycleImageView2 = this.d;
            if (!z) {
                i = R.drawable.ic_batch_add;
            }
            lifecycleImageView2.setImageResource(i);
            View view2 = this.b;
            if (view2 != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view2.setVisibility(i2);
            }
        }
    }

    public void b(Card card) {
        boolean z;
        this.f = card;
        BatchVideoSelectManager batchVideoSelectManager = this.h;
        if (batchVideoSelectManager != null && batchVideoSelectManager.l0(card)) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        e(z);
    }

    public void f(View view) {
        this.a = view;
        this.e = (ImageView) view.findViewById(R.id.cover_image);
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onAttachedToWindow() {
        c();
        b(this.f);
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onDetachedFromWindow() {
        d();
    }
}
