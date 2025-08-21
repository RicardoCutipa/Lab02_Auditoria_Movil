package o;

import android.os.Build;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class kv0 implements kk1 {
    public final List a;

    public kv0() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new l45());
        if (Build.VERSION.SDK_INT >= 23) {
            arrayList.add(new na1());
        }
        arrayList.add(new r79());
    }

    @Override // o.kk1
    public String a(String str, String str2) {
        ParsingException parsingException;
        String a;
        ParsingException parsingException2 = null;
        for (kk1 kk1Var : this.a) {
            a38 b = a38.b();
            try {
                a = kk1Var.a(str, str2);
                b.a(kk1Var.getType() + " deobfuscate success");
            } catch (Exception e) {
                b.a(kk1Var.getType() + " deobfuscate fail");
                if (parsingException2 == null) {
                    if (e instanceof ParsingException) {
                        parsingException = (ParsingException) e;
                    } else {
                        parsingException = new ParsingException("deobfuscated fail", e);
                    }
                    parsingException2 = parsingException;
                }
            }
            if (!TextUtils.isEmpty(a)) {
                ga2.a().e(kk1Var.getType());
                return a;
            }
            continue;
        }
        if (parsingException2 != null) {
            throw parsingException2;
        }
        throw new ParsingException("can not deobfuscate param");
    }

    @Override // o.kk1
    public String getType() {
        return "combine";
    }
}
