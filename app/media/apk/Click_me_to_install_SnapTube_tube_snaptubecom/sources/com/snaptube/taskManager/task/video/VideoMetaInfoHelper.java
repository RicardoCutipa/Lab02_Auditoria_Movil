package com.snaptube.taskManager.task.video;

import android.content.SharedPreferences;
import android.os.Environment;
import android.support.v4.media.MediaMetadataCompat;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.helper.DownloadRestoreHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.video.MetaInfoHelper;
import com.snaptube.taskManager.task.video.VideoMetaInfoHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.regex.Pattern;
import kotlin.Metadata;
import o.ag4;
import o.c61;
import o.cr3;
import o.d03;
import o.di2;
import o.dy4;
import o.i14;
import o.jb9;
import o.jn4;
import o.nf1;
import o.nn1;
import o.no5;
import o.tu2;
import o.wq7;
import o.xp2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class VideoMetaInfoHelper extends MetaInfoHelper {
    public static final Companion i = new Companion(null);
    public static volatile boolean j;
    public final Format f;
    public final i14 g;
    public final i14 h;

    /* loaded from: classes4.dex */
    public static final class Companion {
        public Companion() {
        }

        public final void g() {
            String[] f;
            String[] list;
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
            for (String str : DownloadRestoreHelper.a.f()) {
                linkedHashSet.add(absolutePath + File.separator + str);
            }
            linkedHashSet.add(Config.K() + File.separator + GlobalConfig.CONTENT_DIRS[GlobalConfig.ContentDir.IMAGE.ordinal()]);
            for (String str2 : linkedHashSet) {
                File file = new File(str2);
                if (file.exists() && (list = file.list()) != null) {
                    cr3.e(list, "list()");
                    for (String str3 : list) {
                        cr3.e(str3, "it");
                        if (wq7.w(str3, ".meta", false, 2, null)) {
                            di2.r(new File(file, str3));
                        }
                    }
                }
            }
        }

        public final void h() {
            String[] h;
            String[] list;
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
            for (String str : DownloadRestoreHelper.a.h()) {
                linkedHashSet.add(absolutePath + File.separator + str);
            }
            linkedHashSet.add(Config.K() + File.separator + GlobalConfig.CONTENT_DIRS[GlobalConfig.ContentDir.VIDEO.ordinal()]);
            for (String str2 : linkedHashSet) {
                File file = new File(str2);
                if (file.exists() && (list = file.list()) != null) {
                    cr3.e(list, "list()");
                    for (String str3 : list) {
                        cr3.e(str3, "it");
                        if (wq7.w(str3, ".jpg", false, 2, null) || wq7.w(str3, ".meta", false, 2, null)) {
                            di2.r(new File(file, str3));
                        }
                    }
                }
            }
        }

        public final boolean i() {
            return GlobalConfig.getGenericSharedPrefs().getBoolean("key_has_delete_meta_file", false);
        }

        public final boolean j() {
            return GlobalConfig.getGenericSharedPrefs().getBoolean("key_has_delete_meta_file_in_image_folder", false);
        }

        public final void k(MediaMetadataCompat mediaMetadataCompat, String str) {
            cr3.f(mediaMetadataCompat, "mediaMetaData");
            cr3.f(str, "filePath");
            if (mediaMetadataCompat.size() > 0) {
                jn4.z(mediaMetadataCompat, str);
                ProductionEnv.d("VideoMetaInfoHelper", "saveMetaDataToM4a >> filePath = " + str);
            }
        }

        public final void l(boolean z) {
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            SharedPreferences.Editor edit = genericSharedPrefs.edit();
            cr3.e(edit, "editor");
            edit.putBoolean("key_has_delete_meta_file", z);
            edit.apply();
        }

        public final void m(boolean z) {
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            SharedPreferences.Editor edit = genericSharedPrefs.edit();
            cr3.e(edit, "editor");
            edit.putBoolean("key_has_delete_meta_file_in_image_folder", z);
            edit.apply();
        }

        public final void n(c61 c61Var) {
            cr3.f(c61Var, "scope");
            if (no5.c() && !VideoMetaInfoHelper.j) {
                if (!i() || !j()) {
                    VideoMetaInfoHelper.j = true;
                    zd0.d(c61Var, nn1.b(), null, new VideoMetaInfoHelper$Companion$tryDeleteOldVersionMetaFile$1(null), 2, null);
                }
            }
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001(B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/snaptube/taskManager/task/video/VideoMetaInfoHelper$MvConfigure;", "", "", "enable", "", "minDurationSecond", "maxDurationSecond", "", "matchRegex", "<init>", "(ZIILjava/lang/String;)V", "component1", "()Z", "component2", "()I", "component3", "component4", "()Ljava/lang/String;", "copy", "(ZIILjava/lang/String;)Lcom/snaptube/taskManager/task/video/VideoMetaInfoHelper$MvConfigure;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnable", "setEnable", "(Z)V", "I", "getMinDurationSecond", "setMinDurationSecond", "(I)V", "getMaxDurationSecond", "setMaxDurationSecond", "Ljava/lang/String;", "getMatchRegex", "setMatchRegex", "(Ljava/lang/String;)V", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class MvConfigure {
        @NotNull
        public static final a Companion = new a(null);
        @NotNull
        private static final String MV_MATCH_REGEX = "^(?=.*(?:Official|Oficial|Officiel|Lyrics|Lyric|[_ ]MV[_ ]|[_]DVD[_]|Music Video|FUNK|[_ ]DJ[_ ]|feat\\.|feat_|ft\\.|Remix|Live|AO VIVO|En vivo|Visualizer|prod\\.|cover|Acústica|music|song|[_ ]mix[_ ]|[_ ]MC[_ ]|[_ ]ost[_ ]|album|letra|أغنية|اغنية|cancion|canción|música|álbum|forro|forró|gospel|pagode|piseiro|sertanejo|reggae|salsa|vallenato|bachata|corrido|trap|hiphop|cumbia|huapango|baladas|guaracha|boleros|acústico|playlist))(?!.*trailer)(?!.*teaser)(?!.*movie)(?!.*series)(?!.*tráiler)(?!.*vagina)(?!.*infanti)(?!.*parod)(?!.*prank)(?!.*anim)(?!.*desenho)(?!.*episod)(?!.*sex)(?!.*xvideo)(?!.*\\.com)(?!.*porn)(?!.*folla)(?!.*fuck)(?!.*commercial)(?!.*blog)(?!.*tutorial)(?!.*alarm)(?!.*wallpaper)(?!.*facebook[_ ]).*";
        private boolean enable;
        @SerializedName("match_regex")
        @Nullable
        private String matchRegex;
        @SerializedName("max_duration_second")
        private int maxDurationSecond;
        @SerializedName("min_duration_second")
        private int minDurationSecond;

        /* loaded from: classes4.dex */
        public static final class a {
            public a() {
            }

            public final MvConfigure a() {
                return new MvConfigure(true, 60, 420, MvConfigure.MV_MATCH_REGEX);
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        public MvConfigure() {
            this(false, 0, 0, null, 15, null);
        }

        public static /* synthetic */ MvConfigure copy$default(MvConfigure mvConfigure, boolean z, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = mvConfigure.enable;
            }
            if ((i3 & 2) != 0) {
                i = mvConfigure.minDurationSecond;
            }
            if ((i3 & 4) != 0) {
                i2 = mvConfigure.maxDurationSecond;
            }
            if ((i3 & 8) != 0) {
                str = mvConfigure.matchRegex;
            }
            return mvConfigure.copy(z, i, i2, str);
        }

        public final boolean component1() {
            return this.enable;
        }

        public final int component2() {
            return this.minDurationSecond;
        }

        public final int component3() {
            return this.maxDurationSecond;
        }

        @Nullable
        public final String component4() {
            return this.matchRegex;
        }

        @NotNull
        public final MvConfigure copy(boolean z, int i, int i2, @Nullable String str) {
            return new MvConfigure(z, i, i2, str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MvConfigure) {
                MvConfigure mvConfigure = (MvConfigure) obj;
                return this.enable == mvConfigure.enable && this.minDurationSecond == mvConfigure.minDurationSecond && this.maxDurationSecond == mvConfigure.maxDurationSecond && cr3.a(this.matchRegex, mvConfigure.matchRegex);
            }
            return false;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        @Nullable
        public final String getMatchRegex() {
            return this.matchRegex;
        }

        public final int getMaxDurationSecond() {
            return this.maxDurationSecond;
        }

        public final int getMinDurationSecond() {
            return this.minDurationSecond;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        public int hashCode() {
            boolean z = this.enable;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = ((((r0 * 31) + this.minDurationSecond) * 31) + this.maxDurationSecond) * 31;
            String str = this.matchRegex;
            return i + (str == null ? 0 : str.hashCode());
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setMatchRegex(@Nullable String str) {
            this.matchRegex = str;
        }

        public final void setMaxDurationSecond(int i) {
            this.maxDurationSecond = i;
        }

        public final void setMinDurationSecond(int i) {
            this.minDurationSecond = i;
        }

        @NotNull
        public String toString() {
            boolean z = this.enable;
            int i = this.minDurationSecond;
            int i2 = this.maxDurationSecond;
            String str = this.matchRegex;
            return "MvConfigure(enable=" + z + ", minDurationSecond=" + i + ", maxDurationSecond=" + i2 + ", matchRegex=" + str + ")";
        }

        public MvConfigure(boolean z, int i, int i2, @Nullable String str) {
            this.enable = z;
            this.minDurationSecond = i;
            this.maxDurationSecond = i2;
            this.matchRegex = str;
        }

        public /* synthetic */ MvConfigure(boolean z, int i, int i2, String str, int i3, nf1 nf1Var) {
            this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMetaInfoHelper(TaskInfo taskInfo, VideoInfo videoInfo, Format format) {
        super(taskInfo, videoInfo);
        cr3.f(taskInfo, "taskInfo");
        cr3.f(videoInfo, "videoInfo");
        this.f = format;
        this.g = kotlin.b.b(new tu2() { // from class: com.snaptube.taskManager.task.video.VideoMetaInfoHelper$onlineConfig$2
            @Override // o.tu2
            public final SharedPreferences invoke() {
                return GlobalConfig.getPrefContent();
            }
        });
        this.h = kotlin.b.b(new tu2() { // from class: com.snaptube.taskManager.task.video.VideoMetaInfoHelper$mvConfigure$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final VideoMetaInfoHelper.MvConfigure invoke() {
                VideoMetaInfoHelper.MvConfigure Q;
                Q = VideoMetaInfoHelper.this.Q();
                return Q;
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.MetaInfoHelper
    public void C(MediaMetadataCompat mediaMetadataCompat, String str) {
        cr3.f(mediaMetadataCompat, TtmlNode.TAG_METADATA);
        cr3.f(str, "filePath");
        i.k(mediaMetadataCompat, str);
    }

    public final MvConfigure Q() {
        String string = S().getString("key.video_meta_info_mv_config", null);
        if (string == null) {
            return MvConfigure.Companion.a();
        }
        try {
            Object k = d03.g().k(string, MvConfigure.class);
            cr3.e(k, "getGson().fromJson(confi… MvConfigure::class.java)");
            return (MvConfigure) k;
        } catch (Exception e) {
            ProductionEnv.errorLog("VideoMetaInfoHelper", e);
            return MvConfigure.Companion.a();
        }
    }

    public final MvConfigure R() {
        return (MvConfigure) this.h.getValue();
    }

    public final SharedPreferences S() {
        Object value = this.g.getValue();
        cr3.e(value, "<get-onlineConfig>(...)");
        return (SharedPreferences) value;
    }

    public final boolean T() {
        Format format = this.f;
        if (format != null) {
            return xp2.u(format);
        }
        return false;
    }

    public final boolean U() {
        if (x() == null && !W()) {
            return false;
        }
        return true;
    }

    public final boolean V() {
        if (A().isYoutube() && A().getDurationInSecond() > 0 && A().getDurationInSecond() <= 600) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        if (A().getDurationInSecond() < R().getMinDurationSecond() || A().getDurationInSecond() > R().getMaxDurationSecond() || R().getMatchRegex() == null || A().getTitle() == null) {
            return false;
        }
        String matchRegex = R().getMatchRegex();
        cr3.c(matchRegex);
        Pattern compile = Pattern.compile(matchRegex);
        String title = A().getTitle();
        cr3.c(title);
        return compile.matcher(title).find();
    }

    @Override // com.snaptube.taskManager.task.video.MetaInfoHelper
    public MetaInfoHelper.MetaExtraInfo l() {
        return new MetaInfoHelper.MetaExtraInfo("mv");
    }

    @Override // com.snaptube.taskManager.task.video.MetaInfoHelper
    public boolean m() {
        return V();
    }

    @Override // com.snaptube.taskManager.task.video.MetaInfoHelper
    public boolean n() {
        if (U() && T()) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.taskManager.task.video.MetaInfoHelper
    public boolean q() {
        String str;
        if (Config.G4() && T()) {
            Format format = this.f;
            if (format != null) {
                str = format.getDownloadUrl();
            } else {
                str = null;
            }
            if (!ag4.l(str) && (jb9.g(A().getSource()) || dy4.c(A().getSource()) || dy4.e(A().getSource()) || dy4.h(A().getSource()))) {
                return true;
            }
        }
        return false;
    }
}
