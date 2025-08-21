package o;

import androidx.recyclerview.widget.g;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import java.util.List;
/* loaded from: classes4.dex */
public final class lt1 extends g.b {
    public final List a;
    public final List b;

    public lt1(List list, List list2) {
        cr3.f(list, "oldDataList");
        cr3.f(list2, "newDataList");
        this.a = list;
        this.b = list2;
    }

    public final boolean a(DownloadData downloadData, DownloadData downloadData2) {
        if (downloadData.g() != downloadData2.g()) {
            return false;
        }
        if (downloadData.g() != 100 && downloadData.g() != 101) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.g.b
    public boolean areContentsTheSame(int i, int i2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        LocalVideoAlbumInfo n;
        LocalVideoAlbumInfo n2;
        LocalVideoAlbumInfo n3;
        LocalVideoAlbumInfo n4;
        LocalVideoAlbumInfo n5;
        NetVideoInfo netVideoInfo;
        LocalVideoAlbumInfo n6;
        NetVideoInfo netVideoInfo2;
        DownloadData downloadData = (DownloadData) this.a.get(i);
        DownloadData downloadData2 = (DownloadData) this.b.get(i2);
        if (downloadData.d() instanceof VideoMyThingsCardModel) {
            Object d = downloadData.d();
            cr3.d(d, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            VideoMyThingsCardModel videoMyThingsCardModel = (VideoMyThingsCardModel) d;
            Object d2 = downloadData2.d();
            cr3.d(d2, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            VideoMyThingsCardModel videoMyThingsCardModel2 = (VideoMyThingsCardModel) d2;
            e74 q = videoMyThingsCardModel.q();
            String str6 = null;
            if (q != null && (n6 = q.n()) != null && (netVideoInfo2 = n6.getNetVideoInfo()) != null) {
                str = netVideoInfo2.getTitle();
            } else {
                str = null;
            }
            e74 q2 = videoMyThingsCardModel2.q();
            if (q2 != null && (n5 = q2.n()) != null && (netVideoInfo = n5.getNetVideoInfo()) != null) {
                str2 = netVideoInfo.getTitle();
            } else {
                str2 = null;
            }
            if (!cr3.a(str, str2)) {
                return false;
            }
            e74 q3 = videoMyThingsCardModel.q();
            if (q3 != null && (n4 = q3.n()) != null) {
                str3 = n4.getVideoTitle();
            } else {
                str3 = null;
            }
            e74 q4 = videoMyThingsCardModel2.q();
            if (q4 != null && (n3 = q4.n()) != null) {
                str4 = n3.getVideoTitle();
            } else {
                str4 = null;
            }
            if (!cr3.a(str3, str4)) {
                return false;
            }
            e74 q5 = videoMyThingsCardModel.q();
            if (q5 != null && (n2 = q5.n()) != null) {
                str5 = n2.getFilePath();
            } else {
                str5 = null;
            }
            e74 q6 = videoMyThingsCardModel2.q();
            if (q6 != null && (n = q6.n()) != null) {
                str6 = n.getFilePath();
            }
            if (!cr3.a(str5, str6) || !cr3.a(com.snaptube.premium.model.a.e(videoMyThingsCardModel.q().n()), com.snaptube.premium.model.a.e(videoMyThingsCardModel2.q().n()))) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.g.b
    public boolean areItemsTheSame(int i, int i2) {
        if (!((DownloadData) this.a.get(i)).b((DownloadData) this.b.get(i2)) && !a((DownloadData) this.a.get(i), (DownloadData) this.b.get(i2))) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.g.b
    public int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.g.b
    public int getOldListSize() {
        return this.a.size();
    }
}
