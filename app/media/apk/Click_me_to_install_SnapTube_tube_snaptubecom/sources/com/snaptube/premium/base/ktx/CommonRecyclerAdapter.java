package com.snaptube.premium.base.ktx;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import o.cr3;
import o.dd8;
import o.jv2;
import o.pv2;
import o.tu2;
import o.vu2;
import o.zw0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class CommonRecyclerAdapter extends RecyclerView.Adapter {
    public vu2 a;
    public vu2 b;
    public vu2 c;
    public tu2 d;
    public pv2 e;
    public vu2 f;
    public vu2 g;
    public jv2 h;

    public CommonRecyclerAdapter(vu2 vu2Var) {
        cr3.f(vu2Var, "build");
        this.f = new vu2() { // from class: com.snaptube.premium.base.ktx.CommonRecyclerAdapter$onItemViewType$1
            @NotNull
            public final Integer invoke(int i) {
                return 0;
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        };
        this.g = new vu2() { // from class: com.snaptube.premium.base.ktx.CommonRecyclerAdapter$onViewRecycle$1
            public final void invoke(@NotNull zw0 zw0Var) {
                cr3.f(zw0Var, "it");
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((zw0) obj);
                return dd8.a;
            }
        };
        vu2Var.invoke(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        tu2 tu2Var = this.d;
        if (tu2Var == null) {
            cr3.w("onCount");
            tu2Var = null;
        }
        return ((Number) tu2Var.invoke()).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return ((Number) this.f.invoke(Integer.valueOf(i))).intValue();
    }

    public final void i(pv2 pv2Var) {
        cr3.f(pv2Var, "onBind");
        this.e = pv2Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: j */
    public void onBindViewHolder(zw0 zw0Var, int i) {
        pv2 pv2Var;
        cr3.f(zw0Var, "holder");
        vu2 vu2Var = this.c;
        if (vu2Var == null) {
            cr3.w("onItem");
            vu2Var = null;
        }
        Object invoke = vu2Var.invoke(Integer.valueOf(i));
        pv2 pv2Var2 = this.e;
        if (pv2Var2 == null) {
            cr3.w("onBind");
            pv2Var = null;
        } else {
            pv2Var = pv2Var2;
        }
        zw0Var.O().i(Lifecycle.Event.ON_START);
        View view = zw0Var.itemView;
        cr3.e(view, "itemView");
        pv2Var.invoke(view, zw0Var, Integer.valueOf(i), Integer.valueOf(zw0Var.P()), invoke, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: k */
    public void onBindViewHolder(zw0 zw0Var, int i, List list) {
        pv2 pv2Var;
        cr3.f(zw0Var, "holder");
        cr3.f(list, "payloads");
        vu2 vu2Var = this.c;
        if (vu2Var == null) {
            cr3.w("onItem");
            vu2Var = null;
        }
        Object invoke = vu2Var.invoke(Integer.valueOf(i));
        pv2 pv2Var2 = this.e;
        if (pv2Var2 == null) {
            cr3.w("onBind");
            pv2Var = null;
        } else {
            pv2Var = pv2Var2;
        }
        zw0Var.O().i(Lifecycle.Event.ON_START);
        View view = zw0Var.itemView;
        cr3.e(view, "itemView");
        pv2Var.invoke(view, zw0Var, Integer.valueOf(i), Integer.valueOf(zw0Var.P()), invoke, list);
    }

    public final void l(tu2 tu2Var) {
        cr3.f(tu2Var, "onCount");
        this.d = tu2Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public zw0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate;
        zw0 zw0Var;
        cr3.f(viewGroup, "parent");
        vu2 vu2Var = this.b;
        if (vu2Var != null) {
            if (vu2Var != null) {
                inflate = (View) vu2Var.invoke(Integer.valueOf(i));
            } else {
                inflate = null;
            }
        } else if (this.a != null) {
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            vu2 vu2Var2 = this.a;
            cr3.c(vu2Var2);
            inflate = from.inflate(((Number) vu2Var2.invoke(Integer.valueOf(i))).intValue(), viewGroup, false);
        } else {
            throw new IllegalArgumentException("itemView may not be null");
        }
        if (inflate != null) {
            jv2 jv2Var = this.h;
            if (jv2Var == null || (zw0Var = (zw0) jv2Var.invoke(inflate, Integer.valueOf(i))) == null) {
                return new zw0(inflate, i);
            }
            return zw0Var;
        }
        throw new IllegalArgumentException("itemView may not be null");
    }

    public final void n(vu2 vu2Var) {
        cr3.f(vu2Var, "onItem");
        this.c = vu2Var;
    }

    public final void o(vu2 vu2Var) {
        cr3.f(vu2Var, "onLayout");
        this.a = vu2Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: p */
    public void onViewRecycled(zw0 zw0Var) {
        cr3.f(zw0Var, "holder");
        super.onViewRecycled(zw0Var);
        zw0Var.O().i(Lifecycle.Event.ON_DESTROY);
        this.g.invoke(zw0Var);
    }
}
