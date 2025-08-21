package com.tencent.shadow.core.runtime;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.view.InflateException;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class XmlPullParserUtil {
    public static String getLayoutStartTagName(Resources resources, int i6) {
        int next;
        try {
            XmlResourceParser layout = resources.getLayout(i6);
            while (true) {
                next = layout.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return layout.getName();
            }
            throw new InflateException(layout.getPositionDescription() + ": No start tag found!");
        } catch (XmlPullParserException e) {
            InflateException inflateException = new InflateException(e.getMessage(), e);
            inflateException.setStackTrace(new StackTraceElement[0]);
            throw inflateException;
        } catch (Exception e6) {
            InflateException inflateException2 = new InflateException(e6.getMessage(), e6);
            inflateException2.setStackTrace(new StackTraceElement[0]);
            throw inflateException2;
        }
    }
}
