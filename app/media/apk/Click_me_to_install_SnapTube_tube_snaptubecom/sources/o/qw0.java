package o;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import o.di6;
import o.iq3;
/* loaded from: classes4.dex */
public class qw0 implements iq3 {
    public static List c;
    public static final String[] d = {"snaptube.app", "snaptubevideo.com", "snaptube.in", IntentUtil.INTERNAL_URL_HOST, "dayuwuxian.com", "getsnap.link", "xxxtube.in", "movie.mobiu.space", "and.getsnap.link", "thejeu.com", "nexttop.net", "falconnet.app"};
    public final k35 a;
    public final Context b;

    public qw0(Context context, k35 k35Var) {
        this.a = k35Var;
        this.b = context.getApplicationContext();
    }

    public static List a() {
        return Arrays.asList(d);
    }

    public static List b() {
        List c2 = c();
        if (c2 == null || c2.isEmpty()) {
            return a();
        }
        return c2;
    }

    public static List c() {
        String string = PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.domain_list", null);
        ArrayList arrayList = new ArrayList();
        if (string == null) {
            return arrayList;
        }
        try {
            Collections.addAll(arrayList, string.split("\\|"));
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (c == null) {
            c = b();
        }
        for (String str2 : c) {
            if (str.endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        boolean z;
        di6 request = aVar.request();
        if (d(request.k().i())) {
            di6.a i = request.i();
            i.h("net", this.a.a());
            i.h("Plugin-Version", ci6.d());
            i.h("x-requested-with-version", vv7.y());
            i.t(ci6.a(request.k()));
            request = i.b();
        }
        String str = null;
        try {
            return aVar.a(request);
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("url: ");
            if (request.k() != null) {
                str = request.k().toString();
            }
            sb.append(str);
            IOException iOException = new IOException(sb.toString(), e);
            SnapTubeLogger.e(iOException);
            throw iOException;
        } catch (SecurityException e2) {
            if (ContextCompat.checkSelfPermission(this.b, "android.permission.INTERNET") == 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("INTERNET permission granted: ");
            sb2.append(z);
            sb2.append(", url: ");
            if (request.k() != null) {
                str = request.k().toString();
            }
            sb2.append(str);
            IOException iOException2 = new IOException(sb2.toString(), e2);
            SnapTubeLogger.e(iOException2);
            throw iOException2;
        }
    }
}
