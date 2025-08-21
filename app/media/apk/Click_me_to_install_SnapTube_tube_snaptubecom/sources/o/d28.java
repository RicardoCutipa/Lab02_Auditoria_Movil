package o;

import android.view.View;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public class d28 {
    public final RxFragment a;
    public final b b;
    public final String c;
    public final boolean d;

    /* loaded from: classes4.dex */
    public class a implements Callable {
        public final /* synthetic */ IYouTubeDataAdapter a;
        public final /* synthetic */ ServiceEndpoint b;

        public a(IYouTubeDataAdapter iYouTubeDataAdapter, ServiceEndpoint serviceEndpoint) {
            this.a = iYouTubeDataAdapter;
            this.b = serviceEndpoint;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(this.a.executeCommand(this.b));
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(Card card);

        void b(Card card);

        void c(Card card, boolean z, Button button, Button button2);
    }

    public d28(RxFragment rxFragment, b bVar, String str) {
        this.a = rxFragment;
        this.b = bVar;
        this.c = str;
        this.d = "from_comment".equals(str);
    }

    public final /* synthetic */ void c(boolean z, Card card, Button button, Button button2, View view, Boolean bool) {
        if (z) {
            g(card, button, button2, bool.booleanValue(), view);
        } else {
            f(card, button, button2, bool.booleanValue(), view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
        g(r13, r14, r15, false, r11);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ void d(android.view.View r11, boolean r12, com.wandoujia.em.common.protomodel.Card r13, com.snaptube.dataadapter.model.Button r14, com.snaptube.dataadapter.model.Button r15, java.lang.Throwable r16) {
        /*
            r10 = this;
            java.lang.String r0 = "ThumbClickAction"
            r1 = r16
            com.snaptube.util.ProductionEnv.logException(r0, r1)
            boolean r0 = o.w63.b(r16)
            if (r0 == 0) goto L2b
            r0 = r10
            com.trello.rxlifecycle.components.RxFragment r1 = r0.a
            boolean r1 = com.snaptube.ktx.fragment.FragmentKt.d(r1)
            if (r1 == 0) goto L2c
            android.content.Context r2 = r11.getContext()
            boolean r8 = com.snaptube.premium.youtube.YtbLoginStatusHelper.l()
            java.lang.String r9 = "youtube_other"
            r3 = 0
            r4 = 2131821826(0x7f110502, float:1.9276406E38)
            r5 = 1
            r6 = 0
            r7 = 0
            com.snaptube.premium.controller.DialogHelper.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L2c
        L2b:
            r0 = r10
        L2c:
            if (r12 == 0) goto L38
            r5 = 0
            r1 = r10
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r11
            r1.g(r2, r3, r4, r5, r6)
            goto L41
        L38:
            r5 = 0
            r1 = r10
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r11
            r1.f(r2, r3, r4, r5, r6)
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d28.d(android.view.View, boolean, com.wandoujia.em.common.protomodel.Card, com.snaptube.dataadapter.model.Button, com.snaptube.dataadapter.model.Button, java.lang.Throwable):void");
    }

    public void e(final Card card, final boolean z, final View view) {
        int i;
        boolean z2;
        ServiceEndpoint defaultServiceEndpoint;
        int i2 = 20054;
        if (z) {
            i = 20053;
        } else {
            i = 20054;
        }
        final Button button = (Button) ri0.t(card, i, Button.class);
        ih3 r = PhoenixApplication.B().b().r();
        if (r != null && r.d()) {
            if (YtbLoginStatusHelper.l()) {
                DialogHelper.b(this.a.getContext(), null, R.string.not_now, true, null, null, true, "youtube_other");
                return;
            } else if (button != null && button.getDisabled() != null && !button.getDisabled().booleanValue()) {
                if (button.getToggled() != null && button.getToggled().booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    defaultServiceEndpoint = button.getToggledServiceEndpoint();
                } else {
                    defaultServiceEndpoint = button.getDefaultServiceEndpoint();
                }
                if (z) {
                    sc9.s(ri0.B(card), ri0.h(card, 20024), z2, this.c);
                } else {
                    sc9.q(ri0.B(card), ri0.h(card, 20024), z2, this.c);
                }
                if (defaultServiceEndpoint == null) {
                    return;
                }
                IYouTubeDataAdapter s = PhoenixApplication.B().b().s();
                if (s == null) {
                    i(view);
                    return;
                }
                if (!z) {
                    i2 = 20053;
                }
                final Button button2 = (Button) ri0.t(card, i2, Button.class);
                j(button, button2);
                b bVar = this.b;
                if (bVar != null) {
                    bVar.c(card, z, button, button2);
                }
                rx.c.K(new a(s, defaultServiceEndpoint)).g(this.a.B2(FragmentEvent.DESTROY)).x0(q18.c).W(yh.c()).s0(new w3() { // from class: o.b28
                    @Override // o.w3
                    public final void call(Object obj) {
                        d28.this.c(z, card, button, button2, view, (Boolean) obj);
                    }
                }, new w3() { // from class: o.c28
                    @Override // o.w3
                    public final void call(Object obj) {
                        d28.this.d(view, z, card, button, button2, (Throwable) obj);
                    }
                });
                return;
            } else {
                i(view);
                return;
            }
        }
        NavigationManager.h1(this.a.getContext(), this.c);
    }

    public final void f(Card card, Button button, Button button2, boolean z, View view) {
        if (button != null && button2 != null) {
            h(z);
            sc9.r(ri0.B(card), ri0.h(card, 20024), !button.getToggled().booleanValue(), z, this.c);
            if (z) {
                Card.Builder newBuilder = card.newBuilder();
                CardAnnotation c = ri0.c(card, 20053);
                CardAnnotation c2 = ri0.c(card, 20054);
                newBuilder.annotation.remove(c);
                newBuilder.annotation.remove(c2);
                newBuilder.annotation.add(ei0.s(20054, d79.T1(button)));
                newBuilder.annotation.add(ei0.s(20053, d79.T1(button2)));
                this.b.a(newBuilder.build());
                return;
            }
            this.b.b(card);
        }
    }

    public final void g(Card card, Button button, Button button2, boolean z, View view) {
        if (button != null && button2 != null) {
            h(z);
            sc9.t(ri0.B(card), ri0.h(card, 20024), !button.getToggled().booleanValue(), z, this.c);
            if (z) {
                Card.Builder newBuilder = card.newBuilder();
                CardAnnotation c = ri0.c(card, 20053);
                CardAnnotation c2 = ri0.c(card, 20054);
                newBuilder.annotation.remove(c);
                newBuilder.annotation.remove(c2);
                newBuilder.annotation.add(ei0.s(20053, d79.T1(button)));
                newBuilder.annotation.add(ei0.s(20054, d79.T1(button2)));
                this.b.a(newBuilder.build());
                return;
            }
            this.b.b(card);
        }
    }

    public final void h(boolean z) {
        RxFragment rxFragment = this.a;
        if (rxFragment != null && rxFragment.getContext() != null && !z) {
            q48.l(this.a.getContext(), R.string.toast_operation_failed);
        }
    }

    public final void i(View view) {
        q48.l(view.getContext(), R.string.tip_error_system_busy);
    }

    public final void j(Button button, Button button2) {
        boolean z;
        if (button != null) {
            if (button.getToggled() != null && !button.getToggled().booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            button.setToggled(Boolean.valueOf(!z));
            if (button2 != null && !z) {
                button2.setToggled(Boolean.FALSE);
            }
        }
    }
}
