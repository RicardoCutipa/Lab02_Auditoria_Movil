package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Locale;
import o.gg0;
import o.hg0;
import o.xh8;
/* loaded from: classes2.dex */
public class d extends RecyclerView.Adapter {
    public final MaterialCalendar a;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.a.T2(d.this.a.L2().e(Month.b(this.a, d.this.a.N2().b)));
            d.this.a.U2(MaterialCalendar.CalendarSelector.DAY);
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends RecyclerView.a0 {
        public final TextView a;

        public b(TextView textView) {
            super(textView);
            this.a = textView;
        }
    }

    public d(MaterialCalendar materialCalendar) {
        this.a = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.L2().p();
    }

    public final View.OnClickListener j(int i) {
        return new a(i);
    }

    public int k(int i) {
        return i - this.a.L2().n().c;
    }

    public int l(int i) {
        return this.a.L2().n().c + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(b bVar, int i) {
        gg0 gg0Var;
        int l = l(i);
        String string = bVar.a.getContext().getString(R$string.mtrl_picker_navigate_to_year_description);
        bVar.a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(l)));
        bVar.a.setContentDescription(String.format(string, Integer.valueOf(l)));
        hg0 M2 = this.a.M2();
        Calendar o2 = xh8.o();
        if (o2.get(1) == l) {
            gg0Var = M2.f;
        } else {
            gg0Var = M2.d;
        }
        for (Long l2 : this.a.O2().n0()) {
            o2.setTimeInMillis(l2.longValue());
            if (o2.get(1) == l) {
                gg0Var = M2.e;
            }
        }
        gg0Var.d(bVar.a);
        bVar.a.setOnClickListener(j(l));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }
}
