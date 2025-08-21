package o;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.phoenix.view.button.SubActionButton;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.R;
import com.snaptube.premium.action.LockMediaAction;
import com.snaptube.premium.action.UnlockMediaAction;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.wandoujia.base.utils.MediaScanUtil;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class dr7 {

    /* loaded from: classes3.dex */
    public class a implements pu2 {
        public final /* synthetic */ lc3 a;
        public final /* synthetic */ DefaultPlaylist b;

        public a(lc3 lc3Var, DefaultPlaylist defaultPlaylist) {
            this.a = lc3Var;
            this.b = defaultPlaylist;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(IMediaFile iMediaFile) {
            return this.a.L(this.b.getPlaylist().getId(), iMediaFile);
        }
    }

    public static void a(Context context, List list, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            list.add(new SubActionButton.f(context.getString(R.string.add_to_playlist), new md(str, str2)));
        }
    }

    public static void b(Context context, List list, long j, String str, String str2, int i) {
        if (!TextUtils.isEmpty(str)) {
            list.add(new SubActionButton.f(context.getString(R.string.delete_file), (int) R.drawable.ic_delete, new ak1(context, j, str, i, str2)));
        }
    }

    public static void c(Context context, List list, long j, String str, String str2) {
        b(context, list, j, str, str2, 1);
    }

    public static void d(Context context, List list, IMediaFile iMediaFile, String str) {
        if (iMediaFile != null) {
            c(context, list, iMediaFile.Q(), iMediaFile.z(), str);
        }
    }

    public static void e(Context context, List list, long j, String str, String str2) {
        b(context, list, j, str, str2, 2);
    }

    public static void g(Context context, List list, IMediaFile iMediaFile, String str) {
        if (iMediaFile != null) {
            h(context, list, iMediaFile.z(), str);
        }
    }

    public static void h(Context context, List list, String str, String str2) {
        if (c12.i(str)) {
            list.add(new SubActionButton.f(context.getString(R.string.edit_info), (int) R.drawable.ic_edit, new c12(vv7.i(context), str, str2)));
        }
    }

    public static void i(Context context, List list, String str, String str2, String str3, long j, String str4) {
        SubActionButton.f fVar = new SubActionButton.f(context.getString(R.string.extract_audio), Config.o4(), new ea2(context, str, str2, str3, j, str4));
        fVar.e(R.drawable.ic_music);
        list.add(fVar);
    }

    public static void j(Context context, List list, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            list.add(new SubActionButton.f(context.getString(R.string.video_go_to_website_first_uppercase), new uy2(context, str2, str).b(str3)));
        }
    }

    public static void k(Context context, List list, String str) {
        list.add(new SubActionButton.f(context.getString(R.string.play_as_music), (int) R.drawable.ic_music, new com.snaptube.premium.action.b(str)));
    }

    public static void l(Context context, List list, String str) {
        if (!TextUtils.isEmpty(str)) {
            list.add(new SubActionButton.f(context.getString(R.string.show_location), (int) R.drawable.ic_file_location, new y97(context, str)));
        }
    }

    public static void m(Context context, List list, String str, String str2) {
        if (!TextUtils.isEmpty(str) && y94.b(MediaScanUtil.d(str))) {
            list.add(new SubActionButton.f(context.getString(R.string.lock_into_vault), R.drawable.ic_lock, new LockMediaAction(context, str, str2), true));
        }
    }

    public static void n(Context context, List list, String str) {
        if (!TextUtils.isEmpty(str)) {
            list.add(new SubActionButton.f(context.getString(R.string.play_as_music), (int) R.drawable.ic_music, new com.snaptube.premium.action.g(context, str)));
        }
    }

    public static void o(Context context, List list, IMediaFile iMediaFile) {
        p(context, list, iMediaFile, false);
    }

    public static void p(Context context, List list, IMediaFile iMediaFile, boolean z) {
        com.snaptube.premium.share.d dVar = new com.snaptube.premium.share.d(vv7.i(context), iMediaFile);
        dVar.d = z;
        list.add(new SubActionButton.f(context.getString(R.string.share), (int) R.drawable.ic_share, dVar));
    }

    public static void q(Context context, List list, LocalVideoAlbumInfo localVideoAlbumInfo) {
        boolean z;
        if (localVideoAlbumInfo != null && ws4.h(localVideoAlbumInfo.getFilePath())) {
            z = true;
        } else {
            z = false;
        }
        list.add(new SubActionButton.f(context.getString(R.string.share), (int) R.drawable.ic_share, new com.snaptube.premium.share.a(vv7.i(context), localVideoAlbumInfo, z, false)));
    }

    public static void r(Context context, List list, String str) {
        if (!TextUtils.isEmpty(str)) {
            list.add(new SubActionButton.f(context.getString(R.string.move_out_of_vault), (int) R.drawable.ic_unlock, new UnlockMediaAction(context, str)));
        }
    }

    public static rx.c s(Context context, DefaultPlaylist defaultPlaylist, String str) {
        lc3 t = t(context);
        return t.q(str).F(new a(t, defaultPlaylist));
    }

    public static lc3 t(Context context) {
        return ((com.snaptube.premium.app.a) fb1.a(context.getApplicationContext())).j();
    }

    public static void f(Context context, FragmentManager fragmentManager, List list, String str, String str2, String str3, long j, String str4) {
    }
}
