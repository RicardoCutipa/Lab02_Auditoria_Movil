package com.snaptube.premium.whatsapp.gallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.premium.R;
import com.wandoujia.em.common.protomodel.Card;
import o.hi6;
import o.z19;
/* loaded from: classes4.dex */
public class ImageGalleryView extends BaseGalleryView {
    public ImageGalleryView(@NonNull Context context) {
        super(context);
        c(context);
    }

    @Override // o.fb3
    public void a(Card card, int i) {
        String d = z19.d(card);
        SnapTubeLogger.v("ImageGalleryView", "cardCover=" + d);
        ((hi6) com.bumptech.glide.a.v(getContext()).y(d).q()).H0(this.a);
    }

    @Override // com.snaptube.premium.whatsapp.gallery.BaseGalleryView
    public void c(Context context) {
        View.inflate(context, R.layout.view_whatsapp_gallery_image, this);
        super.c(context);
    }

    @Override // com.snaptube.premium.whatsapp.gallery.BaseGalleryView
    public void e(boolean z) {
        super.e(z);
        View view = this.c;
        if (view != null && z) {
            view.setVisibility(4);
        }
    }

    public ImageGalleryView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    public ImageGalleryView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context);
    }
}
