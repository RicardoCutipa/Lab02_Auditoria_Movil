package o;

import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.moweb.moutils.SecondTabWebData;
/* loaded from: classes4.dex */
public final class y07 {
    public static final a a = new a(null);
    public static final SecondTabWebData b = Config.I1();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String a() {
            SecondTabWebData secondTabWebData = y07.b;
            if (secondTabWebData != null) {
                return secondTabWebData.getUrl();
            }
            return null;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
