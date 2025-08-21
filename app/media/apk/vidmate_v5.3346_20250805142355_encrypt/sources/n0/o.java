package n0;

import android.util.SparseArray;
import com.google.auto.value.AutoValue;
@AutoValue
/* loaded from: classes.dex */
public abstract class o {

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final SparseArray<a> f2695a;

        static {
            a aVar = new a("UNKNOWN_MOBILE_SUBTYPE", 0, 0);
            a aVar2 = new a("GPRS", 1, 1);
            a aVar3 = new a("EDGE", 2, 2);
            a aVar4 = new a("UMTS", 3, 3);
            a aVar5 = new a("CDMA", 4, 4);
            a aVar6 = new a("EVDO_0", 5, 5);
            a aVar7 = new a("EVDO_A", 6, 6);
            a aVar8 = new a("RTT", 7, 7);
            a aVar9 = new a("HSDPA", 8, 8);
            a aVar10 = new a("HSUPA", 9, 9);
            a aVar11 = new a("HSPA", 10, 10);
            a aVar12 = new a("IDEN", 11, 11);
            a aVar13 = new a("EVDO_B", 12, 12);
            a aVar14 = new a("LTE", 13, 13);
            a aVar15 = new a("EHRPD", 14, 14);
            a aVar16 = new a("HSPAP", 15, 15);
            a aVar17 = new a("GSM", 16, 16);
            a aVar18 = new a("TD_SCDMA", 17, 17);
            a aVar19 = new a("IWLAN", 18, 18);
            a aVar20 = new a("LTE_CA", 19, 19);
            SparseArray<a> sparseArray = new SparseArray<>();
            f2695a = sparseArray;
            sparseArray.put(0, aVar);
            sparseArray.put(1, aVar2);
            sparseArray.put(2, aVar3);
            sparseArray.put(3, aVar4);
            sparseArray.put(4, aVar5);
            sparseArray.put(5, aVar6);
            sparseArray.put(6, aVar7);
            sparseArray.put(7, aVar8);
            sparseArray.put(8, aVar9);
            sparseArray.put(9, aVar10);
            sparseArray.put(10, aVar11);
            sparseArray.put(11, aVar12);
            sparseArray.put(12, aVar13);
            sparseArray.put(13, aVar14);
            sparseArray.put(14, aVar15);
            sparseArray.put(15, aVar16);
            sparseArray.put(16, aVar17);
            sparseArray.put(17, aVar18);
            sparseArray.put(18, aVar19);
            sparseArray.put(19, aVar20);
        }

        public a(String str, int i6, int i7) {
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final SparseArray<b> f2696a;

        static {
            b bVar = new b("MOBILE", 0, 0);
            b bVar2 = new b("WIFI", 1, 1);
            b bVar3 = new b("MOBILE_MMS", 2, 2);
            b bVar4 = new b("MOBILE_SUPL", 3, 3);
            b bVar5 = new b("MOBILE_DUN", 4, 4);
            b bVar6 = new b("MOBILE_HIPRI", 5, 5);
            b bVar7 = new b("WIMAX", 6, 6);
            b bVar8 = new b("BLUETOOTH", 7, 7);
            b bVar9 = new b("DUMMY", 8, 8);
            b bVar10 = new b("ETHERNET", 9, 9);
            b bVar11 = new b("MOBILE_FOTA", 10, 10);
            b bVar12 = new b("MOBILE_IMS", 11, 11);
            b bVar13 = new b("MOBILE_CBS", 12, 12);
            b bVar14 = new b("WIFI_P2P", 13, 13);
            b bVar15 = new b("MOBILE_IA", 14, 14);
            b bVar16 = new b("MOBILE_EMERGENCY", 15, 15);
            b bVar17 = new b("PROXY", 16, 16);
            b bVar18 = new b("VPN", 17, 17);
            b bVar19 = new b("NONE", 18, -1);
            SparseArray<b> sparseArray = new SparseArray<>();
            f2696a = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(1, bVar2);
            sparseArray.put(2, bVar3);
            sparseArray.put(3, bVar4);
            sparseArray.put(4, bVar5);
            sparseArray.put(5, bVar6);
            sparseArray.put(6, bVar7);
            sparseArray.put(7, bVar8);
            sparseArray.put(8, bVar9);
            sparseArray.put(9, bVar10);
            sparseArray.put(10, bVar11);
            sparseArray.put(11, bVar12);
            sparseArray.put(12, bVar13);
            sparseArray.put(13, bVar14);
            sparseArray.put(14, bVar15);
            sparseArray.put(15, bVar16);
            sparseArray.put(16, bVar17);
            sparseArray.put(17, bVar18);
            sparseArray.put(-1, bVar19);
        }

        public b(String str, int i6, int i7) {
        }
    }

    public abstract a a();

    public abstract b b();
}
