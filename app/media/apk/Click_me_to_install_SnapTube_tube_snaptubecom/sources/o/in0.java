package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.snaptube.premium.R;
import com.snaptube.util.ViewExtKt;
import o.o54;
/* loaded from: classes3.dex */
public final class in0 {
    public hn0 a;
    public Context b;

    /* loaded from: classes3.dex */
    public static abstract class a {
        public final int a;
        public final int b;
        public final int c;

        /* renamed from: o.in0$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0531a extends a {
            public static final C0531a d = new C0531a();

            public C0531a() {
                super(R.drawable.pic_search_unavailable, R.string.the_content_might_be_unavailable, R.string.check_the_content, null);
            }
        }

        /* loaded from: classes3.dex */
        public static final class b extends a {
            public static final b d = new b();

            public b() {
                super(R.drawable.pic_offline, R.string.network_check_tips, R.string.Retry, null);
            }
        }

        public /* synthetic */ a(int i, int i2, int i3, nf1 nf1Var) {
            this(i, i2, i3);
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.b;
        }

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public final in0 a(View view) {
        cr3.f(view, "parentView");
        ViewGroup viewGroup = (ViewGroup) view;
        hn0 b = hn0.b(LayoutInflater.from(view.getContext()), viewGroup, true);
        cr3.e(b, "inflate(LayoutInflater.f…tView as ViewGroup, true)");
        this.a = b;
        Context context = viewGroup.getContext();
        cr3.e(context, "parentView.context");
        this.b = context;
        return this;
    }

    public final void b() {
        hn0 hn0Var = this.a;
        if (hn0Var == null) {
            cr3.w("binding");
            hn0Var = null;
        }
        LinearLayout linearLayout = hn0Var.e;
        cr3.e(linearLayout, "binding.layoutRoot");
        ViewExtKt.g(linearLayout, false);
    }

    public final a c(o54.b bVar) {
        if (bVar == null) {
            return null;
        }
        if (!gb2.j(Integer.valueOf(bVar.a())) && !bVar.c()) {
            if (!gb2.h(Integer.valueOf(bVar.a()))) {
                return null;
            }
            return a.C0531a.d;
        }
        return a.b.d;
    }

    public final void d(View.OnClickListener onClickListener) {
        cr3.f(onClickListener, "l");
        hn0 hn0Var = this.a;
        if (hn0Var == null) {
            cr3.w("binding");
            hn0Var = null;
        }
        hn0Var.d.setOnClickListener(onClickListener);
    }

    public final boolean e(o54.b bVar) {
        a c = c(bVar);
        if (c == null) {
            return false;
        }
        hn0 hn0Var = this.a;
        hn0 hn0Var2 = null;
        if (hn0Var == null) {
            cr3.w("binding");
            hn0Var = null;
        }
        LinearLayout linearLayout = hn0Var.e;
        cr3.e(linearLayout, "binding.layoutRoot");
        ViewExtKt.g(linearLayout, true);
        hn0 hn0Var3 = this.a;
        if (hn0Var3 == null) {
            cr3.w("binding");
            hn0Var3 = null;
        }
        hn0Var3.c.setImageResource(c.b());
        hn0 hn0Var4 = this.a;
        if (hn0Var4 == null) {
            cr3.w("binding");
            hn0Var4 = null;
        }
        AppCompatTextView appCompatTextView = hn0Var4.g;
        Context context = this.b;
        if (context == null) {
            cr3.w("context");
            context = null;
        }
        appCompatTextView.setText(context.getString(c.c()));
        hn0 hn0Var5 = this.a;
        if (hn0Var5 == null) {
            cr3.w("binding");
            hn0Var5 = null;
        }
        AppCompatTextView appCompatTextView2 = hn0Var5.f;
        Context context2 = this.b;
        if (context2 == null) {
            cr3.w("context");
            context2 = null;
        }
        appCompatTextView2.setText(context2.getString(c.a()));
        hn0 hn0Var6 = this.a;
        if (hn0Var6 == null) {
            cr3.w("binding");
        } else {
            hn0Var2 = hn0Var6;
        }
        AppCompatImageView appCompatImageView = hn0Var2.b;
        cr3.e(appCompatImageView, "binding.ivRefreshIcon");
        ViewExtKt.g(appCompatImageView, cr3.a(c, a.b.d));
        return true;
    }
}
