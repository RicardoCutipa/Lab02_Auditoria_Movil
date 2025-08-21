package com.snaptube.premium.lyric;

import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.lyric.LyricManager;
import com.snaptube.premium.lyric.SongEntity;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.cr3;
import o.dd8;
import o.gb9;
import o.mg4;
import o.pu2;
import o.ru0;
import o.uu0;
import o.vh7;
import o.vu2;
import o.w3;
import o.wh7;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes4.dex */
public final class LyricManager {
    public static final LyricManager a = new LyricManager();
    public static final int b = 50;

    public static final c E(final SongEntity songEntity, final TaskInfo taskInfo, final boolean z) {
        c O = c.O(songEntity);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$createLyricTask$1
            {
                super(1);
            }

            @Override // o.vu2
            public final Boolean invoke(SongEntity songEntity2) {
                List<Lyric> lyrics = songEntity2.getLyrics();
                return Boolean.valueOf((lyrics == null || lyrics.isEmpty() || wh7.h(TaskInfo.this)) ? false : true);
            }
        };
        c C = O.C(new pu2() { // from class: o.cf4
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean G;
                G = LyricManager.G(vu2.this, obj);
                return G;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$createLyricTask$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SongEntity) obj);
                return dd8.a;
            }

            public final void invoke(SongEntity songEntity2) {
                TaskInfo e0;
                SongEntity songEntity3 = SongEntity.this;
                TaskInfo.ContentType contentType = taskInfo.B;
                cr3.e(contentType, "taskInfo.contentType2");
                String b2 = wh7.b(songEntity3, contentType, taskInfo.i());
                ProductionEnv.d("LyricManager", "generateLyricFilePath filePath = " + b2);
                e0 = LyricManager.a.e0(SongEntity.this, b2, z);
                TaskInfoDBUtils.j(e0, null);
            }
        };
        c w = C.w(new w3() { // from class: o.df4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.H(vu2.this, obj);
            }
        });
        cr3.e(w, "songEntity: SongEntity,\n…ntity(task, null)\n      }");
        return w;
    }

    public static final c F(final SongEntity songEntity, final String str, final boolean z) {
        cr3.f(songEntity, "songEntity");
        cr3.f(str, "vId");
        c O = c.O(songEntity);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$createLyricTask$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final Boolean invoke(SongEntity songEntity2) {
                List<Lyric> lyrics = songEntity2.getLyrics();
                return Boolean.valueOf((lyrics == null || lyrics.isEmpty() || wh7.j(str)) ? false : true);
            }
        };
        c C = O.C(new pu2() { // from class: o.ze4
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean I;
                I = LyricManager.I(vu2.this, obj);
                return I;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$createLyricTask$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SongEntity) obj);
                return dd8.a;
            }

            public final void invoke(SongEntity songEntity2) {
                TaskInfo e0;
                e0 = LyricManager.a.e0(SongEntity.this, wh7.g(str), z);
                TaskInfoDBUtils.j(e0, null);
            }
        };
        c w = C.w(new w3() { // from class: o.bf4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.J(vu2.this, obj);
            }
        });
        cr3.e(w, "songEntity: SongEntity, …ntity(task, null)\n      }");
        return w;
    }

    public static final Boolean G(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final void H(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final Boolean I(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final void J(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final c K(List list, final boolean z) {
        cr3.f(list, "urls");
        c I = c.I(list);
        final LyricManager$downloadLyricByUrls$1 lyricManager$downloadLyricByUrls$1 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$downloadLyricByUrls$1
            @Override // o.vu2
            public final Boolean invoke(String str) {
                return Boolean.valueOf(gb9.p(str));
            }
        };
        c C = I.C(new pu2() { // from class: o.te4
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean L;
                L = LyricManager.L(vu2.this, obj);
                return L;
            }
        });
        final LyricManager$downloadLyricByUrls$2 lyricManager$downloadLyricByUrls$2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$downloadLyricByUrls$2
            @Override // o.vu2
            @Nullable
            public final String invoke(String str) {
                return gb9.s(str);
            }
        };
        c S = C.S(new pu2() { // from class: o.ue4
            @Override // o.pu2
            public final Object call(Object obj) {
                String M;
                M = LyricManager.M(vu2.this, obj);
                return M;
            }
        });
        final LyricManager$downloadLyricByUrls$3 lyricManager$downloadLyricByUrls$3 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$downloadLyricByUrls$3
            @Override // o.vu2
            public final Boolean invoke(@Nullable String str) {
                return Boolean.valueOf(str == null || !wh7.j(str));
            }
        };
        c O0 = S.C(new pu2() { // from class: o.ve4
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean N;
                N = LyricManager.N(vu2.this, obj);
                return N;
            }
        }).O0();
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$downloadLyricByUrls$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final c<? extends List<SongEntity>> invoke(List<String> list2) {
                c<? extends List<SongEntity>> X;
                cr3.e(list2, "it");
                X = LyricManager.X(list2, z);
                return X;
            }
        };
        c F = O0.F(new pu2() { // from class: o.we4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c O;
                O = LyricManager.O(vu2.this, obj);
                return O;
            }
        });
        final LyricManager$downloadLyricByUrls$5 lyricManager$downloadLyricByUrls$5 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$downloadLyricByUrls$5
            @Override // o.vu2
            public final c<? extends SongEntity> invoke(List<SongEntity> list2) {
                return c.I(list2);
            }
        };
        c F2 = F.F(new pu2() { // from class: o.xe4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c P;
                P = LyricManager.P(vu2.this, obj);
                return P;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$downloadLyricByUrls$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final SongEntity invoke(SongEntity songEntity) {
                String youtubeId = songEntity.getYoutubeId();
                if (youtubeId != null) {
                    boolean z2 = z;
                    LyricManager lyricManager = LyricManager.a;
                    cr3.e(songEntity, "song");
                    lyricManager.S(songEntity, youtubeId, z2);
                }
                return songEntity;
            }
        };
        c O02 = F2.S(new pu2() { // from class: o.ye4
            @Override // o.pu2
            public final Object call(Object obj) {
                SongEntity Q;
                Q = LyricManager.Q(vu2.this, obj);
                return Q;
            }
        }).O0();
        cr3.e(O02, "isSilently: Boolean): Ob…g\n      }\n      .toList()");
        return O02;
    }

    public static final Boolean L(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final String M(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (String) vu2Var.invoke(obj);
    }

    public static final Boolean N(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final c O(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final c P(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final SongEntity Q(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (SongEntity) vu2Var.invoke(obj);
    }

    public static final void T() {
        if (Config.d()) {
            SongSlientlyWorker.d.a();
        }
    }

    public static final c U(TaskInfo taskInfo, boolean z) {
        cr3.f(taskInfo, "taskInfo");
        if (!wh7.h(taskInfo)) {
            c Y = Y(uu0.d(taskInfo), z);
            final LyricManager$fetchSongInfoAndDownloadMeta$1 lyricManager$fetchSongInfoAndDownloadMeta$1 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$fetchSongInfoAndDownloadMeta$1
                @Override // o.vu2
                public final Boolean invoke(List<SongEntity> list) {
                    return Boolean.valueOf(!(list == null || list.isEmpty()));
                }
            };
            c C = Y.C(new pu2() { // from class: o.ef4
                @Override // o.pu2
                public final Object call(Object obj) {
                    Boolean V;
                    V = LyricManager.V(vu2.this, obj);
                    return V;
                }
            });
            final LyricManager$fetchSongInfoAndDownloadMeta$2 lyricManager$fetchSongInfoAndDownloadMeta$2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$fetchSongInfoAndDownloadMeta$2
                @Override // o.vu2
                public final SongEntity invoke(List<SongEntity> list) {
                    return list.get(0);
                }
            };
            c S = C.S(new pu2() { // from class: o.ff4
                @Override // o.pu2
                public final Object call(Object obj) {
                    SongEntity W;
                    W = LyricManager.W(vu2.this, obj);
                    return W;
                }
            });
            cr3.e(S, "{\n      fetchSongsInfoAn…     .map { it[0] }\n    }");
            return S;
        }
        c A = c.A();
        cr3.e(A, "{\n      Observable.empty()\n    }");
        return A;
    }

    public static final Boolean V(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final SongEntity W(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (SongEntity) vu2Var.invoke(obj);
    }

    public static final c X(List list, boolean z) {
        return LyricRepository.a.e(list, z);
    }

    public static final c Y(final List list, final boolean z) {
        c I = c.I(list);
        final LyricManager$fetchSongsInfoAndDownloadMeta$1 lyricManager$fetchSongsInfoAndDownloadMeta$1 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$fetchSongsInfoAndDownloadMeta$1
            @Override // o.vu2
            @Nullable
            public final String invoke(TaskInfo taskInfo) {
                return gb9.s(taskInfo.n());
            }
        };
        c S = I.S(new pu2() { // from class: o.mf4
            @Override // o.pu2
            public final Object call(Object obj) {
                String Z;
                Z = LyricManager.Z(vu2.this, obj);
                return Z;
            }
        });
        final LyricManager$fetchSongsInfoAndDownloadMeta$2 lyricManager$fetchSongsInfoAndDownloadMeta$2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$fetchSongsInfoAndDownloadMeta$2
            @Override // o.vu2
            public final Boolean invoke(@Nullable String str) {
                return Boolean.valueOf(!TextUtils.isEmpty(str));
            }
        };
        c O0 = S.C(new pu2() { // from class: o.nf4
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean a0;
                a0 = LyricManager.a0(vu2.this, obj);
                return a0;
            }
        }).O0();
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$fetchSongsInfoAndDownloadMeta$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final c<? extends List<SongEntity>> invoke(List<String> list2) {
                c<? extends List<SongEntity>> X;
                cr3.e(list2, "it");
                X = LyricManager.X(list2, z);
                return X;
            }
        };
        c F = O0.F(new pu2() { // from class: o.qe4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c b0;
                b0 = LyricManager.b0(vu2.this, obj);
                return b0;
            }
        });
        final LyricManager$fetchSongsInfoAndDownloadMeta$4 lyricManager$fetchSongsInfoAndDownloadMeta$4 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$fetchSongsInfoAndDownloadMeta$4
            @Override // o.vu2
            public final c<? extends SongEntity> invoke(List<SongEntity> list2) {
                return c.I(list2);
            }
        };
        c F2 = F.F(new pu2() { // from class: o.re4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c c0;
                c0 = LyricManager.c0(vu2.this, obj);
                return c0;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$fetchSongsInfoAndDownloadMeta$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // o.vu2
            public final SongEntity invoke(SongEntity songEntity) {
                Object obj;
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (cr3.a(gb9.s(((TaskInfo) obj).n()), songEntity.getYoutubeId())) {
                        break;
                    }
                }
                TaskInfo taskInfo = (TaskInfo) obj;
                if (taskInfo != null) {
                    boolean z2 = z;
                    LyricManager lyricManager = LyricManager.a;
                    cr3.e(songEntity, "song");
                    lyricManager.R(songEntity, taskInfo, z2);
                }
                return songEntity;
            }
        };
        c O02 = F2.S(new pu2() { // from class: o.se4
            @Override // o.pu2
            public final Object call(Object obj) {
                SongEntity d0;
                d0 = LyricManager.d0(vu2.this, obj);
                return d0;
            }
        }).O0();
        cr3.e(O02, "taskInfos: List<TaskInfo…g\n      }\n      .toList()");
        return O02;
    }

    public static final String Z(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (String) vu2Var.invoke(obj);
    }

    public static final Boolean a0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final c b0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final c c0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final SongEntity d0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (SongEntity) vu2Var.invoke(obj);
    }

    public static final int f0() {
        return b;
    }

    public static final void g0(List list) {
        cr3.f(list, "taksInfos");
        int size = list.size();
        ProductionEnv.d("LyricManager", "handleMetaDataSync start " + size);
        c I = c.I(list);
        final LyricManager$handleMetaDataSync$1 lyricManager$handleMetaDataSync$1 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$handleMetaDataSync$1
            @Override // o.vu2
            public final Boolean invoke(TaskInfo taskInfo) {
                boolean z;
                if (gb9.p(taskInfo.n())) {
                    cr3.e(taskInfo, "it");
                    if (!wh7.h(taskInfo)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        };
        c O0 = I.C(new pu2() { // from class: o.gf4
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean j0;
                j0 = LyricManager.j0(vu2.this, obj);
                return j0;
            }
        }).O0();
        final LyricManager$handleMetaDataSync$2 lyricManager$handleMetaDataSync$2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$handleMetaDataSync$2
            @Override // o.vu2
            public final c<? extends List<SongEntity>> invoke(List<TaskInfo> list2) {
                c<? extends List<SongEntity>> Y;
                if (list2.isEmpty()) {
                    return c.O(new ArrayList());
                }
                cr3.e(list2, "it");
                Y = LyricManager.Y(list2, true);
                return Y;
            }
        };
        c F = O0.F(new pu2() { // from class: o.hf4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c k0;
                k0 = LyricManager.k0(vu2.this, obj);
                return k0;
            }
        });
        final LyricManager$handleMetaDataSync$3 lyricManager$handleMetaDataSync$3 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$handleMetaDataSync$3
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(List<SongEntity> list2) {
                int size2 = list2.size();
                ProductionEnv.d("LyricManager", "handleMetaDataSync end " + size2);
                Config.Z5(System.currentTimeMillis());
                cr3.e(list2, "it");
                vh7.b(list2);
            }
        };
        F.s0(new w3() { // from class: o.if4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.h0(vu2.this, obj);
            }
        }, new w3() { // from class: o.jf4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.i0((Throwable) obj);
            }
        });
    }

    public static final void h0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void i0(Throwable th) {
        Config.Z5(0L);
        ProductionEnv.w("LyricManager", "handleMetaDataSync Download Silently Failure " + th);
    }

    public static final Boolean j0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final c k0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final void n0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void o0(Throwable th) {
        ProductionEnv.logException("startDownloadLyric fail", th);
    }

    public static final void p0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void q0(Throwable th) {
        ProductionEnv.logException("startDownloadLyric vId fail", th);
    }

    public final void R(SongEntity songEntity, TaskInfo taskInfo, boolean z) {
        Lyric lyric;
        if (!ru0.c(songEntity.getLyrics())) {
            List<Lyric> lyrics = songEntity.getLyrics();
            if (lyrics != null) {
                lyric = lyrics.get(0);
            } else {
                lyric = null;
            }
            if (lyric != null) {
                lyric.setFileName(new File(taskInfo.i()).getName());
            }
            l0(songEntity, taskInfo, z);
        }
    }

    public final void S(SongEntity songEntity, String str, boolean z) {
        Lyric lyric;
        if (!ru0.c(songEntity.getLyrics())) {
            List<Lyric> lyrics = songEntity.getLyrics();
            if (lyrics != null) {
                lyric = lyrics.get(0);
            } else {
                lyric = null;
            }
            if (lyric != null) {
                lyric.setFileName(str);
            }
            m0(songEntity, str, z);
        }
    }

    public final TaskInfo e0(SongEntity songEntity, String str, boolean z) {
        Lyric lyric;
        String str2;
        String str3;
        List<Lyric> lyrics = songEntity.getLyrics();
        String str4 = null;
        if (lyrics == null || lyrics.isEmpty()) {
            return null;
        }
        List<Lyric> lyrics2 = songEntity.getLyrics();
        if (lyrics2 != null) {
            lyric = lyrics2.get(0);
        } else {
            lyric = null;
        }
        if (lyric != null) {
            str2 = lyric.getFileName();
        } else {
            str2 = null;
        }
        TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_LYRIC);
        taskInfo.k = str2;
        taskInfo.P(str);
        taskInfo.i = TaskInfo.TaskStatus.PENDING;
        taskInfo.x = false;
        taskInfo.w = mg4.d(str);
        taskInfo.r = DownloadInfo.ContentType.LYRIC;
        taskInfo.B = TaskInfo.ContentType.LYRIC;
        if (lyric != null) {
            str4 = lyric.getLyricUrl();
        }
        taskInfo.f487o = str4;
        taskInfo.V = "lyric";
        taskInfo.L("content_id", songEntity.getYoutubeId());
        if (songEntity.isPrivate()) {
            str3 = "private";
        } else {
            str3 = "public";
        }
        taskInfo.L("content_type", str3);
        taskInfo.L("is_mute", Boolean.valueOf(z));
        return taskInfo;
    }

    public final void l0(SongEntity songEntity, TaskInfo taskInfo, boolean z) {
        c E = E(songEntity, taskInfo, z);
        final LyricManager$startDownloadLyric$1 lyricManager$startDownloadLyric$1 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$startDownloadLyric$1
            public final void invoke(SongEntity songEntity2) {
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SongEntity) obj);
                return dd8.a;
            }
        };
        E.s0(new w3() { // from class: o.kf4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.n0(vu2.this, obj);
            }
        }, new w3() { // from class: o.lf4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.o0((Throwable) obj);
            }
        });
    }

    public final void m0(SongEntity songEntity, String str, boolean z) {
        c F = F(songEntity, str, z);
        final LyricManager$startDownloadLyric$3 lyricManager$startDownloadLyric$3 = new vu2() { // from class: com.snaptube.premium.lyric.LyricManager$startDownloadLyric$3
            public final void invoke(SongEntity songEntity2) {
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SongEntity) obj);
                return dd8.a;
            }
        };
        F.s0(new w3() { // from class: o.pe4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.p0(vu2.this, obj);
            }
        }, new w3() { // from class: o.af4
            @Override // o.w3
            public final void call(Object obj) {
                LyricManager.q0((Throwable) obj);
            }
        });
    }
}
