package net.pubnative.mediation.utils;

import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lnet/pubnative/mediation/utils/NewUserProtectionUtils;", "", "()V", "isInNewUserProtection", "", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NewUserProtectionUtils {
    @NotNull
    public static final NewUserProtectionUtils INSTANCE = new NewUserProtectionUtils();

    private NewUserProtectionUtils() {
    }

    @JvmStatic
    public static final boolean isInNewUserProtection() {
        if (GlobalConfig.enableAdNewUserProtection() && GlobalConfig.getFirstLaunchAppDay() <= 1) {
            return true;
        }
        return false;
    }
}
