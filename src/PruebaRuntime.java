import java.io.IOException;

public class PruebaRuntime {
    public static void main(String[] args) {
        Runtime runtime = PruebaRuntime.getRuntime();

        try {
            Process proceso = runtime.exec("ls");
        } catch (
                IOException e) {
            e.printStackTrace();
        }
    }
}
}