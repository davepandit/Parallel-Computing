1. Class -> container that contains related functions(called as methods)
2. Package -> container that contains related classes
3. In a file there can be only one class with access specifier as public
4. It is not required that the public class should have the main method(the main method can be in any of the classes)
5. When we run java classA then it is required that this class has a main method
6. The name of the public class should be the same as that of the filename
7. "final" is equivalent to "const" in "javascript"
8. Casting -> Implicit casting is done when there is not data loss, eg: while converting an "int"(low precision) to a "double"(higher precision), there is no data loss, so this conversion is an implicit one
9. Generate a number in between 0 to 100 -> double num = (int)(Math.round(Math.random() * 100));
10. How to read input from a user -> 
                                    Scanner scanner = new Scanner(System.in);
                                    System.out.print("Enter the age: ");
                                    int age = scanner.nextInt();
                                    System.out.println("The age is: " + age);