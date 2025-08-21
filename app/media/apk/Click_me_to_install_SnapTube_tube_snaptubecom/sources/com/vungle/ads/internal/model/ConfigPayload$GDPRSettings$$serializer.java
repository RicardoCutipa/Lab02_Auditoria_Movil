package com.vungle.ads.internal.model;

import com.vungle.ads.internal.model.ConfigPayload;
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
import o.qz0;
import o.r37;
import o.sz0;
import o.ux3;
import o.vb0;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/ConfigPayload.GDPRSettings.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/model/ConfigPayload$GDPRSettings;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/model/ConfigPayload$GDPRSettings;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/model/ConfigPayload$GDPRSettings;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class ConfigPayload$GDPRSettings$$serializer implements zw2 {
    @NotNull
    public static final ConfigPayload$GDPRSettings$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        ConfigPayload$GDPRSettings$$serializer configPayload$GDPRSettings$$serializer = new ConfigPayload$GDPRSettings$$serializer();
        INSTANCE = configPayload$GDPRSettings$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", configPayload$GDPRSettings$$serializer, 6);
        pluginGeneratedSerialDescriptor.l("is_country_data_protected", true);
        pluginGeneratedSerialDescriptor.l("consent_title", true);
        pluginGeneratedSerialDescriptor.l("consent_message", true);
        pluginGeneratedSerialDescriptor.l("consent_message_version", true);
        pluginGeneratedSerialDescriptor.l("button_accept", true);
        pluginGeneratedSerialDescriptor.l("button_deny", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ConfigPayload$GDPRSettings$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        ux3 t = ae0.t(vb0.a);
        kq7 kq7Var = kq7.a;
        return new ux3[]{t, ae0.t(kq7Var), ae0.t(kq7Var), ae0.t(kq7Var), ae0.t(kq7Var), ae0.t(kq7Var)};
    }

    @Override // o.vk1
    @NotNull
    public ConfigPayload.GDPRSettings deserialize(@NotNull le1 le1Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        int i2 = 5;
        Object obj7 = null;
        if (b.n()) {
            obj6 = b.m(descriptor2, 0, vb0.a, null);
            kq7 kq7Var = kq7.a;
            obj = b.m(descriptor2, 1, kq7Var, null);
            obj2 = b.m(descriptor2, 2, kq7Var, null);
            obj3 = b.m(descriptor2, 3, kq7Var, null);
            obj4 = b.m(descriptor2, 4, kq7Var, null);
            obj5 = b.m(descriptor2, 5, kq7Var, null);
            i = 63;
        } else {
            Object obj8 = null;
            Object obj9 = null;
            Object obj10 = null;
            Object obj11 = null;
            Object obj12 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        i2 = 5;
                        z = false;
                        continue;
                    case 0:
                        obj7 = b.m(descriptor2, 0, vb0.a, obj7);
                        i3 |= 1;
                        i2 = 5;
                        break;
                    case 1:
                        obj8 = b.m(descriptor2, 1, kq7.a, obj8);
                        i3 |= 2;
                        break;
                    case 2:
                        obj9 = b.m(descriptor2, 2, kq7.a, obj9);
                        i3 |= 4;
                        break;
                    case 3:
                        obj10 = b.m(descriptor2, 3, kq7.a, obj10);
                        i3 |= 8;
                        break;
                    case 4:
                        obj11 = b.m(descriptor2, 4, kq7.a, obj11);
                        i3 |= 16;
                        break;
                    case 5:
                        obj12 = b.m(descriptor2, i2, kq7.a, obj12);
                        i3 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(k);
                }
            }
            obj = obj8;
            obj2 = obj9;
            obj3 = obj10;
            obj4 = obj11;
            obj5 = obj12;
            Object obj13 = obj7;
            i = i3;
            obj6 = obj13;
        }
        b.c(descriptor2);
        return new ConfigPayload.GDPRSettings(i, (Boolean) obj6, (String) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5, (r37) null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull ConfigPayload.GDPRSettings gDPRSettings) {
        cr3.f(g32Var, "encoder");
        cr3.f(gDPRSettings, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        ConfigPayload.GDPRSettings.write$Self(gDPRSettings, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
