package g3;

import g3.c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.UUID;
/* compiled from: Analytics.java */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1516a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f1517b;

    public d(c.a aVar, ArrayList arrayList) {
        this.f1517b = aVar;
        this.f1516a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1517b) {
            this.f1517b.b();
            c.a aVar = this.f1517b;
            if (aVar.f1507a == null) {
                aVar.f1507a = new f();
                this.f1517b.f1507a.f1520b = UUID.randomUUID().toString();
            }
            this.f1517b.f1507a.h(this.f1516a);
            c.a aVar2 = this.f1517b;
            f fVar = aVar2.f1507a;
            File file = aVar2.f1510d;
            fVar.getClass();
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File(file, fVar.f1519a)));
                objectOutputStream.writeObject(fVar);
                objectOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
