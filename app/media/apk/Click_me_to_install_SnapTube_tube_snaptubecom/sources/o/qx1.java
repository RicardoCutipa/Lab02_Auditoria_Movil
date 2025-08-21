package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class qx1 {
    public static final JsonReader.a f = JsonReader.a.a("ef");
    public static final JsonReader.a g = JsonReader.a.a(nm.a, "v");
    public fi a;
    public gi b;
    public gi c;
    public gi d;
    public gi e;

    public final void a(JsonReader jsonReader, pc4 pc4Var) {
        jsonReader.c();
        String str = "";
        while (jsonReader.g()) {
            int w = jsonReader.w(g);
            if (w != 0) {
                if (w != 1) {
                    jsonReader.x();
                    jsonReader.y();
                } else {
                    str.hashCode();
                    char c = 65535;
                    switch (str.hashCode()) {
                        case 353103893:
                            if (str.equals("Distance")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 397447147:
                            if (str.equals("Opacity")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1041377119:
                            if (str.equals("Direction")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 1379387491:
                            if (str.equals("Shadow Color")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 1383710113:
                            if (str.equals("Softness")) {
                                c = 4;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            this.d = vi.e(jsonReader, pc4Var);
                            continue;
                        case 1:
                            this.b = vi.f(jsonReader, pc4Var, false);
                            continue;
                        case 2:
                            this.c = vi.f(jsonReader, pc4Var, false);
                            continue;
                        case 3:
                            this.a = vi.c(jsonReader, pc4Var);
                            continue;
                        case 4:
                            this.e = vi.e(jsonReader, pc4Var);
                            continue;
                        default:
                            jsonReader.y();
                            continue;
                    }
                }
            } else {
                str = jsonReader.r();
            }
        }
        jsonReader.f();
    }

    public px1 b(JsonReader jsonReader, pc4 pc4Var) {
        gi giVar;
        gi giVar2;
        gi giVar3;
        gi giVar4;
        while (jsonReader.g()) {
            if (jsonReader.w(f) != 0) {
                jsonReader.x();
                jsonReader.y();
            } else {
                jsonReader.b();
                while (jsonReader.g()) {
                    a(jsonReader, pc4Var);
                }
                jsonReader.d();
            }
        }
        fi fiVar = this.a;
        if (fiVar != null && (giVar = this.b) != null && (giVar2 = this.c) != null && (giVar3 = this.d) != null && (giVar4 = this.e) != null) {
            return new px1(fiVar, giVar, giVar2, giVar3, giVar4);
        }
        return null;
    }
}
