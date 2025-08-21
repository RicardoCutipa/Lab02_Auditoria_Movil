package o;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.model.SubscribeButton;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.b;
import com.wandoujia.em.common.protomodel.Card;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public class lr7 {

    /* loaded from: classes4.dex */
    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ Card b;
        public final /* synthetic */ SubscribeButton c;

        public b(Activity activity, Card card, SubscribeButton subscribeButton) {
            this.a = activity;
            this.b = card;
            this.c = subscribeButton;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            Activity activity = this.a;
            Card card = this.b;
            SubscribeButton subscribeButton = this.c;
            lr7.j(activity, card, subscribeButton, subscribeButton.getUnsubscribeEndpoint());
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Callable {
        public final /* synthetic */ IYouTubeDataAdapter a;
        public final /* synthetic */ ServiceEndpoint b;

        public c(IYouTubeDataAdapter iYouTubeDataAdapter, ServiceEndpoint serviceEndpoint) {
            this.a = iYouTubeDataAdapter;
            this.b = serviceEndpoint;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(this.a.executeCommand(this.b));
        }
    }

    public static boolean d(Context context, Intent intent, Card card) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = "";
        }
        if (context == null || card == null || !"phoenix.intent.action.SUBSCRIBE".equals(str)) {
            return false;
        }
        e(context, card);
        return true;
    }

    public static void e(Context context, Card card) {
        SubscribeButton subscribeButton = (SubscribeButton) ri0.t(card, 20055, SubscribeButton.class);
        Activity i = vv7.i(context);
        if (i != null && !f(String.valueOf(card.cardId), i) && subscribeButton != null && subscribeButton.isEnabled()) {
            if (YtbLoginStatusHelper.l()) {
                DialogHelper.b(context, null, R.string.not_now, true, null, null, true, "youtube_other");
            } else if (!subscribeButton.isSubscribed()) {
                j(i, card, subscribeButton, subscribeButton.getSubscribeEndpoint());
            } else {
                String h = ri0.h(card, 20024);
                if (h == null) {
                    h = "";
                }
                new b.a(vv7.i(i)).g(i.getString(R.string.dialog_subscription_content, h)).k(R.string.dialog_subscription_ok, new b(i, card, subscribeButton)).h(R.string.dialog_subscription_cancel, new a()).p();
            }
        }
    }

    public static boolean f(String str, Context context) {
        ih3 r = PhoenixApplication.B().b().r();
        if (r != null && r.d()) {
            return false;
        }
        NavigationManager.h1(context, str);
        return true;
    }

    public static /* synthetic */ void g(Activity activity, Card card, SubscribeButton subscribeButton, boolean z, Boolean bool) {
        int i;
        Card i2 = i(activity, card, subscribeButton, bool.booleanValue());
        boolean booleanValue = bool.booleanValue();
        RxBus d = RxBus.d();
        if (z) {
            i = 1069;
        } else {
            i = 1070;
        }
        d.i(new RxBus.d(i, booleanValue ? 1 : 0, booleanValue ? 1 : 0, card, i2));
    }

    public static /* synthetic */ void h(Activity activity, Card card, SubscribeButton subscribeButton, boolean z, Throwable th) {
        int i;
        if (w63.b(th) && activity != null && !activity.isFinishing()) {
            DialogHelper.b(activity, null, R.string.not_now, true, null, null, YtbLoginStatusHelper.l(), "youtube_other");
        }
        ProductionEnv.throwExceptForDebugging(th);
        i(activity, card, subscribeButton, false);
        RxBus d = RxBus.d();
        if (z) {
            i = 1069;
        } else {
            i = 1070;
        }
        d.i(new RxBus.d(i, 0, 0, card, card));
    }

    public static Card i(Context context, Card card, SubscribeButton subscribeButton, boolean z) {
        int i;
        if (subscribeButton == null) {
            return card;
        }
        if (subscribeButton.isSubscribed()) {
            i = R.string.toast_subscription_added;
        } else {
            i = R.string.toast_subscription_removed;
        }
        if (!z) {
            i = R.string.toast_operation_failed;
        }
        q48.l(context, i);
        sc9.p(ri0.B(card), ri0.h(card, 20024), !subscribeButton.isSubscribed(), z);
        if (z) {
            Card.Builder newBuilder = card.newBuilder();
            newBuilder.annotation.remove(ri0.c(card, 20055));
            newBuilder.annotation.remove(ri0.c(card, 20040));
            newBuilder.annotation.add(ei0.s(20055, d79.T1(subscribeButton)));
            newBuilder.annotation.add(ei0.o(20040, subscribeButton.isSubscribed() ? 1 : 0));
            return newBuilder.build();
        }
        return card;
    }

    public static void j(final Activity activity, final Card card, final SubscribeButton subscribeButton, ServiceEndpoint serviceEndpoint) {
        IYouTubeDataAdapter s;
        if (serviceEndpoint == null || (s = PhoenixApplication.B().b().s()) == null) {
            return;
        }
        sc9.o(ri0.B(card), ri0.h(card, 20024), subscribeButton.isSubscribed());
        final boolean isSubscribed = subscribeButton.isSubscribed();
        subscribeButton.setSubscribed(!isSubscribed);
        RxBus.d().i(new RxBus.d(1071, 0, 0, card, subscribeButton));
        rx.c.K(new c(s, serviceEndpoint)).x0(q18.c).W(yh.c()).s0(new w3() { // from class: o.jr7
            @Override // o.w3
            public final void call(Object obj) {
                lr7.g(activity, card, subscribeButton, isSubscribed, (Boolean) obj);
            }
        }, new w3() { // from class: o.kr7
            @Override // o.w3
            public final void call(Object obj) {
                lr7.h(activity, card, subscribeButton, isSubscribed, (Throwable) obj);
            }
        });
    }
}
