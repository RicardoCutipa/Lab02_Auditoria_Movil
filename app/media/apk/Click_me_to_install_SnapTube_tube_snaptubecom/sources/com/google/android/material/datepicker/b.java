package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
import o.gg0;
import o.hg0;
import o.xh8;
/* loaded from: classes2.dex */
public class b extends BaseAdapter {
    public static final int f = xh8.q().getMaximum(4);
    public final Month a;
    public final DateSelector b;
    public Collection c;
    public hg0 d;
    public final CalendarConstraints e;

    public b(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints) {
        this.a = month;
        this.b = dateSelector;
        this.e = calendarConstraints;
        this.c = dateSelector.n0();
    }

    public int a(int i) {
        return d() + (i - 1);
    }

    public int d() {
        return this.a.f();
    }

    @Override // android.widget.Adapter
    /* renamed from: e */
    public Long getItem(int i) {
        if (i >= this.a.f() && i <= k()) {
            return Long.valueOf(this.a.h(l(i)));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    @Override // android.widget.Adapter
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            r0 = 1
            android.content.Context r1 = r8.getContext()
            r5.g(r1)
            r1 = r7
            android.widget.TextView r1 = (android.widget.TextView) r1
            r2 = 0
            if (r7 != 0) goto L1f
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r1 = com.google.android.material.R$layout.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r1, r8, r2)
            r1 = r7
            android.widget.TextView r1 = (android.widget.TextView) r1
        L1f:
            int r7 = r5.d()
            int r7 = r6 - r7
            if (r7 < 0) goto L75
            com.google.android.material.datepicker.Month r8 = r5.a
            int r3 = r8.e
            if (r7 < r3) goto L2e
            goto L75
        L2e:
            int r7 = r7 + r0
            r1.setTag(r8)
            android.content.res.Resources r8 = r1.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r2] = r3
            java.lang.String r3 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r3, r4)
            r1.setText(r8)
            com.google.android.material.datepicker.Month r8 = r5.a
            long r7 = r8.h(r7)
            com.google.android.material.datepicker.Month r3 = r5.a
            int r3 = r3.c
            com.google.android.material.datepicker.Month r4 = com.google.android.material.datepicker.Month.d()
            int r4 = r4.c
            if (r3 != r4) goto L67
            java.lang.String r7 = o.od1.g(r7)
            r1.setContentDescription(r7)
            goto L6e
        L67:
            java.lang.String r7 = o.od1.l(r7)
            r1.setContentDescription(r7)
        L6e:
            r1.setVisibility(r2)
            r1.setEnabled(r0)
            goto L7d
        L75:
            r7 = 8
            r1.setVisibility(r7)
            r1.setEnabled(r2)
        L7d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L84
            return r1
        L84:
            long r6 = r6.longValue()
            r5.m(r1, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.b.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    public final void g(Context context) {
        if (this.d == null) {
            this.d = new hg0(context);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.e + d();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.a.d;
    }

    public boolean h(int i) {
        if (i % this.a.d == 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public boolean i(int i) {
        if ((i + 1) % this.a.d == 0) {
            return true;
        }
        return false;
    }

    public final boolean j(long j) {
        Iterator it2 = this.b.n0().iterator();
        while (it2.hasNext()) {
            if (xh8.a(j) == xh8.a(((Long) it2.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    public int k() {
        return (this.a.f() + this.a.e) - 1;
    }

    public int l(int i) {
        return (i - this.a.f()) + 1;
    }

    public final void m(TextView textView, long j) {
        gg0 gg0Var;
        if (textView == null) {
            return;
        }
        if (this.e.f().w(j)) {
            textView.setEnabled(true);
            if (j(j)) {
                gg0Var = this.d.b;
            } else if (xh8.o().getTimeInMillis() == j) {
                gg0Var = this.d.c;
            } else {
                gg0Var = this.d.a;
            }
        } else {
            textView.setEnabled(false);
            gg0Var = this.d.g;
        }
        gg0Var.d(textView);
    }

    public final void n(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.c(j).equals(this.a)) {
            m((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().a(this.a.i(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    public void o(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l : this.c) {
            n(materialCalendarGridView, l.longValue());
        }
        DateSelector dateSelector = this.b;
        if (dateSelector != null) {
            for (Long l2 : dateSelector.n0()) {
                n(materialCalendarGridView, l2.longValue());
            }
            this.c = this.b.n0();
        }
    }

    public boolean p(int i) {
        if (i >= d() && i <= k()) {
            return true;
        }
        return false;
    }
}
