package io.intercom.android.sdk.helpcenter.search;

import io.intercom.android.sdk.helpcenter.search.HelpCenterArticleSearchResponse;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import o.cr3;
import o.g32;
import o.j37;
import o.kq7;
import o.le1;
import o.qz0;
import o.r37;
import o.sz0;
import o.ux3;
import o.zw2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"io/intercom/android/sdk/helpcenter/search/HelpCenterArticleSearchResponse.$serializer", "Lo/zw2;", "Lio/intercom/android/sdk/helpcenter/search/HelpCenterArticleSearchResponse;", "<init>", "()V", "", "Lo/ux3;", "childSerializers", "()[Lo/ux3;", "Lo/le1;", "decoder", "deserialize", "(Lo/le1;)Lio/intercom/android/sdk/helpcenter/search/HelpCenterArticleSearchResponse;", "Lo/g32;", "encoder", "value", "Lo/dd8;", "serialize", "(Lo/g32;Lio/intercom/android/sdk/helpcenter/search/HelpCenterArticleSearchResponse;)V", "Lo/j37;", "getDescriptor", "()Lo/j37;", "descriptor", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes5.dex */
public final class HelpCenterArticleSearchResponse$$serializer implements zw2 {
    @NotNull
    public static final HelpCenterArticleSearchResponse$$serializer INSTANCE;
    public static final /* synthetic */ j37 descriptor;

    static {
        HelpCenterArticleSearchResponse$$serializer helpCenterArticleSearchResponse$$serializer = new HelpCenterArticleSearchResponse$$serializer();
        INSTANCE = helpCenterArticleSearchResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.intercom.android.sdk.helpcenter.search.HelpCenterArticleSearchResponse", helpCenterArticleSearchResponse$$serializer, 5);
        pluginGeneratedSerialDescriptor.l("id", false);
        pluginGeneratedSerialDescriptor.l("summary", true);
        pluginGeneratedSerialDescriptor.l("title", true);
        pluginGeneratedSerialDescriptor.l("url", true);
        pluginGeneratedSerialDescriptor.l("highlight", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private HelpCenterArticleSearchResponse$$serializer() {
    }

    @Override // o.zw2
    @NotNull
    public ux3[] childSerializers() {
        kq7 kq7Var = kq7.a;
        return new ux3[]{kq7Var, kq7Var, kq7Var, kq7Var, HelpCenterArticleSearchResponse$Highlight$$serializer.INSTANCE};
    }

    @Override // o.vk1
    @NotNull
    public HelpCenterArticleSearchResponse deserialize(@NotNull le1 le1Var) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Object obj;
        cr3.f(le1Var, "decoder");
        j37 descriptor2 = getDescriptor();
        qz0 b = le1Var.b(descriptor2);
        String str5 = null;
        if (b.n()) {
            String p = b.p(descriptor2, 0);
            String p2 = b.p(descriptor2, 1);
            String p3 = b.p(descriptor2, 2);
            String p4 = b.p(descriptor2, 3);
            obj = b.u(descriptor2, 4, HelpCenterArticleSearchResponse$Highlight$$serializer.INSTANCE, null);
            str = p;
            str4 = p4;
            str3 = p3;
            str2 = p2;
            i = 31;
        } else {
            String str6 = null;
            String str7 = null;
            String str8 = null;
            Object obj2 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int k = b.k(descriptor2);
                if (k == -1) {
                    z = false;
                } else if (k == 0) {
                    str5 = b.p(descriptor2, 0);
                    i2 |= 1;
                } else if (k == 1) {
                    str6 = b.p(descriptor2, 1);
                    i2 |= 2;
                } else if (k == 2) {
                    str7 = b.p(descriptor2, 2);
                    i2 |= 4;
                } else if (k == 3) {
                    str8 = b.p(descriptor2, 3);
                    i2 |= 8;
                } else if (k != 4) {
                    throw new UnknownFieldException(k);
                } else {
                    obj2 = b.u(descriptor2, 4, HelpCenterArticleSearchResponse$Highlight$$serializer.INSTANCE, obj2);
                    i2 |= 16;
                }
            }
            i = i2;
            str = str5;
            str2 = str6;
            str3 = str7;
            str4 = str8;
            obj = obj2;
        }
        b.c(descriptor2);
        return new HelpCenterArticleSearchResponse(i, str, str2, str3, str4, (HelpCenterArticleSearchResponse.Highlight) obj, (r37) null);
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return descriptor;
    }

    @Override // o.t37
    public void serialize(@NotNull g32 g32Var, @NotNull HelpCenterArticleSearchResponse helpCenterArticleSearchResponse) {
        cr3.f(g32Var, "encoder");
        cr3.f(helpCenterArticleSearchResponse, "value");
        j37 descriptor2 = getDescriptor();
        sz0 b = g32Var.b(descriptor2);
        HelpCenterArticleSearchResponse.write$Self(helpCenterArticleSearchResponse, b, descriptor2);
        b.c(descriptor2);
    }

    @Override // o.zw2
    @NotNull
    public ux3[] typeParametersSerializers() {
        return zw2.a.a(this);
    }
}
