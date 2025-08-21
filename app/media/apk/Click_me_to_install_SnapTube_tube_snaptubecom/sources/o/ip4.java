package o;

import android.support.v4.media.MediaDescriptionCompat;
import com.chad.library.adapter.base.entity.MultiItemEntity;
/* loaded from: classes4.dex */
public final class ip4 implements MultiItemEntity {
    public static final a b = new a(null);
    public static final MediaDescriptionCompat c;
    public final MediaDescriptionCompat a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final MediaDescriptionCompat a() {
            return ip4.c;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        MediaDescriptionCompat build = new MediaDescriptionCompat.Builder().setMediaId("place_holder").build();
        cr3.e(build, "Builder()\n        .setMe…d(PLACEHOLDER_ID).build()");
        c = build;
    }

    public ip4(MediaDescriptionCompat mediaDescriptionCompat) {
        cr3.f(mediaDescriptionCompat, "media");
        this.a = mediaDescriptionCompat;
    }

    public final MediaDescriptionCompat b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ip4) && cr3.a(this.a, ((ip4) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        if (cr3.a(this.a.getMediaId(), "place_holder")) {
            return 11;
        }
        return 10;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        MediaDescriptionCompat mediaDescriptionCompat = this.a;
        return "MediaUiModel(media=" + mediaDescriptionCompat + ")";
    }
}
