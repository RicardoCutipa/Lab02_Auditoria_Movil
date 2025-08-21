package com.snaptube.exoplayer.util;

import android.content.Context;
import android.graphics.Bitmap;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.FrameSet;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import o.c61;
import o.cr3;
import o.d61;
import o.hb9;
import o.je4;
import o.k36;
import o.nf1;
import o.nn1;
import o.pt2;
import o.xd0;
import o.zd0;
/* loaded from: classes3.dex */
public final class FrameSetLoadHelper {
    public static final a e = new a(null);
    public final Context a;
    public final IYouTubeDataAdapter b;
    public final je4 c;
    public final c61 d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public FrameSetLoadHelper(Context context, IYouTubeDataAdapter iYouTubeDataAdapter) {
        cr3.f(context, "context");
        cr3.f(iYouTubeDataAdapter, "ytbDataAdapter");
        this.a = context;
        this.b = iYouTubeDataAdapter;
        this.c = new je4(3);
        this.d = d61.b();
    }

    public final void f() {
        d61.d(this.d, null, 1, null);
        this.c.trimToSize(0);
    }

    public final Object g(String str, String str2, Continuation continuation) {
        return xd0.g(nn1.b(), new FrameSetLoadHelper$fetchFrameSet$2(this, str, str2, null), continuation);
    }

    public final Bitmap h(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (Bitmap) com.bumptech.glide.a.v(this.a).c().Q0(str).V0().get();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Bitmap i(String str, long j) {
        b bVar;
        boolean z;
        long j2;
        cr3.f(str, "videoSource");
        String H = hb9.H(str);
        if (H == null || H.length() == 0 || (bVar = (b) this.c.get(H)) == null) {
            return null;
        }
        Bitmap q = q(bVar, j);
        if (q != null) {
            z = true;
        } else {
            z = false;
        }
        ProductionEnv.d("FrameSetLoadHelper", H + " getBitmapAtTime from cache = " + z);
        if (q != null) {
            return q;
        }
        FrameSet c = bVar.c();
        int k = k(c);
        long j3 = k;
        int i = (int) (j / j3);
        if (i == 0) {
            j2 = j;
        } else {
            j2 = j % j3;
        }
        Bitmap h = h(c.getUrls().get(i));
        if (h == null) {
            return null;
        }
        this.c.put(H, b.b(bVar, null, h, i * k, 1, null));
        ProductionEnv.d("FrameSetLoadHelper", H + " getBitmapAtTime from net");
        return m(c, h, j2, j);
    }

    public final int j(FrameSet frameSet, long j) {
        int durationPerFrame = (int) (j / frameSet.getDurationPerFrame());
        if (j % frameSet.getDurationPerFrame() <= frameSet.getDurationPerFrame() / 2) {
            return durationPerFrame + 1;
        }
        return durationPerFrame;
    }

    public final int k(FrameSet frameSet) {
        return frameSet.getFramesPerPageX() * frameSet.getFramesPerPageY() * frameSet.getDurationPerFrame();
    }

    public final int[] l(FrameSet frameSet, int i, long j) {
        int totalCount = frameSet.getTotalCount();
        int framesPerPageX = frameSet.getFramesPerPageX();
        int framesPerPageY = frameSet.getFramesPerPageY();
        int frameWidth = frameSet.getFrameWidth();
        int frameHeight = frameSet.getFrameHeight();
        if (i >= 0 && j <= (totalCount + 1) * frameSet.getDurationPerFrame()) {
            int i2 = framesPerPageX * framesPerPageY;
            int min = Math.min(i % i2, Math.min((int) (j / frameSet.getDurationPerFrame()), totalCount) % i2);
            int a2 = pt2.a(min, framesPerPageX);
            int i3 = (min % framesPerPageY) * frameWidth;
            int i4 = a2 * frameHeight;
            return new int[]{pt2.a(i, i2), i3, i4, frameWidth + i3, frameHeight + i4};
        }
        return new int[]{0, 0, 0, frameWidth, frameHeight};
    }

    public final Bitmap m(FrameSet frameSet, Bitmap bitmap, long j, long j2) {
        int[] l = l(frameSet, j(frameSet, j), j2);
        try {
            return Bitmap.createBitmap(bitmap, l[1], l[2], frameSet.getFrameWidth(), frameSet.getFrameHeight());
        } catch (Exception unused) {
            return null;
        }
    }

    public final FrameSet n(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            FrameSet frameSet = (FrameSet) it2.next();
            arrayList.add(Integer.valueOf(frameSet.getFrameHeight() * frameSet.getFrameWidth()));
        }
        return (FrameSet) list.get(arrayList.indexOf(CollectionsKt___CollectionsKt.n0(arrayList)));
    }

    public final void o(VideoInfo videoInfo) {
        String H;
        cr3.f(videoInfo, "videoInfo");
        String source = videoInfo.getSource();
        if (source != null && (H = hb9.H(source)) != null && H.length() != 0 && this.c.get(H) == null) {
            zd0.d(this.d, null, null, new FrameSetLoadHelper$prepareFrameSet$1(videoInfo, this, source, H, null), 3, null);
        }
    }

    public final FrameSet p(k36 k36Var) {
        return new FrameSet(k36Var.i(), k36Var.e(), k36Var.c(), k36Var.h(), k36Var.b(), k36Var.f(), k36Var.g());
    }

    public final Bitmap q(b bVar, long j) {
        if (bVar.d() == null || bVar.e() == -1 || j < bVar.e() || j >= bVar.e() + k(bVar.c())) {
            return null;
        }
        return m(bVar.c(), bVar.d(), (int) (j - bVar.e()), j);
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public final FrameSet a;
        public final Bitmap b;
        public final int c;

        public b(FrameSet frameSet, Bitmap bitmap, int i) {
            cr3.f(frameSet, "frameSet");
            this.a = frameSet;
            this.b = bitmap;
            this.c = i;
        }

        public static /* synthetic */ b b(b bVar, FrameSet frameSet, Bitmap bitmap, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                frameSet = bVar.a;
            }
            if ((i2 & 2) != 0) {
                bitmap = bVar.b;
            }
            if ((i2 & 4) != 0) {
                i = bVar.c;
            }
            return bVar.a(frameSet, bitmap, i);
        }

        public final b a(FrameSet frameSet, Bitmap bitmap, int i) {
            cr3.f(frameSet, "frameSet");
            return new b(frameSet, bitmap, i);
        }

        public final FrameSet c() {
            return this.a;
        }

        public final Bitmap d() {
            return this.b;
        }

        public final int e() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b) && this.c == bVar.c;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            Bitmap bitmap = this.b;
            return ((hashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.c;
        }

        public String toString() {
            FrameSet frameSet = this.a;
            Bitmap bitmap = this.b;
            int i = this.c;
            return "FrameSetRecord(frameSet=" + frameSet + ", previewCache=" + bitmap + ", storyBoardPosition=" + i + ")";
        }

        public /* synthetic */ b(FrameSet frameSet, Bitmap bitmap, int i, int i2, nf1 nf1Var) {
            this(frameSet, (i2 & 2) != 0 ? null : bitmap, (i2 & 4) != 0 ? -1 : i);
        }
    }
}
