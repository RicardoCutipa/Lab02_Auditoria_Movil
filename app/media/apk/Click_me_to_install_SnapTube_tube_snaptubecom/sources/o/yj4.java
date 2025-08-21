package o;

import android.view.View;
import android.widget.ProgressBar;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.user.me.view.MeHistoryFragment;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class yj4 extends bw0 {
    public ProgressBar A;
    public final int y;
    public final int z;

    public yj4(@Nullable RxFragment rxFragment, @Nullable View view, @Nullable vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.y = jk1.a(V(), 8.0f);
        this.z = jk1.a(V(), 16.0f);
    }

    public final ProgressBar Z0() {
        ProgressBar progressBar = this.A;
        if (progressBar != null) {
            return progressBar;
        }
        cr3.w("progressBar");
        return null;
    }

    public final void a1(ProgressBar progressBar) {
        cr3.f(progressBar, "<set-?>");
        this.A = progressBar;
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        int i;
        CardAnnotation a;
        super.m(card);
        boolean z = true;
        if (this.d.get() instanceof MeHistoryFragment) {
            Object obj = this.d.get();
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.user.me.view.MeHistoryFragment");
            i = ((MeHistoryFragment) obj).o3().t().size() - 1;
        } else {
            i = Integer.MAX_VALUE;
        }
        int adapterPosition = getAdapterPosition();
        if (adapterPosition == 0) {
            this.itemView.setPadding(this.z, 0, this.y, 0);
        } else if (adapterPosition == i) {
            this.itemView.setPadding(this.y, 0, this.z, 0);
        } else {
            View view = this.itemView;
            int i2 = this.y;
            view.setPadding(i2, 0, i2, 0);
        }
        Integer num = null;
        Object obj2 = null;
        num = null;
        if (card != null && (a = li0.a(card, 20079)) != null) {
            ex3 b = ve6.b(Integer.class);
            if (cr3.a(b, ve6.b(Boolean.TYPE))) {
                Integer num2 = a.intValue;
                obj2 = Boolean.valueOf((num2 == null || num2.intValue() != 1) ? false : false);
            } else if (cr3.a(b, ve6.b(Integer.class))) {
                obj2 = a.intValue;
            } else if (cr3.a(b, ve6.b(String.class))) {
                obj2 = a.stringValue;
            } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                obj2 = a.doubleValue;
            } else if (cr3.a(b, ve6.b(Long.TYPE))) {
                obj2 = a.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Integer.class));
            }
            num = (Integer) obj2;
        }
        if (num != null && num.intValue() > 0) {
            Z0().setVisibility(0);
            ProgressBar Z0 = Z0();
            int i3 = 100;
            if (num.intValue() < 100) {
                i3 = num.intValue();
            }
            Z0.setProgress(i3);
            return;
        }
        Z0().setVisibility(8);
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.s(i, view);
        View findViewById = view.findViewById(R.id.progress_bar);
        cr3.e(findViewById, "view.findViewById(R.id.progress_bar)");
        a1((ProgressBar) findViewById);
    }
}
