package o;

import com.dayuwuxian.clean.bean.SpecialItem;
import com.dayuwuxian.clean.bean.SpecialItemDao;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes2.dex */
public final class aj7 implements SpecialItemDao {
    public static final a b = new a(null);
    public static AtomicInteger c = new AtomicInteger();
    public final SpecialItemDao a;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final AtomicInteger a() {
            return aj7.c;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public aj7(SpecialItemDao specialItemDao) {
        cr3.f(specialItemDao, "dao");
        this.a = specialItemDao;
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void clearTable() {
        c.incrementAndGet();
        this.a.clearTable();
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void delete(SpecialItem specialItem) {
        cr3.f(specialItem, "item");
        c.incrementAndGet();
        this.a.delete(specialItem);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 deleteAsync(SpecialItem specialItem) {
        cr3.f(specialItem, "item");
        c.incrementAndGet();
        return this.a.deleteAsync(specialItem);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void deleteByPath(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        c.incrementAndGet();
        this.a.deleteByPath(str);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 deleteByPathAsync(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        c.incrementAndGet();
        return this.a.deleteByPathAsync(str);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 deleteByTypeAsync(String str) {
        cr3.f(str, "type");
        c.incrementAndGet();
        return this.a.deleteByTypeAsync(str);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void deleteByTypeSync(String str) {
        cr3.f(str, "type");
        c.incrementAndGet();
        this.a.deleteByTypeSync(str);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public oo2 getAllAsync() {
        return this.a.getAllAsync();
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public long getAllDataSize() {
        return this.a.getAllDataSize();
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public io2 getAllDataSizeFlow() {
        return this.a.getAllDataSizeFlow();
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public List getAllSizePaging(int i, int i2) {
        return this.a.getAllSizePaging(i, i2);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public List getByType(String str) {
        cr3.f(str, "type");
        return this.a.getByType(str);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public oo2 getByTypeAsync(String str) {
        cr3.f(str, "type");
        return this.a.getByTypeAsync(str);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public io2 getDataCountFlow() {
        return this.a.getDataCountFlow();
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public ox0 insertAsync(SpecialItem specialItem) {
        cr3.f(specialItem, "item");
        c.incrementAndGet();
        return this.a.insertAsync(specialItem);
    }

    @Override // com.dayuwuxian.clean.bean.SpecialItemDao
    public void insertList(List list) {
        cr3.f(list, "items");
        c.incrementAndGet();
        this.a.insertList(list);
    }
}
