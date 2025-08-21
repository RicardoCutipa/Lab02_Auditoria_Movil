package o;

import android.view.View;
import android.widget.TextView;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.premium.model.VideoType;
import java.util.List;
/* loaded from: classes4.dex */
public final class oo8 implements VideoMyThingsCardModel {
    public final kn3 a;

    /* loaded from: classes4.dex */
    public static final class a implements CardViewModel {
        @Override // com.phoenix.card.models.CardViewModel
        public List A(View view) {
            return null;
        }

        @Override // com.phoenix.card.models.CardViewModel
        public List C() {
            return null;
        }

        @Override // com.phoenix.card.models.CardViewModel
        public /* synthetic */ boolean E(View view) {
            return wi0.a(this, view);
        }

        @Override // com.phoenix.card.models.CardViewModel
        public CharSequence a(TextView textView) {
            return "";
        }

        @Override // com.phoenix.card.models.CardViewModel
        public u3 c(View view) {
            return null;
        }

        @Override // com.phoenix.card.models.CardViewModel
        public List d(View view) {
            return null;
        }

        @Override // com.phoenix.card.models.CardViewModel
        public u3 f(View view) {
            return null;
        }

        @Override // com.phoenix.card.models.CardViewModel
        public CharSequence getDescription() {
            return "";
        }

        @Override // com.phoenix.card.models.CardViewModel
        public String getIcon() {
            return "";
        }

        @Override // com.phoenix.card.models.CardViewModel
        public CardViewModel.MediaType getMediaType() {
            return CardViewModel.MediaType.AD;
        }

        @Override // com.phoenix.card.models.CardViewModel
        public CharSequence getTag() {
            return "";
        }

        @Override // com.phoenix.card.models.CardViewModel
        public CharSequence i(TextView textView) {
            return "";
        }

        @Override // com.phoenix.card.models.CardViewModel
        public u3 z(View view) {
            return null;
        }
    }

    public oo8(kn3 kn3Var) {
        cr3.f(kn3Var, "insertAdPosInfo");
        this.a = kn3Var;
    }

    public static final LocalVideoAlbumInfo m(oo8 oo8Var) {
        cr3.f(oo8Var, "this$0");
        LocalVideoAlbumInfo localVideoAlbumInfo = new LocalVideoAlbumInfo(System.currentTimeMillis(), oo8Var.a.a(), null, null);
        localVideoAlbumInfo.setCreateTime(oo8Var.a.b());
        localVideoAlbumInfo.setFinishTime(oo8Var.a.c());
        return localVideoAlbumInfo;
    }

    @Override // com.snaptube.premium.model.VideoMyThingsCardModel
    public CardViewModel B() {
        return new a();
    }

    @Override // com.snaptube.premium.model.VideoMyThingsCardModel
    public VideoType D() {
        return null;
    }

    @Override // o.lx7
    public void g(TaskCardModel taskCardModel) {
        VideoMyThingsCardModel.DefaultImpls.setTaskCardModel(this, taskCardModel);
    }

    @Override // o.qt5
    public int getPlaybackState() {
        return this.a.d();
    }

    @Override // com.snaptube.premium.model.VideoMyThingsCardModel
    public long getVideoId() {
        return System.currentTimeMillis();
    }

    @Override // o.lx7
    public TaskCardModel k() {
        return VideoMyThingsCardModel.DefaultImpls.getTaskCardModel(this);
    }

    @Override // com.snaptube.premium.model.VideoMyThingsCardModel
    public e74 q() {
        return new e74() { // from class: o.no8
            @Override // o.e74
            public final LocalVideoAlbumInfo n() {
                LocalVideoAlbumInfo m;
                m = oo8.m(oo8.this);
                return m;
            }
        };
    }

    public String toString() {
        String a2 = this.a.a();
        int d = this.a.d();
        return "adpos: " + a2 + ", flavor:" + d;
    }

    @Override // com.snaptube.premium.model.VideoMyThingsCardModel
    public void h(LocalVideoAlbumInfo localVideoAlbumInfo) {
    }
}
