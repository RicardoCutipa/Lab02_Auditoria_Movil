package o;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
/* loaded from: classes.dex */
public final class uj6 implements bi4 {
    public final Context a;

    public uj6(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    @Override // o.bi4
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return c(((Number) obj).intValue());
    }

    @Override // o.bi4
    public /* bridge */ /* synthetic */ Object b(Object obj) {
        return d(((Number) obj).intValue());
    }

    public boolean c(int i) {
        try {
            if (this.a.getResources().getResourceEntryName(i) == null) {
                return false;
            }
            return true;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    public Uri d(int i) {
        Uri parse = Uri.parse("android.resource://" + ((Object) this.a.getPackageName()) + '/' + i);
        cr3.e(parse, "parse(this)");
        return parse;
    }
}
