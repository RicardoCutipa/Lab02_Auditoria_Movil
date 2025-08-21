package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public abstract class xu5 {

    /* loaded from: classes4.dex */
    public class a extends rb7 {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ String e;

        public a(Bundle bundle, String str, boolean z, boolean z2, String str2) {
            this.a = bundle;
            this.b = str;
            this.c = z;
            this.d = z2;
            this.e = str2;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(Integer num) {
            String str;
            Context y = PhoenixApplication.y();
            Bundle bundle = this.a;
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            Bundle bundle3 = new Bundle();
            bundle3.putString("file_path", this.b);
            String str2 = "myfiles_download";
            if (num.intValue() == 2) {
                if (this.c) {
                    boolean z = this.d;
                    if (z) {
                        str2 = "vault_music";
                    }
                    if (!z) {
                        bundle2.putString("from", "item_list");
                    }
                    NavigationManager.R(y, 0, this.e, this.d, bundle2, bundle3, str2, "item_list");
                }
            } else if (num.intValue() == 3) {
                if (!this.d && TextUtils.equals(bundle2.getString("position_source"), "myfiles_download")) {
                    bundle2.putString("from", "item_list");
                    str = "item_list";
                } else {
                    str = null;
                }
                NavigationManager.S0(y, this.e, this.d, bundle2, bundle3, true, 0L, str);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends rb7 {
        public final /* synthetic */ WeakReference a;

        public b(WeakReference weakReference) {
            this.a = weakReference;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(qe3 qe3Var) {
            if (qe3Var != null && qe3Var.f() != null) {
                String U = qe3Var.f().U();
                if (TextUtils.isEmpty(U)) {
                    return;
                }
                xu5.b(this.a, U);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c extends ub7 {
        public final /* synthetic */ WeakReference d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, WeakReference weakReference) {
            super(i, i2);
            this.d = weakReference;
        }

        public final void q() {
            if (this.d.get() != null) {
                ((ImageView) this.d.get()).setImageResource(R.drawable.img_default_artwork_small);
            }
        }

        @Override // o.j70, o.ax7
        public void s(Drawable drawable) {
            super.s(drawable);
            q();
        }

        @Override // o.ax7
        /* renamed from: u */
        public void i(Bitmap bitmap, d88 d88Var) {
            if (this.d.get() != null) {
                ((ImageView) this.d.get()).setImageBitmap(gk3.m(bitmap));
            }
        }
    }

    public static lc3 a() {
        return ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).j();
    }

    public static void b(WeakReference weakReference, String str) {
        ImageView imageView = (ImageView) weakReference.get();
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(R.drawable.img_default_artwork_small);
        lj3.b(imageView).u(str).a().r(new c(120, 120, weakReference));
    }

    public static void c(ImageView imageView) {
        try {
            long longValue = Long.valueOf(Config.F0()).longValue();
            a().w(longValue).x0(q18.b).W(yh.c()).v0(new b(new WeakReference(imageView)));
        } catch (Throwable unused) {
        }
    }

    public static boolean e(String str, boolean z, Bundle bundle) {
        return f(str, z, true, bundle);
    }

    public static boolean f(String str, boolean z, boolean z2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = (String) gn6.e(a().I(str));
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return h(str, str2, z2, z, bundle);
    }

    public static boolean g(String str, boolean z, boolean z2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = (String) gn6.e(a().Y(str));
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return h(str, str2, z, z2, bundle);
    }

    public static boolean h(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            return i((Integer) gn6.e(a().X(Long.valueOf(str2).longValue())), str, str2, z, z2, bundle);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean i(Integer num, String str, String str2, boolean z, boolean z2, Bundle bundle) {
        boolean z3 = false;
        if (num == null) {
            num = 0;
        }
        z3 = (num.intValue() == 2 || num.intValue() == 3) ? true : true;
        rx.c.O(num).W(yh.c()).v0(new a(bundle, str, z, z2, str2));
        return z3;
    }

    public static void d(boolean z, String str, IMediaFile iMediaFile, String str2) {
    }
}
