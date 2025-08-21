package o;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes3.dex */
public class n40 implements vl3 {
    public static final List c = new LinkedList();
    public final Set a = new HashSet();
    public final Map b = new HashMap();

    @Override // o.vl3
    public View a(int i) {
        if (i != 0) {
            List list = (List) this.b.get(Integer.valueOf(i));
            if (list != null && !list.isEmpty()) {
                View view = (View) list.remove(0);
                ProductionEnv.d("InflatePool", "get inflated view from cache: " + bk6.c(view.getContext(), i));
                j16.a().b(i);
                return view;
            } else if (this.a.contains(Integer.valueOf(i))) {
                j16.a().c(i);
                return null;
            } else {
                return null;
            }
        }
        return null;
    }

    @Override // o.vl3
    public void b(Context context, int i, View view, ViewGroup viewGroup) {
        if (view != null && viewGroup != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Resources resources = context.getResources();
            try {
                if (TextUtils.equals(resources.getResourceTypeName(i), TtmlNode.TAG_LAYOUT)) {
                    XmlResourceParser layout = resources.getLayout(i);
                    AttributeSet asAttributeSet = Xml.asAttributeSet(layout);
                    c(layout);
                    view.setLayoutParams(viewGroup.generateLayoutParams(asAttributeSet));
                    if (ProductionEnv.isLoggable()) {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        ProductionEnv.d("InflatePool", "generateLayoutParams duration: " + (currentTimeMillis2 - currentTimeMillis));
                    }
                    if (layout != null) {
                        layout.close();
                    }
                }
            } catch (Throwable th) {
                if (ProductionEnv.isLoggable()) {
                    ProductionEnv.errorLog("InflatePool", "set layout error for " + bk6.c(context, i), th);
                }
            }
        }
    }

    public final void c(XmlPullParser xmlPullParser) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return;
        }
        throw new InflateException(xmlPullParser.getPositionDescription() + ": No start tag found!");
    }
}
