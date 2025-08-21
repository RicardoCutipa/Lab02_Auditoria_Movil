package io.intercom.android.sdk.api;

import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.fp4;
import o.iv3;
import o.qu3;
import o.vu2;
import o.vy3;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lio/intercom/android/sdk/api/KotlinXConvertorFactory;", "", "()V", "getConvertorFactory", "Lretrofit2/Converter$Factory;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class KotlinXConvertorFactory {
    @NotNull
    public static final KotlinXConvertorFactory INSTANCE = new KotlinXConvertorFactory();

    private KotlinXConvertorFactory() {
    }

    @NotNull
    public final Converter.Factory getConvertorFactory() {
        return vy3.a(iv3.b(null, new vu2() { // from class: io.intercom.android.sdk.api.KotlinXConvertorFactory$getConvertorFactory$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((qu3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull qu3 qu3Var) {
                cr3.f(qu3Var, "$this$Json");
                qu3Var.g(true);
                qu3Var.f(true);
            }
        }, 1, null), fp4.e.a("application/json"));
    }
}
