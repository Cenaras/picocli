# Overall task
Your overall task is to provide NullAway annotation and fix NullAway errors such that the code compiles and all tests run.
NullAway uses JSpecifyMode and OnlyNullMarked. You should NOT mark modules / classes yourself with @NullMarked, this has already been done
for the relevant files.

Your task is to add @Nullable annotations where needed. If you can guarantee that a NulLAway warning is a false positive, you can suppress it as well,
but you must be 100% certain that it indeed is a false positive.

To verify that your changes are correct, make sure that no tests fail.

Make as few changes to the code as possible, and keep naming / coding contentions as they are applied in the project as of now.

**How to compile**
You can compile the relevant files using `./gradlew :compileJava`

**How to run tests**
You can run the tests using `./gradlew :test`

# Structure of repo
We are only working with the files contained within the src directory, all other sub-projects can be ignored for now.
`src/main` contains the source files. For now only `AutoComplete.java` has been marked with @NullMarked, so that's the only file you need to care about for now.
The tests are located in `src/test`. None of these tests may fail after your modifications.

