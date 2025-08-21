package com.vungle.ads.internal.network.converters;

import java.io.IOException;
import kotlin.Metadata;
import o.b47;
import o.bu0;
import o.cr3;
import o.dd8;
import o.hk6;
import o.iv3;
import o.nf1;
import o.nu3;
import o.qu3;
import o.vu2;
import o.vx3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \f*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/vungle/ads/internal/network/converters/JsonConverter;", "E", "Lcom/vungle/ads/internal/network/converters/Converter;", "Lo/hk6;", "Lo/vx3;", "kType", "<init>", "(Lo/vx3;)V", "responseBody", "convert", "(Lo/hk6;)Ljava/lang/Object;", "Lo/vx3;", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class JsonConverter<E> implements Converter<hk6, E> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final nu3 json = iv3.b(null, new vu2() { // from class: com.vungle.ads.internal.network.converters.JsonConverter$Companion$json$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((qu3) obj);
            return dd8.a;
        }

        public final void invoke(@NotNull qu3 qu3Var) {
            cr3.f(qu3Var, "$this$Json");
            qu3Var.f(true);
            qu3Var.d(true);
            qu3Var.e(false);
            qu3Var.c(true);
        }
    }, 1, null);
    @NotNull
    private final vx3 kType;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/vungle/ads/internal/network/converters/JsonConverter$Companion;", "", "<init>", "()V", "Lo/nu3;", "json", "Lo/nu3;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public JsonConverter(@NotNull vx3 vx3Var) {
        cr3.f(vx3Var, "kType");
        this.kType = vx3Var;
    }

    @Override // com.vungle.ads.internal.network.converters.Converter
    @Nullable
    public E convert(@Nullable hk6 hk6Var) throws IOException {
        if (hk6Var != null) {
            try {
                String string = hk6Var.string();
                if (string != null) {
                    E e = (E) json.b(b47.c(nu3.d.a(), this.kType), string);
                    bu0.a(hk6Var, null);
                    return e;
                }
            } finally {
            }
        }
        bu0.a(hk6Var, null);
        return null;
    }
}
