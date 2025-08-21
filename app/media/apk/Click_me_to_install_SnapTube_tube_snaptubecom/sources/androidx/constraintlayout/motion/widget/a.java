package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import o.fy3;
import o.kn7;
import o.n02;
import o.ov4;
import o.wd1;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class a {
    public final MotionLayout a;
    public MotionEvent n;
    public MotionLayout.g q;
    public boolean r;
    public final d s;
    public float t;
    public float u;
    public kn7 b = null;
    public b c = null;
    public boolean d = false;
    public ArrayList e = new ArrayList();
    public b f = null;
    public ArrayList g = new ArrayList();
    public SparseArray h = new SparseArray();
    public HashMap i = new HashMap();
    public SparseIntArray j = new SparseIntArray();
    public boolean k = false;
    public int l = 400;
    public int m = 0;

    /* renamed from: o  reason: collision with root package name */
    public boolean f27o = false;
    public boolean p = false;

    /* renamed from: androidx.constraintlayout.motion.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class animation.InterpolatorC0005a implements Interpolator {
        public final /* synthetic */ n02 a;

        public animation.InterpolatorC0005a(n02 n02Var) {
            this.a = n02Var;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.a.a(f);
        }
    }

    public a(Context context, MotionLayout motionLayout, int i) {
        this.a = motionLayout;
        this.s = new d(motionLayout);
        K(context, i);
        SparseArray sparseArray = this.h;
        int i2 = R$id.motion_base;
        sparseArray.put(i2, new androidx.constraintlayout.widget.a());
        this.i.put("motion_base", Integer.valueOf(i2));
    }

    public static String a0(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(indexOf + 1);
    }

    public float A() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.l();
        }
        return 0.0f;
    }

    public float B() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.m();
        }
        return 0.0f;
    }

    public float C() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.n();
        }
        return 0.0f;
    }

    public float D() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.o();
        }
        return 0.0f;
    }

    public float E() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.i;
        }
        return 0.0f;
    }

    public int F() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.d;
        }
        return -1;
    }

    public b G(int i) {
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            if (bVar.a == i) {
                return bVar;
            }
        }
        return null;
    }

    public List H(int i) {
        int y = y(i);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            if (bVar.d == y || bVar.c == y) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final boolean I(int i) {
        int i2 = this.j.get(i);
        int size = this.j.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            int i3 = size - 1;
            if (size < 0) {
                return true;
            }
            i2 = this.j.get(i2);
            size = i3;
        }
        return false;
    }

    public final boolean J() {
        if (this.q != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void K(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            int eventType = xml.getEventType();
            b bVar = null;
            while (true) {
                char c = 1;
                if (eventType != 1) {
                    if (eventType != 0) {
                        if (eventType != 2) {
                            continue;
                        } else {
                            String name = xml.getName();
                            if (this.k) {
                                PrintStream printStream = System.out;
                                printStream.println("parsing = " + name);
                            }
                            switch (name.hashCode()) {
                                case -1349929691:
                                    if (name.equals("ConstraintSet")) {
                                        c = 5;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -1239391468:
                                    if (name.equals("KeyFrameSet")) {
                                        c = '\b';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -687739768:
                                    if (name.equals("Include")) {
                                        c = 7;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 61998586:
                                    if (name.equals("ViewTransition")) {
                                        c = '\t';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 269306229:
                                    if (name.equals("Transition")) {
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 312750793:
                                    if (name.equals("OnClick")) {
                                        c = 3;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 327855227:
                                    if (name.equals("OnSwipe")) {
                                        c = 2;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 793277014:
                                    if (name.equals("MotionScene")) {
                                        c = 0;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1382829617:
                                    if (name.equals("StateSet")) {
                                        c = 4;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1942574248:
                                    if (name.equals("include")) {
                                        c = 6;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                default:
                                    c = 65535;
                                    break;
                            }
                            switch (c) {
                                case 0:
                                    O(context, xml);
                                    continue;
                                case 1:
                                    ArrayList arrayList = this.e;
                                    bVar = new b(this, context, xml);
                                    arrayList.add(bVar);
                                    if (this.c == null && !bVar.b) {
                                        this.c = bVar;
                                        if (bVar.l != null) {
                                            this.c.l.w(this.r);
                                        }
                                    }
                                    if (bVar.b) {
                                        if (bVar.c == -1) {
                                            this.f = bVar;
                                        } else {
                                            this.g.add(bVar);
                                        }
                                        this.e.remove(bVar);
                                        continue;
                                    } else {
                                        continue;
                                    }
                                case 2:
                                    if (bVar == null) {
                                        String resourceEntryName = context.getResources().getResourceEntryName(i);
                                        int lineNumber = xml.getLineNumber();
                                        Log.v("MotionScene", " OnSwipe (" + resourceEntryName + ".xml:" + lineNumber + ")");
                                    }
                                    if (bVar != null) {
                                        bVar.l = new androidx.constraintlayout.motion.widget.b(context, this.a, xml);
                                        continue;
                                    } else {
                                        continue;
                                    }
                                case 3:
                                    if (bVar != null) {
                                        bVar.u(context, xml);
                                        continue;
                                    } else {
                                        continue;
                                    }
                                case 4:
                                    this.b = new kn7(context, xml);
                                    continue;
                                case 5:
                                    L(context, xml);
                                    continue;
                                case 6:
                                case 7:
                                    N(context, xml);
                                    continue;
                                case '\b':
                                    fy3 fy3Var = new fy3(context, xml);
                                    if (bVar != null) {
                                        bVar.k.add(fy3Var);
                                        continue;
                                    } else {
                                        continue;
                                    }
                                case '\t':
                                    this.s.a(new c(context, xml));
                                    continue;
                                default:
                                    continue;
                            }
                        }
                    } else {
                        xml.getName();
                        continue;
                    }
                    eventType = xml.next();
                } else {
                    return;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int L(Context context, XmlPullParser xmlPullParser) {
        char c;
        androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a();
        aVar.S(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            if (this.k) {
                PrintStream printStream = System.out;
                printStream.println("id string = " + attributeValue);
            }
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1496482599:
                    if (attributeName.equals("deriveConstraintsFrom")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1153153640:
                    if (attributeName.equals("constraintRotate")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    i2 = r(context, attributeValue);
                    break;
                case 1:
                    aVar.d = Integer.parseInt(attributeValue);
                    break;
                case 2:
                    i = r(context, attributeValue);
                    this.i.put(a0(attributeValue), Integer.valueOf(i));
                    aVar.b = wd1.c(context, i);
                    break;
            }
        }
        if (i != -1) {
            if (this.a.W != 0) {
                aVar.T(true);
            }
            aVar.F(context, xmlPullParser);
            if (i2 != -1) {
                this.j.put(i, i2);
            }
            this.h.put(i, aVar);
        }
        return i;
    }

    public final int M(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return L(context, xml);
                }
            }
            return -1;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public final void N(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.include);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R$styleable.include_constraintSet) {
                M(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void O(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.MotionScene);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R$styleable.MotionScene_defaultDuration) {
                int i2 = obtainStyledAttributes.getInt(index, this.l);
                this.l = i2;
                if (i2 < 8) {
                    this.l = 8;
                }
            } else if (index == R$styleable.MotionScene_layoutDuringTransition) {
                this.m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public void P(float f, float f2) {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            this.c.l.t(f, f2);
        }
    }

    public void Q(float f, float f2) {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            this.c.l.u(f, f2);
        }
    }

    public void R(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.g gVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.q == null) {
            this.q = this.a.e1();
        }
        this.q.d(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action != 0) {
                if (action == 2 && !this.f27o) {
                    float rawY = motionEvent.getRawY() - this.u;
                    float rawX = motionEvent.getRawX() - this.t;
                    if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.n) == null) {
                        return;
                    }
                    b i2 = i(i, rawX, rawY, motionEvent2);
                    if (i2 != null) {
                        motionLayout.setTransition(i2);
                        RectF p = this.c.l.p(this.a, rectF);
                        if (p != null && !p.contains(this.n.getX(), this.n.getY())) {
                            z = true;
                        }
                        this.p = z;
                        this.c.l.y(this.t, this.u);
                    }
                }
            } else {
                this.t = motionEvent.getRawX();
                this.u = motionEvent.getRawY();
                this.n = motionEvent;
                this.f27o = false;
                if (this.c.l != null) {
                    RectF f = this.c.l.f(this.a, rectF);
                    if (f != null && !f.contains(this.n.getX(), this.n.getY())) {
                        this.n = null;
                        this.f27o = true;
                        return;
                    }
                    RectF p2 = this.c.l.p(this.a, rectF);
                    if (p2 != null && !p2.contains(this.n.getX(), this.n.getY())) {
                        this.p = true;
                    } else {
                        this.p = false;
                    }
                    this.c.l.v(this.t, this.u);
                    return;
                }
                return;
            }
        }
        if (this.f27o) {
            return;
        }
        b bVar = this.c;
        if (bVar != null && bVar.l != null && !this.p) {
            this.c.l.r(motionEvent, this.q, i, this);
        }
        this.t = motionEvent.getRawX();
        this.u = motionEvent.getRawY();
        if (motionEvent.getAction() == 1 && (gVar = this.q) != null) {
            gVar.c();
            this.q = null;
            int i3 = motionLayout.E;
            if (i3 != -1) {
                h(motionLayout, i3);
            }
        }
    }

    public final void S(int i, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.h.get(i);
        aVar.c = aVar.b;
        int i2 = this.j.get(i);
        if (i2 > 0) {
            S(i2, motionLayout);
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) this.h.get(i2);
            if (aVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + wd1.c(this.a.getContext(), i2));
                return;
            }
            aVar.c += "/" + aVar2.c;
            aVar.N(aVar2);
        } else {
            aVar.c += "  layout";
            aVar.M(motionLayout);
        }
        aVar.h(aVar);
    }

    public void T(MotionLayout motionLayout) {
        for (int i = 0; i < this.h.size(); i++) {
            int keyAt = this.h.keyAt(i);
            if (I(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            S(keyAt, motionLayout);
        }
    }

    public void U(int i, androidx.constraintlayout.widget.a aVar) {
        this.h.put(i, aVar);
    }

    public void V(int i) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.E(i);
        } else {
            this.l = i;
        }
    }

    public void W(boolean z) {
        this.r = z;
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            this.c.l.w(this.r);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r2 != (-1)) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void X(int r7, int r8) {
        /*
            r6 = this;
            o.kn7 r0 = r6.b
            r1 = -1
            if (r0 == 0) goto L18
            int r0 = r0.c(r7, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r7
        Ld:
            o.kn7 r2 = r6.b
            int r2 = r2.c(r8, r1, r1)
            if (r2 == r1) goto L16
            goto L1a
        L16:
            r2 = r8
            goto L1a
        L18:
            r0 = r7
            goto L16
        L1a:
            androidx.constraintlayout.motion.widget.a$b r3 = r6.c
            if (r3 == 0) goto L2d
            int r3 = androidx.constraintlayout.motion.widget.a.b.a(r3)
            if (r3 != r8) goto L2d
            androidx.constraintlayout.motion.widget.a$b r3 = r6.c
            int r3 = androidx.constraintlayout.motion.widget.a.b.c(r3)
            if (r3 != r7) goto L2d
            return
        L2d:
            java.util.ArrayList r3 = r6.e
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6d
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.a$b r4 = (androidx.constraintlayout.motion.widget.a.b) r4
            int r5 = androidx.constraintlayout.motion.widget.a.b.a(r4)
            if (r5 != r2) goto L4b
            int r5 = androidx.constraintlayout.motion.widget.a.b.c(r4)
            if (r5 == r0) goto L57
        L4b:
            int r5 = androidx.constraintlayout.motion.widget.a.b.a(r4)
            if (r5 != r8) goto L33
            int r5 = androidx.constraintlayout.motion.widget.a.b.c(r4)
            if (r5 != r7) goto L33
        L57:
            r6.c = r4
            if (r4 == 0) goto L6c
            androidx.constraintlayout.motion.widget.b r7 = androidx.constraintlayout.motion.widget.a.b.l(r4)
            if (r7 == 0) goto L6c
            androidx.constraintlayout.motion.widget.a$b r7 = r6.c
            androidx.constraintlayout.motion.widget.b r7 = androidx.constraintlayout.motion.widget.a.b.l(r7)
            boolean r8 = r6.r
            r7.w(r8)
        L6c:
            return
        L6d:
            androidx.constraintlayout.motion.widget.a$b r7 = r6.f
            java.util.ArrayList r3 = r6.g
            java.util.Iterator r3 = r3.iterator()
        L75:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L89
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.a$b r4 = (androidx.constraintlayout.motion.widget.a.b) r4
            int r5 = androidx.constraintlayout.motion.widget.a.b.a(r4)
            if (r5 != r8) goto L75
            r7 = r4
            goto L75
        L89:
            androidx.constraintlayout.motion.widget.a$b r8 = new androidx.constraintlayout.motion.widget.a$b
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.a.b.d(r8, r0)
            androidx.constraintlayout.motion.widget.a.b.b(r8, r2)
            if (r0 == r1) goto L9b
            java.util.ArrayList r7 = r6.e
            r7.add(r8)
        L9b:
            r6.c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.a.X(int, int):void");
    }

    public void Y(b bVar) {
        this.c = bVar;
        if (bVar != null && bVar.l != null) {
            this.c.l.w(this.r);
        }
    }

    public void Z() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            this.c.l.z();
        }
    }

    public boolean b0() {
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            if (((b) it2.next()).l != null) {
                return true;
            }
        }
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return true;
        }
        return false;
    }

    public void c0(int i, View... viewArr) {
        this.s.i(i, viewArr);
    }

    public void f(MotionLayout motionLayout, int i) {
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            if (bVar.m.size() > 0) {
                Iterator it3 = bVar.m.iterator();
                while (it3.hasNext()) {
                    ((b.View$OnClickListenerC0006a) it3.next()).c(motionLayout);
                }
            }
        }
        Iterator it4 = this.g.iterator();
        while (it4.hasNext()) {
            b bVar2 = (b) it4.next();
            if (bVar2.m.size() > 0) {
                Iterator it5 = bVar2.m.iterator();
                while (it5.hasNext()) {
                    ((b.View$OnClickListenerC0006a) it5.next()).c(motionLayout);
                }
            }
        }
        Iterator it6 = this.e.iterator();
        while (it6.hasNext()) {
            b bVar3 = (b) it6.next();
            if (bVar3.m.size() > 0) {
                Iterator it7 = bVar3.m.iterator();
                while (it7.hasNext()) {
                    ((b.View$OnClickListenerC0006a) it7.next()).a(motionLayout, i, bVar3);
                }
            }
        }
        Iterator it8 = this.g.iterator();
        while (it8.hasNext()) {
            b bVar4 = (b) it8.next();
            if (bVar4.m.size() > 0) {
                Iterator it9 = bVar4.m.iterator();
                while (it9.hasNext()) {
                    ((b.View$OnClickListenerC0006a) it9.next()).a(motionLayout, i, bVar4);
                }
            }
        }
    }

    public boolean g(int i, ov4 ov4Var) {
        return this.s.d(i, ov4Var);
    }

    public boolean h(MotionLayout motionLayout, int i) {
        b bVar;
        if (J() || this.d) {
            return false;
        }
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            b bVar2 = (b) it2.next();
            if (bVar2.n != 0 && ((bVar = this.c) != bVar2 || !bVar.D(2))) {
                if (i == bVar2.d && (bVar2.n == 4 || bVar2.n == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.n == 4) {
                        motionLayout.m1();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.R0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.f1();
                    }
                    return true;
                } else if (i == bVar2.c && (bVar2.n == 3 || bVar2.n == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.n == 3) {
                        motionLayout.o1();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.R0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.f1();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b i(int i, float f, float f2, MotionEvent motionEvent) {
        float f3;
        if (i != -1) {
            List<b> H = H(i);
            RectF rectF = new RectF();
            float f4 = 0.0f;
            b bVar = null;
            for (b bVar2 : H) {
                if (!bVar2.f28o && bVar2.l != null) {
                    bVar2.l.w(this.r);
                    RectF p = bVar2.l.p(this.a, rectF);
                    if (p == null || motionEvent == null || p.contains(motionEvent.getX(), motionEvent.getY())) {
                        RectF f5 = bVar2.l.f(this.a, rectF);
                        if (f5 == null || motionEvent == null || f5.contains(motionEvent.getX(), motionEvent.getY())) {
                            float a = bVar2.l.a(f, f2);
                            if (bVar2.l.l && motionEvent != null) {
                                float x = motionEvent.getX() - bVar2.l.i;
                                float y = motionEvent.getY() - bVar2.l.j;
                                a = ((float) (Math.atan2(f2 + y, f + x) - Math.atan2(x, y))) * 10.0f;
                            }
                            if (bVar2.c == i) {
                                f3 = -1.0f;
                            } else {
                                f3 = 1.1f;
                            }
                            float f6 = a * f3;
                            if (f6 > f4) {
                                bVar = bVar2;
                                f4 = f6;
                            }
                        }
                    }
                }
            }
            return bVar;
        }
        return this.c;
    }

    public int j() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.p;
        }
        return -1;
    }

    public int k() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.d();
        }
        return 0;
    }

    public androidx.constraintlayout.widget.a l(int i) {
        return m(i, -1, -1);
    }

    public androidx.constraintlayout.widget.a m(int i, int i2, int i3) {
        int c;
        if (this.k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i);
            printStream.println("size " + this.h.size());
        }
        kn7 kn7Var = this.b;
        if (kn7Var != null && (c = kn7Var.c(i, i2, i3)) != -1) {
            i = c;
        }
        if (this.h.get(i) == null) {
            Log.e("MotionScene", "Warning could not find ConstraintSet id/" + wd1.c(this.a.getContext(), i) + " In MotionScene");
            SparseArray sparseArray = this.h;
            return (androidx.constraintlayout.widget.a) sparseArray.get(sparseArray.keyAt(0));
        }
        return (androidx.constraintlayout.widget.a) this.h.get(i);
    }

    public int[] n() {
        int size = this.h.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.h.keyAt(i);
        }
        return iArr;
    }

    public ArrayList o() {
        return this.e;
    }

    public int p() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.h;
        }
        return this.l;
    }

    public int q() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.c;
        }
        return -1;
    }

    public final int r(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.k) {
                PrintStream printStream = System.out;
                printStream.println("id getMap res = " + i);
            }
        } else {
            i = -1;
        }
        if (i == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
            return i;
        }
        return i;
    }

    public Interpolator s() {
        int i = this.c.e;
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        return null;
                                    }
                                    return new AnticipateInterpolator();
                                }
                                return new OvershootInterpolator();
                            }
                            return new BounceInterpolator();
                        }
                        return new DecelerateInterpolator();
                    }
                    return new AccelerateInterpolator();
                }
                return new AccelerateDecelerateInterpolator();
            }
            return new animation.InterpolatorC0005a(n02.c(this.c.f));
        }
        return AnimationUtils.loadInterpolator(this.a.getContext(), this.c.g);
    }

    public void t(ov4 ov4Var) {
        b bVar = this.c;
        if (bVar == null) {
            b bVar2 = this.f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.k.iterator();
                while (it2.hasNext()) {
                    ((fy3) it2.next()).b(ov4Var);
                }
                return;
            }
            return;
        }
        Iterator it3 = bVar.k.iterator();
        while (it3.hasNext()) {
            ((fy3) it3.next()).b(ov4Var);
        }
    }

    public float u() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.g();
        }
        return 0.0f;
    }

    public float v() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.h();
        }
        return 0.0f;
    }

    public boolean w() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.i();
        }
        return false;
    }

    public float x(float f, float f2) {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.j(f, f2);
        }
        return 0.0f;
    }

    public final int y(int i) {
        int c;
        kn7 kn7Var = this.b;
        if (kn7Var != null && (c = kn7Var.c(i, -1, -1)) != -1) {
            return c;
        }
        return i;
    }

    public int z() {
        b bVar = this.c;
        if (bVar != null && bVar.l != null) {
            return this.c.l.k();
        }
        return 0;
    }

    /* loaded from: classes.dex */
    public static class b {
        public int a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public String f;
        public int g;
        public int h;
        public float i;
        public final a j;
        public ArrayList k;
        public androidx.constraintlayout.motion.widget.b l;
        public ArrayList m;
        public int n;

        /* renamed from: o  reason: collision with root package name */
        public boolean f28o;
        public int p;
        public int q;
        public int r;

        /* renamed from: androidx.constraintlayout.motion.widget.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class View$OnClickListenerC0006a implements View.OnClickListener {
            public final b a;
            public int b;
            public int c;

            public View$OnClickListenerC0006a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.b = -1;
                this.c = 17;
                this.a = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.OnClick);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == R$styleable.OnClick_targetId) {
                        this.b = obtainStyledAttributes.getResourceId(index, this.b);
                    } else if (index == R$styleable.OnClick_clickAction) {
                        this.c = obtainStyledAttributes.getInt(index, this.c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            public void a(MotionLayout motionLayout, int i, b bVar) {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                int i2 = this.b;
                MotionLayout motionLayout2 = motionLayout;
                if (i2 != -1) {
                    motionLayout2 = motionLayout.findViewById(i2);
                }
                if (motionLayout2 != null) {
                    int i3 = bVar.d;
                    int i4 = bVar.c;
                    if (i3 == -1) {
                        motionLayout2.setOnClickListener(this);
                        return;
                    }
                    int i5 = this.c;
                    boolean z5 = false;
                    if ((i5 & 1) != 0 && i == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((i5 & 256) != 0 && i == i3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z6 = z | z2;
                    if ((i5 & 1) != 0 && i == i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z7 = z3 | z6;
                    if ((i5 & 16) != 0 && i == i4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z8 = z7 | z4;
                    if ((i5 & 4096) != 0 && i == i4) {
                        z5 = true;
                    }
                    if (z8 | z5) {
                        motionLayout2.setOnClickListener(this);
                        return;
                    }
                    return;
                }
                Log.e("MotionScene", "OnClick could not find id " + this.b);
            }

            public boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.a;
                if (bVar2 != bVar) {
                    int i = bVar2.c;
                    int i2 = this.a.d;
                    if (i2 == -1) {
                        if (motionLayout.E != i) {
                            return true;
                        }
                        return false;
                    }
                    int i3 = motionLayout.E;
                    if (i3 == i2 || i3 == i) {
                        return true;
                    }
                    return false;
                }
                return true;
            }

            public void c(MotionLayout motionLayout) {
                int i = this.b;
                if (i == -1) {
                    return;
                }
                View findViewById = motionLayout.findViewById(i);
                if (findViewById == null) {
                    Log.e("MotionScene", " (*)  could not find id " + this.b);
                    return;
                }
                findViewById.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean z;
                boolean z2;
                MotionLayout motionLayout = this.a.j.a;
                if (!motionLayout.d1()) {
                    return;
                }
                if (this.a.d == -1) {
                    int currentState = motionLayout.getCurrentState();
                    if (currentState == -1) {
                        motionLayout.p1(this.a.c);
                        return;
                    }
                    b bVar = new b(this.a.j, this.a);
                    bVar.d = currentState;
                    bVar.c = this.a.c;
                    motionLayout.setTransition(bVar);
                    motionLayout.m1();
                    return;
                }
                b bVar2 = this.a.j.c;
                int i = this.c;
                boolean z3 = false;
                if ((i & 1) == 0 && (i & 256) == 0) {
                    z = false;
                } else {
                    z = true;
                }
                if ((i & 16) == 0 && (i & 4096) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z && z2) {
                    b bVar3 = this.a.j.c;
                    b bVar4 = this.a;
                    if (bVar3 != bVar4) {
                        motionLayout.setTransition(bVar4);
                    }
                    if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                        z3 = z;
                        z2 = false;
                    }
                } else {
                    z3 = z;
                }
                if (b(bVar2, motionLayout)) {
                    if (z3 && (this.c & 1) != 0) {
                        motionLayout.setTransition(this.a);
                        motionLayout.m1();
                    } else if (z2 && (this.c & 16) != 0) {
                        motionLayout.setTransition(this.a);
                        motionLayout.o1();
                    } else if (z3 && (this.c & 256) != 0) {
                        motionLayout.setTransition(this.a);
                        motionLayout.setProgress(1.0f);
                    } else if (z2 && (this.c & 4096) != 0) {
                        motionLayout.setTransition(this.a);
                        motionLayout.setProgress(0.0f);
                    }
                }
            }
        }

        public b(a aVar, b bVar) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList();
            this.l = null;
            this.m = new ArrayList();
            this.n = 0;
            this.f28o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.j = aVar;
            this.h = aVar.l;
            if (bVar != null) {
                this.p = bVar.p;
                this.e = bVar.e;
                this.f = bVar.f;
                this.g = bVar.g;
                this.h = bVar.h;
                this.k = bVar.k;
                this.i = bVar.i;
                this.q = bVar.q;
            }
        }

        public int A() {
            return this.d;
        }

        public androidx.constraintlayout.motion.widget.b B() {
            return this.l;
        }

        public boolean C() {
            return !this.f28o;
        }

        public boolean D(int i) {
            if ((i & this.r) != 0) {
                return true;
            }
            return false;
        }

        public void E(int i) {
            this.h = Math.max(i, 8);
        }

        public void F(int i, String str, int i2) {
            this.e = i;
            this.f = str;
            this.g = i2;
        }

        public void G(int i) {
            androidx.constraintlayout.motion.widget.b B = B();
            if (B != null) {
                B.x(i);
            }
        }

        public void H(int i) {
            this.p = i;
        }

        public void t(fy3 fy3Var) {
            this.k.add(fy3Var);
        }

        public void u(Context context, XmlPullParser xmlPullParser) {
            this.m.add(new View$OnClickListenerC0006a(context, this, xmlPullParser));
        }

        public final void v(a aVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                if (index == R$styleable.Transition_constraintSetEnd) {
                    this.c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.a aVar2 = new androidx.constraintlayout.widget.a();
                        aVar2.E(context, this.c);
                        aVar.h.append(this.c, aVar2);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.c = aVar.M(context, this.c);
                    }
                } else if (index == R$styleable.Transition_constraintSetStart) {
                    this.d = typedArray.getResourceId(index, this.d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.d);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.a aVar3 = new androidx.constraintlayout.widget.a();
                        aVar3.E(context, this.d);
                        aVar.h.append(this.d, aVar3);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.d = aVar.M(context, this.d);
                    }
                } else if (index == R$styleable.Transition_motionInterpolator) {
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.g = resourceId;
                        if (resourceId != -1) {
                            this.e = -2;
                        }
                    } else if (i2 == 3) {
                        String string = typedArray.getString(index);
                        this.f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.g = typedArray.getResourceId(index, -1);
                                this.e = -2;
                            } else {
                                this.e = -1;
                            }
                        }
                    } else {
                        this.e = typedArray.getInteger(index, this.e);
                    }
                } else if (index == R$styleable.Transition_duration) {
                    int i3 = typedArray.getInt(index, this.h);
                    this.h = i3;
                    if (i3 < 8) {
                        this.h = 8;
                    }
                } else if (index == R$styleable.Transition_staggered) {
                    this.i = typedArray.getFloat(index, this.i);
                } else if (index == R$styleable.Transition_autoTransition) {
                    this.n = typedArray.getInteger(index, this.n);
                } else if (index == R$styleable.Transition_android_id) {
                    this.a = typedArray.getResourceId(index, this.a);
                } else if (index == R$styleable.Transition_transitionDisable) {
                    this.f28o = typedArray.getBoolean(index, this.f28o);
                } else if (index == R$styleable.Transition_pathMotionArc) {
                    this.p = typedArray.getInteger(index, -1);
                } else if (index == R$styleable.Transition_layoutDuringTransition) {
                    this.q = typedArray.getInteger(index, 0);
                } else if (index == R$styleable.Transition_transitionFlags) {
                    this.r = typedArray.getInteger(index, 0);
                }
            }
            if (this.d == -1) {
                this.b = true;
            }
        }

        public final void w(a aVar, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transition);
            v(aVar, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        public int x() {
            return this.n;
        }

        public int y() {
            return this.c;
        }

        public int z() {
            return this.q;
        }

        public b(int i, a aVar, int i2, int i3) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList();
            this.l = null;
            this.m = new ArrayList();
            this.n = 0;
            this.f28o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.a = i;
            this.j = aVar;
            this.d = i2;
            this.c = i3;
            this.h = aVar.l;
            this.q = aVar.m;
        }

        public b(a aVar, Context context, XmlPullParser xmlPullParser) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList();
            this.l = null;
            this.m = new ArrayList();
            this.n = 0;
            this.f28o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.h = aVar.l;
            this.q = aVar.m;
            this.j = aVar;
            w(aVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
