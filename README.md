# MyFirstClasses

A collection of Java exercises I wrote while learning object-oriented programming and the Java standard library. Each package is a small, self-contained exercise with its own `main` method that you can run on its own.

Identifiers and console messages are in Spanish because that is the language of the course; the concepts are the same in any Java codebase.

> **Note:** these are learning exercises, not a production application. They are here to show what I have practised and how my code has improved over time.

## Requirements

- Java 21 or newer (some exercises use `List.removeFirst()`, switch expressions and pattern matching for `instanceof`)
- Eclipse (the `.project` / `.classpath` files let you import it directly), or just a terminal

## How to run

**Eclipse:** `File > Import > Existing Projects into Workspace`, pick this folder, then right-click any class with a `main` method and choose `Run As > Java Application`.

**Terminal:**

```bash
javac -d bin $(find src -name "*.java")
java -cp bin MyBooks.Test
```

Replace `MyBooks.Test` with any `package.Class` from the table below.

## What is in each package

| Topic | Packages | What it practises |
|---|---|---|
| Classes and constructors | `MiSegundaClase`, `MiTerceraClase`, `singleclassesdado`, `singleclassespoint1`, `singleclassesvector`, `counter` | Encapsulation, constructor overloading, static counters, input validation |
| Inheritance | `_12Inheritance`, `_12InheritanceAfter`, `HerenciaFiguras`, `MyBooks`, `TurismoApp`, `Universo` | Abstract classes, `super`, polymorphism. `_12Inheritance` is the "before" version with duplicated code; `_12InheritanceAfter` is the refactored version |
| Interfaces | `interfaces` | Multiple interfaces per class, programming to an interface |
| Generics | `TestGeneric`, `TestGeneric1`, `TestGeneric2`, `TestGeneric3` | Generic classes with one, two and three type parameters |
| Enums | `enumerados`, `enumerados1`, `_collections` | Enums with fields and methods |
| Collections | `listas`, `colecciones_y_maps`, `collectionymaps`, `_collections`, `_collectionsexamen`, `orden` | `List`, `Set`, `Map`, `Comparator`, `equals`/`hashCode`, bounded generics (`Corral<T extends Animal>`) |
| Exceptions | `excepciones` | Custom checked exceptions and an exception hierarchy |
| Lambdas and streams | `interfaces_funcionales`, `interfaces_funcionales1`, `interfaces_funcionales2`, `interfaces_funcionales_copias`, `streams` | Functional interfaces (including my own re-implementations of `Function`, `Predicate`, etc.), lambdas, `filter`/`map`/`sorted`/`distinct`/`reduce` |

## Author

<!-- Add your name, a short line about yourself and a link to your LinkedIn/portfolio here -->
