package o;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collections;
/* loaded from: classes.dex */
public abstract class iz2 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, "g", com.mbridge.msdk.foundation.same.report.o.a, "t", "s", "e", CampaignEx.JSON_KEY_AD_R, "hd");
    public static final JsonReader.a b = JsonReader.a.a(TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_K);

    public static gz2 a(JsonReader jsonReader, pc4 pc4Var) {
        ii iiVar;
        GradientType gradientType;
        Path.FillType fillType;
        ii iiVar2 = null;
        Path.FillType fillType2 = Path.FillType.WINDING;
        String str = null;
        GradientType gradientType2 = null;
        hi hiVar = null;
        li liVar = null;
        li liVar2 = null;
        boolean z = false;
        while (jsonReader.g()) {
            switch (jsonReader.w(a)) {
                case 0:
                    str = jsonReader.r();
                    break;
                case 1:
                    jsonReader.c();
                    int i = -1;
                    while (jsonReader.g()) {
                        int w = jsonReader.w(b);
                        if (w != 0) {
                            if (w != 1) {
                                jsonReader.x();
                                jsonReader.y();
                            } else {
                                hiVar = vi.g(jsonReader, pc4Var, i);
                            }
                        } else {
                            i = jsonReader.m();
                        }
                    }
                    jsonReader.f();
                    break;
                case 2:
                    iiVar2 = vi.h(jsonReader, pc4Var);
                    break;
                case 3:
                    if (jsonReader.m() == 1) {
                        gradientType = GradientType.LINEAR;
                    } else {
                        gradientType = GradientType.RADIAL;
                    }
                    gradientType2 = gradientType;
                    break;
                case 4:
                    liVar = vi.i(jsonReader, pc4Var);
                    break;
                case 5:
                    liVar2 = vi.i(jsonReader, pc4Var);
                    break;
                case 6:
                    if (jsonReader.m() == 1) {
                        fillType = Path.FillType.WINDING;
                    } else {
                        fillType = Path.FillType.EVEN_ODD;
                    }
                    fillType2 = fillType;
                    break;
                case 7:
                    z = jsonReader.k();
                    break;
                default:
                    jsonReader.x();
                    jsonReader.y();
                    break;
            }
        }
        if (iiVar2 == null) {
            iiVar = new ii(Collections.singletonList(new oy3(100)));
        } else {
            iiVar = iiVar2;
        }
        return new gz2(str, gradientType2, fillType2, hiVar, iiVar, liVar, liVar2, null, null, z);
    }
}
