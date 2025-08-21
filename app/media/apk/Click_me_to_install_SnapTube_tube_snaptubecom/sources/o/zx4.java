package o;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.mixed_list.view.ItemViewWrapper;
import com.snaptube.mixed_list.view.card.MultiSelectCardViewHolder;
import com.snaptube.premium.base.ui.R$drawable;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.view.rebacktop.ReBackUpHelper;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class zx4 implements e27, d83 {
    public hm6 A;
    public int a;
    public Fragment b;
    public yc3 c;
    public Context d;
    public TextView e;
    public int f;
    public int g;
    public gu4 h;
    public zf3 i;
    public wc3 j;
    public String k;
    public View l;
    public View m;
    public TextView n;

    /* renamed from: o  reason: collision with root package name */
    public View f693o;
    public ImageView p;
    public ImageView q;
    public int r;
    public String u;
    public ju8 v;
    public String w;
    public String x;
    public boolean s = true;
    public qr7 t = null;
    public boolean y = false;
    public final MultiSelector z = new km7();

    /* loaded from: classes3.dex */
    public class a extends RecyclerView.i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            zx4.this.H();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i, int i2) {
            zx4.this.H();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i, int i2, Object obj) {
            zx4.this.H();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            zx4.this.H();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            zx4.this.H();
        }
    }

    public zx4(Fragment fragment, String str, yc3 yc3Var, zf3 zf3Var, wc3 wc3Var, int i, int i2) {
        this.b = fragment;
        this.c = yc3Var;
        this.i = zf3Var;
        this.j = wc3Var;
        this.k = str;
        this.a = i;
        this.g = i2;
    }

    public final /* synthetic */ void A(View view) {
        j();
    }

    public final /* synthetic */ void B(View view) {
        L();
    }

    public final /* synthetic */ void C(RxBus.d dVar) {
        int i = dVar.a;
        if (i != 1134) {
            if (i != 1193) {
                if (i == 1194) {
                    this.s = false;
                    return;
                }
                return;
            }
            this.s = true;
            return;
        }
        j();
    }

    public abstract void D();

    public void E(Bundle bundle) {
        this.b.setHasOptionsMenu(false);
        this.d = this.b.getContext();
        V();
    }

    public View F(View view) {
        if (view != null) {
            this.l = view.findViewById(R$id.ll_button_container);
            TextView textView = (TextView) view.findViewById(R$id.batch_action_button);
            this.e = textView;
            textView.setText(l());
            ImageView imageView = (ImageView) view.findViewById(R$id.iv_action_icon);
            this.q = imageView;
            imageView.setImageResource(k());
            View view2 = this.l;
            if (view2 != null) {
                view2.setVisibility(8);
                O(false);
                this.l.setOnClickListener(new View.OnClickListener() { // from class: o.wx4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        zx4.this.z(view3);
                    }
                });
            }
        }
        T(view);
        View findViewById = view.findViewById(R$id.exit);
        this.m = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.xx4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                zx4.this.A(view3);
            }
        });
        this.n = (TextView) view.findViewById(R$id.tv_title);
        if (TextUtils.isEmpty(this.u)) {
            this.u = m();
        }
        this.n.setText(this.u);
        this.f693o = view.findViewById(R$id.select_all);
        this.p = (ImageView) view.findViewById(R$id.action_btn);
        this.f693o.setOnClickListener(new View.OnClickListener() { // from class: o.yx4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                zx4.this.B(view3);
            }
        });
        return view;
    }

    public RecyclerView.a0 G(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        if (i != 9 && i != 1000 && i != 1159) {
            return this.A.W1(rxFragment, viewGroup, i, gu4Var);
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.card_multi_select_video, viewGroup, false);
        MultiSelectCardViewHolder multiSelectCardViewHolder = new MultiSelectCardViewHolder(new ItemViewWrapper(viewGroup.getContext(), inflate, this.z), this.z, this, this, this.c);
        multiSelectCardViewHolder.s(i, inflate);
        return multiSelectCardViewHolder;
    }

    public final void H() {
        Y();
        p();
    }

    public void I() {
        qr7 qr7Var = this.t;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.t.unsubscribe();
        }
    }

    public void J(View view, boolean z) {
        if (z) {
            ju8 ju8Var = this.v;
            if (ju8Var == null) {
                this.v = yd7.b(view, R$layout.view_multiselect_video_loading);
                return;
            } else {
                ju8Var.a();
                return;
            }
        }
        yd7.a(this.v);
    }

    public void K() {
        this.i.h("/list/multi_select", new ReportPropertyBuilder().setProperty("trigger_pos", v()));
    }

    public void L() {
        if (!h(o())) {
            jw5.b("click_playlist_detail_all_select");
            i(this.f);
            return;
        }
        jw5.b("click_playlist_detail_cancel_all_select");
        X();
    }

    public final void M() {
        boolean z;
        int o2 = o();
        if (this.e != null) {
            if (o2 != 0) {
                z = true;
            } else {
                z = false;
            }
            O(z);
            TextView textView = this.e;
            textView.setText(textView.getResources().getString(t(), Integer.valueOf(o2)));
        }
    }

    public void N(gu4 gu4Var) {
        this.h = gu4Var;
        gu4Var.registerAdapterDataObserver(new a());
    }

    public final void O(boolean z) {
        if (z && this.l.getVisibility() != 0) {
            this.l.setVisibility(0);
        }
        this.l.setEnabled(z);
        this.e.setEnabled(z);
        this.q.setEnabled(z);
    }

    public void P(String str) {
        this.u = str;
    }

    public abstract void Q(String str);

    public void R(String str) {
        this.x = str;
    }

    public void S(String str) {
        this.w = str;
    }

    public void T(View view) {
        ReBackUpHelper.a(view.findViewById(16908298), view.findViewById(R$id.bt_reback_top), null, this.b);
    }

    public void U(hm6 hm6Var) {
        this.A = hm6Var;
    }

    public final void V() {
        this.t = RxBus.d().c(1194, 1193, 1134).r0(new w3() { // from class: o.vx4
            @Override // o.w3
            public final void call(Object obj) {
                zx4.this.C((RxBus.d) obj);
            }
        });
    }

    public abstract void W();

    public final void X() {
        this.z.clearSelections();
        this.h.notifyDataSetChanged();
        p();
        M();
    }

    public final void Y() {
        int itemCount = this.h.getItemCount();
        int i = this.g;
        if (i <= 0) {
            this.f = itemCount;
        } else {
            this.f = Math.max(i, itemCount);
        }
    }

    @Override // o.e27
    public void a(int i, int i2) {
        M();
    }

    public void g() {
        gu4 gu4Var = this.h;
        if (gu4Var != null && gu4Var.getItemCount() > 0) {
            Y();
            int min = Math.min(this.f, this.a);
            this.z.setSelectable(true);
            q();
            i(min);
            this.y = true;
        }
    }

    public final boolean h(int i) {
        if (i < this.r && i < this.a) {
            return false;
        }
        return true;
    }

    public final void i(int i) {
        int min = Math.min(i, this.f);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f; i4++) {
            if (!y(this.h.s(i4))) {
                i3++;
            } else {
                this.z.setSelected(i4, -1L, true);
                i2++;
                if (i2 >= min) {
                    break;
                }
            }
        }
        this.r = this.f - i3;
        this.h.notifyDataSetChanged();
        p();
        M();
    }

    public void j() {
        jw5.b("click_playlist_detail_close");
    }

    public abstract int k();

    public abstract String l();

    public abstract String m();

    public int n() {
        return this.a;
    }

    public int o() {
        return this.z.getSelectedPositions().size();
    }

    @Override // o.d83
    public void p() {
        View view = this.f693o;
        if (view != null) {
            view.setVisibility(0);
            int o2 = o();
            if (h(o2)) {
                this.p.setImageResource(R$drawable.ic_check);
            } else if (o2 == 0) {
                this.p.setImageResource(R$drawable.ic_check_unselected);
            } else {
                this.p.setImageResource(R$drawable.ic_check_selected);
            }
        }
    }

    @Override // o.d83
    public void q() {
        p();
    }

    public int r(int i, Card card) {
        return card.cardId.intValue();
    }

    public int s() {
        return R$layout.fragment_multi_select_list;
    }

    public abstract int t();

    public List u() {
        List<Integer> selectedPositions = this.z.getSelectedPositions();
        int size = selectedPositions.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            Card s = this.h.s(selectedPositions.get(i).intValue());
            if (s != null) {
                arrayList.add(s);
            }
        }
        return arrayList;
    }

    public abstract String v();

    public boolean w(String str) {
        return !TextUtils.isEmpty(dq3.c(dq3.b(str)));
    }

    public boolean x() {
        return this.y;
    }

    public boolean y(Card card) {
        return this.c.D0(card);
    }

    public final /* synthetic */ void z(View view) {
        D();
    }
}
