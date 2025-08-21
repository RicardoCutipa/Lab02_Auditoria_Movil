package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
/* loaded from: classes.dex */
public abstract class to0 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, TtmlNode.TAG_P, "s", "hd", "d");

    public static so0 a(JsonReader jsonReader, pc4 pc4Var, int i) {
        boolean z;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        String str = null;
        ui uiVar = null;
        li liVar = null;
        boolean z3 = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            if (w != 4) {
                                jsonReader.x();
                                jsonReader.y();
                            } else if (jsonReader.m() == 3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z3 = jsonReader.k();
                        }
                    } else {
                        liVar = vi.i(jsonReader, pc4Var);
                    }
                } else {
                    uiVar = ki.b(jsonReader, pc4Var);
                }
            } else {
                str = jsonReader.r();
            }
        }
        return new so0(str, uiVar, liVar, z2, z3);
    }
}
