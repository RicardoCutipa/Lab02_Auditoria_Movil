package o;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public abstract class fj5 extends BaseQuickAdapter {
    public fj5() {
        super(R.layout.bottom_option_item_single_select, null, 2, null);
    }

    public static /* synthetic */ void o(fj5 fj5Var, View view, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        boolean z3;
        if (obj == null) {
            if ((i & 16) != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            fj5Var.n(view, str, str2, z, z3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindItemView");
    }

    public final void m(View view, int i, String str, boolean z, boolean z2) {
        cr3.f(view, "itemView");
        String string = view.getContext().getString(i);
        cr3.e(string, "itemView.context.getString(name)");
        n(view, string, str, z, z2);
    }

    public final void n(View view, String str, String str2, boolean z, boolean z2) {
        int i;
        int i2;
        cr3.f(view, "itemView");
        cr3.f(str, "name");
        gc0 a = gc0.a(view);
        cr3.e(a, "bind(itemView)");
        ImageView imageView = a.b;
        int i3 = 4;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        a.e.setText(str);
        a.d.setText(str2);
        TextView textView = a.c;
        if (str2 != null && !wq7.A(str2)) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        TextView textView2 = a.d;
        Context context = getContext();
        if (z2) {
            i2 = R.color.text_primary_color;
        } else {
            i2 = R.color.text_secondary_color;
        }
        textView2.setTextColor(ContextCompat.getColor(context, i2));
    }
}
