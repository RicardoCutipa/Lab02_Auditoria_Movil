package o;

import android.icu.text.PluralRules;
import android.os.Build;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.HashMap;
import java.util.Locale;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes2.dex */
public final class uy5 {
    public static final uy5 a;
    public static final HashMap b;
    public static PluralRules c;

    /* loaded from: classes2.dex */
    public static abstract class a {
        public abstract int a(int i);
    }

    /* loaded from: classes2.dex */
    public static final class b extends a {
        @Override // o.uy5.a
        public int a(int i) {
            int i2 = i % 100;
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return 2;
            }
            if (i == 2) {
                return 4;
            }
            if (3 <= i2 && i2 < 11) {
                return 8;
            }
            if (11 <= i2 && i2 < 100) {
                return 16;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends a {
        @Override // o.uy5.a
        public int a(int i) {
            int i2 = i % 100;
            int i3 = i % 10;
            if (i3 == 1 && i2 != 11) {
                return 2;
            }
            if (2 <= i3 && i3 < 5 && (12 > i2 || i2 >= 15)) {
                return 8;
            }
            if (i3 != 0 && ((5 > i3 || i3 >= 10) && (11 > i2 || i2 >= 15))) {
                return 0;
            }
            return 16;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i == 0) {
                return 1;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            return 0;
                        }
                        return 16;
                    }
                    return 8;
                }
                return 4;
            }
            return 2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i == 1) {
                return 2;
            }
            if (2 <= i && i < 5) {
                return 8;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class f extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i >= 0 && i < 2) {
                return 2;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class g extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i == 0) {
                return 1;
            }
            if (i != 1) {
                return 0;
            }
            return 2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class h extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i == 0) {
                return 1;
            }
            if (i % 10 == 1 && i % 100 != 11) {
                return 2;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class i extends a {
        @Override // o.uy5.a
        public int a(int i) {
            int i2 = i % 100;
            int i3 = i % 10;
            if (i3 == 1 && (11 > i2 || i2 >= 20)) {
                return 2;
            }
            if (2 <= i3 && i3 < 10 && (11 > i2 || i2 >= 20)) {
                return 8;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class j extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i % 10 == 1 && i != 11) {
                return 2;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class k extends a {
        @Override // o.uy5.a
        public int a(int i) {
            int i2 = i % 100;
            if (i == 1) {
                return 2;
            }
            if (i != 0 && (2 > i2 || i2 >= 11)) {
                if (11 <= i2 && i2 < 20) {
                    return 16;
                }
                return 0;
            }
            return 8;
        }
    }

    /* loaded from: classes2.dex */
    public static final class l extends a {
        @Override // o.uy5.a
        public int a(int i) {
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class m extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i == 1) {
                return 2;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class n extends a {
        @Override // o.uy5.a
        public int a(int i) {
            int i2 = i % 100;
            int i3 = i % 10;
            if (i == 1) {
                return 2;
            }
            if (2 <= i3 && i3 < 5 && (12 > i2 || i2 >= 15)) {
                return 8;
            }
            if ((i3 >= 0 && i3 < 2) || ((5 <= i3 && i3 < 10) || (12 <= i2 && i2 < 15))) {
                return 16;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class o extends a {
        @Override // o.uy5.a
        public int a(int i) {
            int i2 = i % 100;
            if (i == 1) {
                return 2;
            }
            if (i != 0 && (1 > i2 || i2 >= 20)) {
                return 0;
            }
            return 8;
        }
    }

    /* loaded from: classes2.dex */
    public static final class p extends a {
        @Override // o.uy5.a
        public int a(int i) {
            int i2 = i % 100;
            if (i2 == 1) {
                return 2;
            }
            if (i2 == 2) {
                return 4;
            }
            if (3 <= i2 && i2 < 5) {
                return 8;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class q extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i >= 0 && i < 2) {
                return 2;
            }
            if (2 <= i && i < 11) {
                return 8;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class r extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i == 1) {
                return 2;
            }
            if (i != 2) {
                return 0;
            }
            return 4;
        }
    }

    /* loaded from: classes2.dex */
    public static final class s extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i == 0) {
                return 1;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            return 0;
                        }
                        return 16;
                    }
                    return 8;
                }
                return 4;
            }
            return 2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class t extends a {
        @Override // o.uy5.a
        public int a(int i) {
            if (i != 0 && i != 1) {
                return 0;
            }
            return 2;
        }
    }

    static {
        uy5 uy5Var = new uy5();
        a = uy5Var;
        b = new HashMap();
        if (Build.VERSION.SDK_INT < 24) {
            uy5Var.a(new String[]{"bem", "brx", "da", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "el", "en", "eo", "es", "et", "fi", "fo", "gl", "he", "iw", "it", "nb", "nl", "nn", "no", "sv", PubnativeRequest.Parameters.ASSET_FIELDS, "bg", "bn", DownloadCommon.DOWNLOAD_REPORT_CANCEL, "eu", "fur", "fy", "gu", "ha", "is", "ku", "lb", "ml", "mr", "nah", "ne", "om", "or", "pa", "pap", "ps", "so", "sq", "sw", "ta", "te", "tk", "ur", "zu", "mn", "gsw", "chr", "rm", "pt", "an", "ast", "lo", "uz"}, new m());
            uy5Var.a(new String[]{"cs", "sk"}, new e());
            uy5Var.a(new String[]{"ff", "fr", "kab"}, new f());
            uy5Var.a(new String[]{"hr", "ru", "sr", "uk", "be", "bs", com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH}, new c());
            uy5Var.a(new String[]{"lv"}, new h());
            uy5Var.a(new String[]{"lt"}, new i());
            uy5Var.a(new String[]{"pl"}, new n());
            uy5Var.a(new String[]{"ro", "mo"}, new o());
            uy5Var.a(new String[]{"sl"}, new p());
            uy5Var.a(new String[]{"ar"}, new b());
            uy5Var.a(new String[]{"mk"}, new j());
            uy5Var.a(new String[]{"cy"}, new s());
            uy5Var.a(new String[]{TtmlNode.TAG_BR}, new d());
            uy5Var.a(new String[]{"lag"}, new g());
            uy5Var.a(new String[]{"shi"}, new q());
            uy5Var.a(new String[]{"mt"}, new k());
            uy5Var.a(new String[]{"ga", "se", "sma", "smi", "smj", "smn", SnapAdConstants.VALUE_FEATURE_SMS}, new r());
            uy5Var.a(new String[]{"ak", "am", "bh", "fil", "tl", "guw", "hi", BidResponsed.KEY_LN, "mg", "nso", "ti", "wa"}, new t());
            uy5Var.a(new String[]{"az", "bm", "fa", "ig", "hu", "ja", "kde", "kea", "ko", "my", "ses", "sg", "to", "tr", "vi", "wo", "yo", "zh", "bo", "dz", "id", "jv", "jw", "ka", "km", "kn", "ms", "th", "in"}, new l());
        }
    }

    public final void a(String[] strArr, a aVar) {
        int length = strArr.length;
        int i2 = 0;
        while (i2 < length) {
            String str = strArr[i2];
            i2++;
            b.put(str, aVar);
        }
    }

    public final PluralRules b() {
        PluralRules forLocale;
        if (c == null) {
            forLocale = PluralRules.forLocale(Locale.getDefault());
            c = forLocale;
        }
        return c;
    }

    public final String c(String str, int i2) {
        String select;
        cr3.f(str, "language");
        if (Build.VERSION.SDK_INT >= 24) {
            PluralRules b2 = b();
            if (b2 != null) {
                select = b2.select(i2);
                return select;
            }
            return null;
        }
        a aVar = (a) b.get(str);
        if (aVar == null) {
            return null;
        }
        return a.d(aVar.a(i2));
    }

    public final String d(int i2) {
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 4) {
                    if (i2 != 8) {
                        if (i2 != 16) {
                            return "other";
                        }
                        return "many";
                    }
                    return "few";
                }
                return "two";
            }
            return "one";
        }
        return "zero";
    }
}
