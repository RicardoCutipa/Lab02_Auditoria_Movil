package com.snaptube.premium.preview.log;

import android.support.v4.media.MediaMetadataCompat;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.preview.bar.MusicBarData;
import java.util.HashMap;
import o.cr3;
import o.dd8;
import o.di2;
import o.i14;
import o.m36;
import o.nf1;
import o.nf3;
import o.tu2;
import o.vu2;
import o.yz3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class PreviewTracker {
    public static final a b = new a(null);
    public final i14 a = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$builder$2
        @Override // o.tu2
        @NotNull
        public final ReportPropertyBuilder invoke() {
            return new ReportPropertyBuilder();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final PreviewTracker a(String str) {
            PreviewTracker previewTracker = new PreviewTracker();
            previewTracker.d().setEventName("Click");
            previewTracker.d().setAction(str);
            return previewTracker;
        }

        public final PreviewTracker b(String str, boolean z) {
            String str2;
            PreviewTracker previewTracker = new PreviewTracker();
            previewTracker.d().setEventName("Exposure");
            previewTracker.d().setAction(str);
            if (z) {
                str2 = "private";
            } else {
                str2 = "public";
            }
            previewTracker.b(str2);
            return previewTracker;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final PreviewTracker a(String str) {
        return b.a(str);
    }

    public final PreviewTracker b(final String str) {
        cr3.f(str, "contentType");
        return m36.a(this, new vu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$contentType$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((nf3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull nf3 nf3Var) {
                cr3.f(nf3Var, "$this$buildProperty");
                nf3Var.setProperty("content_type", str);
            }
        });
    }

    public final PreviewTracker c(final String str) {
        return m36.a(this, new vu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$from$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((nf3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull nf3 nf3Var) {
                cr3.f(nf3Var, "$this$buildProperty");
                nf3Var.setProperty("from", str);
            }
        });
    }

    public final nf3 d() {
        return (nf3) this.a.getValue();
    }

    public final PreviewTracker e(final MediaMetadataCompat mediaMetadataCompat) {
        return m36.a(this, new vu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$metadataProperties$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((nf3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull nf3 nf3Var) {
                cr3.f(nf3Var, "$this$buildProperty");
                HashMap hashMap = new HashMap();
                b.a.a(hashMap, MediaMetadataCompat.this);
                nf3Var.b(hashMap);
            }
        });
    }

    public final PreviewTracker f(final MusicBarData musicBarData) {
        cr3.f(musicBarData, "musicBarData");
        return m36.a(this, new vu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$metadataProperties$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((nf3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull nf3 nf3Var) {
                cr3.f(nf3Var, "$this$buildProperty");
                HashMap hashMap = new HashMap();
                MusicBarData musicBarData2 = MusicBarData.this;
                hashMap.put("title", musicBarData2.getTitle());
                hashMap.put("is_installed_larkplayer", Boolean.valueOf(yz3.e()));
                hashMap.put("file_size", Long.valueOf(di2.H(musicBarData2.getFilePath()) / ((long) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)));
                nf3Var.b(hashMap);
            }
        });
    }

    public final PreviewTracker g(final String str) {
        return m36.a(this, new vu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$positionSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((nf3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull nf3 nf3Var) {
                cr3.f(nf3Var, "$this$buildProperty");
                nf3Var.setProperty("position_source", str);
            }
        });
    }

    public final PreviewTracker h(final String str, final Object obj) {
        cr3.f(str, "key");
        return m36.a(this, new vu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$property$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((nf3) obj2);
                return dd8.a;
            }

            public final void invoke(@NotNull nf3 nf3Var) {
                cr3.f(nf3Var, "$this$buildProperty");
                nf3Var.setProperty(str, obj);
            }
        });
    }

    public final void i() {
        d().reportEvent();
    }

    public final PreviewTracker j(final String str) {
        return m36.a(this, new vu2() { // from class: com.snaptube.premium.preview.log.PreviewTracker$triggerTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((nf3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull nf3 nf3Var) {
                cr3.f(nf3Var, "$this$buildProperty");
                nf3Var.setProperty("trigger_tag", str);
            }
        });
    }
}
