package o;

import com.mobiuspace.youtube.ump.proto.BufferedRange;
import com.mobiuspace.youtube.ump.proto.FormatId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
/* loaded from: classes4.dex */
public class cm3 {
    public FormatId a;
    public long b;
    public String c;
    public int d;
    public TreeMap e;
    public BufferedRange f;
    public long g;

    public List a() {
        ArrayList arrayList = new ArrayList(this.e.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public boolean b() {
        return ws4.i(this.c);
    }
}
