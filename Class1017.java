/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import java.util.Set;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class268;
import manthe.Class377;

public class Class1017
implements Class268 {
    private final Set<Class> field_0;
    private final Color field_1;
    private static boolean field_2;

    public Class1017(Set<Class> set, Color color) {
        this.field_0 = set;
        this.field_1 = color;
    }

    public Class1017(Set<Class> set) {
        this(set, new Color(255, 255, 255));
    }

    @Override
    public boolean a(Class377 class377) {
        Class clazz;
        Iterator<Class> iterator = this.field_0.iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!class377.a(clazz = iterator.next()));
        return true;
    }

    @Override
    public Color a(Object object) {
        return this.field_1;
    }

    public static void b(boolean bl) {
        field_2 = bl;
    }

    public static boolean d() {
        return field_2;
    }

    public static boolean c() {
        boolean bl = Class1017.d();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1017.d()) {
            Class1017.b(true);
        }
    }
}

