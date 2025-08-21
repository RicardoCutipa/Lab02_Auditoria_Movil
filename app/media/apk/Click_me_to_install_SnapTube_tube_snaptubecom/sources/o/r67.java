package o;

import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
/* loaded from: classes.dex */
public abstract class r67 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, com.snaptube.player_guide.c.a, "w", com.mbridge.msdk.foundation.same.report.o.a, "lc", "lj", "ml", "hd", "d");
    public static final JsonReader.a b = JsonReader.a.a("n", "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ShapeStroke a(JsonReader jsonReader, pc4 pc4Var) {
        ii iiVar;
        char c;
        ArrayList arrayList = new ArrayList();
        String str = null;
        gi giVar = null;
        fi fiVar = null;
        gi giVar2 = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float f = 0.0f;
        boolean z = false;
        ii iiVar2 = null;
        while (jsonReader.g()) {
            switch (jsonReader.w(a)) {
                case 0:
                    str = jsonReader.r();
                    break;
                case 1:
                    fiVar = vi.c(jsonReader, pc4Var);
                    break;
                case 2:
                    giVar2 = vi.e(jsonReader, pc4Var);
                    break;
                case 3:
                    iiVar2 = vi.h(jsonReader, pc4Var);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.m() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.m() - 1];
                    break;
                case 6:
                    f = (float) jsonReader.l();
                    break;
                case 7:
                    z = jsonReader.k();
                    break;
                case 8:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        jsonReader.c();
                        String str2 = null;
                        gi giVar3 = null;
                        while (jsonReader.g()) {
                            int w = jsonReader.w(b);
                            if (w != 0) {
                                if (w != 1) {
                                    jsonReader.x();
                                    jsonReader.y();
                                } else {
                                    giVar3 = vi.e(jsonReader, pc4Var);
                                }
                            } else {
                                str2 = jsonReader.r();
                            }
                        }
                        jsonReader.f();
                        str2.hashCode();
                        switch (str2.hashCode()) {
                            case 100:
                                if (str2.equals("d")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 103:
                                if (str2.equals("g")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 111:
                                if (str2.equals(com.mbridge.msdk.foundation.same.report.o.a)) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                pc4Var.u(true);
                                arrayList.add(giVar3);
                                break;
                            case 2:
                                giVar = giVar3;
                                break;
                        }
                    }
                    jsonReader.d();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add((gi) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    jsonReader.y();
                    break;
            }
        }
        if (iiVar2 == null) {
            iiVar = new ii(Collections.singletonList(new oy3(100)));
        } else {
            iiVar = iiVar2;
        }
        return new ShapeStroke(str, giVar, arrayList, fiVar, iiVar, giVar2, lineCapType, lineJoinType, f, z);
    }
}
