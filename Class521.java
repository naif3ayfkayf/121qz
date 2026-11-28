/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import manthe.Class64;

public class Class521 {
    Class field_0;
    Class field_1;
    Class64 field_2;
    Class64 field_3;
    Class64 field_4;
    Set<String> field_5;
    Class64 field_6;
    Class64 field_7;
    Class64 field_8;
    Class64 field_9;
    Class64 field_10;
    Class64 field_11;

    void method_0() {
        this.field_1 = Class1.gcj("Lnet/minecraft/launchwrapper/Launch;");
        this.field_0 = Class1.gcj("Lnet/minecraft/launchwrapper/LaunchClassLoader;");
        this.field_2 = new Class64(this.field_1, "classLoader", false, true, "Lnet/minecraft/launchwrapper/LaunchClassLoader;");
        this.field_3 = new Class64(this.field_0, "negativeResourceCache", false, false, Set.class);
        this.field_5 = new HashSet<String>();
        this.field_5.addAll((Set)this.field_3.f(this.field_2.f(null)));
        this.field_4 = new Class64(this.field_0, "invalidClasses", false, false, Set.class);
        this.field_6 = new Class64(ClassLoader.class, "classes", false, false, Vector.class);
        this.field_7 = new Class64(ClassLoader.class, "defaultDomain", false, false, ProtectionDomain.class);
        this.field_8 = new Class64(this.field_0, "packageManifests", false, false, Map.class);
        this.field_9 = new Class64(Package.class, "loader", false, false, ClassLoader.class);
        this.field_10 = new Class64(ClassLoader.class, "packages", false, false, HashMap.class);
        this.field_11 = new Class64(ClassLoader.class, "domains", false, false, Set.class);
    }

    public void d() throws Exception {
        Set set = (Set)this.field_4.f(this.field_2.f(null));
        set.clear();
        System.gc();
    }

    public void b(ClassLoader classLoader) throws Exception {
        this.field_7.a((Object)classLoader, (Object)null);
        this.a(Class1.class);
    }

    public void a(Class<? extends Class1> clazz) throws Exception {
        Package package_ = clazz.getPackage();
        if (package_ != null) {
            this.field_9.a((Object)package_, (Object)null);
        }
    }

    public void b() throws Exception {
        Set set = (Set)this.field_3.f(this.field_2.f(null));
        ArrayList arrayList = new ArrayList();
        set.clear();
        System.gc();
    }

    public void g() throws Exception {
    }

    public void f() throws Exception {
    }

    public void a(ClassLoader classLoader) throws Exception {
        Set set = (Set)this.field_11.f(classLoader);
        set.clear();
    }

    public void c() throws Exception {
    }

    public void e() throws Exception {
        Vector vector = (Vector)this.field_6.f(Class521.class.getClassLoader());
        vector.clear();
    }
}

