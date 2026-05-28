
package MiBanco;

import java.io.FileWriter;

public class Log {

    public static void guardar(String mensaje) {
        try (FileWriter fw = new FileWriter("MiBanco.log", true)) {
            fw.write(mensaje + "\n");
        } catch (Exception e) {}
    }
}