/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.V;
import manthe.cy_0;
import manthe.eA;
import manthe.ed_0;
import manthe.hy_0;

public class eM
extends cy_0 {
    public eM(Object object) {
        super(object);
    }

    public List<ed_0> g() {
        List list = eM.a.M().bm.c(this.b);
        ArrayList<ed_0> arrayList = new ArrayList<ed_0>();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            arrayList.add(new ed_0(e10));
        }
        return arrayList;
    }

    public List<eA>[][] f() {
        if (V.c() > 13) {
            List[][] listArray = hy_0.a(eM.a.M().bm, this.b);
            ArrayList[][] arrayListArrayArray = new ArrayList[4][];
            int n = 0;
            List[][] listArray2 = listArray;
            int n6 = listArray2.length;
            int n10 = 0;
            while (true) {
                if (n10 >= n6) {
                    return arrayListArrayArray;
                }
                List[] listArray3 = listArray2[n10];
                ArrayList[] arrayListArray = new ArrayList[listArray3.length];
                for (int i = 0; i < listArray3.length; ++i) {
                    List list = listArray3[i];
                    ArrayList<eA> arrayList = new ArrayList<eA>();
                    for (Object e10 : list) {
                        arrayList.add(new eA(e10));
                    }
                    arrayListArray[i] = arrayList;
                }
                arrayListArrayArray[n] = arrayListArray;
                ++n;
                ++n10;
            }
        }
        ArrayList[][] arrayListArrayArray = new ArrayList[1][];
        List[] listArray = hy_0.b(eM.a.M().bm, this.b);
        int n = 0;
        ArrayList[] arrayListArray = new ArrayList[4];
        int n11 = 0;
        while (true) {
            if (n11 >= listArray.length) {
                arrayListArrayArray[n] = arrayListArray;
                return arrayListArrayArray;
            }
            List list = listArray[n11];
            ArrayList<eA> arrayList = new ArrayList<eA>();
            for (Object e11 : list) {
                arrayList.add(new eA(e11));
            }
            arrayListArray[n11] = arrayList;
            ++n11;
        }
    }
}

