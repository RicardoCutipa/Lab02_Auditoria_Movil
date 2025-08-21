package o;

import com.snaptube.premium.search.SearchResultTransformer;
import com.snaptube.premium.search.model.BaseSuggestions;
/* loaded from: classes4.dex */
public class zz6 extends hw2 {

    /* loaded from: classes4.dex */
    public static final class a implements u46 {
        public final String a;

        @Override // o.u46
        /* renamed from: a */
        public BaseSuggestions process(String str) {
            try {
                return SearchResultTransformer.a(str);
            } catch (Exception unused) {
                return null;
            }
        }

        public a(String str) {
            this.a = str;
        }
    }

    public zz6(String str) {
        super(new a07(), new a(str));
    }
}
