package o;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes3.dex */
public abstract class bv8 {

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.a;
            if (context != null) {
                q48.e(context, R.string.no_network_tips2);
            }
        }
    }

    public static boolean a(View view) {
        View decorView;
        Activity i = vv7.i(view.getContext());
        if (i == null || view == (decorView = i.getWindow().getDecorView())) {
            return true;
        }
        if (view.getWindowToken() != null && view.getWindowToken() != decorView.getWindowToken()) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == decorView) {
                return true;
            }
        }
        return false;
    }

    public static View b(Context context, int i) {
        return LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }

    public static View c(ViewGroup viewGroup, int i) {
        return ul3.a(viewGroup.getContext(), i, viewGroup);
    }

    public static void d(View view, boolean z) {
        int i;
        if (view == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static void e(Context context) {
        q48.e(context, R.string.no_enough_storage_tips);
    }

    public static void f(Context context) {
        q48.e(context, R.string.media_or_file_error);
    }

    public static void g(Context context) {
        PhoenixApplication.L().post(new a(context));
    }

    public static void h(int i, int i2) {
        i(PhoenixApplication.y().getString(i), i2);
    }

    public static void i(CharSequence charSequence, int i) {
        q48.n(PhoenixApplication.y(), charSequence, i);
    }
}
