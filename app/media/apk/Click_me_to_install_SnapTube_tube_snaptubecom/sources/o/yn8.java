package o;

import android.view.View;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class yn8 extends k40 {
    public final LocalVideoAlbumInfo d;
    public final NetVideoInfo e;

    public yn8(String str, String str2, List list, LocalVideoAlbumInfo localVideoAlbumInfo, NetVideoInfo netVideoInfo) {
        super(str, str2, list);
        this.d = localVideoAlbumInfo;
        this.e = netVideoInfo;
    }

    @Override // o.k40
    public List g(View view) {
        return new ArrayList();
    }
}
