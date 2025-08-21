package o;

import android.widget.ImageView;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
/* loaded from: classes3.dex */
public class ur1 implements u3 {
    public DownloadThumbView a;
    public ImageView b;
    public CardViewModel c;

    public ur1(DownloadThumbView downloadThumbView, ImageView imageView, CardViewModel cardViewModel) {
        this.a = downloadThumbView;
        this.b = imageView;
        this.c = cardViewModel;
    }

    public final void a() {
        CardViewModel cardViewModel;
        String str;
        String str2;
        LocalVideoAlbumInfo k;
        DownloadThumbView downloadThumbView = this.a;
        if (downloadThumbView != null && (cardViewModel = this.c) != null) {
            downloadThumbView.setTag(R.id.card_model, cardViewModel);
            CardViewModel.MediaType mediaType = this.c.getMediaType();
            CardViewModel cardViewModel2 = this.c;
            if ((cardViewModel2 instanceof yi0) && (k = ((yi0) cardViewModel2).k()) != null) {
                str = k.getFilePath();
                str2 = com.snaptube.premium.model.a.j(k);
            } else {
                str = null;
                str2 = null;
            }
            CardViewModel cardViewModel3 = this.c;
            if (cardViewModel3 instanceof xi0) {
                str = ((xi0) cardViewModel3).b().i();
                str2 = ((xi0) this.c).b().l;
            }
            if (this.c.getMediaType() != CardViewModel.MediaType.AUDIO && this.c.getMediaType() != CardViewModel.MediaType.VIDEO) {
                com.snaptube.premium.files.view.a.b(this.a, mediaType, this.c.getIcon(), str);
            } else {
                com.snaptube.premium.files.view.a.b(this.a, mediaType, str2, str);
            }
        }
    }

    @Override // o.u3
    public void execute() {
        a();
    }
}
