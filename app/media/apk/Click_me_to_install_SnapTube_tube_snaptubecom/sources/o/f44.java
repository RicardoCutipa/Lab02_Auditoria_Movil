package o;

import android.widget.ListView;
/* loaded from: classes.dex */
public class f44 extends iy {
    public final ListView s;

    public f44(ListView listView) {
        super(listView);
        this.s = listView;
    }

    @Override // o.iy
    public boolean a(int i) {
        return false;
    }

    @Override // o.iy
    public boolean b(int i) {
        ListView listView = this.s;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else if (i >= 0) {
            return false;
        } else {
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // o.iy
    public void j(int i, int i2) {
        g44.b(this.s, i2);
    }
}
