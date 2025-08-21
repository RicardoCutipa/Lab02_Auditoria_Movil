package o;

import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class pm4 {
    public static nc3 a = new sm4();

    public static void a(TaskInfo taskInfo) {
        a.p(taskInfo);
    }

    public static void b(long j, long j2) {
        a.g(j, j2);
    }

    public static void c(String str, long j) {
        a.e(str, j);
    }

    public static void d() {
        a.h();
    }

    public static void e(String str, boolean z, w3 w3Var) {
        List<File> e;
        if (TextUtils.isEmpty(str)) {
            if (w3Var != null) {
                w3Var.call(Boolean.TRUE);
                return;
            }
            return;
        }
        File file = new File(str);
        if (file.isDirectory() && (e = jd3.e(file)) != null) {
            ArrayList arrayList = new ArrayList(e.size());
            for (File file2 : e) {
                if (file2 != null) {
                    arrayList.add(file2.getAbsolutePath());
                }
            }
            a.o(arrayList, z, null);
        }
        a.n(str, z, w3Var);
    }

    public static void f(List list, boolean z, w3 w3Var) {
        a.o(list, z, w3Var);
    }

    public static void g(String str) {
        a.i(str);
    }

    public static void h(String str, long j) {
        a.q(str, j);
    }

    public static List i() {
        return a.m();
    }

    public static String j(String str) {
        return a.a(str);
    }

    public static List k(List list) {
        return a.l(list);
    }

    public static MediaMetadataCompat.Builder l(IMediaFile iMediaFile) {
        if (iMediaFile == null) {
            return null;
        }
        return new MediaMetadataCompat.Builder().putString(MediaMetadataCompat.METADATA_KEY_TITLE, iMediaFile.getTitle()).putString(MediaMetadataCompat.METADATA_KEY_ARTIST, jn4.f(iMediaFile.e0())).putString(MediaMetadataCompat.METADATA_KEY_ALBUM, jn4.e(iMediaFile.P())).putLong(MediaMetadataCompat.METADATA_KEY_YEAR, iMediaFile.g0()).putString(MediaMetadataCompat.METADATA_KEY_GENRE, iMediaFile.c0()).putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI, iMediaFile.L()).putString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, iMediaFile.U()).putString("com.snaptube.metadata.PROVIDER_ID", iMediaFile.S()).putString("com.snaptube.metadata.PROVIDER_NAME", iMediaFile.H()).putString("com.snaptube.metadata.PROVIDER_URI", iMediaFile.u0()).putString("com.snaptube.metadata.REFERRER_URL", iMediaFile.f0()).putString(MediaMetadataCompat.METADATA_KEY_MEDIA_ID, String.valueOf(iMediaFile.getId())).putLong("com.snaptube.metadata.MEDIA_TYPE", iMediaFile.getMediaType());
    }

    public static int m(String str) {
        return a.k(str);
    }

    public static void n(tn4 tn4Var) {
        a.j(tn4Var);
    }

    public static int o(List list, boolean z) {
        return a.f(list, z);
    }

    public static void p(String str) {
        a.b(str);
    }

    public static int q(String str, String str2) {
        return a.d(str, str2);
    }

    public static int r(String str, String str2) {
        return a.c(str, str2);
    }
}
