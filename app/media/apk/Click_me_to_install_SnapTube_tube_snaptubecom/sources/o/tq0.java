package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.snaptube.premium.view.PointImageView;
import com.snaptube.ui.library.R$color;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class tq0 extends BaseAdapter {
    public List a;

    /* loaded from: classes2.dex */
    public static class a {
        public TextView a;
        public PointImageView b;

        public a() {
        }
    }

    public tq0(List list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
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
            view2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.menu_clean_home_item, viewGroup, false);
            aVar.b = (PointImageView) view2.findViewById(R$id.iv_item_menu_clean_home_icon);
            aVar.a = (TextView) view2.findViewById(R$id.tv_item_menu_clean_home_title);
            view2.setTag(aVar);
        } else {
            view2 = view;
            aVar = (a) view.getTag();
        }
        lq4 lq4Var = (lq4) getItem(i);
        aVar.a.setText(lq4Var.e());
        ik3.b(aVar.b, lq4Var.b(), R$color.content_main);
        aVar.b.setHaveMessage(lq4Var.d());
        return view2;
    }
}
