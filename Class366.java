/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class192;
import manthe.Class281;
import manthe.Class354;
import manthe.Class384;
import manthe.Class588;

public class Class366
extends Class281 {
    public Class366(Object object) {
        super(object);
    }

    public List<Class384> g() {
        List list = Class366.a.M().field_155.c(this.b);
        ArrayList<Class384> arrayList = new ArrayList<Class384>();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            arrayList.add(new Class384(e10));
        }
        return arrayList;
    }

    public List<Class354>[][] f() {
        if (Class192.c() > 13) {
            List[][] listArray = Class588.method_2(Class366.a.M().field_155, this.b);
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
                    ArrayList<Class354> arrayList = new ArrayList<Class354>();
                    for (Object e10 : list) {
                        arrayList.add(new Class354(e10));
                    }
                    arrayListArray[i] = arrayList;
                }
                arrayListArrayArray[n] = arrayListArray;
                ++n;
                ++n10;
            }
        }
        ArrayList[][] arrayListArrayArray = new ArrayList[1][];
        List[] listArray = Class588.method_3(Class366.a.M().field_155, this.b);
        int n = 0;
        ArrayList[] arrayListArray = new ArrayList[4];
        int n11 = 0;
        while (true) {
            if (n11 >= listArray.length) {
                arrayListArrayArray[n] = arrayListArray;
                return arrayListArrayArray;
            }
            List list = listArray[n11];
            ArrayList<Class354> arrayList = new ArrayList<Class354>();
            for (Object e11 : list) {
                arrayList.add(new Class354(e11));
            }
            arrayListArray[n11] = arrayList;
            ++n11;
        }
    }
}

