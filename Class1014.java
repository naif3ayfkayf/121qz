/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1044;
import manthe.Class1072;
import manthe.Class1159;
import manthe.Class1224;
import manthe.Class126;
import manthe.Class1416;
import manthe.Class148;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class189;
import manthe.Class224;
import manthe.Class238;
import manthe.Class281;
import manthe.Class81;
import manthe.Class859;
import manthe.Class86;
import manthe.Class865;
import manthe.Class917;
import manthe.Class938;
import manthe.Class943;
import manthe.Class945;
import manthe.Class991;
import org.lwjgl.input.Mouse;

public abstract class Class1014
implements Class945,
Class1416,
Cloneable {
    private final Map<Class148, Class1159> field_0 = new LinkedHashMap<Class148, Class1159>();
    private final Class148 field_1 = new Class148(-10000.0, -10000.0, 0.0, 0.0);
    public Color field_2 = f;
    protected Class224 field_3;
    protected Class86 field_4;
    protected int field_5 = 0;
    protected int field_6 = 0;
    protected Set<Class189> field_7 = new HashSet<Class189>();
    protected Set<Class1224> field_8 = new HashSet<Class1224>();
    private List<Class945> field_9 = new ArrayList<Class945>();
    private Class148 field_10 = null;
    private Color field_11 = g;
    private boolean field_12 = true;
    private Class1416 field_13;
    private Class169 field_14;
    private boolean field_15 = true;
    private Class1072 field_16;
    private String field_17 = "";
    private long field_18;
    private boolean field_19;
    private boolean field_20;
    private Color field_21;
    private boolean field_22 = true;
    private static Class281[] field_23;

    public Class1014 T() {
        try {
            Class1014 class1014 = (Class1014)super.clone();
            class1014.field_9 = new ArrayList<Class945>();
            Iterator<Class945> iterator = this.field_9.iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    return class1014;
                }
                Class945 class945 = iterator.next();
                if (!(class945 instanceof Class1014)) continue;
                Class1014 class10142 = (Class1014)class945;
                class1014.field_9.add(class10142.T());
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
            return null;
        }
    }

    @Override
    public void c(boolean bl) {
        if (this.e()) {
            for (Class945 class945 : this.field_9) {
                class945.c(bl);
            }
        }
    }

    @Override
    public void c() {
        if (this.field_16 == null) {
            this.field_16 = new Class1044(this, this.field_17, Class865.field_0, 0.75);
            this.field_16.d(true);
            this.field_16.b(10.0);
            this.field_16.c(this.q());
        }
        for (Class189 object2 : this.field_7) {
            object2.a(this);
        }
        if (this.e()) {
            Object object;
            if (this.field_4 != null) {
                object = Class917.b();
                this.field_6 = ((Class86)object).field_1 - this.field_4.field_1;
                this.field_5 = ((Class86)object).field_0 - this.field_4.field_0;
            }
            if (!(this.field_3 instanceof Class126) && this.field_3 != null) {
                this.field_3.b();
            }
            if (this instanceof Class943 && !Mouse.isButtonDown(0)) {
                ((Class943)((Object)this)).d(false);
            }
            for (Class945 class945 : this.field_9) {
                class945.c();
            }
            if (this.field_16 != null) {
                if (this.field_16.E() != null && !this.field_16.E().isEmpty()) {
                    if (this.g()) {
                        if (this.field_18++ >= 25L) {
                            this.field_16.a(true);
                            object = Class917.b();
                            this.field_16.a((double)(((Class86)object).field_0 + 8));
                            this.field_16.d(((Class86)object).field_1 + 2);
                            this.field_16.c(this.r().b(this.field_16.E()) * 0.7);
                            Class1516.a(this.field_16);
                        }
                    } else {
                        this.field_18 = 0L;
                        Class1516.b(this.field_16);
                    }
                } else {
                    Class1516.b(this.field_16);
                }
            }
            this.field_4 = Class917.b();
            if (this.field_3 instanceof Class126 && this.field_3 != null) {
                this.field_3.b();
            }
        }
    }

    @Override
    public double t() {
        return this.field_1.a();
    }

    @Override
    public void a(double d3) {
        this.field_1.a(d3);
    }

    @Override
    public double k() {
        return this.field_1.b();
    }

    @Override
    public void d(double d3) {
        this.field_1.b(d3);
    }

    @Override
    public Class148 m() {
        return this.field_1;
    }

    @Override
    public Class1416 s() {
        return this.field_13;
    }

    @Override
    public void a(Class1416 class1416) {
        this.field_13 = class1416;
    }

    public Class1025 Q() {
        if (this.s() != null) {
            Class1416 class1416 = this.s();
            while (class1416 != null) {
                if ((class1416 = class1416.s()) == null || !(class1416 instanceof Class1025)) continue;
                return (Class1025)class1416;
            }
        }
        return null;
    }

    @Override
    public boolean a(char c2, int n) {
        Class945 class945;
        if (!this.e()) {
            return false;
        }
        Iterator<Class945> iterator = this.v().iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!(class945 = iterator.next()).e() || !class945.a(c2, n));
        return true;
    }

    private void method_0(Class945 class945, Class945 class9452) {
        Object object;
        if (class9452.equals(class945)) {
            return;
        }
        if (class9452 instanceof Class81) {
            object = (Class81)((Object)class9452);
            object.e(false);
        }
        if (class9452 instanceof Class1416) {
            object = (Class1416)class9452;
            for (Class945 class9453 : object.v()) {
                this.method_0(class945, class9453);
            }
        }
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        if (this.e()) {
            for (Class945 object : this.field_9) {
                if (!object.a(n, n6, n10)) continue;
                Iterator<Class945> iterator = this.field_9.iterator();
                while (iterator.hasNext()) {
                    Class945 class945 = iterator.next();
                    this.method_0(object, class945);
                }
                return true;
            }
            if (this.g()) {
                Iterator<Class945> iterator = new ArrayList<Map.Entry<Class148, Class1159>>(this.field_0.entrySet()).listIterator(this.field_0.size());
                while (iterator.hasPrevious()) {
                    Map.Entry entry = (Map.Entry)iterator.previous();
                    Class148 class148 = (Class148)entry.getKey();
                    Class1159 class1159 = (Class1159)entry.getValue();
                    if (class1159 == null) {
                        return true;
                    }
                    if (class148 == null) {
                        class1159.a(this, n, n6, n10);
                        return true;
                    }
                    if (!class148.a(this.t(), this.k()).a(Class917.b())) continue;
                    class1159.a(this, n, n6, n10);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Set<Class1224> h() {
        return this.field_8;
    }

    @Override
    public boolean a(int n, int n6) {
        return this.field_1.b(n, n6);
    }

    @Override
    public boolean e() {
        return this.field_12;
    }

    @Override
    public void a(boolean bl) {
        this.field_12 = bl;
    }

    @Override
    public Set<Class148> o() {
        return this.field_0.keySet();
    }

    @Override
    public void a(Class148 class148, Class1159 class1159) {
        this.field_0.put(class148, class1159);
    }

    @Override
    public Class859 r() {
        return Class938.field_6.j();
    }

    @Override
    public double q() {
        return this.field_1.d();
    }

    @Override
    public void c(double d3) {
        this.field_1.c(d3);
    }

    @Override
    public double b() {
        return this.field_1.c();
    }

    @Override
    public void b(double d3) {
        this.field_1.d(d3);
    }

    @Override
    public Color f() {
        return this.field_2;
    }

    @Override
    public void b(Color color) {
        this.field_2 = color;
    }

    @Override
    public Color n() {
        return this.field_11;
    }

    @Override
    public void a(Color color) {
        this.field_11 = color;
    }

    @Override
    public List<Class945> v() {
        return this.field_9;
    }

    @Override
    public List<Class945> w() {
        ArrayList<Class945> arrayList = new ArrayList<Class945>();
        Iterator<Class945> iterator = this.field_9.iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            if (!class945.e()) continue;
            arrayList.add(class945);
        }
        return arrayList;
    }

    public Class945 b(Class169 class169) {
        Class945 class945;
        Iterator<Class945> iterator = this.field_9.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class945 = iterator.next()).p().equals(class169));
        return class945;
    }

    @Override
    public Class945 b(Class945 class945) {
        class945.a(this);
        this.field_9.add(class945);
        return class945;
    }

    public boolean c(Class945 class945) {
        return this.field_9.contains(class945);
    }

    public Class945[] a(Class945[] class945Array) {
        Class945[] class945Array2 = class945Array;
        int n = class945Array2.length;
        int n6 = 0;
        while (n6 < n) {
            Class945 class945 = class945Array2[n6];
            class945.a(this);
            this.field_9.add(class945);
            ++n6;
        }
        return class945Array;
    }

    @Override
    public Class945 a(int n, Class945 class945) {
        this.field_9.add(n, class945);
        return class945;
    }

    @Override
    public void a(Class945 class945) {
        this.field_9.remove(class945);
    }

    public void J() {
        this.field_9.clear();
    }

    @Override
    public Class224 u() {
        return this.field_3;
    }

    @Override
    public void a(Class224 class224) {
        class224.a(this);
        this.field_3 = class224;
    }

    public Class148 K() {
        return this.field_10;
    }

    public void a(Class148 class148) {
        Iterator<Class945> iterator = this.field_9.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.field_10 = class148;
                return;
            }
            Class945 class945 = iterator.next();
            if (!(class945 instanceof Class1014)) continue;
            ((Class1014)class945).a(class148);
        }
    }

    @Override
    public boolean g() {
        Object object;
        if (!this.field_22) {
            return false;
        }
        boolean bl = true;
        if (!(this instanceof Class1025)) {
            Class1416 class1416;
            object = Class938.field_6.H().b(Class1516.class);
            Class1416 class14162 = this;
            while ((class1416 = class14162.s()) != null) {
                class14162 = class1416;
            }
            if (class14162 instanceof Class1025 && !class14162.equals(((Class1516)object).ao())) {
                bl = false;
            }
        }
        object = Class917.b();
        if (this.field_10 != null) {
            int n = Mouse.getX();
            int n6 = Mouse.getY();
            return (double)n > this.field_10.a() && (double)n6 > this.field_10.b() && (double)n < this.field_10.a() + this.field_10.d() && (double)n6 < this.field_10.b() + this.field_10.c() && bl && this.a(((Class86)object).field_0, ((Class86)object).field_1);
        }
        return bl && this.a(((Class86)object).field_0, ((Class86)object).field_1);
    }

    public int O() {
        return this.field_5;
    }

    public int M() {
        return this.field_6;
    }

    @Override
    public Set<Class189> j() {
        return this.field_7;
    }

    @Override
    public void a(Class189 class189) {
        this.field_7.add(class189);
    }

    public void a(Class1224 class1224) {
        this.field_8.add(class1224);
    }

    @Override
    public Class169 p() {
        return this.field_14;
    }

    @Override
    public void a(Class169 class169) {
        this.field_14 = class169;
    }

    @Override
    public boolean i() {
        return this.field_15;
    }

    public void j(boolean bl) {
        this.field_15 = bl;
    }

    public Class1072 U() {
        return this.field_16;
    }

    public void b(String string) {
        if (this.field_16 != null) {
            this.field_16.a(string);
        } else {
            this.field_17 = string;
        }
    }

    public String L() {
        return this.field_17;
    }

    @Override
    public boolean d() {
        if (this.N() && !Class1.ib()) {
            return true;
        }
        return this.field_19;
    }

    @Override
    public void b(boolean bl) {
        this.field_19 = bl;
    }

    public boolean N() {
        return this.field_20;
    }

    public void h(boolean bl) {
        this.field_20 = bl;
    }

    public void a(Class945 class945, Consumer<Class945> consumer) {
        block5: {
            block6: {
                block4: {
                    consumer.accept(class945);
                    if (class945 instanceof Class238 || class945 instanceof Class991) {
                        return;
                    }
                    if (!(class945 instanceof Class1030)) break block4;
                    for (Class945 class9452 : ((Class1030)class945).A().v()) {
                        this.a(class9452, consumer);
                    }
                    break block5;
                }
                if (!(class945 instanceof Class1025)) break block6;
                for (Class945 class9453 : ((Class1025)class945).aj().v()) {
                    this.a(class9453, consumer);
                }
                break block5;
            }
            if (!(class945 instanceof Class1416)) break block5;
            for (Class945 class9454 : ((Class1416)class945).v()) {
                this.a(class9454, consumer);
            }
        }
    }

    public Color P() {
        return this.field_21;
    }

    public void c(Color color) {
        this.field_21 = color;
    }

    public void i(boolean bl) {
        this.field_22 = bl;
    }

    public void R() {
        if (this.p() != null) {
            this.p().d();
        }
    }

    public boolean I() {
        if (!this.e()) {
            return false;
        }
        Class1416 class1416 = this.s();
        while (class1416 != null) {
            if (!class1416.e()) {
                return false;
            }
            class1416 = class1416.s();
        }
        return true;
    }

    public Object clone() throws CloneNotSupportedException {
        return this.T();
    }

    @Override
    public Class945 l() {
        return this.T();
    }

    public static void b(Class281[] class281Array) {
        field_23 = class281Array;
    }

    public static Class281[] S() {
        return field_23;
    }

    static {
        if (Class1014.S() == null) {
            Class1014.b(new Class281[5]);
        }
    }
}

