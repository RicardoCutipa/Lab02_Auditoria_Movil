package o;

import android.content.Context;
import android.webkit.URLUtil;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
/* loaded from: classes3.dex */
public class s81 extends l81 {
    public final String g;
    public final boolean h;

    public s81(String str, String str2, PlayerGuideAdPos playerGuideAdPos, boolean z) {
        super("website", str, playerGuideAdPos);
        this.g = str2;
        this.h = z;
    }

    @Override // o.l81
    public boolean g() {
        if (super.g() && URLUtil.isValidUrl(this.g)) {
            return true;
        }
        return false;
    }

    @Override // o.l81
    public boolean h(Context context) {
        co3.a(this.d);
        if (this.h) {
            NavigationManager.V0(context, this.g, 1);
            return true;
        }
        return NavigationManager.Z0(context, this.g, 1);
    }
}
