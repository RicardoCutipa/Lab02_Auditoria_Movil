package o;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseNodeAdapter;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.dayuwuxian.clean.util.AppUtil;
import com.mbridge.msdk.MBridgeConstans;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public class j55 extends BaseNodeAdapter {
    public km2 d;
    public x07 e;
    public co1 f;
    public a h;
    public BigDecimal a = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public BigDecimal b = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public BigDecimal c = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public Handler g = new Handler(Looper.getMainLooper());

    /* loaded from: classes2.dex */
    public interface a {
        void a(BaseNode baseNode);
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i);

        void b(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i, boolean z);
    }

    public j55(b bVar) {
        this.d = new km2(bVar);
        this.e = new x07(bVar);
        addNodeProvider(this.d);
        addNodeProvider(this.e);
    }

    public x07 A() {
        return this.e;
    }

    public BigDecimal B() {
        return this.a;
    }

    public BigDecimal C() {
        return this.b;
    }

    public void D() {
        F();
        E();
    }

    public void E() {
        if (this.b.compareTo(new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL)) <= 0) {
            for (BaseNode baseNode : getData()) {
                if (baseNode instanceof jm2) {
                    this.b = this.b.add(((jm2) baseNode).c());
                }
            }
        }
    }

    public void F() {
        if (this.a.compareTo(new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL)) <= 0) {
            for (BaseNode baseNode : getData()) {
                if (baseNode instanceof jm2) {
                    this.a = this.a.add(((jm2) baseNode).a());
                }
            }
        }
    }

    public boolean G(int i) {
        if (i >= 0 && i < getData().size()) {
            return getData().get(i) instanceof jm2;
        }
        return false;
    }

    public final /* synthetic */ void H(BaseNode baseNode) {
        remove((j55) baseNode);
    }

    public final /* synthetic */ void I(List list, Runnable runnable, Long l) {
        while (list.size() > 0) {
            remove((j55) ((BaseNode) list.remove(0)));
        }
        co1 co1Var = this.f;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.f.dispose();
        }
        this.f = null;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void J(BaseNode baseNode) {
        if (baseNode == null) {
            return;
        }
        this.b = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        for (BaseNode baseNode2 : getData()) {
            if (baseNode2 instanceof jm2) {
                this.b = this.b.add(((jm2) baseNode2).c());
            }
        }
        a aVar = this.h;
        if (aVar != null) {
            aVar.a(baseNode);
        }
    }

    public void K() {
        ArrayList arrayList = new ArrayList();
        for (BaseNode baseNode : getData()) {
            if (baseNode instanceof jm2) {
                if (!((jm2) baseNode).isExpanded() && baseNode.getChildNode() != null) {
                    for (BaseNode baseNode2 : baseNode.getChildNode()) {
                        if (((w07) baseNode2).isCheck()) {
                            arrayList.add(baseNode2);
                        }
                    }
                }
            } else if ((baseNode instanceof w07) && ((w07) baseNode).isCheck()) {
                arrayList.add(baseNode);
            }
        }
        setList(arrayList);
        D();
    }

    public void L(final Runnable runnable) {
        final LinkedList linkedList = new LinkedList();
        for (BaseNode baseNode : getData()) {
            if ((baseNode instanceof jm2) && ((jm2) baseNode).d() == 0) {
                linkedList.add(baseNode);
            }
        }
        if (linkedList.size() > 0) {
            this.f = AppUtil.D(400L, 0L, TimeUnit.MILLISECONDS, new l31() { // from class: o.h55
                @Override // o.l31
                public final void accept(Object obj) {
                    j55.this.I(linkedList, runnable, (Long) obj);
                }
            });
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final boolean M(jm2 jm2Var) {
        if (jm2Var.getChildNode() != null && !jm2Var.getChildNode().isEmpty()) {
            int indexOf = getData().indexOf(jm2Var);
            if (indexOf > -1) {
                jm2Var.g();
                getData().set(indexOf, jm2Var);
                notifyItemChanged(indexOf);
                return false;
            }
            return false;
        }
        int z = z(jm2Var.getType());
        if (z > -1) {
            remove(z);
            return true;
        }
        return false;
    }

    public void N(w07 w07Var) {
        for (jm2 jm2Var : v()) {
            if (getData().indexOf(jm2Var) > -1) {
                nodeRemoveData(jm2Var, w07Var);
                M(jm2Var);
            }
        }
    }

    public void O() {
        this.a = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.b = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }

    public void P(a aVar) {
        this.h = aVar;
    }

    public void Q(boolean z) {
        this.d.i(z);
    }

    @Override // com.chad.library.adapter.base.BaseProviderMultiAdapter
    public int getItemType(List<? extends BaseNode> list, int i) {
        BaseNode baseNode = list.get(i);
        if (baseNode instanceof jm2) {
            return 1;
        }
        if (baseNode instanceof w07) {
            return 2;
        }
        return -1;
    }

    public void s() {
        ArrayList<jm2> arrayList = new ArrayList();
        for (BaseNode baseNode : getData()) {
            if (baseNode instanceof jm2) {
                arrayList.add((jm2) baseNode);
            }
        }
        for (jm2 jm2Var : arrayList) {
            collapse(getData().indexOf(jm2Var), false);
        }
    }

    public void t() {
        final BaseNode baseNode;
        List<BaseNode> data = getData();
        if (data.size() > 0) {
            baseNode = data.get(0);
        } else {
            baseNode = null;
        }
        if (baseNode == null) {
            return;
        }
        if (baseNode instanceof w07) {
            ((w07) baseNode).k(1);
        }
        this.g.post(new Runnable() { // from class: o.i55
            @Override // java.lang.Runnable
            public final void run() {
                j55.this.H(baseNode);
            }
        });
    }

    public void u() {
        ArrayList<jm2> arrayList = new ArrayList();
        for (BaseNode baseNode : getData()) {
            if (baseNode instanceof jm2) {
                arrayList.add((jm2) baseNode);
            }
        }
        for (jm2 jm2Var : arrayList) {
            expand(getData().indexOf(jm2Var), true);
        }
    }

    public List v() {
        ArrayList arrayList = new ArrayList();
        for (BaseNode baseNode : getData()) {
            if (baseNode instanceof jm2) {
                arrayList.add((jm2) baseNode);
            }
        }
        return arrayList;
    }

    public km2 w() {
        return this.d;
    }

    public int x(int i) {
        if (i < 0 || i >= getItemCount() - 1) {
            return -1;
        }
        int i2 = i + 1;
        while (!G(getItemViewType(i2))) {
            i2++;
            if (i2 == getItemCount()) {
                return -1;
            }
        }
        return i2;
    }

    public int y(int i) {
        if (i >= 0 && i < getData().size()) {
            if (getData().get(i) instanceof jm2) {
                return i;
            }
            return findParentNode(i);
        }
        return -1;
    }

    public int z(GarbageType garbageType) {
        for (int i = 0; i < getData().size(); i++) {
            BaseNode baseNode = getData().get(i);
            if ((baseNode instanceof jm2) && ((jm2) baseNode).getType() == garbageType) {
                return i;
            }
        }
        return -1;
    }
}
