package o;

import android.content.Intent;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.preview.log.PreviewTracker;
/* loaded from: classes3.dex */
public class nn4 {

    /* loaded from: classes3.dex */
    public class a extends rb7 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(Long l) {
            ReportPropertyBuilder.e().setEventName("Click").setAction(this.a).setProperty("from", "online_music_notification_bar").setProperty("video_count", l).reportEvent();
        }
    }

    public static void a(Intent intent, boolean z) {
        if (intent == null || !intent.getBooleanExtra("is_from_notification", false)) {
            return;
        }
        if (z) {
            b("click_notification_bar", null);
        } else {
            c("click_notification_bar");
        }
    }

    public static void b(String str, MediaMetadataCompat mediaMetadataCompat) {
        boolean z;
        String str2;
        String str3;
        if (mediaMetadataCompat != null) {
            z = yl4.q(mediaMetadataCompat);
        } else {
            z = false;
        }
        PreviewTracker c = PreviewTracker.a(str).c("offline_music_notification_bar");
        if (z) {
            str2 = "vault_music";
        } else {
            str2 = "myfiles_download";
        }
        PreviewTracker e = c.g(str2).e(mediaMetadataCompat);
        if (TextUtils.equals(str, "click_pause")) {
            str3 = "manual";
        } else {
            str3 = null;
        }
        e.j(str3).i();
    }

    public static void c(String str) {
        OnlineMediaQueueManager.a.B().g(gn6.d()).v0(new a(str));
    }
}
