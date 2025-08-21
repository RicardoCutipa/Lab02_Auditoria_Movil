package o;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.R;
import com.wandoujia.base.config.GlobalConfig;
import o.az3;
/* loaded from: classes3.dex */
public abstract class eu5 {
    public static final NotificationCompat.e a(String str, NotificationCompat.e eVar) {
        cr3.f(eVar, "builder");
        if (d(str)) {
            NotificationCompat.e k = eVar.F(R.drawable.ic_stat_snaptube).k(ContextCompat.getColor(GlobalConfig.getAppContext(), R.color.lib_orange70));
            cr3.e(k, "{\n    builder.setSmallIc….color.lib_orange70))\n  }");
            return k;
        }
        return eVar;
    }

    public static final NotificationCompat.e b(Context context, PlayerGuideAdPos playerGuideAdPos, String str, String str2, fu5 fu5Var, NotificationCompat.e eVar) {
        cr3.f(context, "context");
        cr3.f(str, "appName");
        cr3.f(fu5Var, "info");
        cr3.f(eVar, "builder");
        if (!d(str2)) {
            return eVar;
        }
        eVar.p(context.getString(R.string.guide_app_play_now, str));
        if (playerGuideAdPos != null) {
            az3.a aVar = az3.a;
            String str3 = fu5Var.b;
            cr3.e(str3, "info.filePath");
            Intent g = az3.a.g(aVar, context, playerGuideAdPos, str2, str3, null, 16, null);
            aVar.c(g, "download_complete_notification");
            eVar.o(fu5Var.e).n(yn5.d(context, 0, g, 134217728));
        }
        return eVar;
    }

    public static final int c(String str, int i) {
        if (d(str)) {
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }
        return i;
    }

    public static final boolean d(String str) {
        if (!cr3.a("com.dywx.larkplayer", str) && !cr3.a("video.player.free.offline.downloader.movie.social.larkplayer.media.mp4", str) && !cr3.a("com.larkvideo.player", str)) {
            return false;
        }
        return true;
    }
}
