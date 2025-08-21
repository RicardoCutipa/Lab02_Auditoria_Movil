package o;

import androidx.recyclerview.widget.g;
import com.dayuwuxian.clean.bean.PhotoHeader;
/* loaded from: classes2.dex */
public final class sp5 extends g.f {
    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: a */
    public boolean areContentsTheSame(PhotoHeader photoHeader, PhotoHeader photoHeader2) {
        cr3.f(photoHeader, "oldItem");
        cr3.f(photoHeader2, "newItem");
        return cr3.a(photoHeader, photoHeader2);
    }

    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: b */
    public boolean areItemsTheSame(PhotoHeader photoHeader, PhotoHeader photoHeader2) {
        cr3.f(photoHeader, "oldItem");
        cr3.f(photoHeader2, "newItem");
        if (photoHeader.getAllSize() == photoHeader2.getAllSize()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: c */
    public Object getChangePayload(PhotoHeader photoHeader, PhotoHeader photoHeader2) {
        cr3.f(photoHeader, "oldItem");
        cr3.f(photoHeader2, "newItem");
        return Long.valueOf(photoHeader2.getAllSize());
    }
}
