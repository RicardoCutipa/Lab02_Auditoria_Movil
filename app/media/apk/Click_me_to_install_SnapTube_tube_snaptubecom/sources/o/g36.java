package o;

import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public abstract class g36 {
    public static final String a(Object obj) {
        VideoMyThingsCardModel videoMyThingsCardModel;
        if (!b(obj)) {
            return null;
        }
        if (obj instanceof Card) {
            return v7.e((Card) obj);
        }
        if (!(obj instanceof DownloadData)) {
            return null;
        }
        Object d = ((DownloadData) obj).d();
        if (d instanceof VideoMyThingsCardModel) {
            videoMyThingsCardModel = (VideoMyThingsCardModel) d;
        } else {
            videoMyThingsCardModel = null;
        }
        if (videoMyThingsCardModel == null) {
            return null;
        }
        return yp1.a.d(videoMyThingsCardModel).a();
    }

    public static final boolean b(Object obj) {
        if (obj instanceof Card) {
            return ri0.H((Card) obj);
        }
        if ((obj instanceof DownloadData) && ((DownloadData) obj).getItemType() == 100) {
            return true;
        }
        return false;
    }
}
