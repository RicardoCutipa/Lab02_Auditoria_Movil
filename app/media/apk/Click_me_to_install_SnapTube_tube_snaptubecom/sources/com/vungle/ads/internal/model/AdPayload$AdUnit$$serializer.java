package com.vungle.ads.internal.model;

import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.vungle.ads.internal.model.AdPayload;
import java.util.List;
import java.util.Map;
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
import o.r37;
import o.sz0;
import o.ux3;
import o.vb0;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/AdPayload.AdUnit.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/model/AdPayload$AdUnit;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/model/AdPayload$AdUnit;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/model/AdPayload$AdUnit;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class AdPayload$AdUnit$$serializer implements zw2 {
    @NotNull
    public static final AdPayload$AdUnit$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        AdPayload$AdUnit$$serializer adPayload$AdUnit$$serializer = new AdPayload$AdUnit$$serializer();
        INSTANCE = adPayload$AdUnit$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.AdUnit", adPayload$AdUnit$$serializer, 25);
        pluginGeneratedSerialDescriptor.l("id", true);
        pluginGeneratedSerialDescriptor.l("ad_type", true);
        pluginGeneratedSerialDescriptor.l("ad_source", true);
        pluginGeneratedSerialDescriptor.l("expiry", true);
        pluginGeneratedSerialDescriptor.l("deeplink_url", true);
        pluginGeneratedSerialDescriptor.l("click_coordinates_enabled", true);
        pluginGeneratedSerialDescriptor.l("ad_load_optimization", true);
        pluginGeneratedSerialDescriptor.l("template_heartbeat_check", true);
        pluginGeneratedSerialDescriptor.l("info", true);
        pluginGeneratedSerialDescriptor.l("sleep", true);
        pluginGeneratedSerialDescriptor.l("error_code", true);
        pluginGeneratedSerialDescriptor.l("tpat", true);
        pluginGeneratedSerialDescriptor.l("vm_url", true);
        pluginGeneratedSerialDescriptor.l("ad_market_id", true);
        pluginGeneratedSerialDescriptor.l("notification", true);
        pluginGeneratedSerialDescriptor.l("load_ad", true);
        pluginGeneratedSerialDescriptor.l("viewability", true);
        pluginGeneratedSerialDescriptor.l("template_url", true);
        pluginGeneratedSerialDescriptor.l("template_type", true);
        pluginGeneratedSerialDescriptor.l("template_settings", true);
        pluginGeneratedSerialDescriptor.l(CampaignEx.JSON_KEY_CREATIVE_ID, true);
        pluginGeneratedSerialDescriptor.l("app_id", true);
        pluginGeneratedSerialDescriptor.l("show_close", true);
        pluginGeneratedSerialDescriptor.l("show_close_incentivized", true);
        pluginGeneratedSerialDescriptor.l("ad_size", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AdPayload$AdUnit$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        kq7 kq7Var = kq7.a;
        ux3 t = ae0.t(kq7Var);
        ux3 t2 = ae0.t(kq7Var);
        ux3 t3 = ae0.t(kq7Var);
        qp3 qp3Var = qp3.a;
        ux3 t4 = ae0.t(qp3Var);
        ux3 t5 = ae0.t(kq7Var);
        vb0 vb0Var = vb0.a;
        return new ux3[]{t, t2, t3, t4, t5, ae0.t(vb0Var), ae0.t(vb0Var), ae0.t(vb0Var), ae0.t(kq7Var), ae0.t(qp3Var), ae0.t(qp3Var), ae0.t(AdPayload.TpatSerializer.INSTANCE), ae0.t(kq7Var), ae0.t(kq7Var), ae0.t(new lt(kq7Var)), ae0.t(new lt(kq7Var)), ae0.t(AdPayload$ViewAbility$$serializer.INSTANCE), ae0.t(kq7Var), ae0.t(kq7Var), ae0.t(AdPayload$TemplateSettings$$serializer.INSTANCE), ae0.t(kq7Var), ae0.t(kq7Var), ae0.t(qp3Var), ae0.t(qp3Var), ae0.t(AdPayload$AdSizeInfo$$serializer.INSTANCE)};
    }

    @Override // o.vk1
    @NotNull
    public AdPayload.AdUnit deserialize(@NotNull le1 le1Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str;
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
        Object obj21;
        Object obj22;
        Object obj23;
        int i;
        Object obj24;
        Object obj25;
        int i2;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        if (b.n()) {
            kq7 kq7Var = kq7.a;
            obj22 = b.m(descriptor2, 0, kq7Var, null);
            obj17 = b.m(descriptor2, 1, kq7Var, null);
            obj18 = b.m(descriptor2, 2, kq7Var, null);
            qp3 qp3Var = qp3.a;
            Object m = b.m(descriptor2, 3, qp3Var, null);
            Object m2 = b.m(descriptor2, 4, kq7Var, null);
            vb0 vb0Var = vb0.a;
            Object m3 = b.m(descriptor2, 5, vb0Var, null);
            Object m4 = b.m(descriptor2, 6, vb0Var, null);
            obj20 = b.m(descriptor2, 7, vb0Var, null);
            Object m5 = b.m(descriptor2, 8, kq7Var, null);
            obj21 = b.m(descriptor2, 9, qp3Var, null);
            Object m6 = b.m(descriptor2, 10, qp3Var, null);
            obj19 = m;
            Object m7 = b.m(descriptor2, 11, AdPayload.TpatSerializer.INSTANCE, null);
            Object m8 = b.m(descriptor2, 12, kq7Var, null);
            obj16 = m7;
            obj15 = b.m(descriptor2, 13, kq7Var, null);
            str = m8;
            obj12 = b.m(descriptor2, 14, new lt(kq7Var), null);
            obj13 = b.m(descriptor2, 15, new lt(kq7Var), null);
            Object m9 = b.m(descriptor2, 16, AdPayload$ViewAbility$$serializer.INSTANCE, null);
            Object m10 = b.m(descriptor2, 17, kq7Var, null);
            obj11 = m9;
            obj9 = b.m(descriptor2, 18, kq7Var, null);
            obj10 = m10;
            Object m11 = b.m(descriptor2, 19, AdPayload$TemplateSettings$$serializer.INSTANCE, null);
            Object m12 = b.m(descriptor2, 20, kq7Var, null);
            Object m13 = b.m(descriptor2, 21, kq7Var, null);
            Object m14 = b.m(descriptor2, 22, qp3Var, null);
            obj6 = m2;
            obj8 = m5;
            obj24 = m6;
            obj7 = m4;
            obj4 = b.m(descriptor2, 23, qp3Var, null);
            i = 33554431;
            obj3 = b.m(descriptor2, 24, AdPayload$AdSizeInfo$$serializer.INSTANCE, null);
            obj5 = m14;
            obj2 = m12;
            obj14 = m13;
            obj23 = m3;
            obj = m11;
        } else {
            Object obj26 = null;
            Object obj27 = null;
            obj = null;
            obj2 = null;
            obj3 = null;
            Object obj28 = null;
            Object obj29 = null;
            Object obj30 = null;
            Object obj31 = null;
            Object obj32 = null;
            String str2 = null;
            obj4 = null;
            obj5 = null;
            Object obj33 = null;
            Object obj34 = null;
            Object obj35 = null;
            Object obj36 = null;
            Object obj37 = null;
            Object obj38 = null;
            Object obj39 = null;
            Object obj40 = null;
            Object obj41 = null;
            Object obj42 = null;
            Object obj43 = null;
            Object obj44 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                String str3 = str2;
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        obj27 = obj27;
                        str2 = str3;
                        z = false;
                        continue;
                    case 0:
                        obj33 = b.m(descriptor2, 0, kq7.a, obj33);
                        i3 |= 1;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj34 = obj34;
                        continue;
                    case 1:
                        obj34 = b.m(descriptor2, 1, kq7.a, obj34);
                        i3 |= 2;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj35 = obj35;
                        continue;
                    case 2:
                        obj35 = b.m(descriptor2, 2, kq7.a, obj35);
                        i3 |= 4;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj36 = obj36;
                        continue;
                    case 3:
                        obj36 = b.m(descriptor2, 3, qp3.a, obj36);
                        i3 |= 8;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj37 = obj37;
                        continue;
                    case 4:
                        obj37 = b.m(descriptor2, 4, kq7.a, obj37);
                        i3 |= 16;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj38 = obj38;
                        continue;
                    case 5:
                        obj38 = b.m(descriptor2, 5, vb0.a, obj38);
                        i3 |= 32;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj39 = obj39;
                        continue;
                    case 6:
                        obj39 = b.m(descriptor2, 6, vb0.a, obj39);
                        i3 |= 64;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj40 = obj40;
                        continue;
                    case 7:
                        obj40 = b.m(descriptor2, 7, vb0.a, obj40);
                        i3 |= 128;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj41 = obj41;
                        continue;
                    case 8:
                        obj41 = b.m(descriptor2, 8, kq7.a, obj41);
                        i3 |= 256;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj42 = obj42;
                        continue;
                    case 9:
                        obj42 = b.m(descriptor2, 9, qp3.a, obj42);
                        i3 |= 512;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj43 = obj43;
                        continue;
                    case 10:
                        obj43 = b.m(descriptor2, 10, qp3.a, obj43);
                        i3 |= 1024;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        obj44 = obj44;
                        continue;
                    case 11:
                        obj44 = b.m(descriptor2, 11, AdPayload.TpatSerializer.INSTANCE, obj44);
                        i3 |= 2048;
                        obj27 = obj27;
                        obj26 = obj26;
                        str2 = str3;
                        continue;
                    case 12:
                        i3 |= 4096;
                        str2 = b.m(descriptor2, 12, kq7.a, str3);
                        obj27 = obj27;
                        obj26 = obj26;
                        continue;
                    case 13:
                        obj26 = b.m(descriptor2, 13, kq7.a, obj26);
                        i3 |= FragmentTransaction.TRANSIT_EXIT_MASK;
                        obj27 = obj27;
                        str2 = str3;
                        continue;
                    case 14:
                        obj25 = obj26;
                        obj31 = b.m(descriptor2, 14, new lt(kq7.a), obj31);
                        i3 |= 16384;
                        break;
                    case 15:
                        obj25 = obj26;
                        obj32 = b.m(descriptor2, 15, new lt(kq7.a), obj32);
                        i2 = 32768;
                        i3 |= i2;
                        break;
                    case 16:
                        obj25 = obj26;
                        obj30 = b.m(descriptor2, 16, AdPayload$ViewAbility$$serializer.INSTANCE, obj30);
                        i2 = 65536;
                        i3 |= i2;
                        break;
                    case 17:
                        obj25 = obj26;
                        obj29 = b.m(descriptor2, 17, kq7.a, obj29);
                        i2 = 131072;
                        i3 |= i2;
                        break;
                    case 18:
                        obj25 = obj26;
                        obj28 = b.m(descriptor2, 18, kq7.a, obj28);
                        i2 = 262144;
                        i3 |= i2;
                        break;
                    case 19:
                        obj25 = obj26;
                        obj = b.m(descriptor2, 19, AdPayload$TemplateSettings$$serializer.INSTANCE, obj);
                        i2 = 524288;
                        i3 |= i2;
                        break;
                    case 20:
                        obj25 = obj26;
                        obj2 = b.m(descriptor2, 20, kq7.a, obj2);
                        i2 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        i3 |= i2;
                        break;
                    case 21:
                        obj25 = obj26;
                        obj27 = b.m(descriptor2, 21, kq7.a, obj27);
                        i2 = 2097152;
                        i3 |= i2;
                        break;
                    case 22:
                        obj25 = obj26;
                        obj5 = b.m(descriptor2, 22, qp3.a, obj5);
                        i2 = 4194304;
                        i3 |= i2;
                        break;
                    case 23:
                        obj25 = obj26;
                        obj4 = b.m(descriptor2, 23, qp3.a, obj4);
                        i2 = 8388608;
                        i3 |= i2;
                        break;
                    case 24:
                        obj25 = obj26;
                        obj3 = b.m(descriptor2, 24, AdPayload$AdSizeInfo$$serializer.INSTANCE, obj3);
                        i2 = 16777216;
                        i3 |= i2;
                        break;
                    default:
                        throw new UnknownFieldException(k);
                }
                str2 = str3;
                obj26 = obj25;
            }
            Object obj45 = obj26;
            str = str2;
            obj6 = obj37;
            obj7 = obj39;
            obj8 = obj41;
            obj9 = obj28;
            obj10 = obj29;
            obj11 = obj30;
            obj12 = obj31;
            obj13 = obj32;
            obj14 = obj27;
            obj15 = obj45;
            obj16 = obj44;
            obj17 = obj34;
            obj18 = obj35;
            obj19 = obj36;
            obj20 = obj40;
            obj21 = obj42;
            obj22 = obj33;
            obj23 = obj38;
            i = i3;
            obj24 = obj43;
        }
        b.c(descriptor2);
        return new AdPayload.AdUnit(i, (String) obj22, (String) obj17, (String) obj18, (Integer) obj19, (String) obj6, (Boolean) obj23, (Boolean) obj7, (Boolean) obj20, (String) obj8, (Integer) obj21, (Integer) obj24, (Map) obj16, str, (String) obj15, (List) obj12, (List) obj13, (AdPayload.ViewAbility) obj11, (String) obj10, (String) obj9, (AdPayload.TemplateSettings) obj, (String) obj2, (String) obj14, (Integer) obj5, (Integer) obj4, (AdPayload.AdSizeInfo) obj3, (r37) null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull AdPayload.AdUnit adUnit) {
        cr3.f(g32Var, "encoder");
        cr3.f(adUnit, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        AdPayload.AdUnit.write$Self(adUnit, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
