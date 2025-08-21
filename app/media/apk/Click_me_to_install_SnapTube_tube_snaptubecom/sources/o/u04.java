package o;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
/* loaded from: classes.dex */
public abstract class u04 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, "ind", "refId", "ty", "parent", "sw", com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH, "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", "st", "w", com.mbridge.msdk.c.h.a, "ip", "op", "tm", "cl", "hd");
    public static final JsonReader.a b = JsonReader.a.a("d", "a");
    public static final JsonReader.a c = JsonReader.a.a("ty", nm.a);

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Layer a(JsonReader jsonReader, pc4 pc4Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        jsonReader.c();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType2 = matteType;
        String str = "UNSET";
        Layer.LayerType layerType = null;
        String str2 = null;
        si siVar = null;
        pi piVar = null;
        qi qiVar = null;
        gi giVar = null;
        ib0 ib0Var = null;
        px1 px1Var = null;
        long j = 0;
        long j2 = -1;
        float f = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        float f2 = 1.0f;
        float f3 = 0.0f;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        float f4 = 0.0f;
        String str3 = null;
        while (jsonReader.g()) {
            switch (jsonReader.w(a)) {
                case 0:
                    str = jsonReader.r();
                    break;
                case 1:
                    j = jsonReader.m();
                    break;
                case 2:
                    str2 = jsonReader.r();
                    break;
                case 3:
                    int m = jsonReader.m();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (m >= layerType.ordinal()) {
                        break;
                    } else {
                        layerType = Layer.LayerType.values()[m];
                        break;
                    }
                case 4:
                    j2 = jsonReader.m();
                    break;
                case 5:
                    i = (int) (jsonReader.m() * zi8.e());
                    break;
                case 6:
                    i2 = (int) (jsonReader.m() * zi8.e());
                    break;
                case 7:
                    i3 = Color.parseColor(jsonReader.r());
                    break;
                case 8:
                    siVar = ti.g(jsonReader, pc4Var);
                    break;
                case 9:
                    int m2 = jsonReader.m();
                    if (m2 >= Layer.MatteType.values().length) {
                        pc4Var.a("Unsupported matte type: " + m2);
                        break;
                    } else {
                        matteType2 = Layer.MatteType.values()[m2];
                        int i6 = a.a[matteType2.ordinal()];
                        if (i6 != 1) {
                            if (i6 == 2) {
                                pc4Var.a("Unsupported matte type: Luma Inverted");
                            }
                        } else {
                            pc4Var.a("Unsupported matte type: Luma");
                        }
                        pc4Var.r(1);
                        break;
                    }
                case 10:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        arrayList3.add(ni4.a(jsonReader, pc4Var));
                    }
                    pc4Var.r(arrayList3.size());
                    jsonReader.d();
                    break;
                case 11:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        i41 a2 = j41.a(jsonReader, pc4Var);
                        if (a2 != null) {
                            arrayList4.add(a2);
                        }
                    }
                    jsonReader.d();
                    break;
                case 12:
                    jsonReader.c();
                    while (jsonReader.g()) {
                        int w = jsonReader.w(b);
                        if (w != 0) {
                            if (w != 1) {
                                jsonReader.x();
                                jsonReader.y();
                            } else {
                                jsonReader.b();
                                if (jsonReader.g()) {
                                    qiVar = ri.a(jsonReader, pc4Var);
                                }
                                while (jsonReader.g()) {
                                    jsonReader.y();
                                }
                                jsonReader.d();
                            }
                        } else {
                            piVar = vi.d(jsonReader, pc4Var);
                        }
                    }
                    jsonReader.f();
                    break;
                case 13:
                    jsonReader.b();
                    ArrayList arrayList5 = new ArrayList();
                    while (jsonReader.g()) {
                        jsonReader.c();
                        while (jsonReader.g()) {
                            int w2 = jsonReader.w(c);
                            if (w2 != 0) {
                                if (w2 != 1) {
                                    jsonReader.x();
                                    jsonReader.y();
                                } else {
                                    arrayList5.add(jsonReader.r());
                                }
                            } else {
                                int m3 = jsonReader.m();
                                if (m3 == 29) {
                                    ib0Var = jb0.b(jsonReader, pc4Var);
                                } else if (m3 == 25) {
                                    px1Var = new qx1().b(jsonReader, pc4Var);
                                }
                            }
                        }
                        jsonReader.f();
                    }
                    jsonReader.d();
                    pc4Var.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    break;
                case 14:
                    f2 = (float) jsonReader.l();
                    break;
                case 15:
                    f3 = (float) jsonReader.l();
                    break;
                case 16:
                    i4 = (int) (jsonReader.m() * zi8.e());
                    break;
                case 17:
                    i5 = (int) (jsonReader.m() * zi8.e());
                    break;
                case 18:
                    f = (float) jsonReader.l();
                    break;
                case 19:
                    f4 = (float) jsonReader.l();
                    break;
                case 20:
                    giVar = vi.f(jsonReader, pc4Var, false);
                    break;
                case 21:
                    str3 = jsonReader.r();
                    break;
                case 22:
                    z = jsonReader.k();
                    break;
                default:
                    jsonReader.x();
                    jsonReader.y();
                    break;
            }
        }
        jsonReader.f();
        ArrayList arrayList6 = new ArrayList();
        if (f > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new oy3(pc4Var, valueOf2, valueOf2, null, 0.0f, Float.valueOf(f)));
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
        }
        if (f4 <= 0.0f) {
            f4 = pc4Var.f();
        }
        arrayList2.add(new oy3(pc4Var, valueOf, valueOf, null, f, Float.valueOf(f4)));
        arrayList2.add(new oy3(pc4Var, valueOf2, valueOf2, null, f4, Float.valueOf(Float.MAX_VALUE)));
        if (str.endsWith(".ai") || "ai".equals(str3)) {
            pc4Var.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList4, pc4Var, str, j, layerType, j2, str2, arrayList, siVar, i, i2, i3, f2, f3, i4, i5, piVar, qiVar, arrayList2, matteType2, giVar, z, ib0Var, px1Var);
    }

    public static Layer b(pc4 pc4Var) {
        Rect b2 = pc4Var.b();
        return new Layer(Collections.emptyList(), pc4Var, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, Collections.emptyList(), new si(), 0, 0, 0, 0.0f, 0.0f, b2.width(), b2.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false, null, null);
    }
}
