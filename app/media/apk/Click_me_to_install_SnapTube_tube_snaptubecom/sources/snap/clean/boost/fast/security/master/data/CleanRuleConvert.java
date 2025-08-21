package snap.clean.boost.fast.security.master.data;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.b;
import o.b03;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class CleanRuleConvert {
    public final i14 a = b.b(new tu2() { // from class: snap.clean.boost.fast.security.master.data.CleanRuleConvert$mGson$2
        @Override // o.tu2
        @NotNull
        public final b03 invoke() {
            return new b03();
        }
    });
    public final i14 b = b.b(new tu2() { // from class: snap.clean.boost.fast.security.master.data.CleanRuleConvert$mTypeToken$2
        @Override // o.tu2
        public final Type invoke() {
            return new TypeToken<List<? extends CleanRule>>() { // from class: snap.clean.boost.fast.security.master.data.CleanRuleConvert$mTypeToken$2.1
            }.getType();
        }
    });

    public final String a(List list) {
        if (list == null) {
            return null;
        }
        return b().y(list, c());
    }

    public final b03 b() {
        return (b03) this.a.getValue();
    }

    public final Type c() {
        Object value = this.b.getValue();
        cr3.e(value, "<get-mTypeToken>(...)");
        return (Type) value;
    }

    public final List d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (List) b().l(str, c());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }
}
