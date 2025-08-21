package com.vungle.ads.internal.signals;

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
import o.qp3;
import o.qz0;
import o.sz0;
import o.ux3;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/signals/SignaledAd.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/signals/SignaledAd;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/signals/SignaledAd;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/signals/SignaledAd;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class SignaledAd$$serializer implements zw2 {
    @NotNull
    public static final SignaledAd$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        SignaledAd$$serializer signaledAd$$serializer = new SignaledAd$$serializer();
        INSTANCE = signaledAd$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SignaledAd", signaledAd$$serializer, 5);
        pluginGeneratedSerialDescriptor.l("500", true);
        pluginGeneratedSerialDescriptor.l("109", false);
        pluginGeneratedSerialDescriptor.l("107", true);
        pluginGeneratedSerialDescriptor.l("110", true);
        pluginGeneratedSerialDescriptor.l("108", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SignaledAd$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        kq7 kq7Var = kq7.a;
        ux3 t = ae0.t(kq7Var);
        ux3 t2 = ae0.t(kq7Var);
        fc4 fc4Var = fc4.a;
        return new ux3[]{t, fc4Var, t2, fc4Var, qp3.a};
    }

    @Override // o.vk1
    @NotNull
    public SignaledAd deserialize(@NotNull le1 le1Var) {
        long j;
        int i;
        Object obj;
        long j2;
        int i2;
        Object obj2;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        int i3 = 3;
        if (b.n()) {
            kq7 kq7Var = kq7.a;
            Object m = b.m(descriptor2, 0, kq7Var, null);
            long H = b.H(descriptor2, 1);
            obj2 = b.m(descriptor2, 2, kq7Var, null);
            long H2 = b.H(descriptor2, 3);
            i = 31;
            i2 = b.F(descriptor2, 4);
            obj = m;
            j2 = H;
            j = H2;
        } else {
            j = 0;
            Object obj3 = null;
            Object obj4 = null;
            long j3 = 0;
            int i4 = 0;
            int i5 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                if (k == -1) {
                    i3 = 3;
                    z = false;
                } else if (k == 0) {
                    obj3 = b.m(descriptor2, 0, kq7.a, obj3);
                    i5 |= 1;
                    i3 = 3;
                } else if (k == 1) {
                    j3 = b.H(descriptor2, 1);
                    i5 |= 2;
                } else if (k == 2) {
                    obj4 = b.m(descriptor2, 2, kq7.a, obj4);
                    i5 |= 4;
                } else if (k == i3) {
                    j = b.H(descriptor2, i3);
                    i5 |= 8;
                } else if (k != 4) {
                    throw new UnknownFieldException(k);
                } else {
                    i4 = b.F(descriptor2, 4);
                    i5 |= 16;
                }
            }
            i = i5;
            obj = obj3;
            j2 = j3;
            i2 = i4;
            obj2 = obj4;
        }
        b.c(descriptor2);
        return new SignaledAd(i, (String) obj, j2, (String) obj2, j, i2, null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull SignaledAd signaledAd) {
        cr3.f(g32Var, "encoder");
        cr3.f(signaledAd, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        SignaledAd.write$Self(signaledAd, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
