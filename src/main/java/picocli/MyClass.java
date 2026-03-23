package picocli;
import picocli.CommandLine.*;

import java.util.List;

public class MyClass {
    @Option(names = {"-a"}, description = "A")
    private String a; // @Option fields can be null if not specified by the args when parsing
    @Parameters(arity = "3", description = "foo")
    private List<String> b; // Always non-null if non-zero arity
    @Spec
    private Model.CommandSpec spec; // always non-null


    public static void main(String[] args) {
        String[] arg = {"-a", "foobar"};
        String[] argNone = {};
        String[] argParam = {"1", "2", "3"};
        MyClass cmd = new MyClass();
        new CommandLine(cmd).parseArgs(argNone);
        System.out.println("Value: " + cmd.spec);
    }
}

