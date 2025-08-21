package com.snaptube.premium.mixed_list.view.card;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.multiselect.MultiSelectDownloadFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import o.ca3;
import o.cr3;
import o.dd8;
import o.f70;
import o.gu4;
import o.hb9;
import o.j24;
import o.kq4;
import o.li0;
import o.ri0;
import o.tu2;
import o.vc3;
import o.vu0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class YoutubeShortsContentViewHolder extends kq4 implements ca3 {
    public final View C;
    public final TextView D;
    public final ImageView E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YoutubeShortsContentViewHolder(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.C = view;
        View findViewById = view.findViewById(R.id.tv_views);
        cr3.e(findViewById, "view.findViewById(R.id.tv_views)");
        this.D = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.cover);
        cr3.e(findViewById2, "view.findViewById(R.id.cover)");
        this.E = (ImageView) findViewById2;
    }

    private final boolean p1() {
        String str;
        Card card = this.r;
        if (card != null) {
            str = li0.c(card);
        } else {
            str = null;
        }
        if (cr3.a(str, "search_all") && hb9.p(V())) {
            return true;
        }
        return false;
    }

    @Override // o.wu4
    public String Y(Card card) {
        return ri0.m(card);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        if (r6.intValue() == 1) goto L11;
     */
    @Override // o.kq4, o.bw0, o.wu4, o.xc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(com.wandoujia.em.common.protomodel.Card r6) {
        /*
            r5 = this;
            super.m(r6)
            android.widget.TextView r0 = r5.D
            r1 = 0
            if (r6 == 0) goto L8a
            r2 = 20041(0x4e49, float:2.8083E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r6 = o.li0.a(r6, r2)
            if (r6 == 0) goto L8a
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            o.ex3 r3 = o.ve6.b(r2)
            java.lang.Class r4 = java.lang.Boolean.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L35
            java.lang.Integer r6 = r6.intValue
            if (r6 != 0) goto L27
            goto L2f
        L27:
            int r6 = r6.intValue()
            r1 = 1
            if (r6 != r1) goto L2f
            goto L30
        L2f:
            r1 = 0
        L30:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L88
        L35:
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L44
            java.lang.Integer r1 = r6.intValue
            goto L88
        L44:
            o.ex3 r4 = o.ve6.b(r2)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L51
            java.lang.String r1 = r6.stringValue
            goto L88
        L51:
            java.lang.Class r4 = java.lang.Double.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L60
            java.lang.Double r1 = r6.doubleValue
            goto L88
        L60:
            java.lang.Class r4 = java.lang.Long.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r3 = o.cr3.a(r3, r4)
            if (r3 == 0) goto L6f
            java.lang.Long r1 = r6.longValue
            goto L88
        L6f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unknown class: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r6.<init>(r2)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r6)
        L88:
            java.lang.String r1 = (java.lang.String) r1
        L8a:
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.mixed_list.view.card.YoutubeShortsContentViewHolder.m(com.wandoujia.em.common.protomodel.Card):void");
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        if (TextUtils.equals("youtube_foryou", ri0.u(this.r))) {
            ViewAnimatorHelper.s(activity, imageView, view, str, bitmap, new tu2() { // from class: com.snaptube.premium.mixed_list.view.card.YoutubeShortsContentViewHolder$startDownloadAnim$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m152invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m152invoke() {
                    WeakReference weakReference;
                    f70 f70Var2 = f70.this;
                    weakReference = this.d;
                    f70Var2.c((j24) weakReference.get());
                }
            });
        } else {
            ViewAnimatorHelper.n(imageView, view, str, bitmap, new tu2() { // from class: com.snaptube.premium.mixed_list.view.card.YoutubeShortsContentViewHolder$startDownloadAnim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m153invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m153invoke() {
                    WeakReference weakReference;
                    f70 f70Var2 = f70.this;
                    weakReference = this.d;
                    f70Var2.c((j24) weakReference.get());
                }
            });
        }
    }

    @Override // o.bw0, android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        FragmentActivity fragmentActivity;
        RxFragment rxFragment = (RxFragment) this.d.get();
        if (rxFragment != null) {
            fragmentActivity = rxFragment.getActivity();
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null && !fragmentActivity.isFinishing() && fragmentActivity.getLifecycle().b() != Lifecycle.State.DESTROYED && p1()) {
            ArrayList arrayList = new ArrayList();
            Card card = this.r;
            cr3.e(card, "card");
            arrayList.add(card);
            MultiSelectDownloadFragment.a aVar = MultiSelectDownloadFragment.n;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            cr3.e(supportFragmentManager, "activity.supportFragmentManager");
            aVar.b(supportFragmentManager, q1(), arrayList, "search_all");
            return true;
        }
        return true;
    }

    public final List q1() {
        RecyclerView.Adapter adapter = X().getAdapter();
        List list = null;
        if (adapter != null) {
            if (!(adapter instanceof gu4)) {
                adapter = null;
            }
            gu4 gu4Var = (gu4) adapter;
            if (gu4Var != null) {
                list = gu4Var.t();
            }
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Integer num = ((Card) obj).cardId;
                if (num != null && num.intValue() == 1209) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return vu0.j();
    }

    @Override // o.ca3
    public ImageView v() {
        return this.E;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
        if (r1 != null) goto L29;
     */
    @Override // o.bw0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent y0(android.content.Intent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "intent"
            o.cr3.f(r9, r0)
            java.lang.String r0 = "pos"
            java.lang.String r0 = r9.getStringExtra(r0)
            java.lang.String r1 = "search_all"
            boolean r0 = o.cr3.a(r0, r1)
            if (r0 == 0) goto L89
            java.lang.String r0 = r8.Z()
            androidx.recyclerview.widget.RecyclerView r1 = r8.X()
            if (r1 == 0) goto L64
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r1.getAdapter()
            if (r1 == 0) goto L64
            boolean r2 = r1 instanceof o.gu4
            if (r2 == 0) goto L28
            goto L29
        L28:
            r1 = 0
        L29:
            o.gu4 r1 = (o.gu4) r1
            if (r1 == 0) goto L64
            java.util.List r1 = r1.t()
            if (r1 == 0) goto L64
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
            r3 = 0
        L3d:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r1.next()
            int r5 = r3 + 1
            if (r3 >= 0) goto L4e
            o.vu0.s()
        L4e:
            r6 = r4
            com.wandoujia.em.common.protomodel.Card r6 = (com.wandoujia.em.common.protomodel.Card) r6
            int r6 = r8.getAdapterPosition()
            if (r3 < r6) goto L5a
            r2.add(r4)
        L5a:
            r3 = r5
            goto L3d
        L5c:
            java.util.List r1 = kotlin.collections.CollectionsKt___CollectionsKt.M0(r2)
            if (r1 == 0) goto L64
        L62:
            r4 = r1
            goto L6a
        L64:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            goto L62
        L6a:
            o.t34 r7 = new o.t34
            java.lang.String r1 = "key"
            o.cr3.e(r0, r1)
            int r5 = r8.getAdapterPosition()
            java.lang.String r6 = ""
            java.lang.String r3 = ""
            r1 = r7
            r2 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            o.zt7 r1 = o.zt7.a
            r1.d(r0, r7)
            java.lang.String r1 = "key.sync_list.shorts_play"
            r9.putExtra(r1, r0)
            return r9
        L89:
            android.content.Intent r9 = super.y0(r9)
            java.lang.String r0 = "super.interceptIntent(intent)"
            o.cr3.e(r9, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.mixed_list.view.card.YoutubeShortsContentViewHolder.y0(android.content.Intent):android.content.Intent");
    }
}
