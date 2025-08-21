package com.snaptube.premium.preview.bar;

import android.content.SharedPreferences;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.lifecycle.LiveData;
import com.snaptube.premium.files.downloaded.DownloadedTaskViewModel;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.preview.bar.MusicBarViewModel;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.c;
import o.cr3;
import o.cz4;
import o.d03;
import o.dd8;
import o.en7;
import o.gt8;
import o.hz4;
import o.it8;
import o.j24;
import o.mv2;
import o.nf1;
import o.nn1;
import o.rd5;
import o.uv2;
import o.vu2;
import o.wq7;
import o.yb3;
import o.yl4;
import o.yt1;
import o.zd0;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class MusicBarViewModel extends gt8 {
    public static final a f = new a(null);
    public static final cz4 g;
    public static final LiveData h;
    public LocalPlaybackViewModel a;
    public DownloadedTaskViewModel b;
    public final hz4 c = en7.a(null);
    public MusicBarData d;
    public String e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final MusicBarData a() {
            MusicBarData musicBarData;
            String string = GlobalConfig.getGenericSharedPrefs().getString("music_bar_last_play_data", null);
            if (string == null || (musicBarData = (MusicBarData) d03.b(string, MusicBarData.class)) == null) {
                return null;
            }
            musicBarData.setState(0);
            return musicBarData;
        }

        public final LiveData b() {
            return MusicBarViewModel.h;
        }

        public final void c() {
            if (MusicBarViewModel.g.f() == MusicBarMode.SHOW) {
                MusicBarViewModel.g.m(MusicBarMode.HIDE);
            }
        }

        public final void d(MediaMetadataCompat mediaMetadataCompat, PlaybackStateCompat playbackStateCompat) {
            String str;
            if (mediaMetadataCompat != null && yl4.q(mediaMetadataCompat)) {
                return;
            }
            MusicBarData e = e(mediaMetadataCompat, playbackStateCompat, MusicBarDataFrom.LAST_PLAY);
            if (e != null) {
                try {
                    Result.a aVar = Result.Companion;
                    String h = d03.h(e);
                    SharedPreferences.Editor edit = GlobalConfig.getGenericSharedPrefs().edit();
                    edit.putString("music_bar_last_play_data", h);
                    edit.apply();
                    Result.m508constructorimpl(dd8.a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    Result.m508constructorimpl(c.a(th));
                }
            }
            Long l = null;
            if (e != null) {
                str = e.getFilePath();
            } else {
                str = null;
            }
            if (e != null) {
                l = e.getPos();
            }
            ProductionEnv.d("MusicBarViewModel", "保存最后播放文件路径:" + str + ", 进度:" + l);
        }

        public final MusicBarData e(MediaMetadataCompat mediaMetadataCompat, PlaybackStateCompat playbackStateCompat, MusicBarDataFrom musicBarDataFrom) {
            int i;
            String h;
            String str;
            Integer num;
            CharSequence title;
            Long m;
            cr3.f(musicBarDataFrom, "from");
            if (mediaMetadataCompat != null && (m = yl4.m(mediaMetadataCompat)) != null) {
                i = (int) m.longValue();
            } else {
                i = 0;
            }
            Long l = null;
            if (mediaMetadataCompat == null || (h = yl4.h(mediaMetadataCompat)) == null) {
                return null;
            }
            MediaDescriptionCompat t = yl4.t(mediaMetadataCompat);
            if (t != null && (title = t.getTitle()) != null) {
                str = title.toString();
            } else {
                str = null;
            }
            String j = yl4.j(mediaMetadataCompat);
            if (playbackStateCompat != null) {
                num = Integer.valueOf(playbackStateCompat.getState());
            } else {
                num = null;
            }
            if (playbackStateCompat != null) {
                l = Long.valueOf(playbackStateCompat.getPosition());
            }
            return new MusicBarData(h, i, j, str, num, l, musicBarDataFrom, false, 128, null);
        }

        public final void f() {
            if (MusicBarViewModel.g.f() == MusicBarMode.HIDE) {
                MusicBarViewModel.g.m(MusicBarMode.SHOW);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    static {
        cz4 cz4Var = new cz4(MusicBarMode.HIDE);
        g = cz4Var;
        h = cz4Var;
    }

    public static /* synthetic */ void f0(MusicBarViewModel musicBarViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        musicBarViewModel.e0(z);
    }

    public final void W() {
        DownloadData downloadData;
        LiveData x0;
        yt1 yt1Var;
        List b2;
        Object obj;
        MusicBarData musicBarData = (MusicBarData) this.c.getValue();
        if (musicBarData != null) {
            DownloadedTaskViewModel downloadedTaskViewModel = this.b;
            if (downloadedTaskViewModel != null && (x0 = downloadedTaskViewModel.x0()) != null && (yt1Var = (yt1) x0.f()) != null && (b2 = yt1Var.b()) != null) {
                Iterator it2 = b2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        if (wq7.y(((DownloadData) obj).e(), musicBarData.getFilePath(), false, 2, null)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                downloadData = (DownloadData) obj;
            } else {
                downloadData = null;
            }
            if (downloadData == null) {
                ProductionEnv.d("MusicBarViewModel", "当前播放文件被删除，更新数据");
                j0(null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.snaptube.premium.preview.bar.MusicBarViewModel$getLastPlayData$1
            if (r0 == 0) goto L13
            r0 = r6
            com.snaptube.premium.preview.bar.MusicBarViewModel$getLastPlayData$1 r0 = (com.snaptube.premium.preview.bar.MusicBarViewModel$getLastPlayData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.preview.bar.MusicBarViewModel$getLastPlayData$1 r0 = new com.snaptube.premium.preview.bar.MusicBarViewModel$getLastPlayData$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.snaptube.premium.preview.bar.MusicBarViewModel r0 = (com.snaptube.premium.preview.bar.MusicBarViewModel) r0
            kotlin.c.b(r6)
            goto L4e
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.c.b(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = o.nn1.a()
            com.snaptube.premium.preview.bar.MusicBarViewModel$getLastPlayData$result$1 r2 = new com.snaptube.premium.preview.bar.MusicBarViewModel$getLastPlayData$result$1
            r2.<init>(r4)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = o.xd0.g(r6, r2, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r0 = r5
        L4e:
            com.snaptube.premium.preview.bar.MusicBarData r6 = (com.snaptube.premium.preview.bar.MusicBarData) r6
            if (r6 == 0) goto L57
            java.lang.String r1 = r6.getFilePath()
            goto L58
        L57:
            r1 = r4
        L58:
            boolean r0 = r0.d0(r1)
            if (r0 == 0) goto L60
            r4 = r6
            goto L67
        L60:
            java.lang.String r6 = "MusicBarViewModel"
            java.lang.String r0 = "最近播放文件为空，因为最近播放文件不在当前下载列表中"
            com.snaptube.util.ProductionEnv.d(r6, r0)
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.bar.MusicBarViewModel.X(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final hz4 Z() {
        return this.c;
    }

    public final LocalPlaybackViewModel b0() {
        LocalPlaybackViewModel localPlaybackViewModel = this.a;
        if (localPlaybackViewModel != null) {
            return localPlaybackViewModel;
        }
        cr3.w("playbackViewModel");
        return null;
    }

    public final boolean d0(String str) {
        List list;
        LiveData x0;
        yt1 yt1Var;
        DownloadedTaskViewModel downloadedTaskViewModel = this.b;
        Object obj = null;
        if (downloadedTaskViewModel != null && (x0 = downloadedTaskViewModel.x0()) != null && (yt1Var = (yt1) x0.f()) != null) {
            list = yt1Var.b();
        } else {
            list = null;
        }
        if ((list == null || list.isEmpty()) && str != null && str.length() != 0) {
            return true;
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (cr3.a(str, ((DownloadData) next).e())) {
                    obj = next;
                    break;
                }
            }
            obj = (DownloadData) obj;
        }
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final void e0(boolean z) {
        zd0.d(it8.a(this), nn1.c(), null, new MusicBarViewModel$loadLastPlayFile$1(this, z, null), 2, null);
    }

    public final void g0(j24 j24Var) {
        LiveData playbackState;
        LiveData metadata;
        cr3.f(j24Var, "lifecycleOwner");
        yb3 j0 = b0().j0();
        if (j0 != null && (metadata = j0.getMetadata()) != null) {
            metadata.i(j24Var, new b(new vu2() { // from class: com.snaptube.premium.preview.bar.MusicBarViewModel$observeEvent$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((MediaMetadataCompat) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable MediaMetadataCompat mediaMetadataCompat) {
                    String str;
                    LiveData metadata2;
                    MediaMetadataCompat mediaMetadataCompat2;
                    yb3 j02 = MusicBarViewModel.this.b0().j0();
                    String h2 = (j02 == null || (metadata2 = j02.getMetadata()) == null || (mediaMetadataCompat2 = (MediaMetadataCompat) metadata2.f()) == null) ? null : yl4.h(mediaMetadataCompat2);
                    str = MusicBarViewModel.this.e;
                    if (!cr3.a(str, h2)) {
                        MusicBarViewModel.this.e = h2;
                        MusicBarViewModel.this.b0().J0();
                    }
                    if (h2 == null) {
                        ProductionEnv.d("MusicBarViewModel", "当前 meta 文件路径为空，重新加载");
                        MusicBarViewModel.this.e0(true);
                    }
                }
            }));
        }
        yb3 j02 = b0().j0();
        if (j02 != null && (playbackState = j02.getPlaybackState()) != null) {
            playbackState.i(j24Var, new b(new vu2() { // from class: com.snaptube.premium.preview.bar.MusicBarViewModel$observeEvent$2
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PlaybackStateCompat) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable PlaybackStateCompat playbackStateCompat) {
                    MusicBarData musicBarData;
                    LiveData metadata2;
                    LiveData metadata3;
                    MediaMetadataCompat mediaMetadataCompat;
                    LiveData metadata4;
                    MediaMetadataCompat mediaMetadataCompat2;
                    MediaDescriptionCompat t;
                    LiveData metadata5;
                    MediaMetadataCompat mediaMetadataCompat3;
                    LiveData metadata6;
                    MediaMetadataCompat mediaMetadataCompat4;
                    LiveData metadata7;
                    MediaMetadataCompat mediaMetadataCompat5;
                    yb3 j03 = MusicBarViewModel.this.b0().j0();
                    boolean q = (j03 == null || (metadata7 = j03.getMetadata()) == null || (mediaMetadataCompat5 = (MediaMetadataCompat) metadata7.f()) == null) ? false : yl4.q(mediaMetadataCompat5);
                    yb3 j04 = MusicBarViewModel.this.b0().j0();
                    MediaMetadataCompat mediaMetadataCompat6 = null;
                    String h2 = (j04 == null || (metadata6 = j04.getMetadata()) == null || (mediaMetadataCompat4 = (MediaMetadataCompat) metadata6.f()) == null) ? null : yl4.h(mediaMetadataCompat4);
                    yb3 j05 = MusicBarViewModel.this.b0().j0();
                    Long m = (j05 == null || (metadata5 = j05.getMetadata()) == null || (mediaMetadataCompat3 = (MediaMetadataCompat) metadata5.f()) == null) ? null : yl4.m(mediaMetadataCompat3);
                    yb3 j06 = MusicBarViewModel.this.b0().j0();
                    CharSequence title = (j06 == null || (metadata4 = j06.getMetadata()) == null || (mediaMetadataCompat2 = (MediaMetadataCompat) metadata4.f()) == null || (t = yl4.t(mediaMetadataCompat2)) == null) ? null : t.getTitle();
                    yb3 j07 = MusicBarViewModel.this.b0().j0();
                    String j = (j07 == null || (metadata3 = j07.getMetadata()) == null || (mediaMetadataCompat = (MediaMetadataCompat) metadata3.f()) == null) ? null : yl4.j(mediaMetadataCompat);
                    Integer valueOf = playbackStateCompat != null ? Integer.valueOf(playbackStateCompat.getState()) : null;
                    Long valueOf2 = playbackStateCompat != null ? Long.valueOf(playbackStateCompat.getPosition()) : null;
                    ProductionEnv.d("MusicBarViewModel", "当前播放是否保险箱文件: " + q);
                    ProductionEnv.d("MusicBarViewModel", "当前文件路径: " + h2);
                    ProductionEnv.d("MusicBarViewModel", "当前文件类型: " + m);
                    ProductionEnv.d("MusicBarViewModel", "当前文件名: " + ((Object) title));
                    ProductionEnv.d("MusicBarViewModel", "当前 IconUrl: " + j);
                    ProductionEnv.d("MusicBarViewModel", "当前播放状态: " + valueOf + ", 进度：" + valueOf2);
                    if (h2 == null) {
                        MusicBarViewModel.this.d = null;
                    } else {
                        MusicBarViewModel musicBarViewModel = MusicBarViewModel.this;
                        MusicBarViewModel.a aVar = MusicBarViewModel.f;
                        yb3 j08 = musicBarViewModel.b0().j0();
                        if (j08 != null && (metadata2 = j08.getMetadata()) != null) {
                            mediaMetadataCompat6 = (MediaMetadataCompat) metadata2.f();
                        }
                        musicBarViewModel.d = aVar.e(mediaMetadataCompat6, playbackStateCompat, MusicBarDataFrom.PLAY);
                    }
                    if (q) {
                        ProductionEnv.d("MusicBarViewModel", "当前播放文件是保险箱文件，置空重新加载");
                        MusicBarViewModel.this.e0(true);
                        return;
                    }
                    MusicBarViewModel musicBarViewModel2 = MusicBarViewModel.this;
                    musicBarData = musicBarViewModel2.d;
                    musicBarViewModel2.j0(musicBarData);
                }
            }));
        }
    }

    public final void h0(DownloadedTaskViewModel downloadedTaskViewModel) {
        this.b = downloadedTaskViewModel;
    }

    public final void i0(LocalPlaybackViewModel localPlaybackViewModel) {
        cr3.f(localPlaybackViewModel, "<set-?>");
        this.a = localPlaybackViewModel;
    }

    public final void j0(MusicBarData musicBarData) {
        MusicBarData musicBarData2 = (MusicBarData) this.c.getValue();
        if (musicBarData == null || musicBarData2 == null || !musicBarData2.isValid() || musicBarData.getFrom().ordinal() <= musicBarData2.getFrom().ordinal()) {
            this.c.setValue(musicBarData);
        }
    }
}
