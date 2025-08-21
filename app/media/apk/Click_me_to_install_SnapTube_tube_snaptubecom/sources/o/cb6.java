package o;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.media.model.IPlaylist;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class cb6 {

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ IPlaylist a;
        public final /* synthetic */ w3 b;

        public a(IPlaylist iPlaylist, w3 w3Var) {
            this.a = iPlaylist;
            this.b = w3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            List i = cb6.i(this.a);
            w3 w3Var = this.b;
            if (w3Var != null) {
                w3Var.call(i);
            }
        }
    }

    public static void a(IPlaylist iPlaylist, w3 w3Var) {
        o18.i(new a(iPlaylist, w3Var));
    }

    public static MediaSessionCompat.QueueItem b(qe3 qe3Var, long j) {
        MediaMetadataCompat.Builder f;
        MediaMetadataCompat build;
        MediaDescriptionCompat t;
        IMediaFile f2 = qe3Var.f();
        if (f2 == null || MediaUtil.k(f2.z()) || (f = f(qe3Var)) == null || (t = yl4.t((build = f.build()))) == null) {
            return null;
        }
        Bundle extras = t.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString(MediaMetadataCompat.METADATA_KEY_COMPILATION, yl4.h(build));
        extras.putLong("MEDIA_EXTRA_LAST_PLAYING_POS", qe3Var.g());
        extras.putInt("MEDIA_EXTRA_MEDIA_TYPE", f2.getMediaType());
        extras.putString("MEDIA_EXTRA_MEDIA_ART_URI", f2.U());
        return new MediaSessionCompat.QueueItem(new MediaDescriptionCompat.Builder().setDescription(t.getDescription()).setIconBitmap(t.getIconBitmap()).setIconUri(t.getIconUri()).setMediaId(t.getMediaId()).setExtras(extras).setSubtitle(t.getSubtitle()).setTitle(t.getTitle()).build(), j);
    }

    public static int c(Iterable iterable, long j) {
        Iterator it2 = iterable.iterator();
        int i = 0;
        while (it2.hasNext()) {
            if (j == ((MediaSessionCompat.QueueItem) it2.next()).getQueueId()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int d(Iterable iterable, Uri uri) {
        if (iterable != null && uri != null) {
            Iterator it2 = iterable.iterator();
            int i = 0;
            while (it2.hasNext()) {
                if (uri.equals(((MediaSessionCompat.QueueItem) it2.next()).getDescription().getMediaUri())) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public static int e(Iterable iterable, String str) {
        if (iterable != null && str != null) {
            Iterator it2 = iterable.iterator();
            int i = 0;
            while (it2.hasNext()) {
                if (str.equals(((MediaSessionCompat.QueueItem) it2.next()).getDescription().getMediaId())) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public static MediaMetadataCompat.Builder f(qe3 qe3Var) {
        long j;
        IMediaFile f = qe3Var.f();
        MediaMetadataCompat.Builder l = pm4.l(f);
        if (l != null) {
            l.putString(MediaMetadataCompat.METADATA_KEY_COMPILATION, f.z());
            if (f.t0()) {
                j = 1;
            } else {
                j = 0;
            }
            l.putLong("is_secret", j);
            l.putString(MediaMetadataCompat.METADATA_KEY_MEDIA_ID, qe3Var.getId());
        }
        return l;
    }

    public static MediaMetadataCompat.Builder g(Uri uri) {
        String str;
        String str2 = null;
        if (uri == null) {
            return null;
        }
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
        builder.putString(MediaMetadataCompat.METADATA_KEY_COMPILATION, uri.toString());
        builder.putString(MediaMetadataCompat.METADATA_KEY_MEDIA_URI, uri.toString());
        try {
            Cursor query = PhoenixApplication.y().getContentResolver().query(uri, new String[]{"_display_name", "_data"}, null, null, null);
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("_display_name"));
                    try {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                        str2 = string;
                    } catch (Throwable th) {
                        th = th;
                        if (query != null) {
                            try {
                                query.close();
                            }
                        }
                        throw th;
                    }
                } else {
                    str = null;
                }
                try {
                    query.close();
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused2) {
            str = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = jn4.i(PhoenixApplication.y());
        }
        builder.putString(MediaMetadataCompat.METADATA_KEY_COMPILATION, str);
        builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, str2);
        builder.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE, str2);
        builder.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, jn4.h());
        return builder;
    }

    public static List h(Uri uri) {
        ArrayList arrayList = new ArrayList();
        if (uri == null) {
            return arrayList;
        }
        MediaMetadataCompat.Builder g = g(uri);
        if (g == null) {
            return arrayList;
        }
        MediaMetadataCompat build = g.build();
        MediaDescriptionCompat t = yl4.t(build);
        if (t == null) {
            return arrayList;
        }
        Bundle extras = t.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString(MediaMetadataCompat.METADATA_KEY_COMPILATION, yl4.h(build));
        extras.putLong("MEDIA_EXTRA_LAST_PLAYING_POS", 0L);
        arrayList.add(new MediaSessionCompat.QueueItem(new MediaDescriptionCompat.Builder().setDescription(t.getDescription()).setIconBitmap(t.getIconBitmap()).setIconUri(t.getIconUri()).setMediaUri(uri).setExtras(extras).setSubtitle(t.getSubtitle()).setTitle(t.getTitle()).build(), 0L));
        return arrayList;
    }

    public static List i(IPlaylist iPlaylist) {
        ArrayList arrayList = new ArrayList();
        if (iPlaylist == null) {
            return arrayList;
        }
        int i = 0;
        for (qe3 qe3Var : iPlaylist.f()) {
            int i2 = i + 1;
            MediaSessionCompat.QueueItem b = b(qe3Var, i);
            if (b != null) {
                arrayList.add(b);
            }
            i = i2;
        }
        return arrayList;
    }

    public static boolean j(int i, List list) {
        if (list != null && i >= 0 && i < list.size()) {
            return true;
        }
        return false;
    }
}
