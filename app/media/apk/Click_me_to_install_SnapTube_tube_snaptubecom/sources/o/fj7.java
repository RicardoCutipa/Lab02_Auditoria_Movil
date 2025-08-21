package o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.sites.SpeeddialInfo;
import java.net.URISyntaxException;
/* loaded from: classes4.dex */
public final class fj7 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(Context context, Intent intent) {
            String str;
            Uri data;
            ComponentName component;
            if (context == null) {
                return false;
            }
            if (intent != null && (component = intent.getComponent()) != null) {
                str = component.getPackageName();
            } else {
                str = null;
            }
            if (wq7.y(str, "com.android.vending", false, 2, null) && intent != null && (data = intent.getData()) != null) {
                data.getQueryParameter("id");
            }
            return false;
        }

        public final boolean b(Context context, SpeeddialInfo speeddialInfo) {
            cr3.f(speeddialInfo, "info");
            if (context == null) {
                return false;
            }
            String url = speeddialInfo.getUrl();
            cr3.e(url, "info.url");
            if (c(context, url)) {
                return true;
            }
            String url2 = speeddialInfo.getUrl();
            cr3.e(url2, "info.url");
            if (!wq7.M(url2, "intent://", false, 2, null)) {
                return false;
            }
            try {
                return a(context, NavigationManager.m1(context, speeddialInfo.getUrl()));
            } catch (URISyntaxException unused) {
                return false;
            }
        }

        public final boolean c(Context context, String str) {
            cr3.f(str, "url");
            PlayerGuideAdPos b = mj7.c().b(str);
            if (b == null) {
                return false;
            }
            m03.b0().z(b);
            return true;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
