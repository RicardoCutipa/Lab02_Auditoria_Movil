package o;

import androidx.fragment.app.Fragment;
import com.snaptube.search.view.InsSearchFragment;
import com.snaptube.search.view.SearchFacebookFragment;
import com.snaptube.search.view.SearchLoginGuideFragment;
import com.snaptube.search.view.SearchTikTokFragment;
import kotlin.NoWhenBranchMatchedException;
import o.nh7;
/* loaded from: classes4.dex */
public abstract class oh7 {
    public static final Fragment a(nh7 nh7Var, Boolean bool) {
        boolean g;
        cr3.f(nh7Var, "<this>");
        if (bool != null) {
            g = bool.booleanValue();
        } else {
            g = nh7Var.g();
        }
        if (g && nh7Var.h()) {
            if (cr3.a(nh7Var, nh7.b.h)) {
                return new SearchFacebookFragment();
            }
            if (cr3.a(nh7Var, nh7.c.h)) {
                return new InsSearchFragment();
            }
            if (cr3.a(nh7Var, nh7.d.h)) {
                return new SearchTikTokFragment();
            }
            throw new NoWhenBranchMatchedException();
        }
        return new SearchLoginGuideFragment();
    }
}
