package com.snaptube.premium.files.downloaded.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.R;
import com.snaptube.premium.files.downloaded.view.FilterPopupWindow;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import o.cr3;
import o.h14;
import o.mp3;
import o.nf1;
import o.pn2;
/* loaded from: classes4.dex */
public final class FilterPopupWindow extends PopupWindow {
    public static final a i = new a(null);
    public final Context a;
    public final h14 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public b g;
    public int h;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/snaptube/premium/files/downloaded/view/FilterPopupWindow$FilterType;", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes4.dex */
    public @interface FilterType {
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterPopupWindow(Context context) {
        super(context);
        cr3.f(context, "context");
        this.a = context;
        h14 c = h14.c(LayoutInflater.from(context));
        cr3.e(c, "inflate(LayoutInflater.from(context))");
        this.b = c;
        this.c = pn2.a(215.0f);
        this.d = pn2.a(155.0f);
        this.e = context.getResources().getDimensionPixelOffset(R.dimen.filter_window_width) + pn2.a(16.0f);
        this.f = pn2.a(8.0f);
        f();
    }

    public static final void d(FilterPopupWindow filterPopupWindow) {
        int i2;
        cr3.f(filterPopupWindow, "this$0");
        if (filterPopupWindow.h == 0) {
            i2 = filterPopupWindow.d;
        } else {
            i2 = filterPopupWindow.c;
        }
        try {
            filterPopupWindow.update(filterPopupWindow.e, Math.max(i2, filterPopupWindow.getContentView().getHeight() + filterPopupWindow.f));
        } catch (Exception e) {
            ProductionEnv.errorLog(e.getMessage(), e);
        }
    }

    public static final void i(FilterPopupWindow filterPopupWindow, int i2, View view) {
        cr3.f(filterPopupWindow, "this$0");
        filterPopupWindow.dismiss();
        b bVar = filterPopupWindow.g;
        if (bVar != null) {
            bVar.a(i2);
        }
    }

    public final void c() {
        getContentView().post(new Runnable() { // from class: o.jj2
            @Override // java.lang.Runnable
            public final void run() {
                FilterPopupWindow.d(FilterPopupWindow.this);
            }
        });
    }

    public final void e() {
        LinearLayout linearLayout = this.b.f;
        cr3.e(linearLayout, "binding.llVideoOnly");
        h(linearLayout, 1);
        LinearLayout linearLayout2 = this.b.d;
        cr3.e(linearLayout2, "binding.llMusicOnly");
        h(linearLayout2, 2);
        LinearLayout linearLayout3 = this.b.e;
        cr3.e(linearLayout3, "binding.llPictureOnly");
        h(linearLayout3, 3);
        LinearLayout linearLayout4 = this.b.c;
        cr3.e(linearLayout4, "binding.llCancel");
        h(linearLayout4, 0);
    }

    public final void f() {
        setContentView(this.b.b());
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        e();
    }

    public final void g(b bVar) {
        cr3.f(bVar, "l");
        this.g = bVar;
    }

    public final void h(View view, final int i2) {
        view.setOnClickListener(new View.OnClickListener() { // from class: o.kj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FilterPopupWindow.i(FilterPopupWindow.this, i2, view2);
            }
        });
    }

    public final void j(View view, int i2) {
        cr3.f(view, "anchor");
        this.h = i2;
        showAsDropDown(view);
    }

    public final void k(boolean z) {
        LinearLayout linearLayout = this.b.c;
        cr3.e(linearLayout, "binding.llCancel");
        ViewExtKt.g(linearLayout, z);
        View view = this.b.b;
        cr3.e(view, "binding.dividerPic");
        ViewExtKt.g(view, z);
    }

    public final void l(boolean z, TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            textView.setSelected(z);
        }
    }

    public final void m() {
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        TextView textView = this.b.i;
                        cr3.e(textView, "binding.tvPictureOnly");
                        l(true, textView);
                        TextView textView2 = this.b.j;
                        cr3.e(textView2, "binding.tvVideoOnly");
                        TextView textView3 = this.b.h;
                        cr3.e(textView3, "binding.tvMusicOnly");
                        TextView textView4 = this.b.g;
                        cr3.e(textView4, "binding.tvCancelFilter");
                        l(false, textView2, textView3, textView4);
                        k(true);
                        return;
                    }
                    return;
                }
                TextView textView5 = this.b.h;
                cr3.e(textView5, "binding.tvMusicOnly");
                l(true, textView5);
                TextView textView6 = this.b.j;
                cr3.e(textView6, "binding.tvVideoOnly");
                TextView textView7 = this.b.i;
                cr3.e(textView7, "binding.tvPictureOnly");
                TextView textView8 = this.b.g;
                cr3.e(textView8, "binding.tvCancelFilter");
                l(false, textView6, textView7, textView8);
                k(true);
                return;
            }
            TextView textView9 = this.b.j;
            cr3.e(textView9, "binding.tvVideoOnly");
            l(true, textView9);
            TextView textView10 = this.b.h;
            cr3.e(textView10, "binding.tvMusicOnly");
            TextView textView11 = this.b.i;
            cr3.e(textView11, "binding.tvPictureOnly");
            TextView textView12 = this.b.g;
            cr3.e(textView12, "binding.tvCancelFilter");
            l(false, textView10, textView11, textView12);
            k(true);
            return;
        }
        TextView textView13 = this.b.h;
        cr3.e(textView13, "binding.tvMusicOnly");
        TextView textView14 = this.b.j;
        cr3.e(textView14, "binding.tvVideoOnly");
        TextView textView15 = this.b.i;
        cr3.e(textView15, "binding.tvPictureOnly");
        TextView textView16 = this.b.g;
        cr3.e(textView16, "binding.tvCancelFilter");
        l(false, textView13, textView14, textView15, textView16);
        k(false);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        int i2;
        cr3.f(view, "anchor");
        if (ViewKt.h(view)) {
            i2 = ((-this.e) / 2) + ((int) mp3.a(40));
        } else {
            i2 = (-this.e) / 2;
        }
        super.showAsDropDown(view, i2, 0);
        m();
        c();
    }
}
