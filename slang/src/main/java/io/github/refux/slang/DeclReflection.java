package io.github.refux.slang;

import java.lang.foreign.MemorySegment;
import java.util.AbstractList;
import java.util.List;

/**
 * Reflected {@code slang::DeclReflection}: one declaration in a module — a struct, function, variable,
 * generic, namespace, enum, or the module itself — and the declarations it contains. A module's comes
 * from {@link Module#declaration()}; a struct's type is {@code getType()}.
 */
public final class DeclReflection extends io.github.refux.slang.gen.DeclReflection {
    /** Wraps a raw reflection pointer; normally obtained by traversing the reflection tree. */
    public DeclReflection(MemorySegment self, Object owner) {
        super(self, owner);
    }

    /** The declaration's kind as an idiomatic enum ({@code getKind()} returns the raw value). */
    public DeclKind kind() {
        return DeclKind.of(getKind());
    }

    /**
     * The declaration's name (alias of {@code getName()}), or null for one without a name, such as an
     * {@code import}.
     */
    public String name() {
        return getName();
    }

    /**
     * The declarations this one contains, in source order, as a lazy list view over
     * {@code getChildrenCount/getChild}.
     */
    public List<DeclReflection> children() {
        int count = getChildrenCount();
        return new AbstractList<>() {
            @Override
            public DeclReflection get(int index) {
                return getChild(index);
            }

            @Override
            public int size() {
                return count;
            }
        };
    }
}
