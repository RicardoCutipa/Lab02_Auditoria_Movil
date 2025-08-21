package p3;

import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: NameValueList.java */
/* loaded from: classes.dex */
public final class b extends ArrayList<a> {
    @Override // java.util.AbstractCollection
    public final String toString() {
        if (size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<a> it = iterator();
        while (it.hasNext()) {
            a next = it.next();
            sb.append(next.f4088a);
            sb.append("=");
            sb.append(next.f4089b);
            sb.append("&");
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }
}
