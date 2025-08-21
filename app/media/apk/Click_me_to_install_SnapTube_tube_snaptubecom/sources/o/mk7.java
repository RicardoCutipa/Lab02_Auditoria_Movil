package o;

import android.content.Context;
import android.content.Intent;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.ads.SplashAdManager;
import java.util.HashMap;
import java.util.Map;
import o.kg3;
/* loaded from: classes4.dex */
public final class mk7 implements kg3 {
    @Override // o.kg3
    public boolean c(Context context, boolean z, String str, String str2, boolean z2) {
        cr3.f(context, "context");
        Intent intent = new Intent(context, SplashAdActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.putExtra("show_cover_bg", z2);
        intent.putExtra("force_show", z);
        intent.putExtra("entrance", str);
        intent.putExtra(IntentUtil.POS, str2);
        intent.putExtra("use_cache", true);
        return NavigationManager.q1(context, intent);
    }

    @Override // o.kg3
    public boolean d(Context context, boolean z, String str, String str2, boolean z2, Map map) {
        cr3.f(context, "context");
        Intent intent = new Intent(context, SplashAdActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.putExtra("show_cover_bg", z2);
        intent.putExtra("force_show", z);
        intent.putExtra("entrance", str);
        intent.putExtra(IntentUtil.POS, str2);
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
            intent.putExtra("extras", hashMap);
        }
        return NavigationManager.q1(context, intent);
    }

    @Override // o.kg3
    public boolean e() {
        return SplashAdManager.d0().k0();
    }

    @Override // o.hc3
    public String getName() {
        return kg3.a.a(this);
    }
}
