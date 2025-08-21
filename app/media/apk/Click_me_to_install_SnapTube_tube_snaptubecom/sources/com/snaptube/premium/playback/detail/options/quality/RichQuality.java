package com.snaptube.premium.playback.detail.options.quality;

import androidx.annotation.StringRes;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.premium.R;
import kotlin.Metadata;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/quality/RichQuality;", "", "", "readableName", "<init>", "(Ljava/lang/String;II)V", "I", "getReadableName", "()I", "Companion", "a", "AUTO", "TOP", "VERY_HIGH", "HIGH", "MIDDLE", "DATA_SAVER", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public enum RichQuality {
    AUTO(R.string.auto),
    TOP(R.string.top),
    VERY_HIGH(R.string.very_high),
    HIGH(R.string.high),
    MIDDLE(R.string.middle),
    DATA_SAVER(R.string.data_saver);
    
    @NotNull
    public static final a Companion = new a(null);
    private final int readableName;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final RichQuality a(int i) {
            if (i == Integer.MAX_VALUE) {
                return RichQuality.AUTO;
            }
            if (i <= YoutubeCodec.MP4_360P.getQualityId()) {
                return RichQuality.DATA_SAVER;
            }
            if (i <= YoutubeCodec.MP4_480P.getQualityId()) {
                return RichQuality.MIDDLE;
            }
            if (i < YoutubeCodec.MP4_1080P.getQualityId()) {
                return RichQuality.HIGH;
            }
            return RichQuality.VERY_HIGH;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    RichQuality(@StringRes int i) {
        this.readableName = i;
    }

    public final int getReadableName() {
        return this.readableName;
    }
}
