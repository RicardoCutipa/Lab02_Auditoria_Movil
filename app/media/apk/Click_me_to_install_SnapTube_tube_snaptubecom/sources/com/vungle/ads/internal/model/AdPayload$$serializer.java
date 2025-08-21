package com.vungle.ads.internal.model;

import com.mbridge.msdk.foundation.entity.b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import o.ae0;
import o.cr3;
import o.ex3;
import o.g32;
import o.h34;
import o.j37;
import o.kq7;
import o.le1;
import o.lt;
import o.qz0;
import o.sz0;
import o.ux3;
import o.vb0;
import o.ve6;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/AdPayload.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/model/AdPayload;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/model/AdPayload;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/model/AdPayload;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class AdPayload$$serializer implements zw2 {
    @NotNull
    public static final AdPayload$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        AdPayload$$serializer adPayload$$serializer = new AdPayload$$serializer();
        INSTANCE = adPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload", adPayload$$serializer, 5);
        pluginGeneratedSerialDescriptor.l(b.JSON_KEY_ADS, true);
        pluginGeneratedSerialDescriptor.l("config", true);
        pluginGeneratedSerialDescriptor.l("mraidFiles", true);
        pluginGeneratedSerialDescriptor.l("incentivizedTextSettings", true);
        pluginGeneratedSerialDescriptor.l("assetsFullyDownloaded", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AdPayload$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        ux3 t = ae0.t(new lt(AdPayload$PlacementAdUnit$$serializer.INSTANCE));
        ux3 t2 = ae0.t(ConfigPayload$$serializer.INSTANCE);
        ex3 b = ve6.b(ConcurrentHashMap.class);
        kq7 kq7Var = kq7.a;
        return new ux3[]{t, t2, new ContextualSerializer(b, null, new ux3[]{kq7Var, kq7Var}), new h34(kq7Var, kq7Var), vb0.a};
    }

    @Override // o.vk1
    @NotNull
    public AdPayload deserialize(@NotNull le1 le1Var) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        int i;
        Object obj4;
        Object obj5;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        int i2 = 3;
        int i3 = 1;
        if (b.n()) {
            obj = b.m(descriptor2, 0, new lt(AdPayload$PlacementAdUnit$$serializer.INSTANCE), null);
            obj4 = b.m(descriptor2, 1, ConfigPayload$$serializer.INSTANCE, null);
            ex3 b2 = ve6.b(ConcurrentHashMap.class);
            kq7 kq7Var = kq7.a;
            obj2 = b.u(descriptor2, 2, new ContextualSerializer(b2, null, new ux3[]{kq7Var, kq7Var}), null);
            obj3 = b.u(descriptor2, 3, new h34(kq7Var, kq7Var), null);
            i = 31;
            z = b.v(descriptor2, 4);
        } else {
            obj = null;
            Object obj6 = null;
            Object obj7 = null;
            Object obj8 = null;
            boolean z2 = false;
            int i4 = 0;
            boolean z3 = true;
            while (z3) {
                int k = b.k(descriptor2);
                if (k != -1) {
                    if (k == 0) {
                        obj5 = null;
                        obj = b.m(descriptor2, 0, new lt(AdPayload$PlacementAdUnit$$serializer.INSTANCE), obj);
                        i4 |= 1;
                    } else if (k == i3) {
                        obj5 = null;
                        obj8 = b.m(descriptor2, 1, ConfigPayload$$serializer.INSTANCE, obj8);
                        i4 |= 2;
                    } else if (k == 2) {
                        ex3 b3 = ve6.b(ConcurrentHashMap.class);
                        ux3[] ux3VarArr = new ux3[2];
                        kq7 kq7Var2 = kq7.a;
                        ux3VarArr[0] = kq7Var2;
                        ux3VarArr[i3] = kq7Var2;
                        obj5 = null;
                        obj6 = b.u(descriptor2, 2, new ContextualSerializer(b3, null, ux3VarArr), obj6);
                        i4 |= 4;
                    } else if (k == i2) {
                        kq7 kq7Var3 = kq7.a;
                        obj7 = b.u(descriptor2, i2, new h34(kq7Var3, kq7Var3), obj7);
                        i4 |= 8;
                    } else if (k != 4) {
                        throw new UnknownFieldException(k);
                    } else {
                        z2 = b.v(descriptor2, 4);
                        i4 |= 16;
                    }
                    i2 = 3;
                    i3 = 1;
                } else {
                    i3 = 1;
                    z3 = false;
                }
            }
            obj2 = obj6;
            obj3 = obj7;
            z = z2;
            i = i4;
            obj4 = obj8;
        }
        b.c(descriptor2);
        return new AdPayload(i, (List) obj, (ConfigPayload) obj4, (ConcurrentHashMap) obj2, (Map) obj3, z, null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull AdPayload adPayload) {
        cr3.f(g32Var, "encoder");
        cr3.f(adPayload, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        AdPayload.write$Self(adPayload, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
