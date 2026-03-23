# Build avoidance fails to rebuild annotation changes


Some changes in annotations on interfaces methods which have a concrete 
implementation will not trigger a rebuild of implementing classes.
In this repo you can trigger this effect and make the tests work when they
should fail. 

I recommend using a project local gradle home to ensure reproductibility and
avoid polluting your global gradle home.
Since this is build cache related, using a local gradle home makes it easy to
reset the state of the build cache for this project only.
  

1. run the tests once to populate the build cache
   ```shell
     ./gradlew -Dgradle.user.home=./gradle-home test --scan
   ```  
2. Edit `src/main/kotlin/com/example/sample/FooApi.kt` and change the
   `RequestMapping` annotation path from `foo` to `fo0`
   ```kotlin
    @RequestMapping(
            method = [RequestMethod.GET],
    // -        value = ["/sample/api/foo"],
            value = ["/sample/api/fo0"],
            produces = ["application/json"]
    )
    ```
3. run the tests again. They should fail but they won't.


Inspecting the bytecode of the compiled classes shows that the annotation path 
in `build/classes/kotlin/main/com/example/sample/FooController.class` is not
changed and still references the old path.

This can be worked around on the cli by using `--rerun-tasks`, but when 
building and running tests using gradle in intellij we can't tell it to use 
`--rerun-tasks`. As a result we are regularly forced to clear the whole build 
cache to fix the issue.

I am not 100% sure if the issue is with gradle, kotlin or the kotlin gradle 
plugin.

- Initial build scan example : https://scans.gradle.com/s/blzawq6rxnh4y
- After change build scan example : https://scans.gradle.com/s/mabmzjtp7nchk

We see the compileKotlin task runs but it only recompiles `FooApi.class` and 
doesn't update `FooController.class` leaving an invalid FooController bytecode.  