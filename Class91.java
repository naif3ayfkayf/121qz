/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import manthe.Class1297;
import manthe.Class148;
import manthe.Class281;
import manthe.Class776;
import manthe.Class875;
import manthe.Class944;
import manthe.Class987;

public class Class91
implements Class776 {
    private Map<Class1297, Class875> field_0 = new LinkedHashMap<Class1297, Class875>();
    private Map<Class1297, Class148> field_1 = new LinkedHashMap<Class1297, Class148>();
    private String field_2 = null;
    private boolean field_3 = true;
    private boolean field_4 = true;
    private boolean field_5 = true;
    private boolean field_6 = true;
    private boolean field_7 = true;
    private Class1297 field_8;
    private double field_9;
    private double field_10;
    private Class1297 field_11;
    private Class1297 field_12;
    private Class1297 field_13;
    private Class1297 field_14;
    private static Class281[] field_15;

    public Class91(Class1297 class1297) {
        this.field_8 = class1297;
    }

    public Class91() {
    }

    @Override
    public void a() {
        this.n();
        double d3 = this.field_8.d();
        double d4 = this.field_8.c();
        ArrayList<Double> arrayList = new ArrayList<Double>();
        block8: for (Class1297 object : this.b()) {
            if (!object.b()) continue;
            object.c(d3);
            object.a(d4);
            if (!arrayList.contains(d4)) {
                arrayList.add(d4);
            }
            if (!this.field_0.containsKey(object)) {
                d3 += object.e();
                continue;
            }
            Class875 class875 = this.field_0.get(object);
            if (class875.a()) {
                d4 += object.f();
                d3 = this.field_8.d();
            } else {
                d3 += object.e();
            }
            if (!this.c(object)) continue;
            try {
                switch (class875.d()) {
                    case TOP: {
                        if (this.field_11 != null) {
                            throw new Class987("Top/north node is already defined");
                        }
                        this.field_11 = object;
                        d3 -= object.e();
                        object.a(-2.0);
                        object.c(this.field_8.d());
                        break;
                    }
                    case BOTTOM: {
                        if (this.field_12 != null) {
                            throw new Class987("Bottom/south node is already defined");
                        }
                        this.field_12 = object;
                        d3 -= object.e();
                        object.a(-1.0);
                        object.c(this.field_8.d());
                        break;
                    }
                    case LEFT: {
                        if (this.field_13 != null) {
                            throw new Class987("Left/west node is already defined");
                        }
                        this.field_13 = object;
                        d3 -= object.e();
                        object.a(-3.0);
                        object.c(-2.0);
                        break;
                    }
                    case RIGHT: {
                        if (this.field_14 != null) {
                            throw new Class987("Right/east node is already defined");
                        }
                        this.field_14 = object;
                        d3 -= object.e();
                        object.a(-4.0);
                        object.c(-1.0);
                        continue block8;
                    }
                }
            }
            catch (Class987 class987) {
                class987.printStackTrace();
            }
        }
        for (Double d5 : arrayList) {
            if (this.field_5) {
                this.method_3(d5);
            }
            if (!this.field_6) continue;
            this.method_4(d5);
        }
        if (this.field_3) {
            this.method_1();
        }
        if (this.field_4) {
            this.method_2();
        }
        if (this.field_11 != null) {
            for (Class1297 class1297 : this.b()) {
                class1297.a(class1297.c() + this.field_11.f());
            }
            this.field_11.c(this.field_8.d());
            this.field_11.a(this.field_8.c());
        }
        if (this.field_13 != null) {
            this.field_13.c(this.field_8.d());
            this.field_13.a(this.field_11 != null ? this.field_8.c() + this.field_11.f() : this.field_8.c());
        }
        if (this.field_7) {
            this.method_0();
        }
        this.method_5();
        this.method_6();
        Iterator<Class1297> iterator = this.b().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            this.field_1.put(class1297, new Class148(class1297.d(), class1297.c(), class1297.e(), class1297.f()));
            if (!class1297.b()) continue;
            double d6 = this.field_8.d();
            double d7 = this.field_8.c();
            double d8 = class1297.d() + class1297.e() - d6;
            double d10 = class1297.c() + class1297.f() - d7;
            if (d8 > this.field_9) {
                this.field_9 = d8;
            }
            if (!(d10 > this.field_10)) continue;
            this.field_10 = d10;
        }
        return;
    }

    @Override
    public void a(Class1297 class1297, Object ... objectArray) {
        if (objectArray != null && objectArray.length != 0) {
            this.a(class1297, objectArray[0].toString());
            return;
        }
        if (this.field_2 != null) {
            this.a(class1297, this.field_2);
            return;
        }
        this.a(class1297, "");
    }

    @Override
    public void b(Class1297 class1297) {
        this.g().remove(class1297);
    }

    @Override
    public synchronized List<Class1297> b() {
        return new ArrayList<Class1297>(this.field_0.keySet());
    }

    public void n() {
        this.field_11 = null;
        this.field_12 = null;
        this.field_13 = null;
        this.field_14 = null;
    }

    public void k() {
        this.n();
        this.field_10 = 0.0;
        this.field_9 = 0.0;
        Iterator<Class1297> iterator = this.b().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            class1297.c(0.0);
            class1297.a(0.0);
            class1297.d(0.0);
            class1297.b(0.0);
        }
        return;
    }

    private void method_0() {
        Object object22;
        HashMap<Double, Double> hashMap = new HashMap<Double, Double>();
        for (Class1297 class1297 : this.b()) {
            if (!class1297.b() || this.d(class1297).equals((Object)Class944.LEFT) || this.d(class1297).equals((Object)Class944.RIGHT)) continue;
            if (!hashMap.containsKey(class1297.c())) {
                hashMap.put(class1297.c(), class1297.e());
                continue;
            }
            hashMap.put(class1297.c(), (Double)hashMap.get(class1297.c()) + class1297.e());
        }
        double d3 = 0.0;
        for (Object object22 : hashMap.values()) {
            if (!((Double)object22 > d3)) continue;
            d3 = (Double)object22;
        }
        HashMap hashMap2 = new HashMap();
        for (Map.Entry object3 : hashMap.entrySet()) {
            hashMap2.put(object3.getKey(), (double)Math.round(d3 / (Double)object3.getValue() * 100.0) / 100.0);
        }
        object22 = this.b().iterator();
        while (object22.hasNext()) {
            Class1297 class1297 = object22.next();
            if (!class1297.b() || this.d(class1297).equals((Object)Class944.LEFT) || this.d(class1297).equals((Object)Class944.RIGHT)) continue;
            class1297.b(Math.ceil(class1297.e() * (Double)hashMap2.get(class1297.c())));
            class1297.c(Math.floor((class1297.d() - this.field_8.d()) * (Double)hashMap2.get(class1297.c()) + this.field_8.d()));
        }
        return;
    }

    private void method_1() {
        HashMap<Double, Double> hashMap = new HashMap<Double, Double>();
        double d3 = 0.0;
        for (Class1297 object : this.b()) {
            if (!object.b() || this.c(object) || !(object.e() > 130.0)) continue;
            d3 = object.e();
        }
        Iterator<Object> iterator = this.field_0.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            if (!((Class1297)entry.getKey()).b()) continue;
            double d4 = 130.0;
            if (((Class875)entry.getValue()).c() > 0) {
                d4 *= (double)((Class875)entry.getValue()).c();
            }
            ((Class1297)entry.getKey()).b(d4);
            if (!hashMap.containsKey(((Class1297)entry.getKey()).c())) {
                ((Class1297)entry.getKey()).c(this.field_8.d());
            } else {
                ((Class1297)entry.getKey()).c((Double)hashMap.get(((Class1297)entry.getKey()).c()));
            }
            hashMap.put(((Class1297)entry.getKey()).c(), ((Class1297)entry.getKey()).d() + ((Class1297)entry.getKey()).e());
        }
        return;
    }

    private void method_2() {
        double d3 = this.field_8.c();
        double d4 = 0.0;
        Class1297 class1297 = null;
        for (Class1297 object : this.b()) {
            if (!object.b() || !(object.f() > d4)) continue;
            d4 = object.f();
        }
        for (Map.Entry entry : this.field_0.entrySet()) {
            if (!((Class1297)entry.getKey()).b()) continue;
            if (this.field_4) {
                ((Class1297)entry.getKey()).d(d4);
            }
            ((Class1297)entry.getKey()).a(d3);
            if (class1297 == null || ((Class1297)entry.getKey()).c() > class1297.c()) {
                class1297 = (Class1297)entry.getKey();
            }
            if (!((Class875)entry.getValue()).a()) continue;
            d3 += ((Class1297)entry.getKey()).f();
        }
        if (this.field_12 != null) {
            if (class1297 != null) {
                this.field_12.a(class1297.c() + class1297.f());
            } else {
                this.field_12.a(this.field_8.c());
            }
            this.field_12.c(this.field_8.d());
        }
    }

    private void method_3(double d3) {
        double d4 = 0.0;
        Map<Class1297, Class875> map = this.b(d3);
        for (Class1297 object : map.keySet()) {
            if (!object.b() || !(object.e() > d4)) continue;
            d4 = object.e();
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!((Class1297)entry.getKey()).b()) continue;
            double d5 = d4;
            if (((Class875)entry.getValue()).c() > 0) {
                d5 *= (double)((Class875)entry.getValue()).c();
            }
            if (!(((Class1297)entry.getKey()).e() < d5)) continue;
            ((Class1297)entry.getKey()).b(d5);
        }
        double d6 = this.field_8.d();
        Iterator<Class1297> iterator = map.keySet().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            class1297.c(d6);
            d6 += class1297.e();
        }
        return;
    }

    private void method_4(double d3) {
        double d4 = 0.0;
        Class1297 class1297 = null;
        Map<Class1297, Class875> map = this.b(d3);
        for (Class1297 class12972 : map.keySet()) {
            if (!class12972.b() || !(class12972.f() > d4)) continue;
            d4 = class12972.f();
        }
        for (Class1297 class12972 : map.keySet()) {
            if (!class12972.b()) continue;
            if (class12972.f() < d4) {
                class12972.d(d4);
            }
            if (class1297 != null && !(class12972.c() > class1297.c())) continue;
            class1297 = class12972;
        }
        if (this.field_12 != null) {
            if (class1297 != null) {
                this.field_12.a(class1297.c() + class1297.f());
            } else {
                this.field_12.a(this.field_8.c());
            }
            this.field_12.c(this.field_8.d());
        }
    }

    private void method_5() {
        if (this.field_13 == null) {
            return;
        }
        ArrayList<Double> arrayList = new ArrayList<Double>();
        double d3 = 0.0;
        for (Class1297 class1297 : this.b()) {
            if (!class1297.b() || this.c(class1297)) continue;
            if (!arrayList.contains(class1297.c())) {
                d3 += class1297.f();
                arrayList.add(class1297.c());
            }
            class1297.c(class1297.d() + this.field_13.e());
        }
        this.field_13.d(130.0);
        if (this.field_11 != null) {
            this.field_11.b(this.field_11.e() + this.field_13.e());
        }
        if (this.field_12 != null) {
            this.field_12.b(this.field_12.e() + this.field_13.e());
        }
    }

    private void method_6() {
        if (this.field_14 == null) {
            return;
        }
        ArrayList<Double> arrayList = new ArrayList<Double>();
        double d3 = 0.0;
        double d4 = 0.0;
        for (Class1297 class1297 : this.b()) {
            if (!class1297.b() || this.c(class1297)) continue;
            double d5 = class1297.d() + class1297.e();
            if (d5 > d4) {
                d4 = d5;
            }
            if (arrayList.contains(class1297.c())) continue;
            d3 += class1297.f();
            arrayList.add(class1297.c());
        }
        this.field_14.c(d4);
        this.field_14.d(130.0);
        if (this.field_11 != null) {
            this.field_11.b(this.field_11.e() + this.field_14.e());
        }
        if (this.field_12 != null) {
            this.field_12.b(this.field_12.e() + this.field_14.e());
        }
    }

    public Class875 a(String string) {
        Class875 class875 = new Class875();
        if (!(string = string.toLowerCase()).contains(",")) {
            try {
                this.a(class875, string);
            }
            catch (Class987 class987) {
                class987.printStackTrace();
            }
            return class875;
        }
        String[] stringArray = string.split(",");
        int n = stringArray.length;
        int n6 = 0;
        while (n6 < n) {
            String string2 = stringArray[n6];
            while (string2.startsWith(" ")) {
                string2 = string2.substring(1);
            }
            try {
                this.a(class875, string2);
            }
            catch (Class987 class987) {
                class987.printStackTrace();
            }
            ++n6;
        }
        return class875;
    }

    public void a(Class875 class875, String string) throws Class987 {
        if (string.equals("")) {
            return;
        }
        switch (string) {
            case "top": 
            case "north": {
                class875.a(Class944.TOP);
                break;
            }
            case "bottom": 
            case "south": {
                class875.a(Class944.BOTTOM);
                break;
            }
            case "left": 
            case "west": {
                class875.a(Class944.LEFT);
                break;
            }
            case "right": 
            case "east": {
                class875.a(Class944.RIGHT);
                break;
            }
            case "wrap": {
                class875.a(true);
                break;
            }
            default: {
                if (!string.contains(" ")) {
                    throw new Class987("Constraint descriptor not recognized: " + string);
                }
                if (string.startsWith("span ") || string.startsWith("spanX")) {
                    class875.b(Integer.parseInt(string.split(" ")[1]));
                    break;
                }
                if (!string.startsWith("spanY")) {
                    throw new Class987("Constraint descriptor not recognized: " + string);
                }
                class875.a(Integer.parseInt(string.split(" ")[1]));
                break;
            }
        }
    }

    public Map<Class1297, Class875> b(double d3) {
        LinkedHashMap<Class1297, Class875> linkedHashMap = new LinkedHashMap<Class1297, Class875>();
        Iterator<Class1297> iterator = this.b().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (class1297.c() != d3) continue;
            linkedHashMap.put(class1297, this.field_0.get(class1297));
        }
        return linkedHashMap;
    }

    public Map<Class1297, Class875> c(double d3) {
        LinkedHashMap<Class1297, Class875> linkedHashMap = new LinkedHashMap<Class1297, Class875>();
        Iterator<Class1297> iterator = this.b().iterator();
        while (iterator.hasNext()) {
            Class1297 class1297 = iterator.next();
            if (class1297.d() != d3) continue;
            linkedHashMap.put(class1297, this.field_0.get(class1297));
        }
        return linkedHashMap;
    }

    public void a(Class1297 class1297, Class1297 class12972, Class875 class875) {
        if (!this.c(class1297) && class875.d().equals((Object)Class944.NONE)) {
            LinkedHashMap<Class1297, Class875> linkedHashMap = new LinkedHashMap<Class1297, Class875>(this.field_0.size());
            this.field_0.forEach((arg_0, arg_1) -> Class91.lambda$insertBefore$0(class1297, linkedHashMap, class12972, class875, arg_0, arg_1));
            this.field_0 = linkedHashMap;
            return;
        }
    }

    public boolean c(Class1297 class1297) {
        return !this.d(class1297).equals((Object)Class944.NONE);
    }

    public Class944 d(Class1297 class1297) {
        if (!this.field_0.containsKey(class1297)) {
            return Class944.NONE;
        }
        return this.field_0.get(class1297).d();
    }

    public Map<Class1297, Class875> g() {
        return this.field_0;
    }

    @Override
    public double d() {
        return this.field_9;
    }

    @Override
    public double c() {
        return this.field_10;
    }

    public Map<Class1297, Class148> i() {
        return this.field_1;
    }

    public void a(Class1297 class1297, String string) {
        this.a(class1297, this.a(string));
    }

    public void a(Class1297 class1297, Class875 class875) {
        this.field_0.put(class1297, class875);
    }

    @Override
    public void a(Class1297 class1297) {
        this.field_8 = class1297;
    }

    public void b(boolean bl) {
        this.field_7 = bl;
    }

    public void b(String string) {
        this.field_2 = string;
    }

    public void e(boolean bl) {
        this.field_4 = bl;
    }

    public void a(boolean bl) {
        this.field_3 = bl;
    }

    public void c(boolean bl) {
        this.field_6 = bl;
    }

    public void d(boolean bl) {
        this.field_5 = bl;
    }

    private static void lambda$insertBefore$0(Class1297 class1297, Map map, Class1297 class12972, Class875 class875, Class1297 class12973, Class875 class8752) {
        if (class12973.equals(class1297)) {
            map.put(class12972, class875);
        }
        if (class12973.equals(class12972)) {
            return;
        }
        map.put(class12973, class8752);
    }

    public static void b(Class281[] class281Array) {
        field_15 = class281Array;
    }

    public static Class281[] j() {
        return field_15;
    }

    static {
        if (Class91.j() == null) {
            Class91.b(new Class281[2]);
        }
    }
}

