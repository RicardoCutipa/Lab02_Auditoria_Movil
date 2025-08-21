package o;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public class q48 {

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ CharSequence b;

        public a(Context context, CharSequence charSequence) {
            this.a = context;
            this.b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            q48.n(this.a, this.b, 0);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ CharSequence b;

        public b(Context context, CharSequence charSequence) {
            this.a = context;
            this.b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            q48.n(this.a, this.b, 1);
        }
    }

    public static /* synthetic */ void c(Context context, int i) {
        n(context, context.getResources().getString(i), 0);
    }

    public static /* synthetic */ void d(Context context, int i, CharSequence charSequence, int i2, int i3, int i4) {
        try {
            Toast makeText = Toast.makeText(context.getApplicationContext(), (CharSequence) null, i);
            if (makeText.getView() != null) {
                TextView textView = (TextView) makeText.getView().findViewById(16908299);
                textView.setTextColor(ContextCompat.getColor(context, R$color.content_main));
                textView.setTextSize(1, 14.0f);
                textView.setText(charSequence);
                textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                makeText.getView().getBackground().clearColorFilter();
                makeText.getView().getBackground().setColorFilter(ContextCompat.getColor(context, R$color.gray_weak), PorterDuff.Mode.SRC_IN);
                if (i2 != 0) {
                    makeText.setGravity(i2, i3, i4);
                }
            } else {
                makeText.setText(charSequence);
            }
            makeText.show();
        } catch (Exception e) {
            ProductionEnv.errorLog("ToastUtil", e);
        }
    }

    public static void e(Context context, int i) {
        if (context != null) {
            n(context, context.getResources().getString(i), 1);
        }
    }

    public static void f(Context context, int i, int i2, int i3, int i4) {
        if (context != null) {
            o(context, context.getResources().getString(i), 1, i2, i3, i4);
        }
    }

    public static void g(Context context, int i, Object... objArr) {
        if (context != null) {
            n(context, context.getResources().getString(i, objArr), 1);
        }
    }

    public static void h(Context context, CharSequence charSequence) {
        if (context != null) {
            q18.c(new b(context, charSequence));
        }
    }

    public static void j(Context context, int i, Object... objArr) {
        if (GlobalConfig.isOpenADToastDebug()) {
            g(context, i, objArr);
        }
    }

    public static void k(Context context, CharSequence charSequence) {
        if (GlobalConfig.isOpenADToastDebug()) {
            h(context, charSequence);
        }
    }

    public static void l(final Context context, final int i) {
        if (context == null) {
            return;
        }
        q18.c(new Runnable() { // from class: o.o48
            @Override // java.lang.Runnable
            public final void run() {
                q48.c(context, i);
            }
        });
    }

    public static void m(Context context, CharSequence charSequence) {
        if (context != null) {
            q18.c(new a(context, charSequence));
        }
    }

    public static void n(Context context, CharSequence charSequence, int i) {
        o(context, charSequence, i, 0, 0, 0);
    }

    public static void o(final Context context, final CharSequence charSequence, final int i, final int i2, final int i3, final int i4) {
        o18.k(new Runnable() { // from class: o.p48
            @Override // java.lang.Runnable
            public final void run() {
                q48.d(context, i, charSequence, i2, i3, i4);
            }
        });
    }

    public static void i(Context context, CharSequence charSequence) {
    }
}
