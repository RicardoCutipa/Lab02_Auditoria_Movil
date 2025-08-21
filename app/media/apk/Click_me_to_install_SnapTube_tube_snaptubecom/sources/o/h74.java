package o;

import android.app.Activity;
import com.phoenix.download.DownloadInfo;
import com.phoenix.view.button.StatefulImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.wandoujia.mvc.BaseController;
/* loaded from: classes4.dex */
public class h74 implements BaseController {
    public StatefulImageView a;
    public f74 b;

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: a */
    public void bind(m40 m40Var, f74 f74Var) {
        Activity activity;
        String str;
        StatefulImageView imageView = m40Var.getImageView();
        this.a = imageView;
        this.b = f74Var;
        if (imageView != null) {
            activity = vv7.i(imageView.getContext());
        } else {
            activity = null;
        }
        StatefulImageView statefulImageView = this.a;
        if (f74Var.j() != null) {
            str = f74Var.j().getFilePath();
        } else {
            str = "";
        }
        statefulImageView.setState(b(activity, str));
    }

    public final com.phoenix.view.button.a b(Activity activity, String str) {
        f74 f74Var;
        if (activity != null && (f74Var = this.b) != null && f74Var.s() != null && Config.l3()) {
            return d(activity, this.b.s());
        }
        return c(str);
    }

    public final com.phoenix.view.button.a c(String str) {
        return new com.phoenix.view.button.a(R.attr.state_highLight, R.string.play, R.drawable.p4_youtube_play_button, OpenMediaFileAction.a(str, DownloadInfo.ContentType.VIDEO.name(), OpenMediaFileAction.From.TASK_CARD_BUTTON));
    }

    public final com.phoenix.view.button.a d(Activity activity, LocalVideoAlbumInfo localVideoAlbumInfo) {
        return new com.phoenix.view.button.a(R.attr.state_unHighLight, R.string.share, R.drawable.p4_youtube_share_button, new com.snaptube.premium.share.a(activity, localVideoAlbumInfo));
    }
}
