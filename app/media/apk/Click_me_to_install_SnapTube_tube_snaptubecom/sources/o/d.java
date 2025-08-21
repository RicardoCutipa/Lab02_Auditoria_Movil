package o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Xml;
import androidx.lifecycle.Lifecycle;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public abstract class d {
    public static final Drawable a(Context context, int i) {
        cr3.f(context, "<this>");
        Drawable b = ln.b(context, i);
        if (b != null) {
            return b;
        }
        throw new IllegalStateException(cr3.o("Invalid resource ID: ", Integer.valueOf(i)).toString());
    }

    public static final Drawable b(Resources resources, int i, Resources.Theme theme) {
        cr3.f(resources, "<this>");
        Drawable f = androidx.core.content.res.a.f(resources, i, theme);
        if (f != null) {
            return f;
        }
        throw new IllegalStateException(cr3.o("Invalid resource ID: ", Integer.valueOf(i)).toString());
    }

    public static final Lifecycle c(Context context) {
        while (!(context instanceof j24)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return ((j24) context).getLifecycle();
    }

    public static final Drawable d(Context context, Resources resources, int i) {
        cr3.f(context, "<this>");
        cr3.f(resources, "resources");
        XmlResourceParser xml = resources.getXml(i);
        cr3.e(xml, "resources.getXml(resId)");
        int next = xml.next();
        while (next != 2 && next != 1) {
            next = xml.next();
        }
        if (next == 2) {
            if (Build.VERSION.SDK_INT < 24) {
                String name = xml.getName();
                if (cr3.a(name, "vector")) {
                    gl8 c = gl8.c(resources, xml, Xml.asAttributeSet(xml), context.getTheme());
                    cr3.e(c, "createFromXmlInner(resources, parser, attrs, theme)");
                    return c;
                } else if (cr3.a(name, "animated-vector")) {
                    zi a = zi.a(context, resources, xml, Xml.asAttributeSet(xml), context.getTheme());
                    cr3.e(a, "createFromXmlInner(this, resources, parser, attrs, theme)");
                    return a;
                }
            }
            return b(resources, i, context.getTheme());
        }
        throw new XmlPullParserException("No start tag found.");
    }
}
