# My notes


| Command                    | Description                                 |
|----------------------------|---------------------------------------------|
| `mvn compile`              | Builds the code                             |
| `mvn package`              | Run the tests and build an Uber jar file    |
| `mvn package -DskipTests`  | Build an Uber jar file                      |
| `mvn install`              | Installs the packages into the local repository |
| `mvn test`                 | Run all the tests                           |
| `mvn -pl shared test`      | Run all the shared tests                    |
| `mvn -pl client exec:java` | Build and run the client `Main`             |
| `mvn -pl server exec:java` | Build and run the server `Main`             |
`mvn clean test`
`mvn clean compile`

`mvn -pl shared install -f pom.xml`
`mvn -pl server exec:java -f pom.xml`


<<<<<<< HEAD
Next steps:

Create a bot to find best move.
Add functionality to click pieces to move them
Don't use libraries, rewrite javalin code so its my own.
=======


Things to do:
add logic that lets the user offer a draw
look through claude code and add that
>>>>>>> ca60826 (Add threefold repetition and chess clock)
