package com.vungle.ads.fpd;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import o.ae0;
import o.cr3;
import o.g32;
import o.j37;
import o.kq7;
import o.le1;
import o.lt;
import o.qp3;
import o.qz0;
import o.sz0;
import o.tn2;
import o.ux3;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/fpd/SessionContext.$serializer", "Lo/zw2;", "Lcom/vungle/ads/fpd/SessionContext;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/fpd/SessionContext;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/fpd/SessionContext;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class SessionContext$$serializer implements zw2 {
    @NotNull
    public static final SessionContext$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        SessionContext$$serializer sessionContext$$serializer = new SessionContext$$serializer();
        INSTANCE = sessionContext$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.SessionContext", sessionContext$$serializer, 12);
        pluginGeneratedSerialDescriptor.l("level_percentile", true);
        pluginGeneratedSerialDescriptor.l("page", true);
        pluginGeneratedSerialDescriptor.l("time_spent", true);
        pluginGeneratedSerialDescriptor.l("signup_date", true);
        pluginGeneratedSerialDescriptor.l("user_score_percentile", true);
        pluginGeneratedSerialDescriptor.l("user_id", true);
        pluginGeneratedSerialDescriptor.l("friends", true);
        pluginGeneratedSerialDescriptor.l("user_level_percentile", true);
        pluginGeneratedSerialDescriptor.l("health_percentile", true);
        pluginGeneratedSerialDescriptor.l("session_start_time", true);
        pluginGeneratedSerialDescriptor.l("session_duration", true);
        pluginGeneratedSerialDescriptor.l("in_game_purchases_usd", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SessionContext$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        tn2 tn2Var = tn2.a;
        ux3 t = ae0.t(tn2Var);
        kq7 kq7Var = kq7.a;
        ux3 t2 = ae0.t(kq7Var);
        qp3 qp3Var = qp3.a;
        return new ux3[]{t, t2, ae0.t(qp3Var), ae0.t(qp3Var), ae0.t(tn2Var), ae0.t(kq7Var), ae0.t(new lt(kq7Var)), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(qp3Var), ae0.t(qp3Var), ae0.t(tn2Var)};
    }

    @Override // o.vk1
    @NotNull
    public SessionContext deserialize(@NotNull le1 le1Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        Object obj14 = null;
        if (b.n()) {
            tn2 tn2Var = tn2.a;
            obj7 = b.m(descriptor2, 0, tn2Var, null);
            kq7 kq7Var = kq7.a;
            Object m = b.m(descriptor2, 1, kq7Var, null);
            qp3 qp3Var = qp3.a;
            obj11 = b.m(descriptor2, 2, qp3Var, null);
            obj6 = b.m(descriptor2, 3, qp3Var, null);
            Object m2 = b.m(descriptor2, 4, tn2Var, null);
            obj10 = b.m(descriptor2, 5, kq7Var, null);
            obj5 = b.m(descriptor2, 6, new lt(kq7Var), null);
            obj12 = b.m(descriptor2, 7, tn2Var, null);
            obj9 = b.m(descriptor2, 8, tn2Var, null);
            obj = b.m(descriptor2, 9, qp3Var, null);
            obj8 = b.m(descriptor2, 10, qp3Var, null);
            obj4 = b.m(descriptor2, 11, tn2Var, null);
            obj3 = m;
            obj2 = m2;
            i = 4095;
        } else {
            Object obj15 = null;
            Object obj16 = null;
            Object obj17 = null;
            obj = null;
            Object obj18 = null;
            Object obj19 = null;
            Object obj20 = null;
            Object obj21 = null;
            Object obj22 = null;
            obj2 = null;
            Object obj23 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        obj14 = obj14;
                        obj15 = obj15;
                        z = false;
                        continue;
                    case 0:
                        i2 |= 1;
                        obj14 = b.m(descriptor2, 0, tn2.a, obj14);
                        obj15 = obj15;
                        break;
                    case 1:
                        obj13 = obj14;
                        obj15 = b.m(descriptor2, 1, kq7.a, obj15);
                        i2 |= 2;
                        obj14 = obj13;
                        break;
                    case 2:
                        obj13 = obj14;
                        obj16 = b.m(descriptor2, 2, qp3.a, obj16);
                        i2 |= 4;
                        obj14 = obj13;
                        break;
                    case 3:
                        obj13 = obj14;
                        obj23 = b.m(descriptor2, 3, qp3.a, obj23);
                        i2 |= 8;
                        obj14 = obj13;
                        break;
                    case 4:
                        obj13 = obj14;
                        obj2 = b.m(descriptor2, 4, tn2.a, obj2);
                        i2 |= 16;
                        obj14 = obj13;
                        break;
                    case 5:
                        obj13 = obj14;
                        obj22 = b.m(descriptor2, 5, kq7.a, obj22);
                        i2 |= 32;
                        obj14 = obj13;
                        break;
                    case 6:
                        obj13 = obj14;
                        obj19 = b.m(descriptor2, 6, new lt(kq7.a), obj19);
                        i2 |= 64;
                        obj14 = obj13;
                        break;
                    case 7:
                        obj13 = obj14;
                        obj21 = b.m(descriptor2, 7, tn2.a, obj21);
                        i2 |= 128;
                        obj14 = obj13;
                        break;
                    case 8:
                        obj13 = obj14;
                        obj18 = b.m(descriptor2, 8, tn2.a, obj18);
                        i2 |= 256;
                        obj14 = obj13;
                        break;
                    case 9:
                        obj13 = obj14;
                        obj = b.m(descriptor2, 9, qp3.a, obj);
                        i2 |= 512;
                        obj14 = obj13;
                        break;
                    case 10:
                        obj13 = obj14;
                        obj17 = b.m(descriptor2, 10, qp3.a, obj17);
                        i2 |= 1024;
                        obj14 = obj13;
                        break;
                    case 11:
                        obj13 = obj14;
                        obj20 = b.m(descriptor2, 11, tn2.a, obj20);
                        i2 |= 2048;
                        obj14 = obj13;
                        break;
                    default:
                        throw new UnknownFieldException(k);
                }
            }
            obj3 = obj15;
            obj4 = obj20;
            Object obj24 = obj21;
            i = i2;
            obj5 = obj19;
            obj6 = obj23;
            obj7 = obj14;
            obj8 = obj17;
            obj9 = obj18;
            obj10 = obj22;
            obj11 = obj16;
            obj12 = obj24;
        }
        b.c(descriptor2);
        return new SessionContext(i, (Float) obj7, (String) obj3, (Integer) obj11, (Integer) obj6, (Float) obj2, (String) obj10, (List) obj5, (Float) obj12, (Float) obj9, (Integer) obj, (Integer) obj8, (Float) obj4, null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull SessionContext sessionContext) {
        cr3.f(g32Var, "encoder");
        cr3.f(sessionContext, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        SessionContext.write$Self(sessionContext, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
