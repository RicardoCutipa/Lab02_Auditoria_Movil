package o;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public class ye2 implements od3 {
    public String a;
    public boolean b = false;

    @Override // o.od3
    public void a(Fragment fragment, Card card) {
        if (!this.b && (fragment instanceof db3)) {
            String m = ((db3) fragment).m();
            if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(m) && this.a.contains(m)) {
                PhoenixApplication.E.j("feed_first_card_exposure_after_splash_ad");
                this.b = true;
            }
        }
    }
}
