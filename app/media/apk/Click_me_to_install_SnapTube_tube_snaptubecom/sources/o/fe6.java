package o;

import com.snaptube.premium.R;
import o.ep4;
/* loaded from: classes4.dex */
public abstract class fe6 {
    public static final int a(int i) {
        ep4.a aVar = ep4.a;
        if (i == aVar.a()) {
            return R.drawable.ic_appmanager;
        }
        if (i == aVar.b()) {
            return R.drawable.ic_music;
        }
        if (i == aVar.c()) {
            return R.drawable.ic_image;
        }
        if (i == aVar.d()) {
            return R.drawable.ic_youtube;
        }
        throw new RuntimeException("Unsupported mediaType : " + i);
    }
}
