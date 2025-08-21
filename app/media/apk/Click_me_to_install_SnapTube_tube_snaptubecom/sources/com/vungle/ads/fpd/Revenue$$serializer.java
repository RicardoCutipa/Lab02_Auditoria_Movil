package com.vungle.ads.fpd;

import androidx.fragment.app.FragmentTransaction;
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
import o.qz0;
import o.sz0;
import o.tn2;
import o.ux3;
import o.vb0;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/fpd/Revenue.$serializer", "Lo/zw2;", "Lcom/vungle/ads/fpd/Revenue;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/fpd/Revenue;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/fpd/Revenue;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class Revenue$$serializer implements zw2 {
    @NotNull
    public static final Revenue$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        Revenue$$serializer revenue$$serializer = new Revenue$$serializer();
        INSTANCE = revenue$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Revenue", revenue$$serializer, 17);
        pluginGeneratedSerialDescriptor.l("total_earnings_usd", true);
        pluginGeneratedSerialDescriptor.l("earnings_by_placement_usd", true);
        pluginGeneratedSerialDescriptor.l("top_n_adomain", true);
        pluginGeneratedSerialDescriptor.l("is_user_a_purchaser", true);
        pluginGeneratedSerialDescriptor.l("is_user_a_subscriber", true);
        pluginGeneratedSerialDescriptor.l("last_7_days_total_spend_usd", true);
        pluginGeneratedSerialDescriptor.l("last_7_days_median_spend_usd", true);
        pluginGeneratedSerialDescriptor.l("last_7_days_mean_spend_usd", true);
        pluginGeneratedSerialDescriptor.l("last_30_days_total_spend_usd", true);
        pluginGeneratedSerialDescriptor.l("last_30_days_median_spend_usd", true);
        pluginGeneratedSerialDescriptor.l("last_30_days_mean_spend_usd", true);
        pluginGeneratedSerialDescriptor.l("last_7_days_user_pltv_usd", true);
        pluginGeneratedSerialDescriptor.l("last_7_days_user_ltv_usd", true);
        pluginGeneratedSerialDescriptor.l("last_30_days_user_pltv_usd", true);
        pluginGeneratedSerialDescriptor.l("last_30_days_user_ltv_usd", true);
        pluginGeneratedSerialDescriptor.l("last_7_days_placement_fill_rate", true);
        pluginGeneratedSerialDescriptor.l("last_30_days_placement_fill_rate", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Revenue$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        tn2 tn2Var = tn2.a;
        ux3 t = ae0.t(tn2Var);
        ux3 t2 = ae0.t(tn2Var);
        ux3 t3 = ae0.t(new lt(kq7.a));
        vb0 vb0Var = vb0.a;
        return new ux3[]{t, t2, t3, ae0.t(vb0Var), ae0.t(vb0Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var), ae0.t(tn2Var)};
    }

    @Override // o.vk1
    @NotNull
    public Revenue deserialize(@NotNull le1 le1Var) {
        Float f;
        Float f2;
        Object obj;
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Float f3;
        Object obj17;
        Object obj18;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        if (b.n()) {
            tn2 tn2Var = tn2.a;
            Object m = b.m(descriptor2, 0, tn2Var, null);
            Object m2 = b.m(descriptor2, 1, tn2Var, null);
            Object m3 = b.m(descriptor2, 2, new lt(kq7.a), null);
            vb0 vb0Var = vb0.a;
            obj = b.m(descriptor2, 3, vb0Var, null);
            obj7 = b.m(descriptor2, 4, vb0Var, null);
            obj12 = b.m(descriptor2, 5, tn2Var, null);
            obj14 = b.m(descriptor2, 6, tn2Var, null);
            obj11 = b.m(descriptor2, 7, tn2Var, null);
            obj13 = b.m(descriptor2, 8, tn2Var, null);
            obj10 = b.m(descriptor2, 9, tn2Var, null);
            obj15 = b.m(descriptor2, 10, tn2Var, null);
            obj9 = b.m(descriptor2, 11, tn2Var, null);
            obj6 = b.m(descriptor2, 12, tn2Var, null);
            obj5 = b.m(descriptor2, 13, tn2Var, null);
            obj4 = b.m(descriptor2, 14, tn2Var, null);
            Object m4 = b.m(descriptor2, 15, tn2Var, null);
            obj2 = b.m(descriptor2, 16, tn2Var, null);
            f = m2;
            f2 = m;
            i = 131071;
            obj3 = m4;
            obj8 = m3;
        } else {
            Object obj19 = null;
            Object obj20 = null;
            Object obj21 = null;
            Object obj22 = null;
            Float f4 = null;
            Object obj23 = null;
            Object obj24 = null;
            Object obj25 = null;
            Object obj26 = null;
            Object obj27 = null;
            Object obj28 = null;
            Object obj29 = null;
            Object obj30 = null;
            Object obj31 = null;
            Object obj32 = null;
            Object obj33 = null;
            Float f5 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        obj17 = obj19;
                        obj18 = f5;
                        obj22 = obj22;
                        f4 = f4;
                        z = false;
                        f5 = obj18;
                        obj19 = obj17;
                    case 0:
                        obj17 = obj19;
                        obj18 = b.m(descriptor2, 0, tn2.a, f5);
                        i2 |= 1;
                        obj22 = obj22;
                        f4 = f4;
                        f5 = obj18;
                        obj19 = obj17;
                    case 1:
                        i2 |= 2;
                        f4 = b.m(descriptor2, 1, tn2.a, f4);
                        obj22 = obj22;
                        obj19 = obj19;
                    case 2:
                        obj16 = obj22;
                        f3 = f4;
                        obj19 = b.m(descriptor2, 2, new lt(kq7.a), obj19);
                        i2 |= 4;
                        obj22 = obj16;
                        f4 = f3;
                    case 3:
                        obj16 = obj22;
                        f3 = f4;
                        obj21 = b.m(descriptor2, 3, vb0.a, obj21);
                        i2 |= 8;
                        obj22 = obj16;
                        f4 = f3;
                    case 4:
                        obj16 = obj22;
                        f3 = f4;
                        obj20 = b.m(descriptor2, 4, vb0.a, obj20);
                        i2 |= 16;
                        obj22 = obj16;
                        f4 = f3;
                    case 5:
                        obj16 = obj22;
                        f3 = f4;
                        obj27 = b.m(descriptor2, 5, tn2.a, obj27);
                        i2 |= 32;
                        obj22 = obj16;
                        f4 = f3;
                    case 6:
                        obj16 = obj22;
                        f3 = f4;
                        obj28 = b.m(descriptor2, 6, tn2.a, obj28);
                        i2 |= 64;
                        obj22 = obj16;
                        f4 = f3;
                    case 7:
                        obj16 = obj22;
                        f3 = f4;
                        obj26 = b.m(descriptor2, 7, tn2.a, obj26);
                        i2 |= 128;
                        obj22 = obj16;
                        f4 = f3;
                    case 8:
                        obj16 = obj22;
                        f3 = f4;
                        obj25 = b.m(descriptor2, 8, tn2.a, obj25);
                        i2 |= 256;
                        obj22 = obj16;
                        f4 = f3;
                    case 9:
                        obj16 = obj22;
                        f3 = f4;
                        obj24 = b.m(descriptor2, 9, tn2.a, obj24);
                        i2 |= 512;
                        obj22 = obj16;
                        f4 = f3;
                    case 10:
                        obj16 = obj22;
                        f3 = f4;
                        obj29 = b.m(descriptor2, 10, tn2.a, obj29);
                        i2 |= 1024;
                        obj22 = obj16;
                        f4 = f3;
                    case 11:
                        obj16 = obj22;
                        f3 = f4;
                        obj23 = b.m(descriptor2, 11, tn2.a, obj23);
                        i2 |= 2048;
                        obj22 = obj16;
                        f4 = f3;
                    case 12:
                        f3 = f4;
                        obj30 = b.m(descriptor2, 12, tn2.a, obj30);
                        i2 |= 4096;
                        obj22 = obj22;
                        obj31 = obj31;
                        f4 = f3;
                    case 13:
                        f3 = f4;
                        obj31 = b.m(descriptor2, 13, tn2.a, obj31);
                        i2 |= FragmentTransaction.TRANSIT_EXIT_MASK;
                        obj22 = obj22;
                        obj32 = obj32;
                        f4 = f3;
                    case 14:
                        f3 = f4;
                        obj32 = b.m(descriptor2, 14, tn2.a, obj32);
                        i2 |= 16384;
                        obj22 = obj22;
                        obj33 = obj33;
                        f4 = f3;
                    case 15:
                        f3 = f4;
                        obj16 = obj22;
                        obj33 = b.m(descriptor2, 15, tn2.a, obj33);
                        i2 |= 32768;
                        obj22 = obj16;
                        f4 = f3;
                    case 16:
                        f3 = f4;
                        obj22 = b.m(descriptor2, 16, tn2.a, obj22);
                        i2 |= 65536;
                        f4 = f3;
                    default:
                        throw new UnknownFieldException(k);
                }
            }
            Object obj34 = obj19;
            Float f6 = f5;
            f = f4;
            f2 = f6;
            obj = obj21;
            i = i2;
            obj2 = obj22;
            obj3 = obj33;
            obj4 = obj32;
            obj5 = obj31;
            obj6 = obj30;
            obj7 = obj20;
            obj8 = obj34;
            Object obj35 = obj29;
            obj9 = obj23;
            obj10 = obj24;
            obj11 = obj26;
            obj12 = obj27;
            obj13 = obj25;
            obj14 = obj28;
            obj15 = obj35;
        }
        b.c(descriptor2);
        return new Revenue(i, f2, f, (List) obj8, (Boolean) obj, (Boolean) obj7, (Float) obj12, (Float) obj14, (Float) obj11, (Float) obj13, (Float) obj10, (Float) obj15, (Float) obj9, (Float) obj6, (Float) obj5, (Float) obj4, (Float) obj3, (Float) obj2, null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull Revenue revenue) {
        cr3.f(g32Var, "encoder");
        cr3.f(revenue, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        Revenue.write$Self(revenue, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
