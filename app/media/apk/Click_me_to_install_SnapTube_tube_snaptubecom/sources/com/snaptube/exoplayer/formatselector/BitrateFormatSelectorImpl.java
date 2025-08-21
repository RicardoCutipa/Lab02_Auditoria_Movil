package com.snaptube.exoplayer.formatselector;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.a00;
import o.bb3;
import o.cr3;
import o.nf1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class BitrateFormatSelectorImpl implements bb3 {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final float a() {
            return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getFloat("key.format_selector_bitrate_fraction", 1.2f);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final float c(long j, long j2, float f) {
        return (((((float) j) * 8.0f) / 1024.0f) / ((float) j2)) * f;
    }

    @Override // o.bb3
    public Format a(VideoInfo videoInfo, a00 a00Var) {
        ArrayList<Format> arrayList;
        int i;
        float f;
        cr3.f(videoInfo, "videoInfo");
        cr3.f(a00Var, "bandwidthMeter");
        final long durationInSecond = videoInfo.getDurationInSecond();
        String str = null;
        if (durationInSecond <= 0) {
            return null;
        }
        List<Format> formats = videoInfo.getFormats();
        if (formats != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : formats) {
                Format format = (Format) obj;
                if (format.isVideo() && format.getSize() > 0) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        float bitrateEstimate = ((float) a00Var.getBitrateEstimate()) / 1024.0f;
        final float a2 = a.a();
        Format format2 = null;
        Format format3 = null;
        for (Format format4 : arrayList) {
            float c = c(format4.getSize(), durationInSecond, a2);
            if (format3 != null) {
                f = c(format3.getSize(), durationInSecond, a2);
            } else {
                f = 0.0f;
            }
            if (f < c) {
                format3 = format4;
            }
            if (c < bitrateEstimate && (format2 == null || c > c(format2.getSize(), durationInSecond, a2))) {
                format2 = format4;
            }
        }
        if (format2 == null) {
            format2 = format3;
        }
        if (ProductionEnv.isLoggable()) {
            float f2 = bitrateEstimate / 8.0f;
            if (format2 != null) {
                i = Float.valueOf(c(format2.getSize(), durationInSecond, a2));
            } else {
                i = 0;
            }
            if (format2 != null) {
                str = format2.getAlias();
            }
            ProductionEnv.d("BitrateFormatSelector", "bitrateEstimate: " + f2 + "KB/s, fraction: " + a2 + ", result bitrate: " + i + "kbps, result: " + str + ", formats: " + CollectionsKt___CollectionsKt.i0(arrayList, ", ", null, null, 0, null, new vu2() { // from class: com.snaptube.exoplayer.formatselector.BitrateFormatSelectorImpl$select$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final CharSequence invoke(Format format5) {
                    float c2;
                    String alias = format5.getAlias();
                    c2 = BitrateFormatSelectorImpl.c(format5.getSize(), durationInSecond, a2);
                    return alias + "|" + ((int) c2) + "kbps";
                }
            }, 30, null));
        }
        return format2;
    }
}
