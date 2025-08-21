package o;

import android.util.Log;
import com.snaptube.premium.ffmpegkit.FFmpegKitConfig;
/* loaded from: classes4.dex */
public class ru implements Runnable {
    public final rc2 a;
    public final sc2 b;

    public ru(rc2 rc2Var) {
        this.a = rc2Var;
        this.b = rc2Var.s();
    }

    @Override // java.lang.Runnable
    public void run() {
        FFmpegKitConfig.f(this.a);
        sc2 sc2Var = this.b;
        if (sc2Var != null) {
            try {
                sc2Var.a(this.a);
            } catch (Exception e) {
                Log.e("ffmpeg-kit", String.format("Exception thrown inside session complete callback.%s", e.toString()));
            }
        }
        sc2 g = FFmpegKitConfig.g();
        if (g != null) {
            try {
                g.a(this.a);
            } catch (Exception e2) {
                Log.e("ffmpeg-kit", String.format("Exception thrown inside global complete callback.%s", e2.toString()));
            }
        }
    }
}
