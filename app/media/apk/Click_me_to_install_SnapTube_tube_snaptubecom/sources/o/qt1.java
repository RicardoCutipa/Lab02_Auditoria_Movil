package o;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.files.downloaded.DownloadedTaskFragment;
import com.snaptube.premium.files.downloaded.view.FilterPopupWindow;
/* loaded from: classes4.dex */
public final class qt1 {
    public final DownloadedTaskFragment a;
    public final AppCompatImageView b;
    public final View c;
    public final View d;
    public final Context e;
    public FilterPopupWindow f;
    public int g;

    /* loaded from: classes4.dex */
    public static final class a implements FilterPopupWindow.b {
        public a() {
        }

        @Override // com.snaptube.premium.files.downloaded.view.FilterPopupWindow.b
        public void a(int i) {
            if (qt1.this.g != i) {
                qt1.this.g = i;
                qt1.this.a.e3(i);
                qt1.this.o();
            }
        }
    }

    public qt1(DownloadedTaskFragment downloadedTaskFragment, View view) {
        cr3.f(downloadedTaskFragment, "mFragment");
        cr3.f(view, "parentView");
        this.a = downloadedTaskFragment;
        View findViewById = view.findViewById(R.id.menu_filter);
        cr3.e(findViewById, "parentView.findViewById(R.id.menu_filter)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById;
        this.b = appCompatImageView;
        View findViewById2 = view.findViewById(R.id.menu_multi_select);
        cr3.e(findViewById2, "parentView.findViewById(R.id.menu_multi_select)");
        this.c = findViewById2;
        View findViewById3 = view.findViewById(R.id.menu_search);
        cr3.e(findViewById3, "parentView.findViewById(R.id.menu_search)");
        this.d = findViewById3;
        this.e = view.getContext();
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: o.mt1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qt1.e(qt1.this, view2);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: o.nt1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qt1.f(qt1.this, view2);
            }
        });
        findViewById3.setOnClickListener(new View.OnClickListener() { // from class: o.ot1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qt1.g(qt1.this, view2);
            }
        });
    }

    public static final void e(qt1 qt1Var, View view) {
        cr3.f(qt1Var, "this$0");
        qt1Var.m();
        vi2.c("click_myfiles_downloaded_select_file_type");
    }

    public static final void f(qt1 qt1Var, View view) {
        cr3.f(qt1Var, "this$0");
        qt1Var.a.m1();
        vi2.c("click_myfiles_downloaded_batch_select");
    }

    public static final void g(qt1 qt1Var, View view) {
        cr3.f(qt1Var, "this$0");
        qt1Var.l();
        vi2.c("click_myfiles_downloaded_search");
    }

    public static final void n(qt1 qt1Var) {
        cr3.f(qt1Var, "this$0");
        qt1Var.f = null;
    }

    public final void l() {
        NavigationManager.r0(this.e, false);
        dp4.c();
    }

    public final void m() {
        FilterPopupWindow filterPopupWindow;
        if (this.f == null) {
            Context context = this.e;
            cr3.e(context, "context");
            FilterPopupWindow filterPopupWindow2 = new FilterPopupWindow(context);
            filterPopupWindow2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: o.pt1
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    qt1.n(qt1.this);
                }
            });
            filterPopupWindow2.g(new a());
            this.f = filterPopupWindow2;
        }
        FilterPopupWindow filterPopupWindow3 = this.f;
        if (filterPopupWindow3 != null && !filterPopupWindow3.isShowing() && (filterPopupWindow = this.f) != null) {
            filterPopupWindow.j(this.b, this.g);
        }
    }

    public final void o() {
        int i;
        if (this.g == 0) {
            i = R.color.content_main;
        } else {
            i = R.color.attention_main;
        }
        ik3.b(this.b, R.drawable.ic_filter, i);
    }
}
