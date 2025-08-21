package com.google.android.exoplayer2.source.dash.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o.ac1;
import o.bc1;
import o.bi6;
import o.do5;
import o.jo0;
import o.mb1;
import o.nb1;
import o.rb6;
import o.zb1;
import o.zc;
/* loaded from: classes2.dex */
public final class DashDownloader extends SegmentDownloader<mb1> {
    public DashDownloader(Uri uri, List<StreamKey> list, DownloaderConstructorHelper downloaderConstructorHelper) {
        super(uri, list, downloaderConstructorHelper);
    }

    private static void addSegment(long j, String str, rb6 rb6Var, ArrayList<SegmentDownloader.Segment> arrayList) {
        arrayList.add(new SegmentDownloader.Segment(j, new DataSpec(rb6Var.b(str), rb6Var.a, rb6Var.b, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void addSegmentsForAdaptationSet(com.google.android.exoplayer2.upstream.a r20, o.zc r21, long r22, long r24, boolean r26, java.util.ArrayList<com.google.android.exoplayer2.offline.SegmentDownloader.Segment> r27) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r2 = r22
            r4 = r27
            r0 = 0
            r5 = 0
        L8:
            java.util.List r0 = r1.c
            int r0 = r0.size()
            if (r5 >= r0) goto L83
            java.util.List r0 = r1.c
            java.lang.Object r0 = r0.get(r5)
            o.bi6 r0 = (o.bi6) r0
            int r6 = r1.b     // Catch: java.io.IOException -> L77
            r7 = r20
            o.zb1 r6 = getSegmentIndex(r7, r6, r0)     // Catch: java.io.IOException -> L73
            if (r6 == 0) goto L67
            r8 = r24
            int r10 = r6.d(r8)
            r11 = -1
            if (r10 == r11) goto L5f
            java.lang.String r11 = r0.c
            o.rb6 r12 = r0.j()
            if (r12 == 0) goto L36
            addSegment(r2, r11, r12, r4)
        L36:
            o.rb6 r0 = r0.i()
            if (r0 == 0) goto L3f
            addSegment(r2, r11, r0, r4)
        L3f:
            long r12 = r6.f()
            long r14 = (long) r10
            long r14 = r14 + r12
            r16 = 1
            long r14 = r14 - r16
        L49:
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 > 0) goto L7d
            long r18 = r6.getTimeUs(r12)
            long r0 = r2 + r18
            o.rb6 r10 = r6.b(r12)
            addSegment(r0, r11, r10, r4)
            long r12 = r12 + r16
            r1 = r21
            goto L49
        L5f:
            com.google.android.exoplayer2.offline.DownloadException r0 = new com.google.android.exoplayer2.offline.DownloadException
            java.lang.String r1 = "Unbounded segment index"
            r0.<init>(r1)
            throw r0
        L67:
            r8 = r24
            com.google.android.exoplayer2.offline.DownloadException r0 = new com.google.android.exoplayer2.offline.DownloadException     // Catch: java.io.IOException -> L71
            java.lang.String r1 = "Missing segment index"
            r0.<init>(r1)     // Catch: java.io.IOException -> L71
            throw r0     // Catch: java.io.IOException -> L71
        L71:
            r0 = move-exception
            goto L7b
        L73:
            r0 = move-exception
        L74:
            r8 = r24
            goto L7b
        L77:
            r0 = move-exception
            r7 = r20
            goto L74
        L7b:
            if (r26 == 0) goto L82
        L7d:
            int r5 = r5 + 1
            r1 = r21
            goto L8
        L82:
            throw r0
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.offline.DashDownloader.addSegmentsForAdaptationSet(com.google.android.exoplayer2.upstream.a, o.zc, long, long, boolean, java.util.ArrayList):void");
    }

    @Nullable
    private static zb1 getSegmentIndex(a aVar, int i, bi6 bi6Var) throws IOException, InterruptedException {
        zb1 h = bi6Var.h();
        if (h != null) {
            return h;
        }
        jo0 a = ac1.a(aVar, i, bi6Var);
        if (a == null) {
            return null;
        }
        return new bc1(a, bi6Var.d);
    }

    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    public mb1 getManifest(a aVar, DataSpec dataSpec) throws IOException {
        return (mb1) h.e(aVar, new nb1(), dataSpec, 4);
    }

    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    public List<SegmentDownloader.Segment> getSegments(a aVar, mb1 mb1Var, boolean z) throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < mb1Var.d(); i++) {
            do5 c = mb1Var.c(i);
            long a = C.a(c.b);
            long f = mb1Var.f(i);
            int i2 = 0;
            for (List list = c.c; i2 < list.size(); list = list) {
                addSegmentsForAdaptationSet(aVar, (zc) list.get(i2), a, f, z, arrayList);
                i2++;
            }
        }
        return arrayList;
    }
}
