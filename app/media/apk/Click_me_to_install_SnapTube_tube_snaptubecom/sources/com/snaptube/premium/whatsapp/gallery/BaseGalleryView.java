package com.snaptube.premium.whatsapp.gallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snaptube.premium.R;
import com.snaptube.premium.whatsapp.gallery.BaseGalleryView;
import com.snaptube.ui.PreviewImageView;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import it.sephiroth.android.library.imagezoom.ImageViewTouchBase;
import o.fb3;
import o.vv7;
/* loaded from: classes4.dex */
public abstract class BaseGalleryView extends FrameLayout implements fb3 {
    public PreviewImageView a;
    public VideoCoverView b;
    public View c;

    public BaseGalleryView(@NonNull Context context) {
        super(context);
    }

    public void c(Context context) {
        this.a = (PreviewImageView) findViewById(R.id.gallery_image);
        this.b = (VideoCoverView) vv7.i(getContext()).findViewById(R.id.videoCoverView);
        this.c = vv7.i(getContext()).findViewById(R.id.seekbarWrapper);
        this.a.setDisplayType(ImageViewTouchBase.DisplayType.FIT_TO_SCREEN);
        this.a.setSingleTapListener(new ImageViewTouch.c() { // from class: o.i40
            @Override // it.sephiroth.android.library.imagezoom.ImageViewTouch.c
            public final void a() {
                BaseGalleryView.this.d();
            }
        });
    }

    public final /* synthetic */ void d() {
        VideoCoverView videoCoverView = this.b;
        if (videoCoverView != null) {
            videoCoverView.g();
        }
    }

    public void e(boolean z) {
        VideoCoverView videoCoverView = this.b;
        if (videoCoverView != null) {
            videoCoverView.e(z);
        }
    }

    public BaseGalleryView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseGalleryView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
