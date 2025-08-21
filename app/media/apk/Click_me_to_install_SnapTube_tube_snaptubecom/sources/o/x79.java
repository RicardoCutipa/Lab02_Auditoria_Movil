package o;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class x79 extends w69 {
    public final View K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x79(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        View findViewById = view.findViewById(R$id.v_divider);
        cr3.e(findViewById, "view.findViewById(R.id.v_divider)");
        this.K = findViewById;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        if (r7.intValue() == 1) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    @Override // o.w69, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(com.wandoujia.em.common.protomodel.Card r7) {
        /*
            r6 = this;
            super.m(r7)
            android.view.View r0 = r6.K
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
            if (r7 == 0) goto L99
            goto L9b
        L99:
            r1 = 8
        L9b:
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.x79.m(com.wandoujia.em.common.protomodel.Card):void");
    }
}
