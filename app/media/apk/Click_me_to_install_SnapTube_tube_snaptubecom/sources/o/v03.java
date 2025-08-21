package o;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.view.BaseGuideView;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public final class v03 {
    public static final v03 a = new v03();

    public static final BaseGuideView a(PlayerGuideAdPos playerGuideAdPos, u03 u03Var) {
        int G;
        BaseGuideView s55Var;
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        if (ho3.k(GlobalConfig.getAppContext(), m03.x(playerGuideAdPos))) {
            G = m03.H(playerGuideAdPos);
        } else {
            G = m03.G(playerGuideAdPos);
        }
        if (G != 11) {
            if (G != 12) {
                if (G != 21) {
                    return null;
                }
                s55Var = new com.snaptube.player_guide.view.a(playerGuideAdPos, u03Var);
            } else {
                s55Var = new xo2(playerGuideAdPos, u03Var);
            }
        } else {
            s55Var = new s55(playerGuideAdPos, u03Var);
        }
        return s55Var;
    }
}
