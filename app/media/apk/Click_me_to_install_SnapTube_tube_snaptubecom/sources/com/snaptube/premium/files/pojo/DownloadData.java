package com.snaptube.premium.files.pojo;

import android.text.TextUtils;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import o.ay7;
import o.cr3;
import o.e74;
import o.nf1;
/* loaded from: classes4.dex */
public final class DownloadData implements MultiItemEntity {
    public static final a c = new a(null);
    public int a;
    public Object b;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/snaptube/premium/files/pojo/DownloadData$ViewType;", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    /* loaded from: classes4.dex */
    public @interface ViewType {
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public DownloadData(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final boolean a(long j) {
        Object obj = this.b;
        if (obj instanceof TaskCardModel) {
            cr3.d(obj, "null cannot be cast to non-null type com.phoenix.download.card.model.TaskCardModel");
            ay7 p = ((TaskCardModel) obj).p();
            if (p != null && p.b() != null && p.b().a == j) {
                return true;
            }
            return false;
        } else if (obj instanceof VideoMyThingsCardModel) {
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            VideoMyThingsCardModel videoMyThingsCardModel = (VideoMyThingsCardModel) obj;
            if (videoMyThingsCardModel.q() != null && videoMyThingsCardModel.q().n() != null && videoMyThingsCardModel.q().n().getId() == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean b(DownloadData downloadData) {
        if (downloadData == null || this.a != downloadData.a) {
            return false;
        }
        Object obj = this.b;
        if ((obj instanceof TaskCardModel) && (downloadData.b instanceof TaskCardModel)) {
            long f = f();
            long f2 = downloadData.f();
            if (f == 0 || f != f2) {
                return false;
            }
            return true;
        } else if (!(downloadData.b instanceof VideoMyThingsCardModel) || !(obj instanceof VideoMyThingsCardModel)) {
            return false;
        } else {
            long h = h();
            long h2 = downloadData.h();
            if (h == 0 || h != h2) {
                return false;
            }
            return true;
        }
    }

    public final boolean c(String str) {
        Object obj = this.b;
        if (obj instanceof VideoMyThingsCardModel) {
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            e74 q = ((VideoMyThingsCardModel) obj).q();
            if (q != null && q.n() != null) {
                return TextUtils.equals(str, q.n().getFilePath());
            }
            return false;
        } else if (obj instanceof TaskCardModel) {
            cr3.d(obj, "null cannot be cast to non-null type com.phoenix.download.card.model.TaskCardModel");
            ay7 p = ((TaskCardModel) obj).p();
            if (p != null && p.b() != null) {
                return TextUtils.equals(p.b().i(), str);
            }
            return false;
        } else {
            return false;
        }
    }

    public final Object d() {
        return this.b;
    }

    public final String e() {
        TaskInfo b;
        LocalVideoAlbumInfo n;
        Object obj = this.b;
        if (obj instanceof VideoMyThingsCardModel) {
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            e74 q = ((VideoMyThingsCardModel) obj).q();
            if (q == null || (n = q.n()) == null) {
                return null;
            }
            return n.getFilePath();
        } else if (!(obj instanceof TaskCardModel)) {
            return null;
        } else {
            cr3.d(obj, "null cannot be cast to non-null type com.phoenix.download.card.model.TaskCardModel");
            ay7 p = ((TaskCardModel) obj).p();
            if (p == null || (b = p.b()) == null) {
                return null;
            }
            return b.i();
        }
    }

    public final long f() {
        LocalVideoAlbumInfo n;
        TaskInfo b;
        Object obj = this.b;
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof TaskCardModel) {
            cr3.d(obj, "null cannot be cast to non-null type com.phoenix.download.card.model.TaskCardModel");
            ay7 p = ((TaskCardModel) obj).p();
            if (p == null || (b = p.b()) == null) {
                return 0L;
            }
            return b.a;
        } else if (!(obj instanceof VideoMyThingsCardModel)) {
            return 0L;
        } else {
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            e74 q = ((VideoMyThingsCardModel) obj).q();
            if (q == null || (n = q.n()) == null) {
                return 0L;
            }
            return n.getId();
        }
    }

    public final int g() {
        return this.a;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.a;
    }

    public final long h() {
        Object obj = this.b;
        if (obj != null && (obj instanceof VideoMyThingsCardModel)) {
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            return ((VideoMyThingsCardModel) obj).getVideoId();
        }
        return 0L;
    }

    public final boolean i() {
        CardViewModel B;
        CardViewModel.MediaType mediaType;
        Object obj = this.b;
        if (obj == null || !(obj instanceof VideoMyThingsCardModel) || (B = ((VideoMyThingsCardModel) obj).B()) == null || (mediaType = B.getMediaType()) == null) {
            return false;
        }
        if (mediaType != CardViewModel.MediaType.AUDIO && mediaType != CardViewModel.MediaType.AUDIO_WITH_META) {
            return false;
        }
        return true;
    }

    public final boolean j() {
        CardViewModel B;
        CardViewModel.MediaType mediaType;
        Object obj = this.b;
        if (obj == null || !(obj instanceof VideoMyThingsCardModel) || (B = ((VideoMyThingsCardModel) obj).B()) == null || (mediaType = B.getMediaType()) == null || mediaType != CardViewModel.MediaType.IMAGE) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        CardViewModel B;
        CardViewModel.MediaType mediaType;
        Object obj = this.b;
        if (obj == null || !(obj instanceof VideoMyThingsCardModel) || (B = ((VideoMyThingsCardModel) obj).B()) == null || (mediaType = B.getMediaType()) == null || mediaType != CardViewModel.MediaType.VIDEO) {
            return false;
        }
        return true;
    }

    public final void l(Object obj) {
        this.b = obj;
    }

    public String toString() {
        int i = this.a;
        Object obj = this.b;
        return "type:" + i + ", data:" + obj;
    }
}
