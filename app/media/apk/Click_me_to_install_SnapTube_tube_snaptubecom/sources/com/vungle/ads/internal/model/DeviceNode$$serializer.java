package com.vungle.ads.internal.model;

import com.mbridge.msdk.c.h;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.extractor.pluginlib.models.Format;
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
import o.ux3;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/DeviceNode.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/model/DeviceNode;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/model/DeviceNode;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/model/DeviceNode;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class DeviceNode$$serializer implements zw2 {
    @NotNull
    public static final DeviceNode$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        DeviceNode$$serializer deviceNode$$serializer = new DeviceNode$$serializer();
        INSTANCE = deviceNode$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode", deviceNode$$serializer, 11);
        pluginGeneratedSerialDescriptor.l("make", false);
        pluginGeneratedSerialDescriptor.l(GuardianManager.MODEL, false);
        pluginGeneratedSerialDescriptor.l("osv", false);
        pluginGeneratedSerialDescriptor.l("carrier", true);
        pluginGeneratedSerialDescriptor.l("os", false);
        pluginGeneratedSerialDescriptor.l("w", false);
        pluginGeneratedSerialDescriptor.l(h.a, false);
        pluginGeneratedSerialDescriptor.l("ua", true);
        pluginGeneratedSerialDescriptor.l("ifa", true);
        pluginGeneratedSerialDescriptor.l("lmt", true);
        pluginGeneratedSerialDescriptor.l(Format.Fields.EXT, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private DeviceNode$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        kq7 kq7Var = kq7.a;
        ux3 t = ae0.t(kq7Var);
        qp3 qp3Var = qp3.a;
        return new ux3[]{kq7Var, kq7Var, kq7Var, t, kq7Var, qp3Var, qp3Var, ae0.t(kq7Var), ae0.t(kq7Var), ae0.t(qp3Var), ae0.t(DeviceNode$VungleExt$$serializer.INSTANCE)};
    }

    @Override // o.vk1
    @NotNull
    public DeviceNode deserialize(@NotNull le1 le1Var) {
        int i;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        int i4 = 10;
        int i5 = 9;
        if (b.n()) {
            String p = b.p(descriptor2, 0);
            String p2 = b.p(descriptor2, 1);
            String p3 = b.p(descriptor2, 2);
            kq7 kq7Var = kq7.a;
            obj5 = b.m(descriptor2, 3, kq7Var, null);
            String p4 = b.p(descriptor2, 4);
            int F = b.F(descriptor2, 5);
            int F2 = b.F(descriptor2, 6);
            obj4 = b.m(descriptor2, 7, kq7Var, null);
            obj3 = b.m(descriptor2, 8, kq7Var, null);
            obj = b.m(descriptor2, 9, qp3.a, null);
            obj2 = b.m(descriptor2, 10, DeviceNode$VungleExt$$serializer.INSTANCE, null);
            str = p;
            i = F2;
            i2 = F;
            str4 = p4;
            str3 = p3;
            str2 = p2;
            i3 = 2047;
        } else {
            Object obj6 = null;
            Object obj7 = null;
            Object obj8 = null;
            Object obj9 = null;
            Object obj10 = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        i4 = 10;
                        z = false;
                        break;
                    case 0:
                        str5 = b.p(descriptor2, 0);
                        i8 |= 1;
                        i4 = 10;
                        i5 = 9;
                        break;
                    case 1:
                        str6 = b.p(descriptor2, 1);
                        i8 |= 2;
                        i4 = 10;
                        i5 = 9;
                        break;
                    case 2:
                        str7 = b.p(descriptor2, 2);
                        i8 |= 4;
                        i4 = 10;
                        i5 = 9;
                        break;
                    case 3:
                        obj10 = b.m(descriptor2, 3, kq7.a, obj10);
                        i8 |= 8;
                        i4 = 10;
                        i5 = 9;
                        break;
                    case 4:
                        str8 = b.p(descriptor2, 4);
                        i8 |= 16;
                        i4 = 10;
                        break;
                    case 5:
                        i7 = b.F(descriptor2, 5);
                        i8 |= 32;
                        break;
                    case 6:
                        i6 = b.F(descriptor2, 6);
                        i8 |= 64;
                        break;
                    case 7:
                        obj9 = b.m(descriptor2, 7, kq7.a, obj9);
                        i8 |= 128;
                        break;
                    case 8:
                        obj8 = b.m(descriptor2, 8, kq7.a, obj8);
                        i8 |= 256;
                        break;
                    case 9:
                        obj6 = b.m(descriptor2, i5, qp3.a, obj6);
                        i8 |= 512;
                        break;
                    case 10:
                        obj7 = b.m(descriptor2, i4, DeviceNode$VungleExt$$serializer.INSTANCE, obj7);
                        i8 |= 1024;
                        break;
                    default:
                        throw new UnknownFieldException(k);
                }
            }
            i = i6;
            obj = obj6;
            obj2 = obj7;
            obj3 = obj8;
            obj4 = obj9;
            obj5 = obj10;
            i2 = i7;
            i3 = i8;
            str = str5;
            str2 = str6;
            str3 = str7;
            str4 = str8;
        }
        b.c(descriptor2);
        return new DeviceNode(i3, str, str2, str3, (String) obj5, str4, i2, i, (String) obj4, (String) obj3, (Integer) obj, (DeviceNode.VungleExt) obj2, (r37) null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull DeviceNode deviceNode) {
        cr3.f(g32Var, "encoder");
        cr3.f(deviceNode, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        DeviceNode.write$Self(deviceNode, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
