package com.google.android.exoplayer2.source.hls.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.source.hls.playlist.c;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import o.j43;
import o.nf8;
/* loaded from: classes2.dex */
public final class HlsDownloader extends SegmentDownloader<j43> {
    public HlsDownloader(Uri uri, List<StreamKey> list, DownloaderConstructorHelper downloaderConstructorHelper) {
        super(uri, list, downloaderConstructorHelper);
    }

    private void addMediaPlaylistDataSpecs(List<Uri> list, List<DataSpec> list2) {
        for (int i = 0; i < list.size(); i++) {
            list2.add(SegmentDownloader.getCompressibleDataSpec(list.get(i)));
        }
    }

    private void addSegment(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.a aVar, HashSet<Uri> hashSet, ArrayList<SegmentDownloader.Segment> arrayList) {
        String str = hlsMediaPlaylist.a;
        long j = hlsMediaPlaylist.f + aVar.f;
        String str2 = aVar.h;
        if (str2 != null) {
            Uri d = nf8.d(str, str2);
            if (hashSet.add(d)) {
                arrayList.add(new SegmentDownloader.Segment(j, SegmentDownloader.getCompressibleDataSpec(d)));
            }
        }
        arrayList.add(new SegmentDownloader.Segment(j, new DataSpec(nf8.d(str, aVar.a), aVar.j, aVar.k, null)));
    }

    private static j43 loadManifest(a aVar, DataSpec dataSpec) throws IOException {
        return (j43) h.e(aVar, new c(), dataSpec, 4);
    }

    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    public j43 getManifest(a aVar, DataSpec dataSpec) throws IOException {
        return loadManifest(aVar, dataSpec);
    }

    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    public List<SegmentDownloader.Segment> getSegments(a aVar, j43 j43Var, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (j43Var instanceof b) {
            addMediaPlaylistDataSpecs(((b) j43Var).d, arrayList);
        } else {
            arrayList.add(SegmentDownloader.getCompressibleDataSpec(Uri.parse(j43Var.a)));
        }
        ArrayList<SegmentDownloader.Segment> arrayList2 = new ArrayList<>();
        HashSet<Uri> hashSet = new HashSet<>();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            DataSpec dataSpec = (DataSpec) it2.next();
            arrayList2.add(new SegmentDownloader.Segment(0L, dataSpec));
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) loadManifest(aVar, dataSpec);
                List list = hlsMediaPlaylist.f208o;
                HlsMediaPlaylist.a aVar2 = null;
                for (int i = 0; i < list.size(); i++) {
                    HlsMediaPlaylist.a aVar3 = (HlsMediaPlaylist.a) list.get(i);
                    HlsMediaPlaylist.a aVar4 = aVar3.b;
                    if (aVar4 != null && aVar4 != aVar2) {
                        addSegment(hlsMediaPlaylist, aVar4, hashSet, arrayList2);
                        aVar2 = aVar4;
                    }
                    addSegment(hlsMediaPlaylist, aVar3, hashSet, arrayList2);
                }
            } catch (IOException e) {
                if (!z) {
                    throw e;
                }
            }
        }
        return arrayList2;
    }
}
