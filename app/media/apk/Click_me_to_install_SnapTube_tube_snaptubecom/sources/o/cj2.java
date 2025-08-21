package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.filter.model.FilterInfo;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public class cj2 extends RecyclerView.Adapter {
    public List a;
    public View.OnClickListener b;
    public final List c = new LinkedList();
    public final List d = new LinkedList();
    public int e = -1;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ FilterInfo a;
        public final /* synthetic */ hj2 b;

        public a(FilterInfo filterInfo, hj2 hj2Var) {
            this.a = filterInfo;
            this.b = hj2Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.a.selectedItemInfo = this.b;
            if (cj2.this.b != null) {
                cj2.this.b.onClick(view);
            }
            cj2.this.notifyDataSetChanged();
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends RecyclerView.a0 {
        public View a;
        public TextView b;
        public ImageView c;

        public b(View view) {
            super(view);
            this.a = view;
            this.b = (TextView) view.findViewById(R.id.tv_text);
            this.c = (ImageView) view.findViewById(R.id.icon);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends RecyclerView.a0 {
        public View a;
        public TextView b;
        public View c;

        public c(View view) {
            super(view);
            this.a = view;
            this.b = (TextView) view.findViewById(R.id.tv_text);
            this.c = view.findViewById(R.id.divider);
        }
    }

    public cj2(List list, View.OnClickListener onClickListener) {
        this.a = list;
        this.b = onClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.e == -1) {
            k();
        }
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.d.contains(Integer.valueOf(i)) ? 1 : 0;
    }

    public final void j(b bVar, int i) {
        int intValue = ((Integer) this.c.get(i)).intValue();
        FilterInfo filterInfo = (FilterInfo) this.a.get(intValue);
        hj2 hj2Var = filterInfo.filterItemInfos.get((i - ((Integer) this.d.get(intValue)).intValue()) - 1);
        bVar.b.setText(hj2Var.b);
        Context context = bVar.b.getContext();
        if (hj2Var.b.equals(filterInfo.selectedItemInfo.b)) {
            bVar.c.setVisibility(0);
            bVar.b.setTextColor(ContextCompat.getColor(context, R.color.text_primary_color));
        } else {
            bVar.c.setVisibility(4);
            bVar.b.setTextColor(ContextCompat.getColor(context, R.color.text_secondary_color));
        }
        bVar.a.setOnClickListener(new a(filterInfo, hj2Var));
    }

    public final void k() {
        int i;
        List list = this.a;
        if (list != null && list.size() != 0) {
            int i2 = 0;
            for (FilterInfo filterInfo : this.a) {
                int size = filterInfo.filterItemInfos.size();
                if (size > 0) {
                    int i3 = 0;
                    while (true) {
                        i = size + 1;
                        if (i3 >= i) {
                            break;
                        }
                        this.c.add(Integer.valueOf(this.d.size()));
                        i3++;
                    }
                    this.d.add(Integer.valueOf(i2));
                    i2 += i;
                }
            }
            this.e = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        int i2;
        if (1 == getItemViewType(i)) {
            c cVar = (c) a0Var;
            cVar.b.setText(((FilterInfo) this.a.get(((Integer) this.c.get(i)).intValue())).name);
            View view = cVar.c;
            if (i == 0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            view.setVisibility(i2);
            return;
        }
        j((b) a0Var, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2;
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (1 == i) {
            i2 = R.layout.filter_title;
        } else {
            i2 = R.layout.filter_item;
        }
        View inflate = from.inflate(i2, viewGroup, false);
        if (1 == i) {
            return new c(inflate);
        }
        return new b(inflate);
    }
}
