package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes4.dex */
public class x36 extends xf1 {
    public static final String[] a = {YoutubeCodec.GP3_240P.getAlias(), YoutubeCodec.MP4_360P.getAlias(), YoutubeCodec.MP4_480P.getAlias(), YoutubeCodec.MP4_720P.getAlias(), YoutubeCodec.MP4_1080P.getAlias(), YoutubeCodec.MP4_2K.getAlias(), YoutubeCodec.MP4_4K.getAlias(), YoutubeCodec.MP4_8K_VIDEO_MUX.getAlias()};

    @Override // o.xf1, o.lj2
    public synchronized List b(List list) {
        try {
            List<String> c = c();
            if (c == null) {
                return list;
            }
            int size = list.size();
            int i = 0;
            for (String str : c) {
                if (!TextUtils.isEmpty(str)) {
                    int i2 = i;
                    while (true) {
                        if (i2 < size) {
                            if (str.equals(((Format) list.get(i2)).getAlias())) {
                                break;
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        if (i2 != i) {
                            list.add(i, (Format) list.remove(i2));
                        }
                        i++;
                    }
                }
            }
            return list;
        } catch (Throwable th) {
            throw th;
        }
    }

    public List c() {
        return Arrays.asList(a);
    }
}
