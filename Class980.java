/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Queue;
import manthe.Class1197;
import manthe.Class37;
import manthe.Class870;

class Class980 {
    private final Class1197 field_0;
    private final int field_1;
    private final int field_2;

    private Class980(Class1197 class1197, int n, int n6) {
        this.field_0 = class1197;
        this.field_1 = n;
        this.field_2 = n6;
    }

    public void a(int n, Queue<Class870> queue) {
        if (this.field_0 == Class1197.MOVE) {
            queue.add(new Class870(n, this.field_1, 0, 0));
            queue.add(new Class870(n, this.field_2, 0, 0));
        } else if (this.field_0 == Class1197.SHIFTCLICK) {
            queue.add(new Class870(n, this.field_1, 0, 1));
        } else if (this.field_0 == Class1197.SWAP) {
            queue.add(new Class870(n, this.field_1, 0, 0));
            queue.add(new Class870(n, this.field_2, 0, 0));
            queue.add(new Class870(n, this.field_1, 0, 0));
        } else if (this.field_0 == Class1197.CLICK) {
            queue.add(new Class870(n, this.field_1, 0, 0));
        }
    }

    Class980(Class1197 class1197, int n, int n6, Class37 class37) {
        this(class1197, n, n6);
    }
}

