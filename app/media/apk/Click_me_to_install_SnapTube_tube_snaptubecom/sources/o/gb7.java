package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public final class gb7 implements bb3 {
    public static final a a = new a(null);
    public static final YoutubeCodec[] b = {YoutubeCodec.GP3_144P, YoutubeCodec.GP3_240P, YoutubeCodec.MP4_360P, YoutubeCodec.MP4_480P, YoutubeCodec.MP4_720P, YoutubeCodec.MP4_1080P};

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.bb3
    public Format a(VideoInfo videoInfo, a00 a00Var) {
        YoutubeCodec youtubeCodec;
        cr3.f(videoInfo, "videoInfo");
        cr3.f(a00Var, "bandwidthMeter");
        float bitrateEstimate = ((float) a00Var.getBitrateEstimate()) / 1024.0f;
        float b2 = b();
        float f = bitrateEstimate * b2;
        YoutubeCodec[] youtubeCodecArr = b;
        int length = youtubeCodecArr.length - 1;
        String str = null;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                youtubeCodec = youtubeCodecArr[length];
                if (f >= youtubeCodec.getRecommendBitrate()) {
                    break;
                } else if (i < 0) {
                    break;
                } else {
                    length = i;
                }
            }
        }
        youtubeCodec = null;
        if (youtubeCodec == null) {
            youtubeCodec = YoutubeCodec.GP3_144P;
        }
        boolean isIgnoreMuxOnlinePlay = GlobalConfig.isIgnoreMuxOnlinePlay();
        Format closestFormat = videoInfo.getClosestFormat(youtubeCodec, isIgnoreMuxOnlinePlay);
        if (closestFormat == null) {
            if (isIgnoreMuxOnlinePlay) {
                closestFormat = videoInfo.getClosestFormat(youtubeCodec, false);
            } else {
                closestFormat = null;
            }
        }
        if (ProductionEnv.isLoggable()) {
            float f2 = bitrateEstimate / 8.0f;
            String alias = youtubeCodec.getAlias();
            if (closestFormat != null) {
                str = closestFormat.getAlias();
            }
            ProductionEnv.d("SimpleFormatSelector", "bitrateEstimate: " + f2 + "KB/s, fraction: " + b2 + ", permitBitrate: " + f + ", rcmdCodec: " + alias + ", result: " + str);
        }
        return closestFormat;
    }

    public final float b() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.bandwidth_fraction", 60) / 100.0f;
    }
}
