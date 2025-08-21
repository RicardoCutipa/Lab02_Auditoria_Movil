package o;

import com.dywx.dyapm.DyApmConfig;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public final class ny1 extends DyApmConfig {
    public static final ny1 a = new ny1();
    public static boolean b = true;
    public static boolean c = true;
    public static boolean d = true;
    public static boolean e = true;
    public static int f = 10000;
    public static int g = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    public static int h = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    public static int i = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
    public static Set j = new HashSet();

    @Override // com.dywx.dyapm.DyApmConfig
    public int a() {
        return g;
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public Set b() {
        return j;
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public DyApmConfig.SampleStrategy c() {
        return DyApmConfig.SampleStrategy.DefaultStrategy;
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public boolean d() {
        return false;
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public boolean e() {
        return d;
    }
}
