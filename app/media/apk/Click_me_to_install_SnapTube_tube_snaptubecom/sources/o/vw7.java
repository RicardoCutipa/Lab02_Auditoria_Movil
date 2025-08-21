package o;

import android.database.Cursor;
import androidx.room.Index;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
/* loaded from: classes.dex */
public final class vw7 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    /* loaded from: classes.dex */
    public static final class a {
        public final String a;
        public final String b;
        public final int c;
        public final boolean d;
        public final int e;
        public final String f;
        public final int g;

        public a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.a = str;
            this.b = str2;
            this.d = z;
            this.e = i;
            this.c = c(str2);
            this.f = str3;
            this.g = i2;
        }

        public static boolean a(String str) {
            if (str.length() == 0) {
                return false;
            }
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt != '(') {
                    return false;
                }
                if (charAt == '(') {
                    i++;
                } else if (charAt == ')' && i - 1 == 0 && i2 != str.length() - 1) {
                    return false;
                }
            }
            if (i != 0) {
                return false;
            }
            return true;
        }

        public static boolean b(String str, String str2) {
            if (str2 == null) {
                return false;
            }
            if (str.equals(str2)) {
                return true;
            }
            if (!a(str)) {
                return false;
            }
            return str.substring(1, str.length() - 1).trim().equals(str2);
        }

        public static int c(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (!upperCase.contains("CHAR") && !upperCase.contains("CLOB") && !upperCase.contains("TEXT")) {
                if (upperCase.contains("BLOB")) {
                    return 5;
                }
                if (!upperCase.contains("REAL") && !upperCase.contains("FLOA") && !upperCase.contains("DOUB")) {
                    return 1;
                }
                return 4;
            }
            return 2;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.e != aVar.e || !this.a.equals(aVar.a) || this.d != aVar.d) {
                return false;
            }
            if (this.g == 1 && aVar.g == 2 && (str3 = this.f) != null && !b(str3, aVar.f)) {
                return false;
            }
            if (this.g == 2 && aVar.g == 1 && (str2 = aVar.f) != null && !b(str2, this.f)) {
                return false;
            }
            int i = this.g;
            if ((i == 0 || i != aVar.g || ((str = this.f) == null ? aVar.f == null : b(str, aVar.f))) && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int hashCode = ((this.a.hashCode() * 31) + this.c) * 31;
            if (this.d) {
                i = 1231;
            } else {
                i = 1237;
            }
            return ((hashCode + i) * 31) + this.e;
        }

        public String toString() {
            return "Column{name='" + this.a + "', type='" + this.b + "', affinity='" + this.c + "', notNull=" + this.d + ", primaryKeyPosition=" + this.e + ", defaultValue='" + this.f + "'}";
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final String a;
        public final String b;
        public final String c;
        public final List d;
        public final List e;

        public b(String str, String str2, String str3, List list, List list2) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = Collections.unmodifiableList(list);
            this.e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.a.equals(bVar.a) || !this.b.equals(bVar.b) || !this.c.equals(bVar.c) || !this.d.equals(bVar.d)) {
                return false;
            }
            return this.e.equals(bVar.e);
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + "', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
        }
    }

    /* loaded from: classes.dex */
    public static class c implements Comparable {
        public final int a;
        public final int b;
        public final String c;
        public final String d;

        public c(int i, int i2, String str, String str2) {
            this.a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(c cVar) {
            int i = this.a - cVar.a;
            if (i == 0) {
                return this.b - cVar.b;
            }
            return i;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        public final String a;
        public final boolean b;
        public final List c;
        public final List d;

        public d(String str, boolean z, List list) {
            this(str, z, list, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.b != dVar.b || !this.c.equals(dVar.c) || !this.d.equals(dVar.d)) {
                return false;
            }
            if (this.a.startsWith("index_")) {
                return dVar.a.startsWith("index_");
            }
            return this.a.equals(dVar.a);
        }

        public int hashCode() {
            int hashCode;
            if (this.a.startsWith("index_")) {
                hashCode = -1184239155;
            } else {
                hashCode = this.a.hashCode();
            }
            return (((((hashCode * 31) + (this.b ? 1 : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.a + "', unique=" + this.b + ", columns=" + this.c + ", orders=" + this.d + '}';
        }

        public d(String str, boolean z, List list, List list2) {
            this.a = str;
            this.b = z;
            this.c = list;
            this.d = (list2 == null || list2.size() == 0) ? Collections.nCopies(list.size(), Index.Order.ASC.name()) : list2;
        }
    }

    public vw7(String str, Map map, Set set, Set set2) {
        Set unmodifiableSet;
        this.a = str;
        this.b = Collections.unmodifiableMap(map);
        this.c = Collections.unmodifiableSet(set);
        if (set2 == null) {
            unmodifiableSet = null;
        } else {
            unmodifiableSet = Collections.unmodifiableSet(set2);
        }
        this.d = unmodifiableSet;
    }

    public static vw7 a(it7 it7Var, String str) {
        return new vw7(str, b(it7Var, str), d(it7Var, str), f(it7Var, str));
    }

    public static Map b(it7 it7Var, String str) {
        boolean z;
        Cursor i0 = it7Var.i0("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (i0.getColumnCount() > 0) {
                int columnIndex = i0.getColumnIndex("name");
                int columnIndex2 = i0.getColumnIndex("type");
                int columnIndex3 = i0.getColumnIndex("notnull");
                int columnIndex4 = i0.getColumnIndex("pk");
                int columnIndex5 = i0.getColumnIndex("dflt_value");
                while (i0.moveToNext()) {
                    String string = i0.getString(columnIndex);
                    String string2 = i0.getString(columnIndex2);
                    if (i0.getInt(columnIndex3) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hashMap.put(string, new a(string, string2, z, i0.getInt(columnIndex4), i0.getString(columnIndex5), 2));
                }
            }
            return hashMap;
        } finally {
            i0.close();
        }
    }

    public static List c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static Set d(it7 it7Var, String str) {
        HashSet hashSet = new HashSet();
        Cursor i0 = it7Var.i0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = i0.getColumnIndex("id");
            int columnIndex2 = i0.getColumnIndex("seq");
            int columnIndex3 = i0.getColumnIndex("table");
            int columnIndex4 = i0.getColumnIndex("on_delete");
            int columnIndex5 = i0.getColumnIndex("on_update");
            List<c> c2 = c(i0);
            int count = i0.getCount();
            for (int i = 0; i < count; i++) {
                i0.moveToPosition(i);
                if (i0.getInt(columnIndex2) == 0) {
                    int i2 = i0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : c2) {
                        if (cVar.a == i2) {
                            arrayList.add(cVar.c);
                            arrayList2.add(cVar.d);
                        }
                    }
                    hashSet.add(new b(i0.getString(columnIndex3), i0.getString(columnIndex4), i0.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            i0.close();
            return hashSet;
        } catch (Throwable th) {
            i0.close();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    public static d e(it7 it7Var, String str, boolean z) {
        String str2;
        Cursor i0 = it7Var.i0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = i0.getColumnIndex("seqno");
            int columnIndex2 = i0.getColumnIndex(BidResponsedEx.KEY_CID);
            int columnIndex3 = i0.getColumnIndex("name");
            int columnIndex4 = i0.getColumnIndex(CampaignEx.JSON_KEY_DESC);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (i0.moveToNext()) {
                    if (i0.getInt(columnIndex2) >= 0) {
                        int i = i0.getInt(columnIndex);
                        String string = i0.getString(columnIndex3);
                        if (i0.getInt(columnIndex4) > 0) {
                            str2 = "DESC";
                        } else {
                            str2 = "ASC";
                        }
                        treeMap.put(Integer.valueOf(i), string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                ArrayList arrayList2 = new ArrayList(treeMap2.size());
                arrayList2.addAll(treeMap2.values());
                d dVar = new d(str, z, arrayList, arrayList2);
                i0.close();
                return dVar;
            }
            i0.close();
            return null;
        } catch (Throwable th) {
            i0.close();
            throw th;
        }
    }

    public static Set f(it7 it7Var, String str) {
        Cursor i0 = it7Var.i0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = i0.getColumnIndex("name");
            int columnIndex2 = i0.getColumnIndex("origin");
            int columnIndex3 = i0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (i0.moveToNext()) {
                    if (com.snaptube.player_guide.c.a.equals(i0.getString(columnIndex2))) {
                        String string = i0.getString(columnIndex);
                        boolean z = true;
                        if (i0.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        d e = e(it7Var, string, z);
                        if (e == null) {
                            return null;
                        }
                        hashSet.add(e);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            i0.close();
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw7)) {
            return false;
        }
        vw7 vw7Var = (vw7) obj;
        String str = this.a;
        if (str == null ? vw7Var.a != null : !str.equals(vw7Var.a)) {
            return false;
        }
        Map map = this.b;
        if (map == null ? vw7Var.b != null : !map.equals(vw7Var.b)) {
            return false;
        }
        Set set2 = this.c;
        if (set2 == null ? vw7Var.c != null : !set2.equals(vw7Var.c)) {
            return false;
        }
        Set set3 = this.d;
        if (set3 == null || (set = vw7Var.d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.a;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        Map map = this.b;
        if (map != null) {
            i2 = map.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        Set set = this.c;
        if (set != null) {
            i3 = set.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
