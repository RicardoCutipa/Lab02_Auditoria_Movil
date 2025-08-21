package io.intercom.android.sdk.api;

import io.intercom.android.sdk.Injector;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import o.b03;
import o.cr3;
import o.fi6;
import o.fp4;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lio/intercom/android/sdk/api/MessengerApiHelper;", "", "<init>", "()V", "", "", "options", "Lo/fi6;", "optionsMapToRequestBody", "(Ljava/util/Map;)Lo/fi6;", "getDefaultRequestBody$intercom_sdk_base_release", "()Lo/fi6;", "getDefaultRequestBody", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class MessengerApiHelper {
    @NotNull
    public static final MessengerApiHelper INSTANCE = new MessengerApiHelper();

    private MessengerApiHelper() {
    }

    @NotNull
    public final fi6 getDefaultRequestBody$intercom_sdk_base_release() {
        Injector injector = Injector.get();
        Map<String, ? extends Object> map = injector.getUserIdentity().toMap();
        injector.getApi().addSecureHash(map);
        cr3.e(map, "userIdentityMap");
        return optionsMapToRequestBody(map);
    }

    @JvmName(name = "optionsMapToRequestBody")
    @NotNull
    public final fi6 optionsMapToRequestBody(@NotNull Map<String, ? extends Object> map) {
        cr3.f(map, "options");
        fi6.a aVar = fi6.Companion;
        String x = new b03().x(map);
        cr3.e(x, "Gson().toJson(options)");
        return aVar.b(x, fp4.e.a("application/json; charset=utf-8"));
    }
}
