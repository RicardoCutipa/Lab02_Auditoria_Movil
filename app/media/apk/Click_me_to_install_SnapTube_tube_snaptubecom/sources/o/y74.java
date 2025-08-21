package o;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.files.view.DownloadThumbView;
import java.io.File;
/* loaded from: classes3.dex */
public class y74 implements u3 {
    public DownloadThumbView a;
    public String b;
    public String c;

    public y74(DownloadThumbView downloadThumbView, IMediaFile iMediaFile) {
        this(downloadThumbView, iMediaFile.L(), iMediaFile.z());
    }

    private void a() {
        DownloadThumbView downloadThumbView = this.a;
        if (downloadThumbView == null) {
            return;
        }
        Drawable i = sl4.i(downloadThumbView.getContext());
        String str = this.b;
        if (MediaUtil.n(di2.C(str))) {
            if (new File(str).exists()) {
                b(str);
            } else {
                b(this.c);
            }
        } else if (!TextUtils.isEmpty(str)) {
            kj3.k(this.a.getIvCover(), sl4.a(str), xi6.D0(i), null, null);
        } else if (!TextUtils.isEmpty(this.c)) {
            b(this.c);
        } else {
            this.a.getIvCover().setImageDrawable(i);
        }
    }

    public final void b(String str) {
        Drawable i = sl4.i(this.a.getContext());
        if (TextUtils.isEmpty(str)) {
            this.a.getIvCover().setImageDrawable(i);
        } else if (new File(str).exists()) {
            lj3.b(this.a).u(Uri.fromFile(new File(str)).toString()).j(i).x(i).q(this.a.getIvCover());
        } else {
            this.a.getIvCover().setImageDrawable(i);
        }
    }

    @Override // o.u3
    public void execute() {
        a();
    }

    public y74(DownloadThumbView downloadThumbView, String str, String str2) {
        this.a = downloadThumbView;
        this.c = str2;
        this.b = str;
    }
}
