package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.sites.SpeeddialInfo;
import com.snaptube.premium.sites.b;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import o.hj7;
/* loaded from: classes4.dex */
public class jj7 extends RecyclerView.Adapter implements b.c {
    public final hj7.a a;
    public Context b;
    public int c;
    public List d = new ArrayList();
    public qr7 e;
    public RecyclerView f;
    public String g;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            int i;
            if (!list.isEmpty()) {
                jj7.this.m(list);
            }
            jj7.this.d = list;
            jj7.this.notifyDataSetChanged();
            if (jj7.this.f != null) {
                RecyclerView recyclerView = jj7.this.f;
                if (jj7.this.d.isEmpty()) {
                    i = 8;
                } else {
                    i = 0;
                }
                recyclerView.setVisibility(i);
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
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    public jj7(Context context, hj7.a aVar) {
        this.b = context;
        this.a = aVar;
        this.c = aVar.m();
        com.snaptube.premium.sites.b.h(context).c(this);
    }

    @Override // com.snaptube.premium.sites.b.c
    public void S1() {
        v(this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.d;
        if (list == null) {
            return 0;
        }
        return Math.min(list.size(), this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    public final void m(List list) {
        SpeeddialInfo n = n();
        int size = list.size();
        int i = this.c;
        if (size >= i) {
            list.set(i - 1, n);
        } else {
            list.add(n);
        }
    }

    public final SpeeddialInfo n() {
        return new SpeeddialInfo("intent://app/speeddial#Intent;scheme=app;package=_package.local;action=android.intent.action.VIEW;end;", this.b.getString(R.string.view_all), null, null, "#00000000", null, 0, 0L, false);
    }

    public List o() {
        return this.d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.f = recyclerView;
        v(this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: p */
    public void onBindViewHolder(lj7 lj7Var, int i) {
        lj7Var.W((SpeeddialInfo) this.d.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: q */
    public lj7 onCreateViewHolder(ViewGroup viewGroup, int i) {
        boolean z;
        View a2 = ul3.a(this.b, R.layout.card_speeddial_item, viewGroup);
        s(a2);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        r(a2, z);
        lj7 lj7Var = new lj7(a2);
        lj7Var.c0(this.g);
        return lj7Var;
    }

    public final void r(View view, boolean z) {
        View findViewById = view.findViewById(R.id.icon);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        if (z) {
            int b2 = jk1.b(PhoenixApplication.y(), this.a.j());
            if (layoutParams.height != b2) {
                layoutParams.width = b2;
                layoutParams.height = b2;
            }
        } else {
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        findViewById.setLayoutParams(layoutParams);
    }

    public final void s(View view) {
        View findViewById = view.findViewById(R.id.background);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        int b2 = jk1.b(PhoenixApplication.y(), this.a.i());
        if (layoutParams.height != b2) {
            layoutParams.width = b2;
            layoutParams.height = b2;
            findViewById.setLayoutParams(layoutParams);
        }
        View findViewById2 = view.findViewById(R.id.progress);
        if (findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams2 = findViewById2.getLayoutParams();
            int b3 = b2 + jk1.b(PhoenixApplication.y(), 4);
            if (layoutParams2.height != b3) {
                layoutParams2.width = b3;
                layoutParams2.height = b3;
                findViewById2.setLayoutParams(layoutParams2);
            }
        }
    }

    public void t(String str) {
        this.g = str;
    }

    public final void u() {
        qr7 qr7Var = this.e;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.e = null;
        }
    }

    public final void v(Context context) {
        u();
        this.e = com.snaptube.premium.sites.b.h(context).t().s0(new a(), new b());
    }
}
