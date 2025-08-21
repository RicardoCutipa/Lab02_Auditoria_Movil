package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.titan.TitanConsts;
import com.wandoujia.base.R$color;
/* loaded from: classes3.dex */
public class lr5 {
    public int a = 10;
    public ViewStub b;
    public View c;
    public View d;
    public View e;
    public TextView f;
    public TextView g;
    public d h;
    public PlayerGuideAdPos i;
    public CountDownTimer j;
    public Context k;

    /* loaded from: classes3.dex */
    public class a extends CountDownTimer {
        public a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (lr5.this.h != null) {
                lr5.this.h.onAdClose();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            TextView textView = lr5.this.f;
            textView.setText(((j + 1000) / 1000) + " s");
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (lr5.this.h != null) {
                lr5.this.h.onAdClose();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (lr5.this.h != null) {
                lr5.this.h.i();
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void i();

        void onAdClose();
    }

    /* loaded from: classes3.dex */
    public class e extends ub7 {
        public View d;

        public e(View view) {
            this.d = view;
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Drawable drawable, d88 d88Var) {
            this.d.setBackground(drawable);
        }
    }

    public lr5(ViewStub viewStub) {
        this.b = viewStub;
        this.k = viewStub.getContext();
    }

    public PlayerGuideAdPos c() {
        return this.i;
    }

    public void d() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
            Resources resources = this.c.getResources();
            if (resources != null) {
                this.c.setBackgroundColor(resources.getColor(R$color.pure_black));
            }
        }
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.j = null;
        }
    }

    public final void e() {
        this.e = this.c.findViewById(R$id.playend_ad_content);
        this.d = this.c.findViewById(R$id.countdown_layout);
        this.f = (TextView) this.c.findViewById(R$id.auto_close_timer);
        this.g = (TextView) this.c.findViewById(R$id.cta_txt);
        this.d.setOnClickListener(new b());
        this.e.setOnClickListener(new c());
    }

    public final boolean f() {
        return cj0.k(this.k).h(TitanConsts.Component.PAID_LICENSE);
    }

    public void g(d dVar) {
        this.h = dVar;
    }

    public boolean h() {
        if (f()) {
            return false;
        }
        PlayerGuideAdPos a2 = new gb(mr5.d()).a();
        this.i = a2;
        if (a2 == null) {
            return false;
        }
        return true;
    }

    public void i() {
        if (this.c == null) {
            this.c = this.b.inflate();
            e();
        }
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        Context context = this.c.getContext();
        nr5 c2 = mr5.d().c();
        if (c2 != null) {
            if (!TextUtils.isEmpty(c2.c)) {
                com.bumptech.glide.a.v(context).y(c2.c).E0(new e(this.e));
            } else {
                this.e.setBackgroundColor(context.getResources().getColor(R$color.pure_black));
            }
            if (!TextUtils.isEmpty(c2.d)) {
                this.g.setText(c2.d);
            }
        }
        int b2 = mr5.d().b();
        this.a = b2;
        this.f.setText(String.format("%s s", Integer.valueOf(b2)));
        if (this.j == null) {
            this.j = new a(1000 * this.a, 1000L);
        }
        this.j.start();
    }

    public lr5(ViewGroup viewGroup) {
        this.c = viewGroup;
        this.k = viewGroup.getContext();
        e();
    }
}
