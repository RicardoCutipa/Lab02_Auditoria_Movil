package o;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class vo1 implements ak8 {
    public static final vo1 a = new vo1();
    public static final JsonReader.a b = JsonReader.a.a("t", com.snaptube.player_guide.f.c, "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // o.ak8
    /* renamed from: b */
    public DocumentData a(JsonReader jsonReader, float f) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.c();
        DocumentData.Justification justification2 = justification;
        String str = null;
        String str2 = null;
        float f2 = 0.0f;
        int i = 0;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i2 = 0;
        int i3 = 0;
        float f5 = 0.0f;
        boolean z = true;
        while (jsonReader.g()) {
            switch (jsonReader.w(b)) {
                case 0:
                    str = jsonReader.r();
                    break;
                case 1:
                    str2 = jsonReader.r();
                    break;
                case 2:
                    f2 = (float) jsonReader.l();
                    break;
                case 3:
                    int m = jsonReader.m();
                    justification2 = DocumentData.Justification.CENTER;
                    if (m <= justification2.ordinal() && m >= 0) {
                        justification2 = DocumentData.Justification.values()[m];
                        break;
                    }
                    break;
                case 4:
                    i = jsonReader.m();
                    break;
                case 5:
                    f3 = (float) jsonReader.l();
                    break;
                case 6:
                    f4 = (float) jsonReader.l();
                    break;
                case 7:
                    i2 = ow3.d(jsonReader);
                    break;
                case 8:
                    i3 = ow3.d(jsonReader);
                    break;
                case 9:
                    f5 = (float) jsonReader.l();
                    break;
                case 10:
                    z = jsonReader.k();
                    break;
                default:
                    jsonReader.x();
                    jsonReader.y();
                    break;
            }
        }
        jsonReader.f();
        return new DocumentData(str, str2, f2, justification2, i, f3, f4, i2, i3, f5, z);
    }
}
