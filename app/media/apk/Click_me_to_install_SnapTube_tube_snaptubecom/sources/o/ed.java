package o;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.PageType;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class ed extends wu4 implements View.OnClickListener {
    public final Card m;
    public final Context n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f552o;
    @Inject
    ih3 p;
    public uv0 q;
    public EditText r;
    public ImageView s;
    public ImageView t;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NavigationManager.h1(ed.this.n, "from_comment");
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void D(ed edVar);
    }

    public ed(RxFragment rxFragment, View view, vc3 vc3Var, Card card) {
        this(rxFragment, view, vc3Var, card, false);
    }

    private Intent g0() {
        Intent intent = new Intent("phoenix.intent.action.comment.show_input");
        intent.putExtra("intent_type", !this.f552o ? 1 : 0);
        intent.putExtra("intent_show_name", this.f552o);
        return intent;
    }

    public final void h0() {
        String str;
        t69 f = this.p.f();
        if (f != null) {
            str = f.d();
        } else {
            str = "";
        }
        this.f.d(W()).o(str).d(true).j(R.drawable.icon_default_avatar).g(this.s);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        h0();
        this.r.setKeyListener(null);
        this.r.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.itemView.setOnClickListener(this);
        this.t.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Button button;
        if (!this.p.d()) {
            NavigationManager.h1(this.n, "from_comment");
            q48.l(PhoenixApplication.y(), R.string.tip_reply_error_by_login);
            return;
        }
        Card card = this.m;
        if (card == null) {
            return;
        }
        if (this.f552o) {
            button = (Button) ri0.t(card, 20066, Button.class);
        } else {
            button = (Button) ri0.t(card, 20069, Button.class);
        }
        if (button == null) {
            return;
        }
        if (button.getDefaultNavigationEndpoint() != null && button.getDefaultNavigationEndpoint().getType() == PageType.CREATE_CHANNEL) {
            ve7.f(view, R.string.tip_reply_error_by_channel, -1).c(R.string.login, new a()).f();
            return;
        }
        if (this.f552o) {
            xv0.b();
        } else {
            xv0.a();
        }
        this.q.y(new tv0(this.m, g0()));
    }

    @Override // o.xc3
    public void s(int i, View view) {
        int i2;
        this.s = (ImageView) view.findViewById(R.id.source_icon);
        EditText editText = (EditText) view.findViewById(R.id.et_input_message);
        this.r = editText;
        if (this.f552o) {
            i2 = R.string.comment_replies_hint;
        } else {
            i2 = R.string.add_a_comment;
        }
        editText.setText(i2);
        this.t = (ImageView) view.findViewById(R.id.comment_send);
    }

    public ed(RxFragment rxFragment, View view, vc3 vc3Var, Card card, boolean z) {
        super(rxFragment, view, vc3Var);
        FragmentActivity activity = rxFragment.getActivity();
        this.n = activity;
        this.m = card;
        this.f552o = z;
        ((b) fb1.a(activity)).D(this);
        this.q = uv0.s(rxFragment);
    }
}
