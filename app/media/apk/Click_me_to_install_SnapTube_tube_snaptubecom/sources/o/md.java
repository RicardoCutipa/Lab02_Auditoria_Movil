package o;

import android.text.TextUtils;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.premium.R;
/* loaded from: classes3.dex */
public class md implements u3 {
    public long a = -1;
    public String b;
    public String c;

    public md(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override // o.u3
    public void execute() {
        long j = this.a;
        if (j > 0) {
            pm4.b(j, DefaultPlaylist.FAVORITE_AUDIOS.getId());
        } else if (!TextUtils.isEmpty(this.b)) {
            pm4.c(this.b, DefaultPlaylist.FAVORITE_AUDIOS.getId());
        } else {
            return;
        }
        bv8.h(R.string.toast_added_to_playlist, 0);
    }
}
