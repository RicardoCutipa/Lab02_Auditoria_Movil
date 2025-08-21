package o;

import androidx.appcompat.app.AppCompatActivity;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.utils.RxBus;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class t42 {
    public final AppCompatActivity a;
    public xz0 b;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (t42.this.b()) {
                t42.this.a.finish();
            }
        }
    }

    public t42(AppCompatActivity appCompatActivity) {
        this.a = appCompatActivity;
    }

    public boolean b() {
        AppCompatActivity appCompatActivity = this.a;
        if (appCompatActivity == null) {
            return false;
        }
        try {
            return !Pattern.matches(Config.t(), appCompatActivity.getClass().getSimpleName());
        } catch (Exception unused) {
            return false;
        }
    }

    public final xz0 c() {
        if (this.b == null) {
            this.b = new xz0();
        }
        return this.b;
    }

    public void d() {
        xz0 xz0Var = this.b;
        if (xz0Var != null) {
            xz0Var.b();
        }
    }

    public void e() {
        c().a(RxBus.d().c(1098).g(RxBus.f).r0(new a()));
    }
}
