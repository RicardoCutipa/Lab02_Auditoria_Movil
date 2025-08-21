package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class cp2 {
    public static final JsonReader.a a = JsonReader.a.a("ch", Format.Fields.SIZE, "w", TtmlNode.TAG_STYLE, "fFamily", "data");
    public static final JsonReader.a b = JsonReader.a.a("shapes");

    public static bp2 a(JsonReader jsonReader, pc4 pc4Var) {
        ArrayList arrayList = new ArrayList();
        jsonReader.c();
        double d = 0.0d;
        String str = null;
        String str2 = null;
        double d2 = 0.0d;
        char c = 0;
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
                                    jsonReader.c();
                                    while (jsonReader.g()) {
                                        if (jsonReader.w(b) != 0) {
                                            jsonReader.x();
                                            jsonReader.y();
                                        } else {
                                            jsonReader.b();
                                            while (jsonReader.g()) {
                                                arrayList.add((k67) j41.a(jsonReader, pc4Var));
                                            }
                                            jsonReader.d();
                                        }
                                    }
                                    jsonReader.f();
                                }
                            } else {
                                str2 = jsonReader.r();
                            }
                        } else {
                            str = jsonReader.r();
                        }
                    } else {
                        d = jsonReader.l();
                    }
                } else {
                    d2 = jsonReader.l();
                }
            } else {
                c = jsonReader.r().charAt(0);
            }
        }
        jsonReader.f();
        return new bp2(arrayList, c, d2, d, str, str2);
    }
}
