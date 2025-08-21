package o;

import android.graphics.Path;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collections;
/* loaded from: classes.dex */
public abstract class j67 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, com.snaptube.player_guide.c.a, com.mbridge.msdk.foundation.same.report.o.a, "fillEnabled", CampaignEx.JSON_KEY_AD_R, "hd");

    public static i67 a(JsonReader jsonReader, pc4 pc4Var) {
        Path.FillType fillType;
        ii iiVar = null;
        String str = null;
        fi fiVar = null;
        int i = 1;
        boolean z = false;
        boolean z2 = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            if (w != 4) {
                                if (w != 5) {
                                    jsonReader.x();
                                    jsonReader.y();
                                } else {
                                    z2 = jsonReader.k();
                                }
                            } else {
                                i = jsonReader.m();
                            }
                        } else {
                            z = jsonReader.k();
                        }
                    } else {
                        iiVar = vi.h(jsonReader, pc4Var);
                    }
                } else {
                    fiVar = vi.c(jsonReader, pc4Var);
                }
            } else {
                str = jsonReader.r();
            }
        }
        if (iiVar == null) {
            iiVar = new ii(Collections.singletonList(new oy3(100)));
        }
        ii iiVar2 = iiVar;
        if (i == 1) {
            fillType = Path.FillType.WINDING;
        } else {
            fillType = Path.FillType.EVEN_ODD;
        }
        return new i67(str, z, fillType, fiVar, iiVar2, z2);
    }
}
