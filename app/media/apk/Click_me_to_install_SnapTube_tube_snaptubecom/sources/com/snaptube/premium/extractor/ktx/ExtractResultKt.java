package com.snaptube.premium.extractor.ktx;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.List;
import o.av0;
import o.cr3;
import o.hb9;
import o.lo1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public abstract class ExtractResultKt {
    public static final ExtractResult a(ExtractResult extractResult) {
        VideoInfo j;
        List<Format> formats;
        cr3.f(extractResult, "<this>");
        ExtractResult a = ExtractResult.a(extractResult.v());
        if (a != null && (j = a.j()) != null && (formats = j.getFormats()) != null) {
            av0.E(formats, new vu2() { // from class: com.snaptube.premium.extractor.ktx.ExtractResultKt$removeUnplayable$1$1
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(Format format) {
                    return Boolean.valueOf(!format.isPlayable());
                }
            });
        }
        cr3.e(a, "fromJsonResult");
        return a;
    }

    public static final lo1 b(Format format, String str, String str2) {
        String str3;
        cr3.f(format, "<this>");
        cr3.f(str, IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
        cr3.f(str2, "videoUrl");
        if (hb9.B(str2)) {
            str3 = format.getTag();
        } else {
            str3 = null;
        }
        String str4 = str3;
        String alias = format.getAlias();
        cr3.e(alias, Format.Fields.ALIAS);
        String downloadUrl = format.getDownloadUrl();
        cr3.e(downloadUrl, Format.Fields.DOWNLOAD_URL);
        return new lo1(str, str2, alias, downloadUrl, format.getTimeToLive(), str4, format.getQuality(), format.getMime(), format.getCodec());
    }
}
