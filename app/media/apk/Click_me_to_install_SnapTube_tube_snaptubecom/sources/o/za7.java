package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class za7 extends rf0 {
    public static final Pattern g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    public static final Pattern h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    public static final Pattern i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public za7(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    public static za7 f(File file, long j, long j2, wf0 wf0Var) {
        File file2;
        String k;
        long j3;
        long j4;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            File l = l(file, wf0Var);
            if (l == null) {
                return null;
            }
            file2 = l;
            name = l.getName();
        } else {
            file2 = file;
        }
        Matcher matcher = i.matcher(name);
        if (!matcher.matches() || (k = wf0Var.k(Integer.parseInt(matcher.group(1)))) == null) {
            return null;
        }
        if (j == -1) {
            j3 = file2.length();
        } else {
            j3 = j;
        }
        if (j3 == 0) {
            return null;
        }
        long parseLong = Long.parseLong(matcher.group(2));
        if (j2 == C.TIME_UNSET) {
            j4 = Long.parseLong(matcher.group(3));
        } else {
            j4 = j2;
        }
        return new za7(k, parseLong, j3, j4, file2);
    }

    public static za7 g(File file, long j, wf0 wf0Var) {
        return f(file, j, C.TIME_UNSET, wf0Var);
    }

    public static za7 h(String str, long j, long j2) {
        return new za7(str, j, j2, C.TIME_UNSET, null);
    }

    public static za7 i(String str, long j) {
        return new za7(str, j, -1L, C.TIME_UNSET, null);
    }

    public static za7 j(String str, long j) {
        return new za7(str, j, -1L, C.TIME_UNSET, null);
    }

    public static File k(File file, int i2, long j, long j2) {
        return new File(file, i2 + "." + j + "." + j2 + ".v3.exo");
    }

    public static File l(File file, wf0 wf0Var) {
        String group;
        String name = file.getName();
        Matcher matcher = h.matcher(name);
        if (matcher.matches()) {
            group = ni8.T0(matcher.group(1));
            if (group == null) {
                return null;
            }
        } else {
            matcher = g.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            group = matcher.group(1);
        }
        File k = k((File) ju.i(file.getParentFile()), wf0Var.f(group), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (!file.renameTo(k)) {
            return null;
        }
        return k;
    }

    public za7 d(File file, long j) {
        ju.g(this.d);
        return new za7(this.a, this.b, this.c, j, file);
    }
}
