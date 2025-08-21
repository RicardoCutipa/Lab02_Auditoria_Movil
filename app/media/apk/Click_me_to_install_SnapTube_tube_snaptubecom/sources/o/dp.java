package o;

import com.chad.library.adapter.base.BaseNodeAdapter;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.chad.library.adapter.base.provider.BaseNodeProvider;
import com.dayuwuxian.clean.bean.AppInfo;
import com.dayuwuxian.clean.util.AppUtil;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class dp extends BaseNodeAdapter {
    public final mo a;

    /* loaded from: classes2.dex */
    public interface a {
        void a(Set set);
    }

    public dp() {
        mo moVar = new mo();
        this.a = moVar;
        BaseNodeProvider jrVar = new jr();
        addNodeProvider(moVar);
        addNodeProvider(jrVar);
    }

    @Override // com.chad.library.adapter.base.BaseProviderMultiAdapter
    public int getItemType(List<? extends BaseNode> list, int i) {
        BaseNode baseNode = list.get(i);
        if (baseNode instanceof AppInfo) {
            return 1;
        }
        if (baseNode instanceof AppInfo.AppSize) {
            return 2;
        }
        return -1;
    }

    public void q() {
        ArrayList<AppInfo> arrayList = new ArrayList();
        for (BaseNode baseNode : getData()) {
            if (baseNode instanceof AppInfo) {
                arrayList.add((AppInfo) baseNode);
            }
        }
        for (AppInfo appInfo : arrayList) {
            collapse(getData().indexOf(appInfo), false);
        }
    }

    public Set r() {
        return this.a.d();
    }

    public int s() {
        int i = 0;
        for (BaseNode baseNode : getData()) {
            if (baseNode instanceof AppInfo) {
                i++;
            }
        }
        return i;
    }

    public List t(List list, boolean z, boolean z2) {
        List<AppInfo> b;
        q();
        boolean R = AppUtil.R();
        this.a.g(R);
        if (!z && !z2) {
            if (R) {
                int dayForAppSortList = GlobalConfig.getDayForAppSortList();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AppInfo appInfo = (AppInfo) it2.next();
                    if (appInfo.getLaunchCount() == 0 || (appInfo.getLaunchCount() == -1 && System.currentTimeMillis() - appInfo.getLastUsedTime() > TimeUnit.DAYS.toMillis(dayForAppSortList))) {
                        appInfo.setCheck(true);
                        arrayList.add(appInfo);
                    }
                }
                this.a.i(arrayList);
            }
        } else {
            if (z2) {
                b = r17.a.b();
            } else {
                b = xp0.b();
            }
            if (b != null && !b.isEmpty()) {
                for (AppInfo appInfo2 : b) {
                    int indexOf = list.indexOf(appInfo2);
                    if (indexOf >= 0) {
                        appInfo2.setCheck(true);
                        list.set(indexOf, appInfo2);
                    }
                }
                this.a.i(b);
                xp0.E0(System.currentTimeMillis());
            }
        }
        return list;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: u */
    public void remove(BaseNode baseNode) {
        super.remove((dp) baseNode);
        if ((baseNode instanceof AppInfo) && this.a.d().remove(baseNode) && this.a.c() != null) {
            this.a.c().a(this.a.d());
        }
    }

    public void v(a aVar) {
        this.a.h(aVar);
    }

    public void w() {
        boolean z;
        if (this.a.d().size() <= 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseNode baseNode : getData()) {
            if (baseNode instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) baseNode;
                appInfo.setCheck(z);
                if (z) {
                    arrayList.add(appInfo);
                }
            }
        }
        notifyDataSetChanged();
        this.a.i(arrayList);
    }
}
