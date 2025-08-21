package o;

import android.app.Activity;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.DetailPopupView;
/* loaded from: classes3.dex */
public class di5 implements u3 {
    public LocalVideoAlbumInfo a;
    public Activity b;
    public boolean c = true;

    public di5(Activity activity, LocalVideoAlbumInfo localVideoAlbumInfo) {
        this.a = localVideoAlbumInfo;
        this.b = activity;
    }

    public String a() {
        LocalVideoAlbumInfo localVideoAlbumInfo = this.a;
        if (localVideoAlbumInfo != null) {
            return localVideoAlbumInfo.getContentType();
        }
        return "";
    }

    public String b() {
        LocalVideoAlbumInfo localVideoAlbumInfo = this.a;
        if (localVideoAlbumInfo != null) {
            return localVideoAlbumInfo.getFilePath();
        }
        return "";
    }

    public boolean c() {
        LocalVideoAlbumInfo localVideoAlbumInfo = this.a;
        if (localVideoAlbumInfo != null && localVideoAlbumInfo.getNetVideoInfo() != null && this.a.getNetVideoInfo().getCover() != null) {
            return true;
        }
        return false;
    }

    @Override // o.u3
    public void execute() {
        if (vv7.U(this.b) && c()) {
            CommonPopupView p = CommonPopupView.p(this.b);
            p.setContentView(DetailPopupView.C(p, this.a));
            p.w();
        }
    }
}
