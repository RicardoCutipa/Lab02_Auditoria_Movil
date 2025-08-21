package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.extractor.ChooseFormatStyle;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class yn0 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ChooseFormatStyle a(VideoInfo videoInfo) {
            if (videoInfo == null) {
                return ChooseFormatStyle.SINGLE;
            }
            if (b(videoInfo)) {
                return ChooseFormatStyle.MEDIA_TYPE;
            }
            if (dy4.j(videoInfo)) {
                return ChooseFormatStyle.MULTISELECT;
            }
            if (hb9.B(videoInfo.getSource())) {
                return ChooseFormatStyle.YOUTUBE;
            }
            return ChooseFormatStyle.SINGLE;
        }

        public final boolean b(VideoInfo videoInfo) {
            Object obj;
            if (!dy4.h(videoInfo.getSource())) {
                return false;
            }
            List<Format> formats = videoInfo.getFormats();
            cr3.e(formats, "videoInfo.formats");
            Iterator<T> it2 = formats.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (TextUtils.equals(((Format) obj).getTag(), TikTokCodec.PHOTO_VIDEO.getTag())) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            if (obj == null) {
                return false;
            }
            return true;
        }

        public final boolean c(VideoInfo videoInfo) {
            if (a(videoInfo) == ChooseFormatStyle.MULTISELECT) {
                return true;
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
