package o;

import android.content.Context;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.premium.model.VideoType;
import com.wandoujia.mvc.BaseController;
/* loaded from: classes4.dex */
public class lo8 implements BaseController {
    public BaseController a;
    public m40 b;

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: a */
    public void bind(m40 m40Var, VideoMyThingsCardModel videoMyThingsCardModel) {
        this.b = m40Var;
        CardViewModel.MediaType mediaType = CardViewModel.MediaType.UNKNOWN;
        if (videoMyThingsCardModel.B() != null) {
            mediaType = videoMyThingsCardModel.B().getMediaType();
        }
        if (mediaType == CardViewModel.MediaType.APK) {
            gl glVar = new gl();
            this.a = glVar;
            glVar.bind(m40Var, videoMyThingsCardModel.q());
        } else if (videoMyThingsCardModel.D() == VideoType.MOVIE) {
            c74 c74Var = new c74();
            this.a = c74Var;
            c74Var.bind(m40Var, videoMyThingsCardModel.q());
        } else {
            m40Var.getImageView().setState(b(m40Var.getImageView().getContext(), videoMyThingsCardModel));
        }
        m40Var.getImageView().setImageDrawable(null);
    }

    public final com.phoenix.view.button.a b(Context context, VideoMyThingsCardModel videoMyThingsCardModel) {
        return new com.phoenix.view.button.a(R.attr.state_highLight, R.string.play, R.drawable.p4_youtube_play_button, new di5(vv7.i(context), videoMyThingsCardModel.q().n()));
    }
}
