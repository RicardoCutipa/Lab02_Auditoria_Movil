package o;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class qy3 {
    public static ji7 b;
    public static final Interpolator a = new LinearInterpolator();
    public static JsonReader.a c = JsonReader.a.a("t", "s", "e", com.mbridge.msdk.foundation.same.report.o.a, "i", com.mbridge.msdk.c.h.a, "to", "ti");
    public static JsonReader.a d = JsonReader.a.a(SnapAdConstants.KEY_X, SnapAdConstants.KEY_Y);

    public static WeakReference a(int i) {
        WeakReference weakReference;
        synchronized (qy3.class) {
            weakReference = (WeakReference) g().g(i);
        }
        return weakReference;
    }

    public static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolator;
        Interpolator linearInterpolator;
        pointF.x = bu4.b(pointF.x, -1.0f, 1.0f);
        pointF.y = bu4.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = bu4.b(pointF2.x, -1.0f, 1.0f);
        float b2 = bu4.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = b2;
        int i = zi8.i(pointF.x, pointF.y, pointF2.x, b2);
        WeakReference a2 = a(i);
        if (a2 != null) {
            interpolator = (Interpolator) a2.get();
        } else {
            interpolator = null;
        }
        if (a2 == null || interpolator == null) {
            try {
                linearInterpolator = fn5.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = fn5.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            try {
                h(i, new WeakReference(interpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator;
    }

    public static oy3 c(JsonReader jsonReader, pc4 pc4Var, float f, ak8 ak8Var, boolean z, boolean z2) {
        if (z && z2) {
            return e(pc4Var, jsonReader, f, ak8Var);
        }
        if (z) {
            return d(pc4Var, jsonReader, f, ak8Var);
        }
        return f(jsonReader, f, ak8Var);
    }

    public static oy3 d(pc4 pc4Var, JsonReader jsonReader, float f, ak8 ak8Var) {
        Interpolator interpolator;
        Interpolator interpolator2;
        Object obj;
        jsonReader.c();
        PointF pointF = null;
        PointF pointF2 = null;
        Object obj2 = null;
        Object obj3 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        boolean z = false;
        float f2 = 0.0f;
        while (jsonReader.g()) {
            switch (jsonReader.w(c)) {
                case 0:
                    f2 = (float) jsonReader.l();
                    break;
                case 1:
                    obj3 = ak8Var.a(jsonReader, f);
                    break;
                case 2:
                    obj2 = ak8Var.a(jsonReader, f);
                    break;
                case 3:
                    pointF = ow3.e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointF2 = ow3.e(jsonReader, 1.0f);
                    break;
                case 5:
                    if (jsonReader.m() == 1) {
                        z = true;
                        break;
                    } else {
                        z = false;
                        break;
                    }
                case 6:
                    pointF3 = ow3.e(jsonReader, f);
                    break;
                case 7:
                    pointF4 = ow3.e(jsonReader, f);
                    break;
                default:
                    jsonReader.y();
                    break;
            }
        }
        jsonReader.f();
        if (z) {
            interpolator2 = a;
            obj = obj3;
        } else {
            if (pointF != null && pointF2 != null) {
                interpolator = b(pointF, pointF2);
            } else {
                interpolator = a;
            }
            interpolator2 = interpolator;
            obj = obj2;
        }
        oy3 oy3Var = new oy3(pc4Var, obj3, obj, interpolator2, f2, null);
        oy3Var.f625o = pointF3;
        oy3Var.p = pointF4;
        return oy3Var;
    }

    public static oy3 e(pc4 pc4Var, JsonReader jsonReader, float f, ak8 ak8Var) {
        Interpolator interpolator;
        Interpolator b2;
        Interpolator b3;
        Object obj;
        PointF pointF;
        oy3 oy3Var;
        PointF pointF2;
        float f2;
        PointF pointF3;
        float f3;
        jsonReader.c();
        PointF pointF4 = null;
        boolean z = false;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        Object obj2 = null;
        PointF pointF8 = null;
        PointF pointF9 = null;
        PointF pointF10 = null;
        float f4 = 0.0f;
        PointF pointF11 = null;
        Object obj3 = null;
        while (jsonReader.g()) {
            switch (jsonReader.w(c)) {
                case 0:
                    pointF2 = pointF4;
                    f4 = (float) jsonReader.l();
                    break;
                case 1:
                    pointF2 = pointF4;
                    obj2 = ak8Var.a(jsonReader, f);
                    break;
                case 2:
                    pointF2 = pointF4;
                    obj3 = ak8Var.a(jsonReader, f);
                    break;
                case 3:
                    pointF2 = pointF4;
                    f2 = f4;
                    PointF pointF12 = pointF11;
                    if (jsonReader.u() == JsonReader.Token.BEGIN_OBJECT) {
                        jsonReader.c();
                        float f5 = 0.0f;
                        float f6 = 0.0f;
                        float f7 = 0.0f;
                        float f8 = 0.0f;
                        while (jsonReader.g()) {
                            int w = jsonReader.w(d);
                            if (w != 0) {
                                if (w != 1) {
                                    jsonReader.y();
                                } else {
                                    JsonReader.Token u = jsonReader.u();
                                    JsonReader.Token token = JsonReader.Token.NUMBER;
                                    if (u == token) {
                                        f8 = (float) jsonReader.l();
                                        f6 = f8;
                                    } else {
                                        jsonReader.b();
                                        f6 = (float) jsonReader.l();
                                        if (jsonReader.u() == token) {
                                            f8 = (float) jsonReader.l();
                                        } else {
                                            f8 = f6;
                                        }
                                        jsonReader.d();
                                    }
                                }
                            } else {
                                JsonReader.Token u2 = jsonReader.u();
                                JsonReader.Token token2 = JsonReader.Token.NUMBER;
                                if (u2 == token2) {
                                    f7 = (float) jsonReader.l();
                                    f5 = f7;
                                } else {
                                    jsonReader.b();
                                    f5 = (float) jsonReader.l();
                                    if (jsonReader.u() == token2) {
                                        f7 = (float) jsonReader.l();
                                    } else {
                                        f7 = f5;
                                    }
                                    jsonReader.d();
                                }
                            }
                        }
                        PointF pointF13 = new PointF(f5, f6);
                        PointF pointF14 = new PointF(f7, f8);
                        jsonReader.f();
                        pointF8 = pointF14;
                        pointF7 = pointF13;
                        pointF11 = pointF12;
                        f4 = f2;
                        break;
                    } else {
                        pointF5 = ow3.e(jsonReader, f);
                        f4 = f2;
                        pointF11 = pointF12;
                        break;
                    }
                case 4:
                    if (jsonReader.u() == JsonReader.Token.BEGIN_OBJECT) {
                        jsonReader.c();
                        float f9 = 0.0f;
                        float f10 = 0.0f;
                        float f11 = 0.0f;
                        float f12 = 0.0f;
                        while (jsonReader.g()) {
                            PointF pointF15 = pointF11;
                            int w2 = jsonReader.w(d);
                            if (w2 != 0) {
                                pointF3 = pointF4;
                                if (w2 != 1) {
                                    jsonReader.y();
                                } else {
                                    JsonReader.Token u3 = jsonReader.u();
                                    JsonReader.Token token3 = JsonReader.Token.NUMBER;
                                    if (u3 == token3) {
                                        f12 = (float) jsonReader.l();
                                        f4 = f4;
                                        f10 = f12;
                                    } else {
                                        float f13 = f4;
                                        jsonReader.b();
                                        float l = (float) jsonReader.l();
                                        if (jsonReader.u() == token3) {
                                            f3 = (float) jsonReader.l();
                                        } else {
                                            f3 = l;
                                        }
                                        jsonReader.d();
                                        f4 = f13;
                                        pointF11 = pointF15;
                                        pointF4 = pointF3;
                                        f12 = f3;
                                        f10 = l;
                                    }
                                }
                            } else {
                                pointF3 = pointF4;
                                float f14 = f4;
                                JsonReader.Token u4 = jsonReader.u();
                                JsonReader.Token token4 = JsonReader.Token.NUMBER;
                                if (u4 == token4) {
                                    f11 = (float) jsonReader.l();
                                    f4 = f14;
                                    f9 = f11;
                                } else {
                                    jsonReader.b();
                                    f9 = (float) jsonReader.l();
                                    if (jsonReader.u() == token4) {
                                        f11 = (float) jsonReader.l();
                                    } else {
                                        f11 = f9;
                                    }
                                    jsonReader.d();
                                    f4 = f14;
                                }
                            }
                            pointF11 = pointF15;
                            pointF4 = pointF3;
                        }
                        pointF2 = pointF4;
                        f2 = f4;
                        PointF pointF16 = new PointF(f9, f10);
                        PointF pointF17 = new PointF(f11, f12);
                        jsonReader.f();
                        pointF10 = pointF17;
                        pointF9 = pointF16;
                        f4 = f2;
                        break;
                    } else {
                        pointF2 = pointF4;
                        pointF6 = ow3.e(jsonReader, f);
                        break;
                    }
                case 5:
                    if (jsonReader.m() == 1) {
                        z = true;
                    } else {
                        z = false;
                        continue;
                    }
                case 6:
                    pointF11 = ow3.e(jsonReader, f);
                    continue;
                case 7:
                    pointF4 = ow3.e(jsonReader, f);
                    continue;
                default:
                    jsonReader.y();
                    continue;
            }
            pointF4 = pointF2;
        }
        PointF pointF18 = pointF4;
        float f15 = f4;
        PointF pointF19 = pointF11;
        jsonReader.f();
        if (z) {
            interpolator = a;
            obj = obj2;
        } else {
            if (pointF5 != null && pointF6 != null) {
                interpolator = b(pointF5, pointF6);
            } else if (pointF7 != null && pointF8 != null && pointF9 != null && pointF10 != null) {
                b2 = b(pointF7, pointF9);
                b3 = b(pointF8, pointF10);
                obj = obj3;
                interpolator = null;
                if (b2 == null && b3 != null) {
                    pointF = pointF19;
                    oy3Var = new oy3(pc4Var, obj2, obj, b2, b3, f15, null);
                } else {
                    pointF = pointF19;
                    oy3Var = new oy3(pc4Var, obj2, obj, interpolator, f15, null);
                }
                oy3Var.f625o = pointF;
                oy3Var.p = pointF18;
                return oy3Var;
            } else {
                interpolator = a;
            }
            obj = obj3;
        }
        b2 = null;
        b3 = null;
        if (b2 == null) {
        }
        pointF = pointF19;
        oy3Var = new oy3(pc4Var, obj2, obj, interpolator, f15, null);
        oy3Var.f625o = pointF;
        oy3Var.p = pointF18;
        return oy3Var;
    }

    public static oy3 f(JsonReader jsonReader, float f, ak8 ak8Var) {
        return new oy3(ak8Var.a(jsonReader, f));
    }

    public static ji7 g() {
        if (b == null) {
            b = new ji7();
        }
        return b;
    }

    public static void h(int i, WeakReference weakReference) {
        synchronized (qy3.class) {
            b.m(i, weakReference);
        }
    }
}
