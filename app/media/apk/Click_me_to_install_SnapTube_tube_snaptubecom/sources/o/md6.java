package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import com.google.android.material.snackbar.Snackbar;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.net.URISyntaxException;
import javax.inject.Inject;
/* loaded from: classes3.dex */
public class md6 extends bw0 {
    public Card y;
    @Inject
    bj2 z;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (md6.this.y != null && !TextUtils.isEmpty(md6.this.y.action)) {
                try {
                    Intent K = ri0.K(md6.this.y);
                    md6 md6Var = md6.this;
                    Context context = view.getContext();
                    md6 md6Var2 = md6.this;
                    md6Var.R(context, md6Var2, md6Var2.y, K);
                } catch (URISyntaxException e) {
                    e.printStackTrace();
                }
                Card card = md6.this.y;
                md6 md6Var3 = md6.this;
                mi0.j(card, md6Var3.h, md6Var3.Y(md6Var3.y));
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {

        /* loaded from: classes3.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                md6.this.z.d(Integer.toString(this.a));
                RxBus.d().i(new RxBus.d(1014));
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int hashCode = md6.this.y.hashCode();
            md6.this.z.a(Integer.toString(hashCode));
            RxBus.d().i(new RxBus.d(1013));
            ve7.f(view, R$string.not_interested_tips, 5000).c(R$string.undo, new a(hashCode)).a(new d()).f();
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void k(md6 md6Var);
    }

    /* loaded from: classes3.dex */
    public class d extends Snackbar.b {
        @Override // com.google.android.material.snackbar.Snackbar.b, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        /* renamed from: c */
        public void a(Snackbar snackbar, int i) {
            super.a(snackbar, i);
            if (i == 0 || i == 2 || i == 4) {
                md6.this.d1();
            }
        }

        public d() {
        }
    }

    public md6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        ((c) fb1.a(view.getContext())).k(this);
    }

    public final void d1() {
        CardAnnotation c2 = ri0.c(this.y, 20019);
        if (c2 == null) {
            return;
        }
        String str = c2.stringValue;
        if (!URLUtil.isValidUrl(str)) {
            return;
        }
        oe5.b(this.g, str);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        if (card != null && this.y != card) {
            this.y = card;
            super.m(card);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        view.setOnClickListener(new a());
        View findViewById = view.findViewById(R$id.close);
        if (findViewById != null) {
            findViewById.setOnClickListener(new b());
        }
    }
}
