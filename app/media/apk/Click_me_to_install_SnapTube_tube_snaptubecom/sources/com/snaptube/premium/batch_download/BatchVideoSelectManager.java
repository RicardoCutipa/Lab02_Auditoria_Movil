package com.snaptube.premium.batch_download;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.batch_download.a;
import com.snaptube.premium.batch_download.b;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.whatsapp.WhatsAppStatusActivity;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.c;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import o.e93;
import o.g93;
import o.hb9;
import o.i24;
import o.j24;
import o.jk1;
import o.pn0;
import o.pu2;
import o.q18;
import o.qr7;
import o.r10;
import o.ri0;
import o.uq8;
import o.vv7;
import o.w3;
import o.wu4;
import o.yh;
import o.z19;
/* loaded from: classes4.dex */
public class BatchVideoSelectManager implements i24 {
    public Dialog c;
    public e93 d;
    public FABBatchDownload e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public String k;
    public String l;
    public String m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f423o;
    public qr7 r;
    public final List a = new ArrayList();
    public boolean j = false;
    public boolean p = false;
    public final View.OnClickListener q = new a();
    public Format b = new Format.Builder(YoutubeCodec.MP4_1080P).a();

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id != R.id.iv_batch_download_close) {
                if (id == R.id.ll_batch_download) {
                    BatchVideoSelectManager.this.W();
                    BatchVideoSelectManager.this.D0();
                    return;
                }
                return;
            }
            BatchVideoSelectManager.this.S(null, null);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ DialogInterface.OnClickListener a;

        public b(DialogInterface.OnClickListener onClickListener) {
            this.a = onClickListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface.OnClickListener onClickListener = this.a;
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ DialogInterface.OnClickListener a;

        public c(DialogInterface.OnClickListener onClickListener) {
            this.a = onClickListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            BatchVideoSelectManager.this.N();
            DialogInterface.OnClickListener onClickListener = this.a;
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements DialogInterface.OnDismissListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            BatchVideoSelectManager.this.c = null;
        }
    }

    /* loaded from: classes4.dex */
    public class e implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ uq8 a;

        public e(uq8 uq8Var) {
            this.a = uq8Var;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            BatchVideoSelectManager.this.e.getViewTreeObserver().removeOnPreDrawListener(this);
            BatchVideoSelectManager.this.V(this.a);
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public class f implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ ImageView a;

        public f(ImageView imageView) {
            this.a = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Point point = (Point) valueAnimator.getAnimatedValue();
            this.a.setX(point.x);
            this.a.setY(point.y);
        }
    }

    /* loaded from: classes4.dex */
    public class g implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ ImageView a;

        public g(ImageView imageView) {
            this.a = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float f = 1.0f - animatedFraction;
            this.a.setScaleX(f);
            this.a.setScaleY(f);
            if (animatedFraction >= 0.9d) {
                BatchVideoSelectManager batchVideoSelectManager = BatchVideoSelectManager.this;
                batchVideoSelectManager.C0(batchVideoSelectManager.e);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class h extends AnimatorListenerAdapter {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ FrameLayout b;

        public h(ImageView imageView, FrameLayout frameLayout) {
            this.a = imageView;
            this.b = frameLayout;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.b.removeView(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.a.setPivotX(0.5f);
            this.a.setPivotY(0.5f);
        }
    }

    public static FABBatchDownload Z(Activity activity) {
        FABBatchDownload fABBatchDownload = null;
        if (!vv7.U(activity)) {
            return null;
        }
        for (Fragment fragment : ((FragmentActivity) activity).getSupportFragmentManager().getFragments()) {
            if (FragmentKt.d(fragment)) {
                if (fragment instanceof a.InterfaceC0403a) {
                    fABBatchDownload = ((a.InterfaceC0403a) fragment).z1();
                }
                if (fABBatchDownload == null) {
                    Iterator<Fragment> it2 = fragment.getChildFragmentManager().getFragments().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Fragment next = it2.next();
                        if (next instanceof a.InterfaceC0403a) {
                            fABBatchDownload = ((a.InterfaceC0403a) next).z1();
                            break;
                        }
                    }
                }
                if (fABBatchDownload != null) {
                    break;
                }
            }
        }
        if (fABBatchDownload == null && (activity instanceof a.InterfaceC0403a)) {
            return ((a.InterfaceC0403a) activity).z1();
        }
        return fABBatchDownload;
    }

    public static FABBatchDownload b0(Activity activity, com.snaptube.premium.batch_download.a aVar) {
        if (!vv7.U(activity)) {
            return null;
        }
        if (aVar instanceof a.InterfaceC0403a) {
            return ((a.InterfaceC0403a) aVar).z1();
        }
        return Z(activity);
    }

    public static /* synthetic */ int m0(com.snaptube.premium.batch_download.b bVar, com.snaptube.premium.batch_download.b bVar2) {
        return bVar.k() - bVar2.k();
    }

    public void A0(String str, String str2) {
        this.m = str;
        this.l = str2;
    }

    public void B0(String str, String str2) {
        this.n = str;
        this.f423o = str2;
    }

    public void C() {
        N();
    }

    public final void C0(View view) {
        if (view.getAnimation() != null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, jk1.b(view.getContext(), 10));
        translateAnimation.setDuration(100L);
        translateAnimation.setRepeatCount(1);
        translateAnimation.setRepeatMode(2);
        translateAnimation.setFillAfter(false);
        view.startAnimation(translateAnimation);
    }

    public final void D0() {
        new ReportPropertyBuilder().setEventName("Click").setAction("fab_batch_download_btn").setProperty("batch_download_count", Integer.valueOf(f0())).setProperty("position_source", e0()).reportEvent();
    }

    public void E0(Activity activity, com.snaptube.premium.batch_download.a aVar) {
        if (activity == null) {
            return;
        }
        k0(activity, aVar);
        if (this.e == null) {
            return;
        }
        if (this.d == null) {
            this.d = new r10(activity, this);
        }
        if (activity instanceof g93) {
            ((g93) activity).h(this.d);
        }
        F0(f0());
    }

    public final void F0(int i) {
        if (this.e == null) {
            return;
        }
        if (i > 0) {
            v0();
            x0(this.e, true);
            if (!this.j) {
                this.j = true;
                ChooseFormatAdRewardViewModel.j.d();
            }
            this.e.h(String.format(this.e.getResources().getString(R.string.batch_download_count), Integer.valueOf(i)));
        } else {
            w0();
            x0(this.e, false);
        }
        this.e.g(i);
        this.e.setDownloadButtonClickListener(this.q);
        this.e.setCloseButtonClickListener(this.q);
    }

    public void N() {
        this.a.clear();
        r0();
    }

    public void S(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        Dialog dialog = this.c;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        com.wandoujia.base.view.c a2 = new c.e(this.e.getContext()).m(R.string.close_batch_download_title).f(R.string.close_batch_download).k(R.string.quit_setting, new c(onClickListener)).h(R.string.stay, new b(onClickListener2)).a();
        this.c = a2;
        a2.setOnDismissListener(new d());
        this.c.show();
    }

    public boolean T(Card card) {
        if (h0(card) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(o.uq8 r13) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.batch_download.BatchVideoSelectManager.V(o.uq8):void");
    }

    public final void W() {
        Activity i = vv7.i(this.e.getContext());
        if (i instanceof WhatsAppStatusActivity) {
            X();
            return;
        }
        ArrayList<Card> arrayList = new ArrayList(this.a.size());
        for (com.snaptube.premium.batch_download.b bVar : this.a) {
            arrayList.add(bVar.g());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Card card : arrayList) {
            arrayList2.add(ri0.E(card));
        }
        new pn0.a().b(new pn0.b().b(arrayList, arrayList2.size()).e(d0()).a()).c(new pn0.c().m(this.k).h(true).o(this.f423o)).f(arrayList2, true, i);
    }

    public void X() {
        for (com.snaptube.premium.batch_download.b bVar : this.a) {
            z19.a(PhoenixApplication.y(), bVar.g(), false, "wa_settings");
        }
        C();
        new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "download whatsapp media from batch").setProperty("card_id", 3002).reportEvent();
    }

    public final String d0() {
        ArrayList arrayList = new ArrayList(this.a);
        Collections.sort(arrayList, new Comparator() { // from class: o.p80
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m0;
                m0 = BatchVideoSelectManager.m0((com.snaptube.premium.batch_download.b) obj, (com.snaptube.premium.batch_download.b) obj2);
                return m0;
            }
        });
        if (!arrayList.isEmpty()) {
            return ((com.snaptube.premium.batch_download.b) arrayList.get(arrayList.size() - 1)).l();
        }
        return null;
    }

    public String e0() {
        return this.k;
    }

    public int f0() {
        return this.a.size();
    }

    public final String g0(String str) {
        if (hb9.B(str)) {
            return hb9.k(str);
        }
        return str;
    }

    public final com.snaptube.premium.batch_download.b h0(Card card) {
        if (this.a.isEmpty()) {
            return null;
        }
        String E = ri0.E(card);
        String g0 = g0(E);
        if (TextUtils.isEmpty(g0)) {
            g0 = g0(E);
        }
        if (TextUtils.isEmpty(g0)) {
            return null;
        }
        for (com.snaptube.premium.batch_download.b bVar : this.a) {
            if (TextUtils.equals(g0, g0(ri0.E(bVar.g())))) {
                return bVar;
            }
        }
        return null;
    }

    public List i0() {
        return this.a;
    }

    public final com.snaptube.premium.batch_download.b j0(List list, Card card) {
        String l = z19.l(card);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.snaptube.premium.batch_download.b bVar = (com.snaptube.premium.batch_download.b) it2.next();
            if (TextUtils.equals(l, z19.l(bVar.g()))) {
                return bVar;
            }
        }
        return null;
    }

    public final void k0(Activity activity, com.snaptube.premium.batch_download.a aVar) {
        if (this.e == null && activity != null) {
            this.e = b0(activity, aVar);
        }
    }

    public boolean l0(Card card) {
        if (j0(this.a, card) != null) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ Boolean n0(RxBus.d dVar) {
        return Boolean.valueOf(this.p);
    }

    public final /* synthetic */ void o0(RxBus.d dVar) {
        N();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.r = RxBus.d().c(1114).C(new pu2() { // from class: o.n80
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean n0;
                n0 = BatchVideoSelectManager.this.n0((RxBus.d) obj);
                return n0;
            }
        }).W(yh.c()).r0(new w3() { // from class: o.o80
            @Override // o.w3
            public final void call(Object obj) {
                BatchVideoSelectManager.this.o0((RxBus.d) obj);
            }
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        qr7 qr7Var = this.r;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.r.unsubscribe();
        }
    }

    public final void r0() {
        s0(null);
    }

    public boolean s(Card card, uq8 uq8Var, wu4 wu4Var) {
        String E = ri0.E(card);
        String B = ri0.B(card);
        if (TextUtils.isEmpty(E) || TextUtils.isEmpty(B) || h0(card) != null) {
            return false;
        }
        b.a g2 = com.snaptube.premium.batch_download.b.m().f(card).g(this.b);
        if (wu4Var != null) {
            g2.h(wu4Var.getLayoutPosition());
            g2.i(wu4Var.Z());
        }
        this.a.add(g2.e());
        if (uq8Var != null) {
            s0(uq8Var);
            return true;
        }
        return true;
    }

    public final void s0(uq8 uq8Var) {
        RxBus.d().g(1058, uq8Var);
        F0(f0());
        if (uq8Var != null) {
            t(uq8Var);
        }
    }

    public final void t(uq8 uq8Var) {
        FABBatchDownload fABBatchDownload = this.e;
        if (fABBatchDownload == null) {
            return;
        }
        if (fABBatchDownload.getWidth() == 0) {
            this.e.getViewTreeObserver().addOnPreDrawListener(new e(uq8Var));
            this.e.setVisibility(0);
            return;
        }
        V(uq8Var);
    }

    public void t0(Card card) {
        u0(card, true);
    }

    public void u0(Card card, boolean z) {
        if (card == null) {
            return;
        }
        String g0 = g0(ri0.E(card));
        if (TextUtils.isEmpty(g0)) {
            return;
        }
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(g0, g0(ri0.E(((com.snaptube.premium.batch_download.b) it2.next()).g())))) {
                it2.remove();
                if (z) {
                    r0();
                    return;
                }
                return;
            }
        }
    }

    public void v0() {
        if (f0() <= 0) {
            return;
        }
        if (this.f && !this.h) {
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            reportPropertyBuilder.setEventName("Click").setProperty("action", "click_add_to_download_list").setProperty("position_source", this.k);
            reportPropertyBuilder.reportEvent();
            this.h = true;
        }
        if (this.g && !this.i) {
            ReportPropertyBuilder reportPropertyBuilder2 = new ReportPropertyBuilder();
            reportPropertyBuilder2.setEventName("Click").setProperty("action", "press_add_to_download_list").setProperty("position_source", this.k);
            reportPropertyBuilder2.reportEvent();
            this.i = true;
        }
    }

    public final void w0() {
        this.f = false;
        this.h = false;
        this.g = false;
        this.i = false;
        this.j = false;
    }

    public final void x0(final FABBatchDownload fABBatchDownload, final boolean z) {
        if (fABBatchDownload == null) {
            return;
        }
        if (fABBatchDownload.getVisibility() == 0 && !z) {
            q18.c(new Runnable() { // from class: o.l80
                @Override // java.lang.Runnable
                public final void run() {
                    BatchVideoSelectManager.this.p0(fABBatchDownload, z);
                }
            });
        } else if (fABBatchDownload.getVisibility() != 0 && z) {
            q18.c(new Runnable() { // from class: o.m80
                @Override // java.lang.Runnable
                public final void run() {
                    BatchVideoSelectManager.this.q0(fABBatchDownload, z);
                }
            });
        }
    }

    public void y(Activity activity, com.snaptube.premium.batch_download.a aVar) {
        if (!vv7.U(activity)) {
            this.p = false;
            return;
        }
        this.p = true;
        if (activity instanceof j24) {
            ((j24) activity).getLifecycle().a(this);
        }
        k0(activity, aVar);
        if (aVar == null) {
            if (activity instanceof g93) {
                ((g93) activity).h(null);
            }
            x0(this.e, false);
            return;
        }
        E0(activity, aVar);
    }

    /* renamed from: y0 */
    public final void q0(FABBatchDownload fABBatchDownload, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        fABBatchDownload.setVisibility(i);
        fABBatchDownload.clearAnimation();
    }

    public void z0(FABBatchDownload fABBatchDownload) {
        this.e = fABBatchDownload;
    }
}
