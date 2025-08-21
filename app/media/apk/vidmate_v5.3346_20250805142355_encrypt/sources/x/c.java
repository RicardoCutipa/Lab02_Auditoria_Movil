package x;

import android.net.Uri;
import java.util.HashSet;
/* compiled from: ContentUriTriggers.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f4602a = new HashSet();

    /* compiled from: ContentUriTriggers.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f4603a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f4604b;

        public a(Uri uri, boolean z5) {
            this.f4603a = uri;
            this.f4604b = z5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f4604b == aVar.f4604b && this.f4603a.equals(aVar.f4603a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return (this.f4603a.hashCode() * 31) + (this.f4604b ? 1 : 0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            return this.f4602a.equals(((c) obj).f4602a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4602a.hashCode();
    }
}
