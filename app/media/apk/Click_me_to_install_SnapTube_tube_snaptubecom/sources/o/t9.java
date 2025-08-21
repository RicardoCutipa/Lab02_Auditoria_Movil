package o;

import com.dayuwuxian.safebox.config.Preference;
import com.snaptube.ads.base.AdsPos;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/* loaded from: classes3.dex */
public final class t9 {
    public static final a a = new a(null);
    public static final AdsPos b;
    public static final String c;
    public static final String d;
    public static final Preference e;
    public static final Preference f;

    /* loaded from: classes3.dex */
    public static final class a {
        public static final /* synthetic */ rx3[] a = {ve6.g(new MutablePropertyReference1Impl(a.class, "prefLastExecutionType", "getPrefLastExecutionType()I", 0)), ve6.g(new MutablePropertyReference1Impl(a.class, "prefLastExecutionDate", "getPrefLastExecutionDate()J", 0))};

        public a() {
        }

        public final boolean a() {
            if (GlobalConfig.getFirstLaunchAppDay() <= GlobalConfig.getNumberOfDaysInNewUser()) {
                return true;
            }
            return false;
        }

        public final void b(long j) {
            t9.f.g(this, a[1], Long.valueOf(j));
        }

        public final void c(int i) {
            t9.e.g(this, a[0], Integer.valueOf(i));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        AdsPos adsPos = AdsPos.START_DOWNLOAD_INTERSTITIAL;
        b = adsPos;
        String str = adsPos.pos() + "_last_execution_type";
        c = str;
        String str2 = adsPos.pos() + "_last_execution_date";
        d = str2;
        e = new Preference(str, 0, null, GlobalConfig.getGenericSharedPrefs(), 4, null);
        f = new Preference(str2, 0L, null, GlobalConfig.getGenericSharedPrefs(), 4, null);
    }
}
