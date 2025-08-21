package com.snaptube.plugin.extension.chooseformat.subtitles;

import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.nf1;
import o.rh2;
import o.wq7;
/* loaded from: classes3.dex */
public abstract class b {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final String a(Subtitle subtitle, String str) {
            cr3.f(subtitle, "subtitle");
            cr3.f(str, "videoTitle");
            String b = b(subtitle);
            String d = rh2.d(str);
            return b + "_" + d;
        }

        public final String b(Subtitle subtitle) {
            cr3.f(subtitle, "subtitle");
            String d = subtitle.d();
            String e = subtitle.e();
            int h = subtitle.h();
            return d + "_" + e + "_" + h;
        }

        public final String c(String str) {
            cr3.f(str, "subtitleFileName");
            List C0 = StringsKt__StringsKt.C0(str, new String[]{"_"}, false, 0, 6, null);
            if (C0.size() >= 4) {
                Object obj = C0.get(0);
                Object obj2 = C0.get(1);
                Object obj3 = C0.get(2);
                return wq7.G(str, obj + "_" + obj2 + "_" + obj3 + "_", "", false, 4, null);
            }
            return "";
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
