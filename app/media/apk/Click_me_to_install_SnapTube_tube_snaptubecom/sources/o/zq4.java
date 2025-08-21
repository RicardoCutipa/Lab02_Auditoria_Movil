package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.premium.R;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public class zq4 implements vl3 {
    public List a;

    public zq4(List list) {
        LinkedList linkedList = new LinkedList();
        this.a = linkedList;
        if (list != null) {
            linkedList.addAll(list);
        }
    }

    @Override // o.vl3
    public View a(int i) {
        if (q18.b()) {
            for (vl3 vl3Var : this.a) {
                View a = vl3Var.a(i);
                if (a != null) {
                    a.setTag(R.id.inflate_pool_id, vl3Var);
                    return a;
                }
            }
            return null;
        }
        return null;
    }

    @Override // o.vl3
    public void b(Context context, int i, View view, ViewGroup viewGroup) {
        if (view != null) {
            Object tag = view.getTag(R.id.inflate_pool_id);
            if (tag instanceof vl3) {
                ((vl3) tag).b(context, i, view, viewGroup);
                view.setTag(null);
            }
        }
    }
}
