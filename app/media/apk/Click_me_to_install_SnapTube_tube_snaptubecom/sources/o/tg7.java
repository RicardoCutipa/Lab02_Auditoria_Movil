package o;

import android.content.Context;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.activity.BaseDragonActivity;
import o.ee5;
/* loaded from: classes4.dex */
public class tg7 extends bh8 {
    public tg7(Context context, String str) {
        super(context, str);
    }

    public final df7 A(dl dlVar) {
        return new df7(dlVar);
    }

    @Override // o.bh8
    public String g() {
        if (BaseDragonActivity.F1()) {
            return super.g();
        }
        return "http://staging.api.snaptube.app/adapter/v1/";
    }

    @Override // o.bh8
    public String h() {
        if (BaseDragonActivity.F1()) {
            return super.h();
        }
        return "http://staging.api.snaptube.app/";
    }

    @Override // o.bh8
    public p34 o(n34 n34Var) {
        return new t54(n34Var);
    }

    @Override // o.bh8
    public bj2 p() {
        return new hi0();
    }

    @Override // o.bh8
    public wc3 q(ee5 ee5Var) {
        return new tg1(ee5Var);
    }

    @Override // o.bh8
    public p34 r(ee5 ee5Var, dl dlVar, n34 n34Var, ih3 ih3Var, IYouTubeDataAdapter iYouTubeDataAdapter, l66 l66Var) {
        return new qb4(new wj0(new d79(iYouTubeDataAdapter, PluginId.YOUTUBE_DATA_ADAPTER.getName()), l66Var, A(dlVar)));
    }

    @Override // o.bh8
    public ee5.a s(ee5.a aVar, ih3 ih3Var, k35 k35Var) {
        ee5.a s = super.s(aVar, ih3Var, k35Var);
        s.a(new qw0(i(), k35Var));
        s.j(new he5());
        return s;
    }
}
