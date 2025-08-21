package o;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import o.uj1;
/* loaded from: classes2.dex */
public final class jf8 {
    public final Context a;
    public final uj1.a b;

    public jf8(Context context, uj1.a aVar) {
        cr3.f(context, "context");
        cr3.f(aVar, "deleteList");
        this.a = context;
        this.b = aVar;
    }

    public final Map a() {
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ContentResolver contentResolver = this.a.getContentResolver();
        if (contentResolver == null) {
            return linkedHashMap;
        }
        for (Uri uri : this.b.a()) {
            try {
                i = contentResolver.delete(uri, null, null);
            } catch (Exception unused) {
                i = -1;
            }
            String uri2 = uri.toString();
            cr3.e(uri2, "it.toString()");
            linkedHashMap.put(uri2, Integer.valueOf(i));
        }
        return linkedHashMap;
    }
}
