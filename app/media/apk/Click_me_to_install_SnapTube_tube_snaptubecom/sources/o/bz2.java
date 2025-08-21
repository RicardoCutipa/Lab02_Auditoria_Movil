package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.R;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
/* loaded from: classes3.dex */
public class bz2 extends com.snaptube.player_guide.resAction.d {
    public final AppRes i;
    public final boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz2(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public String f(Context context, AppRes appRes) {
        cr3.f(context, "context");
        cr3.f(appRes, "appRes");
        String str = appRes.getBaseInfo().a;
        if (!TextUtils.isEmpty(str) && cr3.a(str, GlobalConfig.getSnapCleanerPackageName(go3.d))) {
            String string = context.getString(R.string.cleaner_toast_to_gp);
            cr3.e(string, "context.getString(com.wa…ring.cleaner_toast_to_gp)");
            return string;
        }
        return "";
    }

    @Override // com.snaptube.player_guide.resAction.d
    public Intent i(Context context) {
        cr3.f(context, "context");
        return bs5.b(context, this.i.getBaseInfo().a, this.i.getLog().e);
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean k() {
        if (super.k() && this.i.getLog() != null && !TextUtils.isEmpty(this.i.getLog().e)) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        String str;
        String str2;
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        r(context);
        AppRes.a baseInfo = this.i.getBaseInfo();
        if (baseInfo != null) {
            str = baseInfo.a;
        } else {
            str = null;
        }
        AppRes.b guideTask = this.i.getGuideTask();
        if (guideTask != null) {
            str2 = guideTask.q;
        } else {
            str2 = null;
        }
        com.snaptube.player_guide.j.e(str, "go_to_gp_page", str2, null);
        return bs5.e(context, this.i.getLog().e, this.i.getBaseInfo().a, this.i.getGuideTask().f386o, this.i.getGuideTask().n);
    }
}
