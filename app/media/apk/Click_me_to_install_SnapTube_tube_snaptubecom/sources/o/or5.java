package o;

import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.snaptube.mixed_list.R$id;
import com.snaptube.premium.LoginState;
import com.wandoujia.base.R$string;
/* loaded from: classes3.dex */
public class or5 extends Player.b {
    public ViewStub a;
    public View b;
    public View c;
    public TextView d;
    public TextView e;
    public pe3 f;
    public float g;
    public e h;
    public d i = new d();
    public View.OnClickListener j = new a();
    public View.OnClickListener k = new b();

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (or5.this.h != null && or5.this.h.q()) {
                or5.this.b.setVisibility(8);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (or5.this.h == null) {
                return;
            }
            or5.this.h.j();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements View.OnClickListener {
        public Throwable a;

        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (or5.this.h != null && or5.this.h.c(this.a)) {
                or5.this.b.setVisibility(8);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        boolean c(Throwable th);

        boolean g();

        boolean j();

        boolean q();

        boolean t();
    }

    public or5(ViewStub viewStub) {
        this.a = viewStub;
    }

    private void k() {
        this.d = (TextView) this.b.findViewById(R$id.load_retry);
        this.e = (TextView) this.b.findViewById(R$id.error_tip);
        this.c = this.b.findViewById(R$id.first_line);
        this.d.setOnClickListener(this.i);
        this.b.setOnClickListener(new c());
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void e(ExoPlaybackException exoPlaybackException) {
        String message;
        e eVar;
        if (exoPlaybackException.getCause() == null) {
            message = "";
        } else {
            message = exoPlaybackException.getCause().getMessage();
        }
        if (message != null && message.contains("YouTube WebView Error") && this.h != null) {
            j();
            this.h.g();
        } else {
            q("NO_CONNECTION".equals(message), exoPlaybackException);
        }
        if (message != null && message.contains("_JUMP_TO_WEBVIEW") && (eVar = this.h) != null) {
            eVar.t();
        }
    }

    public void i() {
        TextView textView = this.d;
        if (textView != null) {
            textView.performClick();
        }
    }

    public void j() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public boolean l() {
        View view = this.b;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public void m(e eVar) {
        this.h = eVar;
    }

    public void o(float f) {
        this.g = f;
    }

    public void p(boolean z) {
        q(z, null);
    }

    public void q(boolean z, Throwable th) {
        View view;
        if (this.b == null) {
            if (this.a.getParent() == null) {
                return;
            }
            this.b = this.a.inflate();
            k();
        }
        String h = w18.h(th, this.e.getContext().getString(R$string.exoplayer_error_load_show_message));
        String string = this.e.getContext().getString(R$string.no_connection);
        TextView textView = this.e;
        if (z) {
            h = string;
        }
        textView.setText(h);
        this.d.setText(R$string.Retry);
        this.i.a = th;
        if (z) {
            this.d.setOnClickListener(this.j);
        } else if (th != null && gb2.g(th.getMessage())) {
            this.d.setText(R$string.youtube_sign_in);
            this.d.setOnClickListener(this.k);
        } else if (gb2.n(th)) {
            LoginState b2 = qa2.a.b();
            if (b2 == LoginState.NOT_LOGIN) {
                this.d.setText(R$string.youtube_sign_in);
                this.e.setText(R$string.sign_in_required_tip);
                this.d.setOnClickListener(this.k);
            } else if (b2 == LoginState.LOGIN_INVALID) {
                this.d.setText(R$string.youtube_sign_in);
                this.e.setText(R$string.sign_in_expired_tip);
                this.d.setOnClickListener(this.k);
            } else {
                this.d.setOnClickListener(this.i);
            }
        } else if (gb2.b(th)) {
            this.e.setText(R$string.network_check_tips);
        } else {
            this.d.setOnClickListener(this.i);
        }
        float f = this.g;
        if (f > 0.0f && (view = this.c) != null) {
            view.setScaleY(f);
            this.c.setScaleX(this.g);
        }
        this.b.setVisibility(0);
    }

    public void r(pe3 pe3Var) {
        if (pe3Var == null) {
            return;
        }
        pe3 pe3Var2 = this.f;
        if (pe3Var2 != null) {
            pe3Var2.s(this);
        }
        this.f = pe3Var;
        pe3Var.J(this);
    }

    public void t() {
        pe3 pe3Var = this.f;
        if (pe3Var == null) {
            return;
        }
        this.h = null;
        pe3Var.s(this);
        this.f = null;
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void a(it5 it5Var) {
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void c(com.google.android.exoplayer2.k kVar, Object obj) {
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onPlayerStateChanged(boolean z, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void s(TrackGroupArray trackGroupArray, a78 a78Var) {
    }
}
