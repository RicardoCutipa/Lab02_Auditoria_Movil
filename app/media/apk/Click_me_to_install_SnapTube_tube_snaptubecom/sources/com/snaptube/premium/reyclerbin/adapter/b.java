package com.snaptube.premium.reyclerbin.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.phoenix.view.SelectItemWrapper;
import com.snaptube.premium.R;
import com.snaptube.premium.reyclerbin.adapter.a;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o.cr3;
import o.ek1;
import o.km7;
import o.rd1;
import o.vu0;
import o.wu0;
/* loaded from: classes4.dex */
public final class b extends RecyclerView.Adapter {
    public List a;
    public boolean b;
    public final km7 c = new km7();
    public final List d = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        a aVar;
        List list = this.a;
        if (list != null && (aVar = (a) list.get(i)) != null) {
            return aVar.a();
        }
        return 1;
    }

    public final void i(boolean z) {
        this.c.clearSelections();
        this.b = z;
        notifyDataSetChanged();
    }

    public final void j() {
        this.c.clearSelections();
    }

    public final String k(long j) {
        return rd1.a(new Date(j));
    }

    public final void l(List list) {
        cr3.f(list, "deleteRecords");
        for (Number number : m(list)) {
            this.c.a(number.intValue(), 0L);
        }
        this.d.removeAll(list);
    }

    public final List m(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ek1 ek1Var = (ek1) it2.next();
            List list2 = this.a;
            int i = -1;
            if (list2 != null) {
                Iterator it3 = list2.iterator();
                int i2 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    a aVar = (a) it3.next();
                    if ((aVar instanceof a.b) && ((a.b) aVar).b().j() == ek1Var.j()) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (i >= 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0014 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List n() {
        /*
            r8 = this;
            o.km7 r0 = r8.c
            java.util.List r0 = r0.getSelectedPositions()
            java.lang.String r1 = "ms.selectedPositions"
            o.cr3.e(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L88
            java.lang.Object r2 = r0.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r3 = "it"
            o.cr3.e(r2, r3)
            int r3 = r2.intValue()
            r4 = 0
            r5 = 0
            if (r3 < 0) goto L4f
            int r3 = r2.intValue()
            java.util.List r6 = r8.a
            if (r6 == 0) goto L3a
            int r6 = r6.size()
            goto L3b
        L3a:
            r6 = 0
        L3b:
            if (r3 < r6) goto L3e
            goto L4f
        L3e:
            java.util.List r3 = r8.a
            if (r3 == 0) goto L4d
            int r2 = r2.intValue()
            java.lang.Object r2 = r3.get(r2)
            com.snaptube.premium.reyclerbin.adapter.a r2 = (com.snaptube.premium.reyclerbin.adapter.a) r2
            goto L7b
        L4d:
            r2 = r5
            goto L7b
        L4f:
            java.lang.Throwable r3 = new java.lang.Throwable
            java.util.List r6 = r8.a
            if (r6 == 0) goto L59
            int r4 = r6.size()
        L59:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "IndexOutOfBoundException, index="
            r6.append(r7)
            r6.append(r2)
            java.lang.String r2 = ", data size="
            r6.append(r2)
            r6.append(r4)
            java.lang.String r2 = r6.toString()
            r3.<init>(r2)
            java.lang.String r2 = "IndexOutOfBundException"
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r2, r3)
            goto L4d
        L7b:
            boolean r3 = r2 instanceof com.snaptube.premium.reyclerbin.adapter.a.b
            if (r3 == 0) goto L82
            r5 = r2
            com.snaptube.premium.reyclerbin.adapter.a$b r5 = (com.snaptube.premium.reyclerbin.adapter.a.b) r5
        L82:
            if (r5 == 0) goto L14
            r1.add(r5)
            goto L14
        L88:
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = o.wu0.t(r1, r2)
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L97:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lab
            java.lang.Object r2 = r1.next()
            com.snaptube.premium.reyclerbin.adapter.a$b r2 = (com.snaptube.premium.reyclerbin.adapter.a.b) r2
            o.ek1 r2 = r2.b()
            r0.add(r2)
            goto L97
        Lab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.reyclerbin.adapter.b.n():java.util.List");
    }

    public final String o(ek1 ek1Var) {
        String k = k(ek1Var.d());
        cr3.e(k, "computeDay(it.deleteTime)");
        return k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        Object obj;
        Object obj2;
        cr3.f(a0Var, "holder");
        a.c cVar = null;
        a.b bVar = null;
        if (a0Var instanceof RecordViewHolder) {
            RecordViewHolder recordViewHolder = (RecordViewHolder) a0Var;
            List list = this.a;
            if (list != null) {
                obj2 = (a) list.get(i);
            } else {
                obj2 = null;
            }
            if (obj2 instanceof a.b) {
                bVar = (a.b) obj2;
            }
            recordViewHolder.R(bVar);
        } else if (a0Var instanceof c) {
            c cVar2 = (c) a0Var;
            List list2 = this.a;
            if (list2 != null) {
                obj = (a) list2.get(i);
            } else {
                obj = null;
            }
            if (obj instanceof a.c) {
                cVar = (a.c) obj;
            }
            cVar2.O(cVar);
            w(cVar2);
        } else {
            throw new IllegalArgumentException("Unknown viewHolder: " + a0Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        if (i == 1) {
            SelectItemWrapper selectItemWrapper = new SelectItemWrapper(viewGroup.getContext(), LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_recycler_bin, viewGroup, false), this.c, true);
            selectItemWrapper.setSelectViewRes(R.drawable.ic_check_selector);
            return new RecordViewHolder(selectItemWrapper, this.c);
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_reycler_bin_title, viewGroup, false);
        cr3.e(inflate, "itemView");
        return new c(inflate);
    }

    public final boolean p(a aVar) {
        return aVar instanceof a.b;
    }

    public final int q() {
        List list = this.a;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof a.b) {
                    arrayList.add(obj);
                }
            }
            return arrayList.size();
        }
        return 0;
    }

    public final void r() {
        int i;
        List list = this.a;
        int i2 = 0;
        if (list != null) {
            i = list.size();
        } else {
            i = 0;
        }
        ArrayList arrayList = new ArrayList(i);
        List list2 = this.a;
        if (list2 != null) {
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    vu0.s();
                }
                if (p((a) obj)) {
                    arrayList.add(Integer.valueOf(i2));
                }
                i2 = i3;
            }
        }
        this.c.b(arrayList);
        km7.c c = this.c.c();
        if (c != null) {
            c.a();
        }
    }

    public final int s() {
        return this.c.getSelectedPositions().size();
    }

    public final void t(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String o2 = o((ek1) obj);
                Object obj2 = linkedHashMap.get(o2);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(o2, obj2);
                }
                ((List) obj2).add(obj);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add(new a.c((String) entry.getKey(), 0, 2, null));
                Iterable<ek1> iterable = (Iterable) entry.getValue();
                ArrayList arrayList2 = new ArrayList(wu0.t(iterable, 10));
                for (ek1 ek1Var : iterable) {
                    arrayList2.add(new a.b(ek1Var, 0, 2, null));
                }
                arrayList.addAll(arrayList2);
            }
        }
        this.a = arrayList;
        if (!this.b && (!this.d.isEmpty())) {
            for (Number number : m(this.d)) {
                this.c.setSelected(number.intValue(), 0L, true);
            }
        }
        notifyDataSetChanged();
    }

    public final void u(km7.c cVar) {
        cr3.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.c.d(cVar);
    }

    public final void v(boolean z) {
        this.c.setSelectable(z);
    }

    public final void w(c cVar) {
        int i;
        View view = cVar.getView();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i2 = 0;
        if (layoutParams != null) {
            if (this.b) {
                i = 0;
            } else {
                i = -2;
            }
            layoutParams.height = i;
        }
        if (!(!this.b)) {
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    public final void x() {
        if (this.b) {
            return;
        }
        this.d.clear();
        this.d.addAll(n());
    }
}
