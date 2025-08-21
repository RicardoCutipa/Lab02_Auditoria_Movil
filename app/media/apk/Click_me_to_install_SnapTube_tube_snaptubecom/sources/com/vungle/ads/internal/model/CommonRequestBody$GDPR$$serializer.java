package com.vungle.ads.internal.model;

import com.vungle.ads.internal.model.CommonRequestBody;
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
import o.qz0;
import o.sz0;
import o.ux3;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/vungle/ads/internal/model/CommonRequestBody.GDPR.$serializer", "Lo/zw2;", "Lcom/vungle/ads/internal/model/CommonRequestBody$GDPR;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lcom/vungle/ads/internal/model/CommonRequestBody$GDPR;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lcom/vungle/ads/internal/model/CommonRequestBody$GDPR;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class CommonRequestBody$GDPR$$serializer implements zw2 {
    @NotNull
    public static final CommonRequestBody$GDPR$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        CommonRequestBody$GDPR$$serializer commonRequestBody$GDPR$$serializer = new CommonRequestBody$GDPR$$serializer();
        INSTANCE = commonRequestBody$GDPR$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.GDPR", commonRequestBody$GDPR$$serializer, 4);
        pluginGeneratedSerialDescriptor.l("consent_status", false);
        pluginGeneratedSerialDescriptor.l("consent_source", false);
        pluginGeneratedSerialDescriptor.l("consent_timestamp", false);
        pluginGeneratedSerialDescriptor.l("consent_message_version", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private CommonRequestBody$GDPR$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        kq7 kq7Var = kq7.a;
        return new ux3[]{kq7Var, kq7Var, fc4.a, kq7Var};
    }

    @Override // o.vk1
    @NotNull
    public CommonRequestBody.GDPR deserialize(@NotNull le1 le1Var) {
        String str;
        String str2;
        int i;
        String str3;
        long j;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        if (b.n()) {
            String p = b.p(descriptor2, 0);
            String p2 = b.p(descriptor2, 1);
            long H = b.H(descriptor2, 2);
            str = p;
            str2 = b.p(descriptor2, 3);
            str3 = p2;
            j = H;
            i = 15;
        } else {
            String str4 = null;
            String str5 = null;
            long j2 = 0;
            int i2 = 0;
            boolean z = true;
            String str6 = null;
            while (z) {
                int k = b.k(descriptor2);
                if (k == -1) {
                    z = false;
                } else if (k == 0) {
                    str4 = b.p(descriptor2, 0);
                    i2 |= 1;
                } else if (k == 1) {
                    str5 = b.p(descriptor2, 1);
                    i2 |= 2;
                } else if (k == 2) {
                    j2 = b.H(descriptor2, 2);
                    i2 |= 4;
                } else if (k != 3) {
                    throw new UnknownFieldException(k);
                } else {
                    str6 = b.p(descriptor2, 3);
                    i2 |= 8;
                }
            }
            str = str4;
            str2 = str6;
            i = i2;
            str3 = str5;
            j = j2;
        }
        b.c(descriptor2);
        return new CommonRequestBody.GDPR(i, str, str3, j, str2, null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull CommonRequestBody.GDPR gdpr) {
        cr3.f(g32Var, "encoder");
        cr3.f(gdpr, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        CommonRequestBody.GDPR.write$Self(gdpr, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
