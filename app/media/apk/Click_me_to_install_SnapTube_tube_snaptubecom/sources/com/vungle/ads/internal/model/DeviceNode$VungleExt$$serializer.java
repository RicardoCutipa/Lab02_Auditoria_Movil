package com.vungle.ads.internal.model;

import androidx.fragment.app.FragmentTransaction;
import com.vungle.ads.internal.model.DeviceNode;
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
import o.qp3;
import o.qz0;
import o.r37;
import o.sz0;
import o.tn2;
import o.ux3;
import o.vb0;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/DeviceNode.VungleExt.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class DeviceNode$VungleExt$$serializer implements zw2 {
    @NotNull
    public static final DeviceNode$VungleExt$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        DeviceNode$VungleExt$$serializer deviceNode$VungleExt$$serializer = new DeviceNode$VungleExt$$serializer();
        INSTANCE = deviceNode$VungleExt$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode.VungleExt", deviceNode$VungleExt$$serializer, 18);
        pluginGeneratedSerialDescriptor.l("is_google_play_services_available", true);
        pluginGeneratedSerialDescriptor.l("app_set_id", true);
        pluginGeneratedSerialDescriptor.l("app_set_id_scope", true);
        pluginGeneratedSerialDescriptor.l("battery_level", true);
        pluginGeneratedSerialDescriptor.l("battery_state", true);
        pluginGeneratedSerialDescriptor.l("battery_saver_enabled", true);
        pluginGeneratedSerialDescriptor.l("connection_type", true);
        pluginGeneratedSerialDescriptor.l("connection_type_detail", true);
        pluginGeneratedSerialDescriptor.l("locale", true);
        pluginGeneratedSerialDescriptor.l("language", true);
        pluginGeneratedSerialDescriptor.l("time_zone", true);
        pluginGeneratedSerialDescriptor.l("volume_level", true);
        pluginGeneratedSerialDescriptor.l("sound_enabled", true);
        pluginGeneratedSerialDescriptor.l("is_tv", true);
        pluginGeneratedSerialDescriptor.l("sd_card_available", true);
        pluginGeneratedSerialDescriptor.l("is_sideload_enabled", true);
        pluginGeneratedSerialDescriptor.l("gaid", true);
        pluginGeneratedSerialDescriptor.l("amazon_advertising_id", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private DeviceNode$VungleExt$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        kq7 kq7Var = kq7.a;
        ux3 t = ae0.t(kq7Var);
        qp3 qp3Var = qp3.a;
        ux3 t2 = ae0.t(qp3Var);
        ux3 t3 = ae0.t(kq7Var);
        ux3 t4 = ae0.t(kq7Var);
        ux3 t5 = ae0.t(kq7Var);
        ux3 t6 = ae0.t(kq7Var);
        ux3 t7 = ae0.t(kq7Var);
        ux3 t8 = ae0.t(kq7Var);
        ux3 t9 = ae0.t(kq7Var);
        ux3 t10 = ae0.t(kq7Var);
        vb0 vb0Var = vb0.a;
        tn2 tn2Var = tn2.a;
        return new ux3[]{vb0Var, t, t2, tn2Var, t3, qp3Var, t4, t5, t6, t7, t8, tn2Var, qp3Var, vb0Var, qp3Var, vb0Var, t9, t10};
    }

    @Override // o.vk1
    @NotNull
    public DeviceNode.VungleExt deserialize(@NotNull le1 le1Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        boolean z;
        int i2;
        String str;
        Object obj5;
        Object obj6;
        Object obj7;
        boolean z2;
        int i3;
        float f;
        int i4;
        float f2;
        boolean z3;
        Object obj8;
        Object obj9;
        String str2;
        boolean z4;
        int i5;
        boolean z5;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        int i6 = 0;
        if (b.n()) {
            boolean v = b.v(descriptor2, 0);
            kq7 kq7Var = kq7.a;
            Object m = b.m(descriptor2, 1, kq7Var, null);
            obj9 = b.m(descriptor2, 2, qp3.a, null);
            float E = b.E(descriptor2, 3);
            Object m2 = b.m(descriptor2, 4, kq7Var, null);
            int F = b.F(descriptor2, 5);
            Object m3 = b.m(descriptor2, 6, kq7Var, null);
            obj7 = b.m(descriptor2, 7, kq7Var, null);
            obj6 = b.m(descriptor2, 8, kq7Var, null);
            Object m4 = b.m(descriptor2, 9, kq7Var, null);
            obj5 = b.m(descriptor2, 10, kq7Var, null);
            float E2 = b.E(descriptor2, 11);
            int F2 = b.F(descriptor2, 12);
            boolean v2 = b.v(descriptor2, 13);
            int F3 = b.F(descriptor2, 14);
            boolean v3 = b.v(descriptor2, 15);
            Object m5 = b.m(descriptor2, 16, kq7Var, null);
            Object m6 = b.m(descriptor2, 17, kq7Var, null);
            i3 = F2;
            f = E;
            i4 = F;
            obj8 = m2;
            f2 = E2;
            str = m;
            z2 = v3;
            i2 = F3;
            z = v2;
            z3 = v;
            i = 262143;
            obj3 = m3;
            obj2 = m4;
            obj = m6;
            obj4 = m5;
        } else {
            Object obj10 = null;
            Object obj11 = null;
            Object obj12 = null;
            obj = null;
            Object obj13 = null;
            obj2 = null;
            Object obj14 = null;
            obj3 = null;
            Object obj15 = null;
            String str3 = null;
            boolean z6 = false;
            boolean z7 = false;
            int i7 = 0;
            boolean z8 = false;
            int i8 = 0;
            float f3 = 0.0f;
            int i9 = 0;
            float f4 = 0.0f;
            boolean z9 = true;
            while (z9) {
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        str2 = str3;
                        z6 = z6;
                        z9 = false;
                        str3 = str2;
                    case 0:
                        str2 = str3;
                        i6 |= 1;
                        z6 = b.v(descriptor2, 0);
                        obj10 = obj10;
                        str3 = str2;
                    case 1:
                        z5 = z6;
                        i6 |= 2;
                        obj10 = obj10;
                        str3 = b.m(descriptor2, 1, kq7.a, str3);
                        break;
                    case 2:
                        z4 = z6;
                        obj10 = b.m(descriptor2, 2, qp3.a, obj10);
                        i6 |= 4;
                        z6 = z4;
                    case 3:
                        z4 = z6;
                        f3 = b.E(descriptor2, 3);
                        i6 |= 8;
                        z6 = z4;
                    case 4:
                        z4 = z6;
                        obj12 = b.m(descriptor2, 4, kq7.a, obj12);
                        i6 |= 16;
                        z6 = z4;
                    case 5:
                        z4 = z6;
                        i9 = b.F(descriptor2, 5);
                        i6 |= 32;
                        z6 = z4;
                    case 6:
                        z4 = z6;
                        obj3 = b.m(descriptor2, 6, kq7.a, obj3);
                        i6 |= 64;
                        z6 = z4;
                    case 7:
                        z4 = z6;
                        obj15 = b.m(descriptor2, 7, kq7.a, obj15);
                        i6 |= 128;
                        z6 = z4;
                    case 8:
                        z4 = z6;
                        obj14 = b.m(descriptor2, 8, kq7.a, obj14);
                        i6 |= 256;
                        z6 = z4;
                    case 9:
                        z4 = z6;
                        obj2 = b.m(descriptor2, 9, kq7.a, obj2);
                        i6 |= 512;
                        z6 = z4;
                    case 10:
                        z5 = z6;
                        obj13 = b.m(descriptor2, 10, kq7.a, obj13);
                        i6 |= 1024;
                        break;
                    case 11:
                        z4 = z6;
                        f4 = b.E(descriptor2, 11);
                        i6 |= 2048;
                        z6 = z4;
                    case 12:
                        z4 = z6;
                        i8 = b.F(descriptor2, 12);
                        i6 |= 4096;
                        z6 = z4;
                    case 13:
                        z4 = z6;
                        boolean v4 = b.v(descriptor2, 13);
                        i6 |= FragmentTransaction.TRANSIT_EXIT_MASK;
                        z7 = v4;
                        z6 = z4;
                    case 14:
                        z4 = z6;
                        i6 |= 16384;
                        i7 = b.F(descriptor2, 14);
                        z6 = z4;
                    case 15:
                        z4 = z6;
                        z8 = b.v(descriptor2, 15);
                        i6 |= 32768;
                        z6 = z4;
                    case 16:
                        z4 = z6;
                        obj11 = b.m(descriptor2, 16, kq7.a, obj11);
                        i5 = 65536;
                        i6 |= i5;
                        z6 = z4;
                    case 17:
                        z4 = z6;
                        obj = b.m(descriptor2, 17, kq7.a, obj);
                        i5 = 131072;
                        i6 |= i5;
                        z6 = z4;
                    default:
                        throw new UnknownFieldException(k);
                }
                z6 = z5;
            }
            boolean z10 = z6;
            String str4 = str3;
            Object obj16 = obj10;
            obj4 = obj11;
            i = i6;
            z = z7;
            i2 = i7;
            str = str4;
            obj5 = obj13;
            obj6 = obj14;
            obj7 = obj15;
            z2 = z8;
            i3 = i8;
            f = f3;
            i4 = i9;
            f2 = f4;
            z3 = z10;
            obj8 = obj12;
            obj9 = obj16;
        }
        b.c(descriptor2);
        return new DeviceNode.VungleExt(i, z3, str, (Integer) obj9, f, (String) obj8, i4, (String) obj3, (String) obj7, (String) obj6, (String) obj2, (String) obj5, f2, i3, z, i2, z2, (String) obj4, (String) obj, (r37) null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull DeviceNode.VungleExt vungleExt) {
        cr3.f(g32Var, "encoder");
        cr3.f(vungleExt, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        DeviceNode.VungleExt.write$Self(vungleExt, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
