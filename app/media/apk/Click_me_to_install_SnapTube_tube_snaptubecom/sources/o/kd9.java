package o;

import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dms;
import java.util.Map;
/* loaded from: classes.dex */
public class kd9 implements zz4 {
    public YB a;

    public kd9() {
        this.a = null;
        this.a = bj9.g();
    }

    @Override // o.zz4
    public a02 a(uj9 uj9Var) {
        dms.EW ew = new dms.EW();
        try {
            Map map = uj9Var.e;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = (String) entry.getValue();
                        if (str2 == null) {
                            str2 = "";
                        }
                        ew.NP(str, str2);
                    }
                }
            }
            Jjt NP = this.a.EW(ew.NP(uj9Var.b).EW().EW("videoPreloadLowVersion").EW(6).NP()).NP();
            NP.lc();
            return new hg9(NP, uj9Var);
        } catch (Throwable unused) {
            return null;
        }
    }
}
