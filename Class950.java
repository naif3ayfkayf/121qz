/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1400;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public class Class950
implements Class1400 {
    private String field_0;
    private InsnList field_1 = new InsnList();
    private InsnList field_2 = new InsnList();
    private FieldNode field_3;

    public Class950(String string) {
        this.field_0 = string;
    }

    @Override
    public InsnList e() {
        return this.field_1;
    }

    @Override
    public InsnList b() {
        return this.field_2;
    }

    @Override
    public void a(ClassNode classNode, MethodNode methodNode) {
        Iterator<FieldNode> iterator = classNode.fields.iterator();
        while (iterator.hasNext()) {
            FieldNode fieldNode = iterator.next();
            if (!fieldNode.name.equals(this.field_0)) continue;
            this.field_3 = fieldNode;
            this.field_1.add(new VarInsnNode(25, 0));
            this.field_1.add(new FieldInsnNode(180, classNode.name, fieldNode.name, fieldNode.desc));
            this.field_2.add(new VarInsnNode(25, 0));
            this.field_2.add(new FieldInsnNode(181, classNode.name, fieldNode.name, fieldNode.desc));
        }
        return;
    }

    @Override
    public String c() {
        return this.field_3.desc;
    }

    @Override
    public boolean a() {
        return false;
    }

    @Override
    public Class1400 a(Class clazz) {
        return this;
    }

    @Override
    public String d() {
        return null;
    }
}

