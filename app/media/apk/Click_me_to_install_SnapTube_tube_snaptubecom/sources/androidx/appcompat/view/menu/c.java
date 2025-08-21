package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.h;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class c extends BaseAdapter {
    public MenuBuilder a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public c(MenuBuilder menuBuilder, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = menuBuilder;
        this.f = i;
        a();
    }

    public void a() {
        e x = this.a.x();
        if (x != null) {
            ArrayList B = this.a.B();
            int size = B.size();
            for (int i = 0; i < size; i++) {
                if (((e) B.get(i)) == x) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    public MenuBuilder d() {
        return this.a;
    }

    @Override // android.widget.Adapter
    /* renamed from: e */
    public e getItem(int i) {
        ArrayList G;
        if (this.d) {
            G = this.a.B();
        } else {
            G = this.a.G();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (e) G.get(i);
    }

    public void f(boolean z) {
        this.c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList G;
        if (this.d) {
            G = this.a.B();
        } else {
            G = this.a.G();
        }
        if (this.b < 0) {
            return G.size();
        }
        return G.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        boolean z;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i3 = i - 1;
        if (i3 >= 0) {
            i2 = getItem(i3).getGroupId();
        } else {
            i2 = groupId;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.H() && groupId != i2) {
            z = true;
        } else {
            z = false;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        h.a aVar = (h.a) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
