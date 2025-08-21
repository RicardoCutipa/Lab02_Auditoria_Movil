package o;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public abstract class br4 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, "mm", "hd");

    public static MergePaths a(JsonReader jsonReader) {
        String str = null;
        MergePaths.MergePathsMode mergePathsMode = null;
        boolean z = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        jsonReader.x();
                        jsonReader.y();
                    } else {
                        z = jsonReader.k();
                    }
                } else {
                    mergePathsMode = MergePaths.MergePathsMode.forId(jsonReader.m());
                }
            } else {
                str = jsonReader.r();
            }
        }
        return new MergePaths(str, mergePathsMode, z);
    }
}
