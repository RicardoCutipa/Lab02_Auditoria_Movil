package o;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.google.android.material.R$id;
import com.google.android.material.snackbar.Snackbar;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public class ve7 {

    /* loaded from: classes4.dex */
    public interface a {
        void a();

        void b(int i, View.OnClickListener onClickListener);

        void c(Snackbar.b bVar);

        void d(int i);

        void dismiss();

        void e(int i);
    }

    /* loaded from: classes4.dex */
    public static class b implements a {
        public Snackbar a;

        @Override // o.ve7.a
        public void a() {
            this.a.S();
        }

        @Override // o.ve7.a
        public void b(int i, View.OnClickListener onClickListener) {
            this.a.f0(i, onClickListener);
        }

        @Override // o.ve7.a
        public void c(Snackbar.b bVar) {
            this.a.s(bVar);
        }

        @Override // o.ve7.a
        public void d(int i) {
            ((TextView) this.a.G().findViewById(R$id.snackbar_text)).setTextColor(i);
        }

        @Override // o.ve7.a
        public void dismiss() {
            this.a.w();
        }

        @Override // o.ve7.a
        public void e(int i) {
            this.a.G().setBackgroundColor(i);
        }

        public void f(int i) {
            Snackbar snackbar = this.a;
            snackbar.h0(ContextCompat.getColor(snackbar.z(), i));
        }

        public b(Snackbar snackbar) {
            this.a = snackbar;
            d(ContextCompat.getColor(snackbar.z(), R$color.content_main));
            e(ContextCompat.getColor(snackbar.z(), R$color.bg));
            f(R$color.attention_main);
            snackbar.G().setElevation(0.0f);
        }
    }

    /* loaded from: classes4.dex */
    public static class c {
        public a a;

        public c a(Snackbar.b bVar) {
            this.a.c(bVar);
            return this;
        }

        public void b() {
            this.a.dismiss();
        }

        public c c(int i, View.OnClickListener onClickListener) {
            this.a.b(i, onClickListener);
            return this;
        }

        public c d(int i) {
            this.a.e(i);
            return this;
        }

        public c e(int i) {
            this.a.d(i);
            return this;
        }

        public void f() {
            this.a.a();
        }

        public c(a aVar) {
            this.a = aVar;
        }
    }

    /* loaded from: classes4.dex */
    public static class d implements a {
        public Toast a;

        @Override // o.ve7.a
        public void a() {
            this.a.show();
        }

        public d(Context context, String str, int i) {
            this.a = Toast.makeText(context, str, i == -1 ? 0 : 1);
        }

        @Override // o.ve7.a
        public void dismiss() {
        }

        @Override // o.ve7.a
        public void c(Snackbar.b bVar) {
        }

        @Override // o.ve7.a
        public void d(int i) {
        }

        @Override // o.ve7.a
        public void e(int i) {
        }

        @Override // o.ve7.a
        public void b(int i, View.OnClickListener onClickListener) {
        }
    }

    public static View a(Activity activity) {
        return activity.findViewById(16908290);
    }

    public static c b(Activity activity, int i, int i2) {
        return f(a(activity), i, i2);
    }

    public static c c(Activity activity, String str, int i) {
        return g(a(activity), str, i);
    }

    public static c d(Context context, int i, int i2) {
        return e(context, context.getString(i), i2);
    }

    public static c e(Context context, String str, int i) {
        if (context instanceof Activity) {
            return c((Activity) context, str, i);
        }
        Activity c2 = x6.c();
        if (c2 == null) {
            return new c(new d(context, str, i));
        }
        return c(c2, str, i);
    }

    public static c f(View view, int i, int i2) {
        return g(view, view.getContext().getString(i), i2);
    }

    public static c g(View view, String str, int i) {
        try {
            Activity j = vv7.j(view);
            if (j != null) {
                if ("com.snaptube.premium.activity.ExploreActivity".equals(j.getClass().getName())) {
                    view = j.findViewById(16908290);
                }
                return new c(new b(Snackbar.d0(view, str, i)));
            }
            throw new IllegalStateException("cant not find activity for view: " + view);
        } catch (Exception e) {
            ProductionEnv.printStacktrace(e);
            return new c(new d(view.getContext(), str, i));
        }
    }
}
