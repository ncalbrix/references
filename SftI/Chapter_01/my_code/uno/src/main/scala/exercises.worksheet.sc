/* Exercices du chapitre 1 */

/* 1. In the Scala REPL, type 3. followed by the Tab key. What methods can be applied? */

/*
Toutes les méthodes suivantes peuvent être invoquées sur l'argument `3` :

!=                    <<                    byteValue             getClass              isValidShort          round                 toDouble              unary_~
##                    <=                    compare               hashCode              isWhole               runtimeChecked        toFloat               until
%                     ==                    compareTo             intValue              longValue             shortValue            toHexString           wait
&                     >                     describeConstable     isInfinite            max                   sign                  toInt                 |
*                     >=                    doubleValue           isInstanceOf          min                   signum                toLong
+                     >>                    ensuring              isNaN                 ne                    synchronized          toOctalString
-                     >>>                   eq                    isValidByte           nn                    to                    toShort
->                    ^                     equals                isValidChar           notify                toBinaryString        toString
/                     abs                   floatValue            isValidInt            notifyAll             toByte                unary_+
<                     asInstanceOf          formatted             isValidLong           resolveConstantDesc   toChar                unary_-

*/




/* 2. In the Scala REPL, compute the square root of 3, and then square that value. By how much does the result differ from 3? 
(Hint: The res variables are your friend.)
*/

import math.sqrt
import math.pow

pow(sqrt(3), 2)
3 - res0




/* 3. What happens if you define a variable res99 in the REPL? */

var res99: Int = 5
// Essayons d'entrer une nouvelle expression
5 + 4
res99 += 1
// Les valeurs qui stockent les résultats des expressions reprennent à partir de res100
// Par ailleurs, la variable res99 peut être modifiée (étant donnée qu'elle a été déclarée avec le mot clef var)




/* 4. Scala lets you multiply a string with a number—try out "crazy" * 3 in the REPL. What does this operation do?
Where can you find it in Scaladoc? */

"crazy" * 3 // Cette expression renvoie un objet de type String contenant la valeur "crazycrazycrazy"
/*
Cette opération concatène la chaîne de caractères définie comme le premier argument un nombre de fois égal au second argument
Cette opération peut être trouvée dans la Scaladoc dans la classe StringOps : 
  def *(n: Int): String

On peut notamment chercher les opérations qui ont la même signature en cherchant dans la barre de recherche de la Scaladoc :
  String => Int => String

ATTENTION, l'ordre des opérandes est important! Écrire 
  "crazy" * 3
est équivalent à écrire
  "crazy".*(3)
On invoque la méthode `*(n :Int)` sur un objet de type String, mais il n'existe pas de méthode `*(s: String)` pour les objets de type
Int, donc écrire `3 * "crazy"` renverra une erreur
*/




/* 5. What does 10 max 2 mean? In which class is the max method defined? */
10 max 2 // Renvoie la valeur 10

/*
Cette notation est équivalent à
  10.max(2)

La méthode qui est invoquée ici est la méthode
  def max(that: Int): Int 

Cette méthode est définie dans la classe Int
*/




/* 6. Using BigInt, compute 2 to the power 1024. */
BigInt(2).pow(1024)

/*
Ici, on définit un nouvel objet de type BigInt et de valeur 2 en utilisant le companion object de la class BigInt : `BigInt(2)`
On utilise ensuite la méthode `pow()` de la class BigInt pour calculer une puissance qui renverra un BigInt (avec une précision arbitraire)
*/




/* 7. What do you need to import so that you can get a random prime as probablePrime(100, Random), without any qualifiers
before probablePrime and Random? */

import math.BigInt.probablePrime
import util.Random

probablePrime(100, Random)

/*
Ici, tous ces imports viennent de la bibliothèque standard de Scala, les paths complets de la méthode probablePrime et de la class Random sont :
  scala.math.BigInt.probablePrime
  scala.util.Random
Mais on peut ommettre le `scala` en début de path
*/




/* 8. One way to create random file or directory names is to produce a random BigInt and convert it to base 36,
yielding a string such as "qsnvbevtomcj38o06kul". Poke around Scaladoc to find a way of doing this in Scala. */

val randDirName: String = BigInt(256, Random).toString(36)

/*
Ici, on génère d'abord un BigInt aléatoire sur 256 bits en utilisant une des définitions de la méthode `apply()`
définie dans le companion object de la classe BigInt : 
  def apply(numbits: Int, rnd: Random): BigInt

Puis on transforme cet objet en String contenant sa représentation en base 36 en utilisant une définition de
la méthode `toString()` définie dans la classe BigInt :
  def toString(radix: Int): String
*/




/* 9. How do you get the first character of a string in Scala? The last character? */

val hello: String = "Hello World"
val firstChar: Char = hello.head
val lastChar: Char = hello.last

/*
À noter : les méthodes `head()` et `last()`, définies dans la classe StringOps, renvoient des objets de type Char et ne prennent
pas d'arguments, elles sont donc invoquées sans paranthèses
*/




/* 10. What do the take, drop, takeRight, and dropRight string methods do?
What advantage or disadvantage do they have over using substring? */

hello.take(5) // Renvoie une String contenant les n premiers caractères de la String de départ
hello.drop(5) // Renvoie une String contenant la String de départ moins les n premiers caractères

hello.takeRight(5) // Renvoie une String contenant les n derniers caractères de la String de départ
hello.dropRight(5) // Renvoie une String contenant la String de départ moins les n derniers caractères

hello.substring(5) // Avec un seul argument, substring a le même comportement que drop
hello.substring(5, 9) // Renvoie une String contenant les caractères de ls String de départ situés entre les positions spécifiés par les deux arguments

/*
Globalement, substring est plus indiquée si l'on souhaite sélectionner au milieu d'une String avec des indices bien définis
Les méthodes take, drop, takeRight, dropRight sont plus indiquée si l'on veut travailler relativement au début ou à la fin de la String
ATTENTION : substring peut lancer une StringIndexOutOfBoundsException, une erreur si un des indices spécifiés sort des limites de la longueur
de la String. Les méthodes take, drop, takeRight, dropRight n'ont pas ce problème et fonctionne quoi qu'il arrive
*/
