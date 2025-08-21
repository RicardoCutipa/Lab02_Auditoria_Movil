package com.snaptube.extractor.pluginlib.utils;

import java.io.IOException;
import kotlin.b;
import kotlin.text.Regex;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class ThrowableUtils {
    public static final ThrowableUtils a = new ThrowableUtils();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.extractor.pluginlib.utils.ThrowableUtils$REGEX_IPV4$2
        @Override // o.tu2
        @NotNull
        public final Regex invoke() {
            return new Regex("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}(:\\d+)?");
        }
    });
    public static final i14 c = b.b(new tu2() { // from class: com.snaptube.extractor.pluginlib.utils.ThrowableUtils$REGEX_IPV6$2
        @Override // o.tu2
        @NotNull
        public final Regex invoke() {
            return new Regex("([0-9a-fA-F]{1,4}(:[0-9a-fA-F]{1,4}){7}(:\\d+)?)");
        }
    });
    public static final i14 d = b.b(new tu2() { // from class: com.snaptube.extractor.pluginlib.utils.ThrowableUtils$REGEX_HASH$2
        @Override // o.tu2
        @NotNull
        public final Regex invoke() {
            return new Regex("(@|0x)[0-9a-f]{4,}");
        }
    });

    public final String a(String str) {
        if (str != null && str.length() != 0) {
            return c().replace(e().replace(d().replace(str, "***"), "***"), "***");
        }
        return str;
    }

    public final String b(Throwable th) {
        cr3.f(th, "e");
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            if (!(th instanceof IOException)) {
                return th.getMessage();
            }
            return a(th.getMessage());
        }
        return th.getClass().getSimpleName();
    }

    public final Regex c() {
        return (Regex) d.getValue();
    }

    public final Regex d() {
        return (Regex) b.getValue();
    }

    public final Regex e() {
        return (Regex) c.getValue();
    }
}
