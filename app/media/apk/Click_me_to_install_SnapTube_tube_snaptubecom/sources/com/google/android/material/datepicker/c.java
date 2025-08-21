package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.datepicker.MaterialCalendar;
/* loaded from: classes2.dex */
public class c extends RecyclerView.Adapter {
    public final Context a;
    public final CalendarConstraints b;
    public final DateSelector c;
    public final MaterialCalendar.k d;
    public final int e;

    /* loaded from: classes2.dex */
    public class a implements AdapterView.OnItemClickListener {
        public final /* synthetic */ MaterialCalendarGridView a;

        public a(MaterialCalendarGridView materialCalendarGridView) {
            this.a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (this.a.getAdapter2().p(i)) {
                c.this.d.a(this.a.getAdapter2().getItem(i).longValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends RecyclerView.a0 {
        public final TextView a;
        public final MaterialCalendarGridView b;

        public b(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R$id.month_title);
            this.a = textView;
            ViewCompat.setAccessibilityHeading(textView, true);
            this.b = (MaterialCalendarGridView) linearLayout.findViewById(R$id.month_grid);
            if (!z) {
                textView.setVisibility(8);
            }
        }
    }

    public c(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, MaterialCalendar.k kVar) {
        int i;
        Month n = calendarConstraints.n();
        Month h = calendarConstraints.h();
        Month j = calendarConstraints.j();
        if (n.compareTo(j) <= 0) {
            if (j.compareTo(h) <= 0) {
                int P2 = com.google.android.material.datepicker.b.f * MaterialCalendar.P2(context);
                if (MaterialDatePicker.P2(context)) {
                    i = MaterialCalendar.P2(context);
                } else {
                    i = 0;
                }
                this.a = context;
                this.e = P2 + i;
                this.b = calendarConstraints;
                this.c = dateSelector;
                this.d = kVar;
                setHasStableIds(true);
                return;
            }
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return this.b.n().p(i).n();
    }

    public Month j(int i) {
        return this.b.n().p(i);
    }

    public CharSequence k(int i) {
        return j(i).j(this.a);
    }

    public int l(Month month) {
        return this.b.n().q(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(b bVar, int i) {
        Month p = this.b.n().p(i);
        bVar.a.setText(p.j(bVar.itemView.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.b.findViewById(R$id.month_grid);
        if (materialCalendarGridView.getAdapter2() != null && p.equals(materialCalendarGridView.getAdapter2().a)) {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().o(materialCalendarGridView);
        } else {
            com.google.android.material.datepicker.b bVar2 = new com.google.android.material.datepicker.b(p, this.c, this.b);
            materialCalendarGridView.setNumColumns(p.d);
            materialCalendarGridView.setAdapter((ListAdapter) bVar2);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (MaterialDatePicker.P2(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.m(-1, this.e));
            return new b(linearLayout, true);
        }
        return new b(linearLayout, false);
    }
}
