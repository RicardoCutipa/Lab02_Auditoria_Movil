package o;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.zhihu.matisse.R$plurals;
import com.zhihu.matisse.R$string;
import com.zhihu.matisse.internal.entity.IncapableCause;
import com.zhihu.matisse.internal.entity.Item;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes5.dex */
public class a27 {
    public final Context a;
    public Set b;
    public int c = 0;
    public c27 d;

    public a27(Context context) {
        this.a = context;
    }

    public boolean a(Item item) {
        if (!r(item)) {
            boolean add = this.b.add(item);
            if (add) {
                int i = this.c;
                if (i == 0) {
                    if (item.d()) {
                        this.c = 1;
                    } else if (item.e()) {
                        this.c = 2;
                    }
                } else if (i == 1) {
                    if (item.e()) {
                        this.c = 3;
                    }
                } else if (i == 2 && item.d()) {
                    this.c = 3;
                }
            }
            return add;
        }
        throw new IllegalArgumentException("Can't select images and videos at the same time.");
    }

    public List b() {
        return new ArrayList(this.b);
    }

    public List c() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.b) {
            arrayList.add(nn5.b(this.a, item.a()));
        }
        return arrayList;
    }

    public List d() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.b) {
            arrayList.add(item.a());
        }
        return arrayList;
    }

    public int e(Item item) {
        int indexOf = new ArrayList(this.b).indexOf(item);
        if (indexOf == -1) {
            return Integer.MIN_VALUE;
        }
        return indexOf + 1;
    }

    public int f() {
        return this.b.size();
    }

    public final int g() {
        c27 c27Var = this.d;
        if (c27Var == null) {
            c27Var = c27.b();
        }
        int i = c27Var.g;
        if (i > 0) {
            return i;
        }
        int i2 = this.c;
        if (i2 == 1) {
            return c27Var.h;
        }
        if (i2 == 2) {
            return c27Var.i;
        }
        return i;
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.b));
        bundle.putInt("state_collection_type", this.c);
        return bundle;
    }

    public int i(String str) {
        int i = 0;
        for (Item item : this.b) {
            if (TextUtils.equals(item.i, str)) {
                i++;
            }
        }
        return i;
    }

    public IncapableCause j(Item item) {
        if (l()) {
            int g = g();
            return new IncapableCause(this.a.getResources().getQuantityString(R$plurals.error_over_count, g, Integer.valueOf(g)));
        } else if (r(item)) {
            return new IncapableCause(this.a.getString(R$string.error_type_conflict));
        } else {
            return yp5.e(this.a, item);
        }
    }

    public boolean k(Item item) {
        return this.b.contains(item);
    }

    public boolean l() {
        if (this.b.size() == g()) {
            return true;
        }
        return false;
    }

    public void m(Bundle bundle) {
        LinkedHashSet linkedHashSet;
        if (bundle == null) {
            this.b = new LinkedHashSet();
            return;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("state_selection");
        if (parcelableArrayList != null) {
            linkedHashSet = new LinkedHashSet(parcelableArrayList);
        } else {
            linkedHashSet = new LinkedHashSet();
        }
        this.b = linkedHashSet;
        this.c = bundle.getInt("state_collection_type", 0);
    }

    public void n(Bundle bundle) {
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.b));
        bundle.putInt("state_collection_type", this.c);
    }

    public void o(ArrayList arrayList, int i) {
        if (arrayList.size() == 0) {
            this.c = 0;
        } else {
            this.c = i;
        }
        this.b.clear();
        this.b.addAll(arrayList);
    }

    public final void p() {
        boolean z = false;
        boolean z2 = false;
        for (Item item : this.b) {
            if (item.d() && !z) {
                z = true;
            }
            if (item.e() && !z2) {
                z2 = true;
            }
        }
        if (z && z2) {
            this.c = 3;
        } else if (z) {
            this.c = 1;
        } else if (z2) {
            this.c = 2;
        }
    }

    public boolean q(Item item) {
        boolean remove = this.b.remove(item);
        if (remove) {
            if (this.b.size() == 0) {
                this.c = 0;
            } else if (this.c == 3) {
                p();
            }
        }
        return remove;
    }

    public boolean r(Item item) {
        int i;
        int i2;
        if (c27.b().b) {
            if (item.d() && ((i2 = this.c) == 2 || i2 == 3)) {
                return true;
            }
            if (item.e() && ((i = this.c) == 1 || i == 3)) {
                return true;
            }
        }
        return false;
    }
}
