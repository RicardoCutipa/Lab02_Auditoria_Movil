package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.h;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class a implements g {
    public Context a;
    public Context b;
    public MenuBuilder c;
    public LayoutInflater d;
    public LayoutInflater e;
    public g.a f;
    public int g;
    public int h;
    public h i;
    public int j;

    public a(Context context, int i, int i2) {
        this.a = context;
        this.d = LayoutInflater.from(context);
        this.g = i;
        this.h = i2;
    }

    @Override // androidx.appcompat.view.menu.g
    public void b(MenuBuilder menuBuilder, boolean z) {
        g.a aVar = this.f;
        if (aVar != null) {
            aVar.b(menuBuilder, z);
        }
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean c(MenuBuilder menuBuilder, e eVar) {
        return false;
    }

    public void d(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.i).addView(view, i);
    }

    @Override // androidx.appcompat.view.menu.g
    public void e(g.a aVar) {
        this.f = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.MenuBuilder] */
    @Override // androidx.appcompat.view.menu.g
    public boolean g(j jVar) {
        g.a aVar = this.f;
        j jVar2 = jVar;
        if (aVar != null) {
            if (jVar == null) {
                jVar2 = this.c;
            }
            return aVar.c(jVar2);
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.g
    public int getId() {
        return this.j;
    }

    @Override // androidx.appcompat.view.menu.g
    public void i(boolean z) {
        e eVar;
        ViewGroup viewGroup = (ViewGroup) this.i;
        if (viewGroup == null) {
            return;
        }
        MenuBuilder menuBuilder = this.c;
        int i = 0;
        if (menuBuilder != null) {
            menuBuilder.t();
            ArrayList G = this.c.G();
            int size = G.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                e eVar2 = (e) G.get(i3);
                if (t(i2, eVar2)) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt instanceof h.a) {
                        eVar = ((h.a) childAt).getItemData();
                    } else {
                        eVar = null;
                    }
                    View q = q(eVar2, childAt, viewGroup);
                    if (eVar2 != eVar) {
                        q.setPressed(false);
                        q.jumpDrawablesToCurrentState();
                    }
                    if (q != childAt) {
                        d(q, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!o(viewGroup, i)) {
                i++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean k(MenuBuilder menuBuilder, e eVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.g
    public void l(Context context, MenuBuilder menuBuilder) {
        this.b = context;
        this.e = LayoutInflater.from(context);
        this.c = menuBuilder;
    }

    public abstract void m(e eVar, h.a aVar);

    public h.a n(ViewGroup viewGroup) {
        return (h.a) this.d.inflate(this.h, viewGroup, false);
    }

    public boolean o(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    public g.a p() {
        return this.f;
    }

    public View q(e eVar, View view, ViewGroup viewGroup) {
        h.a n;
        if (view instanceof h.a) {
            n = (h.a) view;
        } else {
            n = n(viewGroup);
        }
        m(eVar, n);
        return (View) n;
    }

    public h r(ViewGroup viewGroup) {
        if (this.i == null) {
            h hVar = (h) this.d.inflate(this.g, viewGroup, false);
            this.i = hVar;
            hVar.b(this.c);
            i(true);
        }
        return this.i;
    }

    public void s(int i) {
        this.j = i;
    }

    public abstract boolean t(int i, e eVar);
}
