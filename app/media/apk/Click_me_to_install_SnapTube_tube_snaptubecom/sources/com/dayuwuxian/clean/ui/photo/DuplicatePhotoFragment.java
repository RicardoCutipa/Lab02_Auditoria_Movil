package com.dayuwuxian.clean.ui.photo;

import kotlin.Metadata;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/dayuwuxian/clean/ui/photo/DuplicatePhotoFragment;", "Lcom/dayuwuxian/clean/ui/photo/SimilarPhotoFragment;", "<init>", "()V", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "g3", "()Lsnap/clean/boost/fast/security/master/data/GarbageType;", "garbageType", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class DuplicatePhotoFragment extends SimilarPhotoFragment {
    @Override // com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment
    public GarbageType g3() {
        return GarbageType.TYPE_DUPLICATE_PHOTO_JUNK;
    }
}
