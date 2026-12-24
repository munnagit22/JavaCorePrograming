package streamString;


import java.util.Random;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaceAll {
    public static void main(String[] args) {

        //Predicate
        Predicate<Integer> even=x->x%2==0;

        boolean b=even.test(5);

        System.out.println(b);

        Consumer<String> consumer= str->System.out.println(str.toUpperCase());
        consumer.accept("Hello");

        Function<String,String> function=str->str.toUpperCase();

        System.out.println(function.apply("Hello"));

        Supplier<Integer> supplier= ()-> new Random().nextInt(100);
        System.out.println(supplier.get());

        Runnable runnable= ()->{
            System.out.println(Thread.currentThread().getName());
        };
        runnable.run();

    }

}
