package com.snaptube.premium.minibar;

import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.minibar.MiniBarReportUtilsKt;
import java.util.HashMap;
import java.util.Map;
import o.ca8;
import o.cr3;
import o.dd8;
import o.nf3;
import o.pu6;
import o.sh5;
import o.vu2;
import o.w3;
/* loaded from: classes4.dex */
public abstract class MiniBarReportUtilsKt {
    public static final void e(final String str, String str2, Map map) {
        final HashMap hashMap = new HashMap();
        hashMap.putAll(map);
        hashMap.put("from", str2);
        rx.c x0 = OnlineMediaQueueManager.a.B().x0(pu6.d());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.minibar.MiniBarReportUtilsKt$clickTrack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Long) obj);
                return dd8.a;
            }

            public final void invoke(Long l) {
                HashMap<String, Object> hashMap2 = hashMap;
                cr3.e(l, "it");
                hashMap2.put("video_count", l);
                new ReportPropertyBuilder().setEventName("Click").setAction(str).b(hashMap).reportEvent();
            }
        };
        x0.r0(new w3() { // from class: o.it4
            @Override // o.w3
            public final void call(Object obj) {
                MiniBarReportUtilsKt.g(vu2.this, obj);
            }
        });
    }

    public static /* synthetic */ void f(String str, String str2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = new HashMap();
        }
        e(str, str2, map);
    }

    public static final void g(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void h() {
        rx.c x0 = OnlineMediaQueueManager.a.B().x0(pu6.d());
        final MiniBarReportUtilsKt$trackJumpDetailClick$1 miniBarReportUtilsKt$trackJumpDetailClick$1 = new vu2() { // from class: com.snaptube.premium.minibar.MiniBarReportUtilsKt$trackJumpDetailClick$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Long) obj);
                return dd8.a;
            }

            public final void invoke(Long l) {
                new ReportPropertyBuilder().setEventName("Click").setAction("online_playback.click_video").setProperty("position_source", "music_background_playlist").setProperty("video_count", l).reportEvent();
            }
        };
        x0.r0(new w3() { // from class: o.ht4
            @Override // o.w3
            public final void call(Object obj) {
                MiniBarReportUtilsKt.i(vu2.this, obj);
            }
        });
    }

    public static final void i(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void j(String str) {
        cr3.f(str, "action");
        new ReportPropertyBuilder().setEventName("Click").setAction(str).reportEvent();
    }

    public static final void k() {
        f("click_music_background_playlist_bubble_close", "music_background_playlist_bubble", null, 4, null);
    }

    public static final void l(boolean z) {
        String str;
        nf3 action = new ReportPropertyBuilder().setEventName("Click").setAction("click_music_background_playlist_bubble_expand");
        if (z) {
            str = "manual";
        } else {
            str = "auto";
        }
        action.setProperty("trigger_tag", str).reportEvent();
    }

    public static final void m() {
        if (!c.a.m()) {
            rx.c x0 = OnlineMediaQueueManager.a.B().x0(pu6.d());
            final MiniBarReportUtilsKt$trackMinibarExposure$1 miniBarReportUtilsKt$trackMinibarExposure$1 = new vu2() { // from class: com.snaptube.premium.minibar.MiniBarReportUtilsKt$trackMinibarExposure$1
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Long) obj);
                    return dd8.a;
                }

                public final void invoke(Long l) {
                    new ReportPropertyBuilder().setEventName("Exposure").setAction("music_background_playlist_bubble").reportEvent();
                }
            };
            x0.r0(new w3() { // from class: o.ft4
                @Override // o.w3
                public final void call(Object obj) {
                    MiniBarReportUtilsKt.n(vu2.this, obj);
                }
            });
        }
    }

    public static final void n(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void o() {
        f("click_pause", "music_background_playlist_bubble", null, 4, null);
    }

    public static final void p() {
        f("click_play", "music_background_playlist_bubble", null, 4, null);
    }

    public static final void q() {
        f("click_music_background_playlist_bubble_playlist", "music_background_playlist_bubble", null, 4, null);
    }

    public static final void r(String str, String str2, String str3, String str4, float f) {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_add_music_background_playlist").setProperty("title", str).setProperty("content_id", str2).setProperty("position_source", str3).setProperty("content_url", str4).setProperty("process_duration", Float.valueOf(f)).reportEvent();
    }

    public static final void s(sh5 sh5Var) {
        cr3.f(sh5Var, "media");
        new ReportPropertyBuilder().setEventName("Click").setAction("click_music_background_playlist_delete").setProperty("position_source", "music_background_playlist").b(kotlin.collections.d.i(ca8.a("title", sh5Var.n()), ca8.a("content_id", sh5Var.j()), ca8.a("content_url", sh5Var.l()))).reportEvent();
    }

    public static final void t() {
        rx.c x0 = OnlineMediaQueueManager.a.B().x0(pu6.d());
        final MiniBarReportUtilsKt$trackPlayListItemClick$1 miniBarReportUtilsKt$trackPlayListItemClick$1 = new vu2() { // from class: com.snaptube.premium.minibar.MiniBarReportUtilsKt$trackPlayListItemClick$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Long) obj);
                return dd8.a;
            }

            public final void invoke(Long l) {
                new ReportPropertyBuilder().setEventName("Click").setAction("online_playback.click_audio").setProperty("position_source", "music_background_playlist").setProperty("video_count", l).reportEvent();
            }
        };
        x0.r0(new w3() { // from class: o.gt4
            @Override // o.w3
            public final void call(Object obj) {
                MiniBarReportUtilsKt.u(vu2.this, obj);
            }
        });
    }

    public static final void u(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void v() {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_music_background_playlist_play_all").setProperty("position_source", "music_background_playlist").reportEvent();
    }
}
