package o;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class zc4 {
    public static final JsonReader.a a = JsonReader.a.a("w", com.mbridge.msdk.c.h.a, "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static JsonReader.a b = JsonReader.a.a("id", "layers", "w", com.mbridge.msdk.c.h.a, TtmlNode.TAG_P, "u");
    public static final JsonReader.a c = JsonReader.a.a("list");
    public static final JsonReader.a d = JsonReader.a.a("cm", "tm", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE);

    public static pc4 a(JsonReader jsonReader) {
        HashMap hashMap;
        ArrayList arrayList;
        JsonReader jsonReader2 = jsonReader;
        float e = zi8.e();
        gc4 gc4Var = new gc4();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ji7 ji7Var = new ji7();
        pc4 pc4Var = new pc4();
        jsonReader.c();
        int i = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i2 = 0;
        while (jsonReader.g()) {
            switch (jsonReader2.w(a)) {
                case 0:
                    i = jsonReader.m();
                    continue;
                    jsonReader2 = jsonReader;
                case 1:
                    i2 = jsonReader.m();
                    continue;
                    jsonReader2 = jsonReader;
                case 2:
                    f = (float) jsonReader.l();
                    continue;
                    jsonReader2 = jsonReader;
                case 3:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f2 = ((float) jsonReader.l()) - 0.01f;
                    break;
                case 4:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f3 = (float) jsonReader.l();
                    break;
                case 5:
                    String[] split = jsonReader.r().split("\\.");
                    if (!zi8.j(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        pc4Var.a("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    jsonReader2 = jsonReader;
                case 6:
                    e(jsonReader2, pc4Var, arrayList2, gc4Var);
                    continue;
                    jsonReader2 = jsonReader;
                case 7:
                    b(jsonReader2, pc4Var, hashMap2, hashMap3);
                    continue;
                    jsonReader2 = jsonReader;
                case 8:
                    d(jsonReader2, hashMap4);
                    continue;
                    jsonReader2 = jsonReader;
                case 9:
                    c(jsonReader2, pc4Var, ji7Var);
                    continue;
                    jsonReader2 = jsonReader;
                case 10:
                    f(jsonReader2, arrayList3);
                    continue;
                    jsonReader2 = jsonReader;
                default:
                    jsonReader.x();
                    jsonReader.y();
                    continue;
                    jsonReader2 = jsonReader;
            }
            hashMap4 = hashMap;
            arrayList3 = arrayList;
            jsonReader2 = jsonReader;
        }
        pc4Var.s(new Rect(0, 0, (int) (i * e), (int) (i2 * e)), f, f2, f3, arrayList2, gc4Var, hashMap2, hashMap3, ji7Var, hashMap4, arrayList3);
        return pc4Var;
    }

    public static void b(JsonReader jsonReader, pc4 pc4Var, Map map, Map map2) {
        jsonReader.b();
        while (jsonReader.g()) {
            ArrayList arrayList = new ArrayList();
            gc4 gc4Var = new gc4();
            jsonReader.c();
            String str = null;
            String str2 = null;
            String str3 = null;
            int i = 0;
            int i2 = 0;
            while (jsonReader.g()) {
                int w = jsonReader.w(b);
                if (w != 0) {
                    if (w != 1) {
                        if (w != 2) {
                            if (w != 3) {
                                if (w != 4) {
                                    if (w != 5) {
                                        jsonReader.x();
                                        jsonReader.y();
                                    } else {
                                        str3 = jsonReader.r();
                                    }
                                } else {
                                    str2 = jsonReader.r();
                                }
                            } else {
                                i2 = jsonReader.m();
                            }
                        } else {
                            i = jsonReader.m();
                        }
                    } else {
                        jsonReader.b();
                        while (jsonReader.g()) {
                            Layer a2 = u04.a(jsonReader, pc4Var);
                            gc4Var.l(a2.d(), a2);
                            arrayList.add(a2);
                        }
                        jsonReader.d();
                    }
                } else {
                    str = jsonReader.r();
                }
            }
            jsonReader.f();
            if (str2 != null) {
                rd4 rd4Var = new rd4(i, i2, str, str2, str3);
                map2.put(rd4Var.d(), rd4Var);
            } else {
                map.put(str, arrayList);
            }
        }
        jsonReader.d();
    }

    public static void c(JsonReader jsonReader, pc4 pc4Var, ji7 ji7Var) {
        jsonReader.b();
        while (jsonReader.g()) {
            bp2 a2 = cp2.a(jsonReader, pc4Var);
            ji7Var.m(a2.hashCode(), a2);
        }
        jsonReader.d();
    }

    public static void d(JsonReader jsonReader, Map map) {
        jsonReader.c();
        while (jsonReader.g()) {
            if (jsonReader.w(c) != 0) {
                jsonReader.x();
                jsonReader.y();
            } else {
                jsonReader.b();
                while (jsonReader.g()) {
                    yo2 a2 = dp2.a(jsonReader);
                    map.put(a2.b(), a2);
                }
                jsonReader.d();
            }
        }
        jsonReader.f();
    }

    public static void e(JsonReader jsonReader, pc4 pc4Var, List list, gc4 gc4Var) {
        jsonReader.b();
        int i = 0;
        while (jsonReader.g()) {
            Layer a2 = u04.a(jsonReader, pc4Var);
            if (a2.f() == Layer.LayerType.IMAGE) {
                i++;
            }
            list.add(a2);
            gc4Var.l(a2.d(), a2);
            if (i > 4) {
                ib4.c("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.d();
    }

    public static void f(JsonReader jsonReader, List list) {
        jsonReader.b();
        while (jsonReader.g()) {
            jsonReader.c();
            float f = 0.0f;
            String str = null;
            float f2 = 0.0f;
            while (jsonReader.g()) {
                int w = jsonReader.w(d);
                if (w != 0) {
                    if (w != 1) {
                        if (w != 2) {
                            jsonReader.x();
                            jsonReader.y();
                        } else {
                            f2 = (float) jsonReader.l();
                        }
                    } else {
                        f = (float) jsonReader.l();
                    }
                } else {
                    str = jsonReader.r();
                }
            }
            jsonReader.f();
            list.add(new ki4(str, f, f2));
        }
        jsonReader.d();
    }
}
