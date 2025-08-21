package o;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.snaptube.mixed_list.view.list.FlowLayout;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.view.c;
import java.util.List;
/* loaded from: classes4.dex */
public class ux6 {
    public final RxFragment b;
    public FlowLayout c;
    public View d;
    public boolean e = false;
    public int f = -1;
    public final SearchHistoryManager a = SearchHistoryManager.d();

    public ux6(RxFragment rxFragment, FlowLayout flowLayout, View view) {
        this.b = rxFragment;
        h(flowLayout, view);
    }

    public static ux6 g(RxFragment rxFragment, FlowLayout flowLayout, View view) {
        return new ux6(rxFragment, flowLayout, view);
    }

    public final void f(final String str) {
        View inflate = LayoutInflater.from(this.c.getContext()).inflate(R.layout.recent_query_flow_item, (ViewGroup) this.c, false);
        ((TextView) inflate.findViewById(R.id.tv_hot_query)).setText(str);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: o.px6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ux6.this.i(str, view);
            }
        });
        inflate.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.qx6
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean j;
                j = ux6.this.j(str, view);
                return j;
            }
        });
        this.c.addView(inflate);
    }

    public final void h(FlowLayout flowLayout, View view) {
        this.c = flowLayout;
        flowLayout.setLayoutDirection(ib8.h(flowLayout) ? 1 : 0);
        if (view != null) {
            this.d = view;
            view.setOnClickListener(new View.OnClickListener() { // from class: o.rx6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ux6.this.k(view2);
                }
            });
            this.d.setVisibility(8);
        }
    }

    public final /* synthetic */ void k(View view) {
        n();
    }

    public final /* synthetic */ void l(DialogInterface dialogInterface, int i) {
        this.a.b();
        q(null);
        q48.e(PhoenixApplication.y(), R.string.p4_search_clean_history_toast);
    }

    public final /* synthetic */ void m(String str, View view) {
        this.a.j(str);
    }

    public final void n() {
        new c.e(this.c.getContext()).m(R.string.p4_search_clean_history_dialog_title).f(R.string.p4_search_clean_history_dialog_message).k(R.string.ok, new DialogInterface.OnClickListener() { // from class: o.tx6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ux6.this.l(dialogInterface, i);
            }
        }).h(R.string.cancel, null).p();
    }

    /* renamed from: o */
    public final void i(String str, View view) {
        String string;
        String string2;
        String string3;
        String string4;
        String str2;
        String d = ts7.d(str);
        String fromKey = SearchConst$SearchFrom.YOUTUBE_HISTORY.getFromKey();
        if (!TextUtils.isEmpty(d)) {
            NavigationManager.X0(view.getContext(), d, str, false, fromKey, null, true);
            return;
        }
        Bundle arguments = this.b.getArguments();
        if (arguments == null) {
            string = "";
        } else {
            string = arguments.getString("phoenix.intent.extra.SEARCH_TYPE");
        }
        String str3 = string;
        if (arguments == null) {
            string2 = null;
        } else {
            string2 = arguments.getString("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB");
        }
        if (arguments == null) {
            string3 = null;
        } else {
            string3 = arguments.getString("phoenix.intent.extra.SEARCH_FROM");
        }
        if (arguments == null) {
            string4 = null;
        } else {
            string4 = arguments.getString("phoenix.intent.extra.JUMP_TYPE");
        }
        if (!TextUtils.isEmpty(string3)) {
            str2 = string3;
        } else {
            str2 = fromKey;
        }
        RxFragment rxFragment = this.b;
        if (rxFragment instanceof vc3) {
            Intent p = NavigationManager.p(view.getContext(), str, str3, str3, str2, string2, str2, string4);
            p.putExtra("quiteUpdateText", true);
            ((vc3) rxFragment).g0(view.getContext(), null, p);
        }
    }

    /* renamed from: p */
    public final boolean j(final String str, View view) {
        sw6 sw6Var = new sw6(view.getContext());
        sw6Var.f(new View.OnClickListener() { // from class: o.sx6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ux6.this.m(str, view2);
            }
        });
        sw6Var.showAsDropDown(view);
        return true;
    }

    public final void q(List list) {
        if (list != null && !list.isEmpty()) {
            if (this.f > 0) {
                int size = list.size();
                int i = this.f;
                if (size > i) {
                    list = list.subList(0, i);
                }
            }
            this.c.removeAllViews();
            for (String str : list) {
                f(str);
            }
        }
    }

    public void r() {
        int i;
        List f = this.a.f();
        View view = this.d;
        if (view != null) {
            if (this.e && f != null && f.size() > 0) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        q(f);
    }
}
