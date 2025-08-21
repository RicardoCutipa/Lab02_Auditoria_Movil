package j;

import android.content.Context;
import android.os.UserManager;
/* compiled from: UserManagerCompat.java */
/* loaded from: classes.dex */
public final class c {
    public static boolean a(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }
}
