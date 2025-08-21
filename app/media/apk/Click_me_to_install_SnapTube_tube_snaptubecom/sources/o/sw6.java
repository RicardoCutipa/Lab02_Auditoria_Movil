package o;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public class sw6 extends PopupWindow {
    public sw6(Context context) {
        c(context);
    }

    public final void c(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.search_delete_pop_layout, (ViewGroup) null);
        setContentView(inflate);
        ik3.b((ImageView) inflate.findViewById(R.id.iv_delete), R.drawable.ic_delete, R.color.content_main);
        setWidth(jk1.b(context, org.mozilla.javascript.Context.VERSION_1_7));
        setHeight(jk1.b(context, 62));
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public final /* synthetic */ void d(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        dismiss();
    }

    public final /* synthetic */ void e(View view) {
        super.showAsDropDown(view);
    }

    public void f(final View.OnClickListener onClickListener) {
        View contentView = getContentView();
        if (contentView == null) {
            return;
        }
        contentView.setOnClickListener(new View.OnClickListener() { // from class: o.rw6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sw6.this.d(onClickListener, view);
            }
        });
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(final View view) {
        xm3.c(view);
        q18.a.postDelayed(new Runnable() { // from class: o.qw6
            @Override // java.lang.Runnable
            public final void run() {
                sw6.this.e(view);
            }
        }, 100L);
    }
}
