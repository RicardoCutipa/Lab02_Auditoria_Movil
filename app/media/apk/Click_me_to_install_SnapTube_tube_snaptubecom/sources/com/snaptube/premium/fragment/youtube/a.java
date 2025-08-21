package com.snaptube.premium.fragment.youtube;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.ActionResult;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.PageType;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.views.SpanEditText;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import o.fb1;
import o.ih3;
import o.jk1;
import o.lb6;
import o.q18;
import o.ri0;
import o.t69;
import o.ve7;
import o.vv7;
import o.w3;
import o.w63;
import o.xm3;
import o.xv0;
import o.yh;
/* loaded from: classes4.dex */
public class a {
    public Context a;
    public Card b;
    public f c;
    public int d;
    public boolean e;
    @Inject
    ih3 f;
    @Inject
    IYouTubeDataAdapter g;
    public View h;
    public SpanEditText i;
    public ImageView j;
    public ImageView k;
    public View l;
    public View m;

    /* renamed from: com.snaptube.premium.fragment.youtube.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class View$OnClickListenerC0410a implements View.OnClickListener {
        public View$OnClickListenerC0410a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: classes4.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String h = a.this.i.h(editable);
            if (h != null && h.length() > 0) {
                a.this.k.setVisibility(0);
            } else {
                a.this.k.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes4.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Button button;
            if (1 == a.this.d) {
                button = (Button) ri0.t(a.this.b, 20069, Button.class);
            } else if (a.this.d != 0 && 2 != a.this.d) {
                return;
            } else {
                button = (Button) ri0.t(a.this.b, 20066, Button.class);
            }
            if (button == null) {
                return;
            }
            if (button.getDefaultNavigationEndpoint() != null && button.getDefaultNavigationEndpoint().getType() == PageType.CREATE_CHANNEL) {
                NavigationManager.h1(a.this.a, "from_comment");
            } else if (YtbLoginStatusHelper.l()) {
                DialogHelper.b(a.this.a, null, R.string.not_now, true, null, null, true, "youtube_other");
            } else {
                ServiceEndpoint defaultServiceEndpoint = button.getDefaultServiceEndpoint();
                if (defaultServiceEndpoint == null) {
                    return;
                }
                String inputText = a.this.i.getInputText();
                if (!TextUtils.isEmpty(inputText)) {
                    a.this.u(defaultServiceEndpoint, inputText);
                    a.this.z();
                    xm3.c(a.this.i);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ActionResult actionResult) {
            a.this.t(actionResult);
            xv0.l(a.this.m());
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Callable {
        public final /* synthetic */ ServiceEndpoint a;
        public final /* synthetic */ String b;

        public e(ServiceEndpoint serviceEndpoint, String str) {
            this.a = serviceEndpoint;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public ActionResult call() {
            xv0.j(a.this.m());
            return a.this.g.addComment(this.a, this.b);
        }
    }

    /* loaded from: classes4.dex */
    public interface f {
        void a(ActionResult actionResult);

        void b();
    }

    /* loaded from: classes4.dex */
    public interface g {
        void l(a aVar);
    }

    public a(Context context, Card card, f fVar, int i, boolean z) {
        this.a = context;
        this.b = card;
        this.c = fVar;
        this.d = i;
        this.e = z;
    }

    public void k() {
        SpanEditText spanEditText = this.i;
        if (spanEditText != null) {
            xm3.c(spanEditText);
        }
    }

    public void l() {
        SpanEditText spanEditText = this.i;
        if (spanEditText != null) {
            spanEditText.setText("");
        }
    }

    public final String m() {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                return "from_reply";
            }
            return "from_comment";
        }
        return "from_reply_comment";
    }

    public String n() {
        SpanEditText spanEditText = this.i;
        if (spanEditText != null) {
            return spanEditText.getRealText();
        }
        return "";
    }

    public boolean o() {
        if (n().length() > 0) {
            return true;
        }
        return false;
    }

    public void p() {
        this.h.setVisibility(8);
    }

    public void q(View view) {
        int i;
        ((g) fb1.a(this.a)).l(this);
        this.h = view;
        this.j = (ImageView) view.findViewById(R.id.source_icon);
        this.k = (ImageView) view.findViewById(R.id.comment_send);
        SpanEditText spanEditText = (SpanEditText) view.findViewById(R.id.et_input_message);
        this.i = spanEditText;
        if (1 == this.d) {
            i = R.string.add_a_comment;
        } else {
            i = R.string.comment_replies_hint;
        }
        spanEditText.setText(i);
        this.l = view.findViewById(R.id.loading_view);
        View findViewById = view.findViewById(R.id.comment_mask);
        this.m = findViewById;
        findViewById.setVisibility(8);
        s();
        v();
    }

    public final /* synthetic */ void r(Throwable th) {
        if (w63.b(th) && vv7.U(this.a)) {
            DialogHelper.b(this.a, null, R.string.not_now, true, null, null, YtbLoginStatusHelper.l(), "youtube_other");
        }
        t(null);
        xv0.k(m());
        ProductionEnv.throwExceptForDebugging(th);
    }

    public final void s() {
        String str;
        t69 f2 = this.f.f();
        if (f2 != null) {
            str = f2.d();
        } else {
            str = "";
        }
        ImageLoaderWrapper.c().a(this.h).o(str).j(R.drawable.icon_default_avatar).f(R.drawable.icon_default_avatar).d(true).g(this.j);
    }

    public final void t(ActionResult actionResult) {
        String string;
        if (actionResult != null && actionResult.getCode() == ActionResult.Code.SUCCESS) {
            f fVar = this.c;
            if (fVar != null) {
                fVar.a(actionResult);
            }
            string = actionResult.getFeedbackText();
        } else {
            if (actionResult != null) {
                string = actionResult.getFeedbackText();
            } else {
                string = this.a.getResources().getString(R.string.comment_replies_failed);
            }
            f fVar2 = this.c;
            if (fVar2 != null) {
                fVar2.b();
            }
        }
        Activity i = vv7.i(this.a);
        if (i != null) {
            ve7.g(i.findViewById(16908290), string, 0).f();
        }
    }

    public final void u(ServiceEndpoint serviceEndpoint, String str) {
        rx.c.K(new e(serviceEndpoint, str)).x0(q18.c).W(yh.c()).s0(new d(), new w3() { // from class: o.vv0
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.fragment.youtube.a.this.r((Throwable) obj);
            }
        });
    }

    public final void v() {
        this.m.setOnClickListener(new View$OnClickListenerC0410a());
        this.i.addTextChangedListener(new b());
        this.k.setOnClickListener(new c());
    }

    public void w() {
        String str;
        this.i.setText("");
        if (this.e) {
            str = ri0.B(this.b);
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            sb.append("@");
            sb.append(str);
            sb.append(" ");
            this.i.k(sb, false, 0, new lb6(this.a, this.a.getResources().getColor(R.color.background_block_selected_color), jk1.b(this.a, 2)));
        }
    }

    public void x() {
        this.h.setVisibility(0);
    }

    public void y(long j) {
        SpanEditText spanEditText = this.i;
        if (spanEditText != null) {
            xm3.f(spanEditText, j);
        }
    }

    public final void z() {
        this.m.setVisibility(0);
        this.l.setVisibility(0);
        this.k.setVisibility(8);
    }
}
