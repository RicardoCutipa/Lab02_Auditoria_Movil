package o;

import android.content.Context;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
/* loaded from: classes3.dex */
public class m81 extends l81 {
    public String g;
    public String h;
    public String i;

    public m81(String str, String str2, String str3, String str4, PlayerGuideAdPos playerGuideAdPos) {
        super("download_apk", str, playerGuideAdPos);
        this.g = str2;
        this.h = str3;
        this.i = str4;
    }

    @Override // o.l81
    public boolean g() {
        if (super.g() && m03.O(this.d)) {
            return true;
        }
        return false;
    }

    @Override // o.l81
    public boolean h(Context context) {
        String name;
        String q = m03.q(this.d, null);
        if (!m03.O(this.d)) {
            return false;
        }
        co3.a(this.d);
        IPlayerGuideConfig.a p = m03.p(this.d);
        if (com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.BROADCAST_REFERRER_WHEN_INSTALLED.getName(), Boolean.FALSE).booleanValue()) {
            com.snaptube.player_guide.d.c(this.c, this.d, p);
        }
        if (com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.USE_REFERRER_PROVIDER_WHEN_INSTALLED.getName(), Boolean.TRUE).booleanValue()) {
            com.snaptube.player_guide.e.a.c(this.d, this.c);
        }
        if (m03.V(this.d)) {
            String str = this.c;
            PlayerGuideAdPos playerGuideAdPos = this.d;
            if (playerGuideAdPos == null) {
                name = null;
            } else {
                name = playerGuideAdPos.getName();
            }
            com.snaptube.player_guide.j.e(str, "manually_install", name, null);
        }
        ho3.h(q, this.i);
        l("download_apk");
        if (!TextUtils.isEmpty(this.h)) {
            TaskInfoDBUtils.j(m(), null);
            return true;
        }
        return true;
    }

    public com.snaptube.taskManager.datasets.a m() {
        com.snaptube.taskManager.datasets.a aVar = new com.snaptube.taskManager.datasets.a();
        aVar.a0(this.c);
        aVar.P(m03.q(this.d, null));
        aVar.w = m03.c(this.d, null);
        aVar.k = this.g;
        aVar.f487o = this.h;
        aVar.r = DownloadInfo.ContentType.APP;
        aVar.B = TaskInfo.ContentType.APK;
        aVar.Z(this.i);
        aVar.l = m03.j(this.d);
        aVar.D = this.d.getName();
        aVar.A = String.valueOf(m03.m(this.d));
        aVar.x = false;
        aVar.S = true;
        aVar.T = m03.e(this.d);
        return aVar;
    }
}
