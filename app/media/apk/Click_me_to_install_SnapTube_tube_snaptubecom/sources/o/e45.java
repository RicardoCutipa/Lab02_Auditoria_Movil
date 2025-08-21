package o;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.snaptube.mixed_list.R$id;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public class e45 {
    public static boolean f = false;
    public ViewStub a;
    public View b;
    public View c;
    public float d;
    public b e;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e45.this.e != null) {
                e45.f = true;
                e45.this.e.r();
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void r();
    }

    public e45(ViewStub viewStub) {
        this.a = viewStub;
    }

    public void c() {
        View view = this.c;
        if (view != null) {
            view.performClick();
        }
    }

    public void d() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void e() {
        View findViewById = this.b.findViewById(R$id.mobile_continue_btn);
        this.c = findViewById;
        findViewById.setOnClickListener(new a());
    }

    public boolean f() {
        View view = this.b;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public void g(b bVar) {
        this.e = bVar;
    }

    public final boolean h() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.show_network_warning", false);
    }

    public boolean i() {
        if (h() && !f && z35.s() == 0) {
            return true;
        }
        return false;
    }

    public void j() {
        if (this.b == null) {
            this.b = this.a.inflate();
            e();
        }
        float f2 = this.d;
        if (f2 > 0.0f) {
            this.b.setScaleY(f2);
            this.b.setScaleX(this.d);
        }
        this.b.setVisibility(0);
    }

    public e45(ViewGroup viewGroup) {
        this.b = viewGroup;
        e();
    }
}
