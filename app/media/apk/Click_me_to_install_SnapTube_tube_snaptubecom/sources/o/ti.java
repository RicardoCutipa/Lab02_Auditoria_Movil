package o;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
/* loaded from: classes.dex */
public abstract class ti {
    public static final JsonReader.a a = JsonReader.a.a("a", TtmlNode.TAG_P, "s", "rz", CampaignEx.JSON_KEY_AD_R, com.mbridge.msdk.foundation.same.report.o.a, "so", "eo", "sk", "sa");
    public static final JsonReader.a b = JsonReader.a.a(CampaignEx.JSON_KEY_AD_K);

    public static boolean a(ji jiVar) {
        if (jiVar != null && (!jiVar.c() || !((PointF) ((oy3) jiVar.b().get(0)).b).equals(0.0f, 0.0f))) {
            return false;
        }
        return true;
    }

    public static boolean b(ui uiVar) {
        if (uiVar != null && ((uiVar instanceof oi) || !uiVar.c() || !((PointF) ((oy3) uiVar.b().get(0)).b).equals(0.0f, 0.0f))) {
            return false;
        }
        return true;
    }

    public static boolean c(gi giVar) {
        if (giVar != null && (!giVar.c() || ((Float) ((oy3) giVar.b().get(0)).b).floatValue() != 0.0f)) {
            return false;
        }
        return true;
    }

    public static boolean d(mi miVar) {
        if (miVar != null && (!miVar.c() || !((nr6) ((oy3) miVar.b().get(0)).b).a(1.0f, 1.0f))) {
            return false;
        }
        return true;
    }

    public static boolean e(gi giVar) {
        if (giVar != null && (!giVar.c() || ((Float) ((oy3) giVar.b().get(0)).b).floatValue() != 0.0f)) {
            return false;
        }
        return true;
    }

    public static boolean f(gi giVar) {
        if (giVar != null && (!giVar.c() || ((Float) ((oy3) giVar.b().get(0)).b).floatValue() != 0.0f)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o.si g(com.airbnb.lottie.parser.moshi.JsonReader r27, o.pc4 r28) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ti.g(com.airbnb.lottie.parser.moshi.JsonReader, o.pc4):o.si");
    }
}
