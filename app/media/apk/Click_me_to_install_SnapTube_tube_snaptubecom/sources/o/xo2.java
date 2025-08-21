package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.R;
import java.util.Map;
/* loaded from: classes3.dex */
public final class xo2 extends s55 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo2(PlayerGuideAdPos playerGuideAdPos, u03 u03Var) {
        super(playerGuideAdPos, u03Var);
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
    }

    @Override // o.s55, com.snaptube.player_guide.view.BaseGuideView
    public boolean f() {
        if (b() == null) {
            return false;
        }
        View b = bv8.b(b(), R.layout.guide_follow_dialog);
        cr3.e(b, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!o(b)) {
            return false;
        }
        return super.k(b);
    }

    public final boolean o(View view) {
        Map map;
        ImageView imageView = (ImageView) view.findViewById(R.id.guide_icon);
        TextView textView = (TextView) view.findViewById(R.id.guide_title);
        u03 j = j();
        if (j != null) {
            map = j.c();
        } else {
            map = null;
        }
        if (map == null || !d().k(c(), view, Boolean.TRUE)) {
            return false;
        }
        String str = (String) map.get(IPlayerGuideConfig.Key.GUIDE_TITLE.name());
        if (str != null) {
            textView.setVisibility(0);
            textView.setText(str);
        }
        String str2 = (String) map.get(IPlayerGuideConfig.Key.GUIDE_ICON_URL.name());
        if (str2 != null) {
            imageView.setVisibility(0);
            ImageLoaderWrapper.c().b(b()).o(str2).d(true).g(imageView);
        }
        return true;
    }
}
