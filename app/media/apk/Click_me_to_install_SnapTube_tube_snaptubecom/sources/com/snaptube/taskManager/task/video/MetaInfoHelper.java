package com.snaptube.taskManager.task.video;

import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.api_service.response.Album;
import com.snaptube.premium.api_service.response.Artists;
import com.snaptube.premium.api_service.response.BatchInfoReq;
import com.snaptube.premium.api_service.response.MatchResponse;
import com.snaptube.premium.api_service.response.MediaInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.video.MetaInfoHelper;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import o.bl;
import o.cr3;
import o.d03;
import o.dd8;
import o.di2;
import o.fb1;
import o.i14;
import o.jn4;
import o.jv2;
import o.nf1;
import o.nf3;
import o.og8;
import o.pu2;
import o.pu6;
import o.q18;
import o.q99;
import o.tu2;
import o.vu0;
import o.vu2;
import o.w3;
import o.wu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public abstract class MetaInfoHelper {
    public static final a e = new a(null);
    public final TaskInfo a;
    public final VideoInfo b;
    public final i14 c;
    public MatchResponse d;

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/snaptube/taskManager/task/video/MetaInfoHelper$MetaExtraInfo;", "", "mediaType", "", "(Ljava/lang/String;)V", "getMediaType", "()Ljava/lang/String;", "setMediaType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class MetaExtraInfo {
        @Nullable
        private String mediaType;

        public MetaExtraInfo() {
            this(null, 1, null);
        }

        public static /* synthetic */ MetaExtraInfo copy$default(MetaExtraInfo metaExtraInfo, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = metaExtraInfo.mediaType;
            }
            return metaExtraInfo.copy(str);
        }

        @Nullable
        public final String component1() {
            return this.mediaType;
        }

        @NotNull
        public final MetaExtraInfo copy(@Nullable String str) {
            return new MetaExtraInfo(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MetaExtraInfo) && cr3.a(this.mediaType, ((MetaExtraInfo) obj).mediaType);
        }

        @Nullable
        public final String getMediaType() {
            return this.mediaType;
        }

        public int hashCode() {
            String str = this.mediaType;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final void setMediaType(@Nullable String str) {
            this.mediaType = str;
        }

        @NotNull
        public String toString() {
            String str = this.mediaType;
            return "MetaExtraInfo(mediaType=" + str + ")";
        }

        public MetaExtraInfo(@Nullable String str) {
            this.mediaType = str;
        }

        public /* synthetic */ MetaExtraInfo(String str, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? null : str);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static final boolean b(MediaMetadataCompat mediaMetadataCompat, String str) {
            boolean z;
            String string = mediaMetadataCompat.getString(str);
            if (string != null && string.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            return !z;
        }

        public static final String c(boolean z) {
            if (z) {
                return "1";
            }
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }

        public final String a(String str, boolean z) {
            cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            boolean z2 = false;
            MediaMetadataCompat l = jn4.l(str, false);
            if (l == null) {
                return "00000";
            }
            List<String> m = vu0.m(MediaMetadataCompat.METADATA_KEY_TITLE, MediaMetadataCompat.METADATA_KEY_ARTIST, MediaMetadataCompat.METADATA_KEY_ALBUM);
            StringBuilder sb = new StringBuilder();
            sb.append(c(z));
            for (String str2 : m) {
                sb.append(c(b(l, str2)));
            }
            if (l.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART) != null) {
                z2 = true;
            }
            sb.append(c(z2));
            String sb2 = sb.toString();
            cr3.e(sb2, "toString(...)");
            return sb2;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public MetaInfoHelper(TaskInfo taskInfo, VideoInfo videoInfo) {
        cr3.f(taskInfo, "taskInfo");
        cr3.f(videoInfo, "videoInfo");
        this.a = taskInfo;
        this.b = videoInfo;
        this.c = kotlin.b.b(new tu2() { // from class: com.snaptube.taskManager.task.video.MetaInfoHelper$apiService$2
            @Override // o.tu2
            public final bl invoke() {
                return ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).h();
            }
        });
    }

    public static final rx.c F(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (rx.c) vu2Var.invoke(obj);
    }

    public static final void G(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void H(MetaInfoHelper metaInfoHelper, jv2 jv2Var, Throwable th) {
        cr3.f(metaInfoHelper, "this$0");
        cr3.f(jv2Var, "$onFinish");
        cr3.e(th, "it");
        metaInfoHelper.B(th, jv2Var);
    }

    public static final void L(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void M(Throwable th) {
        ProductionEnv.d("MetaInfoHelper", th.toString());
    }

    public static final dd8 p(MetaInfoHelper metaInfoHelper, MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(metaInfoHelper, "this$0");
        cr3.f(mediaMetadataCompat, "$meta");
        String i = metaInfoHelper.a.i();
        cr3.e(i, "taskInfo.filePath");
        metaInfoHelper.C(mediaMetadataCompat, i);
        return dd8.a;
    }

    public static final MediaMetadataCompat s(MetaInfoHelper metaInfoHelper) {
        String str;
        cr3.f(metaInfoHelper, "this$0");
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
        if (!cr3.a(metaInfoHelper.b.getThumbnailUrl(), metaInfoHelper.a.l) && (str = metaInfoHelper.a.l) != null && str.length() != 0) {
            metaInfoHelper.b.setThumbnailUrl(metaInfoHelper.a.l);
        }
        q99.c(builder, metaInfoHelper.b);
        return builder.build();
    }

    public static final rx.c t(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (rx.c) vu2Var.invoke(obj);
    }

    public static final void u(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void v(MetaInfoHelper metaInfoHelper, jv2 jv2Var, Throwable th) {
        cr3.f(metaInfoHelper, "this$0");
        cr3.f(jv2Var, "$onFinish");
        cr3.e(th, "it");
        metaInfoHelper.B(th, jv2Var);
    }

    public static final String y(String str, boolean z) {
        return e.a(str, z);
    }

    public final VideoInfo A() {
        return this.b;
    }

    public final void B(Throwable th, jv2 jv2Var) {
        D(th);
        if (th instanceof TimeoutException) {
            jv2Var.invoke(Boolean.TRUE, null);
        } else {
            jv2Var.invoke(Boolean.FALSE, th);
        }
    }

    public void C(MediaMetadataCompat mediaMetadataCompat, String str) {
        cr3.f(mediaMetadataCompat, TtmlNode.TAG_METADATA);
        cr3.f(str, "filePath");
        jn4.y(mediaMetadataCompat, str);
    }

    public final void D(Throwable th) {
        String str;
        nf3 property = new ReportPropertyBuilder().setEventName("Task").setAction("fill_meta_fail").setProperty("content_url", this.b.getSource()).setProperty(SiteExtractLog.INFO_HOST, og8.j(this.b.getSource()));
        TaskInfo.ContentType contentType = this.a.B;
        if (contentType != null) {
            str = contentType.name();
        } else {
            str = null;
        }
        property.setProperty("file_type", str).setProperty("file_extension", di2.C(this.a.i())).setProperty("error_type", th.getClass().getName()).setProperty("error", th.getMessage()).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(th)).reportEvent();
    }

    public final void E(tu2 tu2Var, final jv2 jv2Var) {
        VideoInfo videoInfo;
        String str;
        MediaInfo data;
        cr3.f(tu2Var, "onStart");
        cr3.f(jv2Var, "onFinish");
        String str2 = null;
        if (!n()) {
            if (!q()) {
                jv2Var.invoke(Boolean.TRUE, null);
                return;
            } else {
                r(tu2Var, jv2Var);
                return;
            }
        }
        tu2Var.invoke();
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
        MatchResponse matchResponse = this.d;
        if (matchResponse != null && (data = matchResponse.getData()) != null) {
            List<Artists> artists = data.getArtists();
            if (artists != null) {
                ArrayList arrayList = new ArrayList(wu0.t(artists, 10));
                for (Artists artists2 : artists) {
                    arrayList.add(artists2.getArtistName());
                }
                builder.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, TextUtils.join(", ", arrayList));
            }
            String songName = data.getSongName();
            if (songName != null) {
                builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, songName);
                this.a.K = TaskInfo.MetaSource.SONG_LIBRARY;
            }
            Album album = data.getAlbum();
            if (album != null) {
                str2 = album.getAlbumName();
            }
            builder.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, str2);
        }
        MetaExtraInfo l = l();
        if (l != null) {
            builder.putString("com.snaptube.metadata.EXTRA_INFO", d03.g().x(l));
        }
        if (!cr3.a(this.b.getThumbnailUrl(), this.a.l) && (str = this.a.l) != null && str.length() != 0) {
            videoInfo = VideoInfo.fromJson(this.b.toJson());
            videoInfo.setThumbnailUrl(this.a.l);
        } else {
            videoInfo = this.b;
        }
        rx.c p = q99.p(builder.build(), videoInfo, this.a.n());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.taskManager.task.video.MetaInfoHelper$saveMetaInfo$2
            {
                super(1);
            }

            @Override // o.vu2
            public final rx.c<? extends dd8> invoke(MediaMetadataCompat mediaMetadataCompat) {
                rx.c<? extends dd8> o2;
                MetaInfoHelper metaInfoHelper = MetaInfoHelper.this;
                cr3.e(mediaMetadataCompat, "it");
                o2 = metaInfoHelper.o(mediaMetadataCompat);
                return o2;
            }
        };
        rx.c F = p.F(new pu2() { // from class: o.rr4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c F2;
                F2 = MetaInfoHelper.F(vu2.this, obj);
                return F2;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.taskManager.task.video.MetaInfoHelper$saveMetaInfo$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((dd8) obj);
                return dd8.a;
            }

            public final void invoke(dd8 dd8Var) {
                jv2.this.invoke(Boolean.TRUE, null);
            }
        };
        F.s0(new w3() { // from class: o.sr4
            @Override // o.w3
            public final void call(Object obj) {
                MetaInfoHelper.G(vu2.this, obj);
            }
        }, new w3() { // from class: o.tr4
            @Override // o.w3
            public final void call(Object obj) {
                MetaInfoHelper.H(MetaInfoHelper.this, jv2Var, (Throwable) obj);
            }
        });
    }

    public final void I(MatchResponse matchResponse) {
        this.d = matchResponse;
    }

    public final void J() {
        if (m()) {
            K();
        }
    }

    public final void K() {
        ArrayList arrayList = new ArrayList();
        int i = (int) this.a.a;
        String source = this.b.getSource();
        cr3.e(source, "videoInfo.source");
        arrayList.add(new BatchInfoReq(null, i, null, source, null, 21, null));
        rx.c x0 = w().b(arrayList).x0(pu6.d());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.taskManager.task.video.MetaInfoHelper$updateMetaInfoFromNetwork$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(List<MatchResponse> list) {
                ProductionEnv.d("MetaInfoHelper", "updateMetaInfoFromNetwork >> " + list);
                cr3.e(list, "it");
                if (!list.isEmpty()) {
                    MetaInfoHelper.this.I(list.get(0));
                }
            }
        };
        x0.s0(new w3() { // from class: o.ur4
            @Override // o.w3
            public final void call(Object obj) {
                MetaInfoHelper.L(vu2.this, obj);
            }
        }, new w3() { // from class: o.vr4
            @Override // o.w3
            public final void call(Object obj) {
                MetaInfoHelper.M((Throwable) obj);
            }
        });
    }

    public MetaExtraInfo l() {
        return null;
    }

    public abstract boolean m();

    public abstract boolean n();

    public final rx.c o(final MediaMetadataCompat mediaMetadataCompat) {
        return rx.c.K(new Callable() { // from class: o.qr4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                dd8 p;
                p = MetaInfoHelper.p(MetaInfoHelper.this, mediaMetadataCompat);
                return p;
            }
        }).I0(5L, TimeUnit.SECONDS).x0(q18.b);
    }

    public boolean q() {
        return false;
    }

    public final void r(tu2 tu2Var, final jv2 jv2Var) {
        tu2Var.invoke();
        rx.c K = rx.c.K(new Callable() { // from class: o.wr4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                MediaMetadataCompat s;
                s = MetaInfoHelper.s(MetaInfoHelper.this);
                return s;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.taskManager.task.video.MetaInfoHelper$forceWriteMetaCover$2
            {
                super(1);
            }

            @Override // o.vu2
            public final rx.c<? extends dd8> invoke(MediaMetadataCompat mediaMetadataCompat) {
                rx.c<? extends dd8> o2;
                MetaInfoHelper metaInfoHelper = MetaInfoHelper.this;
                cr3.e(mediaMetadataCompat, "it");
                o2 = metaInfoHelper.o(mediaMetadataCompat);
                return o2;
            }
        };
        rx.c F = K.F(new pu2() { // from class: o.xr4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c t;
                t = MetaInfoHelper.t(vu2.this, obj);
                return t;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.taskManager.task.video.MetaInfoHelper$forceWriteMetaCover$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((dd8) obj);
                return dd8.a;
            }

            public final void invoke(dd8 dd8Var) {
                jv2.this.invoke(Boolean.TRUE, null);
            }
        };
        F.s0(new w3() { // from class: o.yr4
            @Override // o.w3
            public final void call(Object obj) {
                MetaInfoHelper.u(vu2.this, obj);
            }
        }, new w3() { // from class: o.zr4
            @Override // o.w3
            public final void call(Object obj) {
                MetaInfoHelper.v(MetaInfoHelper.this, jv2Var, (Throwable) obj);
            }
        });
    }

    public final bl w() {
        return (bl) this.c.getValue();
    }

    public final MatchResponse x() {
        return this.d;
    }

    public final TaskInfo z() {
        return this.a;
    }
}
