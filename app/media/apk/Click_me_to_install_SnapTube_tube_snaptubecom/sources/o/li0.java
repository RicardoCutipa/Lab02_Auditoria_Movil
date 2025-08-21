package o;

import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class li0 {
    public static final CardAnnotation a(Card card, int i) {
        cr3.f(card, "<this>");
        List<CardAnnotation> list = card.annotation;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            Integer num = ((CardAnnotation) next).annotationId;
            if (num != null && num.intValue() == i) {
                obj = next;
                break;
            }
        }
        return (CardAnnotation) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
        if (r4.intValue() == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String b(com.wandoujia.em.common.protomodel.Card r4) {
        /*
            java.lang.String r0 = "<this>"
            o.cr3.f(r4, r0)
            r0 = 20002(0x4e22, float:2.8029E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r4 = a(r4, r0)
            r0 = 0
            if (r4 == 0) goto L88
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            o.ex3 r2 = o.ve6.b(r1)
            java.lang.Class r3 = java.lang.Boolean.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L33
            java.lang.Integer r4 = r4.intValue
            if (r4 != 0) goto L25
            goto L2d
        L25:
            int r4 = r4.intValue()
            r0 = 1
            if (r4 != r0) goto L2d
            goto L2e
        L2d:
            r0 = 0
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L86
        L33:
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L42
            java.lang.Integer r0 = r4.intValue
            goto L86
        L42:
            o.ex3 r3 = o.ve6.b(r1)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L4f
            java.lang.String r0 = r4.stringValue
            goto L86
        L4f:
            java.lang.Class r3 = java.lang.Double.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L5e
            java.lang.Double r0 = r4.doubleValue
            goto L86
        L5e:
            java.lang.Class r3 = java.lang.Long.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r2 = o.cr3.a(r2, r3)
            if (r2 == 0) goto L6d
            java.lang.Long r0 = r4.longValue
            goto L86
        L6d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unknown class: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r4.<init>(r1)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r4)
        L86:
            java.lang.String r0 = (java.lang.String) r0
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.li0.b(com.wandoujia.em.common.protomodel.Card):java.lang.String");
    }

    public static final String c(Card card) {
        cr3.f(card, "<this>");
        return ri0.u(card);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
        if (r4.intValue() == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String d(com.wandoujia.em.common.protomodel.Card r4) {
        /*
            java.lang.String r0 = "<this>"
            o.cr3.f(r4, r0)
            r0 = 20026(0x4e3a, float:2.8062E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r4 = a(r4, r0)
            r0 = 0
            if (r4 == 0) goto L88
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            o.ex3 r2 = o.ve6.b(r1)
            java.lang.Class r3 = java.lang.Boolean.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L33
            java.lang.Integer r4 = r4.intValue
            if (r4 != 0) goto L25
            goto L2d
        L25:
            int r4 = r4.intValue()
            r0 = 1
            if (r4 != r0) goto L2d
            goto L2e
        L2d:
            r0 = 0
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L86
        L33:
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L42
            java.lang.Integer r0 = r4.intValue
            goto L86
        L42:
            o.ex3 r3 = o.ve6.b(r1)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L4f
            java.lang.String r0 = r4.stringValue
            goto L86
        L4f:
            java.lang.Class r3 = java.lang.Double.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L5e
            java.lang.Double r0 = r4.doubleValue
            goto L86
        L5e:
            java.lang.Class r3 = java.lang.Long.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r2 = o.cr3.a(r2, r3)
            if (r2 == 0) goto L6d
            java.lang.Long r0 = r4.longValue
            goto L86
        L6d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unknown class: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r4.<init>(r1)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r4)
        L86:
            java.lang.String r0 = (java.lang.String) r0
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.li0.d(com.wandoujia.em.common.protomodel.Card):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
        if (r4.intValue() == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String e(com.wandoujia.em.common.protomodel.Card r4) {
        /*
            java.lang.String r0 = "<this>"
            o.cr3.f(r4, r0)
            r0 = 20001(0x4e21, float:2.8027E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r4 = a(r4, r0)
            r0 = 0
            if (r4 == 0) goto L88
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            o.ex3 r2 = o.ve6.b(r1)
            java.lang.Class r3 = java.lang.Boolean.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L33
            java.lang.Integer r4 = r4.intValue
            if (r4 != 0) goto L25
            goto L2d
        L25:
            int r4 = r4.intValue()
            r0 = 1
            if (r4 != r0) goto L2d
            goto L2e
        L2d:
            r0 = 0
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L86
        L33:
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L42
            java.lang.Integer r0 = r4.intValue
            goto L86
        L42:
            o.ex3 r3 = o.ve6.b(r1)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L4f
            java.lang.String r0 = r4.stringValue
            goto L86
        L4f:
            java.lang.Class r3 = java.lang.Double.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L5e
            java.lang.Double r0 = r4.doubleValue
            goto L86
        L5e:
            java.lang.Class r3 = java.lang.Long.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r2 = o.cr3.a(r2, r3)
            if (r2 == 0) goto L6d
            java.lang.Long r0 = r4.longValue
            goto L86
        L6d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unknown class: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r4.<init>(r1)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r4)
        L86:
            java.lang.String r0 = (java.lang.String) r0
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.li0.e(com.wandoujia.em.common.protomodel.Card):java.lang.String");
    }

    public static final ei0 f(Card card) {
        cr3.f(card, "<this>");
        ei0 y = ei0.y(card);
        cr3.e(y, "newBuilder(this)");
        return y;
    }

    public static final VideoDetailInfo g(Card card) {
        cr3.f(card, "<this>");
        return IntentDecoder.b(card);
    }
}
