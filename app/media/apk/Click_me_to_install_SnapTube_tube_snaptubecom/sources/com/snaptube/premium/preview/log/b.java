package com.snaptube.premium.preview.log;

import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.snaptube.premium.files.downloaded.DownloadedTaskViewModel;
import com.snaptube.premium.vault.VaultModelImpl;
import java.util.Map;
import o.cr3;
import o.di2;
import o.gb9;
import o.nf1;
import o.yl4;
import o.yz3;
/* loaded from: classes4.dex */
public final class b {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Map map, MediaMetadataCompat mediaMetadataCompat) {
            CharSequence charSequence;
            long j;
            String h;
            String p;
            MediaDescriptionCompat t;
            cr3.f(map, "extras");
            String str = null;
            if (mediaMetadataCompat != null && (t = yl4.t(mediaMetadataCompat)) != null) {
                charSequence = t.getTitle();
            } else {
                charSequence = null;
            }
            map.put("title", charSequence);
            if (mediaMetadataCompat != null) {
                j = yl4.f(mediaMetadataCompat);
            } else {
                j = 0;
            }
            map.put("video_duration", Long.valueOf(j / 1000));
            map.put("is_installed_larkplayer", Boolean.valueOf(yz3.e()));
            if (mediaMetadataCompat != null) {
                str = yl4.b(mediaMetadataCompat);
            }
            map.put("editor", str);
            if (mediaMetadataCompat != null && (p = yl4.p(mediaMetadataCompat)) != null) {
                map.put("content_url", p);
                map.put("content_id", gb9.f(p));
            }
            if (mediaMetadataCompat != null && (h = yl4.h(mediaMetadataCompat)) != null) {
                map.put("file_size", Long.valueOf(di2.H(h) / ((long) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)));
            }
            if (mediaMetadataCompat != null && yl4.q(mediaMetadataCompat)) {
                VaultModelImpl.a aVar = VaultModelImpl.c;
                map.put("music_task_amount", Integer.valueOf(aVar.a()));
                map.put("video_task_amount", Integer.valueOf(aVar.b()));
                return;
            }
            DownloadedTaskViewModel.a aVar2 = DownloadedTaskViewModel.j;
            map.put("music_task_amount", Integer.valueOf(aVar2.b()));
            map.put("video_task_amount", Integer.valueOf(aVar2.c()));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
