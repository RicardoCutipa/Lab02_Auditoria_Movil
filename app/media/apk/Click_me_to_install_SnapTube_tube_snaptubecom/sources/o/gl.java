package o;

import com.phoenix.download.DownloadInfo;
import com.phoenix.view.button.StatefulImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.wandoujia.mvc.BaseController;
/* loaded from: classes4.dex */
public class gl implements BaseController {
    public StatefulImageView a;

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: a */
    public void bind(m40 m40Var, e74 e74Var) {
        String str;
        if (e74Var.n() != null) {
            str = ho8.a(e74Var.n()).getFilePath();
        } else {
            str = null;
        }
        StatefulImageView imageView = m40Var.getImageView();
        this.a = imageView;
        imageView.setState(b(str));
    }

    public final com.phoenix.view.button.a b(String str) {
        return new com.phoenix.view.button.a(R.attr.state_highLight, R.string.play, R.drawable.p4_youtube_play_button, OpenMediaFileAction.a(str, DownloadInfo.ContentType.APP.name(), OpenMediaFileAction.From.TASK_CARD_BUTTON));
    }
}
