# Patches need these methods to exist on their own. Their names are still obfuscated.
-keepclasseswithmembers,allowobfuscation class * {
    @app.morphe.neocalculator.PatchTarget <methods>;
}

# Real apps are rarely obfuscated the same everywhere. These rules keep a few names on purpose, so the
# example patches of https://github.com/MorpheApp/morphe-patches-template can show how to find each kind
# of class. Everything without a rule is renamed and moved to the root package.

# Keeps the name of the class and of the method. Without its constructor, code added by a patch could not
# create an instance.
-keep class app.morphe.neocalculator.calculator.Evaluator {
    <init>();
    java.lang.String evaluate(java.lang.String);
}

# Keeps only the name of the class. Its fields and methods are renamed.
-keepnames class app.morphe.neocalculator.plus.NeoPlus

# Keeps only the name of the package. Its classes, fields and methods are renamed.
-keeppackagenames app.morphe.neocalculator.analytics
