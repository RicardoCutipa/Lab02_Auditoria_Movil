package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.R$style;
/* loaded from: classes4.dex */
public final class sq5 extends Dialog {
    public final a a;
    public final dm1 b;
    public sd4 c;
    public sd4 d;
    public zd4 e;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: o  reason: collision with root package name */
        public static final C0563a f654o = new C0563a(null);
        public final Context a;
        public CharSequence b;
        public CharSequence c;
        public CharSequence d;
        public CharSequence e;
        public Drawable f;
        public Drawable g;
        public String h;
        public String i;
        public boolean j;
        public boolean k;
        public boolean l;
        public b m;
        public DialogInterface.OnDismissListener n;

        /* renamed from: o.sq5$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0563a {
            public C0563a() {
            }

            public final a a(Context context) {
                cr3.f(context, "context");
                return new a(context, null);
            }

            public /* synthetic */ C0563a(nf1 nf1Var) {
                this();
            }
        }

        public /* synthetic */ a(Context context, nf1 nf1Var) {
            this(context);
        }

        public static final a y(Context context) {
            return f654o.a(context);
        }

        public final a A(int i) {
            this.d = this.a.getResources().getString(i);
            return this;
        }

        public final a B(String str) {
            this.d = str;
            return this;
        }

        public final a C(int i) {
            this.c = this.a.getResources().getString(i);
            return this;
        }

        public final a D(String str) {
            this.c = str;
            return this;
        }

        public final a E(int i) {
            this.b = this.a.getResources().getString(i);
            return this;
        }

        public final a F(String str) {
            this.b = str;
            return this;
        }

        public final a a(boolean z) {
            this.l = z;
            return this;
        }

        public final sq5 b() {
            return new sq5(this.a, this);
        }

        public final a c(boolean z) {
            this.k = z;
            return this;
        }

        public final a d(boolean z) {
            this.j = z;
            return this;
        }

        public final a e(b bVar) {
            cr3.f(bVar, "l");
            this.m = bVar;
            return this;
        }

        public final a f(DialogInterface.OnDismissListener onDismissListener) {
            cr3.f(onDismissListener, "l");
            this.n = onDismissListener;
            return this;
        }

        public final boolean g() {
            return this.l;
        }

        public final boolean h() {
            return this.k;
        }

        public final boolean i() {
            return this.j;
        }

        public final b j() {
            return this.m;
        }

        public final Drawable k() {
            return this.f;
        }

        public final String l() {
            return this.i;
        }

        public final CharSequence m() {
            return this.e;
        }

        public final DialogInterface.OnDismissListener n() {
            return this.n;
        }

        public final Drawable o() {
            return this.g;
        }

        public final String p() {
            return this.h;
        }

        public final CharSequence q() {
            return this.d;
        }

        public final CharSequence r() {
            return this.c;
        }

        public final CharSequence s() {
            return this.b;
        }

        public final a t(int i) {
            this.f = ContextCompat.getDrawable(this.a, i);
            return this;
        }

        public final a u(Drawable drawable) {
            this.f = drawable;
            return this;
        }

        public final a v(String str) {
            cr3.f(str, "lottieAnimationPath");
            this.i = str;
            return this;
        }

        public final a w(int i) {
            this.e = this.a.getResources().getString(i);
            return this;
        }

        public final a x(String str) {
            this.e = str;
            return this;
        }

        public final a z(Drawable drawable) {
            this.g = drawable;
            return this;
        }

        public a(Context context) {
            this.a = context;
            this.j = true;
            this.k = true;
            this.l = true;
        }
    }

    /* loaded from: classes4.dex */
    public interface b {

        /* loaded from: classes4.dex */
        public static final class a {
            public static void a(b bVar, sq5 sq5Var) {
                cr3.f(sq5Var, "dialog");
            }

            public static void b(b bVar, View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
            }

            public static void c(b bVar, View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
            }
        }

        void a(View view, sq5 sq5Var);

        void b(View view, sq5 sq5Var);

        void c(sq5 sq5Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq5(Context context, a aVar) {
        super(context, R$style.bottom_sheet_no_frame_dialog);
        cr3.f(context, "context");
        cr3.f(aVar, "builder");
        this.a = aVar;
        dm1 b2 = dm1.b(LayoutInflater.from(context));
        cr3.e(b2, "inflate(\n    LayoutInflater.from(context))");
        this.b = b2;
        p();
        i();
    }

    public static final void k(sq5 sq5Var, DialogInterface dialogInterface) {
        cr3.f(sq5Var, "this$0");
        b j = sq5Var.a.j();
        if (j != null) {
            j.c(sq5Var);
        }
    }

    public static final void l(sq5 sq5Var, View view) {
        cr3.f(sq5Var, "this$0");
        sq5Var.cancel();
    }

    public static final void m(sq5 sq5Var, View view) {
        cr3.f(sq5Var, "this$0");
        b j = sq5Var.a.j();
        if (j != null) {
            cr3.e(view, "it");
            j.a(view, sq5Var);
        }
        if (sq5Var.a.g()) {
            sq5Var.dismiss();
        }
    }

    public static final void n(sq5 sq5Var, View view) {
        cr3.f(sq5Var, "this$0");
        b j = sq5Var.a.j();
        if (j != null) {
            cr3.e(view, "it");
            j.b(view, sq5Var);
        }
        if (sq5Var.a.g()) {
            sq5Var.dismiss();
        }
    }

    public static final void o(sq5 sq5Var, DialogInterface dialogInterface) {
        cr3.f(sq5Var, "this$0");
        sq5Var.s();
        DialogInterface.OnDismissListener n = sq5Var.a.n();
        if (n != null) {
            n.onDismiss(sq5Var);
        }
    }

    public static final void q(LottieAnimationView lottieAnimationView, pc4 pc4Var) {
        cr3.f(lottieAnimationView, "$this_run");
        if (pc4Var != null) {
            lottieAnimationView.setComposition(pc4Var);
            lottieAnimationView.x();
        }
    }

    public static final void r(Throwable th) {
        ProductionEnv.logException("LottieException", th);
    }

    public final void i() {
        this.b.d.setOnClickListener(new View.OnClickListener() { // from class: o.mq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sq5.j(view);
            }
        });
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: o.nq5
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                sq5.k(sq5.this, dialogInterface);
            }
        });
        if (this.a.i()) {
            this.b.h.setOnClickListener(new View.OnClickListener() { // from class: o.oq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    sq5.l(sq5.this, view);
                }
            });
        }
        this.b.c.setOnClickListener(new View.OnClickListener() { // from class: o.pq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sq5.m(sq5.this, view);
            }
        });
        this.b.b.setOnClickListener(new View.OnClickListener() { // from class: o.qq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sq5.n(sq5.this, view);
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.rq5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                sq5.o(sq5.this, dialogInterface);
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u();
    }

    public final void p() {
        setContentView(this.b.h);
        Drawable o2 = this.a.o();
        if (o2 != null) {
            AppCompatImageView appCompatImageView = this.b.f;
            cr3.e(appCompatImageView, "binding.ivPicture");
            ViewExtKt.g(appCompatImageView, true);
            this.b.f.setImageDrawable(o2);
        }
        String p = this.a.p();
        if (p != null) {
            AppCompatImageView appCompatImageView2 = this.b.f;
            cr3.e(appCompatImageView2, "binding.ivPicture");
            ViewExtKt.g(appCompatImageView2, true);
            com.bumptech.glide.a.w(this.b.f).y(p).H0(this.b.f);
        }
        Drawable k = this.a.k();
        if (k != null) {
            AppCompatImageView appCompatImageView3 = this.b.e;
            cr3.e(appCompatImageView3, "binding.ivIcon");
            ViewExtKt.g(appCompatImageView3, true);
            this.b.e.setImageDrawable(k);
        }
        String l = this.a.l();
        if (l != null) {
            final LottieAnimationView lottieAnimationView = this.b.g;
            cr3.e(lottieAnimationView, "initViews$lambda$10$lambda$9");
            ViewExtKt.g(lottieAnimationView, true);
            lottieAnimationView.setRepeatMode(1);
            lottieAnimationView.setRepeatCount(-1);
            zd4 j = yc4.j(lottieAnimationView.getContext(), l);
            sd4 sd4Var = new sd4() { // from class: o.kq5
                @Override // o.sd4
                public final void a(Object obj) {
                    sq5.q(LottieAnimationView.this, (pc4) obj);
                }
            };
            this.c = sd4Var;
            dd8 dd8Var = dd8.a;
            zd4 d = j.d(sd4Var);
            sd4 sd4Var2 = new sd4() { // from class: o.lq5
                @Override // o.sd4
                public final void a(Object obj) {
                    sq5.r((Throwable) obj);
                }
            };
            this.d = sd4Var2;
            this.e = d.c(sd4Var2);
        }
        CharSequence s = this.a.s();
        if (s != null) {
            AppCompatTextView appCompatTextView = this.b.j;
            cr3.e(appCompatTextView, "binding.tvTitle");
            t(appCompatTextView, s);
        }
        CharSequence r = this.a.r();
        if (r != null) {
            AppCompatTextView appCompatTextView2 = this.b.i;
            cr3.e(appCompatTextView2, "binding.tvSubTitle");
            t(appCompatTextView2, r);
        }
        CharSequence q = this.a.q();
        if (q != null) {
            AppCompatTextView appCompatTextView3 = this.b.c;
            cr3.e(appCompatTextView3, "binding.btnPositive");
            t(appCompatTextView3, q);
        }
        CharSequence m = this.a.m();
        if (m != null) {
            AppCompatTextView appCompatTextView4 = this.b.b;
            cr3.e(appCompatTextView4, "binding.btnNegative");
            t(appCompatTextView4, m);
            ib8.b(this.b.b, pn2.a(10.0f));
        }
        setCanceledOnTouchOutside(this.a.i());
        setCancelable(this.a.h());
    }

    public final void s() {
        this.b.g.l();
        zd4 zd4Var = this.e;
        if (zd4Var != null) {
            zd4Var.j(this.c);
            zd4Var.i(this.d);
        }
        this.e = null;
        this.c = null;
        this.d = null;
    }

    @Override // android.app.Dialog
    public void show() {
        if (vv7.U(getContext())) {
            try {
                super.show();
            } catch (Exception e) {
                String name = Thread.currentThread().getName();
                ProductionEnv.throwExceptForDebugging("TmpDebugException", new IllegalStateException("thread name:" + name, e));
            }
        }
    }

    public final void t(TextView textView, CharSequence charSequence) {
        ViewExtKt.g(textView, true);
        textView.setText(charSequence);
    }

    public final void u() {
        Window window = getWindow();
        if (window != null) {
            hm1.a.a(window);
        }
    }

    public static final void j(View view) {
    }
}
