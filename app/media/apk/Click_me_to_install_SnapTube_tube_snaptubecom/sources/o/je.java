package o;

import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import java.util.Arrays;
import o.m83;
/* loaded from: classes4.dex */
public final class je implements m83 {
    @Override // o.m83
    public zc3 b() {
        zc3 K = ((un) fb1.a(PhoenixApplication.y())).K();
        cr3.e(K, "get<AppDependencies>(Pho…text()).nativeAdManager()");
        return K;
    }

    @Override // o.m83
    public boolean g() {
        boolean P = PhoenixApplication.B().P();
        long currentTimeMillis = System.currentTimeMillis();
        if (P) {
            Config.G6(currentTimeMillis);
            return false;
        } else if ((currentTimeMillis - Config.o2()) / 1000 < Config.p2()) {
            return false;
        } else {
            return Config.S2();
        }
    }

    @Override // o.hc3
    public String getName() {
        return m83.a.a(this);
    }

    @Override // o.m83
    public void j(String... strArr) {
        cr3.f(strArr, "list");
        ((un) fb1.a(PhoenixApplication.y())).i().b((String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
