package o;

import android.content.Context;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.services.AlarmService;
/* loaded from: classes3.dex */
public class xx5 implements AlarmService.g {
    public static final long a = Config.T0();
    public static final long b = Config.B1();
    public static final xx5 c = new xx5();

    public static xx5 b() {
        return c;
    }

    @Override // com.wandoujia.base.services.AlarmService.g
    public void a(Context context, AlarmService.d dVar) {
        if (c() && PhoenixApplication.H().t()) {
            PhoenixApplication.H().n(context);
        }
    }

    public boolean c() {
        long currentTimeMillis = System.currentTimeMillis() - Config.w0();
        boolean N3 = Config.N3();
        if (currentTimeMillis >= 0 && ((!N3 || currentTimeMillis < a) && (N3 || currentTimeMillis < b))) {
            return false;
        }
        return true;
    }
}
