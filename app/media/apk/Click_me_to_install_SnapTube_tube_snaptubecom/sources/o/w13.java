package o;

import com.snaptube.plugin.PluginId;
import com.snaptube.premium.configs.Config;
import o.oc3;
/* loaded from: classes4.dex */
public class w13 {
    public oc3 a;

    public void a() {
        oc3 oc3Var = this.a;
        if (oc3Var != null) {
            oc3Var.b();
        }
    }

    public void b(gx7 gx7Var, String str, String str2, String str3, oc3.a aVar) {
        if (PluginId.FFMPEG.isSupported() && Config.q3()) {
            this.a = new fu4(new uc2(gx7Var, str, str2, str3), new n15(gx7Var, str, str2, str3));
        } else {
            this.a = new n15(gx7Var, str, str2, str3);
        }
        this.a.a(aVar);
    }
}
