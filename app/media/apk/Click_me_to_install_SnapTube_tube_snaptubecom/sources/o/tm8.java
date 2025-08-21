package o;

import androidx.fragment.app.Fragment;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.activity.SimpleVideoDetailFragment;
import com.snaptube.premium.activity.YtbVideoDetailsFragment;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.moweb.YtbVideoDetailsWebFragment;
/* loaded from: classes4.dex */
public final class tm8 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Fragment a(String str, String str2, String str3, String str4) {
            cr3.f(str, "url");
            cr3.f(str2, "videoUrl");
            cr3.f(str3, "videoTitle");
            cr3.f(str4, IntentUtil.POS);
            if (fb9.f(str2)) {
                if (Config.R4()) {
                    YtbVideoDetailsWebFragment ytbVideoDetailsWebFragment = new YtbVideoDetailsWebFragment();
                    ytbVideoDetailsWebFragment.n5(str);
                    return ytbVideoDetailsWebFragment;
                }
                YtbVideoDetailsFragment ytbVideoDetailsFragment = new YtbVideoDetailsFragment();
                ytbVideoDetailsFragment.j5(str);
                ytbVideoDetailsFragment.f5(false);
                ytbVideoDetailsFragment.L5(str3, str4);
                return ytbVideoDetailsFragment;
            }
            SimpleVideoDetailFragment simpleVideoDetailFragment = new SimpleVideoDetailFragment();
            simpleVideoDetailFragment.M2(str3);
            return simpleVideoDetailFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
