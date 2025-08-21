package o;

import android.os.Bundle;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.Locale;
import o.lg;
/* loaded from: classes2.dex */
public class m61 implements lg.b {
    public sg a;
    public sg b;

    public static void b(sg sgVar, String str, Bundle bundle) {
        if (sgVar == null) {
            return;
        }
        sgVar.onEvent(str, bundle);
    }

    @Override // o.lg.b
    public void a(int i, Bundle bundle) {
        String string;
        jb4.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle != null && (string = bundle.getString("name")) != null) {
            Bundle bundle2 = bundle.getBundle(SnapAdConstants.KEY_PARAMS);
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            c(string, bundle2);
        }
    }

    public final void c(String str, Bundle bundle) {
        sg sgVar;
        if ("clx".equals(bundle.getString("_o"))) {
            sgVar = this.a;
        } else {
            sgVar = this.b;
        }
        b(sgVar, str, bundle);
    }

    public void d(sg sgVar) {
        this.b = sgVar;
    }

    public void e(sg sgVar) {
        this.a = sgVar;
    }
}
