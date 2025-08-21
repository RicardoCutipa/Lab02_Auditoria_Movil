package o;

import android.content.Context;
import android.os.Bundle;
import com.snaptube.premium.navigator.LaunchFlag;
/* loaded from: classes4.dex */
public interface dd3 {

    /* loaded from: classes4.dex */
    public static final class a {
        public static /* synthetic */ void a(dd3 dd3Var, Context context, String str, Bundle bundle, LaunchFlag launchFlag, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    bundle = null;
                }
                if ((i & 8) != 0) {
                    launchFlag = LaunchFlag.STANDARD;
                }
                dd3Var.a(context, str, bundle, launchFlag);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
        }
    }

    void a(Context context, String str, Bundle bundle, LaunchFlag launchFlag);
}
