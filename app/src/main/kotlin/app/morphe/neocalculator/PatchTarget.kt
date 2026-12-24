package app.morphe.neocalculator

/** Keeps a method as a separate method in release builds. R8 still renames it. */
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.FUNCTION)
annotation class PatchTarget
