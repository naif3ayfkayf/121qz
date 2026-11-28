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
import manthe.Class1186;
import manthe.Class80;
import manthe.Class872;

class Class898 {
    Class872 field_0;
    HashMap<Integer, HashMap<Class1186, Integer>> field_1 = new HashMap();

    public Class898(Class872 class872) {
        this.field_0 = class872;
    }

    private void method_0(int n, int n6, int n10) {
        this.field_1.computeIfAbsent(n, this::lambda$addBlockToLayer$0);
        HashMap<Class1186, Integer> hashMap = this.field_1.get(n);
        Class1186 class1186 = new Class1186(n6, n10, null);
        hashMap.computeIfAbsent(class1186, arg_0 -> Class898.lambda$addBlockToLayer$1(hashMap, arg_0));
        hashMap.merge(class1186, 1, Integer::sum);
    }

    public List<Class1186> a(int n) {
        ArrayList<Class1186> arrayList = new ArrayList<Class1186>();
        if (!this.field_1.containsKey(n)) {
            return arrayList;
        }
        Object[] objectArray = this.field_1.get(n).entrySet().toArray();
        Arrays.sort(objectArray, new Class80(this));
        Object[] objectArray2 = objectArray;
        int n6 = objectArray2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n6) {
                Collections.reverse(arrayList);
                return arrayList;
            }
            Object object = objectArray2[n10];
            arrayList.add((Class1186)((Map.Entry)object).getKey());
            ++n10;
        }
    }

    public int a(int n, Class1186 class1186) {
        return this.field_1.get(n).get(class1186);
    }

    public int b() {
        int n = 0;
        Iterator<Integer> iterator = this.field_1.keySet().iterator();
        while (iterator.hasNext()) {
            int n6 = iterator.next();
            n += this.field_1.get(n6).size();
        }
        return n;
    }

    public int b(int n) {
        HashMap<Class1186, Integer> hashMap = this.field_1.get(n);
        int n6 = 0;
        Iterator<Class1186> iterator = hashMap.keySet().iterator();
        while (iterator.hasNext()) {
            Class1186 class1186 = iterator.next();
            n6 += hashMap.get(class1186).intValue();
        }
        return n6;
    }

    public Class872 a() {
        return this.field_0;
    }

    public String toString() {
        return "BedData{position=" + this.field_0 + ", layers=" + this.field_1 + '}';
    }

    public void c() {
        this.field_1.clear();
    }

    private static Integer lambda$addBlockToLayer$1(HashMap hashMap, Class1186 class1186) {
        return hashMap.put(class1186, 0);
    }

    private HashMap lambda$addBlockToLayer$0(Integer n) {
        return this.field_1.put(n, new HashMap());
    }

    static void method_1(Class898 class898, int n, int n6, int n10) {
        class898.method_0(n, n6, n10);
    }
}

