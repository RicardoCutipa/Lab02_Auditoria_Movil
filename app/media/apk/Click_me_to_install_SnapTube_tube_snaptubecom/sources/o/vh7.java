package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.lyric.Album;
import com.snaptube.premium.lyric.Artist;
import com.snaptube.premium.lyric.Lyric;
import com.snaptube.premium.lyric.SongEntity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class vh7 {
    public static final vh7 a = new vh7();
    public static int b;
    public static int c;

    public static final void b(List list) {
        List<Lyric> list2;
        Album album;
        cr3.f(list, "list");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SongEntity songEntity = (SongEntity) it2.next();
            List<Artist> list3 = null;
            if (songEntity != null) {
                list2 = songEntity.getLyrics();
            } else {
                list2 = null;
            }
            if (list2 != null && !list2.isEmpty()) {
                b++;
            }
            if (songEntity != null) {
                album = songEntity.getAlbum();
            } else {
                album = null;
            }
            if (album == null) {
                if (songEntity != null) {
                    list3 = songEntity.getArtists();
                }
                if (list3 != null && !list3.isEmpty()) {
                }
            }
            c++;
        }
    }

    public static final void c() {
        HashMap hashMap = new HashMap();
        hashMap.put("is_mute", Boolean.TRUE);
        hashMap.put("get_meta_count", Integer.valueOf(c));
        hashMap.put("get_lyric_count", Integer.valueOf(b));
        h("Trigger", "request_song_library_succeed", hashMap);
        a.a();
    }

    public static final void d(boolean z, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_mute", Boolean.valueOf(z));
        hashMap.put("is_private_content", Boolean.valueOf(z2));
        h("Trigger", "request_lyric_succeed", hashMap);
    }

    public static final void e(boolean z) {
        new HashMap().put("is_mute", Boolean.valueOf(z));
        h("Trigger", "request_song_library_failed", null);
    }

    public static final void f(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_mute", Boolean.valueOf(z));
        h("Trigger", "request_song_library_start", hashMap);
    }

    public static final void g(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_mute", Boolean.valueOf(z));
        h("Trigger", "request_song_library_succeed", hashMap);
    }

    public static final void h(String str, String str2, Map map) {
        ReportPropertyBuilder.e().setEventName(str).setAction(str2).b(map).reportEvent();
    }

    public final void a() {
        c = 0;
        b = 0;
    }
}
