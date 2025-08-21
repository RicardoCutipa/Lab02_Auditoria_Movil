package v1;

import android.text.TextUtils;
import java.text.ParseException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import y1.a;
/* compiled from: FirebaseABTesting.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final y1.a f4542a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4543b = "frc";

    /* renamed from: c  reason: collision with root package name */
    public Integer f4544c = null;

    public c(y1.a aVar) {
        this.f4542a = aVar;
    }

    public final void a(ArrayList arrayList) {
        String str;
        String str2;
        if (this.f4542a != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                String[] strArr = b.f4535g;
                ArrayList arrayList3 = new ArrayList();
                String[] strArr2 = b.f4535g;
                for (int i6 = 0; i6 < 5; i6++) {
                    String str3 = strArr2[i6];
                    if (!map.containsKey(str3)) {
                        arrayList3.add(str3);
                    }
                }
                if (arrayList3.isEmpty()) {
                    try {
                        Date parse = b.f4536h.parse((String) map.get("experimentStartTime"));
                        long parseLong = Long.parseLong((String) map.get("triggerTimeoutMillis"));
                        long parseLong2 = Long.parseLong((String) map.get("timeToLiveMillis"));
                        String str4 = (String) map.get("experimentId");
                        String str5 = (String) map.get("variantId");
                        if (map.containsKey("triggerEvent")) {
                            str2 = (String) map.get("triggerEvent");
                        } else {
                            str2 = "";
                        }
                        arrayList2.add(new b(str4, str5, str2, parse, parseLong, parseLong2));
                    } catch (NumberFormatException e) {
                        throw new a("Could not process experiment: one of the durations could not be converted into a long.", e);
                    } catch (ParseException e6) {
                        throw new a("Could not process experiment: parsing experiment start time failed.", e6);
                    }
                } else {
                    throw new a(String.format("The following keys are missing from the experiment info map: %s", arrayList3));
                }
            }
            if (arrayList2.isEmpty()) {
                y1.a aVar = this.f4542a;
                if (aVar != null) {
                    for (a.b bVar : aVar.e(this.f4543b)) {
                        this.f4542a.a(bVar.f4754b);
                    }
                    return;
                }
                throw new a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
            }
            HashSet hashSet = new HashSet();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                hashSet.add(((b) it2.next()).f4537a);
            }
            ArrayList<a.b> e7 = this.f4542a.e(this.f4543b);
            HashSet hashSet2 = new HashSet();
            for (a.b bVar2 : e7) {
                hashSet2.add(bVar2.f4754b);
            }
            ArrayList<a.b> arrayList4 = new ArrayList();
            for (a.b bVar3 : e7) {
                if (!hashSet.contains(bVar3.f4754b)) {
                    arrayList4.add(bVar3);
                }
            }
            for (a.b bVar4 : arrayList4) {
                this.f4542a.a(bVar4.f4754b);
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                b bVar5 = (b) it3.next();
                if (!hashSet2.contains(bVar5.f4537a)) {
                    arrayList5.add(bVar5);
                }
            }
            ArrayDeque arrayDeque = new ArrayDeque(this.f4542a.e(this.f4543b));
            if (this.f4544c == null) {
                this.f4544c = Integer.valueOf(this.f4542a.h(this.f4543b));
            }
            int intValue = this.f4544c.intValue();
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                b bVar6 = (b) it4.next();
                while (arrayDeque.size() >= intValue) {
                    this.f4542a.a(((a.b) arrayDeque.pollFirst()).f4754b);
                }
                String str6 = this.f4543b;
                bVar6.getClass();
                a.b bVar7 = new a.b();
                bVar7.f4753a = str6;
                bVar7.f4764m = bVar6.f4540d.getTime();
                bVar7.f4754b = bVar6.f4537a;
                bVar7.f4755c = bVar6.f4538b;
                if (TextUtils.isEmpty(bVar6.f4539c)) {
                    str = null;
                } else {
                    str = bVar6.f4539c;
                }
                bVar7.f4756d = str;
                bVar7.e = bVar6.e;
                bVar7.f4761j = bVar6.f4541f;
                this.f4542a.c(bVar7);
                arrayDeque.offer(bVar7);
            }
            return;
        }
        throw new a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    }
}
