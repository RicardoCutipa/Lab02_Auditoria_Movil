package o;

import com.snaptube.premium.files.pojo.DownloadData;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class ft1 {

    /* loaded from: classes4.dex */
    public static final class a extends ft1 {
        public final List a;
        public final List b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list, List list2) {
            super(null);
            cr3.f(list, "pathList");
            cr3.f(list2, "idList");
            this.a = list;
            this.b = list2;
        }

        public final List a() {
            return this.b;
        }

        public final List b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (cr3.a(this.a, aVar.a) && cr3.a(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            List list = this.a;
            List list2 = this.b;
            return "DownloadListRemove(pathList=" + list + ", idList=" + list2 + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ft1 {
        public final DownloadData a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DownloadData downloadData) {
            super(null);
            cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
            this.a = downloadData;
        }

        public final DownloadData a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && cr3.a(this.a, ((b) obj).a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            DownloadData downloadData = this.a;
            return "DownloadingAdd(download=" + downloadData + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends ft1 {
        public final DownloadData a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DownloadData downloadData) {
            super(null);
            cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
            this.a = downloadData;
        }

        public final DownloadData a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && cr3.a(this.a, ((c) obj).a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            DownloadData downloadData = this.a;
            return "DownloadingChange(download=" + downloadData + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends ft1 {
        public final boolean a;

        public d(boolean z) {
            super(null);
            this.a = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.a == ((d) obj).a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            boolean z = this.a;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            boolean z = this.a;
            return "LocalChange(change=" + z + ")";
        }
    }

    public ft1() {
    }

    public /* synthetic */ ft1(nf1 nf1Var) {
        this();
    }
}
