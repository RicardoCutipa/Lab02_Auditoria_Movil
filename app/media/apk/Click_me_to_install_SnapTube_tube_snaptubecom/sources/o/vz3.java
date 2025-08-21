package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.exoplayer.impl.VideoCreator;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.view.AnimShareLayout;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.premium.base.ui.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class vz3 extends km8 {
    @Inject
    public ih3 H;
    public final FixedAspectRatioFrameLayout I;
    public final TextView J;
    public final View K;
    public final ImageView L;
    public final View M;
    public final ImageView N;
    public ImageView O;
    public ImageView P;
    public AnimShareLayout Q;
    public View R;

    /* loaded from: classes3.dex */
    public interface a {
        void d(vz3 vz3Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz3(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        View findViewById = view.findViewById(R$id.cover_layout);
        cr3.e(findViewById, "view.findViewById(R.id.cover_layout)");
        this.I = (FixedAspectRatioFrameLayout) findViewById;
        this.J = (TextView) view.findViewById(R$id.source_name);
        this.K = view.findViewById(R$id.favorite_wrapper);
        this.L = (ImageView) view.findViewById(R$id.source_icon);
        final View findViewById2 = view.findViewById(R$id.iv_download);
        View view2 = null;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: o.sz3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    vz3.t1(vz3.this, findViewById2, view3);
                }
            });
        } else {
            findViewById2 = null;
        }
        this.M = findViewById2;
        this.N = (ImageView) view.findViewById(R$id.more_details);
        this.O = (ImageView) view.findViewById(R$id.iv_favorite);
        this.P = (ImageView) view.findViewById(R$id.iv_favorite_circle);
        final AnimShareLayout animShareLayout = (AnimShareLayout) view.findViewById(R$id.layout_share);
        if (animShareLayout != null) {
            animShareLayout.setOnClickListener(new View.OnClickListener() { // from class: o.tz3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    vz3.G1(vz3.this, animShareLayout, view3);
                }
            });
        } else {
            animShareLayout = null;
        }
        this.Q = animShareLayout;
        final View findViewById3 = view.findViewById(R$id.iv_share);
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: o.uz3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    vz3.D1(vz3.this, findViewById3, view3);
                }
            });
            view2 = findViewById3;
        }
        this.R = view2;
        C1(view);
        ((a) fb1.a(V())).d(this);
    }

    public static final void D1(vz3 vz3Var, View view, View view2) {
        cr3.f(vz3Var, "this$0");
        cr3.f(view, "$this_apply");
        vz3Var.F1(view);
    }

    public static final void G1(vz3 vz3Var, AnimShareLayout animShareLayout, View view) {
        cr3.f(vz3Var, "this$0");
        cr3.f(animShareLayout, "$this_apply");
        vz3Var.F1(animShareLayout);
    }

    public static final void t1(vz3 vz3Var, View view, View view2) {
        cr3.f(vz3Var, "this$0");
        cr3.f(view, "$this_apply");
        vz3Var.E1(view);
    }

    public final TextView A1() {
        return this.J;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (r0.intValue() == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int B1() {
        /*
            r5 = this;
            r0 = 10006(0x2716, float:1.4021E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r0 = r5.s0(r0)
            r1 = 0
            if (r0 == 0) goto L8a
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            o.ex3 r3 = o.ve6.b(r2)
            java.lang.Class r4 = java.lang.Boolean.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L2e
            java.lang.Integer r0 = r0.intValue
            if (r0 != 0) goto L20
            goto L28
        L20:
            int r0 = r0.intValue()
            r2 = 1
            if (r0 != r2) goto L28
            goto L29
        L28:
            r2 = 0
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            goto L82
        L2e:
            o.ex3 r4 = o.ve6.b(r2)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L3b
            java.lang.Integer r0 = r0.intValue
            goto L82
        L3b:
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L4a
            java.lang.String r0 = r0.stringValue
            goto L82
        L4a:
            java.lang.Class r4 = java.lang.Double.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L59
            java.lang.Double r0 = r0.doubleValue
            goto L82
        L59:
            java.lang.Class r4 = java.lang.Long.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r3 = o.cr3.a(r3, r4)
            if (r3 == 0) goto L68
            java.lang.Long r0 = r0.longValue
            goto L82
        L68:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unknown class: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r0)
            r0 = 0
        L82:
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L8a
            int r1 = r0.intValue()
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.vz3.B1():int");
    }

    public final void C1(View view) {
        if (GlobalConfig.useNotFullScreenVideoCard()) {
            int b = jk1.b(GlobalConfig.getAppContext(), GlobalConfig.getNotFullScreenCardPadding());
            view.setPadding(b, view.getPaddingTop(), b, view.getPaddingBottom());
        }
    }

    public void E1(View view) {
        x();
    }

    public void F1(View view) {
        AnimShareLayout animShareLayout = this.Q;
        if (animShareLayout != null) {
            animShareLayout.m();
        }
        F();
    }

    @Override // o.bw0
    public void O0(int i, View view) {
        if (B1() > 0 && u1() > 0) {
            this.I.c(B1(), u1());
        } else {
            super.O0(i, view);
        }
    }

    @Override // o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        Integer num;
        int i;
        boolean z;
        int i2;
        Boolean bool;
        boolean z2;
        super.m(card);
        CardAnnotation s0 = s0(20083);
        String str = null;
        Object obj = null;
        boolean z3 = false;
        if (s0 != null) {
            ex3 b = ve6.b(Integer.class);
            if (cr3.a(b, ve6.b(Boolean.TYPE))) {
                Integer num2 = s0.intValue;
                if (num2 != null && num2.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bool = Boolean.valueOf(z2);
            } else if (cr3.a(b, ve6.b(Integer.class))) {
                bool = s0.intValue;
            } else if (cr3.a(b, ve6.b(String.class))) {
                bool = s0.stringValue;
            } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                bool = s0.doubleValue;
            } else if (cr3.a(b, ve6.b(Long.TYPE))) {
                bool = s0.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Integer.class));
                bool = null;
            }
            num = (Integer) bool;
        } else {
            num = null;
        }
        View view = this.M;
        if (view != null) {
            if (num != null && num.intValue() == 1 && !hb9.p(V())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
        CardAnnotation s02 = s0(20028);
        if (s02 != null) {
            ex3 b2 = ve6.b(String.class);
            if (cr3.a(b2, ve6.b(Boolean.TYPE))) {
                Integer num3 = s02.intValue;
                if (num3 != null && num3.intValue() == 1) {
                    z3 = true;
                }
                obj = Boolean.valueOf(z3);
            } else if (cr3.a(b2, ve6.b(Integer.class))) {
                obj = s02.intValue;
            } else if (cr3.a(b2, ve6.b(String.class))) {
                obj = s02.stringValue;
            } else if (cr3.a(b2, ve6.b(Double.TYPE))) {
                obj = s02.doubleValue;
            } else if (cr3.a(b2, ve6.b(Long.TYPE))) {
                obj = s02.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + String.class));
            }
            str = (String) obj;
        }
        if (VideoCreator.d(str)) {
            TextView textView = this.J;
            if (textView != null) {
                textView.setTextColor(V().getResources().getColor(R$color.text_secondary_color));
            }
        } else {
            TextView textView2 = this.J;
            if (textView2 != null) {
                textView2.setTextColor(V().getResources().getColor(R$color.text_primary_color));
            }
        }
        ImageView imageView = this.N;
        if (imageView != null) {
            if (GlobalConfig.showMenuAsCloseButton()) {
                i = R$drawable.ic_feed_video_close;
            } else {
                i = com.snaptube.ui.library.R$drawable.ic_more_vertical;
            }
            ik3.b(imageView, i, com.snaptube.ui.library.R$color.content_main);
        }
        AnimShareLayout animShareLayout = this.Q;
        if (animShareLayout != null) {
            animShareLayout.q();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (r0.intValue() == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int u1() {
        /*
            r5 = this;
            r0 = 10007(0x2717, float:1.4023E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r0 = r5.s0(r0)
            r1 = 0
            if (r0 == 0) goto L8a
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            o.ex3 r3 = o.ve6.b(r2)
            java.lang.Class r4 = java.lang.Boolean.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L2e
            java.lang.Integer r0 = r0.intValue
            if (r0 != 0) goto L20
            goto L28
        L20:
            int r0 = r0.intValue()
            r2 = 1
            if (r0 != r2) goto L28
            goto L29
        L28:
            r2 = 0
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            goto L82
        L2e:
            o.ex3 r4 = o.ve6.b(r2)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L3b
            java.lang.Integer r0 = r0.intValue
            goto L82
        L3b:
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L4a
            java.lang.String r0 = r0.stringValue
            goto L82
        L4a:
            java.lang.Class r4 = java.lang.Double.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r4 = o.cr3.a(r3, r4)
            if (r4 == 0) goto L59
            java.lang.Double r0 = r0.doubleValue
            goto L82
        L59:
            java.lang.Class r4 = java.lang.Long.TYPE
            o.ex3 r4 = o.ve6.b(r4)
            boolean r3 = o.cr3.a(r3, r4)
            if (r3 == 0) goto L68
            java.lang.Long r0 = r0.longValue
            goto L82
        L68:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unknown class: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r0)
            r0 = 0
        L82:
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L8a
            int r1 = r0.intValue()
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.vz3.u1():int");
    }

    public final FixedAspectRatioFrameLayout x1() {
        return this.I;
    }

    public final ImageView y1() {
        return this.N;
    }

    public final AnimShareLayout z1() {
        return this.Q;
    }
}
