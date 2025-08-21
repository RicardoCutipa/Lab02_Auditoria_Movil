package o;

import androidx.recyclerview.widget.g;
import com.dayuwuxian.clean.bean.PhotoInfo;
/* loaded from: classes2.dex */
public final class up5 extends g.f {
    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: a */
    public boolean areContentsTheSame(PhotoInfo photoInfo, PhotoInfo photoInfo2) {
        cr3.f(photoInfo, "oldItem");
        cr3.f(photoInfo2, "newItem");
        return false;
    }

    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: b */
    public boolean areItemsTheSame(PhotoInfo photoInfo, PhotoInfo photoInfo2) {
        cr3.f(photoInfo, "oldItem");
        cr3.f(photoInfo2, "newItem");
        return cr3.a(photoInfo, photoInfo2);
    }

    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: c */
    public Object getChangePayload(PhotoInfo photoInfo, PhotoInfo photoInfo2) {
        cr3.f(photoInfo, "oldItem");
        cr3.f(photoInfo2, "newItem");
        return photoInfo2.getPhotoPath();
    }
}
