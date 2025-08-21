package r;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
/* compiled from: TableInfo.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f4186a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, a> f4187b;

    /* renamed from: c  reason: collision with root package name */
    public final Set<b> f4188c;

    /* renamed from: d  reason: collision with root package name */
    public final Set<d> f4189d;

    /* compiled from: TableInfo.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f4190a;

        /* renamed from: b  reason: collision with root package name */
        public final String f4191b;

        /* renamed from: c  reason: collision with root package name */
        public final int f4192c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f4193d;
        public final int e;

        /* renamed from: f  reason: collision with root package name */
        public final String f4194f;

        /* renamed from: g  reason: collision with root package name */
        public final int f4195g;

        public a(String str, String str2, boolean z5, int i6, String str3, int i7) {
            this.f4190a = str;
            this.f4191b = str2;
            this.f4193d = z5;
            this.e = i6;
            int i8 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("INT")) {
                    i8 = 3;
                } else if (!upperCase.contains("CHAR") && !upperCase.contains("CLOB") && !upperCase.contains("TEXT")) {
                    if (!upperCase.contains("BLOB")) {
                        i8 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
                    }
                } else {
                    i8 = 2;
                }
            }
            this.f4192c = i8;
            this.f4194f = str3;
            this.f4195g = i7;
        }

        public final boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.e != aVar.e || !this.f4190a.equals(aVar.f4190a) || this.f4193d != aVar.f4193d) {
                return false;
            }
            if (this.f4195g == 1 && aVar.f4195g == 2 && (str3 = this.f4194f) != null && !str3.equals(aVar.f4194f)) {
                return false;
            }
            if (this.f4195g == 2 && aVar.f4195g == 1 && (str2 = aVar.f4194f) != null && !str2.equals(this.f4194f)) {
                return false;
            }
            int i6 = this.f4195g;
            if ((i6 == 0 || i6 != aVar.f4195g || ((str = this.f4194f) == null ? aVar.f4194f == null : str.equals(aVar.f4194f))) && this.f4192c == aVar.f4192c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i6;
            int hashCode = ((this.f4190a.hashCode() * 31) + this.f4192c) * 31;
            if (this.f4193d) {
                i6 = 1231;
            } else {
                i6 = 1237;
            }
            return ((hashCode + i6) * 31) + this.e;
        }

        public final String toString() {
            StringBuilder c6 = c.b.c("Column{name='");
            c6.append(this.f4190a);
            c6.append('\'');
            c6.append(", type='");
            c6.append(this.f4191b);
            c6.append('\'');
            c6.append(", affinity='");
            c6.append(this.f4192c);
            c6.append('\'');
            c6.append(", notNull=");
            c6.append(this.f4193d);
            c6.append(", primaryKeyPosition=");
            c6.append(this.e);
            c6.append(", defaultValue='");
            c6.append(this.f4194f);
            c6.append('\'');
            c6.append('}');
            return c6.toString();
        }
    }

    /* compiled from: TableInfo.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f4196a;

        /* renamed from: b  reason: collision with root package name */
        public final String f4197b;

        /* renamed from: c  reason: collision with root package name */
        public final String f4198c;

        /* renamed from: d  reason: collision with root package name */
        public final List<String> f4199d;
        public final List<String> e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.f4196a = str;
            this.f4197b = str2;
            this.f4198c = str3;
            this.f4199d = Collections.unmodifiableList(list);
            this.e = Collections.unmodifiableList(list2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.f4196a.equals(bVar.f4196a) || !this.f4197b.equals(bVar.f4197b) || !this.f4198c.equals(bVar.f4198c) || !this.f4199d.equals(bVar.f4199d)) {
                return false;
            }
            return this.e.equals(bVar.e);
        }

        public final int hashCode() {
            int hashCode = this.f4197b.hashCode();
            int hashCode2 = this.f4198c.hashCode();
            int hashCode3 = this.f4199d.hashCode();
            return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f4196a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder c6 = c.b.c("ForeignKey{referenceTable='");
            c6.append(this.f4196a);
            c6.append('\'');
            c6.append(", onDelete='");
            c6.append(this.f4197b);
            c6.append('\'');
            c6.append(", onUpdate='");
            c6.append(this.f4198c);
            c6.append('\'');
            c6.append(", columnNames=");
            c6.append(this.f4199d);
            c6.append(", referenceColumnNames=");
            c6.append(this.e);
            c6.append('}');
            return c6.toString();
        }
    }

    /* compiled from: TableInfo.java */
    /* renamed from: r.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0050c implements Comparable<C0050c> {

        /* renamed from: a  reason: collision with root package name */
        public final int f4200a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4201b;

        /* renamed from: c  reason: collision with root package name */
        public final String f4202c;

        /* renamed from: d  reason: collision with root package name */
        public final String f4203d;

        public C0050c(String str, int i6, int i7, String str2) {
            this.f4200a = i6;
            this.f4201b = i7;
            this.f4202c = str;
            this.f4203d = str2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(C0050c c0050c) {
            C0050c c0050c2 = c0050c;
            int i6 = this.f4200a - c0050c2.f4200a;
            if (i6 == 0) {
                return this.f4201b - c0050c2.f4201b;
            }
            return i6;
        }
    }

    /* compiled from: TableInfo.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final String f4204a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f4205b;

        /* renamed from: c  reason: collision with root package name */
        public final List<String> f4206c;

        public d(String str, boolean z5, List<String> list) {
            this.f4204a = str;
            this.f4205b = z5;
            this.f4206c = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f4205b != dVar.f4205b || !this.f4206c.equals(dVar.f4206c)) {
                return false;
            }
            if (this.f4204a.startsWith("index_")) {
                return dVar.f4204a.startsWith("index_");
            }
            return this.f4204a.equals(dVar.f4204a);
        }

        public final int hashCode() {
            int hashCode;
            if (this.f4204a.startsWith("index_")) {
                hashCode = -1184239155;
            } else {
                hashCode = this.f4204a.hashCode();
            }
            return this.f4206c.hashCode() + (((hashCode * 31) + (this.f4205b ? 1 : 0)) * 31);
        }

        public final String toString() {
            StringBuilder c6 = c.b.c("Index{name='");
            c6.append(this.f4204a);
            c6.append('\'');
            c6.append(", unique=");
            c6.append(this.f4205b);
            c6.append(", columns=");
            c6.append(this.f4206c);
            c6.append('}');
            return c6.toString();
        }
    }

    public c(String str, HashMap hashMap, HashSet hashSet, HashSet hashSet2) {
        Set<d> unmodifiableSet;
        this.f4186a = str;
        this.f4187b = Collections.unmodifiableMap(hashMap);
        this.f4188c = Collections.unmodifiableSet(hashSet);
        if (hashSet2 == null) {
            unmodifiableSet = null;
        } else {
            unmodifiableSet = Collections.unmodifiableSet(hashSet2);
        }
        this.f4189d = unmodifiableSet;
    }

    public static c a(t.a aVar, String str) {
        boolean z5;
        int i6;
        int i7;
        ArrayList arrayList;
        int i8;
        boolean z6;
        Cursor F = aVar.F("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (F.getColumnCount() > 0) {
                int columnIndex = F.getColumnIndex("name");
                int columnIndex2 = F.getColumnIndex("type");
                int columnIndex3 = F.getColumnIndex("notnull");
                int columnIndex4 = F.getColumnIndex("pk");
                int columnIndex5 = F.getColumnIndex("dflt_value");
                while (F.moveToNext()) {
                    String string = F.getString(columnIndex);
                    String string2 = F.getString(columnIndex2);
                    if (F.getInt(columnIndex3) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    hashMap.put(string, new a(string, string2, z6, F.getInt(columnIndex4), F.getString(columnIndex5), 2));
                }
            }
            F.close();
            HashSet hashSet = new HashSet();
            F = aVar.F("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = F.getColumnIndex("id");
                int columnIndex7 = F.getColumnIndex("seq");
                int columnIndex8 = F.getColumnIndex("table");
                int columnIndex9 = F.getColumnIndex("on_delete");
                int columnIndex10 = F.getColumnIndex("on_update");
                ArrayList b6 = b(F);
                int count = F.getCount();
                int i9 = 0;
                while (i9 < count) {
                    F.moveToPosition(i9);
                    if (F.getInt(columnIndex7) != 0) {
                        i6 = columnIndex6;
                        i7 = columnIndex7;
                        arrayList = b6;
                        i8 = count;
                    } else {
                        int i10 = F.getInt(columnIndex6);
                        i6 = columnIndex6;
                        ArrayList arrayList2 = new ArrayList();
                        i7 = columnIndex7;
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = b6.iterator();
                        while (it.hasNext()) {
                            ArrayList arrayList4 = b6;
                            C0050c c0050c = (C0050c) it.next();
                            int i11 = count;
                            if (c0050c.f4200a == i10) {
                                arrayList2.add(c0050c.f4202c);
                                arrayList3.add(c0050c.f4203d);
                            }
                            count = i11;
                            b6 = arrayList4;
                        }
                        arrayList = b6;
                        i8 = count;
                        hashSet.add(new b(F.getString(columnIndex8), F.getString(columnIndex9), F.getString(columnIndex10), arrayList2, arrayList3));
                    }
                    i9++;
                    columnIndex6 = i6;
                    columnIndex7 = i7;
                    count = i8;
                    b6 = arrayList;
                }
                F.close();
                F = aVar.F("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = F.getColumnIndex("name");
                    int columnIndex12 = F.getColumnIndex("origin");
                    int columnIndex13 = F.getColumnIndex("unique");
                    HashSet hashSet2 = null;
                    if (columnIndex11 != -1 && columnIndex12 != -1 && columnIndex13 != -1) {
                        HashSet hashSet3 = new HashSet();
                        while (F.moveToNext()) {
                            if ("c".equals(F.getString(columnIndex12))) {
                                String string3 = F.getString(columnIndex11);
                                if (F.getInt(columnIndex13) == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                d c6 = c(aVar, string3, z5);
                                if (c6 != null) {
                                    hashSet3.add(c6);
                                }
                            }
                        }
                        F.close();
                        hashSet2 = hashSet3;
                        return new c(str, hashMap, hashSet, hashSet2);
                    }
                    return new c(str, hashMap, hashSet, hashSet2);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static ArrayList b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < count; i6++) {
            cursor.moveToPosition(i6);
            arrayList.add(new C0050c(cursor.getString(columnIndex3), cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static d c(t.a aVar, String str, boolean z5) {
        Cursor F = aVar.F("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = F.getColumnIndex("seqno");
            int columnIndex2 = F.getColumnIndex("cid");
            int columnIndex3 = F.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (F.moveToNext()) {
                    if (F.getInt(columnIndex2) >= 0) {
                        int i6 = F.getInt(columnIndex);
                        treeMap.put(Integer.valueOf(i6), F.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z5, arrayList);
            }
            return null;
        } finally {
            F.close();
        }
    }

    public final boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.f4186a;
        if (str == null ? cVar.f4186a != null : !str.equals(cVar.f4186a)) {
            return false;
        }
        Map<String, a> map = this.f4187b;
        if (map == null ? cVar.f4187b != null : !map.equals(cVar.f4187b)) {
            return false;
        }
        Set<b> set2 = this.f4188c;
        if (set2 == null ? cVar.f4188c != null : !set2.equals(cVar.f4188c)) {
            return false;
        }
        Set<d> set3 = this.f4189d;
        if (set3 == null || (set = cVar.f4189d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public final int hashCode() {
        int i6;
        int i7;
        String str = this.f4186a;
        int i8 = 0;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i9 = i6 * 31;
        Map<String, a> map = this.f4187b;
        if (map != null) {
            i7 = map.hashCode();
        } else {
            i7 = 0;
        }
        int i10 = (i9 + i7) * 31;
        Set<b> set = this.f4188c;
        if (set != null) {
            i8 = set.hashCode();
        }
        return i10 + i8;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("TableInfo{name='");
        c6.append(this.f4186a);
        c6.append('\'');
        c6.append(", columns=");
        c6.append(this.f4187b);
        c6.append(", foreignKeys=");
        c6.append(this.f4188c);
        c6.append(", indices=");
        c6.append(this.f4189d);
        c6.append('}');
        return c6.toString();
    }
}
