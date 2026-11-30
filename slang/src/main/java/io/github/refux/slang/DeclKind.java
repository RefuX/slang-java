package io.github.refux.slang;

import io.github.refux.slang.ffi.gen.SlangDeclKind;
import java.util.HashMap;
import java.util.Map;

/**
 * What a reflected declaration is ({@code SlangDeclKind} / {@code DeclReflection::Kind}) with
 * {@link #value()} / {@link #of(int)} escape hatches. Unmapped (newer) values return
 * {@link #UNKNOWN}.
 */
public enum DeclKind {
    /** Sentinel for ABI values this enum does not know (carries no raw value). */
    UNKNOWN(Integer.MIN_VALUE),
    /** A declaration reflection does not describe, such as an {@code import} or {@code module} statement. */
    UNSUPPORTED_FOR_REFLECTION(SlangDeclKind.SLANG_DECL_KIND_UNSUPPORTED_FOR_REFLECTION),
    STRUCT(SlangDeclKind.SLANG_DECL_KIND_STRUCT),
    FUNCTION(SlangDeclKind.SLANG_DECL_KIND_FUNC),
    MODULE(SlangDeclKind.SLANG_DECL_KIND_MODULE),
    GENERIC(SlangDeclKind.SLANG_DECL_KIND_GENERIC),
    VARIABLE(SlangDeclKind.SLANG_DECL_KIND_VARIABLE),
    NAMESPACE(SlangDeclKind.SLANG_DECL_KIND_NAMESPACE),
    ENUM(SlangDeclKind.SLANG_DECL_KIND_ENUM);

    private static final Map<Integer, DeclKind> BY_VALUE = new HashMap<>();

    static {
        for (DeclKind k : values()) {
            if (k != UNKNOWN) {
                BY_VALUE.put(k.value, k);
            }
        }
    }

    private final int value;

    DeclKind(int value) {
        this.value = value;
    }

    /** The raw {@code SlangDeclKind} ABI value ({@code Integer.MIN_VALUE} for UNKNOWN). */
    public int value() {
        return value;
    }

    /** Maps a raw ABI value; unmapped (newer) values return {@link #UNKNOWN}. */
    public static DeclKind of(int value) {
        return BY_VALUE.getOrDefault(value, UNKNOWN);
    }
}
