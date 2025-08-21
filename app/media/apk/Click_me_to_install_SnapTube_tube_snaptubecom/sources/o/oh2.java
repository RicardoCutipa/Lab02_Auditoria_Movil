package o;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.adapter.CleanViewHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* loaded from: classes2.dex */
public class oh2 extends RecyclerView.Adapter implements Comparator {
    public String c = "SORT_BY_DATE_ADDED_DESC";
    public MultiSelector b = new km7();
    public List a = new ArrayList();

    public oh2() {
        this.b.setSelectable(true);
    }

    public List getData() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void i() {
        for (int i = 0; i < getItemCount(); i++) {
            this.b.setSelected(i, getItemId(i), false);
        }
        bq0.f().a(getData(), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Comparator
    /* renamed from: j */
    public int compare(j50 j50Var, j50 j50Var2) {
        char c;
        if (j50Var == null || j50Var2 == null) {
            return 0;
        }
        String str = this.c;
        str.hashCode();
        switch (str.hashCode()) {
            case -438034406:
                if (str.equals("SORT_BY_DATE_ADDED_DESC")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -235182321:
                if (str.equals("SORT_BY_FILE_SIZE_ASC")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1299359123:
                if (str.equals("SORT_BY_FILE_SIZE_DESC")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1371340712:
                if (str.equals("SORT_BY_DATE_ADDED_ASC")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 3:
                int i = (j50Var.c() > j50Var2.c() ? 1 : (j50Var.c() == j50Var2.c() ? 0 : -1));
                if (i == 0) {
                    return 0;
                }
                if (i > 0) {
                    if (this.c.equals("SORT_BY_DATE_ADDED_ASC")) {
                        return 1;
                    }
                    return -1;
                } else if (!this.c.equals("SORT_BY_DATE_ADDED_ASC")) {
                    return 1;
                } else {
                    return -1;
                }
            case 1:
            case 2:
                if (j50Var.e() == j50Var2.e()) {
                    return 0;
                }
                if (j50Var.e() > j50Var2.e()) {
                    if (this.c.equals("SORT_BY_FILE_SIZE_ASC")) {
                        return 1;
                    }
                    return -1;
                } else if (!this.c.equals("SORT_BY_FILE_SIZE_ASC")) {
                    return 1;
                } else {
                    return -1;
                }
            default:
                return 0;
        }
    }

    public j50 k(int i) {
        List list = this.a;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return (j50) this.a.get(i);
    }

    public List l() {
        return this.b.getSelectedPositions();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(CleanViewHolder cleanViewHolder, int i) {
        cleanViewHolder.R((j50) this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public CleanViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new CleanViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_clean_file, viewGroup, false), this.b, this);
    }

    public void o(List list) {
        if (list != null && list.size() > 0) {
            this.a.clear();
            this.a.addAll(list);
            notifyDataSetChanged();
            u();
        }
    }

    public void p(List list) {
        if (list != null && list.size() > 0) {
            u();
            this.a.removeAll(list);
            notifyDataSetChanged();
        }
        i();
    }

    public void q() {
        for (int i = 0; i < getItemCount(); i++) {
            this.b.setSelected(i, getItemId(i), true);
        }
        bq0.f().a(getData(), true);
    }

    public void r(int i, boolean z) {
        if (z != this.b.isSelected(i, getItemId(i))) {
            this.b.setSelected(i, getItemId(i), z);
            bq0.f().c(k(i), z);
        }
    }

    public void s(List list, String str) {
        this.a.clear();
        this.c = str;
        if (list != null) {
            this.a.addAll(list);
        }
        Collections.sort(this.a, this);
        u();
        notifyDataSetChanged();
    }

    public void t(String str) {
        this.c = str;
        Collections.sort(this.a, this);
        u();
        notifyDataSetChanged();
    }

    public void u() {
        this.b.clearSelections();
        List g = bq0.f().g();
        for (int i = 0; i < g.size(); i++) {
            int indexOf = this.a.indexOf(g.get(i));
            if (indexOf > -1) {
                this.b.setSelected(indexOf, getItemId(indexOf), true);
            }
        }
    }
}
