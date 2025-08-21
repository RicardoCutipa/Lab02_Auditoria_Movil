package o;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ui.R$string;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Locale;
/* loaded from: classes2.dex */
public class mi1 implements w68 {
    public final Resources a;

    public mi1(Resources resources) {
        this.a = (Resources) ju.e(resources);
    }

    public static int i(Format format) {
        int h = ys4.h(format.i);
        if (h != -1) {
            return h;
        }
        if (ys4.k(format.f) != null) {
            return 2;
        }
        if (ys4.b(format.f) != null) {
            return 1;
        }
        if (format.n != -1 || format.f178o != -1) {
            return 2;
        }
        if (format.v == -1 && format.w == -1) {
            return -1;
        }
        return 1;
    }

    @Override // o.w68
    public String a(Format format) {
        String e;
        int i = i(format);
        if (i == 2) {
            e = j(h(format), g(format), c(format));
        } else if (i == 1) {
            e = j(e(format), b(format), c(format));
        } else {
            e = e(format);
        }
        if (e.length() == 0) {
            return this.a.getString(R$string.exo_track_unknown);
        }
        return e;
    }

    public final String b(Format format) {
        int i = format.v;
        if (i != -1 && i >= 1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 6 && i != 7) {
                        if (i != 8) {
                            return this.a.getString(R$string.exo_track_surround);
                        }
                        return this.a.getString(R$string.exo_track_surround_7_point_1);
                    }
                    return this.a.getString(R$string.exo_track_surround_5_point_1);
                }
                return this.a.getString(R$string.exo_track_stereo);
            }
            return this.a.getString(R$string.exo_track_mono);
        }
        return "";
    }

    public final String c(Format format) {
        int i = format.e;
        if (i == -1) {
            return "";
        }
        return this.a.getString(R$string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    public final String d(Format format) {
        if (TextUtils.isEmpty(format.b)) {
            return "";
        }
        return format.b;
    }

    public final String e(Format format) {
        String j = j(f(format), h(format));
        if (TextUtils.isEmpty(j)) {
            return d(format);
        }
        return j;
    }

    public final String f(Format format) {
        Locale locale;
        String str = format.A;
        if (!TextUtils.isEmpty(str) && !C.LANGUAGE_UNDETERMINED.equals(str)) {
            if (ni8.a >= 21) {
                locale = Locale.forLanguageTag(str);
            } else {
                locale = new Locale(str);
            }
            return locale.getDisplayName();
        }
        return "";
    }

    public final String g(Format format) {
        int i = format.n;
        int i2 = format.f178o;
        if (i != -1 && i2 != -1) {
            return this.a.getString(R$string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
        }
        return "";
    }

    public final String h(Format format) {
        String str;
        if ((format.d & 2) != 0) {
            str = this.a.getString(R$string.exo_track_role_alternate);
        } else {
            str = "";
        }
        if ((format.d & 4) != 0) {
            str = j(str, this.a.getString(R$string.exo_track_role_supplementary));
        }
        if ((format.d & 8) != 0) {
            str = j(str, this.a.getString(R$string.exo_track_role_commentary));
        }
        if ((format.d & 1088) != 0) {
            return j(str, this.a.getString(R$string.exo_track_role_closed_captions));
        }
        return str;
    }

    public final String j(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                if (TextUtils.isEmpty(str)) {
                    str = str2;
                } else {
                    str = this.a.getString(R$string.exo_item_list, str, str2);
                }
            }
        }
        return str;
    }
}
