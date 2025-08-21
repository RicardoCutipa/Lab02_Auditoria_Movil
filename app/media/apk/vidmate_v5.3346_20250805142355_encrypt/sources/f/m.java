package f;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
/* compiled from: Person.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f1282a;

    /* renamed from: b  reason: collision with root package name */
    public IconCompat f1283b;

    /* renamed from: c  reason: collision with root package name */
    public String f1284c;

    /* renamed from: d  reason: collision with root package name */
    public String f1285d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1286f;

    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    public static class a {
        public static m a(Person person) {
            IconCompat iconCompat;
            b bVar = new b();
            bVar.f1287a = person.getName();
            if (person.getIcon() != null) {
                Icon icon = person.getIcon();
                PorterDuff.Mode mode = IconCompat.f149k;
                icon.getClass();
                int c6 = IconCompat.a.c(icon);
                if (c6 != 2) {
                    if (c6 != 4) {
                        if (c6 != 6) {
                            iconCompat = new IconCompat(-1);
                            iconCompat.f151b = icon;
                        } else {
                            Uri d2 = IconCompat.a.d(icon);
                            d2.getClass();
                            String uri = d2.toString();
                            uri.getClass();
                            iconCompat = new IconCompat(6);
                            iconCompat.f151b = uri;
                        }
                    } else {
                        Uri d6 = IconCompat.a.d(icon);
                        d6.getClass();
                        String uri2 = d6.toString();
                        uri2.getClass();
                        iconCompat = new IconCompat(4);
                        iconCompat.f151b = uri2;
                    }
                } else {
                    iconCompat = IconCompat.b(IconCompat.a.b(icon), IconCompat.a.a(icon));
                }
            } else {
                iconCompat = null;
            }
            bVar.f1288b = iconCompat;
            bVar.f1289c = person.getUri();
            bVar.f1290d = person.getKey();
            bVar.e = person.isBot();
            bVar.f1291f = person.isImportant();
            return new m(bVar);
        }

        public static Person b(m mVar) {
            Person.Builder name = new Person.Builder().setName(mVar.f1282a);
            IconCompat iconCompat = mVar.f1283b;
            Icon icon = null;
            if (iconCompat != null) {
                icon = iconCompat.g(null);
            }
            return name.setIcon(icon).setUri(mVar.f1284c).setKey(mVar.f1285d).setBot(mVar.e).setImportant(mVar.f1286f).build();
        }
    }

    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public CharSequence f1287a;

        /* renamed from: b  reason: collision with root package name */
        public IconCompat f1288b;

        /* renamed from: c  reason: collision with root package name */
        public String f1289c;

        /* renamed from: d  reason: collision with root package name */
        public String f1290d;
        public boolean e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f1291f;
    }

    public m(b bVar) {
        this.f1282a = bVar.f1287a;
        this.f1283b = bVar.f1288b;
        this.f1284c = bVar.f1289c;
        this.f1285d = bVar.f1290d;
        this.e = bVar.e;
        this.f1286f = bVar.f1291f;
    }
}
