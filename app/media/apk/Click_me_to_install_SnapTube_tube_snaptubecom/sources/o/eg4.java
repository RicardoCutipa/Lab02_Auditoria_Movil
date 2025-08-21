package o;

import com.snaptube.plugin.PluginId;
import com.snaptube.premium.configs.Config;
import o.oc3;
/* loaded from: classes4.dex */
public class eg4 {
    public oc3 a;

    public void a() {
        oc3 oc3Var = this.a;
        if (oc3Var != null) {
            oc3Var.b();
        }
    }

    public void b(gx7 gx7Var, String str, String str2, int i, oc3.a aVar) {
        if (PluginId.FFMPEG.isSupported() && Config.r3()) {
            fu4 fu4Var = new fu4(new pc2(gx7Var, str, str2, i), new i15(gx7Var, str, str2, i));
            this.a = fu4Var;
            fu4Var.a(aVar);
            return;
        }
        i15 i15Var = new i15(gx7Var, str, str2, i);
        this.a = i15Var;
        i15Var.a(aVar);
    }
}
