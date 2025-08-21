package com.snaptube.search.view.viewholder;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
import java.lang.ref.WeakReference;
import o.ca3;
import o.cr3;
import o.d88;
import o.dd8;
import o.f70;
import o.hi6;
import o.j24;
import o.kb0;
import o.kb8;
import o.ri0;
import o.rj0;
import o.tu2;
import o.vc3;
import o.y91;
import o.yy6;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class SearchPlayListHeroViewHolder extends yy6 implements ca3 {
    public final ImageView A;
    public final ImageView B;
    public final int C;

    /* loaded from: classes4.dex */
    public static final class a extends y91 {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            ((hi6) ((hi6) com.bumptech.glide.a.w(SearchPlayListHeroViewHolder.this.B).t(drawable).r0(new kb0(1, 10))).o0(true)).H0(SearchPlayListHeroViewHolder.this.B);
            ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(SearchPlayListHeroViewHolder.this.A).t(drawable).r0(new rj0())).m(ri0.k(0))).o0(true)).H0(SearchPlayListHeroViewHolder.this.A);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            SearchPlayListHeroViewHolder.this.A.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPlayListHeroViewHolder(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "rxFragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        View findViewById = view.findViewById(R.id.iv_cover);
        cr3.e(findViewById, "view.findViewById<ImageView>(R.id.iv_cover)");
        this.A = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.iv_cover_bg);
        cr3.e(findViewById2, "view.findViewById<ImageView>(R.id.iv_cover_bg)");
        this.B = (ImageView) findViewById2;
        this.C = kb8.a(V(), 84);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
        if (r6.intValue() == 1) goto L11;
     */
    @Override // o.yy6, o.qz6, o.bw0, o.wu4, o.xc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(com.wandoujia.em.common.protomodel.Card r6) {
        /*
            r5 = this;
            super.m(r6)
            r0 = 0
            r1 = 0
            if (r6 == 0) goto L89
            r2 = 20002(0x4e22, float:2.8029E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r6 = o.li0.a(r6, r2)
            if (r6 == 0) goto L89
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            o.ex3 r3 = o.ve6.b(r2)
            java.lang.Class r4 = java.lang.Boolean.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L34
            java.lang.Integer r6 = r6.intValue
            if (r6 != 0) goto L26
            goto L2e
        L26:
            int r6 = r6.intValue()
            r1 = 1
            if (r6 != r1) goto L2e
            goto L2f
        L2e:
            r1 = 0
        L2f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L87
        L34:
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L43
            java.lang.Integer r1 = r6.intValue
            goto L87
        L43:
            o.ex3 r4 = o.ve6.b(r2)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L50
            java.lang.String r1 = r6.stringValue
            goto L87
        L50:
            java.lang.Class r4 = java.lang.Double.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L5f
            java.lang.Double r1 = r6.doubleValue
            goto L87
        L5f:
            java.lang.Class r4 = java.lang.Long.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r3 = o.cr3.a(r3, r4)
            if (r3 == 0) goto L6e
            java.lang.Long r1 = r6.longValue
            goto L87
        L6e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unknown class: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r6.<init>(r2)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r6)
        L87:
            java.lang.String r1 = (java.lang.String) r1
        L89:
            android.widget.ImageView r6 = r5.A
            o.ti6 r6 = com.bumptech.glide.a.w(r6)
            o.hi6 r6 = r6.y(r1)
            int r0 = o.ri0.k(r0)
            o.q60 r6 = r6.m(r0)
            o.hi6 r6 = (o.hi6) r6
            int r0 = r5.C
            com.snaptube.search.view.viewholder.SearchPlayListHeroViewHolder$a r1 = new com.snaptube.search.view.viewholder.SearchPlayListHeroViewHolder$a
            r1.<init>(r0, r0)
            r6.E0(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.viewholder.SearchPlayListHeroViewHolder.m(com.wandoujia.em.common.protomodel.Card):void");
    }

    @Override // o.yy6, o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        ViewAnimatorHelper.n(imageView, view, str, bitmap, new tu2() { // from class: com.snaptube.search.view.viewholder.SearchPlayListHeroViewHolder$startDownloadAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m209invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m209invoke() {
                WeakReference weakReference;
                f70 f70Var2 = f70.this;
                weakReference = this.d;
                f70Var2.c((j24) weakReference.get());
            }
        });
    }

    @Override // o.yy6, o.ca3
    public ImageView v() {
        return this.A;
    }
}
