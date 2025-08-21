package com.snaptube.plugin.extension.nonlifecycle.youtubemode;

import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import o.cr3;
import o.sa9;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\"\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\"\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0080\u0001\u0010 \u001a\u00020\u00002\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00022\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00022\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00022\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R4\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001c\"\u0004\b+\u0010,R4\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010,R4\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010,R4\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010)\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010,¨\u00063"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/YoutubeSampleFormatTagList;", "", "Lkotlin/Triple;", "", "", "musicFast", "musicClassic", "videoFast", "videoHighQuality", "<init>", "(Lkotlin/Triple;Lkotlin/Triple;Lkotlin/Triple;Lkotlin/Triple;)V", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeFormatViewModel;", "formatViewModel", "Lo/dd8;", "update", "(Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeFormatViewModel;)V", "", "getTagList", "()Ljava/util/List;", "formatTagList", "refresh", "(Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/YoutubeSampleFormatTagList;)Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/YoutubeSampleFormatTagList;", "reset", "()V", "", "isHighQualityFormatChanged", "()Z", "component1", "()Lkotlin/Triple;", "component2", "component3", "component4", "copy", "(Lkotlin/Triple;Lkotlin/Triple;Lkotlin/Triple;Lkotlin/Triple;)Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/YoutubeSampleFormatTagList;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Triple;", "getMusicFast", "setMusicFast", "(Lkotlin/Triple;)V", "getMusicClassic", "setMusicClassic", "getVideoFast", "setVideoFast", "getVideoHighQuality", "setVideoHighQuality", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class YoutubeSampleFormatTagList {
    @NotNull
    private Triple<String, Integer, String> musicClassic;
    @NotNull
    private Triple<String, Integer, String> musicFast;
    @NotNull
    private Triple<String, Integer, String> videoFast;
    @NotNull
    private Triple<String, Integer, String> videoHighQuality;

    public YoutubeSampleFormatTagList() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YoutubeSampleFormatTagList copy$default(YoutubeSampleFormatTagList youtubeSampleFormatTagList, Triple triple, Triple triple2, Triple triple3, Triple triple4, int i, Object obj) {
        if ((i & 1) != 0) {
            triple = youtubeSampleFormatTagList.musicFast;
        }
        if ((i & 2) != 0) {
            triple2 = youtubeSampleFormatTagList.musicClassic;
        }
        if ((i & 4) != 0) {
            triple3 = youtubeSampleFormatTagList.videoFast;
        }
        if ((i & 8) != 0) {
            triple4 = youtubeSampleFormatTagList.videoHighQuality;
        }
        return youtubeSampleFormatTagList.copy(triple, triple2, triple3, triple4);
    }

    @NotNull
    public final Triple<String, Integer, String> component1() {
        return this.musicFast;
    }

    @NotNull
    public final Triple<String, Integer, String> component2() {
        return this.musicClassic;
    }

    @NotNull
    public final Triple<String, Integer, String> component3() {
        return this.videoFast;
    }

    @NotNull
    public final Triple<String, Integer, String> component4() {
        return this.videoHighQuality;
    }

    @NotNull
    public final YoutubeSampleFormatTagList copy(@NotNull Triple<String, Integer, String> triple, @NotNull Triple<String, Integer, String> triple2, @NotNull Triple<String, Integer, String> triple3, @NotNull Triple<String, Integer, String> triple4) {
        cr3.f(triple, "musicFast");
        cr3.f(triple2, "musicClassic");
        cr3.f(triple3, "videoFast");
        cr3.f(triple4, "videoHighQuality");
        return new YoutubeSampleFormatTagList(triple, triple2, triple3, triple4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YoutubeSampleFormatTagList) {
            YoutubeSampleFormatTagList youtubeSampleFormatTagList = (YoutubeSampleFormatTagList) obj;
            return cr3.a(this.musicFast, youtubeSampleFormatTagList.musicFast) && cr3.a(this.musicClassic, youtubeSampleFormatTagList.musicClassic) && cr3.a(this.videoFast, youtubeSampleFormatTagList.videoFast) && cr3.a(this.videoHighQuality, youtubeSampleFormatTagList.videoHighQuality);
        }
        return false;
    }

    @NotNull
    public final Triple<String, Integer, String> getMusicClassic() {
        return this.musicClassic;
    }

    @NotNull
    public final Triple<String, Integer, String> getMusicFast() {
        return this.musicFast;
    }

    @NotNull
    public final List<Triple<String, Integer, String>> getTagList() {
        return vu0.m(this.musicFast, this.musicClassic, this.videoFast, this.videoHighQuality);
    }

    @NotNull
    public final Triple<String, Integer, String> getVideoFast() {
        return this.videoFast;
    }

    @NotNull
    public final Triple<String, Integer, String> getVideoHighQuality() {
        return this.videoHighQuality;
    }

    public int hashCode() {
        return (((((this.musicFast.hashCode() * 31) + this.musicClassic.hashCode()) * 31) + this.videoFast.hashCode()) * 31) + this.videoHighQuality.hashCode();
    }

    public final boolean isHighQualityFormatChanged() {
        String str;
        YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
        str = sa9.a;
        cr3.e(str, "HIGH_QUALITY_DEFAULT_FORMAT_TAG");
        return !youtubeFormatUtils.x(str, this.videoHighQuality.getFirst());
    }

    @NotNull
    public final YoutubeSampleFormatTagList refresh(@NotNull YoutubeSampleFormatTagList youtubeSampleFormatTagList) {
        cr3.f(youtubeSampleFormatTagList, "formatTagList");
        this.musicFast = youtubeSampleFormatTagList.musicFast;
        this.musicClassic = youtubeSampleFormatTagList.musicClassic;
        this.videoFast = youtubeSampleFormatTagList.videoFast;
        this.videoHighQuality = youtubeSampleFormatTagList.videoHighQuality;
        return this;
    }

    public final void reset() {
        YoutubeCodec youtubeCodec = YoutubeCodec.M4A_128K;
        this.musicFast = new Triple<>(youtubeCodec.getTag(), 1, youtubeCodec.getTag());
        YoutubeCodec youtubeCodec2 = YoutubeCodec.MP3_160K;
        this.musicClassic = new Triple<>(youtubeCodec2.getTag(), 2, youtubeCodec2.getTag());
        YoutubeCodec youtubeCodec3 = YoutubeCodec.MP4_360P_MUX;
        this.videoFast = new Triple<>(youtubeCodec3.getTag(), 3, youtubeCodec3.getTag());
        YoutubeCodec youtubeCodec4 = YoutubeCodec.MP4_720P_MUX;
        this.videoHighQuality = new Triple<>(youtubeCodec4.getTag(), 4, youtubeCodec4.getTag());
    }

    public final void setMusicClassic(@NotNull Triple<String, Integer, String> triple) {
        cr3.f(triple, "<set-?>");
        this.musicClassic = triple;
    }

    public final void setMusicFast(@NotNull Triple<String, Integer, String> triple) {
        cr3.f(triple, "<set-?>");
        this.musicFast = triple;
    }

    public final void setVideoFast(@NotNull Triple<String, Integer, String> triple) {
        cr3.f(triple, "<set-?>");
        this.videoFast = triple;
    }

    public final void setVideoHighQuality(@NotNull Triple<String, Integer, String> triple) {
        cr3.f(triple, "<set-?>");
        this.videoHighQuality = triple;
    }

    @NotNull
    public String toString() {
        Triple<String, Integer, String> triple = this.musicFast;
        Triple<String, Integer, String> triple2 = this.musicClassic;
        Triple<String, Integer, String> triple3 = this.videoFast;
        Triple<String, Integer, String> triple4 = this.videoHighQuality;
        return "YoutubeSampleFormatTagList(musicFast=" + triple + ", musicClassic=" + triple2 + ", videoFast=" + triple3 + ", videoHighQuality=" + triple4 + ")";
    }

    public final void update(@NotNull YoutubeFormatViewModel youtubeFormatViewModel) {
        cr3.f(youtubeFormatViewModel, "formatViewModel");
        String r = youtubeFormatViewModel.r();
        String r2 = youtubeFormatViewModel.r();
        int w = youtubeFormatViewModel.w();
        if (w != 1) {
            if (w != 2) {
                if (w != 3) {
                    if (w == 4) {
                        this.videoHighQuality = new Triple<>(r, 4, r2);
                        return;
                    }
                    return;
                }
                this.videoFast = new Triple<>(r, 3, r2);
                return;
            }
            this.musicClassic = new Triple<>(r, 2, r2);
            return;
        }
        this.musicFast = new Triple<>(r, 1, r2);
    }

    public YoutubeSampleFormatTagList(@NotNull Triple<String, Integer, String> triple, @NotNull Triple<String, Integer, String> triple2, @NotNull Triple<String, Integer, String> triple3, @NotNull Triple<String, Integer, String> triple4) {
        cr3.f(triple, "musicFast");
        cr3.f(triple2, "musicClassic");
        cr3.f(triple3, "videoFast");
        cr3.f(triple4, "videoHighQuality");
        this.musicFast = triple;
        this.musicClassic = triple2;
        this.videoFast = triple3;
        this.videoHighQuality = triple4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ YoutubeSampleFormatTagList(kotlin.Triple r3, kotlin.Triple r4, kotlin.Triple r5, kotlin.Triple r6, int r7, o.nf1 r8) {
        /*
            r2 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L18
            kotlin.Triple r3 = new kotlin.Triple
            com.snaptube.extractor.pluginlib.youtube.YoutubeCodec r8 = com.snaptube.extractor.pluginlib.youtube.YoutubeCodec.M4A_128K
            java.lang.String r0 = r8.getTag()
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r8 = r8.getTag()
            r3.<init>(r0, r1, r8)
        L18:
            r8 = r7 & 2
            if (r8 == 0) goto L30
            kotlin.Triple r4 = new kotlin.Triple
            com.snaptube.extractor.pluginlib.youtube.YoutubeCodec r8 = com.snaptube.extractor.pluginlib.youtube.YoutubeCodec.MP3_160K
            java.lang.String r0 = r8.getTag()
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r8 = r8.getTag()
            r4.<init>(r0, r1, r8)
        L30:
            r8 = r7 & 4
            if (r8 == 0) goto L48
            kotlin.Triple r5 = new kotlin.Triple
            com.snaptube.extractor.pluginlib.youtube.YoutubeCodec r8 = com.snaptube.extractor.pluginlib.youtube.YoutubeCodec.MP4_360P_MUX
            java.lang.String r0 = r8.getTag()
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r8 = r8.getTag()
            r5.<init>(r0, r1, r8)
        L48:
            r7 = r7 & 8
            if (r7 == 0) goto L60
            kotlin.Triple r6 = new kotlin.Triple
            com.snaptube.extractor.pluginlib.youtube.YoutubeCodec r7 = com.snaptube.extractor.pluginlib.youtube.YoutubeCodec.MP4_720P_MUX
            java.lang.String r8 = r7.getTag()
            r0 = 4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r7 = r7.getTag()
            r6.<init>(r8, r0, r7)
        L60:
            r2.<init>(r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.nonlifecycle.youtubemode.YoutubeSampleFormatTagList.<init>(kotlin.Triple, kotlin.Triple, kotlin.Triple, kotlin.Triple, int, o.nf1):void");
    }
}
