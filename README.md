# Forcing a different version of kotlin for compilation doesn't work 

This is a reproducer for a problem we encounter in a larger codebase. We are currently blocked on gradle 9.3.1 which 
embbeds kotlin 2.2.21.

We tried following the recommendations from this blog article  https://blog.gradle.org/three-kotlin-versions-in-a-gradle-project#4-the-kotlin-language-version-for-your-build-logic 
in order to be able to upgrade to kotlin 9.4. However doing so we encounter compilation errors consistent with a kotlin
2.3 compilation instead of 2.2. 

How to reproduce : revert the HEAD commit to use gradle 9.3.1 and kotlin 2.2 
run 
```shell
./gradlew classes
```
the compilation should succeed

drop the revert commit to move back to gradle 9.4.1 and try compiling again, the compilation fails with 
```shell
> Task :compileKotlin FAILED
e: file:///home/jean/malt/src/repository-test-example/src/main/kotlin/com/example/sample/FooController.kt:42:13 Return type mismatch: expected 'Author?', actual 'Unit'.
```

Please point out how to use gradle > 9.3.1 while preserving a kotlin 2.2 compatible compilation 