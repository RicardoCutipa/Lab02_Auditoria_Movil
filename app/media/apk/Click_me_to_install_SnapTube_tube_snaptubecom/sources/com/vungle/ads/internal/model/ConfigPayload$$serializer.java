package com.vungle.ads.internal.model;

import androidx.fragment.app.FragmentTransaction;
import com.vungle.ads.internal.model.ConfigPayload;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import o.ae0;
import o.cr3;
import o.fc4;
import o.g32;
import o.j37;
import o.kq7;
import o.le1;
import o.lt;
import o.qp3;
import o.qz0;
import o.r37;
import o.sz0;
import o.ux3;
import o.vb0;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/ConfigPayload.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/model/ConfigPayload;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/model/ConfigPayload;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/model/ConfigPayload;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class ConfigPayload$$serializer implements zw2 {
    @NotNull
    public static final ConfigPayload$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        ConfigPayload$$serializer configPayload$$serializer = new ConfigPayload$$serializer();
        INSTANCE = configPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload", configPayload$$serializer, 19);
        pluginGeneratedSerialDescriptor.l("reuse_assets", true);
        pluginGeneratedSerialDescriptor.l("config", true);
        pluginGeneratedSerialDescriptor.l("endpoints", true);
        pluginGeneratedSerialDescriptor.l("log_metrics", true);
        pluginGeneratedSerialDescriptor.l("placements", true);
        pluginGeneratedSerialDescriptor.l("user", true);
        pluginGeneratedSerialDescriptor.l("viewability", true);
        pluginGeneratedSerialDescriptor.l(Cookie.CONFIG_EXTENSION, true);
        pluginGeneratedSerialDescriptor.l(Cookie.COPPA_DISABLE_AD_ID, true);
        pluginGeneratedSerialDescriptor.l("ri_enabled", true);
        pluginGeneratedSerialDescriptor.l("session_timeout", true);
        pluginGeneratedSerialDescriptor.l("wait_for_connectivity_for_tpat", true);
        pluginGeneratedSerialDescriptor.l("sdk_session_timeout", true);
        pluginGeneratedSerialDescriptor.l("cacheable_assets_required", true);
        pluginGeneratedSerialDescriptor.l("signals_disabled", true);
        pluginGeneratedSerialDescriptor.l("fpd_enabled", true);
        pluginGeneratedSerialDescriptor.l("rta_debugging", true);
        pluginGeneratedSerialDescriptor.l("config_last_validated_ts", true);
        pluginGeneratedSerialDescriptor.l("auto_redirect", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ConfigPayload$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        ux3 t = ae0.t(ConfigPayload$CleverCache$$serializer.INSTANCE);
        ux3 t2 = ae0.t(ConfigPayload$ConfigSettings$$serializer.INSTANCE);
        ux3 t3 = ae0.t(ConfigPayload$Endpoints$$serializer.INSTANCE);
        ux3 t4 = ae0.t(ConfigPayload$LogMetricsSettings$$serializer.INSTANCE);
        ux3 t5 = ae0.t(new lt(Placement$$serializer.INSTANCE));
        ux3 t6 = ae0.t(ConfigPayload$UserPrivacy$$serializer.INSTANCE);
        ux3 t7 = ae0.t(ConfigPayload$ViewAbilitySettings$$serializer.INSTANCE);
        ux3 t8 = ae0.t(kq7.a);
        vb0 vb0Var = vb0.a;
        ux3 t9 = ae0.t(vb0Var);
        ux3 t10 = ae0.t(vb0Var);
        qp3 qp3Var = qp3.a;
        return new ux3[]{t, t2, t3, t4, t5, t6, t7, t8, t9, t10, ae0.t(qp3Var), ae0.t(vb0Var), ae0.t(qp3Var), ae0.t(vb0Var), ae0.t(vb0Var), ae0.t(vb0Var), ae0.t(vb0Var), ae0.t(fc4.a), ae0.t(ConfigPayload$AutoRedirect$$serializer.INSTANCE)};
    }

    @Override // o.vk1
    @NotNull
    public ConfigPayload deserialize(@NotNull le1 le1Var) {
        Object obj;
        ConfigPayload.AutoRedirect autoRedirect;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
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
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        ConfigPayload.AutoRedirect autoRedirect2;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        if (b.n()) {
            Object m = b.m(descriptor2, 0, ConfigPayload$CleverCache$$serializer.INSTANCE, null);
            obj12 = b.m(descriptor2, 1, ConfigPayload$ConfigSettings$$serializer.INSTANCE, null);
            obj5 = b.m(descriptor2, 2, ConfigPayload$Endpoints$$serializer.INSTANCE, null);
            Object m2 = b.m(descriptor2, 3, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE, null);
            Object m3 = b.m(descriptor2, 4, new lt(Placement$$serializer.INSTANCE), null);
            obj18 = b.m(descriptor2, 5, ConfigPayload$UserPrivacy$$serializer.INSTANCE, null);
            obj17 = b.m(descriptor2, 6, ConfigPayload$ViewAbilitySettings$$serializer.INSTANCE, null);
            obj16 = b.m(descriptor2, 7, kq7.a, null);
            vb0 vb0Var = vb0.a;
            obj15 = b.m(descriptor2, 8, vb0Var, null);
            obj13 = b.m(descriptor2, 9, vb0Var, null);
            qp3 qp3Var = qp3.a;
            obj7 = b.m(descriptor2, 10, qp3Var, null);
            obj6 = b.m(descriptor2, 11, vb0Var, null);
            Object m4 = b.m(descriptor2, 12, qp3Var, null);
            Object m5 = b.m(descriptor2, 13, vb0Var, null);
            obj14 = m4;
            obj11 = b.m(descriptor2, 14, vb0Var, null);
            obj10 = b.m(descriptor2, 15, vb0Var, null);
            obj9 = b.m(descriptor2, 16, vb0Var, null);
            obj2 = m5;
            i = 524287;
            obj = m3;
            obj8 = b.m(descriptor2, 17, fc4.a, null);
            obj3 = m;
            autoRedirect = b.m(descriptor2, 18, ConfigPayload$AutoRedirect$$serializer.INSTANCE, null);
            obj4 = m2;
        } else {
            Object obj21 = null;
            Object obj22 = null;
            Object obj23 = null;
            Object obj24 = null;
            Object obj25 = null;
            ConfigPayload.AutoRedirect autoRedirect3 = null;
            Object obj26 = null;
            Object obj27 = null;
            Object obj28 = null;
            Object obj29 = null;
            Object obj30 = null;
            obj = null;
            Object obj31 = null;
            Object obj32 = null;
            Object obj33 = null;
            Object obj34 = null;
            Object obj35 = null;
            Object obj36 = null;
            Object obj37 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        autoRedirect3 = autoRedirect3;
                        obj21 = obj21;
                        obj22 = obj22;
                        z = false;
                        break;
                    case 0:
                        obj19 = obj22;
                        obj37 = b.m(descriptor2, 0, ConfigPayload$CleverCache$$serializer.INSTANCE, obj37);
                        i2 |= 1;
                        autoRedirect3 = autoRedirect3;
                        obj21 = obj21;
                        obj22 = obj19;
                        break;
                    case 1:
                        obj19 = obj22;
                        i2 |= 2;
                        obj21 = b.m(descriptor2, 1, ConfigPayload$ConfigSettings$$serializer.INSTANCE, obj21);
                        autoRedirect3 = autoRedirect3;
                        obj22 = obj19;
                        break;
                    case 2:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj25 = b.m(descriptor2, 2, ConfigPayload$Endpoints$$serializer.INSTANCE, obj25);
                        i2 |= 4;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 3:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj24 = b.m(descriptor2, 3, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE, obj24);
                        i2 |= 8;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 4:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj = b.m(descriptor2, 4, new lt(Placement$$serializer.INSTANCE), obj);
                        i2 |= 16;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 5:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj22 = b.m(descriptor2, 5, ConfigPayload$UserPrivacy$$serializer.INSTANCE, obj22);
                        i2 |= 32;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 6:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj30 = b.m(descriptor2, 6, ConfigPayload$ViewAbilitySettings$$serializer.INSTANCE, obj30);
                        i2 |= 64;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 7:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj29 = b.m(descriptor2, 7, kq7.a, obj29);
                        i2 |= 128;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 8:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj28 = b.m(descriptor2, 8, vb0.a, obj28);
                        i2 |= 256;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 9:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj23 = b.m(descriptor2, 9, vb0.a, obj23);
                        i2 |= 512;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 10:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj27 = b.m(descriptor2, 10, qp3.a, obj27);
                        i2 |= 1024;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 11:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj26 = b.m(descriptor2, 11, vb0.a, obj26);
                        i2 |= 2048;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 12:
                        obj20 = obj21;
                        obj31 = b.m(descriptor2, 12, qp3.a, obj31);
                        i2 |= 4096;
                        autoRedirect3 = autoRedirect3;
                        obj32 = obj32;
                        obj21 = obj20;
                        break;
                    case 13:
                        obj20 = obj21;
                        obj32 = b.m(descriptor2, 13, vb0.a, obj32);
                        i2 |= FragmentTransaction.TRANSIT_EXIT_MASK;
                        autoRedirect3 = autoRedirect3;
                        obj33 = obj33;
                        obj21 = obj20;
                        break;
                    case 14:
                        obj20 = obj21;
                        obj33 = b.m(descriptor2, 14, vb0.a, obj33);
                        i2 |= 16384;
                        autoRedirect3 = autoRedirect3;
                        obj34 = obj34;
                        obj21 = obj20;
                        break;
                    case 15:
                        obj20 = obj21;
                        obj34 = b.m(descriptor2, 15, vb0.a, obj34);
                        i2 |= 32768;
                        autoRedirect3 = autoRedirect3;
                        obj35 = obj35;
                        obj21 = obj20;
                        break;
                    case 16:
                        obj20 = obj21;
                        obj35 = b.m(descriptor2, 16, vb0.a, obj35);
                        i2 |= 65536;
                        autoRedirect3 = autoRedirect3;
                        obj36 = obj36;
                        obj21 = obj20;
                        break;
                    case 17:
                        obj20 = obj21;
                        autoRedirect2 = autoRedirect3;
                        obj36 = b.m(descriptor2, 17, fc4.a, obj36);
                        i2 |= 131072;
                        autoRedirect3 = autoRedirect2;
                        obj21 = obj20;
                        break;
                    case 18:
                        obj20 = obj21;
                        autoRedirect3 = b.m(descriptor2, 18, ConfigPayload$AutoRedirect$$serializer.INSTANCE, autoRedirect3);
                        i2 |= 262144;
                        obj21 = obj20;
                        break;
                    default:
                        throw new UnknownFieldException(k);
                }
            }
            Object obj38 = obj21;
            Object obj39 = obj22;
            autoRedirect = autoRedirect3;
            obj2 = obj32;
            obj3 = obj37;
            obj4 = obj24;
            obj5 = obj25;
            i = i2;
            obj6 = obj26;
            obj7 = obj27;
            obj8 = obj36;
            obj9 = obj35;
            obj10 = obj34;
            obj11 = obj33;
            obj12 = obj38;
            obj13 = obj23;
            obj14 = obj31;
            obj15 = obj28;
            obj16 = obj29;
            obj17 = obj30;
            obj18 = obj39;
        }
        b.c(descriptor2);
        return new ConfigPayload(i, (ConfigPayload.CleverCache) obj3, (ConfigPayload.ConfigSettings) obj12, (ConfigPayload.Endpoints) obj5, (ConfigPayload.LogMetricsSettings) obj4, (List) obj, (ConfigPayload.UserPrivacy) obj18, (ConfigPayload.ViewAbilitySettings) obj17, (String) obj16, (Boolean) obj15, (Boolean) obj13, (Integer) obj7, (Boolean) obj6, (Integer) obj14, (Boolean) obj2, (Boolean) obj11, (Boolean) obj10, (Boolean) obj9, (Long) obj8, autoRedirect, (r37) null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull ConfigPayload configPayload) {
        cr3.f(g32Var, "encoder");
        cr3.f(configPayload, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        ConfigPayload.write$Self(configPayload, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
