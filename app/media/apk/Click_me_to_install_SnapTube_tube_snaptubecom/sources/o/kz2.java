package o;

import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
/* loaded from: classes.dex */
public abstract class kz2 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, "g", com.mbridge.msdk.foundation.same.report.o.a, "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");
    public static final JsonReader.a b = JsonReader.a.a(TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_K);
    public static final JsonReader.a c = JsonReader.a.a("n", "v");

    public static com.airbnb.lottie.model.content.a a(JsonReader jsonReader, pc4 pc4Var) {
        String str;
        hi hiVar;
        GradientType gradientType;
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        GradientType gradientType2 = null;
        hi hiVar2 = null;
        li liVar = null;
        li liVar2 = null;
        gi giVar = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float f = 0.0f;
        gi giVar2 = null;
        boolean z = false;
        ii iiVar = null;
        while (jsonReader.g()) {
            switch (jsonReader.w(a)) {
                case 0:
                    str2 = jsonReader.r();
                    continue;
                case 1:
                    str = str2;
                    jsonReader.c();
                    int i = -1;
                    while (jsonReader.g()) {
                        int w = jsonReader.w(b);
                        if (w != 0) {
                            hiVar = hiVar2;
                            if (w != 1) {
                                jsonReader.x();
                                jsonReader.y();
                            } else {
                                hiVar2 = vi.g(jsonReader, pc4Var, i);
                            }
                        } else {
                            hiVar = hiVar2;
                            i = jsonReader.m();
                        }
                        hiVar2 = hiVar;
                    }
                    jsonReader.f();
                    break;
                case 2:
                    iiVar = vi.h(jsonReader, pc4Var);
                    continue;
                case 3:
                    str = str2;
                    if (jsonReader.m() == 1) {
                        gradientType = GradientType.LINEAR;
                    } else {
                        gradientType = GradientType.RADIAL;
                    }
                    gradientType2 = gradientType;
                    break;
                case 4:
                    liVar = vi.i(jsonReader, pc4Var);
                    continue;
                case 5:
                    liVar2 = vi.i(jsonReader, pc4Var);
                    continue;
                case 6:
                    giVar = vi.e(jsonReader, pc4Var);
                    continue;
                case 7:
                    str = str2;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.m() - 1];
                    break;
                case 8:
                    str = str2;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.m() - 1];
                    break;
                case 9:
                    str = str2;
                    f = (float) jsonReader.l();
                    break;
                case 10:
                    z = jsonReader.k();
                    continue;
                case 11:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        jsonReader.c();
                        String str3 = null;
                        gi giVar3 = null;
                        while (jsonReader.g()) {
                            int w2 = jsonReader.w(c);
                            if (w2 != 0) {
                                gi giVar4 = giVar2;
                                if (w2 != 1) {
                                    jsonReader.x();
                                    jsonReader.y();
                                } else {
                                    giVar3 = vi.e(jsonReader, pc4Var);
                                }
                                giVar2 = giVar4;
                            } else {
                                str3 = jsonReader.r();
                            }
                        }
                        gi giVar5 = giVar2;
                        jsonReader.f();
                        if (str3.equals(com.mbridge.msdk.foundation.same.report.o.a)) {
                            giVar2 = giVar3;
                        } else {
                            if (str3.equals("d") || str3.equals("g")) {
                                pc4Var.u(true);
                                arrayList.add(giVar3);
                            }
                            giVar2 = giVar5;
                        }
                    }
                    gi giVar6 = giVar2;
                    jsonReader.d();
                    if (arrayList.size() == 1) {
                        arrayList.add((gi) arrayList.get(0));
                    }
                    giVar2 = giVar6;
                    continue;
                    break;
                default:
                    jsonReader.x();
                    jsonReader.y();
                    continue;
            }
            str2 = str;
        }
        String str4 = str2;
        if (iiVar == null) {
            iiVar = new ii(Collections.singletonList(new oy3(100)));
        }
        return new com.airbnb.lottie.model.content.a(str4, gradientType2, hiVar2, iiVar, liVar, liVar2, giVar, lineCapType, lineJoinType, f, arrayList, giVar2, z);
    }
}
