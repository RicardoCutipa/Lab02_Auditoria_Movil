package o;

import android.view.View;
import rx.c;
/* loaded from: classes2.dex */
public final class hs8 implements c.a {
    public final View a;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ nr7 a;

        public a(nr7 nr7Var) {
            this.a = nr7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.a.isUnsubscribed()) {
                this.a.onNext(null);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends mh4 {
        public b() {
        }

        @Override // o.mh4
        public void a() {
            hs8.this.a.setOnClickListener(null);
        }
    }

    public hs8(View view) {
        this.a = view;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        a26.b();
        this.a.setOnClickListener(new a(nr7Var));
        nr7Var.add(new b());
    }
}
