package com.vungle.ads.internal.signals;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.vungle.ads.internal.model.UnclosedAd$$serializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import o.cr3;
import o.fc4;
import o.g32;
import o.j37;
import o.kq7;
import o.le1;
import o.lt;
import o.qp3;
import o.qz0;
import o.sz0;
import o.ux3;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/signals/SessionData.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/signals/SessionData;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/signals/SessionData;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/signals/SessionData;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class SessionData$$serializer implements zw2 {
    @NotNull
    public static final SessionData$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        SessionData$$serializer sessionData$$serializer = new SessionData$$serializer();
        INSTANCE = sessionData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SessionData", sessionData$$serializer, 7);
        pluginGeneratedSerialDescriptor.l("103", false);
        pluginGeneratedSerialDescriptor.l(StatisticData.ERROR_CODE_IO_ERROR, true);
        pluginGeneratedSerialDescriptor.l(StatisticData.ERROR_CODE_NOT_FOUND, true);
        pluginGeneratedSerialDescriptor.l("106", true);
        pluginGeneratedSerialDescriptor.l("102", true);
        pluginGeneratedSerialDescriptor.l("104", true);
        pluginGeneratedSerialDescriptor.l("105", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SessionData$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        lt ltVar = new lt(SignaledAd$$serializer.INSTANCE);
        lt ltVar2 = new lt(UnclosedAd$$serializer.INSTANCE);
        qp3 qp3Var = qp3.a;
        fc4 fc4Var = fc4.a;
        return new ux3[]{qp3Var, kq7.a, fc4Var, ltVar, fc4Var, qp3Var, ltVar2};
    }

    @Override // o.vk1
    @NotNull
    public SessionData deserialize(@NotNull le1 le1Var) {
        int i;
        Object obj;
        int i2;
        long j;
        int i3;
        String str;
        Object obj2;
        long j2;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        int i4 = 2;
        if (b.n()) {
            int F = b.F(descriptor2, 0);
            String p = b.p(descriptor2, 1);
            long H = b.H(descriptor2, 2);
            obj2 = b.u(descriptor2, 3, new lt(SignaledAd$$serializer.INSTANCE), null);
            long H2 = b.H(descriptor2, 4);
            int F2 = b.F(descriptor2, 5);
            obj = b.u(descriptor2, 6, new lt(UnclosedAd$$serializer.INSTANCE), null);
            i = F;
            i2 = F2;
            j = H2;
            str = p;
            j2 = H;
            i3 = 127;
        } else {
            long j3 = 0;
            Object obj3 = null;
            String str2 = null;
            Object obj4 = null;
            long j4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                switch (k) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        i7 |= 1;
                        i5 = b.F(descriptor2, 0);
                        continue;
                    case 1:
                        str2 = b.p(descriptor2, 1);
                        i7 |= 2;
                        continue;
                    case 2:
                        j4 = b.H(descriptor2, i4);
                        i7 |= 4;
                        break;
                    case 3:
                        obj4 = b.u(descriptor2, 3, new lt(SignaledAd$$serializer.INSTANCE), obj4);
                        i7 |= 8;
                        i4 = 2;
                        break;
                    case 4:
                        j3 = b.H(descriptor2, 4);
                        i7 |= 16;
                        i4 = 2;
                        break;
                    case 5:
                        i6 = b.F(descriptor2, 5);
                        i7 |= 32;
                        i4 = 2;
                        break;
                    case 6:
                        obj3 = b.u(descriptor2, 6, new lt(UnclosedAd$$serializer.INSTANCE), obj3);
                        i7 |= 64;
                        i4 = 2;
                        break;
                    default:
                        throw new UnknownFieldException(k);
                }
            }
            i = i5;
            obj = obj3;
            i2 = i6;
            j = j3;
            i3 = i7;
            str = str2;
            obj2 = obj4;
            j2 = j4;
        }
        b.c(descriptor2);
        return new SessionData(i3, i, str, j2, (List) obj2, j, i2, (List) obj, null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull SessionData sessionData) {
        cr3.f(g32Var, "encoder");
        cr3.f(sessionData, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        SessionData.write$Self(sessionData, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
