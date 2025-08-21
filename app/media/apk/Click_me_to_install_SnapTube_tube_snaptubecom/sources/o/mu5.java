package o;

import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public class mu5 {
    public static PlayerGuideAdPos a(IPlayerGuide iPlayerGuide, boolean z) {
        return null;
    }

    public static Boolean b(boolean z) {
        IPlayerGuide M0 = ((j10) fb1.a(GlobalConfig.getAppContext().getApplicationContext())).M0();
        if (yz3.e()) {
            return Boolean.FALSE;
        }
        if (a(M0, z) == null) {
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }
}
