# The bundled card deck is parsed with kotlinx.serialization. Keep the
# generated serializers and the annotations that carry the JSON names.
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**

-keep,includedescriptorclasses class app.graphe.cartoes.**$$serializer { *; }
-keepclassmembers class app.graphe.cartoes.** {
    *** Companion;
}
-keepclasseswithmembers class app.graphe.cartoes.** {
    kotlinx.serialization.KSerializer serializer(...);
}
