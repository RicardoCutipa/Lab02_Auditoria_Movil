package o;

import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.util.AppUtil;
import com.wandoujia.base.R$string;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class tq4 extends BaseAdapter {
    public List a;
    public int b;
    public boolean c;

    /* loaded from: classes2.dex */
    public static class a {
        public TextView a;
        public ImageView b;

        public a() {
        }
    }

    public tq4(List list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = 0;
        this.c = true;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public void a(int i) {
        this.b = i;
    }

    public void d(boolean z) {
        this.c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        a aVar;
        if (view == null) {
            aVar = new a();
            view2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.menu_item, viewGroup, false);
            aVar.b = (ImageView) view2.findViewById(R$id.iv_menu_item_icon);
            aVar.a = (TextView) view2.findViewById(R$id.tv_menu_item_title);
            view2.setTag(aVar);
        } else {
            view2 = view;
            aVar = (a) view.getTag();
        }
        uq4 uq4Var = (uq4) getItem(i);
        if (i == this.b) {
            aVar.b.setVisibility(0);
            aVar.b.setImageResource(R$drawable.ic_selected);
        } else {
            aVar.b.setVisibility(8);
        }
        if (TextUtils.equals(AppUtil.L(R$string.clean_manager_sort_last), uq4Var.c()) && !this.c) {
            aVar.b.setImageResource(R$drawable.ic_attention);
            aVar.b.setVisibility(0);
        }
        if (TextUtils.equals(AppUtil.L(R$string.clean_manager_sort_size), uq4Var.c()) && !this.c && Build.VERSION.SDK_INT >= 26) {
            aVar.b.setImageResource(R$drawable.ic_attention);
            aVar.b.setVisibility(0);
        }
        aVar.a.setText(uq4Var.c());
        return view2;
    }
}
