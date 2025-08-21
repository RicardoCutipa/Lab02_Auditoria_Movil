package o;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
/* loaded from: classes4.dex */
public abstract class eh5 {
    public static final MediaSessionCompat.QueueItem a(sh5 sh5Var, long j) {
        cr3.f(sh5Var, "<this>");
        MediaDescriptionCompat.Builder iconUri = new MediaDescriptionCompat.Builder().setMediaUri(Uri.parse(sh5Var.l())).setMediaId(sh5Var.j()).setTitle(sh5Var.n()).setSubtitle(sh5Var.g()).setIconUri(Uri.parse(sh5Var.f()));
        Bundle bundle = new Bundle();
        bundle.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, sh5Var.h());
        bundle.putLong("online_media_size", sh5Var.m());
        bundle.putString("online_media_cache_key", sh5Var.e());
        return new MediaSessionCompat.QueueItem(iconUri.setExtras(bundle).build(), j);
    }

    public static final VideoPlayInfo b(MediaSessionCompat.QueueItem queueItem) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        CharSequence subtitle;
        Uri iconUri;
        CharSequence title;
        Uri mediaUri;
        Uri mediaUri2;
        cr3.f(queueItem, "<this>");
        VideoPlayInfo videoPlayInfo = new VideoPlayInfo();
        MediaDescriptionCompat description = queueItem.getDescription();
        String str6 = null;
        if (description != null && (mediaUri2 = description.getMediaUri()) != null) {
            str = mediaUri2.toString();
        } else {
            str = null;
        }
        videoPlayInfo.videoUrl = str;
        VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
        MediaDescriptionCompat description2 = queueItem.getDescription();
        if (description2 != null && (mediaUri = description2.getMediaUri()) != null) {
            str2 = mediaUri.toString();
        } else {
            str2 = null;
        }
        videoDetailInfo.n = str2;
        MediaDescriptionCompat description3 = queueItem.getDescription();
        if (description3 != null && (title = description3.getTitle()) != null) {
            str3 = title.toString();
        } else {
            str3 = null;
        }
        videoDetailInfo.l = str3;
        MediaDescriptionCompat description4 = queueItem.getDescription();
        if (description4 != null && (iconUri = description4.getIconUri()) != null) {
            str4 = iconUri.toString();
        } else {
            str4 = null;
        }
        videoDetailInfo.q = str4;
        MediaDescriptionCompat description5 = queueItem.getDescription();
        if (description5 != null && (subtitle = description5.getSubtitle()) != null) {
            str5 = subtitle.toString();
        } else {
            str5 = null;
        }
        videoDetailInfo.k = str5;
        Bundle extras = queueItem.getDescription().getExtras();
        if (extras != null) {
            str6 = extras.getString("query_from");
        }
        videoDetailInfo.Q = str6;
        videoPlayInfo.videoDetailInfo = videoDetailInfo;
        videoPlayInfo.setAudio(true);
        return videoPlayInfo;
    }
}
