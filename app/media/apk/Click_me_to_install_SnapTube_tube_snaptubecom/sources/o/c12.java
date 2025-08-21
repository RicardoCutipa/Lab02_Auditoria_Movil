package o;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.VideoImageEditInfoDialogFragment;
import com.snaptube.premium.dialog.ViewMusicInfoDialogFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import java.lang.ref.WeakReference;
/* loaded from: classes3.dex */
public class c12 implements u3 {
    public WeakReference a;
    public final long b;
    public final String c;
    public final String d;
    public TaskInfo e;
    public boolean f;
    public final iq6 g;

    /* loaded from: classes3.dex */
    public class a extends iq6 {
        public a() {
        }

        @Override // o.iq6
        /* renamed from: h */
        public b b(Void... voidArr) {
            TaskInfo v0;
            b bVar;
            if (c12.this.b != -1) {
                v0 = TaskInfoDBUtils.x0(c12.this.b);
            } else {
                v0 = TaskInfoDBUtils.v0(c12.this.c);
            }
            String str = c12.this.c;
            if (v0 != null) {
                c12.this.e = v0;
                str = v0.i();
            }
            MediaUtil.MediaType r = MediaUtil.r(qj7.a(str));
            if (r != MediaUtil.MediaType.VIDEO && r != MediaUtil.MediaType.IMAGE) {
                bVar = new b();
                bVar.c = jn4.k(str);
            } else {
                b bVar2 = new b();
                bVar2.a = v0;
                bVar = bVar2;
            }
            bVar.b = r;
            return bVar;
        }

        @Override // o.iq6
        /* renamed from: i */
        public void g(b bVar) {
            String str;
            if (bVar == null) {
                c12.this.l();
                return;
            }
            Activity activity = (Activity) c12.this.a.get();
            if (activity != null && !activity.isFinishing()) {
                if (bVar.a != null) {
                    if (bVar.b == MediaUtil.MediaType.IMAGE) {
                        str = "IMAGE";
                    } else {
                        str = "VIDEO";
                    }
                    c12 c12Var = c12.this;
                    c12Var.k(str, c12Var.d);
                    c12.this.n(activity, bVar.a);
                } else if (bVar.c != null) {
                    c12 c12Var2 = c12.this;
                    c12Var2.k("AUDIO", c12Var2.d);
                    c12.this.m(activity, bVar.c);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public TaskInfo a;
        public MediaUtil.MediaType b;
        public MediaMetadataCompat c;

        public b() {
        }
    }

    public c12(Activity activity, long j, String str) {
        this.f = false;
        this.g = new a();
        this.a = new WeakReference(activity);
        this.b = j;
        this.c = null;
        this.f = Config.Y3(activity);
        this.d = str;
    }

    public static boolean i(String str) {
        if (TextUtils.isEmpty(str) || !j()) {
            return false;
        }
        if (ws4.h(str) && Build.VERSION.SDK_INT < 23) {
            return false;
        }
        String a2 = qj7.a(str);
        if (!MediaUtil.g(a2) && !MediaUtil.f(a2) && !MediaUtil.n(a2) && !MediaUtil.e(a2)) {
            return false;
        }
        return true;
    }

    public static boolean j() {
        return vv7.a(11);
    }

    @Override // o.u3
    public void execute() {
        this.g.c(new Void[0]);
    }

    public final void k(String str, String str2) {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_edit_info").setProperty("file_type", str).setProperty("position_source", str2).reportEvent();
    }

    public final void l() {
        if (this.a.get() != null) {
            q48.m((Context) this.a.get(), ((Activity) this.a.get()).getString(R.string.read_music_meta_failed));
        }
    }

    public final void m(Activity activity, MediaMetadataCompat mediaMetadataCompat) {
        TaskInfo taskInfo = this.e;
        if (taskInfo == null) {
            ViewMusicInfoDialogFragment.G(activity, -1L, this.c, mediaMetadataCompat, this.f);
            return;
        }
        String str = taskInfo.l;
        if (TextUtils.isEmpty(yl4.j(mediaMetadataCompat)) && !TextUtils.isEmpty(str)) {
            mediaMetadataCompat = new MediaMetadataCompat.Builder(mediaMetadataCompat).putString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, str).build();
        }
        MediaMetadataCompat mediaMetadataCompat2 = mediaMetadataCompat;
        TaskInfo taskInfo2 = this.e;
        ViewMusicInfoDialogFragment.G(activity, taskInfo2.a, taskInfo2.i(), mediaMetadataCompat2, this.f);
    }

    public final void n(Activity activity, TaskInfo taskInfo) {
        VideoImageEditInfoDialogFragment.V2((FragmentActivity) activity, taskInfo, this.f);
    }

    public c12(Activity activity, String str, String str2) {
        this.f = false;
        this.g = new a();
        this.a = new WeakReference(activity);
        this.b = -1L;
        this.c = str;
        this.d = str2;
        this.f = Config.Y3(activity);
    }
}
