package o;

import com.snaptube.premium.configs.Config;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class wj extends v {
    public static final a b = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.v
    public boolean a(String str) {
        return Config.T2();
    }

    @Override // o.v
    public boolean c(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsKt.R(str, "animeflv", false, 2, null);
    }
}
