package o;

import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1DataModel;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.Type;
/* loaded from: classes3.dex */
public class ed1 {
    public static Object a(SnaptubeAPIV1DataModel snaptubeAPIV1DataModel, Type type) {
        if (snaptubeAPIV1DataModel != null) {
            try {
                return d03.e(d03.j(snaptubeAPIV1DataModel.data).g(), type);
            } catch (Exception e) {
                ProductionEnv.logException("DataUtilTransformException", e);
                return null;
            }
        }
        return null;
    }
}
