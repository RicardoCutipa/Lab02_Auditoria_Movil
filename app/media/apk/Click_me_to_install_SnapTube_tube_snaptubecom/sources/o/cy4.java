package o;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.a;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.safebox.R$color;
import com.dayuwuxian.safebox.adapter.viewholder.MediaViewHolder;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.phoenix.view.SelectItemWrapper;
import com.wandoujia.base.R$id;
import com.wandoujia.base.R$string;
import com.wandoujia.base.view.c;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.fk8;
import o.tm4;
/* loaded from: classes2.dex */
public final class cy4 {
    public final Activity a;
    public final tm4 b;
    public final fk8 c;
    public mx4 d;
    public vu2 e;
    public l4 f;
    public final a.InterfaceC0002a g;

    /* loaded from: classes2.dex */
    public static final class a implements tm4.b {
        public a() {
        }

        @Override // o.tm4.b
        public void a() {
            cy4.this.u();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements a.InterfaceC0002a {
        public b() {
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onActionItemClicked(androidx.appcompat.view.a aVar, MenuItem menuItem) {
            Integer num;
            if (menuItem != null) {
                num = Integer.valueOf(menuItem.getItemId());
            } else {
                num = null;
            }
            int i = R$id.action_menu_select_all;
            if (num != null && num.intValue() == i) {
                cy4.this.o().B(true);
            } else {
                int i2 = R$id.action_menu_deselect_all;
                if (num != null && num.intValue() == i2) {
                    cy4.this.o().B(false);
                } else {
                    int i3 = R$id.action_menu_unlock;
                    if (num != null && num.intValue() == i3) {
                        cy4.this.i();
                    } else {
                        int i4 = R$id.action_menu_delete;
                        if (num != null && num.intValue() == i4) {
                            cy4.this.h();
                        }
                    }
                }
            }
            return true;
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onCreateActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            l4 m = cy4.this.m();
            if (m != null) {
                m.G0();
            }
            cy4 cy4Var = cy4.this;
            cy4Var.s(cy4Var.o().o(), true);
            cy4.this.n().getWindow().clearFlags(67108864);
            cy4.this.n().getWindow().setStatusBarColor(y41.d(cy4.this.n(), R$color.vault_primary_color));
            return true;
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public void onDestroyActionMode(androidx.appcompat.view.a aVar) {
            l4 m = cy4.this.m();
            if (m != null) {
                m.Q0();
            }
            cy4 cy4Var = cy4.this;
            cy4Var.s(cy4Var.o().o(), false);
            cy4.this.n().getWindow().addFlags(67108864);
            cy4.this.n().getWindow().setStatusBarColor(y41.d(cy4.this.n(), R$color.vault_primary_color));
            cy4.this.o().B(false);
            cy4.this.o().y(false);
            cy4.this.d = null;
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onPrepareActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            return true;
        }
    }

    public cy4(Activity activity, tm4 tm4Var, fk8 fk8Var) {
        cr3.f(activity, "activity");
        cr3.f(tm4Var, PubnativeInsightCrashModel.ERROR_ADAPTER);
        this.a = activity;
        this.b = tm4Var;
        this.c = fk8Var;
        tm4Var.C(new a());
        this.g = new b();
    }

    public static final void j(cy4 cy4Var, DialogInterface dialogInterface, int i) {
        cr3.f(cy4Var, "this$0");
        dialogInterface.dismiss();
        vu2 vu2Var = cy4Var.e;
        if (vu2Var != null) {
            vu2Var.invoke(cy4Var.b.v());
        }
        cy4Var.l();
    }

    public static final void k(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public final void h() {
        List p = p();
        fk8 fk8Var = this.c;
        if (fk8Var != null) {
            fk8.a.a(fk8Var, p, false, null, 4, null);
        }
        l();
    }

    public final void i() {
        new c.e(this.a).m(R$string.unlock_files).f(R$string.sure_unlock_files).k(R$string.confirm, new DialogInterface.OnClickListener() { // from class: o.ay4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                cy4.j(cy4.this, dialogInterface, i);
            }
        }).h(R$string.cancel_clean, new DialogInterface.OnClickListener() { // from class: o.by4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                cy4.k(dialogInterface, i);
            }
        }).p();
    }

    public final void l() {
        this.b.B(false);
        mx4 mx4Var = this.d;
        if (mx4Var != null) {
            mx4Var.d();
        }
    }

    public final l4 m() {
        return this.f;
    }

    public final Activity n() {
        return this.a;
    }

    public final tm4 o() {
        return this.b;
    }

    public final List p() {
        List<MediaFile> v = this.b.v();
        ArrayList arrayList = new ArrayList(wu0.t(v, 10));
        for (MediaFile mediaFile : v) {
            String h = mediaFile.h();
            cr3.c(h);
            arrayList.add(h);
        }
        return arrayList;
    }

    public final void q(l4 l4Var) {
        this.f = l4Var;
    }

    public final void r(vu2 vu2Var) {
        this.e = vu2Var;
    }

    public final void s(RecyclerView recyclerView, boolean z) {
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.a0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
                cr3.e(childViewHolder, "it.getChildViewHolder(it.getChildAt(pos))");
                View view = childViewHolder.itemView;
                if (view instanceof SelectItemWrapper) {
                    cr3.d(view, "null cannot be cast to non-null type com.phoenix.view.SelectItemWrapper");
                    SelectItemWrapper selectItemWrapper = (SelectItemWrapper) view;
                    if (z) {
                        selectItemWrapper.e();
                    } else {
                        selectItemWrapper.f();
                    }
                } else if ((childViewHolder instanceof MediaViewHolder) && (recyclerView.getAdapter() instanceof tm4)) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                        cr3.d(adapter2, "null cannot be cast to non-null type com.dayuwuxian.safebox.adapter.MediaListAdapter");
                        adapter.notifyItemRangeChanged(0, ((tm4) adapter2).i().size(), new Object());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void t(boolean z) {
        mx4 mx4Var = this.d;
        if (mx4Var != null) {
            mx4Var.m(R$id.action_menu_select_all, z);
        }
        mx4 mx4Var2 = this.d;
        if (mx4Var2 != null) {
            mx4Var2.m(R$id.action_menu_deselect_all, !z);
        }
    }

    public final void u() {
        boolean z;
        boolean z2;
        int w = this.b.w();
        mx4 mx4Var = this.d;
        if (mx4Var != null) {
            mx4Var.o(w, this.b.i().size());
        }
        mx4 mx4Var2 = this.d;
        boolean z3 = false;
        if (mx4Var2 != null) {
            int i = R$id.action_menu_delete;
            if (w != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            mx4Var2.k(i, z2);
        }
        mx4 mx4Var3 = this.d;
        if (mx4Var3 != null) {
            int i2 = R$id.action_menu_unlock;
            if (w != 0) {
                z = true;
            } else {
                z = false;
            }
            mx4Var3.k(i2, z);
        }
        if (w != this.b.i().size()) {
            z3 = true;
        }
        t(z3);
    }
}
