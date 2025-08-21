package o;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.GlideException;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import rx.c;
/* loaded from: classes4.dex */
public class bh6 implements lg3 {
    public WeakReference a;
    public Context b;
    public qr7 c;

    /* loaded from: classes4.dex */
    public static class a extends ub7 {
        public nr7 d;

        public a(nr7 nr7Var) {
            this.d = nr7Var;
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Drawable drawable, d88 d88Var) {
            this.d.onNext(drawable);
            this.d.onCompleted();
        }

        @Override // o.j70, o.ax7
        public void s(Drawable drawable) {
            this.d.onError(new GlideException("load state icon image fail"));
        }
    }

    public bh6(ImageView imageView) {
        this.a = new WeakReference(imageView);
        this.b = imageView.getContext();
    }

    public static /* synthetic */ void m(Throwable th) {
        ProductionEnv.debugLog("RemoteStateIconLoader", th.getMessage());
    }

    @Override // o.lg3
    public void a(final String str, final String str2) {
        if (this.a == null) {
            return;
        }
        h();
        this.c = rx.c.S0(rx.c.m(new c.a() { // from class: o.wg6
            @Override // o.w3
            public final void call(Object obj) {
                bh6.this.i(str, (nr7) obj);
            }
        }), rx.c.m(new c.a() { // from class: o.xg6
            @Override // o.w3
            public final void call(Object obj) {
                bh6.this.j(str2, (nr7) obj);
            }
        }), new qu2() { // from class: o.yg6
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                Drawable k;
                k = bh6.this.k((Drawable) obj, (Drawable) obj2);
                return k;
            }
        }).s0(new w3() { // from class: o.zg6
            @Override // o.w3
            public final void call(Object obj) {
                bh6.this.l((Drawable) obj);
            }
        }, new w3() { // from class: o.ah6
            @Override // o.w3
            public final void call(Object obj) {
                bh6.m((Throwable) obj);
            }
        });
    }

    @Override // o.lg3
    public void cancel() {
        h();
    }

    public final Drawable g(Drawable drawable) {
        ImageView imageView = (ImageView) this.a.get();
        if ((drawable instanceof BitmapDrawable) && imageView != null) {
            return new BitmapDrawable(imageView.getContext().getResources(), ta0.a(((BitmapDrawable) drawable).getBitmap()));
        }
        return drawable;
    }

    public final void h() {
        qr7 qr7Var = this.c;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.c.unsubscribe();
        }
    }

    public final /* synthetic */ void i(String str, nr7 nr7Var) {
        com.bumptech.glide.a.v(this.b).y(str).E0(new a(nr7Var));
    }

    public final /* synthetic */ void j(String str, nr7 nr7Var) {
        com.bumptech.glide.a.v(this.b).y(str).E0(new a(nr7Var));
    }

    public final /* synthetic */ Drawable k(Drawable drawable, Drawable drawable2) {
        if (drawable != null && drawable2 != null) {
            return zw1.i(g(drawable), g(drawable2));
        }
        return null;
    }

    public final /* synthetic */ void l(Drawable drawable) {
        if (drawable != null && this.a.get() != null) {
            ((ImageView) this.a.get()).setImageDrawable(drawable);
        }
    }
}
