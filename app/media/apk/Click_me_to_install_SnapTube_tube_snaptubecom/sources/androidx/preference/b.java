package androidx.preference;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.preference.Preference;
import androidx.preference.c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.List;
import o.r26;
/* loaded from: classes.dex */
public class b extends RecyclerView.Adapter implements Preference.b {
    public PreferenceGroup a;
    public List b;
    public List c;
    public List d;
    public c e;
    public Handler f;
    public androidx.preference.a g;
    public Runnable h;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.o();
        }
    }

    /* renamed from: androidx.preference.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0035b extends g.b {
        public final /* synthetic */ List a;
        public final /* synthetic */ List b;
        public final /* synthetic */ c.d c;

        public C0035b(List list, List list2, c.d dVar) {
            this.a = list;
            this.b = list2;
            this.c = dVar;
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areContentsTheSame(int i, int i2) {
            return this.c.a((Preference) this.a.get(i), (Preference) this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areItemsTheSame(int i, int i2) {
            return this.c.b((Preference) this.a.get(i), (Preference) this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getOldListSize() {
            return this.a.size();
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public int a;
        public int b;
        public String c;

        public c() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.a != cVar.a || this.b != cVar.b || !TextUtils.equals(this.c, cVar.c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((((527 + this.a) * 31) + this.b) * 31) + this.c.hashCode();
        }

        public c(c cVar) {
            this.a = cVar.a;
            this.b = cVar.b;
            this.c = cVar.c;
        }
    }

    public b(PreferenceGroup preferenceGroup) {
        this(preferenceGroup, new Handler());
    }

    @Override // androidx.preference.Preference.b
    public void c(Preference preference) {
        if (!this.c.contains(preference) || this.g.d(preference)) {
            return;
        }
        if (preference.I()) {
            int i = -1;
            for (Preference preference2 : this.c) {
                if (preference.equals(preference2)) {
                    break;
                } else if (preference2.I()) {
                    i++;
                }
            }
            int i2 = i + 1;
            this.b.add(i2, preference);
            notifyItemInserted(i2);
            return;
        }
        int size = this.b.size();
        int i3 = 0;
        while (i3 < size && !preference.equals(this.b.get(i3))) {
            if (i3 == size - 1) {
                return;
            }
            i3++;
        }
        this.b.remove(i3);
        notifyItemRemoved(i3);
    }

    @Override // androidx.preference.Preference.b
    public void e(Preference preference) {
        int indexOf = this.b.indexOf(preference);
        if (indexOf != -1) {
            notifyItemChanged(indexOf, preference);
        }
    }

    @Override // androidx.preference.Preference.b
    public void f(Preference preference) {
        this.f.removeCallbacks(this.h);
        this.f.post(this.h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (!hasStableIds()) {
            return -1L;
        }
        return l(i).n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        c j = j(l(i), this.e);
        this.e = j;
        int indexOf = this.d.indexOf(j);
        if (indexOf != -1) {
            return indexOf;
        }
        int size = this.d.size();
        this.d.add(new c(this.e));
        return size;
    }

    public final void i(Preference preference) {
        c j = j(preference, null);
        if (!this.d.contains(j)) {
            this.d.add(j);
        }
    }

    public final c j(Preference preference, c cVar) {
        if (cVar == null) {
            cVar = new c();
        }
        cVar.c = preference.getClass().getName();
        cVar.a = preference.q();
        cVar.b = preference.D();
        return cVar;
    }

    public final void k(List list, PreferenceGroup preferenceGroup) {
        preferenceGroup.Q0();
        int J0 = preferenceGroup.J0();
        for (int i = 0; i < J0; i++) {
            Preference I0 = preferenceGroup.I0(i);
            list.add(I0);
            i(I0);
            if (I0 instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) I0;
                if (preferenceGroup2.K0()) {
                    k(list, preferenceGroup2);
                }
            }
            I0.q0(this);
        }
    }

    public Preference l(int i) {
        if (i >= 0 && i < getItemCount()) {
            return (Preference) this.b.get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(r26 r26Var, int i) {
        l(i).P(r26Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public r26 onCreateViewHolder(ViewGroup viewGroup, int i) {
        c cVar = (c) this.d.get(i);
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        TypedArray obtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, R$styleable.BackgroundStyle);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.BackgroundStyle_android_selectableItemBackground);
        if (drawable == null) {
            drawable = ContextCompat.getDrawable(viewGroup.getContext(), 17301602);
        }
        obtainStyledAttributes.recycle();
        View inflate = from.inflate(cVar.a, viewGroup, false);
        if (inflate.getBackground() == null) {
            ViewCompat.setBackground(inflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(16908312);
        if (viewGroup2 != null) {
            int i2 = cVar.b;
            if (i2 != 0) {
                from.inflate(i2, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new r26(inflate);
    }

    public void o() {
        for (Preference preference : this.c) {
            preference.q0(null);
        }
        ArrayList<Preference> arrayList = new ArrayList(this.c.size());
        k(arrayList, this.a);
        List c2 = this.g.c(this.a);
        List list = this.b;
        this.b = c2;
        this.c = arrayList;
        androidx.preference.c y = this.a.y();
        if (y != null && y.g() != null) {
            g.b(new C0035b(list, c2, y.g())).c(this);
        } else {
            notifyDataSetChanged();
        }
        for (Preference preference2 : arrayList) {
            preference2.c();
        }
    }

    public b(PreferenceGroup preferenceGroup, Handler handler) {
        this.e = new c();
        this.h = new a();
        this.a = preferenceGroup;
        this.f = handler;
        this.g = new androidx.preference.a(preferenceGroup, this);
        this.a.q0(this);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        PreferenceGroup preferenceGroup2 = this.a;
        if (preferenceGroup2 instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup2).R0());
        } else {
            setHasStableIds(true);
        }
        o();
    }
}
