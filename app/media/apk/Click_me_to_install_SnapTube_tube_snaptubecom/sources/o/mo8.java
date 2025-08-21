package o;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.snaptube.premium.R;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.premium.views.ContentCardView;
import com.wandoujia.mvc.BaseController;
import o.l74;
import o.ti0;
/* loaded from: classes4.dex */
public class mo8 implements BaseController {
    public final l74.c a;
    public ContentCardView b;
    public VideoMyThingsCardModel c;
    public ti0 d;
    public lo8 e;
    public xi6 f;

    /* loaded from: classes4.dex */
    public class a implements l74.c {
        public a() {
        }

        @Override // o.l74.c
        public void a(long j, LocalVideoAlbumInfo localVideoAlbumInfo) {
            if (mo8.this.c != null && mo8.this.c.q() != null && mo8.this.c.q().n() != null && mo8.this.c.q().n().getId() == j) {
                mo8.this.c.h(localVideoAlbumInfo);
                mo8.this.d();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements ti0.h {
        public b() {
        }
    }

    public mo8() {
        a aVar = new a();
        this.a = aVar;
        this.d = new ti0();
        this.e = new lo8();
        this.f = (xi6) ((xi6) ((xi6) new xi6().o(R.color.bg_image_default)).m(R.color.bg_image_default)).g0(Priority.NORMAL);
        l74.i().d(aVar);
    }

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: c */
    public void bind(ContentCardView contentCardView, VideoMyThingsCardModel videoMyThingsCardModel) {
        if (videoMyThingsCardModel == null) {
            return;
        }
        this.b = contentCardView;
        this.c = videoMyThingsCardModel;
        d();
        if (contentCardView.getImageView() != null && contentCardView.getImageView().getImageView() != null) {
            this.e.bind(contentCardView.getImageView(), videoMyThingsCardModel);
        }
    }

    public final void d() {
        String str;
        this.d.d(this.b.getCardView(), this.c.B(), new b());
        TextView a2 = this.b.getCardView().a();
        if (a2 != null) {
            long duration = this.c.q().n().getNetVideoInfo().getDuration();
            if (duration > 0) {
                str = e08.q(duration * 1000);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                a2.setVisibility(0);
            } else {
                a2.setVisibility(8);
            }
            a2.setText(str);
        }
        ImageView g = this.b.getCardView().g();
        View f = this.b.getCardView().f();
        if (a2 != null && g != null && f != null) {
            if (a2.getVisibility() != 0 && g.getVisibility() != 0) {
                f.setVisibility(4);
            } else {
                f.setVisibility(0);
            }
        }
    }
}
