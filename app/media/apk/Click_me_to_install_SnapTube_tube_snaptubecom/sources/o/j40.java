package o;

import android.view.View;
import android.view.ViewParent;
import com.phoenix.view.CardHeaderView;
import com.phoenix.view.button.SubActionButton;
import com.snaptube.premium.views.CommonPopupView;
import com.wandoujia.mvc.BaseController;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class j40 implements BaseController {
    public CardHeaderView a;
    public k40 b;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j40 j40Var = j40.this;
            j40Var.f(j40Var.a, j40.this.b);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j40 j40Var = j40.this;
            j40Var.f(j40Var.a, j40.this.b);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j40 j40Var = j40.this;
            j40Var.f(j40Var.a, j40.this.b);
        }
    }

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: c */
    public final void bind(CardHeaderView cardHeaderView, k40 k40Var) {
        this.a = cardHeaderView;
        this.b = k40Var;
        CardHeaderView.a holder = cardHeaderView.getHolder();
        holder.b.setText(k40Var.b);
        holder.d.setData(k40Var.c);
        g();
        d(cardHeaderView, k40Var);
        holder.a.setOnClickListener(new a());
        holder.b.setOnClickListener(new b());
        holder.c.setOnClickListener(new c());
    }

    public abstract void d(CardHeaderView cardHeaderView, k40 k40Var);

    public final void e() {
        ViewParent viewParent = this.a;
        while (true) {
            viewParent = viewParent.getParent();
            if (viewParent != null) {
                if (viewParent instanceof CommonPopupView) {
                    ((CommonPopupView) viewParent).t();
                }
            } else {
                return;
            }
        }
    }

    public abstract void f(CardHeaderView cardHeaderView, k40 k40Var);

    public final void g() {
        CardHeaderView cardHeaderView = this.a;
        if (cardHeaderView != null && this.b != null) {
            CardHeaderView.a holder = cardHeaderView.getHolder();
            List<SubActionButton.f> g = this.b.g(this.a);
            holder.h.setData(g);
            if (g == null || g.isEmpty()) {
                holder.h.setVisibility(8);
            }
        }
    }
}
