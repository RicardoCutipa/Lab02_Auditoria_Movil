package com.snaptube.premium.viewholder;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.premium.R;
import com.snaptube.premium.base.OutlineProviderReceiver;
import com.snaptube.premium.viewholder.CollectionAdsVideoContainerViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ax0;
import o.cr3;
import o.gu4;
import o.h53;
import o.iu4;
import o.iw0;
import o.km8;
import o.lv2;
import o.nf1;
import o.vc3;
import o.w32;
import o.wu4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class CollectionAdsVideoContainerViewHolder extends h53 {
    public static final b L = new b(null);
    public View J;
    public View K;

    /* loaded from: classes4.dex */
    public final class a extends km8 {
        public View H;
        public final /* synthetic */ CollectionAdsVideoContainerViewHolder I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollectionAdsVideoContainerViewHolder collectionAdsVideoContainerViewHolder, RxFragment rxFragment, View view, vc3 vc3Var) {
            super(rxFragment, view, vc3Var);
            cr3.f(rxFragment, "fragment");
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.I = collectionAdsVideoContainerViewHolder;
            view.setOutlineProvider(OutlineProviderReceiver.a.a());
            this.H = view.findViewById(R.id.iv_selected_video);
        }

        @Override // o.km8, o.kq4
        public int b1() {
            return R.menu.menu_cover_report;
        }

        @Override // o.kq4
        public void f1(View view) {
            cr3.f(view, "v");
        }

        @Override // o.km8, o.kq4, o.bw0, o.wu4, o.xc3
        public void m(Card card) {
            boolean z;
            super.m(card);
            View view = this.H;
            if (view != null) {
                VideoDetailInfo videoDetailInfo = this.C;
                int i = 0;
                if (videoDetailInfo != null) {
                    z = videoDetailInfo.v0;
                } else {
                    z = false;
                }
                if (!z) {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }

        @Override // o.bw0, android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            View view2 = this.A;
            if (view2 != null) {
                view2.performClick();
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionAdsVideoContainerViewHolder(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, 7);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        n1(12);
        View findViewById = view.findViewById(R.id.v_divider);
        cr3.e(findViewById, "view.findViewById(R.id.v_divider)");
        this.J = findViewById;
        View findViewById2 = view.findViewById(R.id.tv_view_more);
        cr3.e(findViewById2, "view.findViewById(R.id.tv_view_more)");
        this.K = findViewById2;
    }

    @Override // o.bw0, o.la3
    public boolean D() {
        iw0 h1 = h1();
        cr3.e(h1, PubnativeInsightCrashModel.ERROR_ADAPTER);
        iu4.Y(h1, 0L, 1, null);
        return true;
    }

    @Override // o.h53
    public iw0 l1() {
        iw0 iw0Var = new iw0((RxFragment) this.d.get(), V(), U());
        w32.b d = new w32.b().d(new ax0(V(), U()));
        vc3 U = U();
        cr3.e(U, "actionListener");
        iw0Var.D(d.e(U).c(1515, R.layout.card_collection_video, new lv2() { // from class: com.snaptube.premium.viewholder.CollectionAdsVideoContainerViewHolder$onCreateAdapter$1$1
            {
                super(3);
            }

            @Override // o.lv2
            @NotNull
            public final wu4 invoke(@Nullable RxFragment rxFragment, @NotNull View view, @Nullable gu4 gu4Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                CollectionAdsVideoContainerViewHolder collectionAdsVideoContainerViewHolder = CollectionAdsVideoContainerViewHolder.this;
                cr3.c(rxFragment);
                vc3 U2 = CollectionAdsVideoContainerViewHolder.this.U();
                cr3.e(U2, "actionListener");
                return new CollectionAdsVideoContainerViewHolder.a(collectionAdsVideoContainerViewHolder, rxFragment, view, U2);
            }
        }).a());
        return iw0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        if (r7.intValue() == 1) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    @Override // o.h53, o.bw0, o.wu4, o.xc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(com.wandoujia.em.common.protomodel.Card r7) {
        /*
            r6 = this;
            super.m(r7)
            android.view.View r0 = r6.J
            r1 = 0
            if (r7 == 0) goto L95
            r2 = 40005(0x9c45, float:5.6059E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r7 = o.li0.a(r7, r2)
            r2 = 0
            if (r7 == 0) goto L8e
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            o.ex3 r4 = o.ve6.b(r3)
            java.lang.Class r5 = java.lang.Boolean.TYPE
            o.ex3 r5 = o.ve6.b(r5)
            boolean r5 = o.cr3.a(r4, r5)
            if (r5 == 0) goto L37
            java.lang.Integer r7 = r7.intValue
            if (r7 != 0) goto L29
            goto L31
        L29:
            int r7 = r7.intValue()
            r2 = 1
            if (r7 != r2) goto L31
            goto L32
        L31:
            r2 = 0
        L32:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L8c
        L37:
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            o.ex3 r5 = o.ve6.b(r5)
            boolean r5 = o.cr3.a(r4, r5)
            if (r5 == 0) goto L46
            java.lang.Integer r2 = r7.intValue
            goto L8c
        L46:
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            o.ex3 r5 = o.ve6.b(r5)
            boolean r5 = o.cr3.a(r4, r5)
            if (r5 == 0) goto L55
            java.lang.String r2 = r7.stringValue
            goto L8c
        L55:
            java.lang.Class r5 = java.lang.Double.TYPE
            o.ex3 r5 = o.ve6.b(r5)
            boolean r5 = o.cr3.a(r4, r5)
            if (r5 == 0) goto L64
            java.lang.Double r2 = r7.doubleValue
            goto L8c
        L64:
            java.lang.Class r5 = java.lang.Long.TYPE
            o.ex3 r5 = o.ve6.b(r5)
            boolean r4 = o.cr3.a(r4, r5)
            if (r4 == 0) goto L73
            java.lang.Long r2 = r7.longValue
            goto L8c
        L73:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unknown class: "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r7.<init>(r3)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r7)
        L8c:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L8e:
            if (r2 == 0) goto L95
            boolean r7 = r2.booleanValue()
            goto L96
        L95:
            r7 = 0
        L96:
            r2 = 8
            if (r7 == 0) goto L9b
            goto L9d
        L9b:
            r1 = 8
        L9d:
            r0.setVisibility(r1)
            android.view.View r7 = r6.K
            r7.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.viewholder.CollectionAdsVideoContainerViewHolder.m(com.wandoujia.em.common.protomodel.Card):void");
    }
}
