/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import manthe.Bb;
import manthe.n5;
import manthe.to_0;

/*
 * Renamed from manthe.nk
 */
class nk_0 {
    n5 b;
    HashMap<Integer, HashMap<to_0, Integer>> a = new HashMap();

    public nk_0(n5 n52) {
        this.b = n52;
    }

    private void a(int n, int n6, int n10) {
        this.a.computeIfAbsent(n, this::lambda$addBlockToLayer$0);
        HashMap<to_0, Integer> hashMap = this.a.get(n);
        to_0 to_02 = new to_0(n6, n10, null);
        hashMap.computeIfAbsent(to_02, arg_0 -> nk_0.lambda$addBlockToLayer$1(hashMap, arg_0));
        hashMap.merge(to_02, 1, Integer::sum);
    }

    public List<to_0> a(int n) {
        ArrayList<to_0> arrayList = new ArrayList<to_0>();
        if (!this.a.containsKey(n)) {
            return arrayList;
        }
        Object[] objectArray = this.a.get(n).entrySet().toArray();
        Arrays.sort(objectArray, new Bb(this));
        Object[] objectArray2 = objectArray;
        int n6 = objectArray2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n6) {
                Collections.reverse(arrayList);
                return arrayList;
            }
            Object object = objectArray2[n10];
            arrayList.add((to_0)((Map.Entry)object).getKey());
            ++n10;
        }
    }

    public int a(int n, to_0 to_02) {
        return this.a.get(n).get(to_02);
    }

    public int b() {
        int n = 0;
        Iterator<Integer> iterator = this.a.keySet().iterator();
        while (iterator.hasNext()) {
            int n6 = iterator.next();
            n += this.a.get(n6).size();
        }
        return n;
    }

    public int b(int n) {
        HashMap<to_0, Integer> hashMap = this.a.get(n);
        int n6 = 0;
        Iterator<to_0> iterator = hashMap.keySet().iterator();
        while (iterator.hasNext()) {
            to_0 to_02 = iterator.next();
            n6 += hashMap.get(to_02).intValue();
        }
        return n6;
    }

    public n5 a() {
        return this.b;
    }

    public String toString() {
        return "BedData{position=" + this.b + ", layers=" + this.a + '}';
    }

    public void c() {
        this.a.clear();
    }

    private static Integer lambda$addBlockToLayer$1(HashMap hashMap, to_0 to_02) {
        return hashMap.put(to_02, 0);
    }

    private HashMap lambda$addBlockToLayer$0(Integer n) {
        return this.a.put(n, new HashMap());
    }

    static void a(nk_0 nk_02, int n, int n6, int n10) {
        nk_02.a(n, n6, n10);
    }
}

