package com.wandoujia.download.rpc;

import android.text.TextUtils;
import android.util.Pair;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.wandoujia.download.rpc.DownloadConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class InnerDownloadFilter {
    public List a;

    /* loaded from: classes4.dex */
    public enum FilterArea {
        CONTENT("resource_type"),
        STATUS("status"),
        SIZE(DownloadModel.TOTAL_BYTES),
        VISIBLE("visible"),
        EXTRA("resource_extras");
        
        private final String column;

        FilterArea(String str) {
            this.column = str;
        }

        public String getColumnName() {
            return this.column;
        }
    }

    /* loaded from: classes4.dex */
    public enum Operator {
        MORE,
        LESS,
        EQUAL,
        LIKE
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public List a;
        public boolean b;

        /* renamed from: com.wandoujia.download.rpc.InnerDownloadFilter$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0480a {
            public FilterArea a;
            public Operator b;
            public List c;

            public C0480a(FilterArea filterArea, Operator operator, List list) {
                this.a = filterArea;
                this.b = operator;
                this.c = list;
            }
        }

        public InnerDownloadFilter a() {
            if (this.b) {
                for (C0480a c0480a : this.a) {
                    if (c0480a.a.equals(FilterArea.CONTENT.getColumnName()) || c0480a.a.equals(FilterArea.STATUS.getColumnName())) {
                        if (c0480a.c.size() > 1) {
                            throw new IllegalArgumentException("when has size info, content or status value can't be more than one");
                        }
                    }
                }
            }
            return new InnerDownloadFilter(this.a);
        }

        public a b(List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                if (!TextUtils.isEmpty((CharSequence) pair.first) && !TextUtils.isEmpty((CharSequence) pair.second)) {
                    arrayList.add("'%\"" + ((String) pair.first) + "\":\"" + ((String) pair.second) + "\"%'");
                }
            }
            this.a.add(new C0480a(FilterArea.EXTRA, Operator.LIKE, arrayList));
            return this;
        }

        public a c(Operator operator, int i) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(i));
            this.a.add(new C0480a(FilterArea.SIZE, operator, arrayList));
            this.b = true;
            return this;
        }

        public a d(List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf((Integer) it2.next()));
            }
            this.a.add(new C0480a(FilterArea.STATUS, Operator.EQUAL, arrayList));
            return this;
        }

        public a e(List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((DownloadConstants.ResourceType) it2.next()).ordinal()));
            }
            this.a.add(new C0480a(FilterArea.CONTENT, Operator.EQUAL, arrayList));
            return this;
        }

        public a f(boolean z) {
            ArrayList arrayList = new ArrayList(1);
            if (z) {
                arrayList.add(String.valueOf(1));
            } else {
                arrayList.add(String.valueOf(0));
            }
            this.a.add(new C0480a(FilterArea.VISIBLE, Operator.EQUAL, arrayList));
            return this;
        }

        public a() {
            this.a = new ArrayList();
            this.b = false;
        }
    }

    public InnerDownloadFilter(List list) {
        new ArrayList();
        this.a = list;
    }

    public static a b() {
        return new a();
    }

    public List a() {
        return this.a;
    }
}
